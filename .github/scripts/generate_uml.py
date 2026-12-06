#!/usr/bin/env python3
"""Génère automatiquement l'UML actuel depuis src/ et les évolutions possibles selon l'énoncé."""

from __future__ import annotations

import dataclasses
import pathlib
import re

ROOT = pathlib.Path(__file__).resolve().parents[2]
SRC_DIR = ROOT / "src"
OUT_FILE = ROOT / "docs" / "UML-auto.md"

VISIBILITY_MAP = {
    "public": "+",
    "private": "-",
    "protected": "#",
}

TYPE_DECL_RE = re.compile(
    r"(?:(public|protected|private)\s+)?"
    r"(?:(abstract|final|static)\s+)*"
    r"(class|interface|enum)\s+"
    r"([A-Za-z_]\w*)"
    r"(?:\s+extends\s+([A-Za-z0-9_.,\s<>]+?))?"
    r"(?:\s+implements\s+([A-Za-z0-9_.,\s<>]+?))?"
    r"\s*\{"
)

FIELD_RE = re.compile(
    r"^(?:(public|protected|private)\s+)?"
    r"(?:(static|final|transient|volatile)\s+)*"
    r"([A-Za-z_][\w<>\[\], ?]*?)\s+"
    r"([A-Za-z_]\w*)"
    r"(?:\s*=\s*[^;]+)?;$"
)

METHOD_RE = re.compile(
    r"^(?:(public|protected|private)\s+)?"
    r"(?:(static|final|abstract|default|synchronized)\s+)*"
    r"(?:([A-Za-z_][\w<>\[\], ?]*?)\s+)?"
    r"([A-Za-z_]\w*)\s*\(([^)]*)\)\s*(?:\{|;|throws\b)"
)

# Éléments attendus d'après le cahier des charges (TD4-2 : Village du Père Noël)
SPEC_PACKAGES: dict[str, list[tuple[str, str, list[str], list[str]]]] = {
    "personnages": [
        ("Travailleur", "<<interface>>", [], ["+travailler() void"]),
        ("Divertissable", "<<interface>>", [], ["+seDivertir() void"]),
        ("EtreFantastique", "<<interface>>", [], ["+agirEnEtreFantastique() void"]),
        ("Sexe", "<<enumeration>>", ["HOMME", "FEMME", "AUTRE"], []),
        ("Nourriture", "<<enumeration>>", ["BISCUITS", "CHOCOLAT_CHAUD", "GUIMAUVES", "GRUAU_D_AVOINE", "BONBONS", "SUCRE_D_ORGE"], ["+getValeurNutritive() int"]),
        ("Personnage", "<<abstract>>", ["-final String nom", "-final Sexe sexe", "-boolean enRepos"], ["+estEnRepos() boolean", "+getMagieEffective() int"]),
        ("Humanoide", "<<abstract>>", [], []),
        ("Creature", "<<abstract>>", [], ["+devorer(Humanoide h) void"]),
        ("Lutin", "", ["-boolean farceur"], ["+travailler() void", "+seDivertir() void", "+agirEnEtreFantastique() void", "+faireFarce() String"]),
        ("ElfePostier", "", [], ["+travailler() void"]),
        ("FeeDeNoel", "", [], ["+travailler() void", "+agirEnEtreFantastique() void"]),
        ("EnfantVisiteur", "", [], ["+seDivertir() void", "+getMagieEffective() int"]),
        ("Renne", "", [], []),
        ("Lycanthrope", "", [], ["+agirEnEtreFantastique() void"]),
        ("BonhommeDeNeige", "", ["-int tempsEnInterieur", "-boolean vivant"], ["+agirEnEtreFantastique() void", "+estVivant() boolean"]),
        ("EspritDuNord", "", [], ["+agirEnEtreFantastique() void"]),
    ],
    "batiments": [
        ("DegreProprete", "<<enumeration>>", ["MAUVAIS", "CORRECT", "BON"], []),
        ("Batiment", "<<abstract>>", ["-double superficie", "-int capaciteAccueil", "-DegreProprete proprete", "-List~Personnage~ occupants"], ["+accueillir(Personnage p) boolean", "+retirer(Personnage p) boolean", "+entretenir() boolean", "+executerActivites() void"]),
        ("MaisonDuPereNoel", "<<Singleton>>", [], []),
        ("TourDeLHorloge", "<<Singleton / Observer>>", ["-int magieTotale"], ["+donnerHeure() String"]),
        ("ChaletDortoir", "", ["-Sexe sexeAccepte"], []),
        ("Enclos", "", ["-boolean ouvert"], []),
        ("Confiserie", "", [], []),
        ("AtelierFabrication", "", [], []),
        ("BureauDePoste", "", [], []),
        ("EcoleDeMagie", "", [], []),
        ("BoutiqueDeJouets", "", [], []),
        ("AireDeJeux", "", [], []),
        ("Reserve", "", ["-Map~Nourriture, Integer~ stock"], ["+reapprovisionner(Nourriture n, int q) void"]),
    ],
    "village": [
        ("PereNoel", "<<Singleton>>", ["-PereNoel instance$"], ["+getInstance()$ PereNoel", "+examinerBatiment(Batiment b) String", "+demanderEntretien(Batiment b) boolean", "+transfererPersonnage(Personnage p, Batiment o, Batiment d) boolean"]),
        ("Village", "", ["-PereNoel pereNoel", "-double superficieMaximale", "-int capaciteAccueilMaximale", "-List~Batiment~ batiments"], ["+ajouterBatiment(Batiment b) boolean", "+calculerMagieTotale() int", "+lancerSimulation(MenuPereNoel m) void"]),
        ("MenuPereNoel", "", ["-Scanner scanner", "-int actionsMaxParTour"], ["+jouerTour(Village v) void"]),
    ],
}

SPEC_RELATIONS: list[tuple[str, str, str]] = [
    ("Travailleur", "<|..", "Lutin"),
    ("Travailleur", "<|..", "ElfePostier"),
    ("Travailleur", "<|..", "FeeDeNoel"),
    ("Divertissable", "<|..", "Lutin"),
    ("Divertissable", "<|..", "EnfantVisiteur"),
    ("EtreFantastique", "<|..", "Lutin"),
    ("EtreFantastique", "<|..", "FeeDeNoel"),
    ("EtreFantastique", "<|..", "Lycanthrope"),
    ("EtreFantastique", "<|..", "BonhommeDeNeige"),
    ("EtreFantastique", "<|..", "EspritDuNord"),
    ("Batiment", "<|--", "MaisonDuPereNoel"),
    ("Batiment", "<|--", "TourDeLHorloge"),
    ("Batiment", "<|--", "ChaletDortoir"),
    ("Batiment", "<|--", "Enclos"),
    ("Batiment", "<|--", "Confiserie"),
    ("Batiment", "<|--", "AtelierFabrication"),
    ("Batiment", "<|--", "BureauDePoste"),
    ("Batiment", "<|--", "EcoleDeMagie"),
    ("Batiment", "<|--", "BoutiqueDeJouets"),
    ("Batiment", "<|--", "AireDeJeux"),
    ("Batiment", "<|--", "Reserve"),
    ("Batiment", "-->", "DegreProprete"),
    ("Batiment", "o--", "Personnage"),
    ("Village", "-->", "PereNoel"),
    ("Village", "o--", "Batiment"),
    ("Village", "..>", "MenuPereNoel"),
    ("PereNoel", "..>", "Batiment"),
    ("PereNoel", "..>", "Personnage"),
]


@dataclasses.dataclass
class JavaType:
    name: str
    package: str
    kind: str  # class | interface | enum
    is_abstract: bool
    extends: list[str]
    implements: list[str]
    enum_values: list[str]
    fields: list[tuple[str, str, str, bool]]
    methods: list[tuple[str, str, str, str, bool, bool]]


def strip_comments(source: str) -> str:
    source = re.sub(r"/\*.*?\*/", "", source, flags=re.DOTALL)
    source = re.sub(r"//.*", "", source)
    return source


def split_top_level_types(raw_list: str | None) -> list[str]:
    if not raw_list:
        return []
    cleaned = re.sub(r"<[^>]*>", "", raw_list)
    return [part.strip().split(".")[-1] for part in cleaned.split(",") if part.strip()]


def clean_type_for_mermaid(type_str: str) -> str:
    return type_str.strip().replace("<", "~").replace(">", "~")


def parse_class_body(body: str, type_name: str, kind: str) -> tuple[list[str], list, list]:
    enum_values: list[str] = []
    fields: list[tuple[str, str, str, bool]] = []
    methods: list[tuple[str, str, str, str, bool, bool]] = []

    depth = 0
    top_lines: list[str] = []
    current_stmt: list[str] = []

    for raw_line in body.splitlines():
        line = raw_line.strip()
        if not line or line.startswith("@"):
            continue

        if depth == 0:
            current_stmt.append(line)
            joined = " ".join(current_stmt)
            if line.endswith(";") or "{" in line:
                top_lines.append(joined)
                current_stmt.clear()

        depth += line.count("{") - line.count("}")
        if depth < 0:
            depth = 0

    if kind == "enum":
        for stmt in list(top_lines):
            if "(" in stmt and not re.match(r"^(public|private|protected)\b", stmt):
                for item in stmt.split(";")[0].split(","):
                    const_name = item.strip().split("(")[0].strip()
                    if const_name and re.match(r"^[A-Z0-9_]+$", const_name):
                        enum_values.append(const_name)
                if ";" in stmt:
                    break
            elif re.match(r"^[A-Z0-9_,\s]+;?$", stmt):
                for item in stmt.rstrip(";").split(","):
                    if item.strip():
                        enum_values.append(item.strip())

    for stmt in top_lines:
        if kind == "enum" and re.match(r"^[A-Z0-9_]+(?:\s*\([^)]*\))?(?:\s*,|\s*;)", stmt):
            continue

        m_method = METHOD_RE.match(stmt)
        if m_method:
            vis = VISIBILITY_MAP.get(m_method.group(1) or "", "+" if kind == "interface" else "~")
            mods_part = stmt[: m_method.start(3) if m_method.group(3) else m_method.start(4)]
            is_static = "static" in mods_part.split()
            is_abstract = "abstract" in mods_part.split() or (
                kind == "interface" and "default" not in mods_part.split() and not is_static
            )
            ret = clean_type_for_mermaid(m_method.group(3) or "")
            name = m_method.group(4)
            params = clean_type_for_mermaid(re.sub(r"\s+", " ", m_method.group(5)))
            if name == type_name:
                ret = ""
            methods.append((vis, ret, name, params, is_static, is_abstract))
            continue

        m_field = FIELD_RE.match(stmt)
        if m_field:
            vis = VISIBILITY_MAP.get(m_field.group(1) or "", "~")
            mods_part = stmt[: m_field.start(3)]
            is_static = "static" in mods_part.split()
            ftype = clean_type_for_mermaid(m_field.group(3))
            fname = m_field.group(4)
            fields.append((vis, ftype, fname, is_static))

    return enum_values, fields, methods


def parse_java_file(path: pathlib.Path) -> JavaType | None:
    content = strip_comments(path.read_text(encoding="utf-8"))
    pkg_match = re.search(r"^\s*package\s+([A-Za-z0-9_.]+)\s*;", content, re.MULTILINE)
    package = pkg_match.group(1) if pkg_match else "(default)"

    decl_match = TYPE_DECL_RE.search(content)
    if not decl_match:
        return None

    prefix = content[decl_match.start() : decl_match.end()]
    kind = decl_match.group(3)
    name = decl_match.group(4)
    is_abstract = "abstract" in prefix.split()
    extends = split_top_level_types(decl_match.group(5))
    implements = split_top_level_types(decl_match.group(6))

    body_start = decl_match.end()
    body = content[body_start:]
    if body.rstrip().endswith("}"):
        body = body.rstrip()[:-1]

    enum_values, fields, methods = parse_class_body(body, name, kind)
    return JavaType(
        name=name,
        package=package,
        kind=kind,
        is_abstract=is_abstract,
        extends=extends,
        implements=implements,
        enum_values=enum_values,
        fields=fields,
        methods=methods,
    )


def render_current_mermaid(types: list[JavaType]) -> str:
    known_names = {t.name for t in types}
    lines: list[str] = ["```mermaid", "classDiagram"]

    for t in types:
        lines.append(f"    class {t.name} {{")
        if t.kind == "interface":
            lines.append("        <<interface>>")
        elif t.kind == "enum":
            lines.append("        <<enumeration>>")
        elif t.is_abstract:
            lines.append("        <<abstract>>")

        for val in t.enum_values:
            lines.append(f"        {val}")

        for vis, ftype, fname, is_static in t.fields:
            suffix = "$" if is_static else ""
            lines.append(f"        {vis}{ftype} {fname}{suffix}")

        for vis, ret, mname, params, is_static, is_abstract in t.methods:
            suffix = "$" if is_static else ("*" if is_abstract else "")
            ret_part = f" {ret}" if ret else ""
            lines.append(f"        {vis}{mname}({params}){suffix}{ret_part}")

        lines.append("    }")

    relations: set[str] = set()
    for t in types:
        for parent in t.extends:
            if parent in known_names:
                relations.add(f"    {parent} <|-- {t.name}")
        for iface in t.implements:
            if iface in known_names:
                relations.add(f"    {iface} <|.. {t.name}")
        for _, ftype, _, _ in t.fields:
            base = ftype.replace("~", " ").replace("[", " ").replace("]", " ")
            for token in re.findall(r"[A-Za-z_]\w*", base):
                if token in known_names and token != t.name:
                    is_collection = any(c in ftype for c in ("List", "Set", "Collection", "Map"))
                    arrow = "o--" if is_collection else "-->"
                    relations.add(f"    {t.name} {arrow} {token}")

    if relations:
        lines.append("")
        lines.extend(sorted(relations))

    lines.append("```")
    return "\n".join(lines)


def render_evolution_section(types: list[JavaType]) -> str:
    present = {t.name for t in types}
    progress_lines: list[str] = []
    missing_entries: list[tuple[str, str, list[str], list[str]]] = []

    for pkg, specs in SPEC_PACKAGES.items():
        done_count = sum(1 for name, *_ in specs if name in present)
        total_count = len(specs)
        missing_names = [name for name, *_ in specs if name not in present]
        if missing_names:
            progress_lines.append(
                f"- **{pkg}** ({done_count}/{total_count}) — reste à implémenter : "
                + ", ".join(f"`{n}`" for n in missing_names)
            )
            for entry in specs:
                if entry[0] not in present:
                    missing_entries.append(entry)
        else:
            progress_lines.append(f"- **{pkg}** ({done_count}/{total_count}) — complet")

    if not missing_entries:
        return (
            "## Évolutions possibles selon le cahier des charges\n\n"
            + "\n".join(progress_lines)
            + "\n\nTous les types principaux du cahier des charges sont implémentés sur `main` !\n"
        )

    missing_names_set = {e[0] for e in missing_entries}
    diagram_names = missing_names_set | {"Personnage", "Humanoide", "Creature", "Lutin", "ElfePostier", "FeeDeNoel", "EnfantVisiteur", "Lycanthrope", "BonhommeDeNeige", "EspritDuNord"}
    diagram_names &= (present | missing_names_set)

    mermaid_lines = ["```mermaid", "classDiagram"]
    for name, stereotype, attrs, methods in missing_entries:
        mermaid_lines.append(f"    class {name} {{")
        if stereotype:
            mermaid_lines.append(f"        {stereotype}")
        for a in attrs:
            mermaid_lines.append(f"        {a}")
        for m in methods:
            mermaid_lines.append(f"        {m}")
        mermaid_lines.append("    }")

    # Ajouter uniquement les classes existantes utiles pour raccorder les flèches
    referenced_existing: set[str] = set()
    active_relations: list[str] = []
    for src, arrow, dst in SPEC_RELATIONS:
        if (src in missing_names_set or dst in missing_names_set) and src in diagram_names and dst in diagram_names:
            active_relations.append(f"    {src} {arrow} {dst}")
            if src not in missing_names_set:
                referenced_existing.add(src)
            if dst not in missing_names_set:
                referenced_existing.add(dst)

    for existing_name in sorted(referenced_existing):
        mermaid_lines.append(f"    class {existing_name} {{")
        mermaid_lines.append("        <<existant sur main>>")
        mermaid_lines.append("    }")

    if active_relations:
        mermaid_lines.append("")
        mermaid_lines.extend(active_relations)

    mermaid_lines.append("```")

    return (
        "## Évolutions possibles selon le cahier des charges\n\n"
        + "\n".join(progress_lines)
        + "\n\n### Diagramme des prochains ajouts recommandés\n\n"
        + "\n".join(mermaid_lines)
        + "\n"
    )


def main() -> int:
    java_files = sorted(SRC_DIR.rglob("*.java"))
    types: list[JavaType] = []
    for jf in java_files:
        parsed = parse_java_file(jf)
        if parsed:
            types.append(parsed)

    types.sort(key=lambda t: (t.package, t.name))

    by_package: dict[str, list[str]] = {}
    for t in types:
        by_package.setdefault(t.package, []).append(f"`{t.name}` ({t.kind})")

    summary_lines = [
        f"- **{pkg}** : {', '.join(items)}"
        for pkg, items in sorted(by_package.items())
    ]

    doc = (
        "# UML généré automatiquement (`main`)\n\n"
        "> Ce fichier est mis à jour automatiquement par GitHub Actions à chaque merge sur `main`.\n\n"
        "## Vue d'ensemble par package (actuel)\n"
        + "\n".join(summary_lines)
        + "\n\n## Diagramme de classes actuel\n\n"
        + render_current_mermaid(types)
        + "\n\n"
        + render_evolution_section(types)
    )

    OUT_FILE.parent.mkdir(parents=True, exist_ok=True)
    OUT_FILE.write_text(doc, encoding="utf-8")
    print(f"UML généré avec {len(types)} types dans {OUT_FILE}")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())

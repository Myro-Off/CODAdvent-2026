# Jour 6 — Example Mapping : Une histoire de poids

## User Story

> **En tant que** lutin de l'escouade Logistique Traîneaux
> **Je veux** calculer la moyenne des poids des cadeaux d'un lot
> **Afin d'** éviter de surcharger les traîneaux

---

## Règles
- La moyenne est la somme des poids divisée par le nombre de cadeaux du lot.
- Le résultat doit être un nombre décimal (`double`), pas une division entière.
- Un lot vide (ou nul) a une moyenne de `0.00`.

## Exemples
- `{2, 5, 7, 10}` → `6.00`
- `{2}` → `2.00`
- `{}` → `0.00`
- `{1, 2}` → `1.50`

## Questions ouvertes
- Que faire si le tableau est `null` ? (choisi : retourner `0.00`)
- Un poids négatif ou nul est-il possible dans un lot ?

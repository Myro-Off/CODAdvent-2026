# Leap Years — Example Mapping

## User Story

> **En tant que** développeur
> **Je veux** savoir si une année donnée est bissextile
> **Afin de** gérer correctement les calendriers

---

## Règles
- Une année divisible par `4` est bissextile.
- Exception : une année divisible par `100` n'est **pas** bissextile.
- Exception à l'exception : une année divisible par `400` **est** bissextile.

## Exemples
- `2020` (divisible par 4, pas par 100) → `true`
- `2000` (divisible par 400) → `true`
- `1900` (divisible par 100, pas par 400) → `false`
- `2021` (non divisible par 4) → `false`

## Questions ouvertes
- Que faire si l'année est hors de la plage `1600 <= year <= 4000` ? (garanti par les tests Codewars)

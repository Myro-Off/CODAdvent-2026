# Chapitre 08 — Example Mapping : Les températures fracturées

## User Story 1 — Comprendre l'état DORMANT

> **En tant que** lutin analyste
> **Je veux** identifier quand une zone est considérée comme dormante
> **Afin de** savoir quand elle ne représente aucun danger immédiat

### Règles
- Une séquence de 3 températures identiques et basses (sans aucune variation) donne l'état **DORMANT**.

### Exemples
- `-12, -12, -12` → `DORMANT`
- `-5, -5, -5` → `DORMANT`

### Questions ouvertes
- À partir de quelle température passe-t-on de `DORMANT` à `STABLE` (ex. `0, 0, 0`) ?

---

## User Story 2 — Détecter un RÉVEIL progressif

> **En tant que** lutin de surveillance
> **Je veux** reconnaître une montée progressive de température
> **Afin d'** anticiper une activité imminente

### Règles
- Une séquence strictement croissante avec une augmentation modérée donne l'état **RÉVEIL**.

### Exemples
- `-12, -8, -4` (écart total : `+8`) → `RÉVEIL`
- `-10, -7, -5` (écart total : `+5`) → `RÉVEIL`

### Questions ouvertes
- Quel est l'écart total maximum (ou par palier) avant de passer en `OUVERTURE` ?
- Une séquence croissante avec un palier plat (ex. `-12, -12, -8`) est-elle un `RÉVEIL` ?

---

## User Story 3 — Identifier une OUVERTURE imminente

> **En tant que** lutin de sécurité
> **Je veux** détecter une hausse rapide et continue de température
> **Afin de** savoir qu'une ouverture est possible

### Règles
- Une séquence strictement croissante dont l'écart total dépasse le seuil critique donne l'état **OUVERTURE**.

### Exemples
- `-4, 0, 6` (écart total : `+10`) → `OUVERTURE`
- `0, 6, 14` (écart total : `+14`) → `OUVERTURE`

### Questions ouvertes
- Quel est le seuil critique exact entre `RÉVEIL` (`+8`) et `OUVERTURE` (`+10`) ? (`>= 9` ou `>= 10` ?)

---

## User Story 4 — Reconnaître une stabilité active (STABLE)

> **En tant que** responsable de l'atelier
> **Je veux** différencier une zone stable froide d'une zone stable active
> **Afin de** ne pas confondre sécurité et activité contrôlée

### Règles
- Une séquence de 3 températures identiques et élevées (sans variation) donne l'état **STABLE**.

### Exemples
- `6, 6, 6` → `STABLE`
- `10, 10, 10` → `STABLE`

### Questions ouvertes
- Quelle est la température minimale pour être considéré comme « élevée » (ex. `0` ou `> 0`) ?

---

## User Story 5 — Alerter en cas de DANGER

> **En tant que** lutin en première ligne
> **Je veux** être alerté lors d'une inversion brutale de température
> **Afin de** déclencher une procédure d'urgence

### Règles
- Une séquence présentant une chute brutale (ou une inversion de tendance marquée) donne l'état **DANGER**.

### Exemples
- `6, 0, -6` (chute de `-12`) → `DANGER`
- `4, 8, -2` (hausse puis chute de `-10`) → `DANGER`

### Questions ouvertes
- Faut-il obligatoirement une hausse préalable, ou toute chute brutale (comme `6, 0, -6` qui est déjà décroissante) déclenche-t-elle `DANGER` ?
- À partir de quelle amplitude de chute considère-t-on qu'elle est « brutale » ?
- Que renvoie le système pour une baisse modérée (ex. `6, 4, 2`) qui ne correspond à aucun des 5 états ?

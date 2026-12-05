WITH elf_scores AS (
    SELECT
        e.workshop,
        e.name AS elf_name,
        SUM(p.quantity * p.quality_score) AS total_score,
        MAX(pd.produced_at) AS last_production_date
    FROM elves e
    JOIN productions p ON p.elf_id = e.id
    JOIN production_dates pd ON pd.production_id = p.id
    GROUP BY e.id, e.workshop, e.name
),
ranked_elves AS (
    SELECT
        workshop,
        elf_name,
        total_score,
        last_production_date,
        ROW_NUMBER() OVER (
            PARTITION BY workshop
            ORDER BY total_score DESC
        ) AS rank
    FROM elf_scores
)
SELECT
    workshop,
    elf_name,
    total_score,
    last_production_date
FROM ranked_elves
WHERE rank <= 3
ORDER BY workshop ASC, total_score DESC;

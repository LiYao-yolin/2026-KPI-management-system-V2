DELETE FROM leading_kpi;
DELETE FROM kpi_target;
DELETE FROM kpi_intermediate;
DELETE FROM outcome_kpi;
DELETE FROM tech_domain;
DELETE FROM kpi_definition;
DELETE FROM themes;
DELETE FROM major_theme_category;
DELETE FROM theme_division;
DELETE FROM ditc_member;
DELETE FROM segment;
DELETE FROM policy;
DELETE FROM life_cycle;

-- tech_domain テーブルの初期化
INSERT INTO tech_domain (name, start_year, end_year, created_at, updated_at) VALUES
('AI・機械学習', 2022, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('クラウドコンピューティング', 2021, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('データサイエンス', 2026, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- major_theme_category テーブルの初期化
INSERT INTO major_theme_category (name, start_year, end_year, created_at, updated_at) VALUES
('サステナビリティ', 2022, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('インフラ高度化', 2021, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('パートナーシップ', 2026, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- theme_division テーブルの初期化
INSERT INTO theme_division (name, start_year, end_year, created_at, updated_at) VALUES
('システム事業部', 2022, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('研究開発本部', 2021, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('AI・IoT事業部', 2026, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- ditc_member テーブルの初期化
INSERT INTO ditc_member (name, created_at, updated_at) VALUES
('田中太郎', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('佐藤花子', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('山田次郎', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- segment テーブルの初期化
INSERT INTO segment (name, start_year, end_year, created_at, updated_at) VALUES
('ビル・施設', 2022, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('デジタルソリューション', 2021, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('リテール・印刷', 2026, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- policy テーブルの初期化
INSERT INTO policy (name, start_year, end_year, created_at, updated_at) VALUES
('グリーントランスフォ－メーション', 2022, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('人への投資の抜本強化', 2021, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Society5.0の実現', 2026, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- life_cycle テーブルの初期化
INSERT INTO life_cycle (name, start_year, end_year, created_at, updated_at) VALUES
('研究', 2022, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('開発', 2021, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('運用', 2026, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- kpi_definition テーブルの初期化
INSERT INTO kpi_definition (name, start_year, end_year, created_at, updated_at) VALUES
('売上高', 2022, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('利益率', 2021, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('品質指標', 2026, 2028, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
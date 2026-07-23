-- 技術領域テーブル作成 (TechDomain Entityに準拠)
CREATE TABLE IF NOT EXISTS dev_schema.tech_domain (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(20) NOT NULL,
    start_year INTEGER NOT NULL,
    end_year INTEGER,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

-- 大テーマカテゴリテーブル作成
CREATE TABLE IF NOT EXISTS dev_schema.major_theme_category (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(30) NOT NULL,
    start_year INTEGER NOT NULL,
    end_year INTEGER,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

-- 主担当部門テーブル作成
CREATE TABLE IF NOT EXISTS dev_schema.theme_division (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    start_year INTEGER,
    end_year INTEGER,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

-- DITCメンバーテーブル作成
CREATE TABLE IF NOT EXISTS dev_schema.ditc_member (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

-- セグメントテーブル作成
CREATE TABLE IF NOT EXISTS dev_schema.segment (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(30) NOT NULL,
    start_year INTEGER,
    end_year INTEGER,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

-- 方針テーブル作成
CREATE TABLE IF NOT EXISTS dev_schema.policy (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    start_year INTEGER,
    end_year INTEGER,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

-- ライフサイクルテーブル作成
CREATE TABLE IF NOT EXISTS dev_schema.life_cycle (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(30) NOT NULL,
    start_year INTEGER,
    end_year INTEGER,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

-- テーマテーブル作成
CREATE TABLE IF NOT EXISTS dev_schema.themes (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    custom_id VARCHAR(10),
    domain_id INTEGER,
    theme_category_id INTEGER,
    name VARCHAR(30) NOT NULL,
    division_id INTEGER,
    responsible_id INTEGER,
    segment_id INTEGER,
    policy_id INTEGER,
    life_cycle_id INTEGER,
    overview VARCHAR(500),
    expected_outcome VARCHAR(500),
    fiscal_year INTEGER NOT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    FOREIGN KEY (domain_id) REFERENCES dev_schema.tech_domain(id),
    FOREIGN KEY (theme_category_id) REFERENCES dev_schema.major_theme_category(id),
    FOREIGN KEY (division_id) REFERENCES dev_schema.theme_division(id),
    FOREIGN KEY (responsible_id) REFERENCES dev_schema.ditc_member(id),
    FOREIGN KEY (segment_id) REFERENCES dev_schema.segment(id),
    FOREIGN KEY (policy_id) REFERENCES dev_schema.policy(id),
    FOREIGN KEY (life_cycle_id) REFERENCES dev_schema.life_cycle(id)
);

CREATE TABLE IF NOT EXISTS dev_schema.kpi_definition (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    start_year INTEGER NOT NULL,
    end_year INTEGER,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

CREATE TABLE IF NOT EXISTS dev_schema.outcome_kpi (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    theme_id INTEGER NOT NULL,
    kpi_definition_id INTEGER NOT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    FOREIGN KEY (theme_id) REFERENCES dev_schema.themes(id),
    FOREIGN KEY (kpi_definition_id) REFERENCES dev_schema.kpi_definition(id)
);

CREATE TABLE IF NOT EXISTS dev_schema.kpi_intermediate (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    outcome_kpi_id INTEGER NOT NULL,
    definition VARCHAR(200) NOT NULL,
    measurement_item VARCHAR(100) NOT NULL,
    unit VARCHAR(10) NOT NULL,
    baseline_value DECIMAL(20, 10),
    last_year_value DECIMAL(20, 10),
    first_half_target DECIMAL(20, 10),
    annual_target DECIMAL(20, 10),
    q1_result DECIMAL(20, 10),
    q2_result DECIMAL(20, 10),
    q3_result DECIMAL(20, 10),
    q4_result DECIMAL(20, 10),
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

CREATE TABLE IF NOT EXISTS dev_schema.kpi_target (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    middle_kpi_id INTEGER NOT NULL,
    business_division VARCHAR(20),
    project VARCHAR(20),
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    FOREIGN KEY (middle_kpi_id) REFERENCES dev_schema.kpi_intermediate(id)
);

CREATE TABLE IF NOT EXISTS dev_schema.leading_kpi (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    theme_id INTEGER NOT NULL,
    definition VARCHAR(200) NOT NULL,
    measurement_item VARCHAR(100) NOT NULL,
    unit VARCHAR(10) NOT NULL,
    baseline_value DECIMAL(20, 10),
    last_year_value DECIMAL(20, 10),
    first_half_target DECIMAL(20, 10),
    annual_target DECIMAL(20, 10),
    q1_result DECIMAL(20, 10),
    q2_result DECIMAL(20, 10),
    q3_result DECIMAL(20, 10),
    q4_result DECIMAL(20, 10),
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    FOREIGN KEY (theme_id) REFERENCES dev_schema.themes(id)
);

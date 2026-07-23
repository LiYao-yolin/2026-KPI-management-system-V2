-- 技術領域テーブル作成 (TechDomain Entityに準拠)
CREATE TABLE tech_domain (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(20) NOT NULL,
    start_year INTEGER NOT NULL,
    end_year INTEGER,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

-- 大テーマカテゴリテーブル作成
CREATE TABLE major_theme_category (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(30) NOT NULL,
    start_year INTEGER NOT NULL,
    end_year INTEGER,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

-- 主担当部門テーブル作成
CREATE TABLE theme_division (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    start_year INTEGER,
    end_year INTEGER,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

-- DITCメンバーテーブル作成
CREATE TABLE ditc_member (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

-- セグメントテーブル作成
CREATE TABLE segment (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(30) NOT NULL,
    start_year INTEGER,
    end_year INTEGER,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

-- 方針テーブル作成
CREATE TABLE policy (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    start_year INTEGER,
    end_year INTEGER,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

-- ライフサイクルテーブル作成
CREATE TABLE life_cycle (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(30) NOT NULL,
    start_year INTEGER,
    end_year INTEGER,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

-- テーマテーブル作成
CREATE TABLE themes (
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
    FOREIGN KEY (domain_id) REFERENCES tech_domain(id),
    FOREIGN KEY (theme_category_id) REFERENCES major_theme_category(id),
    FOREIGN KEY (division_id) REFERENCES theme_division(id),
    FOREIGN KEY (responsible_id) REFERENCES ditc_member(id),
    FOREIGN KEY (segment_id) REFERENCES segment(id),
    FOREIGN KEY (policy_id) REFERENCES policy(id),
    FOREIGN KEY (life_cycle_id) REFERENCES life_cycle(id)
);

CREATE TABLE kpi_definition (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    start_year INTEGER NOT NULL,
    end_year INTEGER,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL
);

CREATE TABLE outcome_kpi (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    theme_id INTEGER NOT NULL,
    kpi_definition_id INTEGER NOT NULL,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    FOREIGN KEY (theme_id) REFERENCES themes(id),
    FOREIGN KEY (kpi_definition_id) REFERENCES kpi_definition(id)
);

CREATE TABLE kpi_intermediate (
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

CREATE TABLE kpi_target (
    id INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    middle_kpi_id INTEGER NOT NULL,
    business_division VARCHAR(20),
    project VARCHAR(20),
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    FOREIGN KEY (middle_kpi_id) REFERENCES kpi_intermediate(id)
);

CREATE TABLE leading_kpi (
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
    FOREIGN KEY (theme_id) REFERENCES themes(id)
);

INSERT INTO theme_division (name, start_year, created_at, updated_at) VALUES
('(CCoE)', 2020, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('(PFT)', 2020, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('(CPT)', 2020, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('(SPI)', 2020, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('(SSI)', 2020, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('(SET)', 2020, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('(DET))', 2020, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('(OSPO)', 2020, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('安次富 大介', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('石井 健弘', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('寺島 芳樹', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('石田 友美', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('樽家 昌也', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('新林 満', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('南 圭祐', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('福島 伸之', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('毛利 英治', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('林 和宏', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('田中 明良', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('中嶋 宏', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('熊谷 宏樹', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('大山 裕一郎', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('鈴本 悟', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('白井 保隆', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('大森 宮田', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('岡安 二郎', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('(DI推)池田 信之', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('北川 貴之', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('藤本 宏', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('長岡 武志', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('羽原 寿和', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('青木 翼', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('有山 卓志', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('小阪 和宏', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('服部 桂子', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('鷲見 毅', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('河村 透', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('森 奈実子', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('安村 明子', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('山中 美穂', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('古賀 国秀', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('金松 基孝', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('大島 春美', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('金子 博', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('向山 弘樹', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('斉藤 稔', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('古川 紘史', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('小山 貴和子', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('伊藤 裕子', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO ditc_member (name, created_at, updated_at) VALUES ('宮田 真紀子', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);



INSERT INTO tech_domain (name, start_year, created_at, updated_at) VALUES ('アーキテクチャ・実行基盤', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO tech_domain (name, start_year, created_at, updated_at) VALUES ('コンポーネント・製品', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO tech_domain (name, start_year, created_at, updated_at) VALUES ('プロセス', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO tech_domain (name, start_year, created_at, updated_at) VALUES ('開発環境', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO tech_domain (name, start_year, created_at, updated_at) VALUES ('領域横断テーマ', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO tech_domain (name, start_year, created_at, updated_at) VALUES ('中計外', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);



INSERT INTO major_theme_category (name, start_year, created_at, updated_at) VALUES ('リファレンスアーキテクチャ', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO major_theme_category (name, start_year, created_at, updated_at) VALUES ('実行基盤', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO major_theme_category (name, start_year, created_at, updated_at) VALUES ('アセット共用とデータ連携', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO major_theme_category (name, start_year, created_at, updated_at) VALUES ('SD化コンポーネント', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO major_theme_category (name, start_year, created_at, updated_at) VALUES ('DB・データ処理', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO major_theme_category (name, start_year, created_at, updated_at) VALUES ('Webアプリ', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO major_theme_category (name, start_year, created_at, updated_at) VALUES ('SW開発最適化PJ', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO major_theme_category (name, start_year, created_at, updated_at) VALUES ('AI及びAI搭載システムの開発プロセス', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO major_theme_category (name, start_year, created_at, updated_at) VALUES ('サービス開発支援技術', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO major_theme_category (name, start_year, created_at, updated_at) VALUES ('アジャイル', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO major_theme_category (name, start_year, created_at, updated_at) VALUES ('生成AI', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO major_theme_category (name, start_year, created_at, updated_at) VALUES ('SoS/MBSE', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO major_theme_category (name, start_year, created_at, updated_at) VALUES ('SPL/SWモジュール化', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO major_theme_category (name, start_year, created_at, updated_at) VALUES ('①要件定義設計支援', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO major_theme_category (name, start_year, created_at, updated_at) VALUES ('②アプリケーション開発支援', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO major_theme_category (name, start_year, created_at, updated_at) VALUES ('③テスト', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO major_theme_category (name, start_year, created_at, updated_at) VALUES ('④開発管理支援', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO major_theme_category (name, start_year, created_at, updated_at) VALUES ('ソフトウェア共用プラットフォーム（アセット流通・運営、展開）', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO major_theme_category (name, start_year, created_at, updated_at) VALUES ('OSS推進', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO major_theme_category (name, start_year, created_at, updated_at) VALUES ('VNU共同研究', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO major_theme_category (name, start_year, created_at, updated_at) VALUES ('教育', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- セグメント
INSERT INTO segment (name, start_year, created_at, updated_at) VALUES ('A', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO segment (name, start_year, created_at, updated_at) VALUES ('B', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO segment (name, start_year, created_at, updated_at) VALUES ('C', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- 骨太の方針
INSERT INTO policy (name, start_year, created_at, updated_at) VALUES ('1.収益向上のためのプロセス・プロダクト改善', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO policy (name, start_year, created_at, updated_at) VALUES ('2.生成AI活用', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO policy (name, start_year, created_at, updated_at) VALUES ('3.データスペース、CPS、IoT基盤', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO policy (name, start_year, created_at, updated_at) VALUES ('4.SD化', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- ライフサイクル
INSERT INTO life_cycle (name, start_year, created_at, updated_at) VALUES ('①リサーチ', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO life_cycle (name, start_year, created_at, updated_at) VALUES ('②仮説設定', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO life_cycle (name, start_year, created_at, updated_at) VALUES ('③仮説実装', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO life_cycle (name, start_year, created_at, updated_at) VALUES ('④仮説検証', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO life_cycle (name, start_year, created_at, updated_at) VALUES ('⑤展開', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);


INSERT INTO themes (custom_id, domain_id, theme_category_id, name, division_id, responsible_id, segment_id, policy_id, life_cycle_id, overview, expected_outcome, fiscal_year, created_at, updated_at) VALUES
('25-A-00', 0, 0, 'IoT基盤強化', 0, 0, 0, 2, 2, 'IoT基盤の強化と新規事業への展開を目指す。', 'IoT基盤の拡充と新規事業の創出。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO themes (custom_id, domain_id, theme_category_id, name, division_id, responsible_id, segment_id, policy_id, life_cycle_id, overview, expected_outcome, fiscal_year, created_at, updated_at) VALUES
('25-B-01', 1, 1, '生成AI活用推進', 1, 1, 1, 1, 2, '生成AI技術の活用による業務効率化を図る。', 'AIによる自動化と業務改善の実現。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO themes (custom_id, domain_id, theme_category_id, name, division_id, responsible_id, segment_id, policy_id, life_cycle_id, overview, expected_outcome, fiscal_year, created_at, updated_at) VALUES
('25-C-02', 2, 2, 'SD化コンポーネント開発', 2, 2, 2, 3, 4, 'SD化コンポーネントの開発と展開を推進する。', 'SD化によるシステムの柔軟性向上。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO themes (custom_id, domain_id, theme_category_id, name, division_id, responsible_id, segment_id, policy_id, life_cycle_id, overview, expected_outcome, fiscal_year, created_at, updated_at) VALUES
('25-A-03', 3, 3, 'リファレンスアーキテクチャ設計', 3, 3, 0, 0, 0, 'リファレンスアーキテクチャの設計と標準化を行う。', '設計標準の確立と効率化。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO themes (custom_id, domain_id, theme_category_id, name, division_id, responsible_id, segment_id, policy_id, life_cycle_id, overview, expected_outcome, fiscal_year, created_at, updated_at) VALUES
('25-B-04', 4, 4, 'Webアプリ最適化', 4, 4, 1, 0, 1, 'Webアプリケーションの最適化とパフォーマンス向上。', '高速・安定なWebサービスの提供。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO themes (custom_id, domain_id, theme_category_id, name, division_id, responsible_id, segment_id, policy_id, life_cycle_id, overview, expected_outcome, fiscal_year, created_at, updated_at) VALUES
('25-C-05', 5, 5, 'プロセス改善プロジェクト', 5, 5, 2, 0, 3, '業務プロセスの改善と効率化を目指す。', 'コスト削減と品質向上。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO themes (custom_id, domain_id, theme_category_id, name, division_id, responsible_id, segment_id, policy_id, life_cycle_id, overview, expected_outcome, fiscal_year, created_at, updated_at) VALUES
('25-A-06', 0, 6, 'アセット共用とデータ連携', 6, 6, 0, 2, 4, 'アセットの共用とデータ連携基盤の構築。', 'データ活用による新規価値創出。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO themes (custom_id, domain_id, theme_category_id, name, division_id, responsible_id, segment_id, policy_id, life_cycle_id, overview, expected_outcome, fiscal_year, created_at, updated_at) VALUES
('25-B-07', 1, 7, 'AI搭載システム開発', 7, 7, 1, 1, 0, 'AI搭載システムの開発と実装。', 'AIによる自律化と高度化。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO themes (custom_id, domain_id, theme_category_id, name, division_id, responsible_id, segment_id, policy_id, life_cycle_id, overview, expected_outcome, fiscal_year, created_at, updated_at) VALUES
('25-C-08', 2, 8, 'サービス開発支援', 0, 2, 2, 3, 1, 'サービス開発の支援技術を提供。', '迅速なサービス立ち上げ。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO themes (custom_id, domain_id, theme_category_id, name, division_id, responsible_id, segment_id, policy_id, life_cycle_id, overview, expected_outcome, fiscal_year, created_at, updated_at) VALUES
('25-A-09', 3, 9, '教育プラットフォーム構築', 1, 3, 0, 0, 2, '教育プラットフォームの構築と運用。', '人材育成と知識共有の促進。', 2025, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);




INSERT INTO kpi_definition (name, start_year, end_year, created_at, updated_at) VALUES
('売上高成長率', 2025, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('顧客満足度', 2025, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('新規事業数', 2025, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('AI活用率', 2025, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('SD化率', 2025, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('教育プログラム参加率', 2025, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
('Webアプリ新機能数', 2025, NULL, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Assign outcome_kpi to themes 0, 2, 4, 6, 8, 1, 3, 5, 7, 9
INSERT INTO outcome_kpi (theme_id, kpi_definition_id, created_at, updated_at) VALUES (0, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO outcome_kpi (theme_id, kpi_definition_id, created_at, updated_at) VALUES (2, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO outcome_kpi (theme_id, kpi_definition_id, created_at, updated_at) VALUES (4, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO outcome_kpi (theme_id, kpi_definition_id, created_at, updated_at) VALUES (6, 3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO outcome_kpi (theme_id, kpi_definition_id, created_at, updated_at) VALUES (8, 4, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO outcome_kpi (theme_id, kpi_definition_id, created_at, updated_at) VALUES (1, 5, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO outcome_kpi (theme_id, kpi_definition_id, created_at, updated_at) VALUES (3, 6, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO outcome_kpi (theme_id, kpi_definition_id, created_at, updated_at) VALUES (5, 0, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO outcome_kpi (theme_id, kpi_definition_id, created_at, updated_at) VALUES (7, 1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
INSERT INTO outcome_kpi (theme_id, kpi_definition_id, created_at, updated_at) VALUES (9, 2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Assign intermediate KPIs to outcome_kpi IDs 0, 2, 4, 5, 7, 9
INSERT INTO kpi_intermediate (outcome_kpi_id, definition, measurement_item, unit, baseline_value, last_year_value, first_half_target, annual_target, q1_result, q2_result, q3_result, q4_result, created_at, updated_at) VALUES
(0, '売上高の前年比成長率', '売上高', '%', 5.0, 4.5, 5.5, 6.0, 5.2, 5.4, 5.6, 5.8, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO kpi_intermediate (outcome_kpi_id, definition, measurement_item, unit, baseline_value, last_year_value, first_half_target, annual_target, q1_result, q2_result, q3_result, q4_result, created_at, updated_at) VALUES
(2, '顧客満足度の向上', '満足度スコア', '点', 80, 78, 82, 85, 81, 83, 84, 85, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO kpi_intermediate (outcome_kpi_id, definition, measurement_item, unit, baseline_value, last_year_value, first_half_target, annual_target, q1_result, q2_result, q3_result, q4_result, created_at, updated_at) VALUES
(4, '新規事業の立ち上げ数', '事業数', '件', 2, 1, 3, 4, 2, 3, 3, 4, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO kpi_intermediate (outcome_kpi_id, definition, measurement_item, unit, baseline_value, last_year_value, first_half_target, annual_target, q1_result, q2_result, q3_result, q4_result, created_at, updated_at) VALUES
(5, '教育プログラム参加率', '参加率', '%', 70, 65, 75, 80, 72, 76, 78, 80, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO kpi_intermediate (outcome_kpi_id, definition, measurement_item, unit, baseline_value, last_year_value, first_half_target, annual_target, q1_result, q2_result, q3_result, q4_result, created_at, updated_at) VALUES
(7, 'Webアプリ新機能数', '機能数', '件', 3, 2, 4, 5, 3, 4, 4, 5, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO kpi_intermediate (outcome_kpi_id, definition, measurement_item, unit, baseline_value, last_year_value, first_half_target, annual_target, q1_result, q2_result, q3_result, q4_result, created_at, updated_at) VALUES
(9, 'AI活用率', '活用率', '%', 60, 55, 65, 70, 62, 66, 68, 70, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Assign targets to kpi_intermediate IDs 0, 1, 2, 3, 4, 5
INSERT INTO kpi_target (middle_kpi_id, business_division, project, created_at, updated_at) VALUES
(0, '営業部', 'DX推進', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO kpi_target (middle_kpi_id, business_division, project, created_at, updated_at) VALUES
(1, 'CS部', '顧客満足度向上PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO kpi_target (middle_kpi_id, business_division, project, created_at, updated_at) VALUES
(2, '新規事業部', '事業創出PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO kpi_target (middle_kpi_id, business_division, project, created_at, updated_at) VALUES
(3, '教育部', '教育プログラム推進', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO kpi_target (middle_kpi_id, business_division, project, created_at, updated_at) VALUES
(4, '開発部', 'Webアプリ新機能開発', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO kpi_target (middle_kpi_id, business_division, project, created_at, updated_at) VALUES
(5, 'AI推進部', 'AI活用率向上PJ', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Assign leading KPIs to themes 1, 3, 5, 7, 9, 0, 2, 4, 6, 8
INSERT INTO leading_kpi (theme_id, definition, measurement_item, unit, baseline_value, last_year_value, first_half_target, annual_target, q1_result, q2_result, q3_result, q4_result, created_at, updated_at) VALUES
(1, 'AI活用プロジェクト数', 'プロジェクト数', '件', 10, 8, 12, 15, 11, 13, 14, 15, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO leading_kpi (theme_id, definition, measurement_item, unit, baseline_value, last_year_value, first_half_target, annual_target, q1_result, q2_result, q3_result, q4_result, created_at, updated_at) VALUES
(3, 'SD化推進率', '推進率', '%', 60, 55, 65, 70, 62, 66, 68, 70, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO leading_kpi (theme_id, definition, measurement_item, unit, baseline_value, last_year_value, first_half_target, annual_target, q1_result, q2_result, q3_result, q4_result, created_at, updated_at) VALUES
(5, '新規顧客獲得数', '顧客数', '社', 5, 4, 6, 8, 5, 6, 7, 8, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO leading_kpi (theme_id, definition, measurement_item, unit, baseline_value, last_year_value, first_half_target, annual_target, q1_result, q2_result, q3_result, q4_result, created_at, updated_at) VALUES
(7, '教育プログラム参加者数', '参加者数', '名', 100, 90, 110, 120, 105, 115, 118, 120, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO leading_kpi (theme_id, definition, measurement_item, unit, baseline_value, last_year_value, first_half_target, annual_target, q1_result, q2_result, q3_result, q4_result, created_at, updated_at) VALUES
(9, 'Webアプリ新機能数', '機能数', '件', 3, 2, 4, 5, 3, 4, 4, 5, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO leading_kpi (theme_id, definition, measurement_item, unit, baseline_value, last_year_value, first_half_target, annual_target, q1_result, q2_result, q3_result, q4_result, created_at, updated_at) VALUES
(0, '売上高成長率リード', '売上高', '%', 6.0, 5.5, 6.5, 7.0, 6.2, 6.4, 6.6, 6.8, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO leading_kpi (theme_id, definition, measurement_item, unit, baseline_value, last_year_value, first_half_target, annual_target, q1_result, q2_result, q3_result, q4_result, created_at, updated_at) VALUES
(2, '顧客満足度リード', '満足度スコア', '点', 85, 83, 87, 90, 86, 88, 89, 90, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO leading_kpi (theme_id, definition, measurement_item, unit, baseline_value, last_year_value, first_half_target, annual_target, q1_result, q2_result, q3_result, q4_result, created_at, updated_at) VALUES
(4, '新規事業リード', '事業数', '件', 4, 3, 5, 6, 4, 5, 5, 6, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO leading_kpi (theme_id, definition, measurement_item, unit, baseline_value, last_year_value, first_half_target, annual_target, q1_result, q2_result, q3_result, q4_result, created_at, updated_at) VALUES
(6, 'AI活用率リード', '活用率', '%', 75, 70, 80, 85, 77, 81, 83, 85, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO leading_kpi (theme_id, definition, measurement_item, unit, baseline_value, last_year_value, first_half_target, annual_target, q1_result, q2_result, q3_result, q4_result, created_at, updated_at) VALUES
(8, 'SD化率リード', '推進率', '%', 80, 78, 82, 85, 81, 83, 84, 85, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
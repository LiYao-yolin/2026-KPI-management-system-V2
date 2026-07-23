# テーマKPI管理システム - 画面一覧

**このドキュメントはGitHub Copilotにより生成されました。**

## 概要
このSpring BootによるWebアプリケーションで必要な画面とHTMLテンプレートファイルの一覧です。
結果指標・中間指標および先行指標では、新規登録と編集画面を共通化することで効率的な画面設計を実現しています。

## 画面一覧

### 1. テーマ管理関連画面

#### 1-1. テーマ基本情報入力画面
- **ファイル名**: `themeInput.html`
- **URL**: 
  - 新規登録: `GET /themeKpi/new`
  - 編集: `GET /themeKpi/{themeId}/edit`
- **機能**: テーマの基本情報（テーマ名、担当部門、技術領域等）の新規登録・編集
- **備考**: 新規登録と編集で共通のテンプレートを使用

#### 1-2. テーマKPI詳細画面
- **ファイル名**: `themeAndKpiDetail.html`
- **URL**: `GET /themeKpi/{themeId}`
- **機能**: テーマの基本情報とKPI（先行指標、中間指標、結果指標）の詳細表示
- **備考**: 各KPIの編集・削除・実績値入力へのリンクを含む

### 2. テーマ一覧関連画面

#### 2-1. テーマ一覧画面
- **ファイル名**: `themeList.html`
- **URL**: `GET /themeKpi/themeList`
- **機能**: 登録済みテーマの一覧表示、検索・フィルタ機能

#### 2-2. 全テーマ指標一覧画面
- **ファイル名**: `kpiList.html`
- **URL**: `GET /themeKpi/kpiList`
- **機能**: 全テーマのKPI情報を一覧表示、達成率などの分析情報表示

### 3. 先行指標関連画面

#### 3-1. 先行指標入力画面
- **ファイル名**: `leadingKpiInput.html`
- **URL**: 
  - 新規登録: `GET /themeKpi/{themeId}/leadingKpi/new`
  - 編集: `GET /themeKpi/{themeId}/leadingKpi/{leadingKpiId}/edit`
- **機能**: 先行指標の部分情報（定義、測定項目、目標値等）の新規登録・編集
- **備考**: 新規登録と編集で共通のテンプレートを使用

#### 3-2. 先行指標実績値入力画面
- **ファイル名**: `kpiResult.html`
- **URL**: `GET /themeKpi/{themeId}/leadingKpi/{leadingKpiId}/result`
- **機能**: 先行指標の実績値（Q1〜Q4）の入力・更新

### 4. 結果指標・中間指標関連画面

#### 4-1. 結果指標・中間指標入力画面
- **ファイル名**: `outcomeMiddleKpiInput.html`
- **URL**: 
  - 新規登録: `GET /themeKpi/{themeId}/middleKpi/new`
  - 編集: `GET /themeKpi/{themeId}/middleKpi/{middleKpiId}/edit`
- **機能**: 結果指標定義と中間指標の部分情報の新規登録・編集
- **備考**: 新規登録と編集で共通のテンプレートを使用

#### 4-2. 中間指標実績値入力画面
- **ファイル名**: `kpiResult.html`
- **URL**: `GET /themeKpi/{themeId}/middleKpi/{middleKpiId}/result`
- **機能**: 中間指標の実績値（Q1〜Q4）の入力・更新
- **備考**: 先行指標の実績値入力画面と共通のテンプレートを使用

## 画面遷移フロー

### 基本的な画面遷移
```
テーマ一覧 → テーマ詳細 ← → テーマ編集
     ↓           ↓
全KPI一覧    各KPI入力画面
                 ↓
             実績値入力画面
```

### 詳細な画面遷移
1. **テーマ管理フロー**
   - `themeList.html` → `themeAndKpiDetail.html` → `themeInput.html` (編集)
   - `themeList.html` → `themeInput.html` (新規登録)

2. **先行指標管理フロー**
   - `themeAndKpiDetail.html` → `leadingKpiInput.html` → `leadingKpiResult.html`

3. **結果指標・中間指標管理フロー**
   - `themeAndKpiDetail.html` → `outcomeMiddleKpiInput.html` → `middleKpiResult.html`

## 共通機能

### 画面共通化の考え方
- **先行指標**: `leadingKpiInput.html` で新規登録と編集を共通化
- **結果指標・中間指標**: `outcomeMiddleKpiInput.html` で新規登録と編集を共通化
- **テーマ基本情報**: `themeInput.html` で新規登録と編集を共通化

### バリデーション
各入力画面では以下のバリデーションを実装:
- 必須項目チェック
- データ型チェック
- 文字数制限チェック
- 数値範囲チェック

### レスポンシブ対応とThymeleaf設定
- 全ての画面はPC上での利用のみを想定し、レスポンシブ対応は行わない
- 標準のThymeleafフラグメント機能を使用してレイアウトの共通化を図る
- 各画面テンプレートで共通フラグメントを読み込んで使用
- 条件分岐によりCRUD操作（新規/編集）の画面共通化を実現

## build.gradle依存関係
Thymeleafを使用するため、以下の依存関係が必要:
```gradle
dependencies {
    implementation 'org.springframework.boot:spring-boot-starter-thymeleaf'
    // Layout Dialectは使用せず、標準のフラグメント機能のみ使用
}
```

## Thymeleaf テンプレート構成

### 共通フラグメントファイル
#### fragments/common.html
- **パス**: `src/main/resources/templates/fragments/common.html`
- **機能**: 
  - HTMLヘッダー部分（meta, title, CSS読み込み）
  - フッター
  - バリデーションメッセージ
  - エラーメッセージ（トースト表示）
  - 共通JavaScriptコード

### 画面テンプレートファイル
**7画面** (HTMLテンプレートファイル数)

1. **themeInput.html** - テーマ基本情報入力
   - パス: `src/main/resources/templates/themeInput.html`
   - 新規登録と編集で共通使用

2. **themeAndKpiDetail.html** - テーマKPI詳細
   - パス: `src/main/resources/templates/themeAndKpiDetail.html`

3. **themeList.html** - テーマ一覧
   - パス: `src/main/resources/templates/themeList.html`

4. **kpiList.html** - 全テーマ指標一覧
   - パス: `src/main/resources/templates/kpiList.html`

5. **leadingKpiInput.html** - 先行指標入力
   - パス: `src/main/resources/templates/leadingKpiInput.html`
   - 新規登録と編集で共通使用

6. **outcomeMiddleKpiInput.html** - 結果指標・中間指標入力
   - パス: `src/main/resources/templates/outcomeMiddleKpiInput.html`
   - 新規登録と編集で共通使用

7. **kpiResult.html** - KPI実績値入力
   - パス: `src/main/resources/templates/kpiResult.html`
   - 先行指標・中間指標の実績値入力で共通使用

### 合計ファイル数
- **共通フラグメント**: 1ファイル
- **画面テンプレート**: 7ファイル
- **総計**: 8ファイル

### フラグメント使用方法
各画面テンプレートでは以下のようにフラグメントを使用:

```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head th:replace="fragments/common :: head('ページタイトル')"></head>
<body>
    <div th:replace="fragments/common :: header"></div>
    <main>
        <!-- ページ固有のコンテンツ -->
    </main>
    
    <div th:replace="fragments/common :: scripts"></div>
</body>
</html>
```

### 共通化のメリット
- 標準のThymeleaf機能のみで実現
- シンプルで理解しやすい構造
- フラグメントの部分的な読み込みが可能


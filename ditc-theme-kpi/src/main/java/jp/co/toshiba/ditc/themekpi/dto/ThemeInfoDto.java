package jp.co.toshiba.ditc.themekpi.dto;


/**
 * テーマ部分情報DTO。
 * 
 * <p>指標部分情報の登録・編集や実績値の登録・編集で表示するテーマに関する情報を保持するDTOクラス。</p>
 */
public class ThemeInfoDto {
    /**
     * テーマカスタムID。
     * 
     * <p>ユーザがテーマを管理するために用いるID。ASCII文字。最大10文字。</p>
     */
    private String themeCustomId;

    /**
     * テーマ名。
     * 
     * <p>テーマの名称。必須項目。最大30文字。</p>
     */
    private String themeName;

    /**
     * 年度。
     * 
     * <p>テーマが実施される年度。4桁の西暦</p>
     */
    private Integer fiscalYear;

    /**
     * 技術領域名。
     * 
     * <p>テーマの技術領域の名称。最大20文字。</p>
     */
    private String techDomain;

    /**
     * 主担当部門名。
     * 
     * <p>テーマの主担当部門の名称。最大30文字。</p>
     */
    private String themeDivision;

    /**
     * デフォルトコンストラクタ。
     */
    public ThemeInfoDto() {}

    /**
     * 全フィールドを初期化するコンストラクタ。
     * 
     * @param themeCustomId テーマカスタムID
     * @param themeName テーマ名
     * @param fiscalYear 年度
     * @param techDomain 技術領域名
     * @param themeDivision 主担当部門名
     */
    public ThemeInfoDto(String themeCustomId, String themeName, Integer fiscalYear, String techDomain, String themeDivision) {
        this.themeCustomId = themeCustomId;
        this.themeName = themeName;
        this.fiscalYear = fiscalYear;
        this.techDomain = techDomain;
        this.themeDivision = themeDivision;
    }

    public String getThemeCustomId() {
        return themeCustomId;
    }

    public void setThemeCustomId(String themeCustomId) {
        this.themeCustomId = themeCustomId;
    }

    public String getThemeName() {
        return themeName;
    }

    public void setThemeName(String themeName) {
        this.themeName = themeName;
    }

    public Integer getFiscalYear() {
        return fiscalYear;
    }

    public void setFiscalYear(Integer fiscalYear) {
        this.fiscalYear = fiscalYear;
    }

    public String getTechDomain() {
        return techDomain;
    }

    public void setTechDomain(String techDomain) {
        this.techDomain = techDomain;
    }

    public String getThemeDivision() {
        return themeDivision;
    }

    public void setThemeDivision(String themeDivision) {
        this.themeDivision = themeDivision;
    }
}

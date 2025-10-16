package ku.cs.models;

import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;

public class Setting {
    private String fontSize;
    private String fontFamily;
    private String theme;

    public Setting(){
        fontSize="medium";
        theme="light";
        fontFamily ="prompt";
    }

    @JsonbCreator
    public Setting(@JsonbProperty("fontSize") String fontSize,
                   @JsonbProperty("fontFamily") String fontFamily,
                   @JsonbProperty("theme") String theme) {
        this.fontSize=fontSize;
        this.fontFamily = fontFamily;
        this.theme=theme;
    }

    public void setFontSize(String fontSize) {
        this.fontSize = fontSize;
    }

    public void setFontFamily(String fontFamily) {
        this.fontFamily = fontFamily;
    }

    public void setTheme(String theme) {
        this.theme = theme;
    }

    public String getFontSize() {
        return fontSize;
    }

    public String getFontFamily() {
        return fontFamily;
    }

    public String getTheme() {
        return theme;
    }

}

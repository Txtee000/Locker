package ku.cs.models;

import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;

public class Setting {
    private String fontSize;
    private String fontStyle;
    private String theme;
    public Setting(){
        fontSize="medium";
        theme="light";
        fontStyle="Prompt";
    }
    @JsonbCreator
    public Setting(@JsonbProperty("fontSize") String fontSize,
                   @JsonbProperty("fontStyle") String fontStyle,
                   @JsonbProperty("theme") String theme) {
        this.fontSize=fontSize;
        this.fontStyle=fontStyle;
        this.theme=theme;
    }

    public void setFontSize(String fontSize) {
        this.fontSize = fontSize;
    }

    public void setFontStyle(String fontStyle) {
        this.fontStyle = fontStyle;
    }

    public void setTheme(String theme) {
        this.theme = theme;
    }

    public String getFontSize() {
        return fontSize;
    }

    public String getFontStyle() {
        return fontStyle;
    }



    public String getTheme() {
        return theme;
    }


    public void changeToDefault(){
       fontSize="medium";
       theme="light";
       fontStyle="Prompt";
    }

}

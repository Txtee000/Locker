package ku.cs.models;

import jakarta.json.bind.annotation.JsonbCreator;
import jakarta.json.bind.annotation.JsonbProperty;

public class Setting {
    private int fontSize;
    private String fontStyle;
    private String theme;
    public Setting(){
        fontSize=20;
        theme="default";
        fontStyle="default";
    }
    @JsonbCreator
    public Setting(@JsonbProperty("fontSize") int fontSize,
                   @JsonbProperty("fontStyle") String fontStyle,
                   @JsonbProperty("theme") String theme) {
        this.fontSize=fontSize;
        this.fontStyle=fontStyle;
        this.theme=theme;
    }
    public void setFontSize(int fontSize) {
        this.fontSize = fontSize;
    }

    public void setFontStyle(String fontStyle) {
        this.fontStyle = fontStyle;
    }

    public void setTheme(String theme) {
        this.theme = theme;
    }

    public int getFontSize() {
        return fontSize;
    }

    public String getFontStyle() {
        return fontStyle;
    }

    public void setFontSytle(String fontSytle) {
        this.fontStyle = fontSytle;
    }


    public String getTheme() {
        return theme;
    }


    public void changeToDefault(){
       fontSize=20;
       theme="default";
       fontStyle="default";
    }

}

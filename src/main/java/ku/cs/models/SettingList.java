package ku.cs.models;

import java.util.ArrayList;

public class SettingList {
    private ArrayList<Setting> settingList;
    public SettingList() {
        settingList = new ArrayList<>();
    }
    public void addSetting(String username){
        settingList.add(new Setting(username));
    }


}

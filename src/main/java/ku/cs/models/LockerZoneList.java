package ku.cs.models;

import java.util.ArrayList;

public class LockerZoneList {
    private ArrayList<LockerZone> lockerZoneList;

    public LockerZoneList() {
        lockerZoneList = new ArrayList<>();
    }

    public void addZone(String zoneName) {
        lockerZoneList.add(new LockerZone(zoneName));
    }

    public void setZoneName(String zoneName, String newZoneName) {
        for (LockerZone lockerZone : lockerZoneList) {
            if (lockerZone.getZoneName().equals(zoneName)) {
                lockerZone.setName(newZoneName);
            }
        }
    }

    public ArrayList<LockerZone> getZoneList() {return lockerZoneList;}

    public LockerZone findZoneByName(String zoneName) {
        for (LockerZone lockerZone : lockerZoneList) {
            if (lockerZone.getZoneName().equals(zoneName)) {
                return lockerZone;
            }
        }
        return null;
    }

}

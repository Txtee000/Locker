package ku.cs.models;

import java.util.ArrayList;
import java.util.concurrent.locks.Lock;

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
                lockerZone.setZoneName(newZoneName);
            }
        }
    }
    public void updateZone(LockerZone zone) {
        for (int i = 0; i < lockerZoneList.size(); i++) {
            if (lockerZoneList.get(i).getZoneName().equals(zone.getZoneName())) {
                lockerZoneList.set(i, zone);
                return;
            }
        }
    }

    public void setNewList(ArrayList<LockerZone> lockerZoneList) {
        this.lockerZoneList = lockerZoneList;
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

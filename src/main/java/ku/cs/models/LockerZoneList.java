package ku.cs.models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class LockerZoneList {
    private ArrayList<LockerZone> lockerZoneList;

    public LockerZoneList() {
        lockerZoneList = new ArrayList<>();
    }

    public void setNewList(ArrayList<LockerZone> lockerZoneList) {
        this.lockerZoneList = lockerZoneList;
    }

    public void addZone(String zoneName) {
        LockerZone existing = findZoneByName(zoneName);
        if (existing == null) {
            lockerZoneList.add(new LockerZone(zoneName.toLowerCase()));
        }

    }

    public boolean changeZoneName(String zoneName, String newZoneName) {
        if (findZoneByName(newZoneName) != null) {return false;}
        for (LockerZone lockerZone : lockerZoneList) {
            if (lockerZone.getZoneName().equals(zoneName)) {
                lockerZone.setZoneName(newZoneName);
                return true;
            }
        }
        return false;
    }

    public void removeZoneByName(String zoneName) {
        LockerZone existing = findZoneByName(zoneName);
        if (existing != null) {
            lockerZoneList.remove(existing);
        }
    }

    public ArrayList<LockerZone> getZoneList() {return lockerZoneList;}
    public LockerZone findZoneByName(String zoneName) {
        for (LockerZone lockerZone : lockerZoneList) {
            if (lockerZone.getZoneName().trim().equals(zoneName.trim())) {
                return lockerZone;
            }
        }
        return null;
    }

    public ArrayList<LockerZone> filterZoneByName(String zoneName) {
        ArrayList<LockerZone> filteredZoneList = new ArrayList<>();
        for (LockerZone lockerZone : lockerZoneList) {
            if (lockerZone.getZoneName().contains(zoneName)) {
                filteredZoneList.add(lockerZone);
            }
        }

        return filteredZoneList;
    }

    public boolean resetExpiredLockerAllZones(LocalDateTime now, DateTimeFormatter formatter) {
        boolean check = false;
        for (LockerZone lockerZone : lockerZoneList) {
            if(lockerZone.resetExpiredLocker(now, formatter)) {
                check = true;
            }
        }
        return check;
    }

}
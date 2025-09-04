package ku.cs.models;

import java.util.ArrayList;

public class StaffList {
    private ArrayList<Staff> staffList;
    public StaffList(){
        staffList = new ArrayList<>();
    }
    public void addStaff(String username, String firstName, String lastName, boolean firstTimeLogin){
        username = username.trim();
        firstName = firstName.trim();
        lastName = lastName.trim();

        if(!username.isEmpty() && !firstName.isEmpty() && !lastName.isEmpty()){
            Staff exits = findStaffListByUsername(username);
            if(exits == null){
                staffList.add(new Staff(username,firstName,lastName,firstTimeLogin));
            }
        }
    }
    public void setNewList(ArrayList<Staff> staffList) {
        this.staffList = staffList;
    }
    public Staff findStaffListByUsername(String username){
        for(Staff staff : staffList){
            if (staff.getUsername().equals(username)){
                return staff;
            }
        }
        return null;
    }
    public void changeFirstTimeLogin(String username){
        for(Staff staff : staffList){
            if (staff.getUsername().equals(username)){
                staff.setFirstTimeLogin();
            }
        }
    }
    public ArrayList<Staff> getStaffList(){
        return staffList;
    }
}

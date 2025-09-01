package ku.cs.models;

import java.util.ArrayList;

public class StaffList {
    private ArrayList<Staff> staffList;
    public StaffList(){
        staffList = new ArrayList<>();
    }
    public void addStaff(String username, String firstName, String lastName, String password){
        username = username.trim();
        firstName = firstName.trim();
        lastName = lastName.trim();
        password = password.trim();

        if(!username.isEmpty() && !firstName.isEmpty() && !lastName.isEmpty() && !password.isEmpty()){
            Staff exits = findStaffListByUsername(username);
            if(exits == null){
                staffList.add(new Staff(username,password,firstName,lastName));
            }
        }

    }
    public Staff findStaffListByUsername(String username){
        for(Staff staff : staffList){
            if (staff.getUsername().equals(username)){
                return staff;
            }
        }
        return null;
    }
    public ArrayList<Staff> getStaffList(){
        return staffList;
    }
}

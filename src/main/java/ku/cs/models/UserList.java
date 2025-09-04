package ku.cs.models;

import java.util.ArrayList;

public class UserList {
    private ArrayList<User> userList;
    public UserList() {
        userList = new ArrayList<>();
    }
    public void setNewList(ArrayList<User> userList) {
        this.userList = userList;
    }
    public void addUser(String username,String firstName,String lastName,String email,String phoneNumber){
        if(!username.equals("") && !firstName.equals("") && !lastName.equals("") && !email.equals("") && !phoneNumber.equals("")){
            User exit = findUserListByUsername(username);
            if(exit==null){
                userList.add(new User(username,firstName,lastName,email,phoneNumber));
            }
        }
    }

    public User findUserListByUsername(String username){
        for(User user:userList){
            if(user.getUsername().equals(username)){
                return user;
            }
        }
        return null;
    }

    public ArrayList<User> getUserList(){
        return userList;
    }


}
package ku.cs.services;

import ku.cs.models.User;
import ku.cs.models.UserList;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class UserListDatasource implements Datasource<UserList> {
    private String directoryName;
    private String fileName;

    public UserListDatasource(String directoryName, String fileName){
        this.directoryName = directoryName;
        this.fileName = fileName;
        checkFileIsExisted();
    }

    private void checkFileIsExisted() {
        File file = new File(directoryName);
        if (!file.exists()) {
            file.mkdirs();
        }
        String filePath = directoryName + File.separator + fileName;
        file = new File(filePath);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

public class UserListDatasource implements Datasource {
    @Override
    public void checkFileExist() {

    }

    @Override
    public UserList readData() {
        UserList students = new UserList();
        String filePath = directoryName + File.separator + fileName;
        File file = new File(filePath);
        FileInputStream fileInputStream = null;
        try {
            fileInputStream = new FileInputStream(file);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        InputStreamReader inputStreamReader = new InputStreamReader(
                fileInputStream,
                StandardCharsets.UTF_8
        );
        BufferedReader buffer = new BufferedReader(inputStreamReader);
        String line = "";
        try {
            while ((line = buffer.readLine()) != null) {
                if (line.equals("")) continue;

                String[] lineArray = line.split(",");
                String username = lineArray[0].trim();
                String password = lineArray[1].trim();
                String FirstName = lineArray[2].trim();
                String LastName = lineArray[3].trim();
                String email = lineArray[4].trim();
                String phoneNumber = lineArray[5].trim();
                students.addUser(username,password,FirstName,LastName,email,phoneNumber);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return students;
    }


    @Override
    public void writeData(UserList data) {
        String filePath = directoryName + File.separator + fileName;
        File file = new File(filePath);

        FileOutputStream fileOutputStream = null;
        try {
            fileOutputStream = new FileOutputStream(file);
        } catch (FileNotFoundException e) {

        }
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream, StandardCharsets.UTF_8);
        BufferedWriter buffer = new BufferedWriter(outputStreamWriter);

        try {
            for (User user : data.getUserList()) {
                String line = user.getUsername() +","+user.getPassword()+"," + user.getFirstName() + "," + user.getLastName() + "," + user.getEmail() + "," + user.getPhoneNumber();
                buffer.append(line);
                buffer.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                buffer.flush();
                buffer.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
package ku.cs.services;

import ku.cs.models.Staff;
import ku.cs.models.StaffList;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class StaffListDatasource implements Datasource<StaffList>{
    public static final String DIRECTORYNAME = "data";
    private final String FILENAME;
    public StaffListDatasource(String fileName) {
        this.FILENAME = fileName;
        checkFileExist();
    }
    public void checkFileExist() {
        File file = new File(DIRECTORYNAME);
        if (!file.exists()) {
            file.mkdir();
        }
        String filepath = DIRECTORYNAME + File.separator + FILENAME;
        file = new File(filepath);
        if (!file.exists()) {
            try{
                file.createNewFile();
            } catch (IOException e){
                throw new RuntimeException(e);
            }
        }
    }

    @Override
    public StaffList readData() {
        StaffList staffList = new StaffList();
        String filePath = DIRECTORYNAME + File.separator + FILENAME;
        File file = new File(filePath);

        FileInputStream fileInputStream = null;

        try{
            fileInputStream = new FileInputStream(file);
        }catch (FileNotFoundException e){
            throw new RuntimeException(e);
        }

        InputStreamReader inputStreamReader = new InputStreamReader(
                fileInputStream,
                StandardCharsets.UTF_8
        );
        BufferedReader buffer = new BufferedReader(inputStreamReader);
        String line = "";
        try{
            while((line = buffer.readLine()) != null){
                if(line.equals("")) continue;

                String[] data = line.split(",");

                String username = data[0].trim();
                String firstname = data[1].trim();
                String lastname = data[2].trim();
                String firstTimeLogin = data[4].trim();
                boolean firstTimeLoginBool = Boolean.parseBoolean(firstTimeLogin);


                staffList.addStaff(username, firstname, lastname, firstTimeLoginBool);
            }
        } catch (IOException e){
            throw new RuntimeException(e);
        }
        return staffList;
    }

    @Override
    public void writeData(StaffList staffList) {
        String filePath = DIRECTORYNAME + File.separator + FILENAME;
        File file = new File(filePath);

        FileOutputStream fileOutputStream = null;
        try{
            fileOutputStream = new FileOutputStream(file);
        }catch (FileNotFoundException e){
            throw new RuntimeException(e);
        }

        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(
                fileOutputStream,
                StandardCharsets.UTF_8
        );
        BufferedWriter buffer = new BufferedWriter(outputStreamWriter);
        try{
            for (Staff staff : staffList.getStaffList()) {
                String line = staff.getUsername() + "," + staff.getFirstName() + "," + staff.getLastName() + "," + staff.getZoneList() + "," + staff.isFirstTimeLogin() + "," + staff.getAccountStatus();
                buffer.append(line);
                buffer.append('\n');
            }
        }catch (IOException e){
            throw new RuntimeException(e);
        }finally {
            try{
                buffer.flush();
                buffer.close();
            }catch (IOException e){
                throw new RuntimeException(e);
            }
        }
    }
}

package ku.cs.services;

import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;
import jakarta.json.bind.JsonbConfig;
import ku.cs.models.Authentication;
import ku.cs.models.Staff;
import ku.cs.models.StaffList;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;

public class StaffListDatasource implements Datasource<StaffList>{
    private static final String DIRECTORYNAME = "data/accounts";
    private final String FILENAME;

    public StaffListDatasource(String FILENAME) {
        this.FILENAME = FILENAME;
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
        StaffList staffs = new StaffList();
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

        try{
            if (Files.size(file.toPath()) == 0){
                return staffs;
            }
        }catch (IOException e){
            throw new RuntimeException(e);
        }

        try (Jsonb jsonb = JsonbBuilder.create()) {  // read from json
            ArrayList<Staff> staffList = jsonb.fromJson(buffer, new ArrayList<Staff>() {}.getClass().getGenericSuperclass());
            staffs.setNewList(staffList);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

        return staffs;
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

        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream, StandardCharsets.UTF_8);
        BufferedWriter buffer = new BufferedWriter(outputStreamWriter);

        JsonbConfig config = new JsonbConfig().withFormatting(true);
        try (Jsonb jsonb = JsonbBuilder.create(config)) {
            jsonb.toJson(staffList.getStaffList(), buffer);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

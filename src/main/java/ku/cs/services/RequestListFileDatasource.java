package ku.cs.services;

import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;
import jakarta.json.bind.JsonbConfig;
import ku.cs.models.LockerZone;
import ku.cs.models.LockerZoneList;
import ku.cs.models.Request;
import ku.cs.models.RequestList;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;

public class RequestListFileDatasource implements Datasource<RequestList> {
    private static final String DIRECTORYNAME = "data/request-list";
    private final String FILENAME;
    public RequestListFileDatasource(String FILENAME) {
        this.FILENAME = FILENAME;
        checkFileExist();
    }
    @Override
    public void checkFileExist() {
        File file = new File(DIRECTORYNAME);
        if (!file.exists()) {
            file.mkdirs();
        }
        String filePath = DIRECTORYNAME + File.separator + FILENAME;
        file = new File(filePath);
        if (!file.exists()) {
            try{
                file.createNewFile();
            }catch (IOException e){
                throw new RuntimeException(e);
            }
        }
    }

    @Override
    public RequestList readData() {
         return null;
    }

    @Override
    public void writeData(RequestList data) {
        String filePath = DIRECTORYNAME + File.separator + FILENAME;
        File file = new File(filePath);
        FileOutputStream fileOutputStream = null;

        try {
            fileOutputStream = new FileOutputStream(file);
        } catch (FileNotFoundException e) {
            System.err.println(e.getMessage());
        }

        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream, StandardCharsets.UTF_8);
        BufferedWriter buffer = new BufferedWriter(outputStreamWriter);

        JsonbConfig config = new JsonbConfig().withFormatting(true);
        try (Jsonb jsonb = JsonbBuilder.create(config)) {
            jsonb.toJson(data.getRequestList(), buffer);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}

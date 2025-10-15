package ku.cs.services;

import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;
import jakarta.json.bind.JsonbConfig;
import ku.cs.models.*;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;

public class RequestListFileDataSource implements Datasource<RequestList> {
    private final String DIRECTORYNAME;
    private final String FILENAME;
    public RequestListFileDataSource() {
        this.DIRECTORYNAME = "data";
        this.FILENAME = "request-list.json";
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
        RequestList requestList = new RequestList();
        String filePath = DIRECTORYNAME + File.separator + FILENAME;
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


        try {  // check Is file empty or not
            if (Files.size(file.toPath()) == 0) {
                return requestList;
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        try (Jsonb jsonb = JsonbBuilder.create()) {  // read from json
            ArrayList<Request> requests = jsonb.fromJson(buffer, new ArrayList<Request>() {}.getClass().getGenericSuperclass());
            requestList.setNewList(requests);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

        return requestList;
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

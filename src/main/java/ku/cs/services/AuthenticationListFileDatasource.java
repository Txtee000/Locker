package ku.cs.services;

import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;
import jakarta.json.bind.JsonbConfig;
import ku.cs.models.Authentication;
import ku.cs.models.AuthenticationList;
import ku.cs.models.User;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;

public class AuthenticationListFileDatasource implements Datasource<AuthenticationList> {
    private static final String directoryName = "data/accounts";
    private final String fileName;

    public AuthenticationListFileDatasource(String fileName) {
        this.fileName = fileName;
        checkFileExist();
    }


    @Override
    public void checkFileExist() {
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

    @Override
    public AuthenticationList readData() {
        AuthenticationList authentications = new AuthenticationList();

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


        try {  // check Is file empty or not
            if (Files.size(file.toPath()) == 0) {
                return authentications;
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        try (Jsonb jsonb = JsonbBuilder.create()) {  // read from json
            ArrayList<Authentication> authenticationList = jsonb.fromJson(buffer, new ArrayList<Authentication>() {}.getClass().getGenericSuperclass());
            authentications.setNewList(authenticationList);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

        return authentications;
    }

    @Override
    public void writeData(AuthenticationList data) {
        String filePath = directoryName + File.separator + fileName;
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
            jsonb.toJson(data.getAuthenticationList(), buffer);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

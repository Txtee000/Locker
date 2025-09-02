package ku.cs.services;

import ku.cs.models.Authentication;
import ku.cs.models.AuthenticationList;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class AuthenticationListFileDatasource implements Datasource<AuthenticationList> {
    private static final String directoryName = "data";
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

        String line = "";

        try {
            while ((line = buffer.readLine()) != null) {
                if (line.equals("")) continue;

                String[] lineArray = line.split(",");
                String username = lineArray[0].trim();
                String password = lineArray[1].trim();
                String role = lineArray[2].trim();
                String lastLoginDate = lineArray[3].trim();
                String lastLoginTime = lineArray[4].trim();
                authentications.addAuthentication(username, password, role, lastLoginDate, lastLoginTime);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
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

        }
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream, StandardCharsets.UTF_8);
        BufferedWriter buffer = new BufferedWriter(outputStreamWriter);

        try {
            for (Authentication authentication : data.getAuthenticationList()) {
                String line = authentication.getUsername() + ","
                        + authentication.getPassword() + ","
                        + authentication.getRole() + ","
                        + authentication.getLastLoginDate() + ","
                        + authentication.getLastLoginTime();
                buffer.append(line);
                buffer.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                buffer.flush();
                buffer.close();
            }
            catch (IOException e){
                throw new RuntimeException(e);
            }
        }
    }
}

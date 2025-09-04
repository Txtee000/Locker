package ku.cs.services;

import jakarta.json.bind.Jsonb;
import jakarta.json.bind.JsonbBuilder;
import jakarta.json.bind.JsonbConfig;
import ku.cs.models.Account;
import ku.cs.models.AccountList;
import ku.cs.models.Authentication;
import ku.cs.models.AuthenticationList;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;

public class AdminListFileDatasource implements Datasource<AccountList> {
    private static final String DIRECTORYNAME = "data/accounts";
    private final String FILENAME;


    public AdminListFileDatasource(String FILENAME) {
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
            try {
                file.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @Override
    public AccountList readData() {
        AccountList accountList = new AccountList();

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
                return accountList;
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        try (Jsonb jsonb = JsonbBuilder.create()) {  // read from json
            ArrayList<Account> accounts = jsonb.fromJson(buffer, new ArrayList<Account>() {}.getClass().getGenericSuperclass());
            accountList.setNewList(accounts);
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }

        return accountList;
    }

    @Override
    public void writeData(AccountList data) {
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
            jsonb.toJson(data.getAccountList(), buffer);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

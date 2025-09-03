package ku.cs.services;

import ku.cs.models.SettingList;

import javax.sql.DataSource;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.SQLFeatureNotSupportedException;
import java.util.logging.Logger;

public class SettingListDatasource implements Datasource<SettingList> {

    @Override
    public void checkFileExist() {

    }
    @Override
    public SettingList readData() {
        return null;
    }


    @Override
    public void writeData(SettingList data) {

    }


}

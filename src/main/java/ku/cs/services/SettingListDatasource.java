package ku.cs.services;

import javax.sql.DataSource;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.SQLFeatureNotSupportedException;
import java.util.logging.Logger;

public class SettingListDatasource implements Datasource {

    @Override
    public void checkFileExist() {

    }

    @Override
    public Object readData() {
        return null;
    }

    @Override
    public void writeData(Object data) {

    }
}

package ku.cs.services;

import ku.cs.models.AuthenticationList;

public interface Datasource<T> {
    void checkFileExist();
    T readData();
    void writeData(T data);

}

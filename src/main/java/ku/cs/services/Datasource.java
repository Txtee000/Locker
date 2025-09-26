package ku.cs.services;


public interface Datasource<T> {
    void checkFileExist();
    T readData();
    void writeData(T data);

}

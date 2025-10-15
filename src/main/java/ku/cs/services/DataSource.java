package ku.cs.services;


public interface DataSource<T> {
    void checkFileExist();
    T readData();
    void writeData(T data);

}

package autum.com.users.business.user.persistance;


import java.io.File;

public interface PhotoStorageRepository {

    void put(String path, File tempFile);

    void delete(String path);
}
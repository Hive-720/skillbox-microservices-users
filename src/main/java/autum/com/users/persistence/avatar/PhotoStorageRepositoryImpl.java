package autum.com.users.persistence.avatar;

import autum.com.users.business.user.persistance.PhotoStorageRepository;
import autum.com.users.properties.PhotoStorageProperties;
import com.amazonaws.services.s3.AmazonS3;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.File;

@Slf4j
@Component
@AllArgsConstructor
public class PhotoStorageRepositoryImpl implements PhotoStorageRepository {

    private final AmazonS3 photoStorage;
    private final PhotoStorageProperties properties;

    @Override
    public void put(String path, File tempFile) {
        log.trace("Put file: path={}", path);
        photoStorage.putObject(properties.getBucket(), path, tempFile);
    }

    @Override
    //TODO если файла нет ошибка?
    public void delete(String path) {
        log.trace("Delete: path={}", path);
        photoStorage.deleteObject(properties.getBucket(), path);
    }
}
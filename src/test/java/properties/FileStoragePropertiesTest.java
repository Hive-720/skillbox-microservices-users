package properties;

import autum.com.users.properties.FileStorageProperties;
import com.amazonaws.Protocol;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class FileStoragePropertiesTest {

    @Test
    public void test() {

        var endpoint = "https://localhost:9000/";
        var externalHost = "https://localhost:9000/";
        var singer = "AWSS3V4SignerType";
        var accessKey = "sdfsdfr322fwfwe43";
        var secretKey = "wfsdfsdf23432dsaf";
        var region = "rus";
        var bucket = "user-photo";
        var protocol = Protocol.HTTPS;

        var prp = new FileStorageProperties();

        assertEquals(Protocol.HTTP, prp.getProtocol());

        prp.setEndpoint(endpoint);
        prp.setExternalHost(externalHost);
        prp.setSinger(singer);
        prp.setAccessKey(accessKey);
        prp.setSecretKey(secretKey);
        prp.setRegion(region);
        prp.setBucket(bucket);
        prp.setProtocol(protocol);

        assertEquals(endpoint, prp.getEndpoint());
        assertEquals(externalHost, prp.getExternalHost());
        assertEquals(singer, prp.getSinger());
        assertEquals(accessKey, prp.getAccessKey());
        assertEquals(secretKey, prp.getSecretKey());
        assertEquals(region, prp.getRegion());
        assertEquals(bucket, prp.getBucket());
        assertEquals(protocol, prp.getProtocol());

    }
}
package autum.com.users.config;

import autum.com.users.properties.PhotoStorageProperties;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.Protocol;
import com.amazonaws.auth.AWSStaticCredentialsProvider;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.client.builder.AwsClientBuilder;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3ClientBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PhotoStorageConfig {

    @Bean
    public AmazonS3 photoStorage(PhotoStorageProperties properties) {
        var basicCredentials = new BasicAWSCredentials(properties.getAccessKey(), properties.getSecretKey());
        var credentials = new AWSStaticCredentialsProvider(basicCredentials);
        var endpoint = new AwsClientBuilder.EndpointConfiguration(properties.getEndpoint(), properties.getRegion());
        var clientConfiguration = new ClientConfiguration();
        //TODO вынести в properties
        clientConfiguration.withProtocol(Protocol.HTTP);
        clientConfiguration.setSignerOverride(properties.getSinger());
        return AmazonS3ClientBuilder
                .standard()
                .withEndpointConfiguration(endpoint)
                .withPathStyleAccessEnabled(true)
                .withClientConfiguration(clientConfiguration)
                .withCredentials(credentials)
                .build();
    }
}

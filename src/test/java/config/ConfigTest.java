package config;

import autum.com.users.config.FileStorageConfig;
import autum.com.users.config.SwaggerConfig;
import autum.com.users.config.WebConfig;
import autum.com.users.config.security.SecurityConfig;
import autum.com.users.properties.FileStorageProperties;
import com.amazonaws.ClientConfiguration;
import com.amazonaws.Protocol;
import com.amazonaws.auth.AWSStaticCredentialsProvider;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.client.builder.AwsClientBuilder;
import com.amazonaws.services.s3.AmazonS3ClientBuilder;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.junit.jupiter.api.Test;
import org.springdoc.core.GroupedOpenApi;
import org.springframework.context.support.ResourceBundleMessageSource;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.web.filter.CommonsRequestLoggingFilter;
import org.springframework.web.servlet.i18n.AcceptHeaderLocaleResolver;

import java.nio.charset.StandardCharsets;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;


public class ConfigTest {

    //TODO сравнить данные
    @Test
    public void photoStorage() {
        var config = new FileStorageConfig();

        var endpoint = "https://localhost:9000/";
        var externalHost = "https://localhost:9000/";
        var singer = "AWSS3V4SignerType";
        var accessKey = "93hpjtUjLN6cjj3llgGr";
        var secretKey = "MsXfYeRX8vgBAGsKKtY9CpvZFJiyuc8aTvbMx1s2";
        var region = "rus";
        var bucket = "user-photo";
        var protocol = Protocol.HTTPS;

        var prp = new FileStorageProperties();

        prp.setEndpoint(endpoint);
        prp.setExternalHost(externalHost);
        prp.setSinger(singer);
        prp.setAccessKey(accessKey);
        prp.setSecretKey(secretKey);
        prp.setRegion(region);
        prp.setBucket(bucket);
        prp.setProtocol(protocol);

        var basicCredentials = new BasicAWSCredentials(accessKey, secretKey);
        var credentials = new AWSStaticCredentialsProvider(basicCredentials);
        var endpointObj = new AwsClientBuilder.EndpointConfiguration(endpoint, region);
        var clientConfiguration = new ClientConfiguration();
        clientConfiguration.withProtocol(protocol);
        clientConfiguration.setSignerOverride(singer);
        var expected = AmazonS3ClientBuilder
                .standard()
                .withEndpointConfiguration(endpointObj)
                .withPathStyleAccessEnabled(true)
                .withClientConfiguration(clientConfiguration)
                .withCredentials(credentials)
                .build();

        var result = config.photoStorage(prp);

        assertNotNull(result);
    }

    //TODO сравнить
    @Test
    public void api() {
        var swagger = new SwaggerConfig();

        var expected = GroupedOpenApi.builder()
                .group("USERS API")
                .addOpenApiCustomiser(openApi ->
                        openApi
                                .addSecurityItem(new SecurityRequirement().addList("Authorization"))
                                .getComponents()
                                .addSecuritySchemes("Authorization", new SecurityScheme()
                                        .in(SecurityScheme.In.HEADER)
                                        .type(SecurityScheme.Type.HTTP)
                                        .scheme("bearer")
                                        .name("JWT")
                                ))
                .pathsToMatch("/api/**")
                .build();

        var result = swagger.api();

        assertNotNull(result);
    }

    //TODO сравнить
    @Test
    public void messageSource() {
        var config = new WebConfig();

        var expected = new ResourceBundleMessageSource();
        expected.setBasenames("msg/exception_message");
        expected.setCacheSeconds(3600);
        expected.setDefaultEncoding(StandardCharsets.UTF_8.name());
        expected.setDefaultLocale(Locale.ENGLISH);
        expected.setUseCodeAsDefaultMessage(true);

        var result = config.messageSource();

        assertNotNull(result);
    }

    @Test
    public void localeResolver() {
        var config = new WebConfig();

        var expected = new AcceptHeaderLocaleResolver();
        expected.setDefaultLocale(Locale.ENGLISH);

        var result = config.localeResolver();

        assertEquals(expected.getDefaultLocale(), ((AcceptHeaderLocaleResolver) result).getDefaultLocale());
    }

    //TODO api сравнить
    @Test
    public void logFilter() {
        var config = new WebConfig();

        var filter = new CommonsRequestLoggingFilter();
        filter.setIncludeQueryString(true);
        filter.setIncludePayload(true);
        filter.setMaxPayloadLength(10000);
        filter.setIncludeHeaders(false);
        filter.setAfterMessagePrefix("REQUEST DATA: ");

        var result = config.logFilter();

        assertNotNull(result);
    }
}
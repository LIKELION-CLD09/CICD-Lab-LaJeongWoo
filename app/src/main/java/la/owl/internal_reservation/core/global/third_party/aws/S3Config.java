package la.owl.internal_reservation.core.global.third_party.aws;

import java.net.URI;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.S3Configuration;

/**
 * RustFS 설정
 */
@Configuration
public class S3Config {
  @Value("${app.storage.s3.endpoint}")
  private String endpoint;

  @Value("${app.storage.s3.access-key}")
  private String accessKey;

  @Value("${app.storage.s3.secret-key}")
  private String secretKey;

  @Value("${app.storage.s3.region}")
  private String region;

  @Value("${app.storage.s3.path-style-access}")
  private Boolean pathStyleAccess;

  @Bean
  public S3Client s3Client() {
    // 자격 증명
    StaticCredentialsProvider credentialsProvider = StaticCredentialsProvider.create(
        AwsBasicCredentials.create(accessKey, secretKey)
    );

    // S3 설정
    S3Configuration configuration = S3Configuration.builder()
        .pathStyleAccessEnabled(pathStyleAccess)
        .build();

    // S3 클라이언트 생성
    return S3Client.builder()
        .endpointOverride(URI.create(endpoint))
        .region(Region.of(region))
        .credentialsProvider(credentialsProvider)
        .serviceConfiguration(configuration)
        .build();
  }
}

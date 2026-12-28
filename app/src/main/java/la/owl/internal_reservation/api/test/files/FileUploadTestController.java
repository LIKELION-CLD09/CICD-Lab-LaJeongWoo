// package la.owl.internal_reservation.api.test.files;

// import java.io.IOException;
// import java.util.List;
// import java.util.Map;

// import org.springframework.beans.factory.annotation.Value;
// import org.springframework.http.HttpHeaders;
// import org.springframework.http.MediaType;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.GetMapping;
// import org.springframework.web.bind.annotation.PathVariable;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RequestParam;
// import org.springframework.web.bind.annotation.RestController;
// import org.springframework.web.multipart.MultipartFile;

// import com.github.f4b6a3.uuid.UuidCreator;

// import software.amazon.awssdk.core.ResponseBytes;
// import software.amazon.awssdk.core.sync.RequestBody;
// import software.amazon.awssdk.services.s3.S3Client;
// import software.amazon.awssdk.services.s3.model.GetObjectRequest;
// import software.amazon.awssdk.services.s3.model.GetObjectResponse;
// import software.amazon.awssdk.services.s3.model.ListObjectsV2Request;
// import software.amazon.awssdk.services.s3.model.PutObjectRequest;
// import software.amazon.awssdk.services.s3.model.S3Object;

// /**
// * Local Object Storage 정상 작동을 위한 테스트 컨트롤러
// *
// * 유지보수 X -> 추후 삭제 예정
// */
// @RestController
// @RequestMapping("/api/v1/files")
// public class FileUploadTestController {
// private final S3Client s3Client;
// private final String bucket;

// public FileUploadTestController(
// S3Client s3Client,

// @Value("${app.storage.s3.bucket}")
// String bucket
// ) {
// this.s3Client = s3Client;
// this.bucket = bucket;
// }

// @PostMapping(
// consumes = MediaType.MULTIPART_FORM_DATA_VALUE
// )
// public Map<String, String> upload(
// @RequestParam("file")
// MultipartFile file
// ) throws IOException {
// String fileKey = UuidCreator.getTimeOrderedEpoch().toString()
// + "-"
// + file.getOriginalFilename();

// // 파일 업로드 요청 생성
// PutObjectRequest putRequest = PutObjectRequest.builder()
// .bucket(bucket)
// .key(fileKey)
// .contentType(file.getContentType())
// .build();

// // 파일 업로드 요청 실행
// s3Client.putObject(
// putRequest,
// RequestBody.fromInputStream(
// file.getInputStream(),
// file.getSize()
// )
// );

// return Map.of(
// "bucket", bucket,
// "key", fileKey
// );
// }

// @GetMapping
// public List<String> list() {
// ListObjectsV2Request listRequest = ListObjectsV2Request.builder()
// .bucket(bucket)
// .build();

// return s3Client.listObjectsV2(listRequest)
// .contents()
// .stream()
// .map(S3Object::key)
// .toList();
// }

// @GetMapping("/{fileKey}")
// public ResponseEntity<byte[]> download(
// @PathVariable
// String fileKey
// ) {
// GetObjectRequest getRequest = GetObjectRequest.builder()
// .bucket(bucket)
// .key(fileKey)
// .build();

// ResponseBytes<GetObjectResponse> obj = s3Client.getObjectAsBytes(getRequest);

// String ct = obj.response().contentType();

// return ResponseEntity.ok()
// .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileKey
// + "\"")
// .contentType(
// ct != null
// ? MediaType.parseMediaType(ct)
// : MediaType.APPLICATION_OCTET_STREAM)
// .body(obj.asByteArray());
// }
// }

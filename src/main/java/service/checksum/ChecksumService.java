package service.checksum;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.security.NoSuchAlgorithmException;

public interface ChecksumService {
    String generateChecksum(MultipartFile file) throws NoSuchAlgorithmException, IOException;
}

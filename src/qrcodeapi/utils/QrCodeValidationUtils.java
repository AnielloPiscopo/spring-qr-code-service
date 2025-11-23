package qrcodeapi.utils;

import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import org.springframework.http.MediaType;
import qrcodeapi.exception.BadRequestException;

public class QrCodeValidationUtils {
    private QrCodeValidationUtils(){}
    public static MediaType getMediaType(String type){
        return switch (type.toLowerCase()) {
            case "png" -> MediaType.IMAGE_PNG;
            case "jpeg" -> MediaType.IMAGE_JPEG;
            case "gif" -> MediaType.IMAGE_GIF;
            default -> throw new BadRequestException("Only png, jpeg and gif image types are supported");
        };
    }

    public static ErrorCorrectionLevel getErrorCorrectionLevel(String correctionLevel){
        return switch (correctionLevel.toUpperCase()){
            case "L" -> ErrorCorrectionLevel.L;
            case "M" -> ErrorCorrectionLevel.M;
            case "Q" -> ErrorCorrectionLevel.Q;
            case "H" -> ErrorCorrectionLevel.H;
            default -> throw new BadRequestException("Permitted error correction levels are L, M, Q, H");
        };
    }
}

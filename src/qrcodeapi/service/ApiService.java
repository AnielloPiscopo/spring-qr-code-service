package qrcodeapi.service;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import qrcodeapi.exception.BadRequestException;
import qrcodeapi.pojo.model.QrCodeGenerationModel;
import qrcodeapi.utils.QrCodeValidationUtils;
import qrcodeapi.utils.LoggerUtils;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Map;

@Service
public class ApiService {
    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    public BufferedImage getBufferedImage(int size) {
        logger.info("{} - [PARAMS: size->{}",
                LoggerUtils.getStandardLoggerMsg("start", false), size);

        if (size < 150 || size > 350) throw new BadRequestException("Image size must be between 150 and 350 pixels");

        BufferedImage image = new BufferedImage(size, size, BufferedImage.TYPE_INT_RGB);

        Graphics2D g = image.createGraphics();

        g.setColor(Color.WHITE);
        g.fillRect(0, 0, size, size);
        g.dispose();

        logger.info("{} - [RESULT: image->{}",
                LoggerUtils.getStandardLoggerMsg("end", false), image);

        return image;
    }

    public QrCodeGenerationModel getAndGenerateQrCode(int size, String type, String contents , String correction) {
        logger.info("{} - [PARAMS: size->{} ; type->{} ; contents -> {} ; correction->{}",
                LoggerUtils.getStandardLoggerMsg("start", false),
                size, type, contents , correction);

        validate(contents, size);
        ErrorCorrectionLevel errorCorrectionLevel = QrCodeValidationUtils.getErrorCorrectionLevel(correction);
        MediaType mediaType = QrCodeValidationUtils.getMediaType(type);

        QRCodeWriter writer = new QRCodeWriter();
        Map<EncodeHintType, ?> hints = Map.of(EncodeHintType.ERROR_CORRECTION, errorCorrectionLevel);
        try {
            BitMatrix bitMatrix = writer.encode(contents, BarcodeFormat.QR_CODE, size, size , hints);
            BufferedImage bufferedImage = MatrixToImageWriter.toBufferedImage(bitMatrix);
            QrCodeGenerationModel qrCodeModel = new QrCodeGenerationModel(bufferedImage , mediaType);

            logger.info("{} - [RESULT: qrCode->{}",
                    LoggerUtils.getStandardLoggerMsg("end", false), qrCodeModel);
            return qrCodeModel;
        } catch (WriterException e) {
            throw new BadRequestException("Could not encode QR contents");
        }
    }

    private void validate(String contents, int size) {
        if (contents == null || contents.isBlank()) throw new BadRequestException("Contents cannot be null or blank");
        if (size < 150 || size > 350) throw new BadRequestException("Image size must be between 150 and 350 pixels");
    }
}

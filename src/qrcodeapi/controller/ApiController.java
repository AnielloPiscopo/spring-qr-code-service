package qrcodeapi.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import qrcodeapi.exception.BadRequestException;
import qrcodeapi.pojo.model.QrCodeGenerationModel;
import qrcodeapi.pojo.resource.ErrorResource;
import qrcodeapi.service.ApiService;
import qrcodeapi.utils.LoggerUtils;

import java.awt.image.BufferedImage;

@RestController
@RequestMapping("api")
public class ApiController {
    private final ApiService service;
    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    public ApiController(ApiService service) {
        this.service = service;
    }

    @RequestMapping("/health")
    public ResponseEntity<Void> getHealth() {
        return ResponseEntity.ok().build();
    }

    @RequestMapping("/qrcode")
    public ResponseEntity<?> getImage(
            @RequestParam(name = "size" , required = false , defaultValue = "250") int size,
            @RequestParam(name = "type" , required = false , defaultValue = "png") String type,
            @RequestParam(name="contents") String contents,
            @RequestParam(name="correction" , required = false , defaultValue = "L") String correction
    ) {
        try {
            logger.info("{} - [PARAMS: size->{} ; type->{} ; contents->{} ; correction->{}",
                    LoggerUtils.getStandardLoggerMsg("start", false),
                    size, type , contents , correction);

            QrCodeGenerationModel qrCodeModel = service.getAndGenerateQrCode(size , type , contents , correction);

            BufferedImage image = qrCodeModel.getImage();

            logger.info("{} - [RESULT: image->{}",
                    LoggerUtils.getStandardLoggerMsg("end", false), image);
            return ResponseEntity.ok().contentType(qrCodeModel.getMediaType()).body(image);
        } catch (BadRequestException e) {
            logger.error("{} - {}",
                    LoggerUtils.getStandardLoggerMsg("start" , true) , e.getMessage());
            ErrorResource errorResource = new ErrorResource();
            errorResource.setError(e.getMessage());

            logger.error("{} , {}" ,
                    LoggerUtils.getStandardLoggerMsg("end" , true) , errorResource.getError());

            return ResponseEntity.status(400).body(errorResource);
        }
    }
}

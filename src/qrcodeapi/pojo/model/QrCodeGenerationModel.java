package qrcodeapi.pojo.model;

import org.springframework.http.MediaType;

import java.awt.image.BufferedImage;

public class QrCodeGenerationModel {
    private BufferedImage image;
    private MediaType mediaType;

    public QrCodeGenerationModel() {
    }

    public QrCodeGenerationModel(BufferedImage image, MediaType mediaType) {
        this.image = image;
        this.mediaType = mediaType;
    }

    public BufferedImage getImage() {
        return image;
    }

    public void setImage(BufferedImage image) {
        this.image = image;
    }

    public MediaType getMediaType() {
        return mediaType;
    }

    public void setMediaType(MediaType mediaType) {
        this.mediaType = mediaType;
    }

    @Override
    public String toString() {
        return "QrCodeGenerationModel{" +
                "image=" + image +
                ", mediaType=" + mediaType +
                '}';
    }
}

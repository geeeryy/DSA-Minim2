package edu.upc.dsa.domain.to;

/** Un vídeo de soporte (GET /media). */
public class VideoTO {
    private String video;
    private String description;

    public VideoTO() {
    }

    public VideoTO(String video, String description) {
        this.video = video;
        this.description = description;
    }

    public String getVideo() { return video; }
    public void setVideo(String video) { this.video = video; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}

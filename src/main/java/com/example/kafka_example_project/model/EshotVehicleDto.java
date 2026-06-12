package com.example.kafka_example_project.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class EshotVehicleDto {

    // JSON'daki "OtobusId" alanını bu değişkene eşle diyoruz
    @JsonProperty("OtobusId")
    private int otobusId;

    @JsonProperty("Yon")
    private int yon;

    @JsonProperty("KoorX")
    private String koorX; // Belediyeden virgüllü String geliyor, şimdilik String alıyoruz

    @JsonProperty("KoorY")
    private String koorY;

    // Boş Constructor (Jackson kütüphanesinin çalışması için şarttır)
    public EshotVehicleDto() {
    }

    // Getter ve Setter'lar
    public int getOtobusId() {
        return otobusId;
    }

    public void setOtobusId(int otobusId) {
        this.otobusId = otobusId;
    }

    public int getYon() {
        return yon;
    }

    public void setYon(int yon) {
        this.yon = yon;
    }

    public String getKoorX() {
        return koorX;
    }

    public void setKoorX(String koorX) {
        this.koorX = koorX;
    }

    public String getKoorY() {
        return koorY;
    }

    public void setKoorY(String koorY) {
        this.koorY = koorY;
    }
}

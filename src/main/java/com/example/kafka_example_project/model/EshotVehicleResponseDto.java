package com.example.kafka_example_project.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class EshotVehicleResponseDto {

    // JSON'daki o büyük "[ ... ]" listesini bu Java listesine eşliyoruz
    @JsonProperty("HatOtobusKonumlari")
    private List<EshotVehicleDto> hatOtobusKonumlari;

    @JsonProperty("HataVarMi")
    private boolean hataVarMi;

    public List<EshotVehicleDto> getHatOtobusKonumlari() {
        return hatOtobusKonumlari;
    }

    public void setHatOtobusKonumlari(List<EshotVehicleDto> hatOtobusKonumlari) {
        this.hatOtobusKonumlari = hatOtobusKonumlari;
    }

    public boolean isHataVarMi() {
        return hataVarMi;
    }

    public void setHataVarMi(boolean hataVarMi) {
        this.hataVarMi = hataVarMi;
    }
}

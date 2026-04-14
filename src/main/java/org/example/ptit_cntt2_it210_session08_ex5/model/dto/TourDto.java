package org.example.ptit_cntt2_it210_session08_ex5.model.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import org.example.ptit_cntt2_it210_session08_ex5.custom_validator.DateValid;
import org.example.ptit_cntt2_it210_session08_ex5.custom_validator.PriceValid;
import org.example.ptit_cntt2_it210_session08_ex5.custom_validator.TourCodeValid;

import java.time.LocalDate;

@PriceValid
@DateValid
public class TourDto {
    @NotBlank(message = "Mã không được trống")
    @TourCodeValid
    private String tourCode;

    @Positive(message = "Giá phải lớn hơn 0")
    private double adultPrice;

    @Positive(message = "Giá phải lớn hơn 0")
    private double childPrice;

    @FutureOrPresent
    private LocalDate startDate;

    private LocalDate endDate;


    public TourDto() {
    }

    public TourDto(String tourCode, double adultPrice, double childPrice, LocalDate startDate, LocalDate endDate) {
        this.tourCode = tourCode;
        this.adultPrice = adultPrice;
        this.childPrice = childPrice;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public String getTourCode() {
        return tourCode;
    }

    public void setTourCode(String tourCode) {
        this.tourCode = tourCode;
    }

    public double getAdultPrice() {
        return adultPrice;
    }

    public void setAdultPrice(double adultPrice) {
        this.adultPrice = adultPrice;
    }

    public double getChildPrice() {
        return childPrice;
    }

    public void setChildPrice(double childPrice) {
        this.childPrice = childPrice;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
}

package com.gmail.deniska1406sme.test_task_4.dto;

import java.time.LocalDate;

public class DailyCountDTO {

    private LocalDate date;
    private Long count;

    public DailyCountDTO(LocalDate date, Long count) {
        this.date = date;
        this.count = count;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public Long getCount() {
        return count;
    }

    public void setCount(Long count) {
        this.count = count;
    }

    @Override
    public String toString() {
        return "DailyCountDTO{" +
                "date=" + date +
                ", count=" + count +
                '}';
    }
}

package entities;

import java.util.Date;

public class HourContract {

    private Date date;
    private Double valuePerHour;
    private Integer hours;

    public HourContract() {
    }

    public HourContract(Date date, Double valuePerHour, Integer hours) {
        this.date = date;
        this.valuePerHour = valuePerHour;
        this.hours = hours;
    }

    public Date getDate() {
        return date;
    }

    public HourContract setDate(Date date) {
        this.date = date;
        return this;
    }

    public Double getValuePerHour() {
        return valuePerHour;
    }

    public HourContract setValuePerHour(Double valuePerHour) {
        this.valuePerHour = valuePerHour;
        return this;
    }

    public Integer getHours() {
        return hours;
    }

    public HourContract setHours(Integer hours) {
        this.hours = hours;
        return this;
    }

    public Double totalValue(){
        return valuePerHour * hours;
    }
}

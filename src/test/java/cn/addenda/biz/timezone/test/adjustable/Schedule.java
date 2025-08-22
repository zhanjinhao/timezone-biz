package cn.addenda.biz.timezone.test.adjustable;

import cn.addenda.biz.timezone.adjustable.TimeZoneAdjustableSchedule;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;
import java.time.LocalTime;

@Setter
@Getter
@ToString
public class Schedule implements TimeZoneAdjustableSchedule {

  private String timeZone;

  private LocalDate startDate;

  private LocalDate endDate;

  private LocalTime departureTime;

  private LocalTime arrivalTime;

  private String weekSchedule;


  // ---------------
  //  时区转换的实现
  // ---------------

  @Override
  public String _getTimeZone() {
    return getTimeZone();
  }

  @Override
  public LocalDate _getStartDate() {
    return getStartDate();
  }

  @Override
  public void _setStartDate(LocalDate startDate) {
    setStartDate(startDate);
  }

  @Override
  public LocalDate _getEndDate() {
    return getEndDate();
  }

  @Override
  public void _setEndDate(LocalDate endDate) {
    setEndDate(endDate);
  }

  @Override
  public LocalTime _getDepartureTime() {
    return getDepartureTime();
  }

  @Override
  public void _setDepartureTime(LocalTime departureTime) {
    setDepartureTime(departureTime);
  }

  @Override
  public LocalTime _getArrivalTime() {
    return getArrivalTime();
  }

  @Override
  public void _setArrivalTime(LocalTime arrivalTime) {
    setArrivalTime(arrivalTime);
  }

  @Override
  public String _getWeekSchedule() {
    return getWeekSchedule();
  }

  @Override
  public void _setWeekSchedule(String weekSchedule) {
    setWeekSchedule(weekSchedule);
  }

}

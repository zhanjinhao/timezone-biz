package cn.addenda.biz.timezone.adjustable;

import cn.addenda.component.base.datetime.TimeZoneUtils;
import cn.addenda.component.base.datetime.WeekScheduleUtils;

import java.time.LocalDate;
import java.time.LocalTime;

public interface TimeZoneAdjustableFlight extends TimeZoneAdjustable {

  String _getTimeZone();

  LocalDate _getFlightDate();

  void _setFlightDate(LocalDate flightDate);

  LocalTime _getDepartureTime();

  void _setDepartureTime(LocalTime departureTime);

  LocalTime _getArrivalTime();

  void _setArrivalTime(LocalTime arrivalTime);

  String _getWeekSchedule();

  void _setWeekSchedule(String weekSchedule);

  @Override
  default void adjustTo(String targetTimeZone) {
    String sourceTimeZone = _getTimeZone();
    int offset = TimeZoneUtils.timeZoneOffset(sourceTimeZone, targetTimeZone, _getDepartureTime());
    _setFlightDate(_getFlightDate().plusDays(offset));
    _setWeekSchedule(WeekScheduleUtils.convertWeekSchedule(_getWeekSchedule(), offset));
    _setDepartureTime(TimeZoneUtils.convertLocalTime(sourceTimeZone, targetTimeZone, _getDepartureTime()));
    _setArrivalTime(TimeZoneUtils.convertLocalTime(sourceTimeZone, targetTimeZone, _getArrivalTime()));
  }

  @Override
  default void adjustFrom(String sourceTimeZone) {
    String targetTimeZone = _getTimeZone();
    int offset = TimeZoneUtils.timeZoneOffset(sourceTimeZone, targetTimeZone, _getDepartureTime());
    _setFlightDate(_getFlightDate().plusDays(offset));
    _setWeekSchedule(WeekScheduleUtils.convertWeekSchedule(_getWeekSchedule(), offset));
    _setDepartureTime(TimeZoneUtils.convertLocalTime(sourceTimeZone, targetTimeZone, _getDepartureTime()));
    _setArrivalTime(TimeZoneUtils.convertLocalTime(sourceTimeZone, targetTimeZone, _getArrivalTime()));
  }

}

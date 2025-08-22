package cn.addenda.biz.timezone.test.adjustable;

import cn.addenda.component.base.jackson.util.JacksonUtils;
import org.junit.Test;

import java.time.LocalDate;
import java.time.LocalTime;

import static cn.addenda.component.base.datetime.TimeZoneUtils.TIME_ZONE_PEK;
import static cn.addenda.component.base.datetime.TimeZoneUtils.TIME_ZONE_UTC;
import static org.junit.Assert.assertEquals;

public class TimeZoneAdjustableFlightTest {

  @Test
  public void testFlight() {
    Flight flight = new Flight();

    flight.setTimeZone(TIME_ZONE_PEK);
    flight.setFlightDate(LocalDate.of(2025, 2, 2));
    flight.setDepartureTime(LocalTime.of(12, 30));
    flight.setArrivalTime(LocalTime.of(14, 59));
    flight.setWeekSchedule("7");


    System.out.println(JacksonUtils.toStr(flight));
    flight.adjustTo(TIME_ZONE_UTC);
    System.out.println(JacksonUtils.toStr(flight));
    flight.adjustFrom(TIME_ZONE_UTC);
    System.out.println(JacksonUtils.toStr(flight));
  }

  public Flight of() {
    Flight flight = new Flight();
    flight.setTimeZone(TIME_ZONE_UTC);
    flight.setFlightDate(LocalDate.of(2025, 1, 5));
    flight.setDepartureTime(LocalTime.of(12, 0));
    flight.setArrivalTime(LocalTime.of(14, 0));
    flight.setWeekSchedule("1");
    return flight;
  }

  @Test
  public void testAdjustTo_SameTimeZone() {
    Flight flight = of();
    flight.adjustTo(TIME_ZONE_UTC);

    assertEquals(LocalDate.of(2025, 1, 5), flight.getFlightDate());
    assertEquals(LocalTime.of(12, 0), flight.getDepartureTime());
    assertEquals(LocalTime.of(14, 0), flight.getArrivalTime());
    assertEquals("1", flight.getWeekSchedule());
  }

  @Test
  public void testAdjustTo_UTC_to_PEK() {
    Flight flight = of();
    flight.adjustTo(TIME_ZONE_PEK);

    assertEquals(LocalDate.of(2025, 1, 5), flight.getFlightDate());
    assertEquals(LocalTime.of(20, 0), flight.getDepartureTime());
    assertEquals(LocalTime.of(22, 0), flight.getArrivalTime());
    assertEquals("1", flight.getWeekSchedule());
  }

  @Test
  public void testAdjustTo_UTC_to_HNL() {
    Flight flight = of();
    flight.adjustTo("-12:00"); // UTC-10

    assertEquals(LocalDate.of(2025, 1, 5), flight.getFlightDate());
    assertEquals(LocalTime.of(0, 0), flight.getDepartureTime());
    assertEquals(LocalTime.of(2, 0), flight.getArrivalTime());
    assertEquals("1", flight.getWeekSchedule());
  }

  @Test
  public void testAdjustTo_UTC_to_HNL2() {
    Flight flight = new Flight();
    flight.setTimeZone(TIME_ZONE_UTC);
    flight.setFlightDate(LocalDate.of(2025, 1, 5));
    flight.setDepartureTime(LocalTime.of(10, 0));
    flight.setArrivalTime(LocalTime.of(12, 0));
    flight.setWeekSchedule("1");

    flight.adjustTo("-12:00"); // UTC-10

    assertEquals(LocalDate.of(2025, 1, 4), flight.getFlightDate());
    assertEquals(LocalTime.of(22, 0), flight.getDepartureTime());
    assertEquals(LocalTime.of(0, 0), flight.getArrivalTime());
    assertEquals("7", flight.getWeekSchedule());
  }

  @Test
  public void testAdjustTo_CrossMonth() {
    Flight flight = new Flight();
    flight.setTimeZone(TIME_ZONE_UTC);
    flight.setFlightDate(LocalDate.of(2025, 1, 1));
    flight.setDepartureTime(LocalTime.of(0, 1));
    flight.setArrivalTime(LocalTime.of(2, 0));
    flight.setWeekSchedule("1");

    flight.adjustTo("-10:00");

    assertEquals(LocalDate.of(2024, 12, 31), flight.getFlightDate());
    assertEquals(LocalTime.of(14, 1), flight.getDepartureTime());
    assertEquals(LocalTime.of(16, 0), flight.getArrivalTime());
    assertEquals("7", flight.getWeekSchedule());
  }

  @Test
  public void testAdjustTo_CrossYear() {
    Flight flight = new Flight();
    flight.setTimeZone(TIME_ZONE_UTC);
    flight.setFlightDate(LocalDate.of(2024, 12, 31));
    flight.setDepartureTime(LocalTime.of(22, 1));
    flight.setArrivalTime(LocalTime.of(23, 0));
    flight.setWeekSchedule("1");

    flight.adjustTo("+12:00"); // UTC+13

    assertEquals(LocalDate.of(2025, 1, 1), flight.getFlightDate());
    assertEquals(LocalTime.of(10, 1), flight.getDepartureTime());
    assertEquals("2", flight.getWeekSchedule());
  }

  @Test
  public void testAdjustFrom_PEK_to_UTC() {
    Flight flight = new Flight();
    flight.setTimeZone(TIME_ZONE_PEK);
    flight.setFlightDate(LocalDate.of(2025, 1, 5));
    flight.setDepartureTime(LocalTime.of(20, 0));
    flight.setArrivalTime(LocalTime.of(22, 0));
    flight.setWeekSchedule("1");

    flight.adjustTo(TIME_ZONE_UTC); // 源时区是 PEK，目标是 UTC

    assertEquals(LocalDate.of(2025, 1, 5), flight.getFlightDate());
    assertEquals(LocalTime.of(12, 0), flight.getDepartureTime());
    assertEquals(LocalTime.of(14, 0), flight.getArrivalTime());
    assertEquals("1", flight.getWeekSchedule());
  }

  @Test
  public void testAdjustFrom_PEK_to_UTC2() {
    Flight flight = new Flight();
    flight.setTimeZone(TIME_ZONE_PEK);
    flight.setFlightDate(LocalDate.of(2025, 1, 5));
    flight.setDepartureTime(LocalTime.of(2, 0));
    flight.setArrivalTime(LocalTime.of(3, 0));
    flight.setWeekSchedule("1");

    flight.adjustTo(TIME_ZONE_UTC); // 源时区是 PEK，目标是 UTC

    assertEquals(LocalDate.of(2025, 1, 4), flight.getFlightDate());
    assertEquals(LocalTime.of(18, 0), flight.getDepartureTime());
    assertEquals(LocalTime.of(19, 0), flight.getArrivalTime());
    assertEquals("7", flight.getWeekSchedule());
  }

  @Test
  public void testAdjustFrom_HNL_to_UTC() {
    Flight flight = new Flight();
    flight.setTimeZone("+10:00");
    flight.setFlightDate(LocalDate.of(2025, 1, 4));
    flight.setDepartureTime(LocalTime.of(2, 0));
    flight.setArrivalTime(LocalTime.of(4, 0));
    flight.setWeekSchedule("1");

    flight.adjustFrom(TIME_ZONE_UTC); // 源是 HNL，目标是 UTC

    assertEquals(LocalDate.of(2025, 1, 4), flight.getFlightDate());
    assertEquals(LocalTime.of(12, 0), flight.getDepartureTime());
    assertEquals(LocalTime.of(14, 0), flight.getArrivalTime());
    assertEquals("1", flight.getWeekSchedule());
  }

  @Test
  public void testAdjustFrom_HNL_to_UTC2() {
    Flight flight = new Flight();
    flight.setTimeZone("+10:00");
    flight.setFlightDate(LocalDate.of(2025, 1, 4));
    flight.setDepartureTime(LocalTime.of(22, 0));
    flight.setArrivalTime(LocalTime.of(23, 0));
    flight.setWeekSchedule("1");

    flight.adjustFrom(TIME_ZONE_UTC); // 源是 HNL，目标是 UTC

    assertEquals(LocalDate.of(2025, 1, 5), flight.getFlightDate());
    assertEquals(LocalTime.of(8, 0), flight.getDepartureTime());
    assertEquals(LocalTime.of(9, 0), flight.getArrivalTime());
    assertEquals("2", flight.getWeekSchedule());
  }

  @Test(expected = IllegalArgumentException.class)
  public void testAdjustTo_NullTargetZone() {
    Flight flight = of();
    flight.adjustTo(null);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testAdjustTo_InvalidTargetZone() {
    Flight flight = of();
    flight.adjustTo("Invalid/Zone");
  }

  @Test(expected = IllegalArgumentException.class)
  public void testAdjustFrom_NullSourceZone() {
    Flight flight = of();
    flight.adjustFrom(null);
  }

  @Test(expected = IllegalArgumentException.class)
  public void testAdjustFrom_InvalidSourceZone() {
    Flight flight = of();
    flight.adjustFrom("Invalid/Zone");
  }

}

package cn.addenda.biz.timezone.adjustable;

public interface TimeZoneAdjustable {

  /**
   * 将当前对象时间字段的值转为目标时区。仅当时间字段的值匹配时区字段的值时，可调用此方法。
   */
  void adjustTo(String targetTimeZone);

  /**
   * 将当前对象时间字段的值转为与时区字段匹配。仅当时间字段的值属于确定时区时，可调用此方法。
   */
  void adjustFrom(String sourceTimeZone);

}

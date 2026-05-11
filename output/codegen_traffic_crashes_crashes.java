// ORM class for table 'traffic_crashes_crashes'
// WARNING: This class is AUTO-GENERATED. Modify at your own risk.
//
// Debug information:
// Generated date: Mon May 11 13:34:21 MSK 2026
// For connector: org.apache.sqoop.manager.PostgresqlManager
import org.apache.hadoop.io.BytesWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.io.Writable;
import org.apache.hadoop.mapred.lib.db.DBWritable;
import org.apache.sqoop.lib.JdbcWritableBridge;
import org.apache.sqoop.lib.DelimiterSet;
import org.apache.sqoop.lib.FieldFormatter;
import org.apache.sqoop.lib.RecordParser;
import org.apache.sqoop.lib.BooleanParser;
import org.apache.sqoop.lib.BlobRef;
import org.apache.sqoop.lib.ClobRef;
import org.apache.sqoop.lib.LargeObjectLoader;
import org.apache.sqoop.lib.SqoopRecord;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class codegen_traffic_crashes_crashes extends SqoopRecord  implements DBWritable, Writable {
  private final int PROTOCOL_VERSION = 3;
  public int getClassFormatVersion() { return PROTOCOL_VERSION; }
  public static interface FieldSetterCommand {    void setField(Object value);  }  protected ResultSet __cur_result_set;
  private Map<String, FieldSetterCommand> setters = new HashMap<String, FieldSetterCommand>();
  private void init0() {
    setters.put("crash_record_id", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.crash_record_id = (String)value;
      }
    });
    setters.put("crash_date_est_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.crash_date_est_i = (String)value;
      }
    });
    setters.put("crash_date", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.crash_date = (java.sql.Timestamp)value;
      }
    });
    setters.put("posted_speed_limit", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.posted_speed_limit = (Integer)value;
      }
    });
    setters.put("traffic_control_device", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.traffic_control_device = (String)value;
      }
    });
    setters.put("device_condition", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.device_condition = (String)value;
      }
    });
    setters.put("weather_condition", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.weather_condition = (String)value;
      }
    });
    setters.put("lighting_condition", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.lighting_condition = (String)value;
      }
    });
    setters.put("first_crash_type", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.first_crash_type = (String)value;
      }
    });
    setters.put("trafficway_type", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.trafficway_type = (String)value;
      }
    });
    setters.put("lane_cnt", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.lane_cnt = (Integer)value;
      }
    });
    setters.put("alignment", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.alignment = (String)value;
      }
    });
    setters.put("roadway_surface_cond", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.roadway_surface_cond = (String)value;
      }
    });
    setters.put("road_defect", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.road_defect = (String)value;
      }
    });
    setters.put("report_type", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.report_type = (String)value;
      }
    });
    setters.put("crash_type", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.crash_type = (String)value;
      }
    });
    setters.put("intersection_related_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.intersection_related_i = (String)value;
      }
    });
    setters.put("not_right_of_way_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.not_right_of_way_i = (String)value;
      }
    });
    setters.put("hit_and_run_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.hit_and_run_i = (String)value;
      }
    });
    setters.put("damage", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.damage = (String)value;
      }
    });
    setters.put("date_police_notified", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.date_police_notified = (java.sql.Timestamp)value;
      }
    });
    setters.put("prim_contributory_cause", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.prim_contributory_cause = (String)value;
      }
    });
    setters.put("sec_contributory_cause", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.sec_contributory_cause = (String)value;
      }
    });
    setters.put("street_no", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.street_no = (Integer)value;
      }
    });
    setters.put("street_direction", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.street_direction = (String)value;
      }
    });
    setters.put("street_name", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.street_name = (String)value;
      }
    });
    setters.put("beat_of_occurrence", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.beat_of_occurrence = (Integer)value;
      }
    });
    setters.put("photos_taken_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.photos_taken_i = (String)value;
      }
    });
    setters.put("statements_taken_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.statements_taken_i = (String)value;
      }
    });
    setters.put("dooring_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.dooring_i = (String)value;
      }
    });
    setters.put("work_zone_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.work_zone_i = (String)value;
      }
    });
    setters.put("work_zone_type", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.work_zone_type = (String)value;
      }
    });
    setters.put("workers_present_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.workers_present_i = (String)value;
      }
    });
    setters.put("num_units", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.num_units = (Integer)value;
      }
    });
    setters.put("most_severe_injury", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.most_severe_injury = (String)value;
      }
    });
    setters.put("injuries_total", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.injuries_total = (Integer)value;
      }
    });
    setters.put("injuries_fatal", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.injuries_fatal = (Integer)value;
      }
    });
    setters.put("injuries_incapacitating", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.injuries_incapacitating = (Integer)value;
      }
    });
    setters.put("injuries_non_incapacitating", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.injuries_non_incapacitating = (Integer)value;
      }
    });
    setters.put("injuries_reported_not_evident", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.injuries_reported_not_evident = (Integer)value;
      }
    });
    setters.put("injuries_no_indication", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.injuries_no_indication = (Integer)value;
      }
    });
    setters.put("injuries_unknown", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.injuries_unknown = (Integer)value;
      }
    });
    setters.put("crash_hour", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.crash_hour = (Integer)value;
      }
    });
    setters.put("crash_day_of_week", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.crash_day_of_week = (Integer)value;
      }
    });
    setters.put("crash_month", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.crash_month = (Integer)value;
      }
    });
    setters.put("latitude", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.latitude = (java.math.BigDecimal)value;
      }
    });
    setters.put("longitude", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.longitude = (java.math.BigDecimal)value;
      }
    });
    setters.put("location", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_crashes.this.location = (String)value;
      }
    });
  }
  public codegen_traffic_crashes_crashes() {
    init0();
  }
  private String crash_record_id;
  public String get_crash_record_id() {
    return crash_record_id;
  }
  public void set_crash_record_id(String crash_record_id) {
    this.crash_record_id = crash_record_id;
  }
  public codegen_traffic_crashes_crashes with_crash_record_id(String crash_record_id) {
    this.crash_record_id = crash_record_id;
    return this;
  }
  private String crash_date_est_i;
  public String get_crash_date_est_i() {
    return crash_date_est_i;
  }
  public void set_crash_date_est_i(String crash_date_est_i) {
    this.crash_date_est_i = crash_date_est_i;
  }
  public codegen_traffic_crashes_crashes with_crash_date_est_i(String crash_date_est_i) {
    this.crash_date_est_i = crash_date_est_i;
    return this;
  }
  private java.sql.Timestamp crash_date;
  public java.sql.Timestamp get_crash_date() {
    return crash_date;
  }
  public void set_crash_date(java.sql.Timestamp crash_date) {
    this.crash_date = crash_date;
  }
  public codegen_traffic_crashes_crashes with_crash_date(java.sql.Timestamp crash_date) {
    this.crash_date = crash_date;
    return this;
  }
  private Integer posted_speed_limit;
  public Integer get_posted_speed_limit() {
    return posted_speed_limit;
  }
  public void set_posted_speed_limit(Integer posted_speed_limit) {
    this.posted_speed_limit = posted_speed_limit;
  }
  public codegen_traffic_crashes_crashes with_posted_speed_limit(Integer posted_speed_limit) {
    this.posted_speed_limit = posted_speed_limit;
    return this;
  }
  private String traffic_control_device;
  public String get_traffic_control_device() {
    return traffic_control_device;
  }
  public void set_traffic_control_device(String traffic_control_device) {
    this.traffic_control_device = traffic_control_device;
  }
  public codegen_traffic_crashes_crashes with_traffic_control_device(String traffic_control_device) {
    this.traffic_control_device = traffic_control_device;
    return this;
  }
  private String device_condition;
  public String get_device_condition() {
    return device_condition;
  }
  public void set_device_condition(String device_condition) {
    this.device_condition = device_condition;
  }
  public codegen_traffic_crashes_crashes with_device_condition(String device_condition) {
    this.device_condition = device_condition;
    return this;
  }
  private String weather_condition;
  public String get_weather_condition() {
    return weather_condition;
  }
  public void set_weather_condition(String weather_condition) {
    this.weather_condition = weather_condition;
  }
  public codegen_traffic_crashes_crashes with_weather_condition(String weather_condition) {
    this.weather_condition = weather_condition;
    return this;
  }
  private String lighting_condition;
  public String get_lighting_condition() {
    return lighting_condition;
  }
  public void set_lighting_condition(String lighting_condition) {
    this.lighting_condition = lighting_condition;
  }
  public codegen_traffic_crashes_crashes with_lighting_condition(String lighting_condition) {
    this.lighting_condition = lighting_condition;
    return this;
  }
  private String first_crash_type;
  public String get_first_crash_type() {
    return first_crash_type;
  }
  public void set_first_crash_type(String first_crash_type) {
    this.first_crash_type = first_crash_type;
  }
  public codegen_traffic_crashes_crashes with_first_crash_type(String first_crash_type) {
    this.first_crash_type = first_crash_type;
    return this;
  }
  private String trafficway_type;
  public String get_trafficway_type() {
    return trafficway_type;
  }
  public void set_trafficway_type(String trafficway_type) {
    this.trafficway_type = trafficway_type;
  }
  public codegen_traffic_crashes_crashes with_trafficway_type(String trafficway_type) {
    this.trafficway_type = trafficway_type;
    return this;
  }
  private Integer lane_cnt;
  public Integer get_lane_cnt() {
    return lane_cnt;
  }
  public void set_lane_cnt(Integer lane_cnt) {
    this.lane_cnt = lane_cnt;
  }
  public codegen_traffic_crashes_crashes with_lane_cnt(Integer lane_cnt) {
    this.lane_cnt = lane_cnt;
    return this;
  }
  private String alignment;
  public String get_alignment() {
    return alignment;
  }
  public void set_alignment(String alignment) {
    this.alignment = alignment;
  }
  public codegen_traffic_crashes_crashes with_alignment(String alignment) {
    this.alignment = alignment;
    return this;
  }
  private String roadway_surface_cond;
  public String get_roadway_surface_cond() {
    return roadway_surface_cond;
  }
  public void set_roadway_surface_cond(String roadway_surface_cond) {
    this.roadway_surface_cond = roadway_surface_cond;
  }
  public codegen_traffic_crashes_crashes with_roadway_surface_cond(String roadway_surface_cond) {
    this.roadway_surface_cond = roadway_surface_cond;
    return this;
  }
  private String road_defect;
  public String get_road_defect() {
    return road_defect;
  }
  public void set_road_defect(String road_defect) {
    this.road_defect = road_defect;
  }
  public codegen_traffic_crashes_crashes with_road_defect(String road_defect) {
    this.road_defect = road_defect;
    return this;
  }
  private String report_type;
  public String get_report_type() {
    return report_type;
  }
  public void set_report_type(String report_type) {
    this.report_type = report_type;
  }
  public codegen_traffic_crashes_crashes with_report_type(String report_type) {
    this.report_type = report_type;
    return this;
  }
  private String crash_type;
  public String get_crash_type() {
    return crash_type;
  }
  public void set_crash_type(String crash_type) {
    this.crash_type = crash_type;
  }
  public codegen_traffic_crashes_crashes with_crash_type(String crash_type) {
    this.crash_type = crash_type;
    return this;
  }
  private String intersection_related_i;
  public String get_intersection_related_i() {
    return intersection_related_i;
  }
  public void set_intersection_related_i(String intersection_related_i) {
    this.intersection_related_i = intersection_related_i;
  }
  public codegen_traffic_crashes_crashes with_intersection_related_i(String intersection_related_i) {
    this.intersection_related_i = intersection_related_i;
    return this;
  }
  private String not_right_of_way_i;
  public String get_not_right_of_way_i() {
    return not_right_of_way_i;
  }
  public void set_not_right_of_way_i(String not_right_of_way_i) {
    this.not_right_of_way_i = not_right_of_way_i;
  }
  public codegen_traffic_crashes_crashes with_not_right_of_way_i(String not_right_of_way_i) {
    this.not_right_of_way_i = not_right_of_way_i;
    return this;
  }
  private String hit_and_run_i;
  public String get_hit_and_run_i() {
    return hit_and_run_i;
  }
  public void set_hit_and_run_i(String hit_and_run_i) {
    this.hit_and_run_i = hit_and_run_i;
  }
  public codegen_traffic_crashes_crashes with_hit_and_run_i(String hit_and_run_i) {
    this.hit_and_run_i = hit_and_run_i;
    return this;
  }
  private String damage;
  public String get_damage() {
    return damage;
  }
  public void set_damage(String damage) {
    this.damage = damage;
  }
  public codegen_traffic_crashes_crashes with_damage(String damage) {
    this.damage = damage;
    return this;
  }
  private java.sql.Timestamp date_police_notified;
  public java.sql.Timestamp get_date_police_notified() {
    return date_police_notified;
  }
  public void set_date_police_notified(java.sql.Timestamp date_police_notified) {
    this.date_police_notified = date_police_notified;
  }
  public codegen_traffic_crashes_crashes with_date_police_notified(java.sql.Timestamp date_police_notified) {
    this.date_police_notified = date_police_notified;
    return this;
  }
  private String prim_contributory_cause;
  public String get_prim_contributory_cause() {
    return prim_contributory_cause;
  }
  public void set_prim_contributory_cause(String prim_contributory_cause) {
    this.prim_contributory_cause = prim_contributory_cause;
  }
  public codegen_traffic_crashes_crashes with_prim_contributory_cause(String prim_contributory_cause) {
    this.prim_contributory_cause = prim_contributory_cause;
    return this;
  }
  private String sec_contributory_cause;
  public String get_sec_contributory_cause() {
    return sec_contributory_cause;
  }
  public void set_sec_contributory_cause(String sec_contributory_cause) {
    this.sec_contributory_cause = sec_contributory_cause;
  }
  public codegen_traffic_crashes_crashes with_sec_contributory_cause(String sec_contributory_cause) {
    this.sec_contributory_cause = sec_contributory_cause;
    return this;
  }
  private Integer street_no;
  public Integer get_street_no() {
    return street_no;
  }
  public void set_street_no(Integer street_no) {
    this.street_no = street_no;
  }
  public codegen_traffic_crashes_crashes with_street_no(Integer street_no) {
    this.street_no = street_no;
    return this;
  }
  private String street_direction;
  public String get_street_direction() {
    return street_direction;
  }
  public void set_street_direction(String street_direction) {
    this.street_direction = street_direction;
  }
  public codegen_traffic_crashes_crashes with_street_direction(String street_direction) {
    this.street_direction = street_direction;
    return this;
  }
  private String street_name;
  public String get_street_name() {
    return street_name;
  }
  public void set_street_name(String street_name) {
    this.street_name = street_name;
  }
  public codegen_traffic_crashes_crashes with_street_name(String street_name) {
    this.street_name = street_name;
    return this;
  }
  private Integer beat_of_occurrence;
  public Integer get_beat_of_occurrence() {
    return beat_of_occurrence;
  }
  public void set_beat_of_occurrence(Integer beat_of_occurrence) {
    this.beat_of_occurrence = beat_of_occurrence;
  }
  public codegen_traffic_crashes_crashes with_beat_of_occurrence(Integer beat_of_occurrence) {
    this.beat_of_occurrence = beat_of_occurrence;
    return this;
  }
  private String photos_taken_i;
  public String get_photos_taken_i() {
    return photos_taken_i;
  }
  public void set_photos_taken_i(String photos_taken_i) {
    this.photos_taken_i = photos_taken_i;
  }
  public codegen_traffic_crashes_crashes with_photos_taken_i(String photos_taken_i) {
    this.photos_taken_i = photos_taken_i;
    return this;
  }
  private String statements_taken_i;
  public String get_statements_taken_i() {
    return statements_taken_i;
  }
  public void set_statements_taken_i(String statements_taken_i) {
    this.statements_taken_i = statements_taken_i;
  }
  public codegen_traffic_crashes_crashes with_statements_taken_i(String statements_taken_i) {
    this.statements_taken_i = statements_taken_i;
    return this;
  }
  private String dooring_i;
  public String get_dooring_i() {
    return dooring_i;
  }
  public void set_dooring_i(String dooring_i) {
    this.dooring_i = dooring_i;
  }
  public codegen_traffic_crashes_crashes with_dooring_i(String dooring_i) {
    this.dooring_i = dooring_i;
    return this;
  }
  private String work_zone_i;
  public String get_work_zone_i() {
    return work_zone_i;
  }
  public void set_work_zone_i(String work_zone_i) {
    this.work_zone_i = work_zone_i;
  }
  public codegen_traffic_crashes_crashes with_work_zone_i(String work_zone_i) {
    this.work_zone_i = work_zone_i;
    return this;
  }
  private String work_zone_type;
  public String get_work_zone_type() {
    return work_zone_type;
  }
  public void set_work_zone_type(String work_zone_type) {
    this.work_zone_type = work_zone_type;
  }
  public codegen_traffic_crashes_crashes with_work_zone_type(String work_zone_type) {
    this.work_zone_type = work_zone_type;
    return this;
  }
  private String workers_present_i;
  public String get_workers_present_i() {
    return workers_present_i;
  }
  public void set_workers_present_i(String workers_present_i) {
    this.workers_present_i = workers_present_i;
  }
  public codegen_traffic_crashes_crashes with_workers_present_i(String workers_present_i) {
    this.workers_present_i = workers_present_i;
    return this;
  }
  private Integer num_units;
  public Integer get_num_units() {
    return num_units;
  }
  public void set_num_units(Integer num_units) {
    this.num_units = num_units;
  }
  public codegen_traffic_crashes_crashes with_num_units(Integer num_units) {
    this.num_units = num_units;
    return this;
  }
  private String most_severe_injury;
  public String get_most_severe_injury() {
    return most_severe_injury;
  }
  public void set_most_severe_injury(String most_severe_injury) {
    this.most_severe_injury = most_severe_injury;
  }
  public codegen_traffic_crashes_crashes with_most_severe_injury(String most_severe_injury) {
    this.most_severe_injury = most_severe_injury;
    return this;
  }
  private Integer injuries_total;
  public Integer get_injuries_total() {
    return injuries_total;
  }
  public void set_injuries_total(Integer injuries_total) {
    this.injuries_total = injuries_total;
  }
  public codegen_traffic_crashes_crashes with_injuries_total(Integer injuries_total) {
    this.injuries_total = injuries_total;
    return this;
  }
  private Integer injuries_fatal;
  public Integer get_injuries_fatal() {
    return injuries_fatal;
  }
  public void set_injuries_fatal(Integer injuries_fatal) {
    this.injuries_fatal = injuries_fatal;
  }
  public codegen_traffic_crashes_crashes with_injuries_fatal(Integer injuries_fatal) {
    this.injuries_fatal = injuries_fatal;
    return this;
  }
  private Integer injuries_incapacitating;
  public Integer get_injuries_incapacitating() {
    return injuries_incapacitating;
  }
  public void set_injuries_incapacitating(Integer injuries_incapacitating) {
    this.injuries_incapacitating = injuries_incapacitating;
  }
  public codegen_traffic_crashes_crashes with_injuries_incapacitating(Integer injuries_incapacitating) {
    this.injuries_incapacitating = injuries_incapacitating;
    return this;
  }
  private Integer injuries_non_incapacitating;
  public Integer get_injuries_non_incapacitating() {
    return injuries_non_incapacitating;
  }
  public void set_injuries_non_incapacitating(Integer injuries_non_incapacitating) {
    this.injuries_non_incapacitating = injuries_non_incapacitating;
  }
  public codegen_traffic_crashes_crashes with_injuries_non_incapacitating(Integer injuries_non_incapacitating) {
    this.injuries_non_incapacitating = injuries_non_incapacitating;
    return this;
  }
  private Integer injuries_reported_not_evident;
  public Integer get_injuries_reported_not_evident() {
    return injuries_reported_not_evident;
  }
  public void set_injuries_reported_not_evident(Integer injuries_reported_not_evident) {
    this.injuries_reported_not_evident = injuries_reported_not_evident;
  }
  public codegen_traffic_crashes_crashes with_injuries_reported_not_evident(Integer injuries_reported_not_evident) {
    this.injuries_reported_not_evident = injuries_reported_not_evident;
    return this;
  }
  private Integer injuries_no_indication;
  public Integer get_injuries_no_indication() {
    return injuries_no_indication;
  }
  public void set_injuries_no_indication(Integer injuries_no_indication) {
    this.injuries_no_indication = injuries_no_indication;
  }
  public codegen_traffic_crashes_crashes with_injuries_no_indication(Integer injuries_no_indication) {
    this.injuries_no_indication = injuries_no_indication;
    return this;
  }
  private Integer injuries_unknown;
  public Integer get_injuries_unknown() {
    return injuries_unknown;
  }
  public void set_injuries_unknown(Integer injuries_unknown) {
    this.injuries_unknown = injuries_unknown;
  }
  public codegen_traffic_crashes_crashes with_injuries_unknown(Integer injuries_unknown) {
    this.injuries_unknown = injuries_unknown;
    return this;
  }
  private Integer crash_hour;
  public Integer get_crash_hour() {
    return crash_hour;
  }
  public void set_crash_hour(Integer crash_hour) {
    this.crash_hour = crash_hour;
  }
  public codegen_traffic_crashes_crashes with_crash_hour(Integer crash_hour) {
    this.crash_hour = crash_hour;
    return this;
  }
  private Integer crash_day_of_week;
  public Integer get_crash_day_of_week() {
    return crash_day_of_week;
  }
  public void set_crash_day_of_week(Integer crash_day_of_week) {
    this.crash_day_of_week = crash_day_of_week;
  }
  public codegen_traffic_crashes_crashes with_crash_day_of_week(Integer crash_day_of_week) {
    this.crash_day_of_week = crash_day_of_week;
    return this;
  }
  private Integer crash_month;
  public Integer get_crash_month() {
    return crash_month;
  }
  public void set_crash_month(Integer crash_month) {
    this.crash_month = crash_month;
  }
  public codegen_traffic_crashes_crashes with_crash_month(Integer crash_month) {
    this.crash_month = crash_month;
    return this;
  }
  private java.math.BigDecimal latitude;
  public java.math.BigDecimal get_latitude() {
    return latitude;
  }
  public void set_latitude(java.math.BigDecimal latitude) {
    this.latitude = latitude;
  }
  public codegen_traffic_crashes_crashes with_latitude(java.math.BigDecimal latitude) {
    this.latitude = latitude;
    return this;
  }
  private java.math.BigDecimal longitude;
  public java.math.BigDecimal get_longitude() {
    return longitude;
  }
  public void set_longitude(java.math.BigDecimal longitude) {
    this.longitude = longitude;
  }
  public codegen_traffic_crashes_crashes with_longitude(java.math.BigDecimal longitude) {
    this.longitude = longitude;
    return this;
  }
  private String location;
  public String get_location() {
    return location;
  }
  public void set_location(String location) {
    this.location = location;
  }
  public codegen_traffic_crashes_crashes with_location(String location) {
    this.location = location;
    return this;
  }
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof codegen_traffic_crashes_crashes)) {
      return false;
    }
    codegen_traffic_crashes_crashes that = (codegen_traffic_crashes_crashes) o;
    boolean equal = true;
    equal = equal && (this.crash_record_id == null ? that.crash_record_id == null : this.crash_record_id.equals(that.crash_record_id));
    equal = equal && (this.crash_date_est_i == null ? that.crash_date_est_i == null : this.crash_date_est_i.equals(that.crash_date_est_i));
    equal = equal && (this.crash_date == null ? that.crash_date == null : this.crash_date.equals(that.crash_date));
    equal = equal && (this.posted_speed_limit == null ? that.posted_speed_limit == null : this.posted_speed_limit.equals(that.posted_speed_limit));
    equal = equal && (this.traffic_control_device == null ? that.traffic_control_device == null : this.traffic_control_device.equals(that.traffic_control_device));
    equal = equal && (this.device_condition == null ? that.device_condition == null : this.device_condition.equals(that.device_condition));
    equal = equal && (this.weather_condition == null ? that.weather_condition == null : this.weather_condition.equals(that.weather_condition));
    equal = equal && (this.lighting_condition == null ? that.lighting_condition == null : this.lighting_condition.equals(that.lighting_condition));
    equal = equal && (this.first_crash_type == null ? that.first_crash_type == null : this.first_crash_type.equals(that.first_crash_type));
    equal = equal && (this.trafficway_type == null ? that.trafficway_type == null : this.trafficway_type.equals(that.trafficway_type));
    equal = equal && (this.lane_cnt == null ? that.lane_cnt == null : this.lane_cnt.equals(that.lane_cnt));
    equal = equal && (this.alignment == null ? that.alignment == null : this.alignment.equals(that.alignment));
    equal = equal && (this.roadway_surface_cond == null ? that.roadway_surface_cond == null : this.roadway_surface_cond.equals(that.roadway_surface_cond));
    equal = equal && (this.road_defect == null ? that.road_defect == null : this.road_defect.equals(that.road_defect));
    equal = equal && (this.report_type == null ? that.report_type == null : this.report_type.equals(that.report_type));
    equal = equal && (this.crash_type == null ? that.crash_type == null : this.crash_type.equals(that.crash_type));
    equal = equal && (this.intersection_related_i == null ? that.intersection_related_i == null : this.intersection_related_i.equals(that.intersection_related_i));
    equal = equal && (this.not_right_of_way_i == null ? that.not_right_of_way_i == null : this.not_right_of_way_i.equals(that.not_right_of_way_i));
    equal = equal && (this.hit_and_run_i == null ? that.hit_and_run_i == null : this.hit_and_run_i.equals(that.hit_and_run_i));
    equal = equal && (this.damage == null ? that.damage == null : this.damage.equals(that.damage));
    equal = equal && (this.date_police_notified == null ? that.date_police_notified == null : this.date_police_notified.equals(that.date_police_notified));
    equal = equal && (this.prim_contributory_cause == null ? that.prim_contributory_cause == null : this.prim_contributory_cause.equals(that.prim_contributory_cause));
    equal = equal && (this.sec_contributory_cause == null ? that.sec_contributory_cause == null : this.sec_contributory_cause.equals(that.sec_contributory_cause));
    equal = equal && (this.street_no == null ? that.street_no == null : this.street_no.equals(that.street_no));
    equal = equal && (this.street_direction == null ? that.street_direction == null : this.street_direction.equals(that.street_direction));
    equal = equal && (this.street_name == null ? that.street_name == null : this.street_name.equals(that.street_name));
    equal = equal && (this.beat_of_occurrence == null ? that.beat_of_occurrence == null : this.beat_of_occurrence.equals(that.beat_of_occurrence));
    equal = equal && (this.photos_taken_i == null ? that.photos_taken_i == null : this.photos_taken_i.equals(that.photos_taken_i));
    equal = equal && (this.statements_taken_i == null ? that.statements_taken_i == null : this.statements_taken_i.equals(that.statements_taken_i));
    equal = equal && (this.dooring_i == null ? that.dooring_i == null : this.dooring_i.equals(that.dooring_i));
    equal = equal && (this.work_zone_i == null ? that.work_zone_i == null : this.work_zone_i.equals(that.work_zone_i));
    equal = equal && (this.work_zone_type == null ? that.work_zone_type == null : this.work_zone_type.equals(that.work_zone_type));
    equal = equal && (this.workers_present_i == null ? that.workers_present_i == null : this.workers_present_i.equals(that.workers_present_i));
    equal = equal && (this.num_units == null ? that.num_units == null : this.num_units.equals(that.num_units));
    equal = equal && (this.most_severe_injury == null ? that.most_severe_injury == null : this.most_severe_injury.equals(that.most_severe_injury));
    equal = equal && (this.injuries_total == null ? that.injuries_total == null : this.injuries_total.equals(that.injuries_total));
    equal = equal && (this.injuries_fatal == null ? that.injuries_fatal == null : this.injuries_fatal.equals(that.injuries_fatal));
    equal = equal && (this.injuries_incapacitating == null ? that.injuries_incapacitating == null : this.injuries_incapacitating.equals(that.injuries_incapacitating));
    equal = equal && (this.injuries_non_incapacitating == null ? that.injuries_non_incapacitating == null : this.injuries_non_incapacitating.equals(that.injuries_non_incapacitating));
    equal = equal && (this.injuries_reported_not_evident == null ? that.injuries_reported_not_evident == null : this.injuries_reported_not_evident.equals(that.injuries_reported_not_evident));
    equal = equal && (this.injuries_no_indication == null ? that.injuries_no_indication == null : this.injuries_no_indication.equals(that.injuries_no_indication));
    equal = equal && (this.injuries_unknown == null ? that.injuries_unknown == null : this.injuries_unknown.equals(that.injuries_unknown));
    equal = equal && (this.crash_hour == null ? that.crash_hour == null : this.crash_hour.equals(that.crash_hour));
    equal = equal && (this.crash_day_of_week == null ? that.crash_day_of_week == null : this.crash_day_of_week.equals(that.crash_day_of_week));
    equal = equal && (this.crash_month == null ? that.crash_month == null : this.crash_month.equals(that.crash_month));
    equal = equal && (this.latitude == null ? that.latitude == null : this.latitude.equals(that.latitude));
    equal = equal && (this.longitude == null ? that.longitude == null : this.longitude.equals(that.longitude));
    equal = equal && (this.location == null ? that.location == null : this.location.equals(that.location));
    return equal;
  }
  public boolean equals0(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof codegen_traffic_crashes_crashes)) {
      return false;
    }
    codegen_traffic_crashes_crashes that = (codegen_traffic_crashes_crashes) o;
    boolean equal = true;
    equal = equal && (this.crash_record_id == null ? that.crash_record_id == null : this.crash_record_id.equals(that.crash_record_id));
    equal = equal && (this.crash_date_est_i == null ? that.crash_date_est_i == null : this.crash_date_est_i.equals(that.crash_date_est_i));
    equal = equal && (this.crash_date == null ? that.crash_date == null : this.crash_date.equals(that.crash_date));
    equal = equal && (this.posted_speed_limit == null ? that.posted_speed_limit == null : this.posted_speed_limit.equals(that.posted_speed_limit));
    equal = equal && (this.traffic_control_device == null ? that.traffic_control_device == null : this.traffic_control_device.equals(that.traffic_control_device));
    equal = equal && (this.device_condition == null ? that.device_condition == null : this.device_condition.equals(that.device_condition));
    equal = equal && (this.weather_condition == null ? that.weather_condition == null : this.weather_condition.equals(that.weather_condition));
    equal = equal && (this.lighting_condition == null ? that.lighting_condition == null : this.lighting_condition.equals(that.lighting_condition));
    equal = equal && (this.first_crash_type == null ? that.first_crash_type == null : this.first_crash_type.equals(that.first_crash_type));
    equal = equal && (this.trafficway_type == null ? that.trafficway_type == null : this.trafficway_type.equals(that.trafficway_type));
    equal = equal && (this.lane_cnt == null ? that.lane_cnt == null : this.lane_cnt.equals(that.lane_cnt));
    equal = equal && (this.alignment == null ? that.alignment == null : this.alignment.equals(that.alignment));
    equal = equal && (this.roadway_surface_cond == null ? that.roadway_surface_cond == null : this.roadway_surface_cond.equals(that.roadway_surface_cond));
    equal = equal && (this.road_defect == null ? that.road_defect == null : this.road_defect.equals(that.road_defect));
    equal = equal && (this.report_type == null ? that.report_type == null : this.report_type.equals(that.report_type));
    equal = equal && (this.crash_type == null ? that.crash_type == null : this.crash_type.equals(that.crash_type));
    equal = equal && (this.intersection_related_i == null ? that.intersection_related_i == null : this.intersection_related_i.equals(that.intersection_related_i));
    equal = equal && (this.not_right_of_way_i == null ? that.not_right_of_way_i == null : this.not_right_of_way_i.equals(that.not_right_of_way_i));
    equal = equal && (this.hit_and_run_i == null ? that.hit_and_run_i == null : this.hit_and_run_i.equals(that.hit_and_run_i));
    equal = equal && (this.damage == null ? that.damage == null : this.damage.equals(that.damage));
    equal = equal && (this.date_police_notified == null ? that.date_police_notified == null : this.date_police_notified.equals(that.date_police_notified));
    equal = equal && (this.prim_contributory_cause == null ? that.prim_contributory_cause == null : this.prim_contributory_cause.equals(that.prim_contributory_cause));
    equal = equal && (this.sec_contributory_cause == null ? that.sec_contributory_cause == null : this.sec_contributory_cause.equals(that.sec_contributory_cause));
    equal = equal && (this.street_no == null ? that.street_no == null : this.street_no.equals(that.street_no));
    equal = equal && (this.street_direction == null ? that.street_direction == null : this.street_direction.equals(that.street_direction));
    equal = equal && (this.street_name == null ? that.street_name == null : this.street_name.equals(that.street_name));
    equal = equal && (this.beat_of_occurrence == null ? that.beat_of_occurrence == null : this.beat_of_occurrence.equals(that.beat_of_occurrence));
    equal = equal && (this.photos_taken_i == null ? that.photos_taken_i == null : this.photos_taken_i.equals(that.photos_taken_i));
    equal = equal && (this.statements_taken_i == null ? that.statements_taken_i == null : this.statements_taken_i.equals(that.statements_taken_i));
    equal = equal && (this.dooring_i == null ? that.dooring_i == null : this.dooring_i.equals(that.dooring_i));
    equal = equal && (this.work_zone_i == null ? that.work_zone_i == null : this.work_zone_i.equals(that.work_zone_i));
    equal = equal && (this.work_zone_type == null ? that.work_zone_type == null : this.work_zone_type.equals(that.work_zone_type));
    equal = equal && (this.workers_present_i == null ? that.workers_present_i == null : this.workers_present_i.equals(that.workers_present_i));
    equal = equal && (this.num_units == null ? that.num_units == null : this.num_units.equals(that.num_units));
    equal = equal && (this.most_severe_injury == null ? that.most_severe_injury == null : this.most_severe_injury.equals(that.most_severe_injury));
    equal = equal && (this.injuries_total == null ? that.injuries_total == null : this.injuries_total.equals(that.injuries_total));
    equal = equal && (this.injuries_fatal == null ? that.injuries_fatal == null : this.injuries_fatal.equals(that.injuries_fatal));
    equal = equal && (this.injuries_incapacitating == null ? that.injuries_incapacitating == null : this.injuries_incapacitating.equals(that.injuries_incapacitating));
    equal = equal && (this.injuries_non_incapacitating == null ? that.injuries_non_incapacitating == null : this.injuries_non_incapacitating.equals(that.injuries_non_incapacitating));
    equal = equal && (this.injuries_reported_not_evident == null ? that.injuries_reported_not_evident == null : this.injuries_reported_not_evident.equals(that.injuries_reported_not_evident));
    equal = equal && (this.injuries_no_indication == null ? that.injuries_no_indication == null : this.injuries_no_indication.equals(that.injuries_no_indication));
    equal = equal && (this.injuries_unknown == null ? that.injuries_unknown == null : this.injuries_unknown.equals(that.injuries_unknown));
    equal = equal && (this.crash_hour == null ? that.crash_hour == null : this.crash_hour.equals(that.crash_hour));
    equal = equal && (this.crash_day_of_week == null ? that.crash_day_of_week == null : this.crash_day_of_week.equals(that.crash_day_of_week));
    equal = equal && (this.crash_month == null ? that.crash_month == null : this.crash_month.equals(that.crash_month));
    equal = equal && (this.latitude == null ? that.latitude == null : this.latitude.equals(that.latitude));
    equal = equal && (this.longitude == null ? that.longitude == null : this.longitude.equals(that.longitude));
    equal = equal && (this.location == null ? that.location == null : this.location.equals(that.location));
    return equal;
  }
  public void readFields(ResultSet __dbResults) throws SQLException {
    this.__cur_result_set = __dbResults;
    this.crash_record_id = JdbcWritableBridge.readString(1, __dbResults);
    this.crash_date_est_i = JdbcWritableBridge.readString(2, __dbResults);
    this.crash_date = JdbcWritableBridge.readTimestamp(3, __dbResults);
    this.posted_speed_limit = JdbcWritableBridge.readInteger(4, __dbResults);
    this.traffic_control_device = JdbcWritableBridge.readString(5, __dbResults);
    this.device_condition = JdbcWritableBridge.readString(6, __dbResults);
    this.weather_condition = JdbcWritableBridge.readString(7, __dbResults);
    this.lighting_condition = JdbcWritableBridge.readString(8, __dbResults);
    this.first_crash_type = JdbcWritableBridge.readString(9, __dbResults);
    this.trafficway_type = JdbcWritableBridge.readString(10, __dbResults);
    this.lane_cnt = JdbcWritableBridge.readInteger(11, __dbResults);
    this.alignment = JdbcWritableBridge.readString(12, __dbResults);
    this.roadway_surface_cond = JdbcWritableBridge.readString(13, __dbResults);
    this.road_defect = JdbcWritableBridge.readString(14, __dbResults);
    this.report_type = JdbcWritableBridge.readString(15, __dbResults);
    this.crash_type = JdbcWritableBridge.readString(16, __dbResults);
    this.intersection_related_i = JdbcWritableBridge.readString(17, __dbResults);
    this.not_right_of_way_i = JdbcWritableBridge.readString(18, __dbResults);
    this.hit_and_run_i = JdbcWritableBridge.readString(19, __dbResults);
    this.damage = JdbcWritableBridge.readString(20, __dbResults);
    this.date_police_notified = JdbcWritableBridge.readTimestamp(21, __dbResults);
    this.prim_contributory_cause = JdbcWritableBridge.readString(22, __dbResults);
    this.sec_contributory_cause = JdbcWritableBridge.readString(23, __dbResults);
    this.street_no = JdbcWritableBridge.readInteger(24, __dbResults);
    this.street_direction = JdbcWritableBridge.readString(25, __dbResults);
    this.street_name = JdbcWritableBridge.readString(26, __dbResults);
    this.beat_of_occurrence = JdbcWritableBridge.readInteger(27, __dbResults);
    this.photos_taken_i = JdbcWritableBridge.readString(28, __dbResults);
    this.statements_taken_i = JdbcWritableBridge.readString(29, __dbResults);
    this.dooring_i = JdbcWritableBridge.readString(30, __dbResults);
    this.work_zone_i = JdbcWritableBridge.readString(31, __dbResults);
    this.work_zone_type = JdbcWritableBridge.readString(32, __dbResults);
    this.workers_present_i = JdbcWritableBridge.readString(33, __dbResults);
    this.num_units = JdbcWritableBridge.readInteger(34, __dbResults);
    this.most_severe_injury = JdbcWritableBridge.readString(35, __dbResults);
    this.injuries_total = JdbcWritableBridge.readInteger(36, __dbResults);
    this.injuries_fatal = JdbcWritableBridge.readInteger(37, __dbResults);
    this.injuries_incapacitating = JdbcWritableBridge.readInteger(38, __dbResults);
    this.injuries_non_incapacitating = JdbcWritableBridge.readInteger(39, __dbResults);
    this.injuries_reported_not_evident = JdbcWritableBridge.readInteger(40, __dbResults);
    this.injuries_no_indication = JdbcWritableBridge.readInteger(41, __dbResults);
    this.injuries_unknown = JdbcWritableBridge.readInteger(42, __dbResults);
    this.crash_hour = JdbcWritableBridge.readInteger(43, __dbResults);
    this.crash_day_of_week = JdbcWritableBridge.readInteger(44, __dbResults);
    this.crash_month = JdbcWritableBridge.readInteger(45, __dbResults);
    this.latitude = JdbcWritableBridge.readBigDecimal(46, __dbResults);
    this.longitude = JdbcWritableBridge.readBigDecimal(47, __dbResults);
    this.location = JdbcWritableBridge.readString(48, __dbResults);
  }
  public void readFields0(ResultSet __dbResults) throws SQLException {
    this.crash_record_id = JdbcWritableBridge.readString(1, __dbResults);
    this.crash_date_est_i = JdbcWritableBridge.readString(2, __dbResults);
    this.crash_date = JdbcWritableBridge.readTimestamp(3, __dbResults);
    this.posted_speed_limit = JdbcWritableBridge.readInteger(4, __dbResults);
    this.traffic_control_device = JdbcWritableBridge.readString(5, __dbResults);
    this.device_condition = JdbcWritableBridge.readString(6, __dbResults);
    this.weather_condition = JdbcWritableBridge.readString(7, __dbResults);
    this.lighting_condition = JdbcWritableBridge.readString(8, __dbResults);
    this.first_crash_type = JdbcWritableBridge.readString(9, __dbResults);
    this.trafficway_type = JdbcWritableBridge.readString(10, __dbResults);
    this.lane_cnt = JdbcWritableBridge.readInteger(11, __dbResults);
    this.alignment = JdbcWritableBridge.readString(12, __dbResults);
    this.roadway_surface_cond = JdbcWritableBridge.readString(13, __dbResults);
    this.road_defect = JdbcWritableBridge.readString(14, __dbResults);
    this.report_type = JdbcWritableBridge.readString(15, __dbResults);
    this.crash_type = JdbcWritableBridge.readString(16, __dbResults);
    this.intersection_related_i = JdbcWritableBridge.readString(17, __dbResults);
    this.not_right_of_way_i = JdbcWritableBridge.readString(18, __dbResults);
    this.hit_and_run_i = JdbcWritableBridge.readString(19, __dbResults);
    this.damage = JdbcWritableBridge.readString(20, __dbResults);
    this.date_police_notified = JdbcWritableBridge.readTimestamp(21, __dbResults);
    this.prim_contributory_cause = JdbcWritableBridge.readString(22, __dbResults);
    this.sec_contributory_cause = JdbcWritableBridge.readString(23, __dbResults);
    this.street_no = JdbcWritableBridge.readInteger(24, __dbResults);
    this.street_direction = JdbcWritableBridge.readString(25, __dbResults);
    this.street_name = JdbcWritableBridge.readString(26, __dbResults);
    this.beat_of_occurrence = JdbcWritableBridge.readInteger(27, __dbResults);
    this.photos_taken_i = JdbcWritableBridge.readString(28, __dbResults);
    this.statements_taken_i = JdbcWritableBridge.readString(29, __dbResults);
    this.dooring_i = JdbcWritableBridge.readString(30, __dbResults);
    this.work_zone_i = JdbcWritableBridge.readString(31, __dbResults);
    this.work_zone_type = JdbcWritableBridge.readString(32, __dbResults);
    this.workers_present_i = JdbcWritableBridge.readString(33, __dbResults);
    this.num_units = JdbcWritableBridge.readInteger(34, __dbResults);
    this.most_severe_injury = JdbcWritableBridge.readString(35, __dbResults);
    this.injuries_total = JdbcWritableBridge.readInteger(36, __dbResults);
    this.injuries_fatal = JdbcWritableBridge.readInteger(37, __dbResults);
    this.injuries_incapacitating = JdbcWritableBridge.readInteger(38, __dbResults);
    this.injuries_non_incapacitating = JdbcWritableBridge.readInteger(39, __dbResults);
    this.injuries_reported_not_evident = JdbcWritableBridge.readInteger(40, __dbResults);
    this.injuries_no_indication = JdbcWritableBridge.readInteger(41, __dbResults);
    this.injuries_unknown = JdbcWritableBridge.readInteger(42, __dbResults);
    this.crash_hour = JdbcWritableBridge.readInteger(43, __dbResults);
    this.crash_day_of_week = JdbcWritableBridge.readInteger(44, __dbResults);
    this.crash_month = JdbcWritableBridge.readInteger(45, __dbResults);
    this.latitude = JdbcWritableBridge.readBigDecimal(46, __dbResults);
    this.longitude = JdbcWritableBridge.readBigDecimal(47, __dbResults);
    this.location = JdbcWritableBridge.readString(48, __dbResults);
  }
  public void loadLargeObjects(LargeObjectLoader __loader)
      throws SQLException, IOException, InterruptedException {
  }
  public void loadLargeObjects0(LargeObjectLoader __loader)
      throws SQLException, IOException, InterruptedException {
  }
  public void write(PreparedStatement __dbStmt) throws SQLException {
    write(__dbStmt, 0);
  }

  public int write(PreparedStatement __dbStmt, int __off) throws SQLException {
    JdbcWritableBridge.writeString(crash_record_id, 1 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(crash_date_est_i, 2 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeTimestamp(crash_date, 3 + __off, 93, __dbStmt);
    JdbcWritableBridge.writeInteger(posted_speed_limit, 4 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeString(traffic_control_device, 5 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(device_condition, 6 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(weather_condition, 7 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(lighting_condition, 8 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(first_crash_type, 9 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(trafficway_type, 10 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeInteger(lane_cnt, 11 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeString(alignment, 12 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(roadway_surface_cond, 13 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(road_defect, 14 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(report_type, 15 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(crash_type, 16 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(intersection_related_i, 17 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(not_right_of_way_i, 18 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(hit_and_run_i, 19 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(damage, 20 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeTimestamp(date_police_notified, 21 + __off, 93, __dbStmt);
    JdbcWritableBridge.writeString(prim_contributory_cause, 22 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(sec_contributory_cause, 23 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeInteger(street_no, 24 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeString(street_direction, 25 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(street_name, 26 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeInteger(beat_of_occurrence, 27 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeString(photos_taken_i, 28 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(statements_taken_i, 29 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(dooring_i, 30 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(work_zone_i, 31 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(work_zone_type, 32 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(workers_present_i, 33 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeInteger(num_units, 34 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeString(most_severe_injury, 35 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeInteger(injuries_total, 36 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(injuries_fatal, 37 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(injuries_incapacitating, 38 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(injuries_non_incapacitating, 39 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(injuries_reported_not_evident, 40 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(injuries_no_indication, 41 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(injuries_unknown, 42 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(crash_hour, 43 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(crash_day_of_week, 44 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(crash_month, 45 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeBigDecimal(latitude, 46 + __off, 2, __dbStmt);
    JdbcWritableBridge.writeBigDecimal(longitude, 47 + __off, 2, __dbStmt);
    JdbcWritableBridge.writeString(location, 48 + __off, 12, __dbStmt);
    return 48;
  }
  public void write0(PreparedStatement __dbStmt, int __off) throws SQLException {
    JdbcWritableBridge.writeString(crash_record_id, 1 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(crash_date_est_i, 2 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeTimestamp(crash_date, 3 + __off, 93, __dbStmt);
    JdbcWritableBridge.writeInteger(posted_speed_limit, 4 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeString(traffic_control_device, 5 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(device_condition, 6 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(weather_condition, 7 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(lighting_condition, 8 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(first_crash_type, 9 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(trafficway_type, 10 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeInteger(lane_cnt, 11 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeString(alignment, 12 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(roadway_surface_cond, 13 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(road_defect, 14 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(report_type, 15 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(crash_type, 16 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(intersection_related_i, 17 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(not_right_of_way_i, 18 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(hit_and_run_i, 19 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(damage, 20 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeTimestamp(date_police_notified, 21 + __off, 93, __dbStmt);
    JdbcWritableBridge.writeString(prim_contributory_cause, 22 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(sec_contributory_cause, 23 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeInteger(street_no, 24 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeString(street_direction, 25 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(street_name, 26 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeInteger(beat_of_occurrence, 27 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeString(photos_taken_i, 28 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(statements_taken_i, 29 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(dooring_i, 30 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(work_zone_i, 31 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(work_zone_type, 32 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(workers_present_i, 33 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeInteger(num_units, 34 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeString(most_severe_injury, 35 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeInteger(injuries_total, 36 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(injuries_fatal, 37 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(injuries_incapacitating, 38 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(injuries_non_incapacitating, 39 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(injuries_reported_not_evident, 40 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(injuries_no_indication, 41 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(injuries_unknown, 42 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(crash_hour, 43 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(crash_day_of_week, 44 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeInteger(crash_month, 45 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeBigDecimal(latitude, 46 + __off, 2, __dbStmt);
    JdbcWritableBridge.writeBigDecimal(longitude, 47 + __off, 2, __dbStmt);
    JdbcWritableBridge.writeString(location, 48 + __off, 12, __dbStmt);
  }
  public void readFields(DataInput __dataIn) throws IOException {
this.readFields0(__dataIn);  }
  public void readFields0(DataInput __dataIn) throws IOException {
    if (__dataIn.readBoolean()) { 
        this.crash_record_id = null;
    } else {
    this.crash_record_id = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.crash_date_est_i = null;
    } else {
    this.crash_date_est_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.crash_date = null;
    } else {
    this.crash_date = new Timestamp(__dataIn.readLong());
    this.crash_date.setNanos(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.posted_speed_limit = null;
    } else {
    this.posted_speed_limit = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.traffic_control_device = null;
    } else {
    this.traffic_control_device = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.device_condition = null;
    } else {
    this.device_condition = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.weather_condition = null;
    } else {
    this.weather_condition = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.lighting_condition = null;
    } else {
    this.lighting_condition = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.first_crash_type = null;
    } else {
    this.first_crash_type = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.trafficway_type = null;
    } else {
    this.trafficway_type = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.lane_cnt = null;
    } else {
    this.lane_cnt = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.alignment = null;
    } else {
    this.alignment = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.roadway_surface_cond = null;
    } else {
    this.roadway_surface_cond = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.road_defect = null;
    } else {
    this.road_defect = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.report_type = null;
    } else {
    this.report_type = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.crash_type = null;
    } else {
    this.crash_type = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.intersection_related_i = null;
    } else {
    this.intersection_related_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.not_right_of_way_i = null;
    } else {
    this.not_right_of_way_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.hit_and_run_i = null;
    } else {
    this.hit_and_run_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.damage = null;
    } else {
    this.damage = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.date_police_notified = null;
    } else {
    this.date_police_notified = new Timestamp(__dataIn.readLong());
    this.date_police_notified.setNanos(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.prim_contributory_cause = null;
    } else {
    this.prim_contributory_cause = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.sec_contributory_cause = null;
    } else {
    this.sec_contributory_cause = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.street_no = null;
    } else {
    this.street_no = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.street_direction = null;
    } else {
    this.street_direction = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.street_name = null;
    } else {
    this.street_name = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.beat_of_occurrence = null;
    } else {
    this.beat_of_occurrence = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.photos_taken_i = null;
    } else {
    this.photos_taken_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.statements_taken_i = null;
    } else {
    this.statements_taken_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.dooring_i = null;
    } else {
    this.dooring_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.work_zone_i = null;
    } else {
    this.work_zone_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.work_zone_type = null;
    } else {
    this.work_zone_type = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.workers_present_i = null;
    } else {
    this.workers_present_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.num_units = null;
    } else {
    this.num_units = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.most_severe_injury = null;
    } else {
    this.most_severe_injury = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.injuries_total = null;
    } else {
    this.injuries_total = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.injuries_fatal = null;
    } else {
    this.injuries_fatal = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.injuries_incapacitating = null;
    } else {
    this.injuries_incapacitating = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.injuries_non_incapacitating = null;
    } else {
    this.injuries_non_incapacitating = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.injuries_reported_not_evident = null;
    } else {
    this.injuries_reported_not_evident = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.injuries_no_indication = null;
    } else {
    this.injuries_no_indication = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.injuries_unknown = null;
    } else {
    this.injuries_unknown = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.crash_hour = null;
    } else {
    this.crash_hour = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.crash_day_of_week = null;
    } else {
    this.crash_day_of_week = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.crash_month = null;
    } else {
    this.crash_month = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.latitude = null;
    } else {
    this.latitude = org.apache.sqoop.lib.BigDecimalSerializer.readFields(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.longitude = null;
    } else {
    this.longitude = org.apache.sqoop.lib.BigDecimalSerializer.readFields(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.location = null;
    } else {
    this.location = Text.readString(__dataIn);
    }
  }
  public void write(DataOutput __dataOut) throws IOException {
    if (null == this.crash_record_id) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, crash_record_id);
    }
    if (null == this.crash_date_est_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, crash_date_est_i);
    }
    if (null == this.crash_date) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.crash_date.getTime());
    __dataOut.writeInt(this.crash_date.getNanos());
    }
    if (null == this.posted_speed_limit) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.posted_speed_limit);
    }
    if (null == this.traffic_control_device) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, traffic_control_device);
    }
    if (null == this.device_condition) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, device_condition);
    }
    if (null == this.weather_condition) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, weather_condition);
    }
    if (null == this.lighting_condition) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, lighting_condition);
    }
    if (null == this.first_crash_type) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, first_crash_type);
    }
    if (null == this.trafficway_type) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, trafficway_type);
    }
    if (null == this.lane_cnt) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.lane_cnt);
    }
    if (null == this.alignment) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, alignment);
    }
    if (null == this.roadway_surface_cond) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, roadway_surface_cond);
    }
    if (null == this.road_defect) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, road_defect);
    }
    if (null == this.report_type) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, report_type);
    }
    if (null == this.crash_type) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, crash_type);
    }
    if (null == this.intersection_related_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, intersection_related_i);
    }
    if (null == this.not_right_of_way_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, not_right_of_way_i);
    }
    if (null == this.hit_and_run_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, hit_and_run_i);
    }
    if (null == this.damage) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, damage);
    }
    if (null == this.date_police_notified) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.date_police_notified.getTime());
    __dataOut.writeInt(this.date_police_notified.getNanos());
    }
    if (null == this.prim_contributory_cause) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, prim_contributory_cause);
    }
    if (null == this.sec_contributory_cause) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, sec_contributory_cause);
    }
    if (null == this.street_no) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.street_no);
    }
    if (null == this.street_direction) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, street_direction);
    }
    if (null == this.street_name) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, street_name);
    }
    if (null == this.beat_of_occurrence) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.beat_of_occurrence);
    }
    if (null == this.photos_taken_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, photos_taken_i);
    }
    if (null == this.statements_taken_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, statements_taken_i);
    }
    if (null == this.dooring_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, dooring_i);
    }
    if (null == this.work_zone_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, work_zone_i);
    }
    if (null == this.work_zone_type) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, work_zone_type);
    }
    if (null == this.workers_present_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, workers_present_i);
    }
    if (null == this.num_units) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.num_units);
    }
    if (null == this.most_severe_injury) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, most_severe_injury);
    }
    if (null == this.injuries_total) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.injuries_total);
    }
    if (null == this.injuries_fatal) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.injuries_fatal);
    }
    if (null == this.injuries_incapacitating) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.injuries_incapacitating);
    }
    if (null == this.injuries_non_incapacitating) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.injuries_non_incapacitating);
    }
    if (null == this.injuries_reported_not_evident) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.injuries_reported_not_evident);
    }
    if (null == this.injuries_no_indication) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.injuries_no_indication);
    }
    if (null == this.injuries_unknown) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.injuries_unknown);
    }
    if (null == this.crash_hour) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.crash_hour);
    }
    if (null == this.crash_day_of_week) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.crash_day_of_week);
    }
    if (null == this.crash_month) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.crash_month);
    }
    if (null == this.latitude) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    org.apache.sqoop.lib.BigDecimalSerializer.write(this.latitude, __dataOut);
    }
    if (null == this.longitude) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    org.apache.sqoop.lib.BigDecimalSerializer.write(this.longitude, __dataOut);
    }
    if (null == this.location) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, location);
    }
  }
  public void write0(DataOutput __dataOut) throws IOException {
    if (null == this.crash_record_id) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, crash_record_id);
    }
    if (null == this.crash_date_est_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, crash_date_est_i);
    }
    if (null == this.crash_date) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.crash_date.getTime());
    __dataOut.writeInt(this.crash_date.getNanos());
    }
    if (null == this.posted_speed_limit) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.posted_speed_limit);
    }
    if (null == this.traffic_control_device) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, traffic_control_device);
    }
    if (null == this.device_condition) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, device_condition);
    }
    if (null == this.weather_condition) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, weather_condition);
    }
    if (null == this.lighting_condition) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, lighting_condition);
    }
    if (null == this.first_crash_type) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, first_crash_type);
    }
    if (null == this.trafficway_type) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, trafficway_type);
    }
    if (null == this.lane_cnt) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.lane_cnt);
    }
    if (null == this.alignment) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, alignment);
    }
    if (null == this.roadway_surface_cond) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, roadway_surface_cond);
    }
    if (null == this.road_defect) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, road_defect);
    }
    if (null == this.report_type) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, report_type);
    }
    if (null == this.crash_type) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, crash_type);
    }
    if (null == this.intersection_related_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, intersection_related_i);
    }
    if (null == this.not_right_of_way_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, not_right_of_way_i);
    }
    if (null == this.hit_and_run_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, hit_and_run_i);
    }
    if (null == this.damage) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, damage);
    }
    if (null == this.date_police_notified) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.date_police_notified.getTime());
    __dataOut.writeInt(this.date_police_notified.getNanos());
    }
    if (null == this.prim_contributory_cause) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, prim_contributory_cause);
    }
    if (null == this.sec_contributory_cause) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, sec_contributory_cause);
    }
    if (null == this.street_no) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.street_no);
    }
    if (null == this.street_direction) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, street_direction);
    }
    if (null == this.street_name) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, street_name);
    }
    if (null == this.beat_of_occurrence) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.beat_of_occurrence);
    }
    if (null == this.photos_taken_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, photos_taken_i);
    }
    if (null == this.statements_taken_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, statements_taken_i);
    }
    if (null == this.dooring_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, dooring_i);
    }
    if (null == this.work_zone_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, work_zone_i);
    }
    if (null == this.work_zone_type) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, work_zone_type);
    }
    if (null == this.workers_present_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, workers_present_i);
    }
    if (null == this.num_units) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.num_units);
    }
    if (null == this.most_severe_injury) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, most_severe_injury);
    }
    if (null == this.injuries_total) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.injuries_total);
    }
    if (null == this.injuries_fatal) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.injuries_fatal);
    }
    if (null == this.injuries_incapacitating) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.injuries_incapacitating);
    }
    if (null == this.injuries_non_incapacitating) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.injuries_non_incapacitating);
    }
    if (null == this.injuries_reported_not_evident) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.injuries_reported_not_evident);
    }
    if (null == this.injuries_no_indication) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.injuries_no_indication);
    }
    if (null == this.injuries_unknown) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.injuries_unknown);
    }
    if (null == this.crash_hour) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.crash_hour);
    }
    if (null == this.crash_day_of_week) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.crash_day_of_week);
    }
    if (null == this.crash_month) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.crash_month);
    }
    if (null == this.latitude) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    org.apache.sqoop.lib.BigDecimalSerializer.write(this.latitude, __dataOut);
    }
    if (null == this.longitude) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    org.apache.sqoop.lib.BigDecimalSerializer.write(this.longitude, __dataOut);
    }
    if (null == this.location) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, location);
    }
  }
  private static final DelimiterSet __outputDelimiters = new DelimiterSet((char) 44, (char) 10, (char) 0, (char) 0, false);
  public String toString() {
    return toString(__outputDelimiters, true);
  }
  public String toString(DelimiterSet delimiters) {
    return toString(delimiters, true);
  }
  public String toString(boolean useRecordDelim) {
    return toString(__outputDelimiters, useRecordDelim);
  }
  public String toString(DelimiterSet delimiters, boolean useRecordDelim) {
    StringBuilder __sb = new StringBuilder();
    char fieldDelim = delimiters.getFieldsTerminatedBy();
    __sb.append(FieldFormatter.escapeAndEnclose(crash_record_id==null?"null":crash_record_id, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(crash_date_est_i==null?"null":crash_date_est_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(crash_date==null?"null":"" + crash_date, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(posted_speed_limit==null?"null":"" + posted_speed_limit, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(traffic_control_device==null?"null":traffic_control_device, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(device_condition==null?"null":device_condition, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(weather_condition==null?"null":weather_condition, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(lighting_condition==null?"null":lighting_condition, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(first_crash_type==null?"null":first_crash_type, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(trafficway_type==null?"null":trafficway_type, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(lane_cnt==null?"null":"" + lane_cnt, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(alignment==null?"null":alignment, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(roadway_surface_cond==null?"null":roadway_surface_cond, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(road_defect==null?"null":road_defect, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(report_type==null?"null":report_type, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(crash_type==null?"null":crash_type, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(intersection_related_i==null?"null":intersection_related_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(not_right_of_way_i==null?"null":not_right_of_way_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(hit_and_run_i==null?"null":hit_and_run_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(damage==null?"null":damage, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(date_police_notified==null?"null":"" + date_police_notified, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(prim_contributory_cause==null?"null":prim_contributory_cause, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(sec_contributory_cause==null?"null":sec_contributory_cause, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(street_no==null?"null":"" + street_no, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(street_direction==null?"null":street_direction, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(street_name==null?"null":street_name, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(beat_of_occurrence==null?"null":"" + beat_of_occurrence, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(photos_taken_i==null?"null":photos_taken_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(statements_taken_i==null?"null":statements_taken_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(dooring_i==null?"null":dooring_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(work_zone_i==null?"null":work_zone_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(work_zone_type==null?"null":work_zone_type, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(workers_present_i==null?"null":workers_present_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(num_units==null?"null":"" + num_units, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(most_severe_injury==null?"null":most_severe_injury, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(injuries_total==null?"null":"" + injuries_total, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(injuries_fatal==null?"null":"" + injuries_fatal, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(injuries_incapacitating==null?"null":"" + injuries_incapacitating, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(injuries_non_incapacitating==null?"null":"" + injuries_non_incapacitating, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(injuries_reported_not_evident==null?"null":"" + injuries_reported_not_evident, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(injuries_no_indication==null?"null":"" + injuries_no_indication, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(injuries_unknown==null?"null":"" + injuries_unknown, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(crash_hour==null?"null":"" + crash_hour, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(crash_day_of_week==null?"null":"" + crash_day_of_week, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(crash_month==null?"null":"" + crash_month, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(latitude==null?"null":latitude.toPlainString(), delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(longitude==null?"null":longitude.toPlainString(), delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(location==null?"null":location, delimiters));
    if (useRecordDelim) {
      __sb.append(delimiters.getLinesTerminatedBy());
    }
    return __sb.toString();
  }
  public void toString0(DelimiterSet delimiters, StringBuilder __sb, char fieldDelim) {
    __sb.append(FieldFormatter.escapeAndEnclose(crash_record_id==null?"null":crash_record_id, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(crash_date_est_i==null?"null":crash_date_est_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(crash_date==null?"null":"" + crash_date, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(posted_speed_limit==null?"null":"" + posted_speed_limit, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(traffic_control_device==null?"null":traffic_control_device, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(device_condition==null?"null":device_condition, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(weather_condition==null?"null":weather_condition, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(lighting_condition==null?"null":lighting_condition, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(first_crash_type==null?"null":first_crash_type, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(trafficway_type==null?"null":trafficway_type, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(lane_cnt==null?"null":"" + lane_cnt, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(alignment==null?"null":alignment, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(roadway_surface_cond==null?"null":roadway_surface_cond, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(road_defect==null?"null":road_defect, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(report_type==null?"null":report_type, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(crash_type==null?"null":crash_type, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(intersection_related_i==null?"null":intersection_related_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(not_right_of_way_i==null?"null":not_right_of_way_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(hit_and_run_i==null?"null":hit_and_run_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(damage==null?"null":damage, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(date_police_notified==null?"null":"" + date_police_notified, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(prim_contributory_cause==null?"null":prim_contributory_cause, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(sec_contributory_cause==null?"null":sec_contributory_cause, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(street_no==null?"null":"" + street_no, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(street_direction==null?"null":street_direction, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(street_name==null?"null":street_name, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(beat_of_occurrence==null?"null":"" + beat_of_occurrence, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(photos_taken_i==null?"null":photos_taken_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(statements_taken_i==null?"null":statements_taken_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(dooring_i==null?"null":dooring_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(work_zone_i==null?"null":work_zone_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(work_zone_type==null?"null":work_zone_type, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(workers_present_i==null?"null":workers_present_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(num_units==null?"null":"" + num_units, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(most_severe_injury==null?"null":most_severe_injury, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(injuries_total==null?"null":"" + injuries_total, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(injuries_fatal==null?"null":"" + injuries_fatal, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(injuries_incapacitating==null?"null":"" + injuries_incapacitating, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(injuries_non_incapacitating==null?"null":"" + injuries_non_incapacitating, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(injuries_reported_not_evident==null?"null":"" + injuries_reported_not_evident, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(injuries_no_indication==null?"null":"" + injuries_no_indication, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(injuries_unknown==null?"null":"" + injuries_unknown, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(crash_hour==null?"null":"" + crash_hour, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(crash_day_of_week==null?"null":"" + crash_day_of_week, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(crash_month==null?"null":"" + crash_month, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(latitude==null?"null":latitude.toPlainString(), delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(longitude==null?"null":longitude.toPlainString(), delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(location==null?"null":location, delimiters));
  }
  private static final DelimiterSet __inputDelimiters = new DelimiterSet((char) 44, (char) 10, (char) 0, (char) 0, false);
  private RecordParser __parser;
  public void parse(Text __record) throws RecordParser.ParseError {
    if (null == this.__parser) {
      this.__parser = new RecordParser(__inputDelimiters);
    }
    List<String> __fields = this.__parser.parseRecord(__record);
    __loadFromFields(__fields);
  }

  public void parse(CharSequence __record) throws RecordParser.ParseError {
    if (null == this.__parser) {
      this.__parser = new RecordParser(__inputDelimiters);
    }
    List<String> __fields = this.__parser.parseRecord(__record);
    __loadFromFields(__fields);
  }

  public void parse(byte [] __record) throws RecordParser.ParseError {
    if (null == this.__parser) {
      this.__parser = new RecordParser(__inputDelimiters);
    }
    List<String> __fields = this.__parser.parseRecord(__record);
    __loadFromFields(__fields);
  }

  public void parse(char [] __record) throws RecordParser.ParseError {
    if (null == this.__parser) {
      this.__parser = new RecordParser(__inputDelimiters);
    }
    List<String> __fields = this.__parser.parseRecord(__record);
    __loadFromFields(__fields);
  }

  public void parse(ByteBuffer __record) throws RecordParser.ParseError {
    if (null == this.__parser) {
      this.__parser = new RecordParser(__inputDelimiters);
    }
    List<String> __fields = this.__parser.parseRecord(__record);
    __loadFromFields(__fields);
  }

  public void parse(CharBuffer __record) throws RecordParser.ParseError {
    if (null == this.__parser) {
      this.__parser = new RecordParser(__inputDelimiters);
    }
    List<String> __fields = this.__parser.parseRecord(__record);
    __loadFromFields(__fields);
  }

  private void __loadFromFields(List<String> fields) {
    Iterator<String> __it = fields.listIterator();
    String __cur_str = null;
    try {
    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.crash_record_id = null; } else {
      this.crash_record_id = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.crash_date_est_i = null; } else {
      this.crash_date_est_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.crash_date = null; } else {
      this.crash_date = java.sql.Timestamp.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.posted_speed_limit = null; } else {
      this.posted_speed_limit = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.traffic_control_device = null; } else {
      this.traffic_control_device = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.device_condition = null; } else {
      this.device_condition = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.weather_condition = null; } else {
      this.weather_condition = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.lighting_condition = null; } else {
      this.lighting_condition = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.first_crash_type = null; } else {
      this.first_crash_type = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.trafficway_type = null; } else {
      this.trafficway_type = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.lane_cnt = null; } else {
      this.lane_cnt = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.alignment = null; } else {
      this.alignment = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.roadway_surface_cond = null; } else {
      this.roadway_surface_cond = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.road_defect = null; } else {
      this.road_defect = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.report_type = null; } else {
      this.report_type = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.crash_type = null; } else {
      this.crash_type = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.intersection_related_i = null; } else {
      this.intersection_related_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.not_right_of_way_i = null; } else {
      this.not_right_of_way_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.hit_and_run_i = null; } else {
      this.hit_and_run_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.damage = null; } else {
      this.damage = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.date_police_notified = null; } else {
      this.date_police_notified = java.sql.Timestamp.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.prim_contributory_cause = null; } else {
      this.prim_contributory_cause = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.sec_contributory_cause = null; } else {
      this.sec_contributory_cause = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.street_no = null; } else {
      this.street_no = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.street_direction = null; } else {
      this.street_direction = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.street_name = null; } else {
      this.street_name = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.beat_of_occurrence = null; } else {
      this.beat_of_occurrence = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.photos_taken_i = null; } else {
      this.photos_taken_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.statements_taken_i = null; } else {
      this.statements_taken_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.dooring_i = null; } else {
      this.dooring_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.work_zone_i = null; } else {
      this.work_zone_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.work_zone_type = null; } else {
      this.work_zone_type = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.workers_present_i = null; } else {
      this.workers_present_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.num_units = null; } else {
      this.num_units = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.most_severe_injury = null; } else {
      this.most_severe_injury = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.injuries_total = null; } else {
      this.injuries_total = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.injuries_fatal = null; } else {
      this.injuries_fatal = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.injuries_incapacitating = null; } else {
      this.injuries_incapacitating = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.injuries_non_incapacitating = null; } else {
      this.injuries_non_incapacitating = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.injuries_reported_not_evident = null; } else {
      this.injuries_reported_not_evident = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.injuries_no_indication = null; } else {
      this.injuries_no_indication = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.injuries_unknown = null; } else {
      this.injuries_unknown = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.crash_hour = null; } else {
      this.crash_hour = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.crash_day_of_week = null; } else {
      this.crash_day_of_week = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.crash_month = null; } else {
      this.crash_month = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.latitude = null; } else {
      this.latitude = new java.math.BigDecimal(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.longitude = null; } else {
      this.longitude = new java.math.BigDecimal(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.location = null; } else {
      this.location = __cur_str;
    }

    } catch (RuntimeException e) {    throw new RuntimeException("Can't parse input data: '" + __cur_str + "'", e);    }  }

  private void __loadFromFields0(Iterator<String> __it) {
    String __cur_str = null;
    try {
    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.crash_record_id = null; } else {
      this.crash_record_id = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.crash_date_est_i = null; } else {
      this.crash_date_est_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.crash_date = null; } else {
      this.crash_date = java.sql.Timestamp.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.posted_speed_limit = null; } else {
      this.posted_speed_limit = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.traffic_control_device = null; } else {
      this.traffic_control_device = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.device_condition = null; } else {
      this.device_condition = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.weather_condition = null; } else {
      this.weather_condition = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.lighting_condition = null; } else {
      this.lighting_condition = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.first_crash_type = null; } else {
      this.first_crash_type = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.trafficway_type = null; } else {
      this.trafficway_type = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.lane_cnt = null; } else {
      this.lane_cnt = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.alignment = null; } else {
      this.alignment = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.roadway_surface_cond = null; } else {
      this.roadway_surface_cond = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.road_defect = null; } else {
      this.road_defect = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.report_type = null; } else {
      this.report_type = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.crash_type = null; } else {
      this.crash_type = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.intersection_related_i = null; } else {
      this.intersection_related_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.not_right_of_way_i = null; } else {
      this.not_right_of_way_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.hit_and_run_i = null; } else {
      this.hit_and_run_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.damage = null; } else {
      this.damage = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.date_police_notified = null; } else {
      this.date_police_notified = java.sql.Timestamp.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.prim_contributory_cause = null; } else {
      this.prim_contributory_cause = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.sec_contributory_cause = null; } else {
      this.sec_contributory_cause = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.street_no = null; } else {
      this.street_no = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.street_direction = null; } else {
      this.street_direction = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.street_name = null; } else {
      this.street_name = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.beat_of_occurrence = null; } else {
      this.beat_of_occurrence = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.photos_taken_i = null; } else {
      this.photos_taken_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.statements_taken_i = null; } else {
      this.statements_taken_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.dooring_i = null; } else {
      this.dooring_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.work_zone_i = null; } else {
      this.work_zone_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.work_zone_type = null; } else {
      this.work_zone_type = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.workers_present_i = null; } else {
      this.workers_present_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.num_units = null; } else {
      this.num_units = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.most_severe_injury = null; } else {
      this.most_severe_injury = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.injuries_total = null; } else {
      this.injuries_total = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.injuries_fatal = null; } else {
      this.injuries_fatal = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.injuries_incapacitating = null; } else {
      this.injuries_incapacitating = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.injuries_non_incapacitating = null; } else {
      this.injuries_non_incapacitating = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.injuries_reported_not_evident = null; } else {
      this.injuries_reported_not_evident = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.injuries_no_indication = null; } else {
      this.injuries_no_indication = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.injuries_unknown = null; } else {
      this.injuries_unknown = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.crash_hour = null; } else {
      this.crash_hour = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.crash_day_of_week = null; } else {
      this.crash_day_of_week = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.crash_month = null; } else {
      this.crash_month = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.latitude = null; } else {
      this.latitude = new java.math.BigDecimal(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.longitude = null; } else {
      this.longitude = new java.math.BigDecimal(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.location = null; } else {
      this.location = __cur_str;
    }

    } catch (RuntimeException e) {    throw new RuntimeException("Can't parse input data: '" + __cur_str + "'", e);    }  }

  public Object clone() throws CloneNotSupportedException {
    codegen_traffic_crashes_crashes o = (codegen_traffic_crashes_crashes) super.clone();
    o.crash_date = (o.crash_date != null) ? (java.sql.Timestamp) o.crash_date.clone() : null;
    o.date_police_notified = (o.date_police_notified != null) ? (java.sql.Timestamp) o.date_police_notified.clone() : null;
    return o;
  }

  public void clone0(codegen_traffic_crashes_crashes o) throws CloneNotSupportedException {
    o.crash_date = (o.crash_date != null) ? (java.sql.Timestamp) o.crash_date.clone() : null;
    o.date_police_notified = (o.date_police_notified != null) ? (java.sql.Timestamp) o.date_police_notified.clone() : null;
  }

  public Map<String, Object> getFieldMap() {
    Map<String, Object> __sqoop$field_map = new HashMap<String, Object>();
    __sqoop$field_map.put("crash_record_id", this.crash_record_id);
    __sqoop$field_map.put("crash_date_est_i", this.crash_date_est_i);
    __sqoop$field_map.put("crash_date", this.crash_date);
    __sqoop$field_map.put("posted_speed_limit", this.posted_speed_limit);
    __sqoop$field_map.put("traffic_control_device", this.traffic_control_device);
    __sqoop$field_map.put("device_condition", this.device_condition);
    __sqoop$field_map.put("weather_condition", this.weather_condition);
    __sqoop$field_map.put("lighting_condition", this.lighting_condition);
    __sqoop$field_map.put("first_crash_type", this.first_crash_type);
    __sqoop$field_map.put("trafficway_type", this.trafficway_type);
    __sqoop$field_map.put("lane_cnt", this.lane_cnt);
    __sqoop$field_map.put("alignment", this.alignment);
    __sqoop$field_map.put("roadway_surface_cond", this.roadway_surface_cond);
    __sqoop$field_map.put("road_defect", this.road_defect);
    __sqoop$field_map.put("report_type", this.report_type);
    __sqoop$field_map.put("crash_type", this.crash_type);
    __sqoop$field_map.put("intersection_related_i", this.intersection_related_i);
    __sqoop$field_map.put("not_right_of_way_i", this.not_right_of_way_i);
    __sqoop$field_map.put("hit_and_run_i", this.hit_and_run_i);
    __sqoop$field_map.put("damage", this.damage);
    __sqoop$field_map.put("date_police_notified", this.date_police_notified);
    __sqoop$field_map.put("prim_contributory_cause", this.prim_contributory_cause);
    __sqoop$field_map.put("sec_contributory_cause", this.sec_contributory_cause);
    __sqoop$field_map.put("street_no", this.street_no);
    __sqoop$field_map.put("street_direction", this.street_direction);
    __sqoop$field_map.put("street_name", this.street_name);
    __sqoop$field_map.put("beat_of_occurrence", this.beat_of_occurrence);
    __sqoop$field_map.put("photos_taken_i", this.photos_taken_i);
    __sqoop$field_map.put("statements_taken_i", this.statements_taken_i);
    __sqoop$field_map.put("dooring_i", this.dooring_i);
    __sqoop$field_map.put("work_zone_i", this.work_zone_i);
    __sqoop$field_map.put("work_zone_type", this.work_zone_type);
    __sqoop$field_map.put("workers_present_i", this.workers_present_i);
    __sqoop$field_map.put("num_units", this.num_units);
    __sqoop$field_map.put("most_severe_injury", this.most_severe_injury);
    __sqoop$field_map.put("injuries_total", this.injuries_total);
    __sqoop$field_map.put("injuries_fatal", this.injuries_fatal);
    __sqoop$field_map.put("injuries_incapacitating", this.injuries_incapacitating);
    __sqoop$field_map.put("injuries_non_incapacitating", this.injuries_non_incapacitating);
    __sqoop$field_map.put("injuries_reported_not_evident", this.injuries_reported_not_evident);
    __sqoop$field_map.put("injuries_no_indication", this.injuries_no_indication);
    __sqoop$field_map.put("injuries_unknown", this.injuries_unknown);
    __sqoop$field_map.put("crash_hour", this.crash_hour);
    __sqoop$field_map.put("crash_day_of_week", this.crash_day_of_week);
    __sqoop$field_map.put("crash_month", this.crash_month);
    __sqoop$field_map.put("latitude", this.latitude);
    __sqoop$field_map.put("longitude", this.longitude);
    __sqoop$field_map.put("location", this.location);
    return __sqoop$field_map;
  }

  public void getFieldMap0(Map<String, Object> __sqoop$field_map) {
    __sqoop$field_map.put("crash_record_id", this.crash_record_id);
    __sqoop$field_map.put("crash_date_est_i", this.crash_date_est_i);
    __sqoop$field_map.put("crash_date", this.crash_date);
    __sqoop$field_map.put("posted_speed_limit", this.posted_speed_limit);
    __sqoop$field_map.put("traffic_control_device", this.traffic_control_device);
    __sqoop$field_map.put("device_condition", this.device_condition);
    __sqoop$field_map.put("weather_condition", this.weather_condition);
    __sqoop$field_map.put("lighting_condition", this.lighting_condition);
    __sqoop$field_map.put("first_crash_type", this.first_crash_type);
    __sqoop$field_map.put("trafficway_type", this.trafficway_type);
    __sqoop$field_map.put("lane_cnt", this.lane_cnt);
    __sqoop$field_map.put("alignment", this.alignment);
    __sqoop$field_map.put("roadway_surface_cond", this.roadway_surface_cond);
    __sqoop$field_map.put("road_defect", this.road_defect);
    __sqoop$field_map.put("report_type", this.report_type);
    __sqoop$field_map.put("crash_type", this.crash_type);
    __sqoop$field_map.put("intersection_related_i", this.intersection_related_i);
    __sqoop$field_map.put("not_right_of_way_i", this.not_right_of_way_i);
    __sqoop$field_map.put("hit_and_run_i", this.hit_and_run_i);
    __sqoop$field_map.put("damage", this.damage);
    __sqoop$field_map.put("date_police_notified", this.date_police_notified);
    __sqoop$field_map.put("prim_contributory_cause", this.prim_contributory_cause);
    __sqoop$field_map.put("sec_contributory_cause", this.sec_contributory_cause);
    __sqoop$field_map.put("street_no", this.street_no);
    __sqoop$field_map.put("street_direction", this.street_direction);
    __sqoop$field_map.put("street_name", this.street_name);
    __sqoop$field_map.put("beat_of_occurrence", this.beat_of_occurrence);
    __sqoop$field_map.put("photos_taken_i", this.photos_taken_i);
    __sqoop$field_map.put("statements_taken_i", this.statements_taken_i);
    __sqoop$field_map.put("dooring_i", this.dooring_i);
    __sqoop$field_map.put("work_zone_i", this.work_zone_i);
    __sqoop$field_map.put("work_zone_type", this.work_zone_type);
    __sqoop$field_map.put("workers_present_i", this.workers_present_i);
    __sqoop$field_map.put("num_units", this.num_units);
    __sqoop$field_map.put("most_severe_injury", this.most_severe_injury);
    __sqoop$field_map.put("injuries_total", this.injuries_total);
    __sqoop$field_map.put("injuries_fatal", this.injuries_fatal);
    __sqoop$field_map.put("injuries_incapacitating", this.injuries_incapacitating);
    __sqoop$field_map.put("injuries_non_incapacitating", this.injuries_non_incapacitating);
    __sqoop$field_map.put("injuries_reported_not_evident", this.injuries_reported_not_evident);
    __sqoop$field_map.put("injuries_no_indication", this.injuries_no_indication);
    __sqoop$field_map.put("injuries_unknown", this.injuries_unknown);
    __sqoop$field_map.put("crash_hour", this.crash_hour);
    __sqoop$field_map.put("crash_day_of_week", this.crash_day_of_week);
    __sqoop$field_map.put("crash_month", this.crash_month);
    __sqoop$field_map.put("latitude", this.latitude);
    __sqoop$field_map.put("longitude", this.longitude);
    __sqoop$field_map.put("location", this.location);
  }

  public void setField(String __fieldName, Object __fieldVal) {
    if (!setters.containsKey(__fieldName)) {
      throw new RuntimeException("No such field:"+__fieldName);
    }
    setters.get(__fieldName).setField(__fieldVal);
  }

}

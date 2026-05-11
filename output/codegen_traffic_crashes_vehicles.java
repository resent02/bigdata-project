// ORM class for table 'traffic_crashes_vehicles'
// WARNING: This class is AUTO-GENERATED. Modify at your own risk.
//
// Debug information:
// Generated date: Mon May 11 13:35:30 MSK 2026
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

public class codegen_traffic_crashes_vehicles extends SqoopRecord  implements DBWritable, Writable {
  private final int PROTOCOL_VERSION = 3;
  public int getClassFormatVersion() { return PROTOCOL_VERSION; }
  public static interface FieldSetterCommand {    void setField(Object value);  }  protected ResultSet __cur_result_set;
  private Map<String, FieldSetterCommand> setters = new HashMap<String, FieldSetterCommand>();
  private void init0() {
    setters.put("crash_unit_id", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.crash_unit_id = (Long)value;
      }
    });
    setters.put("crash_record_id", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.crash_record_id = (String)value;
      }
    });
    setters.put("crash_date", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.crash_date = (java.sql.Timestamp)value;
      }
    });
    setters.put("unit_no", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.unit_no = (Integer)value;
      }
    });
    setters.put("unit_type", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.unit_type = (String)value;
      }
    });
    setters.put("num_passengers", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.num_passengers = (Integer)value;
      }
    });
    setters.put("vehicle_id", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.vehicle_id = (Long)value;
      }
    });
    setters.put("cmrc_veh_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.cmrc_veh_i = (String)value;
      }
    });
    setters.put("make", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.make = (String)value;
      }
    });
    setters.put("model", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.model = (String)value;
      }
    });
    setters.put("lic_plate_state", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.lic_plate_state = (String)value;
      }
    });
    setters.put("vehicle_year", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.vehicle_year = (Integer)value;
      }
    });
    setters.put("vehicle_defect", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.vehicle_defect = (String)value;
      }
    });
    setters.put("vehicle_type", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.vehicle_type = (String)value;
      }
    });
    setters.put("vehicle_use", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.vehicle_use = (String)value;
      }
    });
    setters.put("travel_direction", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.travel_direction = (String)value;
      }
    });
    setters.put("maneuver", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.maneuver = (String)value;
      }
    });
    setters.put("towed_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.towed_i = (String)value;
      }
    });
    setters.put("fire_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.fire_i = (String)value;
      }
    });
    setters.put("occupant_cnt", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.occupant_cnt = (Integer)value;
      }
    });
    setters.put("exceed_speed_limit_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.exceed_speed_limit_i = (String)value;
      }
    });
    setters.put("towed_by", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.towed_by = (String)value;
      }
    });
    setters.put("towed_to", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.towed_to = (String)value;
      }
    });
    setters.put("area_00_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.area_00_i = (String)value;
      }
    });
    setters.put("area_01_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.area_01_i = (String)value;
      }
    });
    setters.put("area_02_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.area_02_i = (String)value;
      }
    });
    setters.put("area_03_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.area_03_i = (String)value;
      }
    });
    setters.put("area_04_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.area_04_i = (String)value;
      }
    });
    setters.put("area_05_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.area_05_i = (String)value;
      }
    });
    setters.put("area_06_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.area_06_i = (String)value;
      }
    });
    setters.put("area_07_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.area_07_i = (String)value;
      }
    });
    setters.put("area_08_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.area_08_i = (String)value;
      }
    });
    setters.put("area_09_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.area_09_i = (String)value;
      }
    });
    setters.put("area_10_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.area_10_i = (String)value;
      }
    });
    setters.put("area_11_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.area_11_i = (String)value;
      }
    });
    setters.put("area_12_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.area_12_i = (String)value;
      }
    });
    setters.put("area_99_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.area_99_i = (String)value;
      }
    });
    setters.put("first_contact_point", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.first_contact_point = (String)value;
      }
    });
    setters.put("cmv_id", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.cmv_id = (String)value;
      }
    });
    setters.put("usdot_no", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.usdot_no = (String)value;
      }
    });
    setters.put("ccmc_no", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.ccmc_no = (String)value;
      }
    });
    setters.put("ilcc_no", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.ilcc_no = (String)value;
      }
    });
    setters.put("commercial_src", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.commercial_src = (String)value;
      }
    });
    setters.put("gvwr", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.gvwr = (String)value;
      }
    });
    setters.put("carrier_name", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.carrier_name = (String)value;
      }
    });
    setters.put("carrier_state", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.carrier_state = (String)value;
      }
    });
    setters.put("carrier_city", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.carrier_city = (String)value;
      }
    });
    setters.put("hazmat_placards_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.hazmat_placards_i = (String)value;
      }
    });
    setters.put("hazmat_name", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.hazmat_name = (String)value;
      }
    });
    setters.put("un_no", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.un_no = (String)value;
      }
    });
    setters.put("hazmat_present_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.hazmat_present_i = (String)value;
      }
    });
    setters.put("hazmat_report_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.hazmat_report_i = (String)value;
      }
    });
    setters.put("hazmat_report_no", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.hazmat_report_no = (String)value;
      }
    });
    setters.put("mcs_report_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.mcs_report_i = (String)value;
      }
    });
    setters.put("mcs_report_no", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.mcs_report_no = (String)value;
      }
    });
    setters.put("hazmat_vio_cause_crash_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.hazmat_vio_cause_crash_i = (String)value;
      }
    });
    setters.put("mcs_vio_cause_crash_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.mcs_vio_cause_crash_i = (String)value;
      }
    });
    setters.put("idot_permit_no", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.idot_permit_no = (String)value;
      }
    });
    setters.put("wide_load_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.wide_load_i = (String)value;
      }
    });
    setters.put("trailer1_width", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.trailer1_width = (String)value;
      }
    });
    setters.put("trailer2_width", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.trailer2_width = (String)value;
      }
    });
    setters.put("trailer1_length", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.trailer1_length = (String)value;
      }
    });
    setters.put("trailer2_length", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.trailer2_length = (String)value;
      }
    });
    setters.put("total_vehicle_length", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.total_vehicle_length = (String)value;
      }
    });
    setters.put("axle_cnt", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.axle_cnt = (Integer)value;
      }
    });
    setters.put("vehicle_config", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.vehicle_config = (String)value;
      }
    });
    setters.put("cargo_body_type", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.cargo_body_type = (String)value;
      }
    });
    setters.put("load_type", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.load_type = (String)value;
      }
    });
    setters.put("hazmat_out_of_service_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.hazmat_out_of_service_i = (String)value;
      }
    });
    setters.put("mcs_out_of_service_i", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.mcs_out_of_service_i = (String)value;
      }
    });
    setters.put("hazmat_class", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_vehicles.this.hazmat_class = (String)value;
      }
    });
  }
  public codegen_traffic_crashes_vehicles() {
    init0();
  }
  private Long crash_unit_id;
  public Long get_crash_unit_id() {
    return crash_unit_id;
  }
  public void set_crash_unit_id(Long crash_unit_id) {
    this.crash_unit_id = crash_unit_id;
  }
  public codegen_traffic_crashes_vehicles with_crash_unit_id(Long crash_unit_id) {
    this.crash_unit_id = crash_unit_id;
    return this;
  }
  private String crash_record_id;
  public String get_crash_record_id() {
    return crash_record_id;
  }
  public void set_crash_record_id(String crash_record_id) {
    this.crash_record_id = crash_record_id;
  }
  public codegen_traffic_crashes_vehicles with_crash_record_id(String crash_record_id) {
    this.crash_record_id = crash_record_id;
    return this;
  }
  private java.sql.Timestamp crash_date;
  public java.sql.Timestamp get_crash_date() {
    return crash_date;
  }
  public void set_crash_date(java.sql.Timestamp crash_date) {
    this.crash_date = crash_date;
  }
  public codegen_traffic_crashes_vehicles with_crash_date(java.sql.Timestamp crash_date) {
    this.crash_date = crash_date;
    return this;
  }
  private Integer unit_no;
  public Integer get_unit_no() {
    return unit_no;
  }
  public void set_unit_no(Integer unit_no) {
    this.unit_no = unit_no;
  }
  public codegen_traffic_crashes_vehicles with_unit_no(Integer unit_no) {
    this.unit_no = unit_no;
    return this;
  }
  private String unit_type;
  public String get_unit_type() {
    return unit_type;
  }
  public void set_unit_type(String unit_type) {
    this.unit_type = unit_type;
  }
  public codegen_traffic_crashes_vehicles with_unit_type(String unit_type) {
    this.unit_type = unit_type;
    return this;
  }
  private Integer num_passengers;
  public Integer get_num_passengers() {
    return num_passengers;
  }
  public void set_num_passengers(Integer num_passengers) {
    this.num_passengers = num_passengers;
  }
  public codegen_traffic_crashes_vehicles with_num_passengers(Integer num_passengers) {
    this.num_passengers = num_passengers;
    return this;
  }
  private Long vehicle_id;
  public Long get_vehicle_id() {
    return vehicle_id;
  }
  public void set_vehicle_id(Long vehicle_id) {
    this.vehicle_id = vehicle_id;
  }
  public codegen_traffic_crashes_vehicles with_vehicle_id(Long vehicle_id) {
    this.vehicle_id = vehicle_id;
    return this;
  }
  private String cmrc_veh_i;
  public String get_cmrc_veh_i() {
    return cmrc_veh_i;
  }
  public void set_cmrc_veh_i(String cmrc_veh_i) {
    this.cmrc_veh_i = cmrc_veh_i;
  }
  public codegen_traffic_crashes_vehicles with_cmrc_veh_i(String cmrc_veh_i) {
    this.cmrc_veh_i = cmrc_veh_i;
    return this;
  }
  private String make;
  public String get_make() {
    return make;
  }
  public void set_make(String make) {
    this.make = make;
  }
  public codegen_traffic_crashes_vehicles with_make(String make) {
    this.make = make;
    return this;
  }
  private String model;
  public String get_model() {
    return model;
  }
  public void set_model(String model) {
    this.model = model;
  }
  public codegen_traffic_crashes_vehicles with_model(String model) {
    this.model = model;
    return this;
  }
  private String lic_plate_state;
  public String get_lic_plate_state() {
    return lic_plate_state;
  }
  public void set_lic_plate_state(String lic_plate_state) {
    this.lic_plate_state = lic_plate_state;
  }
  public codegen_traffic_crashes_vehicles with_lic_plate_state(String lic_plate_state) {
    this.lic_plate_state = lic_plate_state;
    return this;
  }
  private Integer vehicle_year;
  public Integer get_vehicle_year() {
    return vehicle_year;
  }
  public void set_vehicle_year(Integer vehicle_year) {
    this.vehicle_year = vehicle_year;
  }
  public codegen_traffic_crashes_vehicles with_vehicle_year(Integer vehicle_year) {
    this.vehicle_year = vehicle_year;
    return this;
  }
  private String vehicle_defect;
  public String get_vehicle_defect() {
    return vehicle_defect;
  }
  public void set_vehicle_defect(String vehicle_defect) {
    this.vehicle_defect = vehicle_defect;
  }
  public codegen_traffic_crashes_vehicles with_vehicle_defect(String vehicle_defect) {
    this.vehicle_defect = vehicle_defect;
    return this;
  }
  private String vehicle_type;
  public String get_vehicle_type() {
    return vehicle_type;
  }
  public void set_vehicle_type(String vehicle_type) {
    this.vehicle_type = vehicle_type;
  }
  public codegen_traffic_crashes_vehicles with_vehicle_type(String vehicle_type) {
    this.vehicle_type = vehicle_type;
    return this;
  }
  private String vehicle_use;
  public String get_vehicle_use() {
    return vehicle_use;
  }
  public void set_vehicle_use(String vehicle_use) {
    this.vehicle_use = vehicle_use;
  }
  public codegen_traffic_crashes_vehicles with_vehicle_use(String vehicle_use) {
    this.vehicle_use = vehicle_use;
    return this;
  }
  private String travel_direction;
  public String get_travel_direction() {
    return travel_direction;
  }
  public void set_travel_direction(String travel_direction) {
    this.travel_direction = travel_direction;
  }
  public codegen_traffic_crashes_vehicles with_travel_direction(String travel_direction) {
    this.travel_direction = travel_direction;
    return this;
  }
  private String maneuver;
  public String get_maneuver() {
    return maneuver;
  }
  public void set_maneuver(String maneuver) {
    this.maneuver = maneuver;
  }
  public codegen_traffic_crashes_vehicles with_maneuver(String maneuver) {
    this.maneuver = maneuver;
    return this;
  }
  private String towed_i;
  public String get_towed_i() {
    return towed_i;
  }
  public void set_towed_i(String towed_i) {
    this.towed_i = towed_i;
  }
  public codegen_traffic_crashes_vehicles with_towed_i(String towed_i) {
    this.towed_i = towed_i;
    return this;
  }
  private String fire_i;
  public String get_fire_i() {
    return fire_i;
  }
  public void set_fire_i(String fire_i) {
    this.fire_i = fire_i;
  }
  public codegen_traffic_crashes_vehicles with_fire_i(String fire_i) {
    this.fire_i = fire_i;
    return this;
  }
  private Integer occupant_cnt;
  public Integer get_occupant_cnt() {
    return occupant_cnt;
  }
  public void set_occupant_cnt(Integer occupant_cnt) {
    this.occupant_cnt = occupant_cnt;
  }
  public codegen_traffic_crashes_vehicles with_occupant_cnt(Integer occupant_cnt) {
    this.occupant_cnt = occupant_cnt;
    return this;
  }
  private String exceed_speed_limit_i;
  public String get_exceed_speed_limit_i() {
    return exceed_speed_limit_i;
  }
  public void set_exceed_speed_limit_i(String exceed_speed_limit_i) {
    this.exceed_speed_limit_i = exceed_speed_limit_i;
  }
  public codegen_traffic_crashes_vehicles with_exceed_speed_limit_i(String exceed_speed_limit_i) {
    this.exceed_speed_limit_i = exceed_speed_limit_i;
    return this;
  }
  private String towed_by;
  public String get_towed_by() {
    return towed_by;
  }
  public void set_towed_by(String towed_by) {
    this.towed_by = towed_by;
  }
  public codegen_traffic_crashes_vehicles with_towed_by(String towed_by) {
    this.towed_by = towed_by;
    return this;
  }
  private String towed_to;
  public String get_towed_to() {
    return towed_to;
  }
  public void set_towed_to(String towed_to) {
    this.towed_to = towed_to;
  }
  public codegen_traffic_crashes_vehicles with_towed_to(String towed_to) {
    this.towed_to = towed_to;
    return this;
  }
  private String area_00_i;
  public String get_area_00_i() {
    return area_00_i;
  }
  public void set_area_00_i(String area_00_i) {
    this.area_00_i = area_00_i;
  }
  public codegen_traffic_crashes_vehicles with_area_00_i(String area_00_i) {
    this.area_00_i = area_00_i;
    return this;
  }
  private String area_01_i;
  public String get_area_01_i() {
    return area_01_i;
  }
  public void set_area_01_i(String area_01_i) {
    this.area_01_i = area_01_i;
  }
  public codegen_traffic_crashes_vehicles with_area_01_i(String area_01_i) {
    this.area_01_i = area_01_i;
    return this;
  }
  private String area_02_i;
  public String get_area_02_i() {
    return area_02_i;
  }
  public void set_area_02_i(String area_02_i) {
    this.area_02_i = area_02_i;
  }
  public codegen_traffic_crashes_vehicles with_area_02_i(String area_02_i) {
    this.area_02_i = area_02_i;
    return this;
  }
  private String area_03_i;
  public String get_area_03_i() {
    return area_03_i;
  }
  public void set_area_03_i(String area_03_i) {
    this.area_03_i = area_03_i;
  }
  public codegen_traffic_crashes_vehicles with_area_03_i(String area_03_i) {
    this.area_03_i = area_03_i;
    return this;
  }
  private String area_04_i;
  public String get_area_04_i() {
    return area_04_i;
  }
  public void set_area_04_i(String area_04_i) {
    this.area_04_i = area_04_i;
  }
  public codegen_traffic_crashes_vehicles with_area_04_i(String area_04_i) {
    this.area_04_i = area_04_i;
    return this;
  }
  private String area_05_i;
  public String get_area_05_i() {
    return area_05_i;
  }
  public void set_area_05_i(String area_05_i) {
    this.area_05_i = area_05_i;
  }
  public codegen_traffic_crashes_vehicles with_area_05_i(String area_05_i) {
    this.area_05_i = area_05_i;
    return this;
  }
  private String area_06_i;
  public String get_area_06_i() {
    return area_06_i;
  }
  public void set_area_06_i(String area_06_i) {
    this.area_06_i = area_06_i;
  }
  public codegen_traffic_crashes_vehicles with_area_06_i(String area_06_i) {
    this.area_06_i = area_06_i;
    return this;
  }
  private String area_07_i;
  public String get_area_07_i() {
    return area_07_i;
  }
  public void set_area_07_i(String area_07_i) {
    this.area_07_i = area_07_i;
  }
  public codegen_traffic_crashes_vehicles with_area_07_i(String area_07_i) {
    this.area_07_i = area_07_i;
    return this;
  }
  private String area_08_i;
  public String get_area_08_i() {
    return area_08_i;
  }
  public void set_area_08_i(String area_08_i) {
    this.area_08_i = area_08_i;
  }
  public codegen_traffic_crashes_vehicles with_area_08_i(String area_08_i) {
    this.area_08_i = area_08_i;
    return this;
  }
  private String area_09_i;
  public String get_area_09_i() {
    return area_09_i;
  }
  public void set_area_09_i(String area_09_i) {
    this.area_09_i = area_09_i;
  }
  public codegen_traffic_crashes_vehicles with_area_09_i(String area_09_i) {
    this.area_09_i = area_09_i;
    return this;
  }
  private String area_10_i;
  public String get_area_10_i() {
    return area_10_i;
  }
  public void set_area_10_i(String area_10_i) {
    this.area_10_i = area_10_i;
  }
  public codegen_traffic_crashes_vehicles with_area_10_i(String area_10_i) {
    this.area_10_i = area_10_i;
    return this;
  }
  private String area_11_i;
  public String get_area_11_i() {
    return area_11_i;
  }
  public void set_area_11_i(String area_11_i) {
    this.area_11_i = area_11_i;
  }
  public codegen_traffic_crashes_vehicles with_area_11_i(String area_11_i) {
    this.area_11_i = area_11_i;
    return this;
  }
  private String area_12_i;
  public String get_area_12_i() {
    return area_12_i;
  }
  public void set_area_12_i(String area_12_i) {
    this.area_12_i = area_12_i;
  }
  public codegen_traffic_crashes_vehicles with_area_12_i(String area_12_i) {
    this.area_12_i = area_12_i;
    return this;
  }
  private String area_99_i;
  public String get_area_99_i() {
    return area_99_i;
  }
  public void set_area_99_i(String area_99_i) {
    this.area_99_i = area_99_i;
  }
  public codegen_traffic_crashes_vehicles with_area_99_i(String area_99_i) {
    this.area_99_i = area_99_i;
    return this;
  }
  private String first_contact_point;
  public String get_first_contact_point() {
    return first_contact_point;
  }
  public void set_first_contact_point(String first_contact_point) {
    this.first_contact_point = first_contact_point;
  }
  public codegen_traffic_crashes_vehicles with_first_contact_point(String first_contact_point) {
    this.first_contact_point = first_contact_point;
    return this;
  }
  private String cmv_id;
  public String get_cmv_id() {
    return cmv_id;
  }
  public void set_cmv_id(String cmv_id) {
    this.cmv_id = cmv_id;
  }
  public codegen_traffic_crashes_vehicles with_cmv_id(String cmv_id) {
    this.cmv_id = cmv_id;
    return this;
  }
  private String usdot_no;
  public String get_usdot_no() {
    return usdot_no;
  }
  public void set_usdot_no(String usdot_no) {
    this.usdot_no = usdot_no;
  }
  public codegen_traffic_crashes_vehicles with_usdot_no(String usdot_no) {
    this.usdot_no = usdot_no;
    return this;
  }
  private String ccmc_no;
  public String get_ccmc_no() {
    return ccmc_no;
  }
  public void set_ccmc_no(String ccmc_no) {
    this.ccmc_no = ccmc_no;
  }
  public codegen_traffic_crashes_vehicles with_ccmc_no(String ccmc_no) {
    this.ccmc_no = ccmc_no;
    return this;
  }
  private String ilcc_no;
  public String get_ilcc_no() {
    return ilcc_no;
  }
  public void set_ilcc_no(String ilcc_no) {
    this.ilcc_no = ilcc_no;
  }
  public codegen_traffic_crashes_vehicles with_ilcc_no(String ilcc_no) {
    this.ilcc_no = ilcc_no;
    return this;
  }
  private String commercial_src;
  public String get_commercial_src() {
    return commercial_src;
  }
  public void set_commercial_src(String commercial_src) {
    this.commercial_src = commercial_src;
  }
  public codegen_traffic_crashes_vehicles with_commercial_src(String commercial_src) {
    this.commercial_src = commercial_src;
    return this;
  }
  private String gvwr;
  public String get_gvwr() {
    return gvwr;
  }
  public void set_gvwr(String gvwr) {
    this.gvwr = gvwr;
  }
  public codegen_traffic_crashes_vehicles with_gvwr(String gvwr) {
    this.gvwr = gvwr;
    return this;
  }
  private String carrier_name;
  public String get_carrier_name() {
    return carrier_name;
  }
  public void set_carrier_name(String carrier_name) {
    this.carrier_name = carrier_name;
  }
  public codegen_traffic_crashes_vehicles with_carrier_name(String carrier_name) {
    this.carrier_name = carrier_name;
    return this;
  }
  private String carrier_state;
  public String get_carrier_state() {
    return carrier_state;
  }
  public void set_carrier_state(String carrier_state) {
    this.carrier_state = carrier_state;
  }
  public codegen_traffic_crashes_vehicles with_carrier_state(String carrier_state) {
    this.carrier_state = carrier_state;
    return this;
  }
  private String carrier_city;
  public String get_carrier_city() {
    return carrier_city;
  }
  public void set_carrier_city(String carrier_city) {
    this.carrier_city = carrier_city;
  }
  public codegen_traffic_crashes_vehicles with_carrier_city(String carrier_city) {
    this.carrier_city = carrier_city;
    return this;
  }
  private String hazmat_placards_i;
  public String get_hazmat_placards_i() {
    return hazmat_placards_i;
  }
  public void set_hazmat_placards_i(String hazmat_placards_i) {
    this.hazmat_placards_i = hazmat_placards_i;
  }
  public codegen_traffic_crashes_vehicles with_hazmat_placards_i(String hazmat_placards_i) {
    this.hazmat_placards_i = hazmat_placards_i;
    return this;
  }
  private String hazmat_name;
  public String get_hazmat_name() {
    return hazmat_name;
  }
  public void set_hazmat_name(String hazmat_name) {
    this.hazmat_name = hazmat_name;
  }
  public codegen_traffic_crashes_vehicles with_hazmat_name(String hazmat_name) {
    this.hazmat_name = hazmat_name;
    return this;
  }
  private String un_no;
  public String get_un_no() {
    return un_no;
  }
  public void set_un_no(String un_no) {
    this.un_no = un_no;
  }
  public codegen_traffic_crashes_vehicles with_un_no(String un_no) {
    this.un_no = un_no;
    return this;
  }
  private String hazmat_present_i;
  public String get_hazmat_present_i() {
    return hazmat_present_i;
  }
  public void set_hazmat_present_i(String hazmat_present_i) {
    this.hazmat_present_i = hazmat_present_i;
  }
  public codegen_traffic_crashes_vehicles with_hazmat_present_i(String hazmat_present_i) {
    this.hazmat_present_i = hazmat_present_i;
    return this;
  }
  private String hazmat_report_i;
  public String get_hazmat_report_i() {
    return hazmat_report_i;
  }
  public void set_hazmat_report_i(String hazmat_report_i) {
    this.hazmat_report_i = hazmat_report_i;
  }
  public codegen_traffic_crashes_vehicles with_hazmat_report_i(String hazmat_report_i) {
    this.hazmat_report_i = hazmat_report_i;
    return this;
  }
  private String hazmat_report_no;
  public String get_hazmat_report_no() {
    return hazmat_report_no;
  }
  public void set_hazmat_report_no(String hazmat_report_no) {
    this.hazmat_report_no = hazmat_report_no;
  }
  public codegen_traffic_crashes_vehicles with_hazmat_report_no(String hazmat_report_no) {
    this.hazmat_report_no = hazmat_report_no;
    return this;
  }
  private String mcs_report_i;
  public String get_mcs_report_i() {
    return mcs_report_i;
  }
  public void set_mcs_report_i(String mcs_report_i) {
    this.mcs_report_i = mcs_report_i;
  }
  public codegen_traffic_crashes_vehicles with_mcs_report_i(String mcs_report_i) {
    this.mcs_report_i = mcs_report_i;
    return this;
  }
  private String mcs_report_no;
  public String get_mcs_report_no() {
    return mcs_report_no;
  }
  public void set_mcs_report_no(String mcs_report_no) {
    this.mcs_report_no = mcs_report_no;
  }
  public codegen_traffic_crashes_vehicles with_mcs_report_no(String mcs_report_no) {
    this.mcs_report_no = mcs_report_no;
    return this;
  }
  private String hazmat_vio_cause_crash_i;
  public String get_hazmat_vio_cause_crash_i() {
    return hazmat_vio_cause_crash_i;
  }
  public void set_hazmat_vio_cause_crash_i(String hazmat_vio_cause_crash_i) {
    this.hazmat_vio_cause_crash_i = hazmat_vio_cause_crash_i;
  }
  public codegen_traffic_crashes_vehicles with_hazmat_vio_cause_crash_i(String hazmat_vio_cause_crash_i) {
    this.hazmat_vio_cause_crash_i = hazmat_vio_cause_crash_i;
    return this;
  }
  private String mcs_vio_cause_crash_i;
  public String get_mcs_vio_cause_crash_i() {
    return mcs_vio_cause_crash_i;
  }
  public void set_mcs_vio_cause_crash_i(String mcs_vio_cause_crash_i) {
    this.mcs_vio_cause_crash_i = mcs_vio_cause_crash_i;
  }
  public codegen_traffic_crashes_vehicles with_mcs_vio_cause_crash_i(String mcs_vio_cause_crash_i) {
    this.mcs_vio_cause_crash_i = mcs_vio_cause_crash_i;
    return this;
  }
  private String idot_permit_no;
  public String get_idot_permit_no() {
    return idot_permit_no;
  }
  public void set_idot_permit_no(String idot_permit_no) {
    this.idot_permit_no = idot_permit_no;
  }
  public codegen_traffic_crashes_vehicles with_idot_permit_no(String idot_permit_no) {
    this.idot_permit_no = idot_permit_no;
    return this;
  }
  private String wide_load_i;
  public String get_wide_load_i() {
    return wide_load_i;
  }
  public void set_wide_load_i(String wide_load_i) {
    this.wide_load_i = wide_load_i;
  }
  public codegen_traffic_crashes_vehicles with_wide_load_i(String wide_load_i) {
    this.wide_load_i = wide_load_i;
    return this;
  }
  private String trailer1_width;
  public String get_trailer1_width() {
    return trailer1_width;
  }
  public void set_trailer1_width(String trailer1_width) {
    this.trailer1_width = trailer1_width;
  }
  public codegen_traffic_crashes_vehicles with_trailer1_width(String trailer1_width) {
    this.trailer1_width = trailer1_width;
    return this;
  }
  private String trailer2_width;
  public String get_trailer2_width() {
    return trailer2_width;
  }
  public void set_trailer2_width(String trailer2_width) {
    this.trailer2_width = trailer2_width;
  }
  public codegen_traffic_crashes_vehicles with_trailer2_width(String trailer2_width) {
    this.trailer2_width = trailer2_width;
    return this;
  }
  private String trailer1_length;
  public String get_trailer1_length() {
    return trailer1_length;
  }
  public void set_trailer1_length(String trailer1_length) {
    this.trailer1_length = trailer1_length;
  }
  public codegen_traffic_crashes_vehicles with_trailer1_length(String trailer1_length) {
    this.trailer1_length = trailer1_length;
    return this;
  }
  private String trailer2_length;
  public String get_trailer2_length() {
    return trailer2_length;
  }
  public void set_trailer2_length(String trailer2_length) {
    this.trailer2_length = trailer2_length;
  }
  public codegen_traffic_crashes_vehicles with_trailer2_length(String trailer2_length) {
    this.trailer2_length = trailer2_length;
    return this;
  }
  private String total_vehicle_length;
  public String get_total_vehicle_length() {
    return total_vehicle_length;
  }
  public void set_total_vehicle_length(String total_vehicle_length) {
    this.total_vehicle_length = total_vehicle_length;
  }
  public codegen_traffic_crashes_vehicles with_total_vehicle_length(String total_vehicle_length) {
    this.total_vehicle_length = total_vehicle_length;
    return this;
  }
  private Integer axle_cnt;
  public Integer get_axle_cnt() {
    return axle_cnt;
  }
  public void set_axle_cnt(Integer axle_cnt) {
    this.axle_cnt = axle_cnt;
  }
  public codegen_traffic_crashes_vehicles with_axle_cnt(Integer axle_cnt) {
    this.axle_cnt = axle_cnt;
    return this;
  }
  private String vehicle_config;
  public String get_vehicle_config() {
    return vehicle_config;
  }
  public void set_vehicle_config(String vehicle_config) {
    this.vehicle_config = vehicle_config;
  }
  public codegen_traffic_crashes_vehicles with_vehicle_config(String vehicle_config) {
    this.vehicle_config = vehicle_config;
    return this;
  }
  private String cargo_body_type;
  public String get_cargo_body_type() {
    return cargo_body_type;
  }
  public void set_cargo_body_type(String cargo_body_type) {
    this.cargo_body_type = cargo_body_type;
  }
  public codegen_traffic_crashes_vehicles with_cargo_body_type(String cargo_body_type) {
    this.cargo_body_type = cargo_body_type;
    return this;
  }
  private String load_type;
  public String get_load_type() {
    return load_type;
  }
  public void set_load_type(String load_type) {
    this.load_type = load_type;
  }
  public codegen_traffic_crashes_vehicles with_load_type(String load_type) {
    this.load_type = load_type;
    return this;
  }
  private String hazmat_out_of_service_i;
  public String get_hazmat_out_of_service_i() {
    return hazmat_out_of_service_i;
  }
  public void set_hazmat_out_of_service_i(String hazmat_out_of_service_i) {
    this.hazmat_out_of_service_i = hazmat_out_of_service_i;
  }
  public codegen_traffic_crashes_vehicles with_hazmat_out_of_service_i(String hazmat_out_of_service_i) {
    this.hazmat_out_of_service_i = hazmat_out_of_service_i;
    return this;
  }
  private String mcs_out_of_service_i;
  public String get_mcs_out_of_service_i() {
    return mcs_out_of_service_i;
  }
  public void set_mcs_out_of_service_i(String mcs_out_of_service_i) {
    this.mcs_out_of_service_i = mcs_out_of_service_i;
  }
  public codegen_traffic_crashes_vehicles with_mcs_out_of_service_i(String mcs_out_of_service_i) {
    this.mcs_out_of_service_i = mcs_out_of_service_i;
    return this;
  }
  private String hazmat_class;
  public String get_hazmat_class() {
    return hazmat_class;
  }
  public void set_hazmat_class(String hazmat_class) {
    this.hazmat_class = hazmat_class;
  }
  public codegen_traffic_crashes_vehicles with_hazmat_class(String hazmat_class) {
    this.hazmat_class = hazmat_class;
    return this;
  }
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof codegen_traffic_crashes_vehicles)) {
      return false;
    }
    codegen_traffic_crashes_vehicles that = (codegen_traffic_crashes_vehicles) o;
    boolean equal = true;
    equal = equal && (this.crash_unit_id == null ? that.crash_unit_id == null : this.crash_unit_id.equals(that.crash_unit_id));
    equal = equal && (this.crash_record_id == null ? that.crash_record_id == null : this.crash_record_id.equals(that.crash_record_id));
    equal = equal && (this.crash_date == null ? that.crash_date == null : this.crash_date.equals(that.crash_date));
    equal = equal && (this.unit_no == null ? that.unit_no == null : this.unit_no.equals(that.unit_no));
    equal = equal && (this.unit_type == null ? that.unit_type == null : this.unit_type.equals(that.unit_type));
    equal = equal && (this.num_passengers == null ? that.num_passengers == null : this.num_passengers.equals(that.num_passengers));
    equal = equal && (this.vehicle_id == null ? that.vehicle_id == null : this.vehicle_id.equals(that.vehicle_id));
    equal = equal && (this.cmrc_veh_i == null ? that.cmrc_veh_i == null : this.cmrc_veh_i.equals(that.cmrc_veh_i));
    equal = equal && (this.make == null ? that.make == null : this.make.equals(that.make));
    equal = equal && (this.model == null ? that.model == null : this.model.equals(that.model));
    equal = equal && (this.lic_plate_state == null ? that.lic_plate_state == null : this.lic_plate_state.equals(that.lic_plate_state));
    equal = equal && (this.vehicle_year == null ? that.vehicle_year == null : this.vehicle_year.equals(that.vehicle_year));
    equal = equal && (this.vehicle_defect == null ? that.vehicle_defect == null : this.vehicle_defect.equals(that.vehicle_defect));
    equal = equal && (this.vehicle_type == null ? that.vehicle_type == null : this.vehicle_type.equals(that.vehicle_type));
    equal = equal && (this.vehicle_use == null ? that.vehicle_use == null : this.vehicle_use.equals(that.vehicle_use));
    equal = equal && (this.travel_direction == null ? that.travel_direction == null : this.travel_direction.equals(that.travel_direction));
    equal = equal && (this.maneuver == null ? that.maneuver == null : this.maneuver.equals(that.maneuver));
    equal = equal && (this.towed_i == null ? that.towed_i == null : this.towed_i.equals(that.towed_i));
    equal = equal && (this.fire_i == null ? that.fire_i == null : this.fire_i.equals(that.fire_i));
    equal = equal && (this.occupant_cnt == null ? that.occupant_cnt == null : this.occupant_cnt.equals(that.occupant_cnt));
    equal = equal && (this.exceed_speed_limit_i == null ? that.exceed_speed_limit_i == null : this.exceed_speed_limit_i.equals(that.exceed_speed_limit_i));
    equal = equal && (this.towed_by == null ? that.towed_by == null : this.towed_by.equals(that.towed_by));
    equal = equal && (this.towed_to == null ? that.towed_to == null : this.towed_to.equals(that.towed_to));
    equal = equal && (this.area_00_i == null ? that.area_00_i == null : this.area_00_i.equals(that.area_00_i));
    equal = equal && (this.area_01_i == null ? that.area_01_i == null : this.area_01_i.equals(that.area_01_i));
    equal = equal && (this.area_02_i == null ? that.area_02_i == null : this.area_02_i.equals(that.area_02_i));
    equal = equal && (this.area_03_i == null ? that.area_03_i == null : this.area_03_i.equals(that.area_03_i));
    equal = equal && (this.area_04_i == null ? that.area_04_i == null : this.area_04_i.equals(that.area_04_i));
    equal = equal && (this.area_05_i == null ? that.area_05_i == null : this.area_05_i.equals(that.area_05_i));
    equal = equal && (this.area_06_i == null ? that.area_06_i == null : this.area_06_i.equals(that.area_06_i));
    equal = equal && (this.area_07_i == null ? that.area_07_i == null : this.area_07_i.equals(that.area_07_i));
    equal = equal && (this.area_08_i == null ? that.area_08_i == null : this.area_08_i.equals(that.area_08_i));
    equal = equal && (this.area_09_i == null ? that.area_09_i == null : this.area_09_i.equals(that.area_09_i));
    equal = equal && (this.area_10_i == null ? that.area_10_i == null : this.area_10_i.equals(that.area_10_i));
    equal = equal && (this.area_11_i == null ? that.area_11_i == null : this.area_11_i.equals(that.area_11_i));
    equal = equal && (this.area_12_i == null ? that.area_12_i == null : this.area_12_i.equals(that.area_12_i));
    equal = equal && (this.area_99_i == null ? that.area_99_i == null : this.area_99_i.equals(that.area_99_i));
    equal = equal && (this.first_contact_point == null ? that.first_contact_point == null : this.first_contact_point.equals(that.first_contact_point));
    equal = equal && (this.cmv_id == null ? that.cmv_id == null : this.cmv_id.equals(that.cmv_id));
    equal = equal && (this.usdot_no == null ? that.usdot_no == null : this.usdot_no.equals(that.usdot_no));
    equal = equal && (this.ccmc_no == null ? that.ccmc_no == null : this.ccmc_no.equals(that.ccmc_no));
    equal = equal && (this.ilcc_no == null ? that.ilcc_no == null : this.ilcc_no.equals(that.ilcc_no));
    equal = equal && (this.commercial_src == null ? that.commercial_src == null : this.commercial_src.equals(that.commercial_src));
    equal = equal && (this.gvwr == null ? that.gvwr == null : this.gvwr.equals(that.gvwr));
    equal = equal && (this.carrier_name == null ? that.carrier_name == null : this.carrier_name.equals(that.carrier_name));
    equal = equal && (this.carrier_state == null ? that.carrier_state == null : this.carrier_state.equals(that.carrier_state));
    equal = equal && (this.carrier_city == null ? that.carrier_city == null : this.carrier_city.equals(that.carrier_city));
    equal = equal && (this.hazmat_placards_i == null ? that.hazmat_placards_i == null : this.hazmat_placards_i.equals(that.hazmat_placards_i));
    equal = equal && (this.hazmat_name == null ? that.hazmat_name == null : this.hazmat_name.equals(that.hazmat_name));
    equal = equal && (this.un_no == null ? that.un_no == null : this.un_no.equals(that.un_no));
    equal = equal && (this.hazmat_present_i == null ? that.hazmat_present_i == null : this.hazmat_present_i.equals(that.hazmat_present_i));
    equal = equal && (this.hazmat_report_i == null ? that.hazmat_report_i == null : this.hazmat_report_i.equals(that.hazmat_report_i));
    equal = equal && (this.hazmat_report_no == null ? that.hazmat_report_no == null : this.hazmat_report_no.equals(that.hazmat_report_no));
    equal = equal && (this.mcs_report_i == null ? that.mcs_report_i == null : this.mcs_report_i.equals(that.mcs_report_i));
    equal = equal && (this.mcs_report_no == null ? that.mcs_report_no == null : this.mcs_report_no.equals(that.mcs_report_no));
    equal = equal && (this.hazmat_vio_cause_crash_i == null ? that.hazmat_vio_cause_crash_i == null : this.hazmat_vio_cause_crash_i.equals(that.hazmat_vio_cause_crash_i));
    equal = equal && (this.mcs_vio_cause_crash_i == null ? that.mcs_vio_cause_crash_i == null : this.mcs_vio_cause_crash_i.equals(that.mcs_vio_cause_crash_i));
    equal = equal && (this.idot_permit_no == null ? that.idot_permit_no == null : this.idot_permit_no.equals(that.idot_permit_no));
    equal = equal && (this.wide_load_i == null ? that.wide_load_i == null : this.wide_load_i.equals(that.wide_load_i));
    equal = equal && (this.trailer1_width == null ? that.trailer1_width == null : this.trailer1_width.equals(that.trailer1_width));
    equal = equal && (this.trailer2_width == null ? that.trailer2_width == null : this.trailer2_width.equals(that.trailer2_width));
    equal = equal && (this.trailer1_length == null ? that.trailer1_length == null : this.trailer1_length.equals(that.trailer1_length));
    equal = equal && (this.trailer2_length == null ? that.trailer2_length == null : this.trailer2_length.equals(that.trailer2_length));
    equal = equal && (this.total_vehicle_length == null ? that.total_vehicle_length == null : this.total_vehicle_length.equals(that.total_vehicle_length));
    equal = equal && (this.axle_cnt == null ? that.axle_cnt == null : this.axle_cnt.equals(that.axle_cnt));
    equal = equal && (this.vehicle_config == null ? that.vehicle_config == null : this.vehicle_config.equals(that.vehicle_config));
    equal = equal && (this.cargo_body_type == null ? that.cargo_body_type == null : this.cargo_body_type.equals(that.cargo_body_type));
    equal = equal && (this.load_type == null ? that.load_type == null : this.load_type.equals(that.load_type));
    equal = equal && (this.hazmat_out_of_service_i == null ? that.hazmat_out_of_service_i == null : this.hazmat_out_of_service_i.equals(that.hazmat_out_of_service_i));
    equal = equal && (this.mcs_out_of_service_i == null ? that.mcs_out_of_service_i == null : this.mcs_out_of_service_i.equals(that.mcs_out_of_service_i));
    equal = equal && (this.hazmat_class == null ? that.hazmat_class == null : this.hazmat_class.equals(that.hazmat_class));
    return equal;
  }
  public boolean equals0(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof codegen_traffic_crashes_vehicles)) {
      return false;
    }
    codegen_traffic_crashes_vehicles that = (codegen_traffic_crashes_vehicles) o;
    boolean equal = true;
    equal = equal && (this.crash_unit_id == null ? that.crash_unit_id == null : this.crash_unit_id.equals(that.crash_unit_id));
    equal = equal && (this.crash_record_id == null ? that.crash_record_id == null : this.crash_record_id.equals(that.crash_record_id));
    equal = equal && (this.crash_date == null ? that.crash_date == null : this.crash_date.equals(that.crash_date));
    equal = equal && (this.unit_no == null ? that.unit_no == null : this.unit_no.equals(that.unit_no));
    equal = equal && (this.unit_type == null ? that.unit_type == null : this.unit_type.equals(that.unit_type));
    equal = equal && (this.num_passengers == null ? that.num_passengers == null : this.num_passengers.equals(that.num_passengers));
    equal = equal && (this.vehicle_id == null ? that.vehicle_id == null : this.vehicle_id.equals(that.vehicle_id));
    equal = equal && (this.cmrc_veh_i == null ? that.cmrc_veh_i == null : this.cmrc_veh_i.equals(that.cmrc_veh_i));
    equal = equal && (this.make == null ? that.make == null : this.make.equals(that.make));
    equal = equal && (this.model == null ? that.model == null : this.model.equals(that.model));
    equal = equal && (this.lic_plate_state == null ? that.lic_plate_state == null : this.lic_plate_state.equals(that.lic_plate_state));
    equal = equal && (this.vehicle_year == null ? that.vehicle_year == null : this.vehicle_year.equals(that.vehicle_year));
    equal = equal && (this.vehicle_defect == null ? that.vehicle_defect == null : this.vehicle_defect.equals(that.vehicle_defect));
    equal = equal && (this.vehicle_type == null ? that.vehicle_type == null : this.vehicle_type.equals(that.vehicle_type));
    equal = equal && (this.vehicle_use == null ? that.vehicle_use == null : this.vehicle_use.equals(that.vehicle_use));
    equal = equal && (this.travel_direction == null ? that.travel_direction == null : this.travel_direction.equals(that.travel_direction));
    equal = equal && (this.maneuver == null ? that.maneuver == null : this.maneuver.equals(that.maneuver));
    equal = equal && (this.towed_i == null ? that.towed_i == null : this.towed_i.equals(that.towed_i));
    equal = equal && (this.fire_i == null ? that.fire_i == null : this.fire_i.equals(that.fire_i));
    equal = equal && (this.occupant_cnt == null ? that.occupant_cnt == null : this.occupant_cnt.equals(that.occupant_cnt));
    equal = equal && (this.exceed_speed_limit_i == null ? that.exceed_speed_limit_i == null : this.exceed_speed_limit_i.equals(that.exceed_speed_limit_i));
    equal = equal && (this.towed_by == null ? that.towed_by == null : this.towed_by.equals(that.towed_by));
    equal = equal && (this.towed_to == null ? that.towed_to == null : this.towed_to.equals(that.towed_to));
    equal = equal && (this.area_00_i == null ? that.area_00_i == null : this.area_00_i.equals(that.area_00_i));
    equal = equal && (this.area_01_i == null ? that.area_01_i == null : this.area_01_i.equals(that.area_01_i));
    equal = equal && (this.area_02_i == null ? that.area_02_i == null : this.area_02_i.equals(that.area_02_i));
    equal = equal && (this.area_03_i == null ? that.area_03_i == null : this.area_03_i.equals(that.area_03_i));
    equal = equal && (this.area_04_i == null ? that.area_04_i == null : this.area_04_i.equals(that.area_04_i));
    equal = equal && (this.area_05_i == null ? that.area_05_i == null : this.area_05_i.equals(that.area_05_i));
    equal = equal && (this.area_06_i == null ? that.area_06_i == null : this.area_06_i.equals(that.area_06_i));
    equal = equal && (this.area_07_i == null ? that.area_07_i == null : this.area_07_i.equals(that.area_07_i));
    equal = equal && (this.area_08_i == null ? that.area_08_i == null : this.area_08_i.equals(that.area_08_i));
    equal = equal && (this.area_09_i == null ? that.area_09_i == null : this.area_09_i.equals(that.area_09_i));
    equal = equal && (this.area_10_i == null ? that.area_10_i == null : this.area_10_i.equals(that.area_10_i));
    equal = equal && (this.area_11_i == null ? that.area_11_i == null : this.area_11_i.equals(that.area_11_i));
    equal = equal && (this.area_12_i == null ? that.area_12_i == null : this.area_12_i.equals(that.area_12_i));
    equal = equal && (this.area_99_i == null ? that.area_99_i == null : this.area_99_i.equals(that.area_99_i));
    equal = equal && (this.first_contact_point == null ? that.first_contact_point == null : this.first_contact_point.equals(that.first_contact_point));
    equal = equal && (this.cmv_id == null ? that.cmv_id == null : this.cmv_id.equals(that.cmv_id));
    equal = equal && (this.usdot_no == null ? that.usdot_no == null : this.usdot_no.equals(that.usdot_no));
    equal = equal && (this.ccmc_no == null ? that.ccmc_no == null : this.ccmc_no.equals(that.ccmc_no));
    equal = equal && (this.ilcc_no == null ? that.ilcc_no == null : this.ilcc_no.equals(that.ilcc_no));
    equal = equal && (this.commercial_src == null ? that.commercial_src == null : this.commercial_src.equals(that.commercial_src));
    equal = equal && (this.gvwr == null ? that.gvwr == null : this.gvwr.equals(that.gvwr));
    equal = equal && (this.carrier_name == null ? that.carrier_name == null : this.carrier_name.equals(that.carrier_name));
    equal = equal && (this.carrier_state == null ? that.carrier_state == null : this.carrier_state.equals(that.carrier_state));
    equal = equal && (this.carrier_city == null ? that.carrier_city == null : this.carrier_city.equals(that.carrier_city));
    equal = equal && (this.hazmat_placards_i == null ? that.hazmat_placards_i == null : this.hazmat_placards_i.equals(that.hazmat_placards_i));
    equal = equal && (this.hazmat_name == null ? that.hazmat_name == null : this.hazmat_name.equals(that.hazmat_name));
    equal = equal && (this.un_no == null ? that.un_no == null : this.un_no.equals(that.un_no));
    equal = equal && (this.hazmat_present_i == null ? that.hazmat_present_i == null : this.hazmat_present_i.equals(that.hazmat_present_i));
    equal = equal && (this.hazmat_report_i == null ? that.hazmat_report_i == null : this.hazmat_report_i.equals(that.hazmat_report_i));
    equal = equal && (this.hazmat_report_no == null ? that.hazmat_report_no == null : this.hazmat_report_no.equals(that.hazmat_report_no));
    equal = equal && (this.mcs_report_i == null ? that.mcs_report_i == null : this.mcs_report_i.equals(that.mcs_report_i));
    equal = equal && (this.mcs_report_no == null ? that.mcs_report_no == null : this.mcs_report_no.equals(that.mcs_report_no));
    equal = equal && (this.hazmat_vio_cause_crash_i == null ? that.hazmat_vio_cause_crash_i == null : this.hazmat_vio_cause_crash_i.equals(that.hazmat_vio_cause_crash_i));
    equal = equal && (this.mcs_vio_cause_crash_i == null ? that.mcs_vio_cause_crash_i == null : this.mcs_vio_cause_crash_i.equals(that.mcs_vio_cause_crash_i));
    equal = equal && (this.idot_permit_no == null ? that.idot_permit_no == null : this.idot_permit_no.equals(that.idot_permit_no));
    equal = equal && (this.wide_load_i == null ? that.wide_load_i == null : this.wide_load_i.equals(that.wide_load_i));
    equal = equal && (this.trailer1_width == null ? that.trailer1_width == null : this.trailer1_width.equals(that.trailer1_width));
    equal = equal && (this.trailer2_width == null ? that.trailer2_width == null : this.trailer2_width.equals(that.trailer2_width));
    equal = equal && (this.trailer1_length == null ? that.trailer1_length == null : this.trailer1_length.equals(that.trailer1_length));
    equal = equal && (this.trailer2_length == null ? that.trailer2_length == null : this.trailer2_length.equals(that.trailer2_length));
    equal = equal && (this.total_vehicle_length == null ? that.total_vehicle_length == null : this.total_vehicle_length.equals(that.total_vehicle_length));
    equal = equal && (this.axle_cnt == null ? that.axle_cnt == null : this.axle_cnt.equals(that.axle_cnt));
    equal = equal && (this.vehicle_config == null ? that.vehicle_config == null : this.vehicle_config.equals(that.vehicle_config));
    equal = equal && (this.cargo_body_type == null ? that.cargo_body_type == null : this.cargo_body_type.equals(that.cargo_body_type));
    equal = equal && (this.load_type == null ? that.load_type == null : this.load_type.equals(that.load_type));
    equal = equal && (this.hazmat_out_of_service_i == null ? that.hazmat_out_of_service_i == null : this.hazmat_out_of_service_i.equals(that.hazmat_out_of_service_i));
    equal = equal && (this.mcs_out_of_service_i == null ? that.mcs_out_of_service_i == null : this.mcs_out_of_service_i.equals(that.mcs_out_of_service_i));
    equal = equal && (this.hazmat_class == null ? that.hazmat_class == null : this.hazmat_class.equals(that.hazmat_class));
    return equal;
  }
  public void readFields(ResultSet __dbResults) throws SQLException {
    this.__cur_result_set = __dbResults;
    this.crash_unit_id = JdbcWritableBridge.readLong(1, __dbResults);
    this.crash_record_id = JdbcWritableBridge.readString(2, __dbResults);
    this.crash_date = JdbcWritableBridge.readTimestamp(3, __dbResults);
    this.unit_no = JdbcWritableBridge.readInteger(4, __dbResults);
    this.unit_type = JdbcWritableBridge.readString(5, __dbResults);
    this.num_passengers = JdbcWritableBridge.readInteger(6, __dbResults);
    this.vehicle_id = JdbcWritableBridge.readLong(7, __dbResults);
    this.cmrc_veh_i = JdbcWritableBridge.readString(8, __dbResults);
    this.make = JdbcWritableBridge.readString(9, __dbResults);
    this.model = JdbcWritableBridge.readString(10, __dbResults);
    this.lic_plate_state = JdbcWritableBridge.readString(11, __dbResults);
    this.vehicle_year = JdbcWritableBridge.readInteger(12, __dbResults);
    this.vehicle_defect = JdbcWritableBridge.readString(13, __dbResults);
    this.vehicle_type = JdbcWritableBridge.readString(14, __dbResults);
    this.vehicle_use = JdbcWritableBridge.readString(15, __dbResults);
    this.travel_direction = JdbcWritableBridge.readString(16, __dbResults);
    this.maneuver = JdbcWritableBridge.readString(17, __dbResults);
    this.towed_i = JdbcWritableBridge.readString(18, __dbResults);
    this.fire_i = JdbcWritableBridge.readString(19, __dbResults);
    this.occupant_cnt = JdbcWritableBridge.readInteger(20, __dbResults);
    this.exceed_speed_limit_i = JdbcWritableBridge.readString(21, __dbResults);
    this.towed_by = JdbcWritableBridge.readString(22, __dbResults);
    this.towed_to = JdbcWritableBridge.readString(23, __dbResults);
    this.area_00_i = JdbcWritableBridge.readString(24, __dbResults);
    this.area_01_i = JdbcWritableBridge.readString(25, __dbResults);
    this.area_02_i = JdbcWritableBridge.readString(26, __dbResults);
    this.area_03_i = JdbcWritableBridge.readString(27, __dbResults);
    this.area_04_i = JdbcWritableBridge.readString(28, __dbResults);
    this.area_05_i = JdbcWritableBridge.readString(29, __dbResults);
    this.area_06_i = JdbcWritableBridge.readString(30, __dbResults);
    this.area_07_i = JdbcWritableBridge.readString(31, __dbResults);
    this.area_08_i = JdbcWritableBridge.readString(32, __dbResults);
    this.area_09_i = JdbcWritableBridge.readString(33, __dbResults);
    this.area_10_i = JdbcWritableBridge.readString(34, __dbResults);
    this.area_11_i = JdbcWritableBridge.readString(35, __dbResults);
    this.area_12_i = JdbcWritableBridge.readString(36, __dbResults);
    this.area_99_i = JdbcWritableBridge.readString(37, __dbResults);
    this.first_contact_point = JdbcWritableBridge.readString(38, __dbResults);
    this.cmv_id = JdbcWritableBridge.readString(39, __dbResults);
    this.usdot_no = JdbcWritableBridge.readString(40, __dbResults);
    this.ccmc_no = JdbcWritableBridge.readString(41, __dbResults);
    this.ilcc_no = JdbcWritableBridge.readString(42, __dbResults);
    this.commercial_src = JdbcWritableBridge.readString(43, __dbResults);
    this.gvwr = JdbcWritableBridge.readString(44, __dbResults);
    this.carrier_name = JdbcWritableBridge.readString(45, __dbResults);
    this.carrier_state = JdbcWritableBridge.readString(46, __dbResults);
    this.carrier_city = JdbcWritableBridge.readString(47, __dbResults);
    this.hazmat_placards_i = JdbcWritableBridge.readString(48, __dbResults);
    this.hazmat_name = JdbcWritableBridge.readString(49, __dbResults);
    this.un_no = JdbcWritableBridge.readString(50, __dbResults);
    this.hazmat_present_i = JdbcWritableBridge.readString(51, __dbResults);
    this.hazmat_report_i = JdbcWritableBridge.readString(52, __dbResults);
    this.hazmat_report_no = JdbcWritableBridge.readString(53, __dbResults);
    this.mcs_report_i = JdbcWritableBridge.readString(54, __dbResults);
    this.mcs_report_no = JdbcWritableBridge.readString(55, __dbResults);
    this.hazmat_vio_cause_crash_i = JdbcWritableBridge.readString(56, __dbResults);
    this.mcs_vio_cause_crash_i = JdbcWritableBridge.readString(57, __dbResults);
    this.idot_permit_no = JdbcWritableBridge.readString(58, __dbResults);
    this.wide_load_i = JdbcWritableBridge.readString(59, __dbResults);
    this.trailer1_width = JdbcWritableBridge.readString(60, __dbResults);
    this.trailer2_width = JdbcWritableBridge.readString(61, __dbResults);
    this.trailer1_length = JdbcWritableBridge.readString(62, __dbResults);
    this.trailer2_length = JdbcWritableBridge.readString(63, __dbResults);
    this.total_vehicle_length = JdbcWritableBridge.readString(64, __dbResults);
    this.axle_cnt = JdbcWritableBridge.readInteger(65, __dbResults);
    this.vehicle_config = JdbcWritableBridge.readString(66, __dbResults);
    this.cargo_body_type = JdbcWritableBridge.readString(67, __dbResults);
    this.load_type = JdbcWritableBridge.readString(68, __dbResults);
    this.hazmat_out_of_service_i = JdbcWritableBridge.readString(69, __dbResults);
    this.mcs_out_of_service_i = JdbcWritableBridge.readString(70, __dbResults);
    this.hazmat_class = JdbcWritableBridge.readString(71, __dbResults);
  }
  public void readFields0(ResultSet __dbResults) throws SQLException {
    this.crash_unit_id = JdbcWritableBridge.readLong(1, __dbResults);
    this.crash_record_id = JdbcWritableBridge.readString(2, __dbResults);
    this.crash_date = JdbcWritableBridge.readTimestamp(3, __dbResults);
    this.unit_no = JdbcWritableBridge.readInteger(4, __dbResults);
    this.unit_type = JdbcWritableBridge.readString(5, __dbResults);
    this.num_passengers = JdbcWritableBridge.readInteger(6, __dbResults);
    this.vehicle_id = JdbcWritableBridge.readLong(7, __dbResults);
    this.cmrc_veh_i = JdbcWritableBridge.readString(8, __dbResults);
    this.make = JdbcWritableBridge.readString(9, __dbResults);
    this.model = JdbcWritableBridge.readString(10, __dbResults);
    this.lic_plate_state = JdbcWritableBridge.readString(11, __dbResults);
    this.vehicle_year = JdbcWritableBridge.readInteger(12, __dbResults);
    this.vehicle_defect = JdbcWritableBridge.readString(13, __dbResults);
    this.vehicle_type = JdbcWritableBridge.readString(14, __dbResults);
    this.vehicle_use = JdbcWritableBridge.readString(15, __dbResults);
    this.travel_direction = JdbcWritableBridge.readString(16, __dbResults);
    this.maneuver = JdbcWritableBridge.readString(17, __dbResults);
    this.towed_i = JdbcWritableBridge.readString(18, __dbResults);
    this.fire_i = JdbcWritableBridge.readString(19, __dbResults);
    this.occupant_cnt = JdbcWritableBridge.readInteger(20, __dbResults);
    this.exceed_speed_limit_i = JdbcWritableBridge.readString(21, __dbResults);
    this.towed_by = JdbcWritableBridge.readString(22, __dbResults);
    this.towed_to = JdbcWritableBridge.readString(23, __dbResults);
    this.area_00_i = JdbcWritableBridge.readString(24, __dbResults);
    this.area_01_i = JdbcWritableBridge.readString(25, __dbResults);
    this.area_02_i = JdbcWritableBridge.readString(26, __dbResults);
    this.area_03_i = JdbcWritableBridge.readString(27, __dbResults);
    this.area_04_i = JdbcWritableBridge.readString(28, __dbResults);
    this.area_05_i = JdbcWritableBridge.readString(29, __dbResults);
    this.area_06_i = JdbcWritableBridge.readString(30, __dbResults);
    this.area_07_i = JdbcWritableBridge.readString(31, __dbResults);
    this.area_08_i = JdbcWritableBridge.readString(32, __dbResults);
    this.area_09_i = JdbcWritableBridge.readString(33, __dbResults);
    this.area_10_i = JdbcWritableBridge.readString(34, __dbResults);
    this.area_11_i = JdbcWritableBridge.readString(35, __dbResults);
    this.area_12_i = JdbcWritableBridge.readString(36, __dbResults);
    this.area_99_i = JdbcWritableBridge.readString(37, __dbResults);
    this.first_contact_point = JdbcWritableBridge.readString(38, __dbResults);
    this.cmv_id = JdbcWritableBridge.readString(39, __dbResults);
    this.usdot_no = JdbcWritableBridge.readString(40, __dbResults);
    this.ccmc_no = JdbcWritableBridge.readString(41, __dbResults);
    this.ilcc_no = JdbcWritableBridge.readString(42, __dbResults);
    this.commercial_src = JdbcWritableBridge.readString(43, __dbResults);
    this.gvwr = JdbcWritableBridge.readString(44, __dbResults);
    this.carrier_name = JdbcWritableBridge.readString(45, __dbResults);
    this.carrier_state = JdbcWritableBridge.readString(46, __dbResults);
    this.carrier_city = JdbcWritableBridge.readString(47, __dbResults);
    this.hazmat_placards_i = JdbcWritableBridge.readString(48, __dbResults);
    this.hazmat_name = JdbcWritableBridge.readString(49, __dbResults);
    this.un_no = JdbcWritableBridge.readString(50, __dbResults);
    this.hazmat_present_i = JdbcWritableBridge.readString(51, __dbResults);
    this.hazmat_report_i = JdbcWritableBridge.readString(52, __dbResults);
    this.hazmat_report_no = JdbcWritableBridge.readString(53, __dbResults);
    this.mcs_report_i = JdbcWritableBridge.readString(54, __dbResults);
    this.mcs_report_no = JdbcWritableBridge.readString(55, __dbResults);
    this.hazmat_vio_cause_crash_i = JdbcWritableBridge.readString(56, __dbResults);
    this.mcs_vio_cause_crash_i = JdbcWritableBridge.readString(57, __dbResults);
    this.idot_permit_no = JdbcWritableBridge.readString(58, __dbResults);
    this.wide_load_i = JdbcWritableBridge.readString(59, __dbResults);
    this.trailer1_width = JdbcWritableBridge.readString(60, __dbResults);
    this.trailer2_width = JdbcWritableBridge.readString(61, __dbResults);
    this.trailer1_length = JdbcWritableBridge.readString(62, __dbResults);
    this.trailer2_length = JdbcWritableBridge.readString(63, __dbResults);
    this.total_vehicle_length = JdbcWritableBridge.readString(64, __dbResults);
    this.axle_cnt = JdbcWritableBridge.readInteger(65, __dbResults);
    this.vehicle_config = JdbcWritableBridge.readString(66, __dbResults);
    this.cargo_body_type = JdbcWritableBridge.readString(67, __dbResults);
    this.load_type = JdbcWritableBridge.readString(68, __dbResults);
    this.hazmat_out_of_service_i = JdbcWritableBridge.readString(69, __dbResults);
    this.mcs_out_of_service_i = JdbcWritableBridge.readString(70, __dbResults);
    this.hazmat_class = JdbcWritableBridge.readString(71, __dbResults);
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
    JdbcWritableBridge.writeLong(crash_unit_id, 1 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeString(crash_record_id, 2 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeTimestamp(crash_date, 3 + __off, 93, __dbStmt);
    JdbcWritableBridge.writeInteger(unit_no, 4 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeString(unit_type, 5 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeInteger(num_passengers, 6 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeLong(vehicle_id, 7 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeString(cmrc_veh_i, 8 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(make, 9 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(model, 10 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(lic_plate_state, 11 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeInteger(vehicle_year, 12 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeString(vehicle_defect, 13 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(vehicle_type, 14 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(vehicle_use, 15 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(travel_direction, 16 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(maneuver, 17 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(towed_i, 18 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(fire_i, 19 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeInteger(occupant_cnt, 20 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeString(exceed_speed_limit_i, 21 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(towed_by, 22 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(towed_to, 23 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(area_00_i, 24 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(area_01_i, 25 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(area_02_i, 26 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(area_03_i, 27 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(area_04_i, 28 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(area_05_i, 29 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(area_06_i, 30 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(area_07_i, 31 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(area_08_i, 32 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(area_09_i, 33 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(area_10_i, 34 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(area_11_i, 35 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(area_12_i, 36 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(area_99_i, 37 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(first_contact_point, 38 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(cmv_id, 39 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(usdot_no, 40 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(ccmc_no, 41 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(ilcc_no, 42 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(commercial_src, 43 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(gvwr, 44 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(carrier_name, 45 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(carrier_state, 46 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(carrier_city, 47 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(hazmat_placards_i, 48 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(hazmat_name, 49 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(un_no, 50 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(hazmat_present_i, 51 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(hazmat_report_i, 52 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(hazmat_report_no, 53 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(mcs_report_i, 54 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(mcs_report_no, 55 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(hazmat_vio_cause_crash_i, 56 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(mcs_vio_cause_crash_i, 57 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(idot_permit_no, 58 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(wide_load_i, 59 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(trailer1_width, 60 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(trailer2_width, 61 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(trailer1_length, 62 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(trailer2_length, 63 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(total_vehicle_length, 64 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeInteger(axle_cnt, 65 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeString(vehicle_config, 66 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(cargo_body_type, 67 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(load_type, 68 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(hazmat_out_of_service_i, 69 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(mcs_out_of_service_i, 70 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(hazmat_class, 71 + __off, 12, __dbStmt);
    return 71;
  }
  public void write0(PreparedStatement __dbStmt, int __off) throws SQLException {
    JdbcWritableBridge.writeLong(crash_unit_id, 1 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeString(crash_record_id, 2 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeTimestamp(crash_date, 3 + __off, 93, __dbStmt);
    JdbcWritableBridge.writeInteger(unit_no, 4 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeString(unit_type, 5 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeInteger(num_passengers, 6 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeLong(vehicle_id, 7 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeString(cmrc_veh_i, 8 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(make, 9 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(model, 10 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(lic_plate_state, 11 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeInteger(vehicle_year, 12 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeString(vehicle_defect, 13 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(vehicle_type, 14 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(vehicle_use, 15 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(travel_direction, 16 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(maneuver, 17 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(towed_i, 18 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(fire_i, 19 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeInteger(occupant_cnt, 20 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeString(exceed_speed_limit_i, 21 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(towed_by, 22 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(towed_to, 23 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(area_00_i, 24 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(area_01_i, 25 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(area_02_i, 26 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(area_03_i, 27 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(area_04_i, 28 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(area_05_i, 29 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(area_06_i, 30 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(area_07_i, 31 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(area_08_i, 32 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(area_09_i, 33 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(area_10_i, 34 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(area_11_i, 35 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(area_12_i, 36 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(area_99_i, 37 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(first_contact_point, 38 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(cmv_id, 39 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(usdot_no, 40 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(ccmc_no, 41 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(ilcc_no, 42 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(commercial_src, 43 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(gvwr, 44 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(carrier_name, 45 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(carrier_state, 46 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(carrier_city, 47 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(hazmat_placards_i, 48 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(hazmat_name, 49 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(un_no, 50 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(hazmat_present_i, 51 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(hazmat_report_i, 52 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(hazmat_report_no, 53 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(mcs_report_i, 54 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(mcs_report_no, 55 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(hazmat_vio_cause_crash_i, 56 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(mcs_vio_cause_crash_i, 57 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(idot_permit_no, 58 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(wide_load_i, 59 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(trailer1_width, 60 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(trailer2_width, 61 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(trailer1_length, 62 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(trailer2_length, 63 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(total_vehicle_length, 64 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeInteger(axle_cnt, 65 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeString(vehicle_config, 66 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(cargo_body_type, 67 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(load_type, 68 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(hazmat_out_of_service_i, 69 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(mcs_out_of_service_i, 70 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(hazmat_class, 71 + __off, 12, __dbStmt);
  }
  public void readFields(DataInput __dataIn) throws IOException {
this.readFields0(__dataIn);  }
  public void readFields0(DataInput __dataIn) throws IOException {
    if (__dataIn.readBoolean()) { 
        this.crash_unit_id = null;
    } else {
    this.crash_unit_id = Long.valueOf(__dataIn.readLong());
    }
    if (__dataIn.readBoolean()) { 
        this.crash_record_id = null;
    } else {
    this.crash_record_id = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.crash_date = null;
    } else {
    this.crash_date = new Timestamp(__dataIn.readLong());
    this.crash_date.setNanos(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.unit_no = null;
    } else {
    this.unit_no = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.unit_type = null;
    } else {
    this.unit_type = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.num_passengers = null;
    } else {
    this.num_passengers = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.vehicle_id = null;
    } else {
    this.vehicle_id = Long.valueOf(__dataIn.readLong());
    }
    if (__dataIn.readBoolean()) { 
        this.cmrc_veh_i = null;
    } else {
    this.cmrc_veh_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.make = null;
    } else {
    this.make = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.model = null;
    } else {
    this.model = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.lic_plate_state = null;
    } else {
    this.lic_plate_state = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.vehicle_year = null;
    } else {
    this.vehicle_year = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.vehicle_defect = null;
    } else {
    this.vehicle_defect = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.vehicle_type = null;
    } else {
    this.vehicle_type = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.vehicle_use = null;
    } else {
    this.vehicle_use = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.travel_direction = null;
    } else {
    this.travel_direction = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.maneuver = null;
    } else {
    this.maneuver = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.towed_i = null;
    } else {
    this.towed_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.fire_i = null;
    } else {
    this.fire_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.occupant_cnt = null;
    } else {
    this.occupant_cnt = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.exceed_speed_limit_i = null;
    } else {
    this.exceed_speed_limit_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.towed_by = null;
    } else {
    this.towed_by = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.towed_to = null;
    } else {
    this.towed_to = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.area_00_i = null;
    } else {
    this.area_00_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.area_01_i = null;
    } else {
    this.area_01_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.area_02_i = null;
    } else {
    this.area_02_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.area_03_i = null;
    } else {
    this.area_03_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.area_04_i = null;
    } else {
    this.area_04_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.area_05_i = null;
    } else {
    this.area_05_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.area_06_i = null;
    } else {
    this.area_06_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.area_07_i = null;
    } else {
    this.area_07_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.area_08_i = null;
    } else {
    this.area_08_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.area_09_i = null;
    } else {
    this.area_09_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.area_10_i = null;
    } else {
    this.area_10_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.area_11_i = null;
    } else {
    this.area_11_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.area_12_i = null;
    } else {
    this.area_12_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.area_99_i = null;
    } else {
    this.area_99_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.first_contact_point = null;
    } else {
    this.first_contact_point = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.cmv_id = null;
    } else {
    this.cmv_id = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.usdot_no = null;
    } else {
    this.usdot_no = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.ccmc_no = null;
    } else {
    this.ccmc_no = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.ilcc_no = null;
    } else {
    this.ilcc_no = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.commercial_src = null;
    } else {
    this.commercial_src = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.gvwr = null;
    } else {
    this.gvwr = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.carrier_name = null;
    } else {
    this.carrier_name = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.carrier_state = null;
    } else {
    this.carrier_state = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.carrier_city = null;
    } else {
    this.carrier_city = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.hazmat_placards_i = null;
    } else {
    this.hazmat_placards_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.hazmat_name = null;
    } else {
    this.hazmat_name = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.un_no = null;
    } else {
    this.un_no = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.hazmat_present_i = null;
    } else {
    this.hazmat_present_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.hazmat_report_i = null;
    } else {
    this.hazmat_report_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.hazmat_report_no = null;
    } else {
    this.hazmat_report_no = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.mcs_report_i = null;
    } else {
    this.mcs_report_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.mcs_report_no = null;
    } else {
    this.mcs_report_no = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.hazmat_vio_cause_crash_i = null;
    } else {
    this.hazmat_vio_cause_crash_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.mcs_vio_cause_crash_i = null;
    } else {
    this.mcs_vio_cause_crash_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.idot_permit_no = null;
    } else {
    this.idot_permit_no = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.wide_load_i = null;
    } else {
    this.wide_load_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.trailer1_width = null;
    } else {
    this.trailer1_width = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.trailer2_width = null;
    } else {
    this.trailer2_width = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.trailer1_length = null;
    } else {
    this.trailer1_length = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.trailer2_length = null;
    } else {
    this.trailer2_length = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.total_vehicle_length = null;
    } else {
    this.total_vehicle_length = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.axle_cnt = null;
    } else {
    this.axle_cnt = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.vehicle_config = null;
    } else {
    this.vehicle_config = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.cargo_body_type = null;
    } else {
    this.cargo_body_type = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.load_type = null;
    } else {
    this.load_type = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.hazmat_out_of_service_i = null;
    } else {
    this.hazmat_out_of_service_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.mcs_out_of_service_i = null;
    } else {
    this.mcs_out_of_service_i = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.hazmat_class = null;
    } else {
    this.hazmat_class = Text.readString(__dataIn);
    }
  }
  public void write(DataOutput __dataOut) throws IOException {
    if (null == this.crash_unit_id) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.crash_unit_id);
    }
    if (null == this.crash_record_id) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, crash_record_id);
    }
    if (null == this.crash_date) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.crash_date.getTime());
    __dataOut.writeInt(this.crash_date.getNanos());
    }
    if (null == this.unit_no) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.unit_no);
    }
    if (null == this.unit_type) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, unit_type);
    }
    if (null == this.num_passengers) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.num_passengers);
    }
    if (null == this.vehicle_id) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.vehicle_id);
    }
    if (null == this.cmrc_veh_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, cmrc_veh_i);
    }
    if (null == this.make) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, make);
    }
    if (null == this.model) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, model);
    }
    if (null == this.lic_plate_state) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, lic_plate_state);
    }
    if (null == this.vehicle_year) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.vehicle_year);
    }
    if (null == this.vehicle_defect) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, vehicle_defect);
    }
    if (null == this.vehicle_type) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, vehicle_type);
    }
    if (null == this.vehicle_use) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, vehicle_use);
    }
    if (null == this.travel_direction) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, travel_direction);
    }
    if (null == this.maneuver) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, maneuver);
    }
    if (null == this.towed_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, towed_i);
    }
    if (null == this.fire_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, fire_i);
    }
    if (null == this.occupant_cnt) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.occupant_cnt);
    }
    if (null == this.exceed_speed_limit_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, exceed_speed_limit_i);
    }
    if (null == this.towed_by) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, towed_by);
    }
    if (null == this.towed_to) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, towed_to);
    }
    if (null == this.area_00_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, area_00_i);
    }
    if (null == this.area_01_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, area_01_i);
    }
    if (null == this.area_02_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, area_02_i);
    }
    if (null == this.area_03_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, area_03_i);
    }
    if (null == this.area_04_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, area_04_i);
    }
    if (null == this.area_05_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, area_05_i);
    }
    if (null == this.area_06_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, area_06_i);
    }
    if (null == this.area_07_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, area_07_i);
    }
    if (null == this.area_08_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, area_08_i);
    }
    if (null == this.area_09_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, area_09_i);
    }
    if (null == this.area_10_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, area_10_i);
    }
    if (null == this.area_11_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, area_11_i);
    }
    if (null == this.area_12_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, area_12_i);
    }
    if (null == this.area_99_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, area_99_i);
    }
    if (null == this.first_contact_point) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, first_contact_point);
    }
    if (null == this.cmv_id) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, cmv_id);
    }
    if (null == this.usdot_no) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, usdot_no);
    }
    if (null == this.ccmc_no) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, ccmc_no);
    }
    if (null == this.ilcc_no) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, ilcc_no);
    }
    if (null == this.commercial_src) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, commercial_src);
    }
    if (null == this.gvwr) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, gvwr);
    }
    if (null == this.carrier_name) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, carrier_name);
    }
    if (null == this.carrier_state) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, carrier_state);
    }
    if (null == this.carrier_city) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, carrier_city);
    }
    if (null == this.hazmat_placards_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, hazmat_placards_i);
    }
    if (null == this.hazmat_name) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, hazmat_name);
    }
    if (null == this.un_no) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, un_no);
    }
    if (null == this.hazmat_present_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, hazmat_present_i);
    }
    if (null == this.hazmat_report_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, hazmat_report_i);
    }
    if (null == this.hazmat_report_no) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, hazmat_report_no);
    }
    if (null == this.mcs_report_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, mcs_report_i);
    }
    if (null == this.mcs_report_no) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, mcs_report_no);
    }
    if (null == this.hazmat_vio_cause_crash_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, hazmat_vio_cause_crash_i);
    }
    if (null == this.mcs_vio_cause_crash_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, mcs_vio_cause_crash_i);
    }
    if (null == this.idot_permit_no) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, idot_permit_no);
    }
    if (null == this.wide_load_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, wide_load_i);
    }
    if (null == this.trailer1_width) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, trailer1_width);
    }
    if (null == this.trailer2_width) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, trailer2_width);
    }
    if (null == this.trailer1_length) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, trailer1_length);
    }
    if (null == this.trailer2_length) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, trailer2_length);
    }
    if (null == this.total_vehicle_length) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, total_vehicle_length);
    }
    if (null == this.axle_cnt) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.axle_cnt);
    }
    if (null == this.vehicle_config) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, vehicle_config);
    }
    if (null == this.cargo_body_type) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, cargo_body_type);
    }
    if (null == this.load_type) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, load_type);
    }
    if (null == this.hazmat_out_of_service_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, hazmat_out_of_service_i);
    }
    if (null == this.mcs_out_of_service_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, mcs_out_of_service_i);
    }
    if (null == this.hazmat_class) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, hazmat_class);
    }
  }
  public void write0(DataOutput __dataOut) throws IOException {
    if (null == this.crash_unit_id) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.crash_unit_id);
    }
    if (null == this.crash_record_id) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, crash_record_id);
    }
    if (null == this.crash_date) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.crash_date.getTime());
    __dataOut.writeInt(this.crash_date.getNanos());
    }
    if (null == this.unit_no) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.unit_no);
    }
    if (null == this.unit_type) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, unit_type);
    }
    if (null == this.num_passengers) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.num_passengers);
    }
    if (null == this.vehicle_id) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.vehicle_id);
    }
    if (null == this.cmrc_veh_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, cmrc_veh_i);
    }
    if (null == this.make) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, make);
    }
    if (null == this.model) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, model);
    }
    if (null == this.lic_plate_state) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, lic_plate_state);
    }
    if (null == this.vehicle_year) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.vehicle_year);
    }
    if (null == this.vehicle_defect) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, vehicle_defect);
    }
    if (null == this.vehicle_type) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, vehicle_type);
    }
    if (null == this.vehicle_use) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, vehicle_use);
    }
    if (null == this.travel_direction) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, travel_direction);
    }
    if (null == this.maneuver) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, maneuver);
    }
    if (null == this.towed_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, towed_i);
    }
    if (null == this.fire_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, fire_i);
    }
    if (null == this.occupant_cnt) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.occupant_cnt);
    }
    if (null == this.exceed_speed_limit_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, exceed_speed_limit_i);
    }
    if (null == this.towed_by) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, towed_by);
    }
    if (null == this.towed_to) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, towed_to);
    }
    if (null == this.area_00_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, area_00_i);
    }
    if (null == this.area_01_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, area_01_i);
    }
    if (null == this.area_02_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, area_02_i);
    }
    if (null == this.area_03_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, area_03_i);
    }
    if (null == this.area_04_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, area_04_i);
    }
    if (null == this.area_05_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, area_05_i);
    }
    if (null == this.area_06_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, area_06_i);
    }
    if (null == this.area_07_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, area_07_i);
    }
    if (null == this.area_08_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, area_08_i);
    }
    if (null == this.area_09_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, area_09_i);
    }
    if (null == this.area_10_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, area_10_i);
    }
    if (null == this.area_11_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, area_11_i);
    }
    if (null == this.area_12_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, area_12_i);
    }
    if (null == this.area_99_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, area_99_i);
    }
    if (null == this.first_contact_point) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, first_contact_point);
    }
    if (null == this.cmv_id) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, cmv_id);
    }
    if (null == this.usdot_no) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, usdot_no);
    }
    if (null == this.ccmc_no) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, ccmc_no);
    }
    if (null == this.ilcc_no) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, ilcc_no);
    }
    if (null == this.commercial_src) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, commercial_src);
    }
    if (null == this.gvwr) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, gvwr);
    }
    if (null == this.carrier_name) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, carrier_name);
    }
    if (null == this.carrier_state) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, carrier_state);
    }
    if (null == this.carrier_city) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, carrier_city);
    }
    if (null == this.hazmat_placards_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, hazmat_placards_i);
    }
    if (null == this.hazmat_name) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, hazmat_name);
    }
    if (null == this.un_no) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, un_no);
    }
    if (null == this.hazmat_present_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, hazmat_present_i);
    }
    if (null == this.hazmat_report_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, hazmat_report_i);
    }
    if (null == this.hazmat_report_no) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, hazmat_report_no);
    }
    if (null == this.mcs_report_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, mcs_report_i);
    }
    if (null == this.mcs_report_no) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, mcs_report_no);
    }
    if (null == this.hazmat_vio_cause_crash_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, hazmat_vio_cause_crash_i);
    }
    if (null == this.mcs_vio_cause_crash_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, mcs_vio_cause_crash_i);
    }
    if (null == this.idot_permit_no) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, idot_permit_no);
    }
    if (null == this.wide_load_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, wide_load_i);
    }
    if (null == this.trailer1_width) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, trailer1_width);
    }
    if (null == this.trailer2_width) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, trailer2_width);
    }
    if (null == this.trailer1_length) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, trailer1_length);
    }
    if (null == this.trailer2_length) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, trailer2_length);
    }
    if (null == this.total_vehicle_length) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, total_vehicle_length);
    }
    if (null == this.axle_cnt) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.axle_cnt);
    }
    if (null == this.vehicle_config) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, vehicle_config);
    }
    if (null == this.cargo_body_type) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, cargo_body_type);
    }
    if (null == this.load_type) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, load_type);
    }
    if (null == this.hazmat_out_of_service_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, hazmat_out_of_service_i);
    }
    if (null == this.mcs_out_of_service_i) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, mcs_out_of_service_i);
    }
    if (null == this.hazmat_class) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, hazmat_class);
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
    __sb.append(FieldFormatter.escapeAndEnclose(crash_unit_id==null?"null":"" + crash_unit_id, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(crash_record_id==null?"null":crash_record_id, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(crash_date==null?"null":"" + crash_date, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(unit_no==null?"null":"" + unit_no, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(unit_type==null?"null":unit_type, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(num_passengers==null?"null":"" + num_passengers, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(vehicle_id==null?"null":"" + vehicle_id, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(cmrc_veh_i==null?"null":cmrc_veh_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(make==null?"null":make, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(model==null?"null":model, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(lic_plate_state==null?"null":lic_plate_state, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(vehicle_year==null?"null":"" + vehicle_year, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(vehicle_defect==null?"null":vehicle_defect, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(vehicle_type==null?"null":vehicle_type, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(vehicle_use==null?"null":vehicle_use, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(travel_direction==null?"null":travel_direction, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(maneuver==null?"null":maneuver, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(towed_i==null?"null":towed_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(fire_i==null?"null":fire_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(occupant_cnt==null?"null":"" + occupant_cnt, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(exceed_speed_limit_i==null?"null":exceed_speed_limit_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(towed_by==null?"null":towed_by, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(towed_to==null?"null":towed_to, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(area_00_i==null?"null":area_00_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(area_01_i==null?"null":area_01_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(area_02_i==null?"null":area_02_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(area_03_i==null?"null":area_03_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(area_04_i==null?"null":area_04_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(area_05_i==null?"null":area_05_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(area_06_i==null?"null":area_06_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(area_07_i==null?"null":area_07_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(area_08_i==null?"null":area_08_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(area_09_i==null?"null":area_09_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(area_10_i==null?"null":area_10_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(area_11_i==null?"null":area_11_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(area_12_i==null?"null":area_12_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(area_99_i==null?"null":area_99_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(first_contact_point==null?"null":first_contact_point, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(cmv_id==null?"null":cmv_id, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(usdot_no==null?"null":usdot_no, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(ccmc_no==null?"null":ccmc_no, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(ilcc_no==null?"null":ilcc_no, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(commercial_src==null?"null":commercial_src, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(gvwr==null?"null":gvwr, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(carrier_name==null?"null":carrier_name, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(carrier_state==null?"null":carrier_state, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(carrier_city==null?"null":carrier_city, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(hazmat_placards_i==null?"null":hazmat_placards_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(hazmat_name==null?"null":hazmat_name, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(un_no==null?"null":un_no, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(hazmat_present_i==null?"null":hazmat_present_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(hazmat_report_i==null?"null":hazmat_report_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(hazmat_report_no==null?"null":hazmat_report_no, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(mcs_report_i==null?"null":mcs_report_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(mcs_report_no==null?"null":mcs_report_no, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(hazmat_vio_cause_crash_i==null?"null":hazmat_vio_cause_crash_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(mcs_vio_cause_crash_i==null?"null":mcs_vio_cause_crash_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(idot_permit_no==null?"null":idot_permit_no, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(wide_load_i==null?"null":wide_load_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(trailer1_width==null?"null":trailer1_width, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(trailer2_width==null?"null":trailer2_width, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(trailer1_length==null?"null":trailer1_length, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(trailer2_length==null?"null":trailer2_length, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(total_vehicle_length==null?"null":total_vehicle_length, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(axle_cnt==null?"null":"" + axle_cnt, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(vehicle_config==null?"null":vehicle_config, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(cargo_body_type==null?"null":cargo_body_type, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(load_type==null?"null":load_type, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(hazmat_out_of_service_i==null?"null":hazmat_out_of_service_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(mcs_out_of_service_i==null?"null":mcs_out_of_service_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(hazmat_class==null?"null":hazmat_class, delimiters));
    if (useRecordDelim) {
      __sb.append(delimiters.getLinesTerminatedBy());
    }
    return __sb.toString();
  }
  public void toString0(DelimiterSet delimiters, StringBuilder __sb, char fieldDelim) {
    __sb.append(FieldFormatter.escapeAndEnclose(crash_unit_id==null?"null":"" + crash_unit_id, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(crash_record_id==null?"null":crash_record_id, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(crash_date==null?"null":"" + crash_date, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(unit_no==null?"null":"" + unit_no, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(unit_type==null?"null":unit_type, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(num_passengers==null?"null":"" + num_passengers, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(vehicle_id==null?"null":"" + vehicle_id, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(cmrc_veh_i==null?"null":cmrc_veh_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(make==null?"null":make, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(model==null?"null":model, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(lic_plate_state==null?"null":lic_plate_state, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(vehicle_year==null?"null":"" + vehicle_year, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(vehicle_defect==null?"null":vehicle_defect, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(vehicle_type==null?"null":vehicle_type, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(vehicle_use==null?"null":vehicle_use, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(travel_direction==null?"null":travel_direction, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(maneuver==null?"null":maneuver, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(towed_i==null?"null":towed_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(fire_i==null?"null":fire_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(occupant_cnt==null?"null":"" + occupant_cnt, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(exceed_speed_limit_i==null?"null":exceed_speed_limit_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(towed_by==null?"null":towed_by, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(towed_to==null?"null":towed_to, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(area_00_i==null?"null":area_00_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(area_01_i==null?"null":area_01_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(area_02_i==null?"null":area_02_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(area_03_i==null?"null":area_03_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(area_04_i==null?"null":area_04_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(area_05_i==null?"null":area_05_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(area_06_i==null?"null":area_06_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(area_07_i==null?"null":area_07_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(area_08_i==null?"null":area_08_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(area_09_i==null?"null":area_09_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(area_10_i==null?"null":area_10_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(area_11_i==null?"null":area_11_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(area_12_i==null?"null":area_12_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(area_99_i==null?"null":area_99_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(first_contact_point==null?"null":first_contact_point, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(cmv_id==null?"null":cmv_id, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(usdot_no==null?"null":usdot_no, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(ccmc_no==null?"null":ccmc_no, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(ilcc_no==null?"null":ilcc_no, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(commercial_src==null?"null":commercial_src, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(gvwr==null?"null":gvwr, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(carrier_name==null?"null":carrier_name, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(carrier_state==null?"null":carrier_state, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(carrier_city==null?"null":carrier_city, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(hazmat_placards_i==null?"null":hazmat_placards_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(hazmat_name==null?"null":hazmat_name, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(un_no==null?"null":un_no, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(hazmat_present_i==null?"null":hazmat_present_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(hazmat_report_i==null?"null":hazmat_report_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(hazmat_report_no==null?"null":hazmat_report_no, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(mcs_report_i==null?"null":mcs_report_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(mcs_report_no==null?"null":mcs_report_no, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(hazmat_vio_cause_crash_i==null?"null":hazmat_vio_cause_crash_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(mcs_vio_cause_crash_i==null?"null":mcs_vio_cause_crash_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(idot_permit_no==null?"null":idot_permit_no, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(wide_load_i==null?"null":wide_load_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(trailer1_width==null?"null":trailer1_width, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(trailer2_width==null?"null":trailer2_width, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(trailer1_length==null?"null":trailer1_length, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(trailer2_length==null?"null":trailer2_length, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(total_vehicle_length==null?"null":total_vehicle_length, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(axle_cnt==null?"null":"" + axle_cnt, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(vehicle_config==null?"null":vehicle_config, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(cargo_body_type==null?"null":cargo_body_type, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(load_type==null?"null":load_type, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(hazmat_out_of_service_i==null?"null":hazmat_out_of_service_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(mcs_out_of_service_i==null?"null":mcs_out_of_service_i, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(hazmat_class==null?"null":hazmat_class, delimiters));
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
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.crash_unit_id = null; } else {
      this.crash_unit_id = Long.valueOf(__cur_str);
    }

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
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.crash_date = null; } else {
      this.crash_date = java.sql.Timestamp.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.unit_no = null; } else {
      this.unit_no = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.unit_type = null; } else {
      this.unit_type = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.num_passengers = null; } else {
      this.num_passengers = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.vehicle_id = null; } else {
      this.vehicle_id = Long.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.cmrc_veh_i = null; } else {
      this.cmrc_veh_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.make = null; } else {
      this.make = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.model = null; } else {
      this.model = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.lic_plate_state = null; } else {
      this.lic_plate_state = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.vehicle_year = null; } else {
      this.vehicle_year = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.vehicle_defect = null; } else {
      this.vehicle_defect = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.vehicle_type = null; } else {
      this.vehicle_type = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.vehicle_use = null; } else {
      this.vehicle_use = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.travel_direction = null; } else {
      this.travel_direction = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.maneuver = null; } else {
      this.maneuver = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.towed_i = null; } else {
      this.towed_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.fire_i = null; } else {
      this.fire_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.occupant_cnt = null; } else {
      this.occupant_cnt = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.exceed_speed_limit_i = null; } else {
      this.exceed_speed_limit_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.towed_by = null; } else {
      this.towed_by = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.towed_to = null; } else {
      this.towed_to = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.area_00_i = null; } else {
      this.area_00_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.area_01_i = null; } else {
      this.area_01_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.area_02_i = null; } else {
      this.area_02_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.area_03_i = null; } else {
      this.area_03_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.area_04_i = null; } else {
      this.area_04_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.area_05_i = null; } else {
      this.area_05_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.area_06_i = null; } else {
      this.area_06_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.area_07_i = null; } else {
      this.area_07_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.area_08_i = null; } else {
      this.area_08_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.area_09_i = null; } else {
      this.area_09_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.area_10_i = null; } else {
      this.area_10_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.area_11_i = null; } else {
      this.area_11_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.area_12_i = null; } else {
      this.area_12_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.area_99_i = null; } else {
      this.area_99_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.first_contact_point = null; } else {
      this.first_contact_point = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.cmv_id = null; } else {
      this.cmv_id = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.usdot_no = null; } else {
      this.usdot_no = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.ccmc_no = null; } else {
      this.ccmc_no = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.ilcc_no = null; } else {
      this.ilcc_no = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.commercial_src = null; } else {
      this.commercial_src = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.gvwr = null; } else {
      this.gvwr = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.carrier_name = null; } else {
      this.carrier_name = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.carrier_state = null; } else {
      this.carrier_state = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.carrier_city = null; } else {
      this.carrier_city = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.hazmat_placards_i = null; } else {
      this.hazmat_placards_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.hazmat_name = null; } else {
      this.hazmat_name = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.un_no = null; } else {
      this.un_no = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.hazmat_present_i = null; } else {
      this.hazmat_present_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.hazmat_report_i = null; } else {
      this.hazmat_report_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.hazmat_report_no = null; } else {
      this.hazmat_report_no = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.mcs_report_i = null; } else {
      this.mcs_report_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.mcs_report_no = null; } else {
      this.mcs_report_no = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.hazmat_vio_cause_crash_i = null; } else {
      this.hazmat_vio_cause_crash_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.mcs_vio_cause_crash_i = null; } else {
      this.mcs_vio_cause_crash_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.idot_permit_no = null; } else {
      this.idot_permit_no = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.wide_load_i = null; } else {
      this.wide_load_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.trailer1_width = null; } else {
      this.trailer1_width = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.trailer2_width = null; } else {
      this.trailer2_width = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.trailer1_length = null; } else {
      this.trailer1_length = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.trailer2_length = null; } else {
      this.trailer2_length = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.total_vehicle_length = null; } else {
      this.total_vehicle_length = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.axle_cnt = null; } else {
      this.axle_cnt = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.vehicle_config = null; } else {
      this.vehicle_config = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.cargo_body_type = null; } else {
      this.cargo_body_type = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.load_type = null; } else {
      this.load_type = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.hazmat_out_of_service_i = null; } else {
      this.hazmat_out_of_service_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.mcs_out_of_service_i = null; } else {
      this.mcs_out_of_service_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.hazmat_class = null; } else {
      this.hazmat_class = __cur_str;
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
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.crash_unit_id = null; } else {
      this.crash_unit_id = Long.valueOf(__cur_str);
    }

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
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.crash_date = null; } else {
      this.crash_date = java.sql.Timestamp.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.unit_no = null; } else {
      this.unit_no = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.unit_type = null; } else {
      this.unit_type = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.num_passengers = null; } else {
      this.num_passengers = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.vehicle_id = null; } else {
      this.vehicle_id = Long.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.cmrc_veh_i = null; } else {
      this.cmrc_veh_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.make = null; } else {
      this.make = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.model = null; } else {
      this.model = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.lic_plate_state = null; } else {
      this.lic_plate_state = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.vehicle_year = null; } else {
      this.vehicle_year = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.vehicle_defect = null; } else {
      this.vehicle_defect = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.vehicle_type = null; } else {
      this.vehicle_type = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.vehicle_use = null; } else {
      this.vehicle_use = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.travel_direction = null; } else {
      this.travel_direction = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.maneuver = null; } else {
      this.maneuver = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.towed_i = null; } else {
      this.towed_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.fire_i = null; } else {
      this.fire_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.occupant_cnt = null; } else {
      this.occupant_cnt = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.exceed_speed_limit_i = null; } else {
      this.exceed_speed_limit_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.towed_by = null; } else {
      this.towed_by = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.towed_to = null; } else {
      this.towed_to = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.area_00_i = null; } else {
      this.area_00_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.area_01_i = null; } else {
      this.area_01_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.area_02_i = null; } else {
      this.area_02_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.area_03_i = null; } else {
      this.area_03_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.area_04_i = null; } else {
      this.area_04_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.area_05_i = null; } else {
      this.area_05_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.area_06_i = null; } else {
      this.area_06_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.area_07_i = null; } else {
      this.area_07_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.area_08_i = null; } else {
      this.area_08_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.area_09_i = null; } else {
      this.area_09_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.area_10_i = null; } else {
      this.area_10_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.area_11_i = null; } else {
      this.area_11_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.area_12_i = null; } else {
      this.area_12_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.area_99_i = null; } else {
      this.area_99_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.first_contact_point = null; } else {
      this.first_contact_point = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.cmv_id = null; } else {
      this.cmv_id = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.usdot_no = null; } else {
      this.usdot_no = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.ccmc_no = null; } else {
      this.ccmc_no = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.ilcc_no = null; } else {
      this.ilcc_no = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.commercial_src = null; } else {
      this.commercial_src = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.gvwr = null; } else {
      this.gvwr = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.carrier_name = null; } else {
      this.carrier_name = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.carrier_state = null; } else {
      this.carrier_state = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.carrier_city = null; } else {
      this.carrier_city = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.hazmat_placards_i = null; } else {
      this.hazmat_placards_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.hazmat_name = null; } else {
      this.hazmat_name = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.un_no = null; } else {
      this.un_no = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.hazmat_present_i = null; } else {
      this.hazmat_present_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.hazmat_report_i = null; } else {
      this.hazmat_report_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.hazmat_report_no = null; } else {
      this.hazmat_report_no = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.mcs_report_i = null; } else {
      this.mcs_report_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.mcs_report_no = null; } else {
      this.mcs_report_no = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.hazmat_vio_cause_crash_i = null; } else {
      this.hazmat_vio_cause_crash_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.mcs_vio_cause_crash_i = null; } else {
      this.mcs_vio_cause_crash_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.idot_permit_no = null; } else {
      this.idot_permit_no = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.wide_load_i = null; } else {
      this.wide_load_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.trailer1_width = null; } else {
      this.trailer1_width = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.trailer2_width = null; } else {
      this.trailer2_width = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.trailer1_length = null; } else {
      this.trailer1_length = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.trailer2_length = null; } else {
      this.trailer2_length = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.total_vehicle_length = null; } else {
      this.total_vehicle_length = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.axle_cnt = null; } else {
      this.axle_cnt = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.vehicle_config = null; } else {
      this.vehicle_config = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.cargo_body_type = null; } else {
      this.cargo_body_type = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.load_type = null; } else {
      this.load_type = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.hazmat_out_of_service_i = null; } else {
      this.hazmat_out_of_service_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.mcs_out_of_service_i = null; } else {
      this.mcs_out_of_service_i = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.hazmat_class = null; } else {
      this.hazmat_class = __cur_str;
    }

    } catch (RuntimeException e) {    throw new RuntimeException("Can't parse input data: '" + __cur_str + "'", e);    }  }

  public Object clone() throws CloneNotSupportedException {
    codegen_traffic_crashes_vehicles o = (codegen_traffic_crashes_vehicles) super.clone();
    o.crash_date = (o.crash_date != null) ? (java.sql.Timestamp) o.crash_date.clone() : null;
    return o;
  }

  public void clone0(codegen_traffic_crashes_vehicles o) throws CloneNotSupportedException {
    o.crash_date = (o.crash_date != null) ? (java.sql.Timestamp) o.crash_date.clone() : null;
  }

  public Map<String, Object> getFieldMap() {
    Map<String, Object> __sqoop$field_map = new HashMap<String, Object>();
    __sqoop$field_map.put("crash_unit_id", this.crash_unit_id);
    __sqoop$field_map.put("crash_record_id", this.crash_record_id);
    __sqoop$field_map.put("crash_date", this.crash_date);
    __sqoop$field_map.put("unit_no", this.unit_no);
    __sqoop$field_map.put("unit_type", this.unit_type);
    __sqoop$field_map.put("num_passengers", this.num_passengers);
    __sqoop$field_map.put("vehicle_id", this.vehicle_id);
    __sqoop$field_map.put("cmrc_veh_i", this.cmrc_veh_i);
    __sqoop$field_map.put("make", this.make);
    __sqoop$field_map.put("model", this.model);
    __sqoop$field_map.put("lic_plate_state", this.lic_plate_state);
    __sqoop$field_map.put("vehicle_year", this.vehicle_year);
    __sqoop$field_map.put("vehicle_defect", this.vehicle_defect);
    __sqoop$field_map.put("vehicle_type", this.vehicle_type);
    __sqoop$field_map.put("vehicle_use", this.vehicle_use);
    __sqoop$field_map.put("travel_direction", this.travel_direction);
    __sqoop$field_map.put("maneuver", this.maneuver);
    __sqoop$field_map.put("towed_i", this.towed_i);
    __sqoop$field_map.put("fire_i", this.fire_i);
    __sqoop$field_map.put("occupant_cnt", this.occupant_cnt);
    __sqoop$field_map.put("exceed_speed_limit_i", this.exceed_speed_limit_i);
    __sqoop$field_map.put("towed_by", this.towed_by);
    __sqoop$field_map.put("towed_to", this.towed_to);
    __sqoop$field_map.put("area_00_i", this.area_00_i);
    __sqoop$field_map.put("area_01_i", this.area_01_i);
    __sqoop$field_map.put("area_02_i", this.area_02_i);
    __sqoop$field_map.put("area_03_i", this.area_03_i);
    __sqoop$field_map.put("area_04_i", this.area_04_i);
    __sqoop$field_map.put("area_05_i", this.area_05_i);
    __sqoop$field_map.put("area_06_i", this.area_06_i);
    __sqoop$field_map.put("area_07_i", this.area_07_i);
    __sqoop$field_map.put("area_08_i", this.area_08_i);
    __sqoop$field_map.put("area_09_i", this.area_09_i);
    __sqoop$field_map.put("area_10_i", this.area_10_i);
    __sqoop$field_map.put("area_11_i", this.area_11_i);
    __sqoop$field_map.put("area_12_i", this.area_12_i);
    __sqoop$field_map.put("area_99_i", this.area_99_i);
    __sqoop$field_map.put("first_contact_point", this.first_contact_point);
    __sqoop$field_map.put("cmv_id", this.cmv_id);
    __sqoop$field_map.put("usdot_no", this.usdot_no);
    __sqoop$field_map.put("ccmc_no", this.ccmc_no);
    __sqoop$field_map.put("ilcc_no", this.ilcc_no);
    __sqoop$field_map.put("commercial_src", this.commercial_src);
    __sqoop$field_map.put("gvwr", this.gvwr);
    __sqoop$field_map.put("carrier_name", this.carrier_name);
    __sqoop$field_map.put("carrier_state", this.carrier_state);
    __sqoop$field_map.put("carrier_city", this.carrier_city);
    __sqoop$field_map.put("hazmat_placards_i", this.hazmat_placards_i);
    __sqoop$field_map.put("hazmat_name", this.hazmat_name);
    __sqoop$field_map.put("un_no", this.un_no);
    __sqoop$field_map.put("hazmat_present_i", this.hazmat_present_i);
    __sqoop$field_map.put("hazmat_report_i", this.hazmat_report_i);
    __sqoop$field_map.put("hazmat_report_no", this.hazmat_report_no);
    __sqoop$field_map.put("mcs_report_i", this.mcs_report_i);
    __sqoop$field_map.put("mcs_report_no", this.mcs_report_no);
    __sqoop$field_map.put("hazmat_vio_cause_crash_i", this.hazmat_vio_cause_crash_i);
    __sqoop$field_map.put("mcs_vio_cause_crash_i", this.mcs_vio_cause_crash_i);
    __sqoop$field_map.put("idot_permit_no", this.idot_permit_no);
    __sqoop$field_map.put("wide_load_i", this.wide_load_i);
    __sqoop$field_map.put("trailer1_width", this.trailer1_width);
    __sqoop$field_map.put("trailer2_width", this.trailer2_width);
    __sqoop$field_map.put("trailer1_length", this.trailer1_length);
    __sqoop$field_map.put("trailer2_length", this.trailer2_length);
    __sqoop$field_map.put("total_vehicle_length", this.total_vehicle_length);
    __sqoop$field_map.put("axle_cnt", this.axle_cnt);
    __sqoop$field_map.put("vehicle_config", this.vehicle_config);
    __sqoop$field_map.put("cargo_body_type", this.cargo_body_type);
    __sqoop$field_map.put("load_type", this.load_type);
    __sqoop$field_map.put("hazmat_out_of_service_i", this.hazmat_out_of_service_i);
    __sqoop$field_map.put("mcs_out_of_service_i", this.mcs_out_of_service_i);
    __sqoop$field_map.put("hazmat_class", this.hazmat_class);
    return __sqoop$field_map;
  }

  public void getFieldMap0(Map<String, Object> __sqoop$field_map) {
    __sqoop$field_map.put("crash_unit_id", this.crash_unit_id);
    __sqoop$field_map.put("crash_record_id", this.crash_record_id);
    __sqoop$field_map.put("crash_date", this.crash_date);
    __sqoop$field_map.put("unit_no", this.unit_no);
    __sqoop$field_map.put("unit_type", this.unit_type);
    __sqoop$field_map.put("num_passengers", this.num_passengers);
    __sqoop$field_map.put("vehicle_id", this.vehicle_id);
    __sqoop$field_map.put("cmrc_veh_i", this.cmrc_veh_i);
    __sqoop$field_map.put("make", this.make);
    __sqoop$field_map.put("model", this.model);
    __sqoop$field_map.put("lic_plate_state", this.lic_plate_state);
    __sqoop$field_map.put("vehicle_year", this.vehicle_year);
    __sqoop$field_map.put("vehicle_defect", this.vehicle_defect);
    __sqoop$field_map.put("vehicle_type", this.vehicle_type);
    __sqoop$field_map.put("vehicle_use", this.vehicle_use);
    __sqoop$field_map.put("travel_direction", this.travel_direction);
    __sqoop$field_map.put("maneuver", this.maneuver);
    __sqoop$field_map.put("towed_i", this.towed_i);
    __sqoop$field_map.put("fire_i", this.fire_i);
    __sqoop$field_map.put("occupant_cnt", this.occupant_cnt);
    __sqoop$field_map.put("exceed_speed_limit_i", this.exceed_speed_limit_i);
    __sqoop$field_map.put("towed_by", this.towed_by);
    __sqoop$field_map.put("towed_to", this.towed_to);
    __sqoop$field_map.put("area_00_i", this.area_00_i);
    __sqoop$field_map.put("area_01_i", this.area_01_i);
    __sqoop$field_map.put("area_02_i", this.area_02_i);
    __sqoop$field_map.put("area_03_i", this.area_03_i);
    __sqoop$field_map.put("area_04_i", this.area_04_i);
    __sqoop$field_map.put("area_05_i", this.area_05_i);
    __sqoop$field_map.put("area_06_i", this.area_06_i);
    __sqoop$field_map.put("area_07_i", this.area_07_i);
    __sqoop$field_map.put("area_08_i", this.area_08_i);
    __sqoop$field_map.put("area_09_i", this.area_09_i);
    __sqoop$field_map.put("area_10_i", this.area_10_i);
    __sqoop$field_map.put("area_11_i", this.area_11_i);
    __sqoop$field_map.put("area_12_i", this.area_12_i);
    __sqoop$field_map.put("area_99_i", this.area_99_i);
    __sqoop$field_map.put("first_contact_point", this.first_contact_point);
    __sqoop$field_map.put("cmv_id", this.cmv_id);
    __sqoop$field_map.put("usdot_no", this.usdot_no);
    __sqoop$field_map.put("ccmc_no", this.ccmc_no);
    __sqoop$field_map.put("ilcc_no", this.ilcc_no);
    __sqoop$field_map.put("commercial_src", this.commercial_src);
    __sqoop$field_map.put("gvwr", this.gvwr);
    __sqoop$field_map.put("carrier_name", this.carrier_name);
    __sqoop$field_map.put("carrier_state", this.carrier_state);
    __sqoop$field_map.put("carrier_city", this.carrier_city);
    __sqoop$field_map.put("hazmat_placards_i", this.hazmat_placards_i);
    __sqoop$field_map.put("hazmat_name", this.hazmat_name);
    __sqoop$field_map.put("un_no", this.un_no);
    __sqoop$field_map.put("hazmat_present_i", this.hazmat_present_i);
    __sqoop$field_map.put("hazmat_report_i", this.hazmat_report_i);
    __sqoop$field_map.put("hazmat_report_no", this.hazmat_report_no);
    __sqoop$field_map.put("mcs_report_i", this.mcs_report_i);
    __sqoop$field_map.put("mcs_report_no", this.mcs_report_no);
    __sqoop$field_map.put("hazmat_vio_cause_crash_i", this.hazmat_vio_cause_crash_i);
    __sqoop$field_map.put("mcs_vio_cause_crash_i", this.mcs_vio_cause_crash_i);
    __sqoop$field_map.put("idot_permit_no", this.idot_permit_no);
    __sqoop$field_map.put("wide_load_i", this.wide_load_i);
    __sqoop$field_map.put("trailer1_width", this.trailer1_width);
    __sqoop$field_map.put("trailer2_width", this.trailer2_width);
    __sqoop$field_map.put("trailer1_length", this.trailer1_length);
    __sqoop$field_map.put("trailer2_length", this.trailer2_length);
    __sqoop$field_map.put("total_vehicle_length", this.total_vehicle_length);
    __sqoop$field_map.put("axle_cnt", this.axle_cnt);
    __sqoop$field_map.put("vehicle_config", this.vehicle_config);
    __sqoop$field_map.put("cargo_body_type", this.cargo_body_type);
    __sqoop$field_map.put("load_type", this.load_type);
    __sqoop$field_map.put("hazmat_out_of_service_i", this.hazmat_out_of_service_i);
    __sqoop$field_map.put("mcs_out_of_service_i", this.mcs_out_of_service_i);
    __sqoop$field_map.put("hazmat_class", this.hazmat_class);
  }

  public void setField(String __fieldName, Object __fieldVal) {
    if (!setters.containsKey(__fieldName)) {
      throw new RuntimeException("No such field:"+__fieldName);
    }
    setters.get(__fieldName).setField(__fieldVal);
  }

}

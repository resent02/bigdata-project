// ORM class for table 'traffic_crashes_people'
// WARNING: This class is AUTO-GENERATED. Modify at your own risk.
//
// Debug information:
// Generated date: Mon May 11 13:37:00 MSK 2026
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

public class codegen_traffic_crashes_people extends SqoopRecord  implements DBWritable, Writable {
  private final int PROTOCOL_VERSION = 3;
  public int getClassFormatVersion() { return PROTOCOL_VERSION; }
  public static interface FieldSetterCommand {    void setField(Object value);  }  protected ResultSet __cur_result_set;
  private Map<String, FieldSetterCommand> setters = new HashMap<String, FieldSetterCommand>();
  private void init0() {
    setters.put("person_id", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_people.this.person_id = (String)value;
      }
    });
    setters.put("person_type", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_people.this.person_type = (String)value;
      }
    });
    setters.put("crash_record_id", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_people.this.crash_record_id = (String)value;
      }
    });
    setters.put("vehicle_id", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_people.this.vehicle_id = (Long)value;
      }
    });
    setters.put("crash_date", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_people.this.crash_date = (java.sql.Timestamp)value;
      }
    });
    setters.put("seat_no", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_people.this.seat_no = (String)value;
      }
    });
    setters.put("city", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_people.this.city = (String)value;
      }
    });
    setters.put("state", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_people.this.state = (String)value;
      }
    });
    setters.put("zipcode", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_people.this.zipcode = (String)value;
      }
    });
    setters.put("sex", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_people.this.sex = (String)value;
      }
    });
    setters.put("age", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_people.this.age = (Integer)value;
      }
    });
    setters.put("drivers_license_state", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_people.this.drivers_license_state = (String)value;
      }
    });
    setters.put("drivers_license_class", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_people.this.drivers_license_class = (String)value;
      }
    });
    setters.put("safety_equipment", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_people.this.safety_equipment = (String)value;
      }
    });
    setters.put("airbag_deployed", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_people.this.airbag_deployed = (String)value;
      }
    });
    setters.put("ejection", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_people.this.ejection = (String)value;
      }
    });
    setters.put("injury_classification", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_people.this.injury_classification = (String)value;
      }
    });
    setters.put("hospital", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_people.this.hospital = (String)value;
      }
    });
    setters.put("ems_agency", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_people.this.ems_agency = (String)value;
      }
    });
    setters.put("ems_run_no", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_people.this.ems_run_no = (String)value;
      }
    });
    setters.put("driver_action", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_people.this.driver_action = (String)value;
      }
    });
    setters.put("driver_vision", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_people.this.driver_vision = (String)value;
      }
    });
    setters.put("physical_condition", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_people.this.physical_condition = (String)value;
      }
    });
    setters.put("pedpedal_action", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_people.this.pedpedal_action = (String)value;
      }
    });
    setters.put("pedpedal_visibility", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_people.this.pedpedal_visibility = (String)value;
      }
    });
    setters.put("pedpedal_location", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_people.this.pedpedal_location = (String)value;
      }
    });
    setters.put("bac_result", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_people.this.bac_result = (String)value;
      }
    });
    setters.put("bac_result_value", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_people.this.bac_result_value = (String)value;
      }
    });
    setters.put("cell_phone_use", new FieldSetterCommand() {
      @Override
      public void setField(Object value) {
        codegen_traffic_crashes_people.this.cell_phone_use = (String)value;
      }
    });
  }
  public codegen_traffic_crashes_people() {
    init0();
  }
  private String person_id;
  public String get_person_id() {
    return person_id;
  }
  public void set_person_id(String person_id) {
    this.person_id = person_id;
  }
  public codegen_traffic_crashes_people with_person_id(String person_id) {
    this.person_id = person_id;
    return this;
  }
  private String person_type;
  public String get_person_type() {
    return person_type;
  }
  public void set_person_type(String person_type) {
    this.person_type = person_type;
  }
  public codegen_traffic_crashes_people with_person_type(String person_type) {
    this.person_type = person_type;
    return this;
  }
  private String crash_record_id;
  public String get_crash_record_id() {
    return crash_record_id;
  }
  public void set_crash_record_id(String crash_record_id) {
    this.crash_record_id = crash_record_id;
  }
  public codegen_traffic_crashes_people with_crash_record_id(String crash_record_id) {
    this.crash_record_id = crash_record_id;
    return this;
  }
  private Long vehicle_id;
  public Long get_vehicle_id() {
    return vehicle_id;
  }
  public void set_vehicle_id(Long vehicle_id) {
    this.vehicle_id = vehicle_id;
  }
  public codegen_traffic_crashes_people with_vehicle_id(Long vehicle_id) {
    this.vehicle_id = vehicle_id;
    return this;
  }
  private java.sql.Timestamp crash_date;
  public java.sql.Timestamp get_crash_date() {
    return crash_date;
  }
  public void set_crash_date(java.sql.Timestamp crash_date) {
    this.crash_date = crash_date;
  }
  public codegen_traffic_crashes_people with_crash_date(java.sql.Timestamp crash_date) {
    this.crash_date = crash_date;
    return this;
  }
  private String seat_no;
  public String get_seat_no() {
    return seat_no;
  }
  public void set_seat_no(String seat_no) {
    this.seat_no = seat_no;
  }
  public codegen_traffic_crashes_people with_seat_no(String seat_no) {
    this.seat_no = seat_no;
    return this;
  }
  private String city;
  public String get_city() {
    return city;
  }
  public void set_city(String city) {
    this.city = city;
  }
  public codegen_traffic_crashes_people with_city(String city) {
    this.city = city;
    return this;
  }
  private String state;
  public String get_state() {
    return state;
  }
  public void set_state(String state) {
    this.state = state;
  }
  public codegen_traffic_crashes_people with_state(String state) {
    this.state = state;
    return this;
  }
  private String zipcode;
  public String get_zipcode() {
    return zipcode;
  }
  public void set_zipcode(String zipcode) {
    this.zipcode = zipcode;
  }
  public codegen_traffic_crashes_people with_zipcode(String zipcode) {
    this.zipcode = zipcode;
    return this;
  }
  private String sex;
  public String get_sex() {
    return sex;
  }
  public void set_sex(String sex) {
    this.sex = sex;
  }
  public codegen_traffic_crashes_people with_sex(String sex) {
    this.sex = sex;
    return this;
  }
  private Integer age;
  public Integer get_age() {
    return age;
  }
  public void set_age(Integer age) {
    this.age = age;
  }
  public codegen_traffic_crashes_people with_age(Integer age) {
    this.age = age;
    return this;
  }
  private String drivers_license_state;
  public String get_drivers_license_state() {
    return drivers_license_state;
  }
  public void set_drivers_license_state(String drivers_license_state) {
    this.drivers_license_state = drivers_license_state;
  }
  public codegen_traffic_crashes_people with_drivers_license_state(String drivers_license_state) {
    this.drivers_license_state = drivers_license_state;
    return this;
  }
  private String drivers_license_class;
  public String get_drivers_license_class() {
    return drivers_license_class;
  }
  public void set_drivers_license_class(String drivers_license_class) {
    this.drivers_license_class = drivers_license_class;
  }
  public codegen_traffic_crashes_people with_drivers_license_class(String drivers_license_class) {
    this.drivers_license_class = drivers_license_class;
    return this;
  }
  private String safety_equipment;
  public String get_safety_equipment() {
    return safety_equipment;
  }
  public void set_safety_equipment(String safety_equipment) {
    this.safety_equipment = safety_equipment;
  }
  public codegen_traffic_crashes_people with_safety_equipment(String safety_equipment) {
    this.safety_equipment = safety_equipment;
    return this;
  }
  private String airbag_deployed;
  public String get_airbag_deployed() {
    return airbag_deployed;
  }
  public void set_airbag_deployed(String airbag_deployed) {
    this.airbag_deployed = airbag_deployed;
  }
  public codegen_traffic_crashes_people with_airbag_deployed(String airbag_deployed) {
    this.airbag_deployed = airbag_deployed;
    return this;
  }
  private String ejection;
  public String get_ejection() {
    return ejection;
  }
  public void set_ejection(String ejection) {
    this.ejection = ejection;
  }
  public codegen_traffic_crashes_people with_ejection(String ejection) {
    this.ejection = ejection;
    return this;
  }
  private String injury_classification;
  public String get_injury_classification() {
    return injury_classification;
  }
  public void set_injury_classification(String injury_classification) {
    this.injury_classification = injury_classification;
  }
  public codegen_traffic_crashes_people with_injury_classification(String injury_classification) {
    this.injury_classification = injury_classification;
    return this;
  }
  private String hospital;
  public String get_hospital() {
    return hospital;
  }
  public void set_hospital(String hospital) {
    this.hospital = hospital;
  }
  public codegen_traffic_crashes_people with_hospital(String hospital) {
    this.hospital = hospital;
    return this;
  }
  private String ems_agency;
  public String get_ems_agency() {
    return ems_agency;
  }
  public void set_ems_agency(String ems_agency) {
    this.ems_agency = ems_agency;
  }
  public codegen_traffic_crashes_people with_ems_agency(String ems_agency) {
    this.ems_agency = ems_agency;
    return this;
  }
  private String ems_run_no;
  public String get_ems_run_no() {
    return ems_run_no;
  }
  public void set_ems_run_no(String ems_run_no) {
    this.ems_run_no = ems_run_no;
  }
  public codegen_traffic_crashes_people with_ems_run_no(String ems_run_no) {
    this.ems_run_no = ems_run_no;
    return this;
  }
  private String driver_action;
  public String get_driver_action() {
    return driver_action;
  }
  public void set_driver_action(String driver_action) {
    this.driver_action = driver_action;
  }
  public codegen_traffic_crashes_people with_driver_action(String driver_action) {
    this.driver_action = driver_action;
    return this;
  }
  private String driver_vision;
  public String get_driver_vision() {
    return driver_vision;
  }
  public void set_driver_vision(String driver_vision) {
    this.driver_vision = driver_vision;
  }
  public codegen_traffic_crashes_people with_driver_vision(String driver_vision) {
    this.driver_vision = driver_vision;
    return this;
  }
  private String physical_condition;
  public String get_physical_condition() {
    return physical_condition;
  }
  public void set_physical_condition(String physical_condition) {
    this.physical_condition = physical_condition;
  }
  public codegen_traffic_crashes_people with_physical_condition(String physical_condition) {
    this.physical_condition = physical_condition;
    return this;
  }
  private String pedpedal_action;
  public String get_pedpedal_action() {
    return pedpedal_action;
  }
  public void set_pedpedal_action(String pedpedal_action) {
    this.pedpedal_action = pedpedal_action;
  }
  public codegen_traffic_crashes_people with_pedpedal_action(String pedpedal_action) {
    this.pedpedal_action = pedpedal_action;
    return this;
  }
  private String pedpedal_visibility;
  public String get_pedpedal_visibility() {
    return pedpedal_visibility;
  }
  public void set_pedpedal_visibility(String pedpedal_visibility) {
    this.pedpedal_visibility = pedpedal_visibility;
  }
  public codegen_traffic_crashes_people with_pedpedal_visibility(String pedpedal_visibility) {
    this.pedpedal_visibility = pedpedal_visibility;
    return this;
  }
  private String pedpedal_location;
  public String get_pedpedal_location() {
    return pedpedal_location;
  }
  public void set_pedpedal_location(String pedpedal_location) {
    this.pedpedal_location = pedpedal_location;
  }
  public codegen_traffic_crashes_people with_pedpedal_location(String pedpedal_location) {
    this.pedpedal_location = pedpedal_location;
    return this;
  }
  private String bac_result;
  public String get_bac_result() {
    return bac_result;
  }
  public void set_bac_result(String bac_result) {
    this.bac_result = bac_result;
  }
  public codegen_traffic_crashes_people with_bac_result(String bac_result) {
    this.bac_result = bac_result;
    return this;
  }
  private String bac_result_value;
  public String get_bac_result_value() {
    return bac_result_value;
  }
  public void set_bac_result_value(String bac_result_value) {
    this.bac_result_value = bac_result_value;
  }
  public codegen_traffic_crashes_people with_bac_result_value(String bac_result_value) {
    this.bac_result_value = bac_result_value;
    return this;
  }
  private String cell_phone_use;
  public String get_cell_phone_use() {
    return cell_phone_use;
  }
  public void set_cell_phone_use(String cell_phone_use) {
    this.cell_phone_use = cell_phone_use;
  }
  public codegen_traffic_crashes_people with_cell_phone_use(String cell_phone_use) {
    this.cell_phone_use = cell_phone_use;
    return this;
  }
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof codegen_traffic_crashes_people)) {
      return false;
    }
    codegen_traffic_crashes_people that = (codegen_traffic_crashes_people) o;
    boolean equal = true;
    equal = equal && (this.person_id == null ? that.person_id == null : this.person_id.equals(that.person_id));
    equal = equal && (this.person_type == null ? that.person_type == null : this.person_type.equals(that.person_type));
    equal = equal && (this.crash_record_id == null ? that.crash_record_id == null : this.crash_record_id.equals(that.crash_record_id));
    equal = equal && (this.vehicle_id == null ? that.vehicle_id == null : this.vehicle_id.equals(that.vehicle_id));
    equal = equal && (this.crash_date == null ? that.crash_date == null : this.crash_date.equals(that.crash_date));
    equal = equal && (this.seat_no == null ? that.seat_no == null : this.seat_no.equals(that.seat_no));
    equal = equal && (this.city == null ? that.city == null : this.city.equals(that.city));
    equal = equal && (this.state == null ? that.state == null : this.state.equals(that.state));
    equal = equal && (this.zipcode == null ? that.zipcode == null : this.zipcode.equals(that.zipcode));
    equal = equal && (this.sex == null ? that.sex == null : this.sex.equals(that.sex));
    equal = equal && (this.age == null ? that.age == null : this.age.equals(that.age));
    equal = equal && (this.drivers_license_state == null ? that.drivers_license_state == null : this.drivers_license_state.equals(that.drivers_license_state));
    equal = equal && (this.drivers_license_class == null ? that.drivers_license_class == null : this.drivers_license_class.equals(that.drivers_license_class));
    equal = equal && (this.safety_equipment == null ? that.safety_equipment == null : this.safety_equipment.equals(that.safety_equipment));
    equal = equal && (this.airbag_deployed == null ? that.airbag_deployed == null : this.airbag_deployed.equals(that.airbag_deployed));
    equal = equal && (this.ejection == null ? that.ejection == null : this.ejection.equals(that.ejection));
    equal = equal && (this.injury_classification == null ? that.injury_classification == null : this.injury_classification.equals(that.injury_classification));
    equal = equal && (this.hospital == null ? that.hospital == null : this.hospital.equals(that.hospital));
    equal = equal && (this.ems_agency == null ? that.ems_agency == null : this.ems_agency.equals(that.ems_agency));
    equal = equal && (this.ems_run_no == null ? that.ems_run_no == null : this.ems_run_no.equals(that.ems_run_no));
    equal = equal && (this.driver_action == null ? that.driver_action == null : this.driver_action.equals(that.driver_action));
    equal = equal && (this.driver_vision == null ? that.driver_vision == null : this.driver_vision.equals(that.driver_vision));
    equal = equal && (this.physical_condition == null ? that.physical_condition == null : this.physical_condition.equals(that.physical_condition));
    equal = equal && (this.pedpedal_action == null ? that.pedpedal_action == null : this.pedpedal_action.equals(that.pedpedal_action));
    equal = equal && (this.pedpedal_visibility == null ? that.pedpedal_visibility == null : this.pedpedal_visibility.equals(that.pedpedal_visibility));
    equal = equal && (this.pedpedal_location == null ? that.pedpedal_location == null : this.pedpedal_location.equals(that.pedpedal_location));
    equal = equal && (this.bac_result == null ? that.bac_result == null : this.bac_result.equals(that.bac_result));
    equal = equal && (this.bac_result_value == null ? that.bac_result_value == null : this.bac_result_value.equals(that.bac_result_value));
    equal = equal && (this.cell_phone_use == null ? that.cell_phone_use == null : this.cell_phone_use.equals(that.cell_phone_use));
    return equal;
  }
  public boolean equals0(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof codegen_traffic_crashes_people)) {
      return false;
    }
    codegen_traffic_crashes_people that = (codegen_traffic_crashes_people) o;
    boolean equal = true;
    equal = equal && (this.person_id == null ? that.person_id == null : this.person_id.equals(that.person_id));
    equal = equal && (this.person_type == null ? that.person_type == null : this.person_type.equals(that.person_type));
    equal = equal && (this.crash_record_id == null ? that.crash_record_id == null : this.crash_record_id.equals(that.crash_record_id));
    equal = equal && (this.vehicle_id == null ? that.vehicle_id == null : this.vehicle_id.equals(that.vehicle_id));
    equal = equal && (this.crash_date == null ? that.crash_date == null : this.crash_date.equals(that.crash_date));
    equal = equal && (this.seat_no == null ? that.seat_no == null : this.seat_no.equals(that.seat_no));
    equal = equal && (this.city == null ? that.city == null : this.city.equals(that.city));
    equal = equal && (this.state == null ? that.state == null : this.state.equals(that.state));
    equal = equal && (this.zipcode == null ? that.zipcode == null : this.zipcode.equals(that.zipcode));
    equal = equal && (this.sex == null ? that.sex == null : this.sex.equals(that.sex));
    equal = equal && (this.age == null ? that.age == null : this.age.equals(that.age));
    equal = equal && (this.drivers_license_state == null ? that.drivers_license_state == null : this.drivers_license_state.equals(that.drivers_license_state));
    equal = equal && (this.drivers_license_class == null ? that.drivers_license_class == null : this.drivers_license_class.equals(that.drivers_license_class));
    equal = equal && (this.safety_equipment == null ? that.safety_equipment == null : this.safety_equipment.equals(that.safety_equipment));
    equal = equal && (this.airbag_deployed == null ? that.airbag_deployed == null : this.airbag_deployed.equals(that.airbag_deployed));
    equal = equal && (this.ejection == null ? that.ejection == null : this.ejection.equals(that.ejection));
    equal = equal && (this.injury_classification == null ? that.injury_classification == null : this.injury_classification.equals(that.injury_classification));
    equal = equal && (this.hospital == null ? that.hospital == null : this.hospital.equals(that.hospital));
    equal = equal && (this.ems_agency == null ? that.ems_agency == null : this.ems_agency.equals(that.ems_agency));
    equal = equal && (this.ems_run_no == null ? that.ems_run_no == null : this.ems_run_no.equals(that.ems_run_no));
    equal = equal && (this.driver_action == null ? that.driver_action == null : this.driver_action.equals(that.driver_action));
    equal = equal && (this.driver_vision == null ? that.driver_vision == null : this.driver_vision.equals(that.driver_vision));
    equal = equal && (this.physical_condition == null ? that.physical_condition == null : this.physical_condition.equals(that.physical_condition));
    equal = equal && (this.pedpedal_action == null ? that.pedpedal_action == null : this.pedpedal_action.equals(that.pedpedal_action));
    equal = equal && (this.pedpedal_visibility == null ? that.pedpedal_visibility == null : this.pedpedal_visibility.equals(that.pedpedal_visibility));
    equal = equal && (this.pedpedal_location == null ? that.pedpedal_location == null : this.pedpedal_location.equals(that.pedpedal_location));
    equal = equal && (this.bac_result == null ? that.bac_result == null : this.bac_result.equals(that.bac_result));
    equal = equal && (this.bac_result_value == null ? that.bac_result_value == null : this.bac_result_value.equals(that.bac_result_value));
    equal = equal && (this.cell_phone_use == null ? that.cell_phone_use == null : this.cell_phone_use.equals(that.cell_phone_use));
    return equal;
  }
  public void readFields(ResultSet __dbResults) throws SQLException {
    this.__cur_result_set = __dbResults;
    this.person_id = JdbcWritableBridge.readString(1, __dbResults);
    this.person_type = JdbcWritableBridge.readString(2, __dbResults);
    this.crash_record_id = JdbcWritableBridge.readString(3, __dbResults);
    this.vehicle_id = JdbcWritableBridge.readLong(4, __dbResults);
    this.crash_date = JdbcWritableBridge.readTimestamp(5, __dbResults);
    this.seat_no = JdbcWritableBridge.readString(6, __dbResults);
    this.city = JdbcWritableBridge.readString(7, __dbResults);
    this.state = JdbcWritableBridge.readString(8, __dbResults);
    this.zipcode = JdbcWritableBridge.readString(9, __dbResults);
    this.sex = JdbcWritableBridge.readString(10, __dbResults);
    this.age = JdbcWritableBridge.readInteger(11, __dbResults);
    this.drivers_license_state = JdbcWritableBridge.readString(12, __dbResults);
    this.drivers_license_class = JdbcWritableBridge.readString(13, __dbResults);
    this.safety_equipment = JdbcWritableBridge.readString(14, __dbResults);
    this.airbag_deployed = JdbcWritableBridge.readString(15, __dbResults);
    this.ejection = JdbcWritableBridge.readString(16, __dbResults);
    this.injury_classification = JdbcWritableBridge.readString(17, __dbResults);
    this.hospital = JdbcWritableBridge.readString(18, __dbResults);
    this.ems_agency = JdbcWritableBridge.readString(19, __dbResults);
    this.ems_run_no = JdbcWritableBridge.readString(20, __dbResults);
    this.driver_action = JdbcWritableBridge.readString(21, __dbResults);
    this.driver_vision = JdbcWritableBridge.readString(22, __dbResults);
    this.physical_condition = JdbcWritableBridge.readString(23, __dbResults);
    this.pedpedal_action = JdbcWritableBridge.readString(24, __dbResults);
    this.pedpedal_visibility = JdbcWritableBridge.readString(25, __dbResults);
    this.pedpedal_location = JdbcWritableBridge.readString(26, __dbResults);
    this.bac_result = JdbcWritableBridge.readString(27, __dbResults);
    this.bac_result_value = JdbcWritableBridge.readString(28, __dbResults);
    this.cell_phone_use = JdbcWritableBridge.readString(29, __dbResults);
  }
  public void readFields0(ResultSet __dbResults) throws SQLException {
    this.person_id = JdbcWritableBridge.readString(1, __dbResults);
    this.person_type = JdbcWritableBridge.readString(2, __dbResults);
    this.crash_record_id = JdbcWritableBridge.readString(3, __dbResults);
    this.vehicle_id = JdbcWritableBridge.readLong(4, __dbResults);
    this.crash_date = JdbcWritableBridge.readTimestamp(5, __dbResults);
    this.seat_no = JdbcWritableBridge.readString(6, __dbResults);
    this.city = JdbcWritableBridge.readString(7, __dbResults);
    this.state = JdbcWritableBridge.readString(8, __dbResults);
    this.zipcode = JdbcWritableBridge.readString(9, __dbResults);
    this.sex = JdbcWritableBridge.readString(10, __dbResults);
    this.age = JdbcWritableBridge.readInteger(11, __dbResults);
    this.drivers_license_state = JdbcWritableBridge.readString(12, __dbResults);
    this.drivers_license_class = JdbcWritableBridge.readString(13, __dbResults);
    this.safety_equipment = JdbcWritableBridge.readString(14, __dbResults);
    this.airbag_deployed = JdbcWritableBridge.readString(15, __dbResults);
    this.ejection = JdbcWritableBridge.readString(16, __dbResults);
    this.injury_classification = JdbcWritableBridge.readString(17, __dbResults);
    this.hospital = JdbcWritableBridge.readString(18, __dbResults);
    this.ems_agency = JdbcWritableBridge.readString(19, __dbResults);
    this.ems_run_no = JdbcWritableBridge.readString(20, __dbResults);
    this.driver_action = JdbcWritableBridge.readString(21, __dbResults);
    this.driver_vision = JdbcWritableBridge.readString(22, __dbResults);
    this.physical_condition = JdbcWritableBridge.readString(23, __dbResults);
    this.pedpedal_action = JdbcWritableBridge.readString(24, __dbResults);
    this.pedpedal_visibility = JdbcWritableBridge.readString(25, __dbResults);
    this.pedpedal_location = JdbcWritableBridge.readString(26, __dbResults);
    this.bac_result = JdbcWritableBridge.readString(27, __dbResults);
    this.bac_result_value = JdbcWritableBridge.readString(28, __dbResults);
    this.cell_phone_use = JdbcWritableBridge.readString(29, __dbResults);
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
    JdbcWritableBridge.writeString(person_id, 1 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(person_type, 2 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(crash_record_id, 3 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeLong(vehicle_id, 4 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeTimestamp(crash_date, 5 + __off, 93, __dbStmt);
    JdbcWritableBridge.writeString(seat_no, 6 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(city, 7 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(state, 8 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(zipcode, 9 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(sex, 10 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeInteger(age, 11 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeString(drivers_license_state, 12 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(drivers_license_class, 13 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(safety_equipment, 14 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(airbag_deployed, 15 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(ejection, 16 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(injury_classification, 17 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(hospital, 18 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(ems_agency, 19 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(ems_run_no, 20 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(driver_action, 21 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(driver_vision, 22 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(physical_condition, 23 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(pedpedal_action, 24 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(pedpedal_visibility, 25 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(pedpedal_location, 26 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(bac_result, 27 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(bac_result_value, 28 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(cell_phone_use, 29 + __off, 12, __dbStmt);
    return 29;
  }
  public void write0(PreparedStatement __dbStmt, int __off) throws SQLException {
    JdbcWritableBridge.writeString(person_id, 1 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(person_type, 2 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(crash_record_id, 3 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeLong(vehicle_id, 4 + __off, -5, __dbStmt);
    JdbcWritableBridge.writeTimestamp(crash_date, 5 + __off, 93, __dbStmt);
    JdbcWritableBridge.writeString(seat_no, 6 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(city, 7 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(state, 8 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(zipcode, 9 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(sex, 10 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeInteger(age, 11 + __off, 4, __dbStmt);
    JdbcWritableBridge.writeString(drivers_license_state, 12 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(drivers_license_class, 13 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(safety_equipment, 14 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(airbag_deployed, 15 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(ejection, 16 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(injury_classification, 17 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(hospital, 18 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(ems_agency, 19 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(ems_run_no, 20 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(driver_action, 21 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(driver_vision, 22 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(physical_condition, 23 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(pedpedal_action, 24 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(pedpedal_visibility, 25 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(pedpedal_location, 26 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(bac_result, 27 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(bac_result_value, 28 + __off, 12, __dbStmt);
    JdbcWritableBridge.writeString(cell_phone_use, 29 + __off, 12, __dbStmt);
  }
  public void readFields(DataInput __dataIn) throws IOException {
this.readFields0(__dataIn);  }
  public void readFields0(DataInput __dataIn) throws IOException {
    if (__dataIn.readBoolean()) { 
        this.person_id = null;
    } else {
    this.person_id = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.person_type = null;
    } else {
    this.person_type = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.crash_record_id = null;
    } else {
    this.crash_record_id = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.vehicle_id = null;
    } else {
    this.vehicle_id = Long.valueOf(__dataIn.readLong());
    }
    if (__dataIn.readBoolean()) { 
        this.crash_date = null;
    } else {
    this.crash_date = new Timestamp(__dataIn.readLong());
    this.crash_date.setNanos(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.seat_no = null;
    } else {
    this.seat_no = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.city = null;
    } else {
    this.city = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.state = null;
    } else {
    this.state = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.zipcode = null;
    } else {
    this.zipcode = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.sex = null;
    } else {
    this.sex = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.age = null;
    } else {
    this.age = Integer.valueOf(__dataIn.readInt());
    }
    if (__dataIn.readBoolean()) { 
        this.drivers_license_state = null;
    } else {
    this.drivers_license_state = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.drivers_license_class = null;
    } else {
    this.drivers_license_class = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.safety_equipment = null;
    } else {
    this.safety_equipment = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.airbag_deployed = null;
    } else {
    this.airbag_deployed = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.ejection = null;
    } else {
    this.ejection = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.injury_classification = null;
    } else {
    this.injury_classification = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.hospital = null;
    } else {
    this.hospital = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.ems_agency = null;
    } else {
    this.ems_agency = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.ems_run_no = null;
    } else {
    this.ems_run_no = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.driver_action = null;
    } else {
    this.driver_action = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.driver_vision = null;
    } else {
    this.driver_vision = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.physical_condition = null;
    } else {
    this.physical_condition = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.pedpedal_action = null;
    } else {
    this.pedpedal_action = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.pedpedal_visibility = null;
    } else {
    this.pedpedal_visibility = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.pedpedal_location = null;
    } else {
    this.pedpedal_location = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.bac_result = null;
    } else {
    this.bac_result = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.bac_result_value = null;
    } else {
    this.bac_result_value = Text.readString(__dataIn);
    }
    if (__dataIn.readBoolean()) { 
        this.cell_phone_use = null;
    } else {
    this.cell_phone_use = Text.readString(__dataIn);
    }
  }
  public void write(DataOutput __dataOut) throws IOException {
    if (null == this.person_id) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, person_id);
    }
    if (null == this.person_type) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, person_type);
    }
    if (null == this.crash_record_id) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, crash_record_id);
    }
    if (null == this.vehicle_id) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.vehicle_id);
    }
    if (null == this.crash_date) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.crash_date.getTime());
    __dataOut.writeInt(this.crash_date.getNanos());
    }
    if (null == this.seat_no) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, seat_no);
    }
    if (null == this.city) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, city);
    }
    if (null == this.state) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, state);
    }
    if (null == this.zipcode) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, zipcode);
    }
    if (null == this.sex) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, sex);
    }
    if (null == this.age) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.age);
    }
    if (null == this.drivers_license_state) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, drivers_license_state);
    }
    if (null == this.drivers_license_class) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, drivers_license_class);
    }
    if (null == this.safety_equipment) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, safety_equipment);
    }
    if (null == this.airbag_deployed) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, airbag_deployed);
    }
    if (null == this.ejection) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, ejection);
    }
    if (null == this.injury_classification) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, injury_classification);
    }
    if (null == this.hospital) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, hospital);
    }
    if (null == this.ems_agency) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, ems_agency);
    }
    if (null == this.ems_run_no) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, ems_run_no);
    }
    if (null == this.driver_action) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, driver_action);
    }
    if (null == this.driver_vision) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, driver_vision);
    }
    if (null == this.physical_condition) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, physical_condition);
    }
    if (null == this.pedpedal_action) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, pedpedal_action);
    }
    if (null == this.pedpedal_visibility) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, pedpedal_visibility);
    }
    if (null == this.pedpedal_location) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, pedpedal_location);
    }
    if (null == this.bac_result) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, bac_result);
    }
    if (null == this.bac_result_value) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, bac_result_value);
    }
    if (null == this.cell_phone_use) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, cell_phone_use);
    }
  }
  public void write0(DataOutput __dataOut) throws IOException {
    if (null == this.person_id) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, person_id);
    }
    if (null == this.person_type) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, person_type);
    }
    if (null == this.crash_record_id) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, crash_record_id);
    }
    if (null == this.vehicle_id) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.vehicle_id);
    }
    if (null == this.crash_date) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeLong(this.crash_date.getTime());
    __dataOut.writeInt(this.crash_date.getNanos());
    }
    if (null == this.seat_no) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, seat_no);
    }
    if (null == this.city) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, city);
    }
    if (null == this.state) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, state);
    }
    if (null == this.zipcode) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, zipcode);
    }
    if (null == this.sex) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, sex);
    }
    if (null == this.age) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    __dataOut.writeInt(this.age);
    }
    if (null == this.drivers_license_state) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, drivers_license_state);
    }
    if (null == this.drivers_license_class) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, drivers_license_class);
    }
    if (null == this.safety_equipment) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, safety_equipment);
    }
    if (null == this.airbag_deployed) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, airbag_deployed);
    }
    if (null == this.ejection) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, ejection);
    }
    if (null == this.injury_classification) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, injury_classification);
    }
    if (null == this.hospital) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, hospital);
    }
    if (null == this.ems_agency) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, ems_agency);
    }
    if (null == this.ems_run_no) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, ems_run_no);
    }
    if (null == this.driver_action) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, driver_action);
    }
    if (null == this.driver_vision) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, driver_vision);
    }
    if (null == this.physical_condition) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, physical_condition);
    }
    if (null == this.pedpedal_action) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, pedpedal_action);
    }
    if (null == this.pedpedal_visibility) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, pedpedal_visibility);
    }
    if (null == this.pedpedal_location) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, pedpedal_location);
    }
    if (null == this.bac_result) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, bac_result);
    }
    if (null == this.bac_result_value) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, bac_result_value);
    }
    if (null == this.cell_phone_use) { 
        __dataOut.writeBoolean(true);
    } else {
        __dataOut.writeBoolean(false);
    Text.writeString(__dataOut, cell_phone_use);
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
    __sb.append(FieldFormatter.escapeAndEnclose(person_id==null?"null":person_id, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(person_type==null?"null":person_type, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(crash_record_id==null?"null":crash_record_id, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(vehicle_id==null?"null":"" + vehicle_id, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(crash_date==null?"null":"" + crash_date, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(seat_no==null?"null":seat_no, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(city==null?"null":city, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(state==null?"null":state, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(zipcode==null?"null":zipcode, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(sex==null?"null":sex, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(age==null?"null":"" + age, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(drivers_license_state==null?"null":drivers_license_state, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(drivers_license_class==null?"null":drivers_license_class, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(safety_equipment==null?"null":safety_equipment, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(airbag_deployed==null?"null":airbag_deployed, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(ejection==null?"null":ejection, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(injury_classification==null?"null":injury_classification, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(hospital==null?"null":hospital, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(ems_agency==null?"null":ems_agency, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(ems_run_no==null?"null":ems_run_no, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(driver_action==null?"null":driver_action, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(driver_vision==null?"null":driver_vision, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(physical_condition==null?"null":physical_condition, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(pedpedal_action==null?"null":pedpedal_action, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(pedpedal_visibility==null?"null":pedpedal_visibility, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(pedpedal_location==null?"null":pedpedal_location, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(bac_result==null?"null":bac_result, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(bac_result_value==null?"null":bac_result_value, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(cell_phone_use==null?"null":cell_phone_use, delimiters));
    if (useRecordDelim) {
      __sb.append(delimiters.getLinesTerminatedBy());
    }
    return __sb.toString();
  }
  public void toString0(DelimiterSet delimiters, StringBuilder __sb, char fieldDelim) {
    __sb.append(FieldFormatter.escapeAndEnclose(person_id==null?"null":person_id, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(person_type==null?"null":person_type, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(crash_record_id==null?"null":crash_record_id, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(vehicle_id==null?"null":"" + vehicle_id, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(crash_date==null?"null":"" + crash_date, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(seat_no==null?"null":seat_no, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(city==null?"null":city, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(state==null?"null":state, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(zipcode==null?"null":zipcode, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(sex==null?"null":sex, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(age==null?"null":"" + age, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(drivers_license_state==null?"null":drivers_license_state, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(drivers_license_class==null?"null":drivers_license_class, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(safety_equipment==null?"null":safety_equipment, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(airbag_deployed==null?"null":airbag_deployed, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(ejection==null?"null":ejection, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(injury_classification==null?"null":injury_classification, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(hospital==null?"null":hospital, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(ems_agency==null?"null":ems_agency, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(ems_run_no==null?"null":ems_run_no, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(driver_action==null?"null":driver_action, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(driver_vision==null?"null":driver_vision, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(physical_condition==null?"null":physical_condition, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(pedpedal_action==null?"null":pedpedal_action, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(pedpedal_visibility==null?"null":pedpedal_visibility, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(pedpedal_location==null?"null":pedpedal_location, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(bac_result==null?"null":bac_result, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(bac_result_value==null?"null":bac_result_value, delimiters));
    __sb.append(fieldDelim);
    __sb.append(FieldFormatter.escapeAndEnclose(cell_phone_use==null?"null":cell_phone_use, delimiters));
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
    if (__cur_str.equals("null")) { this.person_id = null; } else {
      this.person_id = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.person_type = null; } else {
      this.person_type = __cur_str;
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
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.vehicle_id = null; } else {
      this.vehicle_id = Long.valueOf(__cur_str);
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
    if (__cur_str.equals("null")) { this.seat_no = null; } else {
      this.seat_no = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.city = null; } else {
      this.city = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.state = null; } else {
      this.state = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.zipcode = null; } else {
      this.zipcode = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.sex = null; } else {
      this.sex = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.age = null; } else {
      this.age = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.drivers_license_state = null; } else {
      this.drivers_license_state = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.drivers_license_class = null; } else {
      this.drivers_license_class = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.safety_equipment = null; } else {
      this.safety_equipment = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.airbag_deployed = null; } else {
      this.airbag_deployed = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.ejection = null; } else {
      this.ejection = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.injury_classification = null; } else {
      this.injury_classification = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.hospital = null; } else {
      this.hospital = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.ems_agency = null; } else {
      this.ems_agency = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.ems_run_no = null; } else {
      this.ems_run_no = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.driver_action = null; } else {
      this.driver_action = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.driver_vision = null; } else {
      this.driver_vision = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.physical_condition = null; } else {
      this.physical_condition = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.pedpedal_action = null; } else {
      this.pedpedal_action = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.pedpedal_visibility = null; } else {
      this.pedpedal_visibility = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.pedpedal_location = null; } else {
      this.pedpedal_location = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.bac_result = null; } else {
      this.bac_result = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.bac_result_value = null; } else {
      this.bac_result_value = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.cell_phone_use = null; } else {
      this.cell_phone_use = __cur_str;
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
    if (__cur_str.equals("null")) { this.person_id = null; } else {
      this.person_id = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.person_type = null; } else {
      this.person_type = __cur_str;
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
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.vehicle_id = null; } else {
      this.vehicle_id = Long.valueOf(__cur_str);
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
    if (__cur_str.equals("null")) { this.seat_no = null; } else {
      this.seat_no = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.city = null; } else {
      this.city = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.state = null; } else {
      this.state = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.zipcode = null; } else {
      this.zipcode = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.sex = null; } else {
      this.sex = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null") || __cur_str.length() == 0) { this.age = null; } else {
      this.age = Integer.valueOf(__cur_str);
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.drivers_license_state = null; } else {
      this.drivers_license_state = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.drivers_license_class = null; } else {
      this.drivers_license_class = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.safety_equipment = null; } else {
      this.safety_equipment = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.airbag_deployed = null; } else {
      this.airbag_deployed = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.ejection = null; } else {
      this.ejection = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.injury_classification = null; } else {
      this.injury_classification = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.hospital = null; } else {
      this.hospital = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.ems_agency = null; } else {
      this.ems_agency = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.ems_run_no = null; } else {
      this.ems_run_no = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.driver_action = null; } else {
      this.driver_action = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.driver_vision = null; } else {
      this.driver_vision = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.physical_condition = null; } else {
      this.physical_condition = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.pedpedal_action = null; } else {
      this.pedpedal_action = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.pedpedal_visibility = null; } else {
      this.pedpedal_visibility = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.pedpedal_location = null; } else {
      this.pedpedal_location = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.bac_result = null; } else {
      this.bac_result = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.bac_result_value = null; } else {
      this.bac_result_value = __cur_str;
    }

    if (__it.hasNext()) {
        __cur_str = __it.next();
    } else {
        __cur_str = "null";
    }
    if (__cur_str.equals("null")) { this.cell_phone_use = null; } else {
      this.cell_phone_use = __cur_str;
    }

    } catch (RuntimeException e) {    throw new RuntimeException("Can't parse input data: '" + __cur_str + "'", e);    }  }

  public Object clone() throws CloneNotSupportedException {
    codegen_traffic_crashes_people o = (codegen_traffic_crashes_people) super.clone();
    o.crash_date = (o.crash_date != null) ? (java.sql.Timestamp) o.crash_date.clone() : null;
    return o;
  }

  public void clone0(codegen_traffic_crashes_people o) throws CloneNotSupportedException {
    o.crash_date = (o.crash_date != null) ? (java.sql.Timestamp) o.crash_date.clone() : null;
  }

  public Map<String, Object> getFieldMap() {
    Map<String, Object> __sqoop$field_map = new HashMap<String, Object>();
    __sqoop$field_map.put("person_id", this.person_id);
    __sqoop$field_map.put("person_type", this.person_type);
    __sqoop$field_map.put("crash_record_id", this.crash_record_id);
    __sqoop$field_map.put("vehicle_id", this.vehicle_id);
    __sqoop$field_map.put("crash_date", this.crash_date);
    __sqoop$field_map.put("seat_no", this.seat_no);
    __sqoop$field_map.put("city", this.city);
    __sqoop$field_map.put("state", this.state);
    __sqoop$field_map.put("zipcode", this.zipcode);
    __sqoop$field_map.put("sex", this.sex);
    __sqoop$field_map.put("age", this.age);
    __sqoop$field_map.put("drivers_license_state", this.drivers_license_state);
    __sqoop$field_map.put("drivers_license_class", this.drivers_license_class);
    __sqoop$field_map.put("safety_equipment", this.safety_equipment);
    __sqoop$field_map.put("airbag_deployed", this.airbag_deployed);
    __sqoop$field_map.put("ejection", this.ejection);
    __sqoop$field_map.put("injury_classification", this.injury_classification);
    __sqoop$field_map.put("hospital", this.hospital);
    __sqoop$field_map.put("ems_agency", this.ems_agency);
    __sqoop$field_map.put("ems_run_no", this.ems_run_no);
    __sqoop$field_map.put("driver_action", this.driver_action);
    __sqoop$field_map.put("driver_vision", this.driver_vision);
    __sqoop$field_map.put("physical_condition", this.physical_condition);
    __sqoop$field_map.put("pedpedal_action", this.pedpedal_action);
    __sqoop$field_map.put("pedpedal_visibility", this.pedpedal_visibility);
    __sqoop$field_map.put("pedpedal_location", this.pedpedal_location);
    __sqoop$field_map.put("bac_result", this.bac_result);
    __sqoop$field_map.put("bac_result_value", this.bac_result_value);
    __sqoop$field_map.put("cell_phone_use", this.cell_phone_use);
    return __sqoop$field_map;
  }

  public void getFieldMap0(Map<String, Object> __sqoop$field_map) {
    __sqoop$field_map.put("person_id", this.person_id);
    __sqoop$field_map.put("person_type", this.person_type);
    __sqoop$field_map.put("crash_record_id", this.crash_record_id);
    __sqoop$field_map.put("vehicle_id", this.vehicle_id);
    __sqoop$field_map.put("crash_date", this.crash_date);
    __sqoop$field_map.put("seat_no", this.seat_no);
    __sqoop$field_map.put("city", this.city);
    __sqoop$field_map.put("state", this.state);
    __sqoop$field_map.put("zipcode", this.zipcode);
    __sqoop$field_map.put("sex", this.sex);
    __sqoop$field_map.put("age", this.age);
    __sqoop$field_map.put("drivers_license_state", this.drivers_license_state);
    __sqoop$field_map.put("drivers_license_class", this.drivers_license_class);
    __sqoop$field_map.put("safety_equipment", this.safety_equipment);
    __sqoop$field_map.put("airbag_deployed", this.airbag_deployed);
    __sqoop$field_map.put("ejection", this.ejection);
    __sqoop$field_map.put("injury_classification", this.injury_classification);
    __sqoop$field_map.put("hospital", this.hospital);
    __sqoop$field_map.put("ems_agency", this.ems_agency);
    __sqoop$field_map.put("ems_run_no", this.ems_run_no);
    __sqoop$field_map.put("driver_action", this.driver_action);
    __sqoop$field_map.put("driver_vision", this.driver_vision);
    __sqoop$field_map.put("physical_condition", this.physical_condition);
    __sqoop$field_map.put("pedpedal_action", this.pedpedal_action);
    __sqoop$field_map.put("pedpedal_visibility", this.pedpedal_visibility);
    __sqoop$field_map.put("pedpedal_location", this.pedpedal_location);
    __sqoop$field_map.put("bac_result", this.bac_result);
    __sqoop$field_map.put("bac_result_value", this.bac_result_value);
    __sqoop$field_map.put("cell_phone_use", this.cell_phone_use);
  }

  public void setField(String __fieldName, Object __fieldVal) {
    if (!setters.containsKey(__fieldName)) {
      throw new RuntimeException("No such field:"+__fieldName);
    }
    setters.get(__fieldName).setField(__fieldVal);
  }

}

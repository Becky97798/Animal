package com.project.demo.controller;

import com.project.demo.entity.TreatmentRecord;
import com.project.demo.service.TreatmentRecordService;
import com.alibaba.fastjson.JSON;
import com.project.demo.controller.base.BaseController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.util.StringUtils;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import javax.persistence.Query;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.*;


/**
 * 救治记录：(TreatmentRecord)表控制层
 *
 */
@RestController
@RequestMapping("/treatment_record")
public class TreatmentRecordController extends BaseController<TreatmentRecord, TreatmentRecordService> {

    /**
     * 救治记录对象
     */
    @Autowired
    public TreatmentRecordController(TreatmentRecordService service) {
        setService(service);
    }



    @PostMapping("/add")
    @Transactional
    public Map<String, Object> add(HttpServletRequest request) throws IOException {
        Map<String,Object> paramMap = service.readBody(request.getReader());
        paramMap.entrySet().removeIf(entry -> {
            Object value = entry.getValue();
            return value instanceof String && ((String) value).isEmpty();
        });
        TreatmentRecord treatment_record = new TreatmentRecord();
            treatment_record.setRescue_title(paramMap.get("rescue_title")==null?null:String.valueOf(paramMap.get("rescue_title")));
                            treatment_record.setAnimal_number(paramMap.get("animal_number")==null?null:String.valueOf(paramMap.get("animal_number")));
                            treatment_record.setAnimal_age(paramMap.get("animal_age")==null?null:String.valueOf(paramMap.get("animal_age")));
                            if (paramMap.get("discovery_time" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("discovery_time" )))) {
            String timStr = String.valueOf(paramMap.get("discovery_time" ));
            treatment_record.setDiscovery_time(parseToTimestamp(timStr));
        } else {
            treatment_record.setDiscovery_time(null);
        }
                            treatment_record.setDiscovery_location(paramMap.get("discovery_location")==null?null:String.valueOf(paramMap.get("discovery_location")));
                            treatment_record.setOrdinary_user(paramMap.get("ordinary_user")==null?null:Integer.valueOf(String.valueOf(paramMap.get("ordinary_user"))));
                            treatment_record.setUser_name(paramMap.get("user_name")==null?null:String.valueOf(paramMap.get("user_name")));
                            treatment_record.setVolunteer_users(paramMap.get("volunteer_users")==null?null:Integer.valueOf(String.valueOf(paramMap.get("volunteer_users"))));
                            treatment_record.setHospitals(paramMap.get("hospitals")==null?null:String.valueOf(paramMap.get("hospitals")));
                            treatment_record.setMedical_expenses(paramMap.get("medical_expenses")==null?null:Double.valueOf(String.valueOf(paramMap.get("medical_expenses"))));
                            treatment_record.setTreatment_plan(paramMap.get("treatment_plan")==null?null:String.valueOf(paramMap.get("treatment_plan")));
                            treatment_record.setRehabilitation_progress(paramMap.get("rehabilitation_progress")==null?null:String.valueOf(paramMap.get("rehabilitation_progress")));
                            treatment_record.setHealth_status(paramMap.get("health_status")==null?null:String.valueOf(paramMap.get("health_status")));
                            treatment_record.setDiagnostic_results(paramMap.get("diagnostic_results")==null?null:String.valueOf(paramMap.get("diagnostic_results")));
                                            treatment_record.setExtra(paramMap.get("extra")==null?null:String.valueOf(paramMap.get("extra")));
        treatment_record.setSource_table(paramMap.get("source_table")==null?null:String.valueOf(paramMap.get("source_table")));
        treatment_record.setSource_id(paramMap.get("source_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_id"))));
        treatment_record.setSource_user_id(paramMap.get("source_user_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_user_id"))));
                                                                                treatment_record.setCreate_by(paramMap.get("create_by")==null?null:Integer.valueOf(String.valueOf(paramMap.get("create_by"))));
        this.addEntity(treatment_record);
        System.out.println("救治记录新增成功");
        return success(1);
    }

    @PostMapping("/set")
    @Transactional
    public Map<String, Object> set(HttpServletRequest request) throws IOException {
        Map<String,String> queryMap = service.readQuery(request);
        Map<String,String> configMap = service.readConfig(request);
        Map<String,Object> paramMap = service.readBody(request.getReader());
        paramMap.entrySet().removeIf(entry -> {
            Object value = entry.getValue();
            return value instanceof String && ((String) value).isEmpty();
        });
        TreatmentRecord treatment_record = new TreatmentRecord();
            treatment_record.setRescue_title(paramMap.get("rescue_title")==null?null:String.valueOf(paramMap.get("rescue_title")));
                    treatment_record.setAnimal_number(paramMap.get("animal_number")==null?null:String.valueOf(paramMap.get("animal_number")));
                    treatment_record.setAnimal_age(paramMap.get("animal_age")==null?null:String.valueOf(paramMap.get("animal_age")));
                    if (paramMap.get("discovery_time" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("discovery_time" )))) {
            String timStr = String.valueOf(paramMap.get("discovery_time" ));
            treatment_record.setDiscovery_time(parseToTimestamp(timStr));
        } else {
            treatment_record.setDiscovery_time(null);
        }
                    treatment_record.setDiscovery_location(paramMap.get("discovery_location")==null?null:String.valueOf(paramMap.get("discovery_location")));
                    treatment_record.setOrdinary_user(paramMap.get("ordinary_user")==null?null:Integer.valueOf(String.valueOf(paramMap.get("ordinary_user"))));
                    treatment_record.setUser_name(paramMap.get("user_name")==null?null:String.valueOf(paramMap.get("user_name")));
                    treatment_record.setVolunteer_users(paramMap.get("volunteer_users")==null?null:Integer.valueOf(String.valueOf(paramMap.get("volunteer_users"))));
                    treatment_record.setHospitals(paramMap.get("hospitals")==null?null:String.valueOf(paramMap.get("hospitals")));
                    treatment_record.setMedical_expenses(paramMap.get("medical_expenses")==null?null:Double.valueOf(String.valueOf(paramMap.get("medical_expenses"))));
                    treatment_record.setTreatment_plan(paramMap.get("treatment_plan")==null?null:String.valueOf(paramMap.get("treatment_plan")));
                    treatment_record.setRehabilitation_progress(paramMap.get("rehabilitation_progress")==null?null:String.valueOf(paramMap.get("rehabilitation_progress")));
                    treatment_record.setHealth_status(paramMap.get("health_status")==null?null:String.valueOf(paramMap.get("health_status")));
                    treatment_record.setDiagnostic_results(paramMap.get("diagnostic_results")==null?null:String.valueOf(paramMap.get("diagnostic_results")));
                                    treatment_record.setSource_table(paramMap.get("source_table")==null?null:String.valueOf(paramMap.get("source_table")));
        treatment_record.setSource_id(paramMap.get("source_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_id"))));
        treatment_record.setSource_user_id(paramMap.get("source_user_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_user_id"))));
                    this.setEntity(queryMap,configMap,treatment_record);
        System.out.println("救治记录修改成功");
        return success(1);
    }


}

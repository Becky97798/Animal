package com.project.demo.controller;

import com.project.demo.entity.ActivityRegistration;
import com.project.demo.service.ActivityRegistrationService;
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
 * 活动报名：(ActivityRegistration)表控制层
 *
 */
@RestController
@RequestMapping("/activity_registration")
public class ActivityRegistrationController extends BaseController<ActivityRegistration, ActivityRegistrationService> {

    /**
     * 活动报名对象
     */
    @Autowired
    public ActivityRegistrationController(ActivityRegistrationService service) {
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
        ActivityRegistration activity_registration = new ActivityRegistration();
            activity_registration.setActivity_name(paramMap.get("activity_name")==null?null:String.valueOf(paramMap.get("activity_name")));
                            activity_registration.setActivity_number(paramMap.get("activity_number")==null?null:String.valueOf(paramMap.get("activity_number")));
                            if (paramMap.get("activity_date" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("activity_date" )))) {
            String timStr = String.valueOf(paramMap.get("activity_date" ));
            activity_registration.setActivity_date(parseToTimestamp(timStr));
        } else {
            activity_registration.setActivity_date(null);
        }
                            activity_registration.setActivity_location(paramMap.get("activity_location")==null?null:String.valueOf(paramMap.get("activity_location")));
                            activity_registration.setOrdinary_user(paramMap.get("ordinary_user")==null?null:Integer.valueOf(String.valueOf(paramMap.get("ordinary_user"))));
                            activity_registration.setNumber_of_enrolment(paramMap.get("number_of_enrolment")==null?null:Double.valueOf(String.valueOf(paramMap.get("number_of_enrolment"))));
                            if (paramMap.get("registration_date" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("registration_date" )))) {
            String timStr = String.valueOf(paramMap.get("registration_date" ));
            activity_registration.setRegistration_date(parseToTimestamp(timStr));
        } else {
            activity_registration.setRegistration_date(null);
        }
                            activity_registration.setRegistration_remarks(paramMap.get("registration_remarks")==null?null:String.valueOf(paramMap.get("registration_remarks")));
                            activity_registration.setExtra(paramMap.get("extra")==null?null:String.valueOf(paramMap.get("extra")));
        activity_registration.setSource_table(paramMap.get("source_table")==null?null:String.valueOf(paramMap.get("source_table")));
        activity_registration.setSource_id(paramMap.get("source_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_id"))));
        activity_registration.setSource_user_id(paramMap.get("source_user_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_user_id"))));
                                                                                                activity_registration.setCreate_by(paramMap.get("create_by")==null?null:Integer.valueOf(String.valueOf(paramMap.get("create_by"))));
        this.addEntity(activity_registration);
        String sql = "SELECT MAX(activity_registration_id) AS max FROM "+"`activity_registration`";
        Integer max = service.selectBaseCount(sql);
        sql = ("SELECT count(*) as count FROM `voluntary_activities` INNER JOIN `activity_registration` ON voluntary_activities.activity_number=activity_registration.activity_number WHERE voluntary_activities.number_of_activities < activity_registration.number_of_enrolment AND activity_registration.activity_registration_id="+max).replaceAll("&#60;","<");
        Integer count = service.selectBaseCount(sql);
        if(count>0){
            sql = "delete from "+"activity_registration"+" WHERE "+"activity_registration_id"+" ="+max;
            service.deleteBaseSql(sql);
            return error(30000,"该活动人数已满~");
        }
        sql = "UPDATE `voluntary_activities` INNER JOIN `activity_registration` ON voluntary_activities.activity_number=activity_registration.activity_number SET voluntary_activities.number_of_activities= voluntary_activities.number_of_activities - activity_registration.number_of_enrolment WHERE activity_registration.activity_registration_id="+max;
        service.updateBaseSql(sql);
        System.out.println("活动报名新增成功");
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
        ActivityRegistration activity_registration = new ActivityRegistration();
            activity_registration.setActivity_name(paramMap.get("activity_name")==null?null:String.valueOf(paramMap.get("activity_name")));
                    activity_registration.setActivity_number(paramMap.get("activity_number")==null?null:String.valueOf(paramMap.get("activity_number")));
                    if (paramMap.get("activity_date" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("activity_date" )))) {
            String timStr = String.valueOf(paramMap.get("activity_date" ));
            activity_registration.setActivity_date(parseToTimestamp(timStr));
        } else {
            activity_registration.setActivity_date(null);
        }
                    activity_registration.setActivity_location(paramMap.get("activity_location")==null?null:String.valueOf(paramMap.get("activity_location")));
                    activity_registration.setOrdinary_user(paramMap.get("ordinary_user")==null?null:Integer.valueOf(String.valueOf(paramMap.get("ordinary_user"))));
                    activity_registration.setNumber_of_enrolment(paramMap.get("number_of_enrolment")==null?null:Double.valueOf(String.valueOf(paramMap.get("number_of_enrolment"))));
                    if (paramMap.get("registration_date" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("registration_date" )))) {
            String timStr = String.valueOf(paramMap.get("registration_date" ));
            activity_registration.setRegistration_date(parseToTimestamp(timStr));
        } else {
            activity_registration.setRegistration_date(null);
        }
                    activity_registration.setRegistration_remarks(paramMap.get("registration_remarks")==null?null:String.valueOf(paramMap.get("registration_remarks")));
                    activity_registration.setSource_table(paramMap.get("source_table")==null?null:String.valueOf(paramMap.get("source_table")));
        activity_registration.setSource_id(paramMap.get("source_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_id"))));
        activity_registration.setSource_user_id(paramMap.get("source_user_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_user_id"))));
                                    this.setEntity(queryMap,configMap,activity_registration);
        System.out.println("活动报名修改成功");
        return success(1);
    }


}

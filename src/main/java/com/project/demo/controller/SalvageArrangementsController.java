package com.project.demo.controller;

import com.project.demo.entity.SalvageArrangements;
import com.project.demo.service.SalvageArrangementsService;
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
 * 救助安排：(SalvageArrangements)表控制层
 *
 */
@RestController
@RequestMapping("/salvage_arrangements")
public class SalvageArrangementsController extends BaseController<SalvageArrangements, SalvageArrangementsService> {

    /**
     * 救助安排对象
     */
    @Autowired
    public SalvageArrangementsController(SalvageArrangementsService service) {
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
        SalvageArrangements salvage_arrangements = new SalvageArrangements();
            salvage_arrangements.setRescue_title(paramMap.get("rescue_title")==null?null:String.valueOf(paramMap.get("rescue_title")));
                            salvage_arrangements.setAnimal_number(paramMap.get("animal_number")==null?null:String.valueOf(paramMap.get("animal_number")));
                            salvage_arrangements.setAnimal_type(paramMap.get("animal_type")==null?null:String.valueOf(paramMap.get("animal_type")));
                            salvage_arrangements.setAnimal_age(paramMap.get("animal_age")==null?null:String.valueOf(paramMap.get("animal_age")));
                            salvage_arrangements.setAnimal_gender(paramMap.get("animal_gender")==null?null:String.valueOf(paramMap.get("animal_gender")));
                            salvage_arrangements.setHealth_status(paramMap.get("health_status")==null?null:String.valueOf(paramMap.get("health_status")));
                            salvage_arrangements.setWhether_relatives(paramMap.get("whether_relatives")==null?null:String.valueOf(paramMap.get("whether_relatives")));
                            if (paramMap.get("discovery_time" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("discovery_time" )))) {
            String timStr = String.valueOf(paramMap.get("discovery_time" ));
            salvage_arrangements.setDiscovery_time(parseToTimestamp(timStr));
        } else {
            salvage_arrangements.setDiscovery_time(null);
        }
                            salvage_arrangements.setDiscovery_location(paramMap.get("discovery_location")==null?null:String.valueOf(paramMap.get("discovery_location")));
                            salvage_arrangements.setOrdinary_user(paramMap.get("ordinary_user")==null?null:Integer.valueOf(String.valueOf(paramMap.get("ordinary_user"))));
                            salvage_arrangements.setUser_name(paramMap.get("user_name")==null?null:String.valueOf(paramMap.get("user_name")));
                            salvage_arrangements.setUser_phone(paramMap.get("user_phone")==null?null:String.valueOf(paramMap.get("user_phone")));
                            salvage_arrangements.setVolunteer_users(paramMap.get("volunteer_users")==null?null:Integer.valueOf(String.valueOf(paramMap.get("volunteer_users"))));
                            salvage_arrangements.setTask_status(paramMap.get("task_status")==null?null:String.valueOf(paramMap.get("task_status")));
                            salvage_arrangements.setMission_profile(paramMap.get("mission_profile")==null?null:String.valueOf(paramMap.get("mission_profile")));
                            salvage_arrangements.setTask_status_limit_times(paramMap.get("task_status_limit_times")==null?null:String.valueOf(paramMap.get("task_status_limit_times")));
                                        salvage_arrangements.setExtra(paramMap.get("extra")==null?null:String.valueOf(paramMap.get("extra")));
        salvage_arrangements.setSource_table(paramMap.get("source_table")==null?null:String.valueOf(paramMap.get("source_table")));
        salvage_arrangements.setSource_id(paramMap.get("source_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_id"))));
        salvage_arrangements.setSource_user_id(paramMap.get("source_user_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_user_id"))));
                                                                        salvage_arrangements.setCreate_by(paramMap.get("create_by")==null?null:Integer.valueOf(String.valueOf(paramMap.get("create_by"))));
        this.addEntity(salvage_arrangements);
        System.out.println("救助安排新增成功");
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
        SalvageArrangements salvage_arrangements = new SalvageArrangements();
            salvage_arrangements.setRescue_title(paramMap.get("rescue_title")==null?null:String.valueOf(paramMap.get("rescue_title")));
                    salvage_arrangements.setAnimal_number(paramMap.get("animal_number")==null?null:String.valueOf(paramMap.get("animal_number")));
                    salvage_arrangements.setAnimal_type(paramMap.get("animal_type")==null?null:String.valueOf(paramMap.get("animal_type")));
                    salvage_arrangements.setAnimal_age(paramMap.get("animal_age")==null?null:String.valueOf(paramMap.get("animal_age")));
                    salvage_arrangements.setAnimal_gender(paramMap.get("animal_gender")==null?null:String.valueOf(paramMap.get("animal_gender")));
                    salvage_arrangements.setHealth_status(paramMap.get("health_status")==null?null:String.valueOf(paramMap.get("health_status")));
                    salvage_arrangements.setWhether_relatives(paramMap.get("whether_relatives")==null?null:String.valueOf(paramMap.get("whether_relatives")));
                    if (paramMap.get("discovery_time" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("discovery_time" )))) {
            String timStr = String.valueOf(paramMap.get("discovery_time" ));
            salvage_arrangements.setDiscovery_time(parseToTimestamp(timStr));
        } else {
            salvage_arrangements.setDiscovery_time(null);
        }
                    salvage_arrangements.setDiscovery_location(paramMap.get("discovery_location")==null?null:String.valueOf(paramMap.get("discovery_location")));
                    salvage_arrangements.setOrdinary_user(paramMap.get("ordinary_user")==null?null:Integer.valueOf(String.valueOf(paramMap.get("ordinary_user"))));
                    salvage_arrangements.setUser_name(paramMap.get("user_name")==null?null:String.valueOf(paramMap.get("user_name")));
                    salvage_arrangements.setUser_phone(paramMap.get("user_phone")==null?null:String.valueOf(paramMap.get("user_phone")));
                    salvage_arrangements.setVolunteer_users(paramMap.get("volunteer_users")==null?null:Integer.valueOf(String.valueOf(paramMap.get("volunteer_users"))));
                    salvage_arrangements.setTask_status(paramMap.get("task_status")==null?null:String.valueOf(paramMap.get("task_status")));
                    salvage_arrangements.setMission_profile(paramMap.get("mission_profile")==null?null:String.valueOf(paramMap.get("mission_profile")));
                    salvage_arrangements.setTask_status_limit_times(paramMap.get("task_status_limit_times")==null?null:String.valueOf(paramMap.get("task_status_limit_times")));
                                        salvage_arrangements.setSource_table(paramMap.get("source_table")==null?null:String.valueOf(paramMap.get("source_table")));
        salvage_arrangements.setSource_id(paramMap.get("source_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_id"))));
        salvage_arrangements.setSource_user_id(paramMap.get("source_user_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_user_id"))));
            this.setEntity(queryMap,configMap,salvage_arrangements);
        System.out.println("救助安排修改成功");
        return success(1);
    }


}

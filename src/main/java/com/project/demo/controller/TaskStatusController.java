package com.project.demo.controller;

import com.project.demo.entity.TaskStatus;
import com.project.demo.service.TaskStatusService;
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
 * 任务状态：(TaskStatus)表控制层
 *
 */
@RestController
@RequestMapping("/task_status")
public class TaskStatusController extends BaseController<TaskStatus, TaskStatusService> {

    /**
     * 任务状态对象
     */
    @Autowired
    public TaskStatusController(TaskStatusService service) {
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
        TaskStatus task_status = new TaskStatus();
            task_status.setRescue_title(paramMap.get("rescue_title")==null?null:String.valueOf(paramMap.get("rescue_title")));
                            task_status.setAnimal_number(paramMap.get("animal_number")==null?null:String.valueOf(paramMap.get("animal_number")));
                            task_status.setAnimal_type(paramMap.get("animal_type")==null?null:String.valueOf(paramMap.get("animal_type")));
                            task_status.setAnimal_age(paramMap.get("animal_age")==null?null:String.valueOf(paramMap.get("animal_age")));
                            task_status.setAnimal_gender(paramMap.get("animal_gender")==null?null:String.valueOf(paramMap.get("animal_gender")));
                            task_status.setHealth_status(paramMap.get("health_status")==null?null:String.valueOf(paramMap.get("health_status")));
                            task_status.setWhether_relatives(paramMap.get("whether_relatives")==null?null:String.valueOf(paramMap.get("whether_relatives")));
                            if (paramMap.get("discovery_time" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("discovery_time" )))) {
            String timStr = String.valueOf(paramMap.get("discovery_time" ));
            task_status.setDiscovery_time(parseToTimestamp(timStr));
        } else {
            task_status.setDiscovery_time(null);
        }
                            task_status.setDiscovery_location(paramMap.get("discovery_location")==null?null:String.valueOf(paramMap.get("discovery_location")));
                            task_status.setOrdinary_user(paramMap.get("ordinary_user")==null?null:Integer.valueOf(String.valueOf(paramMap.get("ordinary_user"))));
                            task_status.setUser_name(paramMap.get("user_name")==null?null:String.valueOf(paramMap.get("user_name")));
                            task_status.setUser_phone(paramMap.get("user_phone")==null?null:String.valueOf(paramMap.get("user_phone")));
                            task_status.setVolunteer_users(paramMap.get("volunteer_users")==null?null:Integer.valueOf(String.valueOf(paramMap.get("volunteer_users"))));
                            if (paramMap.get("completion_date" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("completion_date" )))) {
            String timStr = String.valueOf(paramMap.get("completion_date" ));
            task_status.setCompletion_date(parseToTimestamp(timStr));
        } else {
            task_status.setCompletion_date(null);
        }
                            task_status.setNumber_of_rescues(paramMap.get("number_of_rescues")==null?null:Double.valueOf(String.valueOf(paramMap.get("number_of_rescues"))));
                            task_status.setTask_status(paramMap.get("task_status")==null?null:String.valueOf(paramMap.get("task_status")));
                            task_status.setService_duration(paramMap.get("service_duration")==null?null:String.valueOf(paramMap.get("service_duration")));
                            task_status.setService_records(paramMap.get("service_records")==null?null:String.valueOf(paramMap.get("service_records")));
                            task_status.setAnimal_archives_limit_times(paramMap.get("animal_archives_limit_times")==null?null:String.valueOf(paramMap.get("animal_archives_limit_times")));
            task_status.setTreatment_record_limit_times(paramMap.get("treatment_record_limit_times")==null?null:String.valueOf(paramMap.get("treatment_record_limit_times")));
                    task_status.setExtra(paramMap.get("extra")==null?null:String.valueOf(paramMap.get("extra")));
        task_status.setSource_table(paramMap.get("source_table")==null?null:String.valueOf(paramMap.get("source_table")));
        task_status.setSource_id(paramMap.get("source_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_id"))));
        task_status.setSource_user_id(paramMap.get("source_user_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_user_id"))));
                                                                                            task_status.setCreate_by(paramMap.get("create_by")==null?null:Integer.valueOf(String.valueOf(paramMap.get("create_by"))));
        this.addEntity(task_status);
        System.out.println("任务状态新增成功");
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
        TaskStatus task_status = new TaskStatus();
            task_status.setRescue_title(paramMap.get("rescue_title")==null?null:String.valueOf(paramMap.get("rescue_title")));
                    task_status.setAnimal_number(paramMap.get("animal_number")==null?null:String.valueOf(paramMap.get("animal_number")));
                    task_status.setAnimal_type(paramMap.get("animal_type")==null?null:String.valueOf(paramMap.get("animal_type")));
                    task_status.setAnimal_age(paramMap.get("animal_age")==null?null:String.valueOf(paramMap.get("animal_age")));
                    task_status.setAnimal_gender(paramMap.get("animal_gender")==null?null:String.valueOf(paramMap.get("animal_gender")));
                    task_status.setHealth_status(paramMap.get("health_status")==null?null:String.valueOf(paramMap.get("health_status")));
                    task_status.setWhether_relatives(paramMap.get("whether_relatives")==null?null:String.valueOf(paramMap.get("whether_relatives")));
                    if (paramMap.get("discovery_time" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("discovery_time" )))) {
            String timStr = String.valueOf(paramMap.get("discovery_time" ));
            task_status.setDiscovery_time(parseToTimestamp(timStr));
        } else {
            task_status.setDiscovery_time(null);
        }
                    task_status.setDiscovery_location(paramMap.get("discovery_location")==null?null:String.valueOf(paramMap.get("discovery_location")));
                    task_status.setOrdinary_user(paramMap.get("ordinary_user")==null?null:Integer.valueOf(String.valueOf(paramMap.get("ordinary_user"))));
                    task_status.setUser_name(paramMap.get("user_name")==null?null:String.valueOf(paramMap.get("user_name")));
                    task_status.setUser_phone(paramMap.get("user_phone")==null?null:String.valueOf(paramMap.get("user_phone")));
                    task_status.setVolunteer_users(paramMap.get("volunteer_users")==null?null:Integer.valueOf(String.valueOf(paramMap.get("volunteer_users"))));
                    if (paramMap.get("completion_date" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("completion_date" )))) {
            String timStr = String.valueOf(paramMap.get("completion_date" ));
            task_status.setCompletion_date(parseToTimestamp(timStr));
        } else {
            task_status.setCompletion_date(null);
        }
                    task_status.setNumber_of_rescues(paramMap.get("number_of_rescues")==null?null:Double.valueOf(String.valueOf(paramMap.get("number_of_rescues"))));
                    task_status.setTask_status(paramMap.get("task_status")==null?null:String.valueOf(paramMap.get("task_status")));
                    task_status.setService_duration(paramMap.get("service_duration")==null?null:String.valueOf(paramMap.get("service_duration")));
                    task_status.setService_records(paramMap.get("service_records")==null?null:String.valueOf(paramMap.get("service_records")));
                    task_status.setAnimal_archives_limit_times(paramMap.get("animal_archives_limit_times")==null?null:String.valueOf(paramMap.get("animal_archives_limit_times")));
            task_status.setTreatment_record_limit_times(paramMap.get("treatment_record_limit_times")==null?null:String.valueOf(paramMap.get("treatment_record_limit_times")));
                    task_status.setSource_table(paramMap.get("source_table")==null?null:String.valueOf(paramMap.get("source_table")));
        task_status.setSource_id(paramMap.get("source_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_id"))));
        task_status.setSource_user_id(paramMap.get("source_user_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_user_id"))));
                                this.setEntity(queryMap,configMap,task_status);
        System.out.println("任务状态修改成功");
        return success(1);
    }


}

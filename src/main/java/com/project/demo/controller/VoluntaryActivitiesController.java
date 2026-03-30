package com.project.demo.controller;

import com.project.demo.entity.VoluntaryActivities;
import com.project.demo.service.VoluntaryActivitiesService;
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
 * 志愿活动：(VoluntaryActivities)表控制层
 *
 */
@RestController
@RequestMapping("/voluntary_activities")
public class VoluntaryActivitiesController extends BaseController<VoluntaryActivities, VoluntaryActivitiesService> {

    /**
     * 志愿活动对象
     */
    @Autowired
    public VoluntaryActivitiesController(VoluntaryActivitiesService service) {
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
        VoluntaryActivities voluntary_activities = new VoluntaryActivities();
            voluntary_activities.setActivity_name(paramMap.get("activity_name")==null?null:String.valueOf(paramMap.get("activity_name")));
                            voluntary_activities.setActivity_number(paramMap.get("activity_number")==null?null:String.valueOf(paramMap.get("activity_number")));
                            if (paramMap.get("activity_date" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("activity_date" )))) {
            String timStr = String.valueOf(paramMap.get("activity_date" ));
            voluntary_activities.setActivity_date(parseToTimestamp(timStr));
        } else {
            voluntary_activities.setActivity_date(null);
        }
                            voluntary_activities.setActivity_location(paramMap.get("activity_location")==null?null:String.valueOf(paramMap.get("activity_location")));
                            voluntary_activities.setNumber_of_activities(paramMap.get("number_of_activities")==null?null:Double.valueOf(String.valueOf(paramMap.get("number_of_activities"))));
                            voluntary_activities.setCover_image(paramMap.get("cover_image")==null?null:String.valueOf(paramMap.get("cover_image")));
                            voluntary_activities.setActivity_profile(paramMap.get("activity_profile")==null?null:String.valueOf(paramMap.get("activity_profile")));
                        voluntary_activities.setPraise_len(paramMap.get("praise_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("praise_len"))));
        voluntary_activities.setCollect_len(paramMap.get("collect_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("collect_len"))));
        voluntary_activities.setComment_len(paramMap.get("comment_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("comment_len"))));
            voluntary_activities.setActivity_registration_limit_times(paramMap.get("activity_registration_limit_times")==null?null:String.valueOf(paramMap.get("activity_registration_limit_times")));
                                                                                                    voluntary_activities.setCreate_by(paramMap.get("create_by")==null?null:Integer.valueOf(String.valueOf(paramMap.get("create_by"))));
        this.addEntity(voluntary_activities);
        System.out.println("志愿活动新增成功");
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
        VoluntaryActivities voluntary_activities = new VoluntaryActivities();
            voluntary_activities.setActivity_name(paramMap.get("activity_name")==null?null:String.valueOf(paramMap.get("activity_name")));
                    voluntary_activities.setActivity_number(paramMap.get("activity_number")==null?null:String.valueOf(paramMap.get("activity_number")));
                    if (paramMap.get("activity_date" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("activity_date" )))) {
            String timStr = String.valueOf(paramMap.get("activity_date" ));
            voluntary_activities.setActivity_date(parseToTimestamp(timStr));
        } else {
            voluntary_activities.setActivity_date(null);
        }
                    voluntary_activities.setActivity_location(paramMap.get("activity_location")==null?null:String.valueOf(paramMap.get("activity_location")));
                    voluntary_activities.setNumber_of_activities(paramMap.get("number_of_activities")==null?null:Double.valueOf(String.valueOf(paramMap.get("number_of_activities"))));
                    voluntary_activities.setCover_image(paramMap.get("cover_image")==null?null:String.valueOf(paramMap.get("cover_image")));
                    voluntary_activities.setActivity_profile(paramMap.get("activity_profile")==null?null:String.valueOf(paramMap.get("activity_profile")));
                voluntary_activities.setPraise_len(paramMap.get("praise_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("praise_len"))));
        voluntary_activities.setCollect_len(paramMap.get("collect_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("collect_len"))));
        voluntary_activities.setComment_len(paramMap.get("comment_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("comment_len"))));
            voluntary_activities.setActivity_registration_limit_times(paramMap.get("activity_registration_limit_times")==null?null:String.valueOf(paramMap.get("activity_registration_limit_times")));
                                        this.setEntity(queryMap,configMap,voluntary_activities);
        System.out.println("志愿活动修改成功");
        return success(1);
    }


}

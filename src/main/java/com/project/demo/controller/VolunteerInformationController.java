package com.project.demo.controller;

import com.project.demo.entity.VolunteerInformation;
import com.project.demo.service.VolunteerInformationService;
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
 * 志愿者信息：(VolunteerInformation)表控制层
 *
 */
@RestController
@RequestMapping("/volunteer_information")
public class VolunteerInformationController extends BaseController<VolunteerInformation, VolunteerInformationService> {

    /**
     * 志愿者信息对象
     */
    @Autowired
    public VolunteerInformationController(VolunteerInformationService service) {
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
        VolunteerInformation volunteer_information = new VolunteerInformation();
            volunteer_information.setMessage_title(paramMap.get("message_title")==null?null:String.valueOf(paramMap.get("message_title")));
                            volunteer_information.setVolunteer_users(paramMap.get("volunteer_users")==null?null:Integer.valueOf(String.valueOf(paramMap.get("volunteer_users"))));
                            volunteer_information.setVolunteer_name(paramMap.get("volunteer_name")==null?null:String.valueOf(paramMap.get("volunteer_name")));
                            volunteer_information.setVolunteer_specialty(paramMap.get("volunteer_specialty")==null?null:String.valueOf(paramMap.get("volunteer_specialty")));
                            volunteer_information.setVolunteer_phone(paramMap.get("volunteer_phone")==null?null:String.valueOf(paramMap.get("volunteer_phone")));
                            volunteer_information.setVoluntary_gender(paramMap.get("voluntary_gender")==null?null:String.valueOf(paramMap.get("voluntary_gender")));
                            volunteer_information.setSkill_label(paramMap.get("skill_label")==null?null:String.valueOf(paramMap.get("skill_label")));
                            volunteer_information.setRescue_cases(paramMap.get("rescue_cases")==null?null:String.valueOf(paramMap.get("rescue_cases")));
                            volunteer_information.setNumber_of_rescues(paramMap.get("number_of_rescues")==null?null:Double.valueOf(String.valueOf(paramMap.get("number_of_rescues"))));
                            volunteer_information.setService_duration(paramMap.get("service_duration")==null?null:Double.valueOf(String.valueOf(paramMap.get("service_duration"))));
                            volunteer_information.setRescue_completion_rate(paramMap.get("rescue_completion_rate")==null?null:Double.valueOf(String.valueOf(paramMap.get("rescue_completion_rate"))));
                            volunteer_information.setCover_image(paramMap.get("cover_image")==null?null:String.valueOf(paramMap.get("cover_image")));
                            volunteer_information.setSpecificss_introduction(paramMap.get("specificss_introduction")==null?null:String.valueOf(paramMap.get("specificss_introduction")));
                        volunteer_information.setPraise_len(paramMap.get("praise_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("praise_len"))));
        volunteer_information.setCollect_len(paramMap.get("collect_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("collect_len"))));
        volunteer_information.setComment_len(paramMap.get("comment_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("comment_len"))));
                                                                                                volunteer_information.setCreate_by(paramMap.get("create_by")==null?null:Integer.valueOf(String.valueOf(paramMap.get("create_by"))));
        this.addEntity(volunteer_information);
        System.out.println("志愿者信息新增成功");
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
        VolunteerInformation volunteer_information = new VolunteerInformation();
            volunteer_information.setMessage_title(paramMap.get("message_title")==null?null:String.valueOf(paramMap.get("message_title")));
                    volunteer_information.setVolunteer_users(paramMap.get("volunteer_users")==null?null:Integer.valueOf(String.valueOf(paramMap.get("volunteer_users"))));
                    volunteer_information.setVolunteer_name(paramMap.get("volunteer_name")==null?null:String.valueOf(paramMap.get("volunteer_name")));
                    volunteer_information.setVolunteer_specialty(paramMap.get("volunteer_specialty")==null?null:String.valueOf(paramMap.get("volunteer_specialty")));
                    volunteer_information.setVolunteer_phone(paramMap.get("volunteer_phone")==null?null:String.valueOf(paramMap.get("volunteer_phone")));
                    volunteer_information.setVoluntary_gender(paramMap.get("voluntary_gender")==null?null:String.valueOf(paramMap.get("voluntary_gender")));
                    volunteer_information.setSkill_label(paramMap.get("skill_label")==null?null:String.valueOf(paramMap.get("skill_label")));
                    volunteer_information.setRescue_cases(paramMap.get("rescue_cases")==null?null:String.valueOf(paramMap.get("rescue_cases")));
                    volunteer_information.setNumber_of_rescues(paramMap.get("number_of_rescues")==null?null:Double.valueOf(String.valueOf(paramMap.get("number_of_rescues"))));
                    volunteer_information.setService_duration(paramMap.get("service_duration")==null?null:Double.valueOf(String.valueOf(paramMap.get("service_duration"))));
                    volunteer_information.setRescue_completion_rate(paramMap.get("rescue_completion_rate")==null?null:Double.valueOf(String.valueOf(paramMap.get("rescue_completion_rate"))));
                    volunteer_information.setCover_image(paramMap.get("cover_image")==null?null:String.valueOf(paramMap.get("cover_image")));
                    volunteer_information.setSpecificss_introduction(paramMap.get("specificss_introduction")==null?null:String.valueOf(paramMap.get("specificss_introduction")));
                volunteer_information.setPraise_len(paramMap.get("praise_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("praise_len"))));
        volunteer_information.setCollect_len(paramMap.get("collect_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("collect_len"))));
        volunteer_information.setComment_len(paramMap.get("comment_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("comment_len"))));
                                    this.setEntity(queryMap,configMap,volunteer_information);
        System.out.println("志愿者信息修改成功");
        return success(1);
    }


}

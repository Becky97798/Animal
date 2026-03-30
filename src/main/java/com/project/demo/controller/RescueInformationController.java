package com.project.demo.controller;

import com.project.demo.entity.RescueInformation;
import com.project.demo.service.RescueInformationService;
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
 * 救助信息：(RescueInformation)表控制层
 *
 */
@RestController
@RequestMapping("/rescue_information")
public class RescueInformationController extends BaseController<RescueInformation, RescueInformationService> {

    /**
     * 救助信息对象
     */
    @Autowired
    public RescueInformationController(RescueInformationService service) {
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
        RescueInformation rescue_information = new RescueInformation();
            rescue_information.setRescue_title(paramMap.get("rescue_title")==null?null:String.valueOf(paramMap.get("rescue_title")));
                            rescue_information.setAnimal_number(paramMap.get("animal_number")==null?null:String.valueOf(paramMap.get("animal_number")));
                            rescue_information.setAnimal_type(paramMap.get("animal_type")==null?null:String.valueOf(paramMap.get("animal_type")));
                            rescue_information.setAnimal_age(paramMap.get("animal_age")==null?null:String.valueOf(paramMap.get("animal_age")));
                            rescue_information.setAnimal_gender(paramMap.get("animal_gender")==null?null:String.valueOf(paramMap.get("animal_gender")));
                            rescue_information.setHealth_status(paramMap.get("health_status")==null?null:String.valueOf(paramMap.get("health_status")));
                            rescue_information.setWhether_relatives(paramMap.get("whether_relatives")==null?null:String.valueOf(paramMap.get("whether_relatives")));
                            rescue_information.setAnimal_photos(paramMap.get("animal_photos")==null?null:String.valueOf(paramMap.get("animal_photos")));
                            if (paramMap.get("discovery_time" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("discovery_time" )))) {
            String timStr = String.valueOf(paramMap.get("discovery_time" ));
            rescue_information.setDiscovery_time(parseToTimestamp(timStr));
        } else {
            rescue_information.setDiscovery_time(null);
        }
                            rescue_information.setDiscovery_location(paramMap.get("discovery_location")==null?null:String.valueOf(paramMap.get("discovery_location")));
                            rescue_information.setOrdinary_user(paramMap.get("ordinary_user")==null?null:Integer.valueOf(String.valueOf(paramMap.get("ordinary_user"))));
                            rescue_information.setUser_name(paramMap.get("user_name")==null?null:String.valueOf(paramMap.get("user_name")));
                            rescue_information.setUser_phone(paramMap.get("user_phone")==null?null:String.valueOf(paramMap.get("user_phone")));
                            rescue_information.setSpecificss_introduction(paramMap.get("specificss_introduction")==null?null:String.valueOf(paramMap.get("specificss_introduction")));
                        rescue_information.setExamine_state(paramMap.get("examine_state")==null?null:String.valueOf(paramMap.get("examine_state")));
        rescue_information.setExamine_reply(paramMap.get("examine_reply")==null?null:String.valueOf(paramMap.get("examine_reply")));
        rescue_information.setMark_address(paramMap.get("mark_address")==null?null:String.valueOf(paramMap.get("mark_address")));
        rescue_information.setMark_lng(paramMap.get("mark_lng")==null?null:String.valueOf(paramMap.get("mark_lng")));
        rescue_information.setMark_lat(paramMap.get("mark_lat")==null?null:String.valueOf(paramMap.get("mark_lat")));
            rescue_information.setSalvage_arrangements_limit_times(paramMap.get("salvage_arrangements_limit_times")==null?null:String.valueOf(paramMap.get("salvage_arrangements_limit_times")));
                                                                                                    rescue_information.setCreate_by(paramMap.get("create_by")==null?null:Integer.valueOf(String.valueOf(paramMap.get("create_by"))));
        this.addEntity(rescue_information);
        System.out.println("救助信息新增成功");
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
        RescueInformation rescue_information = new RescueInformation();
            rescue_information.setRescue_title(paramMap.get("rescue_title")==null?null:String.valueOf(paramMap.get("rescue_title")));
                    rescue_information.setAnimal_number(paramMap.get("animal_number")==null?null:String.valueOf(paramMap.get("animal_number")));
                    rescue_information.setAnimal_type(paramMap.get("animal_type")==null?null:String.valueOf(paramMap.get("animal_type")));
                    rescue_information.setAnimal_age(paramMap.get("animal_age")==null?null:String.valueOf(paramMap.get("animal_age")));
                    rescue_information.setAnimal_gender(paramMap.get("animal_gender")==null?null:String.valueOf(paramMap.get("animal_gender")));
                    rescue_information.setHealth_status(paramMap.get("health_status")==null?null:String.valueOf(paramMap.get("health_status")));
                    rescue_information.setWhether_relatives(paramMap.get("whether_relatives")==null?null:String.valueOf(paramMap.get("whether_relatives")));
                    rescue_information.setAnimal_photos(paramMap.get("animal_photos")==null?null:String.valueOf(paramMap.get("animal_photos")));
                    if (paramMap.get("discovery_time" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("discovery_time" )))) {
            String timStr = String.valueOf(paramMap.get("discovery_time" ));
            rescue_information.setDiscovery_time(parseToTimestamp(timStr));
        } else {
            rescue_information.setDiscovery_time(null);
        }
                    rescue_information.setDiscovery_location(paramMap.get("discovery_location")==null?null:String.valueOf(paramMap.get("discovery_location")));
                    rescue_information.setOrdinary_user(paramMap.get("ordinary_user")==null?null:Integer.valueOf(String.valueOf(paramMap.get("ordinary_user"))));
                    rescue_information.setUser_name(paramMap.get("user_name")==null?null:String.valueOf(paramMap.get("user_name")));
                    rescue_information.setUser_phone(paramMap.get("user_phone")==null?null:String.valueOf(paramMap.get("user_phone")));
                    rescue_information.setSpecificss_introduction(paramMap.get("specificss_introduction")==null?null:String.valueOf(paramMap.get("specificss_introduction")));
                rescue_information.setExamine_state(paramMap.get("examine_state")==null?null:String.valueOf(paramMap.get("examine_state")));
        rescue_information.setExamine_reply(paramMap.get("examine_reply")==null?null:String.valueOf(paramMap.get("examine_reply")));
        rescue_information.setMark_address(paramMap.get("mark_address")==null?null:String.valueOf(paramMap.get("mark_address")));
        rescue_information.setMark_lng(paramMap.get("mark_lng")==null?null:String.valueOf(paramMap.get("mark_lng")));
        rescue_information.setMark_lat(paramMap.get("mark_lat")==null?null:String.valueOf(paramMap.get("mark_lat")));
            rescue_information.setSalvage_arrangements_limit_times(paramMap.get("salvage_arrangements_limit_times")==null?null:String.valueOf(paramMap.get("salvage_arrangements_limit_times")));
                                        this.setEntity(queryMap,configMap,rescue_information);
        System.out.println("救助信息修改成功");
        return success(1);
    }


    /**
     * 修改审核状态
     *
     * @param id          要修改的记录ID
     * @param newState    新的审核状态
     * @return 提示信息：审核成功/失败
     */
    @Transactional
    @GetMapping("/update_examine_state")
    public String updateExamineState(Long id, String newState) throws IOException {
        // 检查传入的状态是否合法
        if (!newState.equals("未审核") && !newState.equals("已通过") && !newState.equals("未通过")) {
            return "非法的审核状态";
        }

        Map<String,String> queryMap = new HashMap<>();
        queryMap.put("id",String.valueOf(id));
        // 根据ID查找记录
        RescueInformation rescue_information = service.findOne(queryMap);

        if (rescue_information!=null) {
            // 更新审核状态
            rescue_information.setExamine_state(newState);
            this.setEntity(queryMap,new HashMap<>(),rescue_information);

            return "审核成功";
        } else {
            return "审核失败：记录不存在";
        }
    }
}

package com.project.demo.controller;

import com.project.demo.entity.AnimalArchives;
import com.project.demo.service.AnimalArchivesService;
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
 * 动物档案：(AnimalArchives)表控制层
 *
 */
@RestController
@RequestMapping("/animal_archives")
public class AnimalArchivesController extends BaseController<AnimalArchives, AnimalArchivesService> {

    /**
     * 动物档案对象
     */
    @Autowired
    public AnimalArchivesController(AnimalArchivesService service) {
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
        AnimalArchives animal_archives = new AnimalArchives();
            animal_archives.setAnimal_number(paramMap.get("animal_number")==null?null:String.valueOf(paramMap.get("animal_number")));
                            animal_archives.setAnimal_type(paramMap.get("animal_type")==null?null:String.valueOf(paramMap.get("animal_type")));
                            animal_archives.setAnimal_age(paramMap.get("animal_age")==null?null:String.valueOf(paramMap.get("animal_age")));
                            animal_archives.setAnimal_gender(paramMap.get("animal_gender")==null?null:String.valueOf(paramMap.get("animal_gender")));
                            animal_archives.setHealth_status(paramMap.get("health_status")==null?null:String.valueOf(paramMap.get("health_status")));
                            if (paramMap.get("discovery_time" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("discovery_time" )))) {
            String timStr = String.valueOf(paramMap.get("discovery_time" ));
            animal_archives.setDiscovery_time(parseToTimestamp(timStr));
        } else {
            animal_archives.setDiscovery_time(null);
        }
                            animal_archives.setDiscovery_location(paramMap.get("discovery_location")==null?null:String.valueOf(paramMap.get("discovery_location")));
                            animal_archives.setVolunteer_users(paramMap.get("volunteer_users")==null?null:Integer.valueOf(String.valueOf(paramMap.get("volunteer_users"))));
                            if (paramMap.get("completion_date" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("completion_date" )))) {
            String timStr = String.valueOf(paramMap.get("completion_date" ));
            animal_archives.setCompletion_date(parseToTimestamp(timStr));
        } else {
            animal_archives.setCompletion_date(null);
        }
                            animal_archives.setAnimal_state(paramMap.get("animal_state")==null?null:String.valueOf(paramMap.get("animal_state")));
                            animal_archives.setPet_photo(paramMap.get("pet_photo")==null?null:String.valueOf(paramMap.get("pet_photo")));
                            animal_archives.setSpecificss_introduction(paramMap.get("specificss_introduction")==null?null:String.valueOf(paramMap.get("specificss_introduction")));
                                        animal_archives.setExtra(paramMap.get("extra")==null?null:String.valueOf(paramMap.get("extra")));
        animal_archives.setSource_table(paramMap.get("source_table")==null?null:String.valueOf(paramMap.get("source_table")));
        animal_archives.setSource_id(paramMap.get("source_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_id"))));
        animal_archives.setSource_user_id(paramMap.get("source_user_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_user_id"))));
                                                                                    animal_archives.setCreate_by(paramMap.get("create_by")==null?null:Integer.valueOf(String.valueOf(paramMap.get("create_by"))));
        this.addEntity(animal_archives);
        System.out.println("动物档案新增成功");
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
        AnimalArchives animal_archives = new AnimalArchives();
            animal_archives.setAnimal_number(paramMap.get("animal_number")==null?null:String.valueOf(paramMap.get("animal_number")));
                    animal_archives.setAnimal_type(paramMap.get("animal_type")==null?null:String.valueOf(paramMap.get("animal_type")));
                    animal_archives.setAnimal_age(paramMap.get("animal_age")==null?null:String.valueOf(paramMap.get("animal_age")));
                    animal_archives.setAnimal_gender(paramMap.get("animal_gender")==null?null:String.valueOf(paramMap.get("animal_gender")));
                    animal_archives.setHealth_status(paramMap.get("health_status")==null?null:String.valueOf(paramMap.get("health_status")));
                    if (paramMap.get("discovery_time" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("discovery_time" )))) {
            String timStr = String.valueOf(paramMap.get("discovery_time" ));
            animal_archives.setDiscovery_time(parseToTimestamp(timStr));
        } else {
            animal_archives.setDiscovery_time(null);
        }
                    animal_archives.setDiscovery_location(paramMap.get("discovery_location")==null?null:String.valueOf(paramMap.get("discovery_location")));
                    animal_archives.setVolunteer_users(paramMap.get("volunteer_users")==null?null:Integer.valueOf(String.valueOf(paramMap.get("volunteer_users"))));
                    if (paramMap.get("completion_date" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("completion_date" )))) {
            String timStr = String.valueOf(paramMap.get("completion_date" ));
            animal_archives.setCompletion_date(parseToTimestamp(timStr));
        } else {
            animal_archives.setCompletion_date(null);
        }
                    animal_archives.setAnimal_state(paramMap.get("animal_state")==null?null:String.valueOf(paramMap.get("animal_state")));
                    animal_archives.setPet_photo(paramMap.get("pet_photo")==null?null:String.valueOf(paramMap.get("pet_photo")));
                    animal_archives.setSpecificss_introduction(paramMap.get("specificss_introduction")==null?null:String.valueOf(paramMap.get("specificss_introduction")));
                                animal_archives.setSource_table(paramMap.get("source_table")==null?null:String.valueOf(paramMap.get("source_table")));
        animal_archives.setSource_id(paramMap.get("source_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_id"))));
        animal_archives.setSource_user_id(paramMap.get("source_user_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_user_id"))));
                        this.setEntity(queryMap,configMap,animal_archives);
        System.out.println("动物档案修改成功");
        return success(1);
    }


}

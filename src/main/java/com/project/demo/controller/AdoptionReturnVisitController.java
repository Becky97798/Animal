package com.project.demo.controller;

import com.project.demo.entity.AdoptionReturnVisit;
import com.project.demo.service.AdoptionReturnVisitService;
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
 * 领养回访：(AdoptionReturnVisit)表控制层
 *
 */
@RestController
@RequestMapping("/adoption_return_visit")
public class AdoptionReturnVisitController extends BaseController<AdoptionReturnVisit, AdoptionReturnVisitService> {

    /**
     * 领养回访对象
     */
    @Autowired
    public AdoptionReturnVisitController(AdoptionReturnVisitService service) {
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
        AdoptionReturnVisit adoption_return_visit = new AdoptionReturnVisit();
            adoption_return_visit.setAnimal_name(paramMap.get("animal_name")==null?null:String.valueOf(paramMap.get("animal_name")));
                            adoption_return_visit.setOrdinary_user(paramMap.get("ordinary_user")==null?null:Integer.valueOf(String.valueOf(paramMap.get("ordinary_user"))));
                            adoption_return_visit.setUser_name(paramMap.get("user_name")==null?null:String.valueOf(paramMap.get("user_name")));
                            if (paramMap.get("application_date" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("application_date" )))) {
            String timStr = String.valueOf(paramMap.get("application_date" ));
            adoption_return_visit.setApplication_date(parseToTimestamp(timStr));
        } else {
            adoption_return_visit.setApplication_date(null);
        }
                            if (paramMap.get("return_visit_date" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("return_visit_date" )))) {
            String timStr = String.valueOf(paramMap.get("return_visit_date" ));
            adoption_return_visit.setReturn_visit_date(parseToTimestamp(timStr));
        } else {
            adoption_return_visit.setReturn_visit_date(null);
        }
                            adoption_return_visit.setReturn_visit_photo(paramMap.get("return_visit_photo")==null?null:String.valueOf(paramMap.get("return_visit_photo")));
                            adoption_return_visit.setIntroduction_of_return_visit(paramMap.get("introduction_of_return_visit")==null?null:String.valueOf(paramMap.get("introduction_of_return_visit")));
                                    adoption_return_visit.setExtra(paramMap.get("extra")==null?null:String.valueOf(paramMap.get("extra")));
        adoption_return_visit.setSource_table(paramMap.get("source_table")==null?null:String.valueOf(paramMap.get("source_table")));
        adoption_return_visit.setSource_id(paramMap.get("source_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_id"))));
        adoption_return_visit.setSource_user_id(paramMap.get("source_user_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_user_id"))));
                                                                                        adoption_return_visit.setCreate_by(paramMap.get("create_by")==null?null:Integer.valueOf(String.valueOf(paramMap.get("create_by"))));
        this.addEntity(adoption_return_visit);
        System.out.println("领养回访新增成功");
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
        AdoptionReturnVisit adoption_return_visit = new AdoptionReturnVisit();
            adoption_return_visit.setAnimal_name(paramMap.get("animal_name")==null?null:String.valueOf(paramMap.get("animal_name")));
                    adoption_return_visit.setOrdinary_user(paramMap.get("ordinary_user")==null?null:Integer.valueOf(String.valueOf(paramMap.get("ordinary_user"))));
                    adoption_return_visit.setUser_name(paramMap.get("user_name")==null?null:String.valueOf(paramMap.get("user_name")));
                    if (paramMap.get("application_date" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("application_date" )))) {
            String timStr = String.valueOf(paramMap.get("application_date" ));
            adoption_return_visit.setApplication_date(parseToTimestamp(timStr));
        } else {
            adoption_return_visit.setApplication_date(null);
        }
                    if (paramMap.get("return_visit_date" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("return_visit_date" )))) {
            String timStr = String.valueOf(paramMap.get("return_visit_date" ));
            adoption_return_visit.setReturn_visit_date(parseToTimestamp(timStr));
        } else {
            adoption_return_visit.setReturn_visit_date(null);
        }
                    adoption_return_visit.setReturn_visit_photo(paramMap.get("return_visit_photo")==null?null:String.valueOf(paramMap.get("return_visit_photo")));
                    adoption_return_visit.setIntroduction_of_return_visit(paramMap.get("introduction_of_return_visit")==null?null:String.valueOf(paramMap.get("introduction_of_return_visit")));
                            adoption_return_visit.setSource_table(paramMap.get("source_table")==null?null:String.valueOf(paramMap.get("source_table")));
        adoption_return_visit.setSource_id(paramMap.get("source_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_id"))));
        adoption_return_visit.setSource_user_id(paramMap.get("source_user_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_user_id"))));
                            this.setEntity(queryMap,configMap,adoption_return_visit);
        System.out.println("领养回访修改成功");
        return success(1);
    }


}

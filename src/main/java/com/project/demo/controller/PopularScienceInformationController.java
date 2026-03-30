package com.project.demo.controller;

import com.project.demo.entity.PopularScienceInformation;
import com.project.demo.service.PopularScienceInformationService;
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
 * 科普信息：(PopularScienceInformation)表控制层
 *
 */
@RestController
@RequestMapping("/popular_science_information")
public class PopularScienceInformationController extends BaseController<PopularScienceInformation, PopularScienceInformationService> {

    /**
     * 科普信息对象
     */
    @Autowired
    public PopularScienceInformationController(PopularScienceInformationService service) {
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
        PopularScienceInformation popular_science_information = new PopularScienceInformation();
            popular_science_information.setPet_name(paramMap.get("pet_name")==null?null:String.valueOf(paramMap.get("pet_name")));
                            popular_science_information.setPet_type(paramMap.get("pet_type")==null?null:String.valueOf(paramMap.get("pet_type")));
                            popular_science_information.setPet_habit(paramMap.get("pet_habit")==null?null:String.valueOf(paramMap.get("pet_habit")));
                            popular_science_information.setPopular_science_vuser_ideo(paramMap.get("popular_science_vuser_ideo")==null?null:String.valueOf(paramMap.get("popular_science_vuser_ideo")));
                            popular_science_information.setCover_image(paramMap.get("cover_image")==null?null:String.valueOf(paramMap.get("cover_image")));
                            popular_science_information.setPet_profile(paramMap.get("pet_profile")==null?null:String.valueOf(paramMap.get("pet_profile")));
                        popular_science_information.setPraise_len(paramMap.get("praise_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("praise_len"))));
        popular_science_information.setCollect_len(paramMap.get("collect_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("collect_len"))));
        popular_science_information.setComment_len(paramMap.get("comment_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("comment_len"))));
                                                                                                popular_science_information.setCreate_by(paramMap.get("create_by")==null?null:Integer.valueOf(String.valueOf(paramMap.get("create_by"))));
        this.addEntity(popular_science_information);
        System.out.println("科普信息新增成功");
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
        PopularScienceInformation popular_science_information = new PopularScienceInformation();
            popular_science_information.setPet_name(paramMap.get("pet_name")==null?null:String.valueOf(paramMap.get("pet_name")));
                    popular_science_information.setPet_type(paramMap.get("pet_type")==null?null:String.valueOf(paramMap.get("pet_type")));
                    popular_science_information.setPet_habit(paramMap.get("pet_habit")==null?null:String.valueOf(paramMap.get("pet_habit")));
                    popular_science_information.setPopular_science_vuser_ideo(paramMap.get("popular_science_vuser_ideo")==null?null:String.valueOf(paramMap.get("popular_science_vuser_ideo")));
                    popular_science_information.setCover_image(paramMap.get("cover_image")==null?null:String.valueOf(paramMap.get("cover_image")));
                    popular_science_information.setPet_profile(paramMap.get("pet_profile")==null?null:String.valueOf(paramMap.get("pet_profile")));
                popular_science_information.setPraise_len(paramMap.get("praise_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("praise_len"))));
        popular_science_information.setCollect_len(paramMap.get("collect_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("collect_len"))));
        popular_science_information.setComment_len(paramMap.get("comment_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("comment_len"))));
                                    this.setEntity(queryMap,configMap,popular_science_information);
        System.out.println("科普信息修改成功");
        return success(1);
    }


}

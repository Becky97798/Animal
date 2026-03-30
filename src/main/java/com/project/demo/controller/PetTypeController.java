package com.project.demo.controller;

import com.project.demo.entity.PetType;
import com.project.demo.service.PetTypeService;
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
 * 动物类型：(PetType)表控制层
 *
 */
@RestController
@RequestMapping("/pet_type")
public class PetTypeController extends BaseController<PetType, PetTypeService> {

    /**
     * 动物类型对象
     */
    @Autowired
    public PetTypeController(PetTypeService service) {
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
        PetType pet_type = new PetType();
            pet_type.setPet_type(paramMap.get("pet_type")==null?null:String.valueOf(paramMap.get("pet_type")));
                                                                                                                pet_type.setCreate_by(paramMap.get("create_by")==null?null:Integer.valueOf(String.valueOf(paramMap.get("create_by"))));
        this.addEntity(pet_type);
        System.out.println("动物类型新增成功");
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
        PetType pet_type = new PetType();
            pet_type.setPet_type(paramMap.get("pet_type")==null?null:String.valueOf(paramMap.get("pet_type")));
                                            this.setEntity(queryMap,configMap,pet_type);
        System.out.println("动物类型修改成功");
        return success(1);
    }


}

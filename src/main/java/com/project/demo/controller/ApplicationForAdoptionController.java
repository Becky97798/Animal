package com.project.demo.controller;

import com.project.demo.entity.ApplicationForAdoption;
import com.project.demo.service.ApplicationForAdoptionService;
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
 * 领养申请：(ApplicationForAdoption)表控制层
 *
 */
@RestController
@RequestMapping("/application_for_adoption")
public class ApplicationForAdoptionController extends BaseController<ApplicationForAdoption, ApplicationForAdoptionService> {

    /**
     * 领养申请对象
     */
    @Autowired
    public ApplicationForAdoptionController(ApplicationForAdoptionService service) {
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
        ApplicationForAdoption application_for_adoption = new ApplicationForAdoption();
            application_for_adoption.setAnimal_name(paramMap.get("animal_name")==null?null:String.valueOf(paramMap.get("animal_name")));
                            application_for_adoption.setAnimal_breed(paramMap.get("animal_breed")==null?null:String.valueOf(paramMap.get("animal_breed")));
                            application_for_adoption.setPet_type(paramMap.get("pet_type")==null?null:String.valueOf(paramMap.get("pet_type")));
                            application_for_adoption.setAnimal_age(paramMap.get("animal_age")==null?null:String.valueOf(paramMap.get("animal_age")));
                            application_for_adoption.setAnimal_gender(paramMap.get("animal_gender")==null?null:String.valueOf(paramMap.get("animal_gender")));
                            application_for_adoption.setOrdinary_user(paramMap.get("ordinary_user")==null?null:Integer.valueOf(String.valueOf(paramMap.get("ordinary_user"))));
                            application_for_adoption.setUser_name(paramMap.get("user_name")==null?null:String.valueOf(paramMap.get("user_name")));
                            application_for_adoption.setUser_phone(paramMap.get("user_phone")==null?null:String.valueOf(paramMap.get("user_phone")));
                            application_for_adoption.setQualification_for_adoption(paramMap.get("qualification_for_adoption")==null?null:String.valueOf(paramMap.get("qualification_for_adoption")));
                            if (paramMap.get("application_date" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("application_date" )))) {
            String timStr = String.valueOf(paramMap.get("application_date" ));
            application_for_adoption.setApplication_date(parseToTimestamp(timStr));
        } else {
            application_for_adoption.setApplication_date(null);
        }
                            application_for_adoption.setNumber_of_adoption(paramMap.get("number_of_adoption")==null?null:String.valueOf(paramMap.get("number_of_adoption")));
                            application_for_adoption.setAdoption_remarks(paramMap.get("adoption_remarks")==null?null:String.valueOf(paramMap.get("adoption_remarks")));
                        application_for_adoption.setExamine_state(paramMap.get("examine_state")==null?null:String.valueOf(paramMap.get("examine_state")));
        application_for_adoption.setExamine_reply(paramMap.get("examine_reply")==null?null:String.valueOf(paramMap.get("examine_reply")));
            application_for_adoption.setAdoption_return_visit_limit_times(paramMap.get("adoption_return_visit_limit_times")==null?null:String.valueOf(paramMap.get("adoption_return_visit_limit_times")));
                                    application_for_adoption.setExtra(paramMap.get("extra")==null?null:String.valueOf(paramMap.get("extra")));
        application_for_adoption.setSource_table(paramMap.get("source_table")==null?null:String.valueOf(paramMap.get("source_table")));
        application_for_adoption.setSource_id(paramMap.get("source_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_id"))));
        application_for_adoption.setSource_user_id(paramMap.get("source_user_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_user_id"))));
                                                                            application_for_adoption.setCreate_by(paramMap.get("create_by")==null?null:Integer.valueOf(String.valueOf(paramMap.get("create_by"))));
        this.addEntity(application_for_adoption);
        System.out.println("领养申请新增成功");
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
        ApplicationForAdoption application_for_adoption = new ApplicationForAdoption();
            application_for_adoption.setAnimal_name(paramMap.get("animal_name")==null?null:String.valueOf(paramMap.get("animal_name")));
                    application_for_adoption.setAnimal_breed(paramMap.get("animal_breed")==null?null:String.valueOf(paramMap.get("animal_breed")));
                    application_for_adoption.setPet_type(paramMap.get("pet_type")==null?null:String.valueOf(paramMap.get("pet_type")));
                    application_for_adoption.setAnimal_age(paramMap.get("animal_age")==null?null:String.valueOf(paramMap.get("animal_age")));
                    application_for_adoption.setAnimal_gender(paramMap.get("animal_gender")==null?null:String.valueOf(paramMap.get("animal_gender")));
                    application_for_adoption.setOrdinary_user(paramMap.get("ordinary_user")==null?null:Integer.valueOf(String.valueOf(paramMap.get("ordinary_user"))));
                    application_for_adoption.setUser_name(paramMap.get("user_name")==null?null:String.valueOf(paramMap.get("user_name")));
                    application_for_adoption.setUser_phone(paramMap.get("user_phone")==null?null:String.valueOf(paramMap.get("user_phone")));
                    application_for_adoption.setQualification_for_adoption(paramMap.get("qualification_for_adoption")==null?null:String.valueOf(paramMap.get("qualification_for_adoption")));
                    if (paramMap.get("application_date" ) != null && !StringUtils.isEmpty(String.valueOf(paramMap.get("application_date" )))) {
            String timStr = String.valueOf(paramMap.get("application_date" ));
            application_for_adoption.setApplication_date(parseToTimestamp(timStr));
        } else {
            application_for_adoption.setApplication_date(null);
        }
                    application_for_adoption.setNumber_of_adoption(paramMap.get("number_of_adoption")==null?null:String.valueOf(paramMap.get("number_of_adoption")));
                    application_for_adoption.setAdoption_remarks(paramMap.get("adoption_remarks")==null?null:String.valueOf(paramMap.get("adoption_remarks")));
                application_for_adoption.setExamine_state(paramMap.get("examine_state")==null?null:String.valueOf(paramMap.get("examine_state")));
        application_for_adoption.setExamine_reply(paramMap.get("examine_reply")==null?null:String.valueOf(paramMap.get("examine_reply")));
            application_for_adoption.setAdoption_return_visit_limit_times(paramMap.get("adoption_return_visit_limit_times")==null?null:String.valueOf(paramMap.get("adoption_return_visit_limit_times")));
                                    application_for_adoption.setSource_table(paramMap.get("source_table")==null?null:String.valueOf(paramMap.get("source_table")));
        application_for_adoption.setSource_id(paramMap.get("source_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_id"))));
        application_for_adoption.setSource_user_id(paramMap.get("source_user_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("source_user_id"))));
                this.setEntity(queryMap,configMap,application_for_adoption);
        System.out.println("领养申请修改成功");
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
        ApplicationForAdoption application_for_adoption = service.findOne(queryMap);

        if (application_for_adoption!=null) {
            // 更新审核状态
            application_for_adoption.setExamine_state(newState);
            this.setEntity(queryMap,new HashMap<>(),application_for_adoption);

            return "审核成功";
        } else {
            return "审核失败：记录不存在";
        }
    }
}

package com.project.demo.controller;

import com.project.demo.entity.VolunteerUsers;
import com.project.demo.service.VolunteerUsersService;
import com.alibaba.fastjson.JSON;
import com.project.demo.entity.User;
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
 *  志愿用户：(VolunteerUsers)表控制层
 *
 */
@RestController
@RequestMapping("/volunteer_users")
public class VolunteerUsersController extends BaseController<VolunteerUsers, VolunteerUsersService> {

    /**
     *  志愿用户对象
     */
    @Autowired
    public VolunteerUsersController(VolunteerUsersService service) {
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
        VolunteerUsers volunteer_users = new VolunteerUsers();
            volunteer_users.setVolunteer_name(paramMap.get("volunteer_name")==null?null:String.valueOf(paramMap.get("volunteer_name")));
                            volunteer_users.setVolunteer_specialty(paramMap.get("volunteer_specialty")==null?null:String.valueOf(paramMap.get("volunteer_specialty")));
                            volunteer_users.setVolunteer_phone(paramMap.get("volunteer_phone")==null?null:String.valueOf(paramMap.get("volunteer_phone")));
                            volunteer_users.setVoluntary_gender(paramMap.get("voluntary_gender")==null?null:String.valueOf(paramMap.get("voluntary_gender")));
                            volunteer_users.setQualification_document(paramMap.get("qualification_document")==null?null:String.valueOf(paramMap.get("qualification_document")));
                            volunteer_users.setSkill_label(paramMap.get("skill_label")==null?null:String.valueOf(paramMap.get("skill_label")));
                        volunteer_users.setExamine_state(paramMap.get("examine_state")==null?null:String.valueOf(paramMap.get("examine_state")));
        volunteer_users.setUserId(paramMap.get("user_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("user_id"))));
                                                                                                volunteer_users.setCreate_by(paramMap.get("create_by")==null?null:Integer.valueOf(String.valueOf(paramMap.get("create_by"))));
        this.addEntity(volunteer_users);
        System.out.println(" 志愿用户新增成功");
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
        VolunteerUsers volunteer_users = new VolunteerUsers();
            volunteer_users.setVolunteer_name(paramMap.get("volunteer_name")==null?null:String.valueOf(paramMap.get("volunteer_name")));
                    volunteer_users.setVolunteer_specialty(paramMap.get("volunteer_specialty")==null?null:String.valueOf(paramMap.get("volunteer_specialty")));
                    volunteer_users.setVolunteer_phone(paramMap.get("volunteer_phone")==null?null:String.valueOf(paramMap.get("volunteer_phone")));
                    volunteer_users.setVoluntary_gender(paramMap.get("voluntary_gender")==null?null:String.valueOf(paramMap.get("voluntary_gender")));
                    volunteer_users.setQualification_document(paramMap.get("qualification_document")==null?null:String.valueOf(paramMap.get("qualification_document")));
                    volunteer_users.setSkill_label(paramMap.get("skill_label")==null?null:String.valueOf(paramMap.get("skill_label")));
                volunteer_users.setExamine_state(paramMap.get("examine_state")==null?null:String.valueOf(paramMap.get("examine_state")));
        volunteer_users.setUserId(paramMap.get("user_id")==null?null:Integer.valueOf(String.valueOf(paramMap.get("user_id"))));
                                    this.setEntity(queryMap,configMap,volunteer_users);
        System.out.println(" 志愿用户修改成功");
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
        VolunteerUsers volunteer_users = service.findOne(queryMap);

        if (volunteer_users!=null) {
            // 更新审核状态
            volunteer_users.setExamine_state(newState);
            this.setEntity(queryMap,new HashMap<>(),volunteer_users);

            return "审核成功";
        } else {
            return "审核失败：记录不存在";
        }
    }
    /**
     * 根据 user_id 查询用户及其附加表信息
     *
     * @param userId 用户ID
     * @return 包含用户信息和附加信息的对象
     */
    @GetMapping("/get_user_by_id")
    public Map<String,Object> getUserById(Long userId) {
        Map<String,String> queryMap = new HashMap<>();
        queryMap.put("user_id",String.valueOf(userId));
        // 查询用户基本信息
        Map<String,Object> registeredMap = this.getObjByMap(queryMap);
        VolunteerUsers volunteer_users = JSON.parseObject(JSON.toJSONString(registeredMap),VolunteerUsers.class);

        if (volunteer_users != null) {
            // 查询用户附加信息
            Map<String,Object> userMap = this.getObjByMap(queryMap);
            User user = JSON.parseObject(JSON.toJSONString(userMap),User.class);

            Map<String,Object> result = new HashMap<>();
            result.put("user",user);
            result.put("volunteer_users",volunteer_users);
            return result;
        } else {
            throw new RuntimeException(" 志愿用户不存在}");
        }
    }
}

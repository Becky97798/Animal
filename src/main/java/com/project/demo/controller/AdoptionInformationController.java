package com.project.demo.controller;

import com.project.demo.entity.AdoptionInformation;
import com.project.demo.service.AdoptionInformationService;
import com.alibaba.fastjson.JSON;
import com.project.demo.controller.base.BaseController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.util.StringUtils;

import com.project.demo.constant.FindConfig;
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
 * 领养信息：(AdoptionInformation)表控制层
 *
 */
@RestController
@RequestMapping("/adoption_information")
public class AdoptionInformationController extends BaseController<AdoptionInformation, AdoptionInformationService> {

    /**
     * 领养信息对象
     */
    @Autowired
    public AdoptionInformationController(AdoptionInformationService service) {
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
        AdoptionInformation adoption_information = new AdoptionInformation();
            adoption_information.setAnimal_name(paramMap.get("animal_name")==null?null:String.valueOf(paramMap.get("animal_name")));
                            adoption_information.setAnimal_breed(paramMap.get("animal_breed")==null?null:String.valueOf(paramMap.get("animal_breed")));
                            adoption_information.setPet_type(paramMap.get("pet_type")==null?null:String.valueOf(paramMap.get("pet_type")));
                            adoption_information.setAnimal_age(paramMap.get("animal_age")==null?null:String.valueOf(paramMap.get("animal_age")));
                            adoption_information.setAnimal_gender(paramMap.get("animal_gender")==null?null:String.valueOf(paramMap.get("animal_gender")));
                            adoption_information.setHealth_status(paramMap.get("health_status")==null?null:String.valueOf(paramMap.get("health_status")));
                            adoption_information.setWhether_relatives(paramMap.get("whether_relatives")==null?null:String.valueOf(paramMap.get("whether_relatives")));
                            adoption_information.setCover_image(paramMap.get("cover_image")==null?null:String.valueOf(paramMap.get("cover_image")));
                            adoption_information.setAdoption_notice(paramMap.get("adoption_notice")==null?null:String.valueOf(paramMap.get("adoption_notice")));
                        adoption_information.setHits(paramMap.get("hits")==null?null:Integer.valueOf(String.valueOf(paramMap.get("hits"))));
        adoption_information.setPraise_len(paramMap.get("praise_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("praise_len"))));
        adoption_information.setCollect_len(paramMap.get("collect_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("collect_len"))));
        adoption_information.setComment_len(paramMap.get("comment_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("comment_len"))));
            adoption_information.setApplication_for_adoption_limit_times(paramMap.get("application_for_adoption_limit_times")==null?null:String.valueOf(paramMap.get("application_for_adoption_limit_times")));
                                                                                                    adoption_information.setCreate_by(paramMap.get("create_by")==null?null:Integer.valueOf(String.valueOf(paramMap.get("create_by"))));
        this.addEntity(adoption_information);
        System.out.println("领养信息新增成功");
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
        AdoptionInformation adoption_information = new AdoptionInformation();
            adoption_information.setAnimal_name(paramMap.get("animal_name")==null?null:String.valueOf(paramMap.get("animal_name")));
                    adoption_information.setAnimal_breed(paramMap.get("animal_breed")==null?null:String.valueOf(paramMap.get("animal_breed")));
                    adoption_information.setPet_type(paramMap.get("pet_type")==null?null:String.valueOf(paramMap.get("pet_type")));
                    adoption_information.setAnimal_age(paramMap.get("animal_age")==null?null:String.valueOf(paramMap.get("animal_age")));
                    adoption_information.setAnimal_gender(paramMap.get("animal_gender")==null?null:String.valueOf(paramMap.get("animal_gender")));
                    adoption_information.setHealth_status(paramMap.get("health_status")==null?null:String.valueOf(paramMap.get("health_status")));
                    adoption_information.setWhether_relatives(paramMap.get("whether_relatives")==null?null:String.valueOf(paramMap.get("whether_relatives")));
                    adoption_information.setCover_image(paramMap.get("cover_image")==null?null:String.valueOf(paramMap.get("cover_image")));
                    adoption_information.setAdoption_notice(paramMap.get("adoption_notice")==null?null:String.valueOf(paramMap.get("adoption_notice")));
                adoption_information.setHits(paramMap.get("hits")==null?null:Integer.valueOf(String.valueOf(paramMap.get("hits"))));
        adoption_information.setPraise_len(paramMap.get("praise_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("praise_len"))));
        adoption_information.setCollect_len(paramMap.get("collect_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("collect_len"))));
        adoption_information.setComment_len(paramMap.get("comment_len")==null?null:Integer.valueOf(String.valueOf(paramMap.get("comment_len"))));
            adoption_information.setApplication_for_adoption_limit_times(paramMap.get("application_for_adoption_limit_times")==null?null:String.valueOf(paramMap.get("application_for_adoption_limit_times")));
                                        this.setEntity(queryMap,configMap,adoption_information);
        System.out.println("领养信息修改成功");
        return success(1);
    }
    /**
     * 协同过滤算法
     */
    @RequestMapping("/get_hits_list")
    public Map<String, Object> getHits(HttpServletRequest request) {
        Map<String,String> paramMap = service.readQuery(request);
        if (paramMap.get("user_id")==null||paramMap.get("user_id").equals("")){
			            return this.getList(request);
			        }else{
            try {
                if (paramMap.get("examine_state")!=null && !paramMap.get("examine_state").equals("")){
                    paramMap.put("examine_state", URLDecoder.decode(paramMap.get("examine_state"), "UTF-8"));
                }
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
						            //查询该用户常点击
            String hitsSource = "SELECT COUNT( hits_id ) AS hits_count, source_id FROM hits WHERE source_table = 'adoption_information' AND user_id = "+paramMap.get("user_id")+" GROUP BY source_id";
									            List<Map<String,Object>> hitsSourceList = service.selectMapBaseList(hitsSource);
			            //判断是否为空,代表当前用户暂无点击数据，那么取其他用户的最常点击
            if (hitsSourceList==null || hitsSourceList.size()<=0){
								                hitsSource = "SELECT COUNT( hits_id ) AS hits_count, source_id FROM hits WHERE source_table = 'adoption_information' GROUP BY source_id";
												                hitsSourceList = service.selectMapBaseList(hitsSource);
				            }
						String table_name = "adoption_information";
			String table_id = "adoption_information_id";
			String type_name = "pet_type";
			            //二次处理-如果依旧为空则取添加时间前12条数据
            if (hitsSourceList==null || hitsSourceList.size()<=0){
                String sql = "SELECT * FROM " + table_name;
                if (paramMap.get("examine_state")!=null && !paramMap.get("examine_state").equals("")){
                    sql = sql + " where examine_state = '"+paramMap.get("examine_state")+"'";
                }
                sql = sql + " ORDER BY create_time DESC LIMIT 0,12";
								List list = service.selectBaseList(sql);
				                Map<String, Object> map=new HashMap<>();
                map.put("list",list);
                map.put("count",list.size());
                return success(map);
            }else {
                //对用户点击量进行排序取得最大值
                double max = 0.0;
                int maxSourceId = 0;
                for (Map<String,Object> map:hitsSourceList) {
                    double hitsCount = Double.parseDouble(String.valueOf(map.get("hits_count")));
                    if (hitsCount > max){
                        max = hitsCount;
						                        maxSourceId = Integer.parseInt(String.valueOf(map.get("source_id")));
						                    }
                }
                //查询该用户点击最大值的种类
                String typeSql = "SELECT " + type_name + " FROM "  + table_name + " WHERE " + table_id + " = " + maxSourceId;
				                List<Map<String,Object>> typeList = service.selectMapBaseList(typeSql);
				                //如果为空则取添加时间前12条数据
                if (typeList==null || typeList.size()<=0){
                    String sql = "SELECT * FROM " + table_name;
                    if (paramMap.get("examine_state")!=null && !paramMap.get("examine_state").equals("")){
                        sql = sql + " where examine_state = '"+paramMap.get("examine_state")+"'";
                    }
                    sql = sql + " ORDER BY create_time DESC LIMIT 0,12";
					                    List list = service.selectBaseList(sql);
					                    Map<String, Object> map=new HashMap<>();
                    map.put("list",list);
                    map.put("count",list.size());
                    return success(map);
                }else {
                    String typeName = String.valueOf(typeList.get(0).get(type_name));
                    //查询该种类的数据
                    String sql = "SELECT * FROM "  + table_name + " WHERE " + type_name + " = '"+typeName+"'" ;
                    if (paramMap.get("examine_state")!=null && !paramMap.get("examine_state").equals("")){
                        sql = sql + " and examine_state = '"+paramMap.get("examine_state")+"' ORDER BY create_time DESC limit 0,12";
                    }else {
                        sql = sql + " ORDER BY create_time DESC limit 0,12";
                    }
					                    List resultList = service.selectBaseList(sql);
					                    //如果为空则取添加时间前12条数据
                    if (resultList==null || resultList.size()<=0){
                        sql = "SELECT * FROM " + table_name;
                        if (paramMap.get("examine_state")!=null && !paramMap.get("examine_state").equals("")){
                            sql = sql + " where examine_state = '"+paramMap.get("examine_state")+"'";
                        }
                        sql = sql + " ORDER BY create_time DESC LIMIT 0,12";
						                        List list = service.selectBaseList(sql);
						                        Map<String, Object> map=new HashMap<>();
                        map.put("list",list);
                        map.put("count",list.size());
                        return success(map);
                    }else {
                        //对结果排序-冒泡排序
                        for (int i = resultList.size() - 1; i > 0; i--) {
                            // 是否发生交换
                            boolean swapped = false;
                            for (int j = 0; j < i; j++) {
								                                AdoptionInformation leftMap = (AdoptionInformation) resultList.get(j);
                                AdoptionInformation rightMap = (AdoptionInformation) resultList.get(j + 1);
                                if (leftMap.getHits()<rightMap.getHits()){
                                    AdoptionInformation temp = rightMap;
                                    rightMap = leftMap;
                                    leftMap = temp;
                                    swapped = true;
                                }
								                            }
                            if (!swapped) {
                                // 没有发生交换，则说明数组已有序,停止冒泡
                                break;
                            }
                        }
                        //判断是否有12条-如果不足则计算其他类型和用户当前点击最多的余弦相似度，依次往下取得数据
                        if (resultList.size()<12) {
                            String typeCosSql = "SELECT " + type_name + " FROM "  + table_name + " WHERE " + type_name + " <> '" + typeName + "' GROUP BY " + type_name;
							                            List<Map<String, Object>> typeCosList = service.selectMapBaseList(typeCosSql);
							                            if (typeCosList != null && typeCosList.size() > 0) {
                                for (Map<String, Object> typeCos : typeCosList) {
                                    typeCos.put("cosSim", calculateCosineSimilarity(typeName, String.valueOf(typeCos.get(type_name))));
                                }
                                //冒泡根据相似度排序
                                for (int i = typeCosList.size() - 1; i > 0; i--) {
                                    // 是否发生交换
                                    boolean swapped = false;
                                    for (int j = 0; j < i; j++) {
                                        Map<String, Object> leftMap = typeCosList.get(j);
                                        Map<String, Object> rightMap = typeCosList.get(j + 1);
                                        if (Double.parseDouble(String.valueOf(leftMap.get("cosSim" ))) < Double.parseDouble(String.valueOf(rightMap.get("cosSim" )))) {
                                            Map<String, Object> temp = rightMap;
                                            rightMap = leftMap;
                                            leftMap = temp;
                                            swapped = true;
                                        }
                                    }
                                    if (!swapped) {
                                        // 没有发生交换，则说明数组已有序,停止冒泡
                                        break;
                                    }
                                }
                                //逐条加入数据
                                for (Map<String, Object> typeCos : typeCosList) {
                                    sql = "SELECT * FROM "  + table_name + " WHERE " + type_name + " = '" + String.valueOf(typeCos.get(type_name)) + "'";
                                    if (paramMap.get("examine_state")!=null && !paramMap.get("examine_state").equals("")){
                                        sql = sql + " and examine_state = '"+paramMap.get("examine_state")+"'";
                                    }
                                    sql = sql + " ORDER BY create_time DESC LIMIT 0," + (12 - resultList.size());
									                                    List list = service.selectBaseList(sql);
									                                    if (list != null && list.size() > 0) {
                                        resultList.addAll(list);
                                    }
                                    if (resultList.size() >= 12) {
                                        break;
                                    }
                                }
                            }
                        }
                        Map<String, Object> map=new HashMap<>();
                        map.put("list",resultList);
                        map.put("count",resultList.size());
                        return success(map);
                    }
                }

            }
        }
    }

    /**
     * 计算余弦相似度
     */
    private double calculateCosineSimilarity(String text1, String text2) {
        // 将文本分词并转换为向量表示
        Map<Character, Integer> wordCount1 = getWordCount(text1);
        Map<Character, Integer> wordCount2 = getWordCount(text2);

        double dotProduct = 0.0;
        double magnitude1 = 0.0;
        double magnitude2 = 0.0;

        for (Character word : wordCount1.keySet()) {
            int count1 = wordCount1.get(word);
            int count2 = wordCount2.getOrDefault(word, 0);
            dotProduct += count1 * count2;
            magnitude1 += Math.pow(count1, 2);
        }

        for (Integer count : wordCount2.values()) {
            magnitude2 += Math.pow(count, 2);
        }

        magnitude1 = Math.sqrt(magnitude1);
        magnitude2 = Math.sqrt(magnitude2);

        if (magnitude1 == 0.0 || magnitude2 == 0.0) {
            return 0.0;
        }

        return dotProduct / (magnitude1 * magnitude2);
    }

    private static Map<Character, Integer> getWordCount(String text) {
        Map<Character, Integer> wordCount = new HashMap<>();
        for (char c : text.toCharArray()) {
            wordCount.put(c, wordCount.getOrDefault(c, 0) + 1);
        }
        return wordCount;
    }


}

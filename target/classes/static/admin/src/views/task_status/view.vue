<template>
	<el-main class="bg edit_wrap comtable_e">
		<el-form ref="form" :model="form" status-icon label-width="120px" v-if="is_view()">
		<el-row class="row_ce"> 
												<el-col v-if="$check_field('get','rescue_title') || $check_field('add','rescue_title') || $check_field('set','rescue_title')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="救助标题" prop="rescue_title">
															<el-input id="rescue_title" v-model="form['rescue_title']" placeholder="请输入救助标题"
							  v-if="(form['task_status_id'] && $check_field('set','rescue_title')) || (!form['task_status_id'] && $check_field('add','rescue_title'))" :disabled="disabledObj['rescue_title_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','rescue_title')">
						{{form['rescue_title']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','animal_number') || $check_field('add','animal_number') || $check_field('set','animal_number')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="动物编号" prop="animal_number">
															<el-input id="animal_number" v-model="form['animal_number']" placeholder="请输入动物编号"
							  v-if="(form['task_status_id'] && $check_field('set','animal_number')) || (!form['task_status_id'] && $check_field('add','animal_number'))" :disabled="disabledObj['animal_number_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','animal_number')">
						{{form['animal_number']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','animal_type') || $check_field('add','animal_type') || $check_field('set','animal_type')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="动物类型" prop="animal_type">
															<el-input id="animal_type" v-model="form['animal_type']" placeholder="请输入动物类型"
							  v-if="(form['task_status_id'] && $check_field('set','animal_type')) || (!form['task_status_id'] && $check_field('add','animal_type'))" :disabled="disabledObj['animal_type_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','animal_type')">
						{{form['animal_type']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','animal_age') || $check_field('add','animal_age') || $check_field('set','animal_age')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="动物年龄" prop="animal_age">
															<el-input id="animal_age" v-model="form['animal_age']" placeholder="请输入动物年龄"
							  v-if="(form['task_status_id'] && $check_field('set','animal_age')) || (!form['task_status_id'] && $check_field('add','animal_age'))" :disabled="disabledObj['animal_age_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','animal_age')">
						{{form['animal_age']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','animal_gender') || $check_field('add','animal_gender') || $check_field('set','animal_gender')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="动物性别" prop="animal_gender">
															<el-input id="animal_gender" v-model="form['animal_gender']" placeholder="请输入动物性别"
							  v-if="(form['task_status_id'] && $check_field('set','animal_gender')) || (!form['task_status_id'] && $check_field('add','animal_gender'))" :disabled="disabledObj['animal_gender_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','animal_gender')">
						{{form['animal_gender']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','health_status') || $check_field('add','health_status') || $check_field('set','health_status')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="健康状态" prop="health_status">
															<el-input id="health_status" v-model="form['health_status']" placeholder="请输入健康状态"
							  v-if="(form['task_status_id'] && $check_field('set','health_status')) || (!form['task_status_id'] && $check_field('add','health_status'))" :disabled="disabledObj['health_status_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','health_status')">
						{{form['health_status']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','whether_relatives') || $check_field('add','whether_relatives') || $check_field('set','whether_relatives')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="是否亲人" prop="whether_relatives">
															<el-input id="whether_relatives" v-model="form['whether_relatives']" placeholder="请输入是否亲人"
							  v-if="(form['task_status_id'] && $check_field('set','whether_relatives')) || (!form['task_status_id'] && $check_field('add','whether_relatives'))" :disabled="disabledObj['whether_relatives_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','whether_relatives')">
						{{form['whether_relatives']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','discovery_time') || $check_field('add','discovery_time') || $check_field('set','discovery_time')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="发现时间" prop="discovery_time">
											<el-date-picker :disabled="disabledObj['discovery_time_isDisabled']" v-if="(form['task_status_id'] && $check_field('set','discovery_time')) || (!form['task_status_id'] && $check_field('add','discovery_time'))" id="discovery_time"
						v-model="form['discovery_time']" type="date" placeholder="选择日期" value-format="yyyy-MM-dd">
					</el-date-picker>
					<div v-else-if="$check_field('get','discovery_time')">{{form['discovery_time']}}</div>
										</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','discovery_location') || $check_field('add','discovery_location') || $check_field('set','discovery_location')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="发现地点" prop="discovery_location">
															<el-input id="discovery_location" v-model="form['discovery_location']" placeholder="请输入发现地点"
							  v-if="(form['task_status_id'] && $check_field('set','discovery_location')) || (!form['task_status_id'] && $check_field('add','discovery_location'))" :disabled="disabledObj['discovery_location_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','discovery_location')">
						{{form['discovery_location']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','ordinary_user') || $check_field('add','ordinary_user') || $check_field('set','ordinary_user')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="普通用户" prop="ordinary_user">
																<el-select v-if="(form['task_status_id'] && $check_field('set','ordinary_user')) || (!form['task_status_id'] && $check_field('add','ordinary_user'))" id="ordinary_user" v-model="form['ordinary_user']" :disabled="disabledObj['ordinary_user_isDisabled']">
							<el-option v-for="o in list_user_ordinary_user" :key="o['username']" :label="o['nickname'] + '-' + o['username']"
									   :value="o['user_id']">
							</el-option>
						</el-select>
						<el-select v-else-if="$check_field('get','ordinary_user')" id="ordinary_user" v-model="form['ordinary_user']" :disabled="true">
							<el-option v-for="o in list_user_ordinary_user" :key="o['username']" :label="o['nickname'] + '-' + o['username']"
									   :value="o['user_id']">
							</el-option>
						</el-select>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','user_name') || $check_field('add','user_name') || $check_field('set','user_name')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="用户姓名" prop="user_name">
															<el-input id="user_name" v-model="form['user_name']" placeholder="请输入用户姓名"
							  v-if="(form['task_status_id'] && $check_field('set','user_name')) || (!form['task_status_id'] && $check_field('add','user_name'))" :disabled="disabledObj['user_name_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','user_name')">
						{{form['user_name']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','user_phone') || $check_field('add','user_phone') || $check_field('set','user_phone')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="用户电话" prop="user_phone">
															<el-input id="user_phone" v-model="form['user_phone']" placeholder="请输入用户电话"
							  v-if="(form['task_status_id'] && $check_field('set','user_phone')) || (!form['task_status_id'] && $check_field('add','user_phone'))" :disabled="disabledObj['user_phone_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','user_phone')">
						{{form['user_phone']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','volunteer_users') || $check_field('add','volunteer_users') || $check_field('set','volunteer_users')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="志愿用户" prop="volunteer_users">
																<el-select v-if="(form['task_status_id'] && $check_field('set','volunteer_users')) || (!form['task_status_id'] && $check_field('add','volunteer_users'))" id="volunteer_users" v-model="form['volunteer_users']" :disabled="disabledObj['volunteer_users_isDisabled']">
							<el-option v-for="o in list_user_volunteer_users" :key="o['username']" :label="o['nickname'] + '-' + o['username']"
									   :value="o['user_id']">
							</el-option>
						</el-select>
						<el-select v-else-if="$check_field('get','volunteer_users')" id="volunteer_users" v-model="form['volunteer_users']" :disabled="true">
							<el-option v-for="o in list_user_volunteer_users" :key="o['username']" :label="o['nickname'] + '-' + o['username']"
									   :value="o['user_id']">
							</el-option>
						</el-select>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','completion_date') || $check_field('add','completion_date') || $check_field('set','completion_date')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="完成日期" prop="completion_date">
											<el-date-picker :disabled="disabledObj['completion_date_isDisabled']" v-if="(form['task_status_id'] && $check_field('set','completion_date')) || (!form['task_status_id'] && $check_field('add','completion_date'))" id="completion_date"
						v-model="form['completion_date']" type="date" placeholder="选择日期" value-format="yyyy-MM-dd">
					</el-date-picker>
					<div v-else-if="$check_field('get','completion_date')">{{form['completion_date']}}</div>
										</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','number_of_rescues') || $check_field('add','number_of_rescues') || $check_field('set','number_of_rescues')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="救助数量" prop="number_of_rescues">
											<el-input-number id="number_of_rescues" v-model.number="form['number_of_rescues']"
						v-if="(form['task_status_id'] && $check_field('set','number_of_rescues')) || (!form['task_status_id'] && $check_field('add','number_of_rescues'))" :disabled="disabledObj['number_of_rescues_isDisabled']"></el-input-number>
					<span v-else-if="$check_field('get','number_of_rescues')">{{form['number_of_rescues']}}</span>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','task_status') || $check_field('add','task_status') || $check_field('set','task_status')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="任务状态" prop="task_status">
											<el-select id="task_status" v-model="form['task_status']"
						v-if="(form['task_status_id'] && $check_field('set','task_status')) || (!form['task_status_id'] && $check_field('add','task_status'))">
						<el-option v-for="o in list_task_status" :key="o" :label="o" :value="o">
						</el-option>
					</el-select>
					<div v-else-if="$check_field('get','task_status')">{{form['task_status']}}</div>
										</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','service_duration') || $check_field('add','service_duration') || $check_field('set','service_duration')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="服务时长" prop="service_duration">
															<el-input id="service_duration" v-model="form['service_duration']" placeholder="请输入服务时长"
							  v-if="(form['task_status_id'] && $check_field('set','service_duration')) || (!form['task_status_id'] && $check_field('add','service_duration'))" :disabled="disabledObj['service_duration_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','service_duration')">
						{{form['service_duration']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','service_records') || $check_field('add','service_records') || $check_field('set','service_records')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="服务记录" prop="service_records">
											<el-input type="textarea" id="service_records" v-model="form['service_records']" placeholder="请输入服务记录"
						v-if="(form['task_status_id'] && $check_field('set','service_records')) || (!form['task_status_id'] && $check_field('add','service_records'))" :disabled="disabledObj['service_records_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','service_records')">{{form['service_records']}}</div>
										</el-form-item>
			</el-col>
									
	
	
	
		
		
						<el-col :xs="24" :sm="12" :lg="8" class="el_form_item_warp" v-if="!form['source_user_id'] && 1 > 0">
			  <el-form-item label="档案限次">
				<el-input id="limit_times" v-model="form['animal_archives_limit_times']" placeholder="档案限制次数，0为不限"
						  v-if="$check_option('/task_status/view','can_limits')"
				></el-input>
				<div v-else-if="$check_action('/task_status/view','get')" v-html="form['animal_archives_limit_times']"></div>
			  </el-form-item>
			</el-col>
					<el-col :xs="24" :sm="12" :lg="8" class="el_form_item_warp" v-if="!form['source_user_id'] && 1 > 0">
			  <el-form-item label="记录限次">
				<el-input id="limit_times" v-model="form['treatment_record_limit_times']" placeholder="记录限制次数，0为不限"
						  v-if="$check_option('/task_status/view','can_limits')"
				></el-input>
				<div v-else-if="$check_action('/task_status/view','get')" v-html="form['treatment_record_limit_times']"></div>
			  </el-form-item>
			</el-col>
			
	
	
		
		
		
		</el-row>
					<el-col :xs="24" :sm="12" :lg="8" class="el_form_btn_warp">
				<el-form-item v-if="$check_action('/task_status/view','set') || $check_action('/task_status/view','add')">
					<el-button type="primary" @click="submit()">提交</el-button>
					<el-button @click="cancel()">取消</el-button>
				</el-form-item>
				<el-form-item v-else>
					<el-button @click="cancel()">返回</el-button>
				</el-form-item>
			</el-col>

		</el-form>
	</el-main>
</template>

<script>
	import mixin from "@/mixins/page.js";
																		                                    																			export default {
		mixins: [mixin],
		components: {
																				},
		data() {
			return {
				field: "task_status_id",
				url_add: "~/api/task_status/add?",
				url_set: "~/api/task_status/set?",
				url_get_obj: "~/api/task_status/get_obj?",
				url_get_list: "~/api/task_status/get_list?",
				url_upload: "~/api/task_status/upload?",

				query: {
					"task_status_id": 0,
					like: 0,
				},

				form: {
								"rescue_title":  '', // 救助标题
										"animal_number":  '', // 动物编号
										"animal_type":  '', // 动物类型
										"animal_age":  '', // 动物年龄
										"animal_gender":  '', // 动物性别
										"health_status":  '', // 健康状态
										"whether_relatives":  '', // 是否亲人
										"discovery_time":  '', // 发现时间
										"discovery_location":  '', // 发现地点
										"ordinary_user": 0, // 普通用户
										"user_name":  '', // 用户姓名
										"user_phone":  '', // 用户电话
										"volunteer_users": 0, // 志愿用户
										"completion_date":  '', // 完成日期
										"number_of_rescues":  0, // 救助数量
										"task_status":  '', // 任务状态
										"service_duration":  '', // 服务时长
										"service_records":  '', // 服务记录
												"task_status_id": 0, // ID
													"animal_archives_limit_times": 1, // 档案限制次数
							"treatment_record_limit_times": 1, // 记录限制次数
															"create_by": this.$store.state.user.user_id,
				},
				disabledObj:{
								"rescue_title_isDisabled": false,
										"animal_number_isDisabled": false,
										"animal_type_isDisabled": false,
										"animal_age_isDisabled": false,
										"animal_gender_isDisabled": false,
										"health_status_isDisabled": false,
										"whether_relatives_isDisabled": false,
										"discovery_time_isDisabled": false,
										"discovery_location_isDisabled": false,
										"ordinary_user_isDisabled": false,
										"user_name_isDisabled": false,
										"user_phone_isDisabled": false,
										"volunteer_users_isDisabled": false,
										"completion_date_isDisabled": false,
					          			"number_of_rescues_isDisabled": false,
										"task_status_isDisabled": false,
										"service_duration_isDisabled": false,
										"service_records_isDisabled": false,
										},

																																																																						// 用户列表
				list_user_ordinary_user: [],
																												// 用户列表
				list_user_volunteer_users: [],
																														// 任务状态选项列表
				list_task_status: ['已出发','正在救助','已送医院'],
																					

																					}
		},
		computed: {
			aiForm() {
				let form = {
																																																																																																																																																																																
				};
				return form;
			},
																						},
		methods: {
																		
																					openPreview(file) {
			    window.open(file.url)
			},
		
	
					
	
					
	
					
	
					
	
					
	
					
	
					
	
					
	
					
	
				/**
			 * 获取普通用户用户列表
			 */
			async get_list_user_ordinary_user() {
                var json = await this.$get("~/api/user/get_list?user_group=普通用户");
                if(json.result && json.result.list){
                    this.list_user_ordinary_user = json.result.list;
                }
                else if(json.error){
                    console.error(json.error);
                }
			},
					get_user_ordinary_user(id){
				var obj = this.list_user_ordinary_user.getObj({"user_id":id});
				var ret = "";
				if(obj){
					if(obj.nickname){
						ret = obj.nickname;}
					else{
						ret = obj.username;
					}
				}
				return ret;
			},
					
	
					
	
					
	
				/**
			 * 获取 志愿用户用户列表
			 */
			async get_list_user_volunteer_users() {
                var json = await this.$get("~/api/user/get_list?user_group= 志愿用户");
                if(json.result && json.result.list){
                    this.list_user_volunteer_users = json.result.list;
                }
                else if(json.error){
                    console.error(json.error);
                }
			},
					get_user_volunteer_users(id){
				var obj = this.list_user_volunteer_users.getObj({"user_id":id});
				var ret = "";
				if(obj){
					if(obj.nickname){
						ret = obj.nickname;}
					else{
						ret = obj.username;
					}
				}
				return ret;
			},
					
	
					
	
					
	
					
	
					
	
					// 自动计算精度处理
		toFixed: function(num){
			if (!isNaN(num)) {
				return ((num + '').indexOf('.') == -1) ? num : num.toFixed(2);
			}
		},

			/**
			 * 获取对象之前
			 * @param {Object} param
			 */
			get_obj_before(param) {
				var form = "";
																																								// 获取缓存数据附加
					form = $.db.get("form");
													$.push(this.form ,form);
																	
				if(this.form && form){
					Object.keys(this.form).forEach(key => {
						Object.keys(form).forEach(dbKey => {
							// if(dbKey === "charging_standard"){
							// 	this.form['charging_rules'] = form[dbKey];
							// 	this.disabledObj['charging_rules_isDisabled'] = true;
							// };
							if(key === dbKey){
								this.disabledObj[key+'_isDisabled'] = true;
								this.form[key] = form[dbKey]
							}
							if(dbKey === "source_table"){
								this.form['source_table'] = form[dbKey];
							}
							if(dbKey === "source_id"){
								this.form['source_id'] = form[dbKey];
							}
							if(dbKey === "source_user_id"){
								this.form['source_user_id'] = form[dbKey];
							}
						})
					})
				}
								        if (this.form["discovery_time"] && JSON.stringify(this.form["discovery_time"]).indexOf("-")===-1){
          this.form["discovery_time"] = this.$toTime(parseInt(this.form["discovery_time"]),"yyyy-MM-dd")
        }
							        if (this.form["completion_date"] && JSON.stringify(this.form["completion_date"]).indexOf("-")===-1){
          this.form["completion_date"] = this.$toTime(parseInt(this.form["completion_date"]),"yyyy-MM-dd")
        }
									$.db.del("form");

				return param;
			},

			/**
			 * 获取对象之后
			 * @param {Object} json
			 * @param {Object} func
			 */
			async get_obj_after(json, func){
				if (json.result && json.result.obj) {
					const obj = json.result.obj;
				}
																																																														if(this.form["discovery_time"]=="0000-00-00"){
				  this.form["discovery_time"] = null;
				}
				if(parseInt(this.form["discovery_time"]) > 9999){
					this.form["discovery_time"] = this.$toTime(parseInt(this.form["discovery_time"]),"yyyy-MM-dd")
				}
																																																					if(this.form["completion_date"]=="0000-00-00"){
				  this.form["completion_date"] = null;
				}
				if(parseInt(this.form["completion_date"]) > 9999){
					this.form["completion_date"] = this.$toTime(parseInt(this.form["completion_date"]),"yyyy-MM-dd")
				}
																																							
			},

																																																																																																																																										async submit(param, func){
								if (!param) {
					param = this.form;
				}
				if(!this.form.task_status_id){
					param.create_by = this.$store.state.user.user_id;
				}
																				var pm = this.events("submit_before", Object.assign({}, param)) || param;
				var msg = await this.events("submit_check", pm);
				var ret;

			
				if (msg) {
					this.$toast(msg, 'danger');
				} else {
																																																																																																																																														let submitForm = JSON.parse(JSON.stringify(pm));
								ret = this.events("submit_main", submitForm, func);
				}
				return ret;
			},
					async submit_after(json, func) {
						let path = this.$route.fullPath
						let skip_Path  = path.replace('/view','/table')
								if(!this.form.task_status_id){
						  		  							  		  							  		  							  		  							  		  							  		  																				  		  																																						  		  																											  		  							  		  							  		  							  		  																				  		  							  		  							  		  														let message_inform = {
								title: '任务状态',
								type: '消息',
								content: this.$store.state.user.username + '-' + this.$store.state.user.nickname + '提交了一条任务状态数据',
								state: 1,
								user_id:'9999'
							}
							this.$post("~/api/message_inform/add",message_inform)
									setTimeout(() => {
								this.$router.push(skip_Path);
							}, 1000);
						}else{
							this.$router.push(skip_Path);
						}
					},
			
			/**
			 * 提交前验证事件
			 * @param {Object} 请求参数
			 * @return {String} 验证成功返回null, 失败返回错误提示
			 */
						async submit_check(param) {
					
																																																																																																		if (!param.discovery_time){
					return "发现时间不能为空";
				}
																																																																																				if (!param.completion_date){
					return "完成日期不能为空";
				}
																																																																							let service_records_SensitiveWords = await this.filterSensitiveWords(param.service_records)
				if(service_records_SensitiveWords.length > 0){
					return '服务记录中包含敏感词: ' + service_records_SensitiveWords.join(',')
				}
											return null;
			},

			is_view(){
				// var bl = this.user_group == "管理员";
				var bl = false;

				if(!bl){
					bl = this.$check_action('/task_status/table','add');
					console.log(bl ? "你有表格添加权限视作有添加权限" : "你没有表格添加权限");
				}
				if(!bl){
					bl = this.$check_action('/task_status/table','set');
					console.log(bl ? "你有表格添加权限视作有修改权限" : "你没有表格修改权限");
				}
				if(!bl){
					bl = this.$check_action('/task_status/view','add');
					console.log(bl ? "你有视图添加权限视作有添加权限" : "你没有视图添加权限");
				}
				if(!bl){
					bl = this.$check_action('/task_status/view','set');
					console.log(bl ? "你有视图修改权限视作有修改权限" : "你没有视图修改权限");
				}
				if(!bl){
					bl = this.$check_action('/task_status/view','get');
					console.log(bl ? "你有视图查询权限视作有查询权限" : "你没有视图查询权限");
				}

				console.log(bl ? "具有当前页面的查看权，请注意这不代表你有字段的查看权" : "无权查看当前页，请注意即便有字段查询权限没有页面查询权限也不行");

				return bl;
			},
			/**
			 * 上传文件
			 * @param {Object} param
			 */
			uploadimg(param) {
				this.uploadFile(param.file, "avatar");
			},
			handlePictureCardPreview(file) {
				this.previewImageUrl = file.url;
				this.previewVisible = true;
			},
			uploadExceed() {
				this.$message({
					message: "最多可设置5张主图",
					type: "warning",
				});
			},
																																																																																													},
		created() {
																																									this.get_list_user_ordinary_user();
																		this.get_list_user_volunteer_users();
																	if(!this.query.task_status_id){
			this.form["task_status"] = this.list_task_status[0];
		}
												},
	}
</script>

<style scoped>
	.avatar-uploader .el-upload {
		border: 1px dashed #d9d9d9;
		border-radius: 6px;
		cursor: pointer;
		position: relative;
		overflow: hidden;
	}

	.avatar-uploader .el-upload:hover {
		border-color: #409EFF;
	}

	.avatar-uploader-icon {
		font-size: 28px;
		color: #8c939d;
		width: 178px;
		height: 178px;
		line-height: 178px;
		text-align: center;
	}

	.avatar {
		width: 178px;
		height: 178px;
		display: block;
	}
	
	.img_multiple{
		overflow: hidden;
	}
	.img_multiple .img_block{
		float: left;
		margin-right: 5px;
		margin-bottom: 5px;
		position: relative;
	}
	.img_multiple .img_block img{
		height: 100px;
		width: auto;
	}
	.img_multiple .img_del{
		position: absolute;
		top: 5px;
		right: 5px;
		width: 20px;
		height: 20px;
		background: #0000008a;
		color: #fff;
		line-height: 20px;
		text-align: center;
		border-radius: 100%;
		cursor: pointer;
	}
	.mul-upload-container{
		display: flex;
	}
	.mul-upload-container .el-form-item__content{
		margin-left: 0 !important;
	}
	.upload-container.hide-upload .el-upload--picture-card {
		display: none;
	}
	.el-upload--picture-card{
		width: 180px;
    	height: 180px;
		line-height: 180px;
	}





	.check-item-list {
		width: 100%;
	}
	.check-item-list .check-item-li .check-item {
		width: 100%;
		height: 70px;
		display: flex;
		flex-direction: row;
		align-items: center;
		padding: 0 10px;
		box-sizing: border-box;
		background-color: #fff;
		line-height: 100%;
		position: relative;
		margin: 10px 0;
		border: 1px solid #000;
	}
	.check-item-list .check-item-li .check-item .image-container {
		display: block;
		width: 50px;
		height: 50px;
	}
	.check-item-list .check-item-li .check-item .check-item-title {
		width: 60%;
		margin-left: 10px;
	}
	.check-item-list .check-item-li .check-item .check-item-title > p:nth-child(1) {
		font-weight: bold;
		margin-bottom: 10px;
		text-align: left;
		font-size: 16px;
	}
	.check-item-list .check-item-li .check-item .check-item-title > p:nth-child(2) {
		width: 100%;
		overflow: hidden;
		text-overflow: ellipsis;
		white-space: nowrap;
	}
	.check-item-list .check-item-li .check-item .check-item-btn {
		margin-left: auto;
		display: flex;
		flex-direction: row;
		align-items: center;
	}
	.check-item-list .check-item-li .check-item-form {
		width: 100%;
		background-color: #fff;
		margin-top: 10px;
		padding: 10px 0;
		box-sizing: border-box;
	}
	.check-item-list .check-item-li .check-item-form form {
		margin: 0 auto !important;
	}
	.check-item-list .check-item-li .check-item-form form .el-form-item {
		margin-bottom: 15px;
	}
	.check-item-list .check-item-li .check-item-complete {
		border: 1px solid #409eff;
		overflow: hidden;
	}
	.check-item-list .check-item-li .check-item-complete:before {
		content: "";
		position: absolute;
		right: 0;
		top: 0;
		border: 15px solid #409eff;
		border-bottom-color: transparent;
		border-left-color: transparent;
	}
	.check-item-list .check-item-li .check-item-complete:after {
		content: "";
		width: 8px;
		height: 4px;
		position: absolute;
		right: 3px;
		top: 3px;
		border: 2px solid #fff;
		border-bottom-color: transparent;
		border-left-color: transparent;
		transform: rotate(135deg);
	}
	.ccc {
		color: #ccc;
	}
	.image-slot {
		width: 100%;
		height: 100%;
		display: flex;
		justify-content: center;
		align-items: center;
		color: #ccc;
		font-size: 24px;
	}
</style>

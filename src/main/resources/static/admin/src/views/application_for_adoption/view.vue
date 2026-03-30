<template>
	<el-main class="bg edit_wrap comtable_e">
		<el-form ref="form" :model="form" status-icon label-width="120px" v-if="is_view()">
		<el-row class="row_ce"> 
												<el-col v-if="$check_field('get','animal_name') || $check_field('add','animal_name') || $check_field('set','animal_name')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="动物名称" prop="animal_name">
															<el-input id="animal_name" v-model="form['animal_name']" placeholder="请输入动物名称"
							  v-if="(form['application_for_adoption_id'] && $check_field('set','animal_name')) || (!form['application_for_adoption_id'] && $check_field('add','animal_name'))" :disabled="disabledObj['animal_name_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','animal_name')">
						{{form['animal_name']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','animal_breed') || $check_field('add','animal_breed') || $check_field('set','animal_breed')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="动物品种" prop="animal_breed">
															<el-input id="animal_breed" v-model="form['animal_breed']" placeholder="请输入动物品种"
							  v-if="(form['application_for_adoption_id'] && $check_field('set','animal_breed')) || (!form['application_for_adoption_id'] && $check_field('add','animal_breed'))" :disabled="disabledObj['animal_breed_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','animal_breed')">
						{{form['animal_breed']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','pet_type') || $check_field('add','pet_type') || $check_field('set','pet_type')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="动物类型" prop="pet_type">
															<el-input id="pet_type" v-model="form['pet_type']" placeholder="请输入动物类型"
							  v-if="(form['application_for_adoption_id'] && $check_field('set','pet_type')) || (!form['application_for_adoption_id'] && $check_field('add','pet_type'))" :disabled="disabledObj['pet_type_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','pet_type')">
						{{form['pet_type']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','animal_age') || $check_field('add','animal_age') || $check_field('set','animal_age')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="动物年龄" prop="animal_age">
															<el-input id="animal_age" v-model="form['animal_age']" placeholder="请输入动物年龄"
							  v-if="(form['application_for_adoption_id'] && $check_field('set','animal_age')) || (!form['application_for_adoption_id'] && $check_field('add','animal_age'))" :disabled="disabledObj['animal_age_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','animal_age')">
						{{form['animal_age']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','animal_gender') || $check_field('add','animal_gender') || $check_field('set','animal_gender')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="动物性别" prop="animal_gender">
															<el-input id="animal_gender" v-model="form['animal_gender']" placeholder="请输入动物性别"
							  v-if="(form['application_for_adoption_id'] && $check_field('set','animal_gender')) || (!form['application_for_adoption_id'] && $check_field('add','animal_gender'))" :disabled="disabledObj['animal_gender_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','animal_gender')">
						{{form['animal_gender']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','ordinary_user') || $check_field('add','ordinary_user') || $check_field('set','ordinary_user')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="普通用户" prop="ordinary_user">
																					<div v-if="user_group !== '管理员'">
							{{ get_user_session_ordinary_user(form['ordinary_user']) }}
							<el-select v-if="(form['application_for_adoption_id'] && $check_field('set','ordinary_user')) || (!form['application_for_adoption_id'] && $check_field('add','ordinary_user'))" id="ordinary_user" v-model="form['ordinary_user']" :disabled="disabledObj['ordinary_user_isDisabled']">
								<el-option v-for="o in list_user_ordinary_user" :key="o['username']" :label="o['nickname'] + '-' + o['username']"
										   :value="o['user_id']">
								</el-option>
							</el-select>
							<el-select v-else-if="$check_field('get','ordinary_user')" id="ordinary_user" v-model="form['ordinary_user']" :disabled="true">
								<el-option v-for="o in list_user_ordinary_user" :key="o['username']" :label="o['nickname'] + '-' + o['username']"
										   :value="o['user_id']">
								</el-option>
							</el-select>
						</div>
						<el-select v-else id="ordinary_user" v-model="form['ordinary_user']" :disabled="disabledObj['ordinary_user_isDisabled']">
							<el-option v-for="o in list_user_ordinary_user" :key="o['username']" :label="o['nickname'] + '-' + o['username']"
									   :value="o['user_id']">
							</el-option>
						</el-select>
																			</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','user_name') || $check_field('add','user_name') || $check_field('set','user_name')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="用户姓名" prop="user_name">
															<el-input id="user_name" v-model="form['user_name']" placeholder="请输入用户姓名"
							  v-if="(form['application_for_adoption_id'] && $check_field('set','user_name')) || (!form['application_for_adoption_id'] && $check_field('add','user_name'))" :disabled="disabledObj['user_name_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','user_name')">
						{{form['user_name']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','user_phone') || $check_field('add','user_phone') || $check_field('set','user_phone')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="用户电话" prop="user_phone">
															<el-input id="user_phone" v-model="form['user_phone']" placeholder="请输入用户电话"
							  v-if="(form['application_for_adoption_id'] && $check_field('set','user_phone')) || (!form['application_for_adoption_id'] && $check_field('add','user_phone'))" :disabled="disabledObj['user_phone_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','user_phone')">
						{{form['user_phone']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','qualification_for_adoption') || $check_field('add','qualification_for_adoption') || $check_field('set','qualification_for_adoption')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="领养资质" prop="qualification_for_adoption">
															<div v-if="disabledObj['qualification_for_adoption_isDisabled']">
						<div v-if="$check_field('get','qualification_for_adoption')">
							<el-button type="primary" @click="$download($fullUrl(form['qualification_for_adoption']),form['qualification_for_adoption'])">下载<i
									class="el-icon-download el-icon--right"></i></el-button>
						</div>
					</div>
					<div v-else>
						<el-upload v-if="(form['application_for_adoption_id'] && $check_field('set','qualification_for_adoption')) || (!form['application_for_adoption_id'] && $check_field('add','qualification_for_adoption'))":file-list="qualification_for_adoption_FileList" :on-preview="openPreview" :on-remove="qualification_for_adoptionRemove" class="upload-demo" drag
								   action="" style="max-width: 300px;width: 100%;" :http-request="upload_qualification_for_adoption" :limit="1" accept="">
							<i class="el-icon-upload"></i>
							<div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
						</el-upload>
						<div v-else-if="$check_field('get','qualification_for_adoption')">
							<el-button type="primary" @click="$download($fullUrl(form['qualification_for_adoption']),form['qualification_for_adoption'])">下载<i
									class="el-icon-download el-icon--right"></i></el-button>
						</div>
					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','application_date') || $check_field('add','application_date') || $check_field('set','application_date')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="申请日期" prop="application_date">
											<el-date-picker :disabled="disabledObj['application_date_isDisabled']" v-if="(form['application_for_adoption_id'] && $check_field('set','application_date')) || (!form['application_for_adoption_id'] && $check_field('add','application_date'))" id="application_date"
						v-model="form['application_date']" type="date" placeholder="选择日期" value-format="yyyy-MM-dd">
					</el-date-picker>
					<div v-else-if="$check_field('get','application_date')">{{form['application_date']}}</div>
										</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','number_of_adoption') || $check_field('add','number_of_adoption') || $check_field('set','number_of_adoption')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="领养次数" prop="number_of_adoption">
											<el-select id="number_of_adoption" v-model="form['number_of_adoption']"
						v-if="(form['application_for_adoption_id'] && $check_field('set','number_of_adoption')) || (!form['application_for_adoption_id'] && $check_field('add','number_of_adoption'))">
						<el-option v-for="o in list_number_of_adoption" :key="o" :label="o" :value="o">
						</el-option>
					</el-select>
					<div v-else-if="$check_field('get','number_of_adoption')">{{form['number_of_adoption']}}</div>
										</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','adoption_remarks') || $check_field('add','adoption_remarks') || $check_field('set','adoption_remarks')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="领养备注" prop="adoption_remarks">
											<el-input type="textarea" id="adoption_remarks" v-model="form['adoption_remarks']" placeholder="请输入领养备注"
						v-if="(form['application_for_adoption_id'] && $check_field('set','adoption_remarks')) || (!form['application_for_adoption_id'] && $check_field('add','adoption_remarks'))" :disabled="disabledObj['adoption_remarks_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','adoption_remarks')">{{form['adoption_remarks']}}</div>
										</el-form-item>
			</el-col>
											<el-col :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
				<el-form-item label="审核状态" prop="examine_state">
					<el-select id="examine_state" v-model="form['examine_state']"
						v-if="(form['examine_state'] && $check_examine()) || (!form['examine_state'] && $check_examine())" :disabled="true">
						<el-option key="未审核" label="未审核" value="未审核"></el-option>
						<el-option key="已通过" label="已通过" value="已通过"></el-option>
						<el-option key="未通过" label="未通过" value="未通过"></el-option>
					</el-select>
					<div v-else>{{form["examine_state"]}}</div>
				</el-form-item>
			</el-col>
					<el-col :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
				<el-form-item label="审核回复" prop="examine_reply">
					<el-input id="examine_reply" v-model="form['examine_reply']" placeholder="请输入审核回复"
						v-if="(form['examine_reply'] && $check_examine()) || (!form['examine_reply'] && $check_examine())" :disabled="true"></el-input>
					<div v-else>{{form["examine_reply"]}}</div>
				</el-form-item>
			</el-col>
	
	
	
	
		
		
						<el-col :xs="24" :sm="12" :lg="8" class="el_form_item_warp" v-if="!form['source_user_id'] && 0 > 0">
			  <el-form-item label="回访限次">
				<el-input id="limit_times" v-model="form['adoption_return_visit_limit_times']" placeholder="回访限制次数，0为不限"
						  v-if="$check_option('/application_for_adoption/view','can_limits')"
				></el-input>
				<div v-else-if="$check_action('/application_for_adoption/view','get')" v-html="form['adoption_return_visit_limit_times']"></div>
			  </el-form-item>
			</el-col>
			
	
	
		
		
		
		</el-row>
					<el-col :xs="24" :sm="12" :lg="8" class="el_form_btn_warp">
				<el-form-item v-if="$check_action('/application_for_adoption/view','set') || $check_action('/application_for_adoption/view','add')">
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
				field: "application_for_adoption_id",
				url_add: "~/api/application_for_adoption/add?",
				url_set: "~/api/application_for_adoption/set?",
				url_get_obj: "~/api/application_for_adoption/get_obj?",
				url_get_list: "~/api/application_for_adoption/get_list?",
				url_upload: "~/api/application_for_adoption/upload?",

				query: {
					"application_for_adoption_id": 0,
					like: 0,
				},

				form: {
								"animal_name":  '', // 动物名称
										"animal_breed":  '', // 动物品种
										"pet_type":  '', // 动物类型
										"animal_age":  '', // 动物年龄
										"animal_gender":  '', // 动物性别
										"ordinary_user": 0, // 普通用户
										"user_name":  '', // 用户姓名
										"user_phone":  '', // 用户电话
										"qualification_for_adoption":  '', // 领养资质
										"application_date":  '', // 申请日期
										"number_of_adoption":  '', // 领养次数
										"adoption_remarks":  '', // 领养备注
										"examine_state": "未审核",
							"examine_reply": "",
							"application_for_adoption_id": 0, // ID
													"adoption_return_visit_limit_times": 0, // 回访限制次数
															"create_by": this.$store.state.user.user_id,
				},
				disabledObj:{
								"animal_name_isDisabled": false,
										"animal_breed_isDisabled": false,
										"pet_type_isDisabled": false,
										"animal_age_isDisabled": false,
										"animal_gender_isDisabled": false,
										"ordinary_user_isDisabled": false,
										"user_name_isDisabled": false,
										"user_phone_isDisabled": false,
										"qualification_for_adoption_isDisabled": false,
										"application_date_isDisabled": false,
										"number_of_adoption_isDisabled": false,
										"adoption_remarks_isDisabled": false,
										},

																																										// 用户列表
				list_user_ordinary_user: [],
						// 用户组
				group_user_ordinary_user: "",
																											qualification_for_adoption_FileList: [],
																						// 领养次数选项列表
				list_number_of_adoption: ['1'],
														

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
					/**
			 * 获取普通用户用户组
			 */
			async get_group_user_ordinary_user() {
							this.form["ordinary_user"] = this.user.user_id;
							var json = await this.$get("~/api/user_group/get_obj?name=普通用户");
				if(json.result && json.result.obj){
					this.group_user_ordinary_user = json.result.obj;
				}
				else if(json.error){
					console.error(json.error);
				}
			},
			get_user_session_ordinary_user(id){
				var _this = this;
				var user_id = {"user_id":id}
				var url = "~/api/"+_this.group_user_ordinary_user.source_table+"/get_obj?"
				this.$get(url, user_id, function(res) {
					if (res.result && res.result.obj) {
						var arr = []
						for (let key in res.result.obj) {
							arr.push(key)
						}
						var arrForm = []
									for (let key in _this.form) {
							arrForm.push(key)
						}
												_this.form["ordinary_user"] = id
									_this.disabledObj['ordinary_user' + '_isDisabled'] = true
						for (var i=0;i<arr.length;i++){
						  if (arr[i]!=='examine_state' && arr[i]!=='examine_reply') {
							for (var j = 0; j < arrForm.length; j++) {
							  if (arr[i] === arrForm[j]) {
								if (arr[i] !== "ordinary_user" && arr[i] !== "create_by") {
			                      _this.form[arrForm[j]] = res.result.obj[arr[i]]
			                      _this.disabledObj[arrForm[j] + '_isDisabled'] = true
								  break;
								} else {
								  _this.disabledObj[arrForm[j] + '_isDisabled'] = true
								}
							  }
							}
						  }
						}
					}
				});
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
			 * 上传领养资质
			 * @param {Object} param 文件参数
			 */
			upload_qualification_for_adoption(param){
									this.uploadFile(param.file, "qualification_for_adoption");
								},
					qualification_for_adoptionRemove() {
			  this.qualification_for_adoption_FileList = []
							  this.form.qualification_for_adoption = ""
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
									if(form != null){
						if("examine_state" in form){
							delete form.examine_state
						}
											if("examine_reply" in form){
							delete form.examine_reply
						}
										}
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
										        if (this.form["application_date"] && JSON.stringify(this.form["application_date"]).indexOf("-")===-1){
          this.form["application_date"] = this.$toTime(parseInt(this.form["application_date"]),"yyyy-MM-dd")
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
																																																																								if (this.form["qualification_for_adoption"]) {
					this.qualification_for_adoption_FileList = []
					this.qualification_for_adoption_FileList = [
					  {
						url: this.$fullUrl(this.form['qualification_for_adoption']),
						name: this.form['qualification_for_adoption'],
					  },
					];
				}
											if(this.form["application_date"]=="0000-00-00"){
				  this.form["application_date"] = null;
				}
				if(parseInt(this.form["application_date"]) > 9999){
					this.form["application_date"] = this.$toTime(parseInt(this.form["application_date"]),"yyyy-MM-dd")
				}
																							
			},

																																																																																																async submit(param, func){
								if (!param) {
					param = this.form;
				}
				if(!this.form.application_for_adoption_id){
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
								if(!this.form.application_for_adoption_id){
						  		  							  		  							  		  							  		  							  		  							  		  																				  		  																				  		  																											  		  							  		  							  		  							  		  																				  		  							  		  							  		  														let message_inform = {
								title: '领养申请',
								type: '消息',
								content: this.$store.state.user.username + '-' + this.$store.state.user.nickname + '提交了一条领养申请数据',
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
					
																																																																																																																												if (!param.application_date){
					return "申请日期不能为空";
				}
																																													let adoption_remarks_SensitiveWords = await this.filterSensitiveWords(param.adoption_remarks)
				if(adoption_remarks_SensitiveWords.length > 0){
					return '领养备注中包含敏感词: ' + adoption_remarks_SensitiveWords.join(',')
				}
											return null;
			},

			is_view(){
				// var bl = this.user_group == "管理员";
				var bl = false;

				if(!bl){
					bl = this.$check_action('/application_for_adoption/table','add');
					console.log(bl ? "你有表格添加权限视作有添加权限" : "你没有表格添加权限");
				}
				if(!bl){
					bl = this.$check_action('/application_for_adoption/table','set');
					console.log(bl ? "你有表格添加权限视作有修改权限" : "你没有表格修改权限");
				}
				if(!bl){
					bl = this.$check_action('/application_for_adoption/view','add');
					console.log(bl ? "你有视图添加权限视作有添加权限" : "你没有视图添加权限");
				}
				if(!bl){
					bl = this.$check_action('/application_for_adoption/view','set');
					console.log(bl ? "你有视图修改权限视作有修改权限" : "你没有视图修改权限");
				}
				if(!bl){
					bl = this.$check_action('/application_for_adoption/view','get');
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
					this.get_group_user_ordinary_user();
																									if(!this.query.application_for_adoption_id){
			this.form["number_of_adoption"] = this.list_number_of_adoption[0];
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

<template>
	<el-main class="bg edit_wrap comtable_e">
		<el-form ref="form" :model="form" status-icon label-width="120px" v-if="is_view()">
		<el-row class="row_ce"> 
												<el-col v-if="$check_field('get','rescue_title') || $check_field('add','rescue_title') || $check_field('set','rescue_title')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="救助标题" prop="rescue_title">
															<el-input id="rescue_title" v-model="form['rescue_title']" placeholder="请输入救助标题"
							  v-if="(form['treatment_record_id'] && $check_field('set','rescue_title')) || (!form['treatment_record_id'] && $check_field('add','rescue_title'))" :disabled="disabledObj['rescue_title_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','rescue_title')">
						{{form['rescue_title']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','animal_number') || $check_field('add','animal_number') || $check_field('set','animal_number')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="动物编号" prop="animal_number">
															<el-input id="animal_number" v-model="form['animal_number']" placeholder="请输入动物编号"
							  v-if="(form['treatment_record_id'] && $check_field('set','animal_number')) || (!form['treatment_record_id'] && $check_field('add','animal_number'))" :disabled="disabledObj['animal_number_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','animal_number')">
						{{form['animal_number']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','animal_age') || $check_field('add','animal_age') || $check_field('set','animal_age')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="动物年龄" prop="animal_age">
															<el-input id="animal_age" v-model="form['animal_age']" placeholder="请输入动物年龄"
							  v-if="(form['treatment_record_id'] && $check_field('set','animal_age')) || (!form['treatment_record_id'] && $check_field('add','animal_age'))" :disabled="disabledObj['animal_age_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','animal_age')">
						{{form['animal_age']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','discovery_time') || $check_field('add','discovery_time') || $check_field('set','discovery_time')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="发现时间" prop="discovery_time">
											<el-date-picker :disabled="disabledObj['discovery_time_isDisabled']" v-if="(form['treatment_record_id'] && $check_field('set','discovery_time')) || (!form['treatment_record_id'] && $check_field('add','discovery_time'))" id="discovery_time"
						v-model="form['discovery_time']" type="date" placeholder="选择日期" value-format="yyyy-MM-dd">
					</el-date-picker>
					<div v-else-if="$check_field('get','discovery_time')">{{form['discovery_time']}}</div>
										</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','discovery_location') || $check_field('add','discovery_location') || $check_field('set','discovery_location')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="发现地点" prop="discovery_location">
															<el-input id="discovery_location" v-model="form['discovery_location']" placeholder="请输入发现地点"
							  v-if="(form['treatment_record_id'] && $check_field('set','discovery_location')) || (!form['treatment_record_id'] && $check_field('add','discovery_location'))" :disabled="disabledObj['discovery_location_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','discovery_location')">
						{{form['discovery_location']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','ordinary_user') || $check_field('add','ordinary_user') || $check_field('set','ordinary_user')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="普通用户" prop="ordinary_user">
																<el-select v-if="(form['treatment_record_id'] && $check_field('set','ordinary_user')) || (!form['treatment_record_id'] && $check_field('add','ordinary_user'))" id="ordinary_user" v-model="form['ordinary_user']" :disabled="disabledObj['ordinary_user_isDisabled']">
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
							  v-if="(form['treatment_record_id'] && $check_field('set','user_name')) || (!form['treatment_record_id'] && $check_field('add','user_name'))" :disabled="disabledObj['user_name_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','user_name')">
						{{form['user_name']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','volunteer_users') || $check_field('add','volunteer_users') || $check_field('set','volunteer_users')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="志愿用户" prop="volunteer_users">
																<el-select v-if="(form['treatment_record_id'] && $check_field('set','volunteer_users')) || (!form['treatment_record_id'] && $check_field('add','volunteer_users'))" id="volunteer_users" v-model="form['volunteer_users']" :disabled="disabledObj['volunteer_users_isDisabled']">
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
																<el-col v-if="$check_field('get','hospitals') || $check_field('add','hospitals') || $check_field('set','hospitals')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="接诊医院" prop="hospitals">
															<el-input id="hospitals" v-model="form['hospitals']" placeholder="请输入接诊医院"
							  v-if="(form['treatment_record_id'] && $check_field('set','hospitals')) || (!form['treatment_record_id'] && $check_field('add','hospitals'))" :disabled="disabledObj['hospitals_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','hospitals')">
						{{form['hospitals']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','medical_expenses') || $check_field('add','medical_expenses') || $check_field('set','medical_expenses')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="医疗费用" prop="medical_expenses">
											<el-input-number id="medical_expenses" v-model.number="form['medical_expenses']"
						v-if="(form['treatment_record_id'] && $check_field('set','medical_expenses')) || (!form['treatment_record_id'] && $check_field('add','medical_expenses'))" :disabled="disabledObj['medical_expenses_isDisabled']"></el-input-number>
					<span v-else-if="$check_field('get','medical_expenses')">{{form['medical_expenses']}}</span>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','treatment_plan') || $check_field('add','treatment_plan') || $check_field('set','treatment_plan')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="治疗方案" prop="treatment_plan">
															<div v-if="disabledObj['treatment_plan_isDisabled']">
						<div v-if="$check_field('get','treatment_plan')">
							<el-button type="primary" @click="$download($fullUrl(form['treatment_plan']),form['treatment_plan'])">下载<i
									class="el-icon-download el-icon--right"></i></el-button>
						</div>
					</div>
					<div v-else>
						<el-upload v-if="(form['treatment_record_id'] && $check_field('set','treatment_plan')) || (!form['treatment_record_id'] && $check_field('add','treatment_plan'))":file-list="treatment_plan_FileList" :on-preview="openPreview" :on-remove="treatment_planRemove" class="upload-demo" drag
								   action="" style="max-width: 300px;width: 100%;" :http-request="upload_treatment_plan" :limit="1" accept="">
							<i class="el-icon-upload"></i>
							<div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
						</el-upload>
						<div v-else-if="$check_field('get','treatment_plan')">
							<el-button type="primary" @click="$download($fullUrl(form['treatment_plan']),form['treatment_plan'])">下载<i
									class="el-icon-download el-icon--right"></i></el-button>
						</div>
					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','rehabilitation_progress') || $check_field('add','rehabilitation_progress') || $check_field('set','rehabilitation_progress')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="康复进度" prop="rehabilitation_progress">
															<el-input id="rehabilitation_progress" v-model="form['rehabilitation_progress']" placeholder="请输入康复进度"
							  v-if="(form['treatment_record_id'] && $check_field('set','rehabilitation_progress')) || (!form['treatment_record_id'] && $check_field('add','rehabilitation_progress'))" :disabled="disabledObj['rehabilitation_progress_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','rehabilitation_progress')">
						{{form['rehabilitation_progress']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','health_status') || $check_field('add','health_status') || $check_field('set','health_status')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="健康状态" prop="health_status">
															<el-input id="health_status" v-model="form['health_status']" placeholder="请输入健康状态"
							  v-if="(form['treatment_record_id'] && $check_field('set','health_status')) || (!form['treatment_record_id'] && $check_field('add','health_status'))" :disabled="disabledObj['health_status_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','health_status')">
						{{form['health_status']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','diagnostic_results') || $check_field('add','diagnostic_results') || $check_field('set','diagnostic_results')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="诊断结果" prop="diagnostic_results">
											<el-input type="textarea" id="diagnostic_results" v-model="form['diagnostic_results']" placeholder="请输入诊断结果"
						v-if="(form['treatment_record_id'] && $check_field('set','diagnostic_results')) || (!form['treatment_record_id'] && $check_field('add','diagnostic_results'))" :disabled="disabledObj['diagnostic_results_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','diagnostic_results')">{{form['diagnostic_results']}}</div>
										</el-form-item>
			</el-col>
									
	
	
	
		
		
	
	
	
		
		
		
		</el-row>
					<el-col :xs="24" :sm="12" :lg="8" class="el_form_btn_warp">
				<el-form-item v-if="$check_action('/treatment_record/view','set') || $check_action('/treatment_record/view','add')">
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
				field: "treatment_record_id",
				url_add: "~/api/treatment_record/add?",
				url_set: "~/api/treatment_record/set?",
				url_get_obj: "~/api/treatment_record/get_obj?",
				url_get_list: "~/api/treatment_record/get_list?",
				url_upload: "~/api/treatment_record/upload?",

				query: {
					"treatment_record_id": 0,
					like: 0,
				},

				form: {
								"rescue_title":  '', // 救助标题
										"animal_number":  '', // 动物编号
										"animal_age":  '', // 动物年龄
										"discovery_time":  '', // 发现时间
										"discovery_location":  '', // 发现地点
										"ordinary_user": 0, // 普通用户
										"user_name":  '', // 用户姓名
										"volunteer_users": 0, // 志愿用户
										"hospitals":  '', // 接诊医院
										"medical_expenses":  0, // 医疗费用
										"treatment_plan":  '', // 治疗方案
										"rehabilitation_progress":  '', // 康复进度
										"health_status":  '', // 健康状态
										"diagnostic_results":  '', // 诊断结果
												"treatment_record_id": 0, // ID
																		"create_by": this.$store.state.user.user_id,
				},
				disabledObj:{
								"rescue_title_isDisabled": false,
										"animal_number_isDisabled": false,
										"animal_age_isDisabled": false,
										"discovery_time_isDisabled": false,
										"discovery_location_isDisabled": false,
										"ordinary_user_isDisabled": false,
										"user_name_isDisabled": false,
										"volunteer_users_isDisabled": false,
										"hospitals_isDisabled": false,
					          			"medical_expenses_isDisabled": false,
										"treatment_plan_isDisabled": false,
										"rehabilitation_progress_isDisabled": false,
										"health_status_isDisabled": false,
										"diagnostic_results_isDisabled": false,
										},

																																										// 用户列表
				list_user_ordinary_user: [],
																					// 用户列表
				list_user_volunteer_users: [],
																											treatment_plan_FileList: [],
																											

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
					
	
					
	
							/**
			 * 上传治疗方案
			 * @param {Object} param 文件参数
			 */
			upload_treatment_plan(param){
									this.uploadFile(param.file, "treatment_plan");
								},
					treatment_planRemove() {
			  this.treatment_plan_FileList = []
							  this.form.treatment_plan = ""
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
																																																															if (this.form["treatment_plan"]) {
					this.treatment_plan_FileList = []
					this.treatment_plan_FileList = [
					  {
						url: this.$fullUrl(this.form['treatment_plan']),
						name: this.form['treatment_plan'],
					  },
					];
				}
																													
			},

																																																																																																														async submit(param, func){
								if (!param) {
					param = this.form;
				}
				if(!this.form.treatment_record_id){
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
								if(!this.form.treatment_record_id){
						  		  							  		  							  		  							  		  							  		  							  		  																				  		  																				  		  																																													  		  							  		  							  		  							  		  																				  		  							  		  							  		  														let message_inform = {
								title: '救治记录',
								type: '消息',
								content: this.$store.state.user.username + '-' + this.$store.state.user.nickname + '提交了一条救治记录数据',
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
																																																																																																																																																					let diagnostic_results_SensitiveWords = await this.filterSensitiveWords(param.diagnostic_results)
				if(diagnostic_results_SensitiveWords.length > 0){
					return '诊断结果中包含敏感词: ' + diagnostic_results_SensitiveWords.join(',')
				}
											return null;
			},

			is_view(){
				// var bl = this.user_group == "管理员";
				var bl = false;

				if(!bl){
					bl = this.$check_action('/treatment_record/table','add');
					console.log(bl ? "你有表格添加权限视作有添加权限" : "你没有表格添加权限");
				}
				if(!bl){
					bl = this.$check_action('/treatment_record/table','set');
					console.log(bl ? "你有表格添加权限视作有修改权限" : "你没有表格修改权限");
				}
				if(!bl){
					bl = this.$check_action('/treatment_record/view','add');
					console.log(bl ? "你有视图添加权限视作有添加权限" : "你没有视图添加权限");
				}
				if(!bl){
					bl = this.$check_action('/treatment_record/view','set');
					console.log(bl ? "你有视图修改权限视作有修改权限" : "你没有视图修改权限");
				}
				if(!bl){
					bl = this.$check_action('/treatment_record/view','get');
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

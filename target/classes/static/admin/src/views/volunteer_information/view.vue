<template>
	<el-main class="bg edit_wrap comtable_e">
		<el-form ref="form" :model="form" status-icon label-width="120px" v-if="is_view()">
		<el-row class="row_ce"> 
												<el-col v-if="$check_field('get','message_title') || $check_field('add','message_title') || $check_field('set','message_title')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="信息标题" prop="message_title">
															<el-input id="message_title" v-model="form['message_title']" placeholder="请输入信息标题"
							  v-if="(form['volunteer_information_id'] && $check_field('set','message_title')) || (!form['volunteer_information_id'] && $check_field('add','message_title'))" :disabled="disabledObj['message_title_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','message_title')">
						{{form['message_title']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','volunteer_users') || $check_field('add','volunteer_users') || $check_field('set','volunteer_users')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="志愿者用户" prop="volunteer_users">
																<el-select v-if="(form['volunteer_information_id'] && $check_field('set','volunteer_users')) || (!form['volunteer_information_id'] && $check_field('add','volunteer_users'))" id="volunteer_users" v-model="form['volunteer_users']" :disabled="disabledObj['volunteer_users_isDisabled']">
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
																<el-col v-if="$check_field('get','volunteer_name') || $check_field('add','volunteer_name') || $check_field('set','volunteer_name')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label=" 志愿姓名" prop="volunteer_name">
											<el-cascader id="volunteer_name" v-model="form['volunteer_name']" :options="volunteer_name_tree" :props="volunteer_name_cascader" :show-all-levels="false" clearable 
      					placeholder="请选择 志愿姓名" @change="select_volunteer_name_field"
      					v-if="(form['volunteer_information_id'] && $check_field('set', 'volunteer_name')) || (!form['volunteer_information_id'] && $check_field('add', 'volunteer_name'))">
   		 			</el-cascader>
					<div v-else-if="$check_field('get','volunteer_name')">{{form['volunteer_name']}}</div>
										</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','volunteer_specialty') || $check_field('add','volunteer_specialty') || $check_field('set','volunteer_specialty')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label=" 志愿特长" prop="volunteer_specialty">
											<el-input id="volunteer_specialty" v-model="form['volunteer_specialty']"
						v-if="(form['volunteer_information_id'] && $check_field('set','volunteer_specialty')) || (!form['volunteer_information_id'] && $check_field('add','volunteer_specialty'))" :disabled="true">
									</el-input>
					<div v-else-if="$check_field('get','volunteer_specialty')">
						{{form['volunteer_specialty']}}
									</div>
										</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','volunteer_phone') || $check_field('add','volunteer_phone') || $check_field('set','volunteer_phone')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="志愿电话" prop="volunteer_phone">
											<el-input id="volunteer_phone" v-model="form['volunteer_phone']"
						v-if="(form['volunteer_information_id'] && $check_field('set','volunteer_phone')) || (!form['volunteer_information_id'] && $check_field('add','volunteer_phone'))" :disabled="true">
									</el-input>
					<div v-else-if="$check_field('get','volunteer_phone')">
						{{form['volunteer_phone']}}
									</div>
										</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','voluntary_gender') || $check_field('add','voluntary_gender') || $check_field('set','voluntary_gender')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="志愿性别" prop="voluntary_gender">
											<el-input id="voluntary_gender" v-model="form['voluntary_gender']"
						v-if="(form['volunteer_information_id'] && $check_field('set','voluntary_gender')) || (!form['volunteer_information_id'] && $check_field('add','voluntary_gender'))" :disabled="true">
									</el-input>
					<div v-else-if="$check_field('get','voluntary_gender')">
						{{form['voluntary_gender']}}
									</div>
										</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','skill_label') || $check_field('add','skill_label') || $check_field('set','skill_label')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="技能标签" prop="skill_label">
											<el-input id="skill_label" v-model="form['skill_label']"
						v-if="(form['volunteer_information_id'] && $check_field('set','skill_label')) || (!form['volunteer_information_id'] && $check_field('add','skill_label'))" :disabled="true">
									</el-input>
					<div v-else-if="$check_field('get','skill_label')">
						{{form['skill_label']}}
									</div>
										</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','rescue_cases') || $check_field('add','rescue_cases') || $check_field('set','rescue_cases')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="救助案例" prop="rescue_cases">
															<div v-if="disabledObj['rescue_cases_isDisabled']">
						<div v-if="$check_field('get','rescue_cases')">
							<el-button type="primary" @click="$download($fullUrl(form['rescue_cases']),form['rescue_cases'])">下载<i
									class="el-icon-download el-icon--right"></i></el-button>
						</div>
					</div>
					<div v-else>
						<el-upload v-if="(form['volunteer_information_id'] && $check_field('set','rescue_cases')) || (!form['volunteer_information_id'] && $check_field('add','rescue_cases'))":file-list="rescue_cases_FileList" :on-preview="openPreview" :on-remove="rescue_casesRemove" class="upload-demo" drag
								   action="" style="max-width: 300px;width: 100%;" :http-request="upload_rescue_cases" :limit="1" accept="">
							<i class="el-icon-upload"></i>
							<div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
						</el-upload>
						<div v-else-if="$check_field('get','rescue_cases')">
							<el-button type="primary" @click="$download($fullUrl(form['rescue_cases']),form['rescue_cases'])">下载<i
									class="el-icon-download el-icon--right"></i></el-button>
						</div>
					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','number_of_rescues') || $check_field('add','number_of_rescues') || $check_field('set','number_of_rescues')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="救助次数" prop="number_of_rescues">
											<el-input-number id="number_of_rescues" v-model.number="form['number_of_rescues']"
						v-if="(form['volunteer_information_id'] && $check_field('set','number_of_rescues')) || (!form['volunteer_information_id'] && $check_field('add','number_of_rescues'))" :disabled="disabledObj['number_of_rescues_isDisabled']"></el-input-number>
					<span v-else-if="$check_field('get','number_of_rescues')">{{form['number_of_rescues']}}</span>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','service_duration') || $check_field('add','service_duration') || $check_field('set','service_duration')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="服务时长" prop="service_duration">
											<el-input-number id="service_duration" v-model.number="form['service_duration']"
						v-if="(form['volunteer_information_id'] && $check_field('set','service_duration')) || (!form['volunteer_information_id'] && $check_field('add','service_duration'))" :disabled="disabledObj['service_duration_isDisabled']"></el-input-number>
					<span v-else-if="$check_field('get','service_duration')">{{form['service_duration']}}</span>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','rescue_completion_rate') || $check_field('add','rescue_completion_rate') || $check_field('set','rescue_completion_rate')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="救助完成率" prop="rescue_completion_rate">
											<el-input-number id="rescue_completion_rate" v-model.number="form['rescue_completion_rate']"
						v-if="(form['volunteer_information_id'] && $check_field('set','rescue_completion_rate')) || (!form['volunteer_information_id'] && $check_field('add','rescue_completion_rate'))" :disabled="disabledObj['rescue_completion_rate_isDisabled']"></el-input-number>
					<span v-else-if="$check_field('get','rescue_completion_rate')">{{form['rescue_completion_rate']}}</span>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','cover_image') || $check_field('add','cover_image') || $check_field('set','cover_image')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="封面图片" prop="cover_image">
											<el-upload :disabled="disabledObj['cover_image_isDisabled']" class="avatar-uploader" drag
						accept="image/gif, image/jpeg, image/png, image/jpg" action="" :http-request="upload_cover_image"
						:show-file-list="false" v-if="(form['volunteer_information_id'] && $check_field('set','cover_image')) || (!form['volunteer_information_id'] && $check_field('add','cover_image'))">
						<img id="cover_image" v-if="form['cover_image']" :src="$fullUrl(form['cover_image'])" class="avatar">
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
					<el-image v-else-if="$check_field('get','cover_image')" style="width: 100px; height: 100px"
						:src="$fullUrl(form['cover_image'])" :preview-src-list="[$fullUrl(form['cover_image'])]">
						<div slot="error" class="image-slot">
							<img src="../../../public/img/error.png" style="width: 90px; height: 90px" />
						</div>
					</el-image>
										</el-form-item>
			</el-col>
													<el-col v-if="$check_field('get','specificss_introduction') || $check_field('add','specificss_introduction') || $check_field('set','specificss_introduction')" :xs="24" :sm="24" :lg="24" class="el_form_editor_warp">
							<el-form-item label="详情简介" prop="specificss_introduction">
								<!-- <quill-editor v-model.number="form['specificss_introduction']"
						v-if="(form['volunteer_information_id'] && $check_field('set','specificss_introduction')) || (!form['volunteer_information_id'] && $check_field('add','specificss_introduction')) ">
					</quill-editor> -->
					<ai_editor
						v-if="(form['volunteer_information_id'] && $check_field('set','specificss_introduction')) || (!form['volunteer_information_id'] && $check_field('add','specificss_introduction'))"
						class="editor el_form_editor_warp"
						:details="form.specificss_introduction"
						:form="form"
						@blur_comment="blur_comment_specificss_introduction"
						@update_comment="update_comment_specificss_introduction"
						:publish_flag="false" />
					<div v-else-if="$check_field('get','specificss_introduction')" v-html="form['specificss_introduction']"></div>
				</el-form-item>
			</el-col>
						
	
	
	
		
		
	
	
	
		
		
		
		</el-row>
					<el-col :xs="24" :sm="12" :lg="8" class="el_form_btn_warp">
				<el-form-item v-if="$check_action('/volunteer_information/view','set') || $check_action('/volunteer_information/view','add')">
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
				field: "volunteer_information_id",
				url_add: "~/api/volunteer_information/add?",
				url_set: "~/api/volunteer_information/set?",
				url_get_obj: "~/api/volunteer_information/get_obj?",
				url_get_list: "~/api/volunteer_information/get_list?",
				url_upload: "~/api/volunteer_information/upload?",

				query: {
					"volunteer_information_id": 0,
					like: 0,
				},

				form: {
								"message_title":  '', // 信息标题
										"volunteer_users": 0, // 志愿者用户
										"volunteer_name":  '', //  志愿姓名
										"volunteer_specialty":  '', //  志愿特长
										"volunteer_phone":  '', // 志愿电话
										"voluntary_gender":  '', // 志愿性别
										"skill_label":  '', // 技能标签
										"rescue_cases":  '', // 救助案例
										"number_of_rescues":  0, // 救助次数
										"service_duration":  0, // 服务时长
										"rescue_completion_rate":  0, // 救助完成率
										"cover_image":  '', // 封面图片
										"specificss_introduction":  '', // 详情简介
												"volunteer_information_id": 0, // ID
																		"create_by": this.$store.state.user.user_id,
				},
				disabledObj:{
								"message_title_isDisabled": false,
										"volunteer_users_isDisabled": false,
										"volunteer_name_isDisabled": false,
										"volunteer_specialty_isDisabled": false,
										"volunteer_phone_isDisabled": false,
										"voluntary_gender_isDisabled": false,
										"skill_label_isDisabled": false,
										"rescue_cases_isDisabled": false,
					          			"number_of_rescues_isDisabled": false,
					          			"service_duration_isDisabled": false,
					          			"rescue_completion_rate_isDisabled": false,
										"cover_image_isDisabled": false,
										"specificss_introduction_isDisabled": false,
										},

														// 用户列表
				list_user_volunteer_users: [],
																volunteer_name_cascader: {
					value: 'volunteer_name',
					label: 'volunteer_name',
					children: 'children',
					emitPath: false,
					expandTrigger: 'hover',
				},
				// 商品分类树形数据
				volunteer_name_tree: [],
						//  志愿姓名选项列表
				list_volunteer_name: [""],
																																									rescue_cases_FileList: [],
																																									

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
			 * 获取 志愿姓名列表
			 */
						async get_list_volunteer_name() {
			 	let param = {}
			  			  			  				  			  				  			  				  			  				  			  				  			  				  			  				  			  				  			  				  			  				  			  				  			  				  			  				  			  				  			  				  				var json = await this.$get("~/api/volunteer_users/get_list?",param);
				if(json.result && json.result.list){
					if (json.result.list.length > 0 && 'type' in json.result.list[0]) {
						json.result.list = json.result.list.filter(item => item.type == 1);
					}
			  					const hasFatherId = json.result.list.some(item => 'father_id' in item);
					if (hasFatherId) {
						this.volunteer_name_tree = this.build_volunteer_name_tree(json.result.list, 0);
					} else {
						this.volunteer_name_tree = json.result.list;
					}
					if (!this.query.volunteer_information_id && this.volunteer_name_tree.length > 0) {
										this.form["volunteer_name"] = this.volunteer_name_tree[0]["volunteer_name"];
												this.select_volunteer_name_field(this.form["volunteer_name"])
															}
			  				}
				else if(json.error){
					console.error(json.error);
				}
			},
								select_volunteer_name_field(v){
				this.$get('~/api/volunteer_users/get_obj?volunteer_name='+v,{},(res)=>{
					if(res.result && res.result.obj){
																																							this.form.volunteer_specialty = res.result.obj.volunteer_specialty;
																											this.form.volunteer_phone = res.result.obj.volunteer_phone;
																											this.form.voluntary_gender = res.result.obj.voluntary_gender;
																											this.form.skill_label = res.result.obj.skill_label;
																																																											}else{
						console.error(res.error);
					}
				})
			},
									build_volunteer_name_tree(list, fatherId) {
				const tree = [];
				for (let item of list) {
					if (item.father_id === fatherId) {
					const children = this.build_volunteer_name_tree(list, item.volunteer_users_id);
					if (children.length > 0) {
						item.children = children;
					}
					tree.push(item);
					}
				}
				return tree;
			},
			
					
	
					
	
					
	
					
	
							/**
			 * 上传救助案例
			 * @param {Object} param 文件参数
			 */
			upload_rescue_cases(param){
									this.uploadFile(param.file, "rescue_cases");
								},
					rescue_casesRemove() {
			  this.rescue_cases_FileList = []
							  this.form.rescue_cases = ""
							},
	
	
					
	
					
	
					
	
							/**
			 * 上传封面图片
			 * @param {Object} param 图片参数
			 */
			upload_cover_image(param){
									this.uploadFile(param.file, "cover_image");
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
																																																																if (this.form["rescue_cases"]) {
					this.rescue_cases_FileList = []
					this.rescue_cases_FileList = [
					  {
						url: this.$fullUrl(this.form['rescue_cases']),
						name: this.form['rescue_cases'],
					  },
					];
				}
																																													
			},

																																																																																																							async submit(param, func){
								if (!param) {
					param = this.form;
				}
				if(!this.form.volunteer_information_id){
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
								if(!this.form.volunteer_information_id){
						  		  							  		  							  		  							  		  							  		  							  		  																				  		  																				  		  																											  		  							  		  							  		  							  		  																				  		  							  		  							  		  														let message_inform = {
								title: '志愿者信息',
								type: '消息',
								content: this.$store.state.user.username + '-' + this.$store.state.user.nickname + '提交了一条志愿者信息数据',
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
					
																																																																																																																																																																																let specificss_introduction_SensitiveWords = await this.filterSensitiveWords(param.specificss_introduction)
				if(specificss_introduction_SensitiveWords.length > 0){
					return '详情简介中包含敏感词: ' + specificss_introduction_SensitiveWords.join(',')
				}
											return null;
			},

			is_view(){
				// var bl = this.user_group == "管理员";
				var bl = false;

				if(!bl){
					bl = this.$check_action('/volunteer_information/table','add');
					console.log(bl ? "你有表格添加权限视作有添加权限" : "你没有表格添加权限");
				}
				if(!bl){
					bl = this.$check_action('/volunteer_information/table','set');
					console.log(bl ? "你有表格添加权限视作有修改权限" : "你没有表格修改权限");
				}
				if(!bl){
					bl = this.$check_action('/volunteer_information/view','add');
					console.log(bl ? "你有视图添加权限视作有添加权限" : "你没有视图添加权限");
				}
				if(!bl){
					bl = this.$check_action('/volunteer_information/view','set');
					console.log(bl ? "你有视图修改权限视作有修改权限" : "你没有视图修改权限");
				}
				if(!bl){
					bl = this.$check_action('/volunteer_information/view','get');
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
																																																																		blur_comment_specificss_introduction(data) {
				this.form['specificss_introduction'] = data;
			},
			update_comment_specificss_introduction(data) {
				this.form['specificss_introduction'] = data;
			},
							},
		created() {
									this.get_list_user_volunteer_users();
									this.get_list_volunteer_name();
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

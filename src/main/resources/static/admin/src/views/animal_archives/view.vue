<template>
	<el-main class="bg edit_wrap comtable_e">
		<el-form ref="form" :model="form" status-icon label-width="120px" v-if="is_view()">
		<el-row class="row_ce"> 
												<el-col v-if="$check_field('get','animal_number') || $check_field('add','animal_number') || $check_field('set','animal_number')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="动物编号" prop="animal_number">
															<el-input id="animal_number" v-model="form['animal_number']" placeholder="请输入动物编号"
							  v-if="(form['animal_archives_id'] && $check_field('set','animal_number')) || (!form['animal_archives_id'] && $check_field('add','animal_number'))" :disabled="disabledObj['animal_number_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','animal_number')">
						{{form['animal_number']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','animal_type') || $check_field('add','animal_type') || $check_field('set','animal_type')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="动物类型" prop="animal_type">
															<el-input id="animal_type" v-model="form['animal_type']" placeholder="请输入动物类型"
							  v-if="(form['animal_archives_id'] && $check_field('set','animal_type')) || (!form['animal_archives_id'] && $check_field('add','animal_type'))" :disabled="disabledObj['animal_type_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','animal_type')">
						{{form['animal_type']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','animal_age') || $check_field('add','animal_age') || $check_field('set','animal_age')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="动物年龄" prop="animal_age">
															<el-input id="animal_age" v-model="form['animal_age']" placeholder="请输入动物年龄"
							  v-if="(form['animal_archives_id'] && $check_field('set','animal_age')) || (!form['animal_archives_id'] && $check_field('add','animal_age'))" :disabled="disabledObj['animal_age_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','animal_age')">
						{{form['animal_age']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','animal_gender') || $check_field('add','animal_gender') || $check_field('set','animal_gender')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="动物性别" prop="animal_gender">
															<el-input id="animal_gender" v-model="form['animal_gender']" placeholder="请输入动物性别"
							  v-if="(form['animal_archives_id'] && $check_field('set','animal_gender')) || (!form['animal_archives_id'] && $check_field('add','animal_gender'))" :disabled="disabledObj['animal_gender_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','animal_gender')">
						{{form['animal_gender']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','health_status') || $check_field('add','health_status') || $check_field('set','health_status')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="健康状态" prop="health_status">
															<el-input id="health_status" v-model="form['health_status']" placeholder="请输入健康状态"
							  v-if="(form['animal_archives_id'] && $check_field('set','health_status')) || (!form['animal_archives_id'] && $check_field('add','health_status'))" :disabled="disabledObj['health_status_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','health_status')">
						{{form['health_status']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','discovery_time') || $check_field('add','discovery_time') || $check_field('set','discovery_time')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="发现时间" prop="discovery_time">
											<el-date-picker :disabled="disabledObj['discovery_time_isDisabled']" v-if="(form['animal_archives_id'] && $check_field('set','discovery_time')) || (!form['animal_archives_id'] && $check_field('add','discovery_time'))" id="discovery_time"
						v-model="form['discovery_time']" type="date" placeholder="选择日期" value-format="yyyy-MM-dd">
					</el-date-picker>
					<div v-else-if="$check_field('get','discovery_time')">{{form['discovery_time']}}</div>
										</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','discovery_location') || $check_field('add','discovery_location') || $check_field('set','discovery_location')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="发现地点" prop="discovery_location">
															<el-input id="discovery_location" v-model="form['discovery_location']" placeholder="请输入发现地点"
							  v-if="(form['animal_archives_id'] && $check_field('set','discovery_location')) || (!form['animal_archives_id'] && $check_field('add','discovery_location'))" :disabled="disabledObj['discovery_location_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','discovery_location')">
						{{form['discovery_location']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','volunteer_users') || $check_field('add','volunteer_users') || $check_field('set','volunteer_users')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="志愿用户" prop="volunteer_users">
																<el-select v-if="(form['animal_archives_id'] && $check_field('set','volunteer_users')) || (!form['animal_archives_id'] && $check_field('add','volunteer_users'))" id="volunteer_users" v-model="form['volunteer_users']" :disabled="disabledObj['volunteer_users_isDisabled']">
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
											<el-date-picker :disabled="disabledObj['completion_date_isDisabled']" v-if="(form['animal_archives_id'] && $check_field('set','completion_date')) || (!form['animal_archives_id'] && $check_field('add','completion_date'))" id="completion_date"
						v-model="form['completion_date']" type="date" placeholder="选择日期" value-format="yyyy-MM-dd">
					</el-date-picker>
					<div v-else-if="$check_field('get','completion_date')">{{form['completion_date']}}</div>
										</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','animal_state') || $check_field('add','animal_state') || $check_field('set','animal_state')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="动物状态" prop="animal_state">
											<el-select id="animal_state" v-model="form['animal_state']"
						v-if="(form['animal_archives_id'] && $check_field('set','animal_state')) || (!form['animal_archives_id'] && $check_field('add','animal_state'))">
						<el-option v-for="o in list_animal_state" :key="o" :label="o" :value="o">
						</el-option>
					</el-select>
					<div v-else-if="$check_field('get','animal_state')">{{form['animal_state']}}</div>
										</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','pet_photo') || $check_field('add','pet_photo') || $check_field('set','pet_photo')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="动物相片" prop="pet_photo">
											<el-upload :disabled="disabledObj['pet_photo_isDisabled']" class="avatar-uploader" drag
						accept="image/gif, image/jpeg, image/png, image/jpg" action="" :http-request="upload_pet_photo"
						:show-file-list="false" v-if="(form['animal_archives_id'] && $check_field('set','pet_photo')) || (!form['animal_archives_id'] && $check_field('add','pet_photo'))">
						<img id="pet_photo" v-if="form['pet_photo']" :src="$fullUrl(form['pet_photo'])" class="avatar">
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
					<el-image v-else-if="$check_field('get','pet_photo')" style="width: 100px; height: 100px"
						:src="$fullUrl(form['pet_photo'])" :preview-src-list="[$fullUrl(form['pet_photo'])]">
						<div slot="error" class="image-slot">
							<img src="../../../public/img/error.png" style="width: 90px; height: 90px" />
						</div>
					</el-image>
										</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','specificss_introduction') || $check_field('add','specificss_introduction') || $check_field('set','specificss_introduction')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="详情简介" prop="specificss_introduction">
											<el-input type="textarea" id="specificss_introduction" v-model="form['specificss_introduction']" placeholder="请输入详情简介"
						v-if="(form['animal_archives_id'] && $check_field('set','specificss_introduction')) || (!form['animal_archives_id'] && $check_field('add','specificss_introduction'))" :disabled="disabledObj['specificss_introduction_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','specificss_introduction')">{{form['specificss_introduction']}}</div>
										</el-form-item>
			</el-col>
									
	
	
	
		
		
	
	
	
		
		
		
		</el-row>
					<el-col :xs="24" :sm="12" :lg="8" class="el_form_btn_warp">
				<el-form-item v-if="$check_action('/animal_archives/view','set') || $check_action('/animal_archives/view','add')">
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
				field: "animal_archives_id",
				url_add: "~/api/animal_archives/add?",
				url_set: "~/api/animal_archives/set?",
				url_get_obj: "~/api/animal_archives/get_obj?",
				url_get_list: "~/api/animal_archives/get_list?",
				url_upload: "~/api/animal_archives/upload?",

				query: {
					"animal_archives_id": 0,
					like: 0,
				},

				form: {
								"animal_number":  '', // 动物编号
										"animal_type":  '', // 动物类型
										"animal_age":  '', // 动物年龄
										"animal_gender":  '', // 动物性别
										"health_status":  '', // 健康状态
										"discovery_time":  '', // 发现时间
										"discovery_location":  '', // 发现地点
										"volunteer_users": 0, // 志愿用户
										"completion_date":  '', // 完成日期
										"animal_state":  '', // 动物状态
										"pet_photo":  '', // 动物相片
										"specificss_introduction":  '', // 详情简介
												"animal_archives_id": 0, // ID
																		"create_by": this.$store.state.user.user_id,
				},
				disabledObj:{
								"animal_number_isDisabled": false,
										"animal_type_isDisabled": false,
										"animal_age_isDisabled": false,
										"animal_gender_isDisabled": false,
										"health_status_isDisabled": false,
										"discovery_time_isDisabled": false,
										"discovery_location_isDisabled": false,
										"volunteer_users_isDisabled": false,
										"completion_date_isDisabled": false,
										"animal_state_isDisabled": false,
										"pet_photo_isDisabled": false,
										"specificss_introduction_isDisabled": false,
										},

																																																								// 用户列表
				list_user_volunteer_users: [],
																							// 动物状态选项列表
				list_animal_state: ['待救助','救助中','待领养','已领养'],
																					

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
			 * 上传动物相片
			 * @param {Object} param 图片参数
			 */
			upload_pet_photo(param){
									this.uploadFile(param.file, "pet_photo");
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
				if(!this.form.animal_archives_id){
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
								if(!this.form.animal_archives_id){
						  		  							  		  							  		  							  		  							  		  							  		  																				  		  																				  		  																																													  		  							  		  							  		  							  		  																				  		  							  		  							  		  														let message_inform = {
								title: '动物档案',
								type: '消息',
								content: this.$store.state.user.username + '-' + this.$store.state.user.nickname + '提交了一条动物档案数据',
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
					bl = this.$check_action('/animal_archives/table','add');
					console.log(bl ? "你有表格添加权限视作有添加权限" : "你没有表格添加权限");
				}
				if(!bl){
					bl = this.$check_action('/animal_archives/table','set');
					console.log(bl ? "你有表格添加权限视作有修改权限" : "你没有表格修改权限");
				}
				if(!bl){
					bl = this.$check_action('/animal_archives/view','add');
					console.log(bl ? "你有视图添加权限视作有添加权限" : "你没有视图添加权限");
				}
				if(!bl){
					bl = this.$check_action('/animal_archives/view','set');
					console.log(bl ? "你有视图修改权限视作有修改权限" : "你没有视图修改权限");
				}
				if(!bl){
					bl = this.$check_action('/animal_archives/view','get');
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
																																	this.get_list_user_volunteer_users();
													if(!this.query.animal_archives_id){
			this.form["animal_state"] = this.list_animal_state[0];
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

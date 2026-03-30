<template>
	<el-main class="bg edit_wrap comtable_e">
		<el-form ref="form" :model="form" status-icon label-width="120px" v-if="is_view()">
		<el-row class="row_ce"> 
												<el-col v-if="$check_field('get','activity_name') || $check_field('add','activity_name') || $check_field('set','activity_name')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="活动名称" prop="activity_name">
															<el-input id="activity_name" v-model="form['activity_name']" placeholder="请输入活动名称"
							  v-if="(form['voluntary_activities_id'] && $check_field('set','activity_name')) || (!form['voluntary_activities_id'] && $check_field('add','activity_name'))" :disabled="disabledObj['activity_name_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','activity_name')">
						{{form['activity_name']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','activity_number') || $check_field('add','activity_number') || $check_field('set','activity_number')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="活动编号" prop="activity_number">
															<el-input id="activity_number" v-model="form['activity_number']" placeholder="请输入活动编号"
							  v-if="(form['voluntary_activities_id'] && $check_field('set','activity_number')) || (!form['voluntary_activities_id'] && $check_field('add','activity_number'))" :disabled="true">
				  					</el-input>
					<div v-else-if="$check_field('get','activity_number')">
						{{form['activity_number']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','activity_date') || $check_field('add','activity_date') || $check_field('set','activity_date')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="活动日期" prop="activity_date">
											<el-date-picker :disabled="disabledObj['activity_date_isDisabled']" v-if="(form['voluntary_activities_id'] && $check_field('set','activity_date')) || (!form['voluntary_activities_id'] && $check_field('add','activity_date'))" id="activity_date"
						v-model="form['activity_date']" type="date" placeholder="选择日期" value-format="yyyy-MM-dd">
					</el-date-picker>
					<div v-else-if="$check_field('get','activity_date')">{{form['activity_date']}}</div>
										</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','activity_location') || $check_field('add','activity_location') || $check_field('set','activity_location')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="活动地点" prop="activity_location">
															<el-input id="activity_location" v-model="form['activity_location']" placeholder="请输入活动地点"
							  v-if="(form['voluntary_activities_id'] && $check_field('set','activity_location')) || (!form['voluntary_activities_id'] && $check_field('add','activity_location'))" :disabled="disabledObj['activity_location_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','activity_location')">
						{{form['activity_location']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','number_of_activities') || $check_field('add','number_of_activities') || $check_field('set','number_of_activities')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="活动人数" prop="number_of_activities">
											<el-input-number id="number_of_activities" v-model.number="form['number_of_activities']"
						v-if="(form['voluntary_activities_id'] && $check_field('set','number_of_activities')) || (!form['voluntary_activities_id'] && $check_field('add','number_of_activities'))" :disabled="disabledObj['number_of_activities_isDisabled']"></el-input-number>
					<span v-else-if="$check_field('get','number_of_activities')">{{form['number_of_activities']}}</span>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','cover_image') || $check_field('add','cover_image') || $check_field('set','cover_image')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="封面图片" prop="cover_image">
											<el-upload :disabled="disabledObj['cover_image_isDisabled']" class="avatar-uploader" drag
						accept="image/gif, image/jpeg, image/png, image/jpg" action="" :http-request="upload_cover_image"
						:show-file-list="false" v-if="(form['voluntary_activities_id'] && $check_field('set','cover_image')) || (!form['voluntary_activities_id'] && $check_field('add','cover_image'))">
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
													<el-col v-if="$check_field('get','activity_profile') || $check_field('add','activity_profile') || $check_field('set','activity_profile')" :xs="24" :sm="24" :lg="24" class="el_form_editor_warp">
							<el-form-item label="活动简介" prop="activity_profile">
								<!-- <quill-editor v-model.number="form['activity_profile']"
						v-if="(form['voluntary_activities_id'] && $check_field('set','activity_profile')) || (!form['voluntary_activities_id'] && $check_field('add','activity_profile')) ">
					</quill-editor> -->
					<ai_editor
						v-if="(form['voluntary_activities_id'] && $check_field('set','activity_profile')) || (!form['voluntary_activities_id'] && $check_field('add','activity_profile'))"
						class="editor el_form_editor_warp"
						:details="form.activity_profile"
						:form="form"
						@blur_comment="blur_comment_activity_profile"
						@update_comment="update_comment_activity_profile"
						:publish_flag="false" />
					<div v-else-if="$check_field('get','activity_profile')" v-html="form['activity_profile']"></div>
				</el-form-item>
			</el-col>
						
	
	
	
		
		
						<el-col :xs="24" :sm="12" :lg="8" class="el_form_item_warp" v-if="!form['source_user_id'] && 0 > 0">
			  <el-form-item label="报名限次">
				<el-input id="limit_times" v-model="form['activity_registration_limit_times']" placeholder="报名限制次数，0为不限"
						  v-if="$check_option('/voluntary_activities/view','can_limits')"
				></el-input>
				<div v-else-if="$check_action('/voluntary_activities/view','get')" v-html="form['activity_registration_limit_times']"></div>
			  </el-form-item>
			</el-col>
			
	
	
		
		
		
		</el-row>
					<el-col :xs="24" :sm="12" :lg="8" class="el_form_btn_warp">
				<el-form-item v-if="$check_action('/voluntary_activities/view','set') || $check_action('/voluntary_activities/view','add')">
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
				field: "voluntary_activities_id",
				url_add: "~/api/voluntary_activities/add?",
				url_set: "~/api/voluntary_activities/set?",
				url_get_obj: "~/api/voluntary_activities/get_obj?",
				url_get_list: "~/api/voluntary_activities/get_list?",
				url_upload: "~/api/voluntary_activities/upload?",

				query: {
					"voluntary_activities_id": 0,
					like: 0,
				},

				form: {
								"activity_name":  '', // 活动名称
										"activity_number": this.$get_stamp(), // 活动编号
										"activity_date":  '', // 活动日期
										"activity_location":  '', // 活动地点
										"number_of_activities":  0, // 活动人数
										"cover_image":  '', // 封面图片
										"activity_profile":  '', // 活动简介
												"voluntary_activities_id": 0, // ID
													"activity_registration_limit_times": 0, // 报名限制次数
															"create_by": this.$store.state.user.user_id,
				},
				disabledObj:{
								"activity_name_isDisabled": false,
										"activity_number_isDisabled": false,
										"activity_date_isDisabled": false,
										"activity_location_isDisabled": false,
					          			"number_of_activities_isDisabled": false,
										"cover_image_isDisabled": false,
										"activity_profile_isDisabled": false,
										},

																																																	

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
			        if (this.form["activity_date"] && JSON.stringify(this.form["activity_date"]).indexOf("-")===-1){
          this.form["activity_date"] = this.$toTime(parseInt(this.form["activity_date"]),"yyyy-MM-dd")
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
																						if(this.form["activity_date"]=="0000-00-00"){
				  this.form["activity_date"] = null;
				}
				if(parseInt(this.form["activity_date"]) > 9999){
					this.form["activity_date"] = this.$toTime(parseInt(this.form["activity_date"]),"yyyy-MM-dd")
				}
																																							
			},

																																																													async submit(param, func){
								if (!param) {
					param = this.form;
				}
				if(!this.form.voluntary_activities_id){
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
								if(!this.form.voluntary_activities_id){
						  		  							  		  							  		  							  		  							  		  							  		  																				  		  																				  		  																											  		  							  		  							  		  							  		  																				  		  							  		  							  		  														let message_inform = {
								title: '志愿活动',
								type: '消息',
								content: this.$store.state.user.username + '-' + this.$store.state.user.nickname + '提交了一条志愿活动数据',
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
					
																																	if (!param.activity_date){
					return "活动日期不能为空";
				}
																																																																							let activity_profile_SensitiveWords = await this.filterSensitiveWords(param.activity_profile)
				if(activity_profile_SensitiveWords.length > 0){
					return '活动简介中包含敏感词: ' + activity_profile_SensitiveWords.join(',')
				}
											return null;
			},

			is_view(){
				// var bl = this.user_group == "管理员";
				var bl = false;

				if(!bl){
					bl = this.$check_action('/voluntary_activities/table','add');
					console.log(bl ? "你有表格添加权限视作有添加权限" : "你没有表格添加权限");
				}
				if(!bl){
					bl = this.$check_action('/voluntary_activities/table','set');
					console.log(bl ? "你有表格添加权限视作有修改权限" : "你没有表格修改权限");
				}
				if(!bl){
					bl = this.$check_action('/voluntary_activities/view','add');
					console.log(bl ? "你有视图添加权限视作有添加权限" : "你没有视图添加权限");
				}
				if(!bl){
					bl = this.$check_action('/voluntary_activities/view','set');
					console.log(bl ? "你有视图修改权限视作有修改权限" : "你没有视图修改权限");
				}
				if(!bl){
					bl = this.$check_action('/voluntary_activities/view','get');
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
																																				blur_comment_activity_profile(data) {
				this.form['activity_profile'] = data;
			},
			update_comment_activity_profile(data) {
				this.form['activity_profile'] = data;
			},
							},
		created() {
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

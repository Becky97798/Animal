<template>
	<el-main class="bg edit_wrap comtable_e">
		<el-form ref="form" :model="form" status-icon label-width="120px" v-if="is_view()">
		<el-row class="row_ce"> 
												<el-col v-if="$check_field('get','pet_name') || $check_field('add','pet_name') || $check_field('set','pet_name')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="动物名称" prop="pet_name">
															<el-input id="pet_name" v-model="form['pet_name']" placeholder="请输入动物名称"
							  v-if="(form['popular_science_information_id'] && $check_field('set','pet_name')) || (!form['popular_science_information_id'] && $check_field('add','pet_name'))" :disabled="disabledObj['pet_name_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','pet_name')">
						{{form['pet_name']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','pet_type') || $check_field('add','pet_type') || $check_field('set','pet_type')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="动物类型" prop="pet_type">
											<el-cascader id="pet_type" v-model="form['pet_type']" :options="pet_type_tree" :props="pet_type_cascader" :show-all-levels="false" clearable 
      					placeholder="请选择动物类型"
      					v-if="(form['popular_science_information_id'] && $check_field('set', 'pet_type')) || (!form['popular_science_information_id'] && $check_field('add', 'pet_type'))">
   		 			</el-cascader>
					<div v-else-if="$check_field('get','pet_type')">{{form['pet_type']}}</div>
										</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','pet_habit') || $check_field('add','pet_habit') || $check_field('set','pet_habit')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="动物习性" prop="pet_habit">
															<el-input id="pet_habit" v-model="form['pet_habit']" placeholder="请输入动物习性"
							  v-if="(form['popular_science_information_id'] && $check_field('set','pet_habit')) || (!form['popular_science_information_id'] && $check_field('add','pet_habit'))" :disabled="disabledObj['pet_habit_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','pet_habit')">
						{{form['pet_habit']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','popular_science_vuser_ideo') || $check_field('add','popular_science_vuser_ideo') || $check_field('set','popular_science_vuser_ideo')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="科普视频" prop="popular_science_vuser_ideo">
															<el-upload v-if="(form['popular_science_information_id'] && $check_field('set','popular_science_vuser_ideo')) || (!form['popular_science_information_id'] && $check_field('add','popular_science_vuser_ideo'))" class="upload-demo":file-list="popular_science_vuser_ideo_FileList" :on-preview="openPreview" :on-remove="popular_science_vuser_ideoRemove" drag
						action="" style="max-width: 300px;width: 100%;" :http-request="upload_popular_science_vuser_ideo" :limit="1" accept="video/ogg,video/mp4,video/webm">
						<i class="el-icon-upload"></i>
						<div class="el-upload__text">将视频拖到此处，或<em>点击上传</em></div>
					</el-upload>
					<div v-else-if="$check_field('get','popular_science_vuser_ideo')">
						<el-button type="primary" @click="$download($fullUrl(form['popular_science_vuser_ideo']),form['popular_science_vuser_ideo'])">下载<i
								class="el-icon-download el-icon--right"></i></el-button>
					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','cover_image') || $check_field('add','cover_image') || $check_field('set','cover_image')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="封面图片" prop="cover_image">
											<el-upload :disabled="disabledObj['cover_image_isDisabled']" class="avatar-uploader" drag
						accept="image/gif, image/jpeg, image/png, image/jpg" action="" :http-request="upload_cover_image"
						:show-file-list="false" v-if="(form['popular_science_information_id'] && $check_field('set','cover_image')) || (!form['popular_science_information_id'] && $check_field('add','cover_image'))">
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
													<el-col v-if="$check_field('get','pet_profile') || $check_field('add','pet_profile') || $check_field('set','pet_profile')" :xs="24" :sm="24" :lg="24" class="el_form_editor_warp">
							<el-form-item label="动物简介" prop="pet_profile">
								<!-- <quill-editor v-model.number="form['pet_profile']"
						v-if="(form['popular_science_information_id'] && $check_field('set','pet_profile')) || (!form['popular_science_information_id'] && $check_field('add','pet_profile')) ">
					</quill-editor> -->
					<ai_editor
						v-if="(form['popular_science_information_id'] && $check_field('set','pet_profile')) || (!form['popular_science_information_id'] && $check_field('add','pet_profile'))"
						class="editor el_form_editor_warp"
						:details="form.pet_profile"
						:form="form"
						@blur_comment="blur_comment_pet_profile"
						@update_comment="update_comment_pet_profile"
						:publish_flag="false" />
					<div v-else-if="$check_field('get','pet_profile')" v-html="form['pet_profile']"></div>
				</el-form-item>
			</el-col>
						
	
	
	
		
		
	
	
	
		
		
		
		</el-row>
					<el-col :xs="24" :sm="12" :lg="8" class="el_form_btn_warp">
				<el-form-item v-if="$check_action('/popular_science_information/view','set') || $check_action('/popular_science_information/view','add')">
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
				field: "popular_science_information_id",
				url_add: "~/api/popular_science_information/add?",
				url_set: "~/api/popular_science_information/set?",
				url_get_obj: "~/api/popular_science_information/get_obj?",
				url_get_list: "~/api/popular_science_information/get_list?",
				url_upload: "~/api/popular_science_information/upload?",

				query: {
					"popular_science_information_id": 0,
					like: 0,
				},

				form: {
								"pet_name":  '', // 动物名称
										"pet_type":  '', // 动物类型
										"pet_habit":  '', // 动物习性
										"popular_science_vuser_ideo":  '', // 科普视频
										"cover_image":  '', // 封面图片
										"pet_profile":  '', // 动物简介
												"popular_science_information_id": 0, // ID
																		"create_by": this.$store.state.user.user_id,
				},
				disabledObj:{
								"pet_name_isDisabled": false,
										"pet_type_isDisabled": false,
										"pet_habit_isDisabled": false,
										"popular_science_vuser_ideo_isDisabled": false,
										"cover_image_isDisabled": false,
										"pet_profile_isDisabled": false,
										},

																pet_type_cascader: {
					value: 'pet_type',
					label: 'pet_type',
					children: 'children',
					emitPath: false,
					expandTrigger: 'hover',
				},
				// 商品分类树形数据
				pet_type_tree: [],
						// 动物类型选项列表
				list_pet_type: [""],
																				popular_science_vuser_ideo_FileList: [],
																				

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
			 * 获取动物类型列表
			 */
						async get_list_pet_type() {
			 	let param = {}
			  			  			  				  			  				  			  				  			  				  			  				  			  				  			  				  			  				  			  				  			  				  			  				  			  				  			  				  			  				  			  				  				var json = await this.$get("~/api/pet_type/get_list?",param);
				if(json.result && json.result.list){
					if (json.result.list.length > 0 && 'type' in json.result.list[0]) {
						json.result.list = json.result.list.filter(item => item.type == 1);
					}
			  					const hasFatherId = json.result.list.some(item => 'father_id' in item);
					if (hasFatherId) {
						this.pet_type_tree = this.build_pet_type_tree(json.result.list, 0);
					} else {
						this.pet_type_tree = json.result.list;
					}
					if (!this.query.popular_science_information_id && this.pet_type_tree.length > 0) {
										this.form["pet_type"] = this.pet_type_tree[0]["pet_type"];
															}
			  				}
				else if(json.error){
					console.error(json.error);
				}
			},
												build_pet_type_tree(list, fatherId) {
				const tree = [];
				for (let item of list) {
					if (item.father_id === fatherId) {
					const children = this.build_pet_type_tree(list, item.pet_type_id);
					if (children.length > 0) {
						item.children = children;
					}
					tree.push(item);
					}
				}
				return tree;
			},
			
					
	
							/**
			 * 上传科普视频
			 * @param {Object} param 视频参数
			 */
			upload_popular_science_vuser_ideo(param){
									this.uploadFile(param.file, "popular_science_vuser_ideo");
								},
					popular_science_vuser_ideoRemove() {
			  this.popular_science_vuser_ideo_FileList = []
							  this.form.popular_science_vuser_ideo = ""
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
																																if (this.form["popular_science_vuser_ideo"]) {
					this.popular_science_vuser_ideo_FileList = []
					this.popular_science_vuser_ideo_FileList = [
					  {
						url: this.$fullUrl(this.form['popular_science_vuser_ideo']),
						name: this.form['popular_science_vuser_ideo'],
					  },
					];
				}
																					
			},

																																																						async submit(param, func){
								if (!param) {
					param = this.form;
				}
				if(!this.form.popular_science_information_id){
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
								if(!this.form.popular_science_information_id){
						  		  							  		  							  		  							  		  							  		  							  		  																				  		  																				  		  																											  		  							  		  							  		  							  		  																				  		  							  		  							  		  														let message_inform = {
								title: '科普信息',
								type: '消息',
								content: this.$store.state.user.username + '-' + this.$store.state.user.nickname + '提交了一条科普信息数据',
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
					
																																																																																					let pet_profile_SensitiveWords = await this.filterSensitiveWords(param.pet_profile)
				if(pet_profile_SensitiveWords.length > 0){
					return '动物简介中包含敏感词: ' + pet_profile_SensitiveWords.join(',')
				}
											return null;
			},

			is_view(){
				// var bl = this.user_group == "管理员";
				var bl = false;

				if(!bl){
					bl = this.$check_action('/popular_science_information/table','add');
					console.log(bl ? "你有表格添加权限视作有添加权限" : "你没有表格添加权限");
				}
				if(!bl){
					bl = this.$check_action('/popular_science_information/table','set');
					console.log(bl ? "你有表格添加权限视作有修改权限" : "你没有表格修改权限");
				}
				if(!bl){
					bl = this.$check_action('/popular_science_information/view','add');
					console.log(bl ? "你有视图添加权限视作有添加权限" : "你没有视图添加权限");
				}
				if(!bl){
					bl = this.$check_action('/popular_science_information/view','set');
					console.log(bl ? "你有视图修改权限视作有修改权限" : "你没有视图修改权限");
				}
				if(!bl){
					bl = this.$check_action('/popular_science_information/view','get');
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
																															blur_comment_pet_profile(data) {
				this.form['pet_profile'] = data;
			},
			update_comment_pet_profile(data) {
				this.form['pet_profile'] = data;
			},
							},
		created() {
								this.get_list_pet_type();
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

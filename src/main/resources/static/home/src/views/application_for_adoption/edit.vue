<template>
	<div class="diy_edit page_application_for_adoption" id="application_for_adoption_edit">
		<div class='warp'>
			<div class='container'>
				<div class='row diy_edit_content_box'>
					<div class="form-item col-12 col-md-6" v-for="([key, item], index) in Object.entries(extra_info)" v-if="extra_info">
						<div class="diy_title">
							<span>{{ key }}</span>
						</div>
						<div class="diy_field diy_text">
							<span>{{ item }}</span>
						</div>
					</div>
								<div v-if="$check_field('set','animal_name') || $check_field('add','animal_name') || $check_field('get','animal_name')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								动物名称:
							</span>
						</div>
								<!-- 文本 -->
									<div class="diy_field diy_text">
							<div class="input-block" v-if="(form['animal_name'] && $check_field('set','animal_name')) || (!form['animal_name'] && $check_field('add','animal_name'))">
								<input type="text" id="form_animal_name" v-model="form['animal_name']" placeholder="请输入动物名称" v-if="(form['animal_name'] && $check_field('set','animal_name')) || (!form['animal_name'] && $check_field('add','animal_name'))"  :disabled="disabledObj['animal_name_isDisabled']"/>
															</div>
							<span v-else-if="$check_field('get','animal_name')">{{ form['animal_name'] }}</span>
						</div>
										</div>
											<div v-if="$check_field('set','animal_breed') || $check_field('add','animal_breed') || $check_field('get','animal_breed')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								动物品种:
							</span>
						</div>
								<!-- 文本 -->
									<div class="diy_field diy_text">
							<div class="input-block" v-if="(form['animal_breed'] && $check_field('set','animal_breed')) || (!form['animal_breed'] && $check_field('add','animal_breed'))">
								<input type="text" id="form_animal_breed" v-model="form['animal_breed']" placeholder="请输入动物品种" v-if="(form['animal_breed'] && $check_field('set','animal_breed')) || (!form['animal_breed'] && $check_field('add','animal_breed'))"  :disabled="disabledObj['animal_breed_isDisabled']"/>
															</div>
							<span v-else-if="$check_field('get','animal_breed')">{{ form['animal_breed'] }}</span>
						</div>
										</div>
											<div v-if="$check_field('set','pet_type') || $check_field('add','pet_type') || $check_field('get','pet_type')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								动物类型:
							</span>
						</div>
								<!-- 文本 -->
									<div class="diy_field diy_text">
							<div class="input-block" v-if="(form['pet_type'] && $check_field('set','pet_type')) || (!form['pet_type'] && $check_field('add','pet_type'))">
								<input type="text" id="form_pet_type" v-model="form['pet_type']" placeholder="请输入动物类型" v-if="(form['pet_type'] && $check_field('set','pet_type')) || (!form['pet_type'] && $check_field('add','pet_type'))"  :disabled="disabledObj['pet_type_isDisabled']"/>
															</div>
							<span v-else-if="$check_field('get','pet_type')">{{ form['pet_type'] }}</span>
						</div>
										</div>
											<div v-if="$check_field('set','animal_age') || $check_field('add','animal_age') || $check_field('get','animal_age')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								动物年龄:
							</span>
						</div>
								<!-- 文本 -->
									<div class="diy_field diy_text">
							<div class="input-block" v-if="(form['animal_age'] && $check_field('set','animal_age')) || (!form['animal_age'] && $check_field('add','animal_age'))">
								<input type="text" id="form_animal_age" v-model="form['animal_age']" placeholder="请输入动物年龄" v-if="(form['animal_age'] && $check_field('set','animal_age')) || (!form['animal_age'] && $check_field('add','animal_age'))"  :disabled="disabledObj['animal_age_isDisabled']"/>
															</div>
							<span v-else-if="$check_field('get','animal_age')">{{ form['animal_age'] }}</span>
						</div>
										</div>
											<div v-if="$check_field('set','animal_gender') || $check_field('add','animal_gender') || $check_field('get','animal_gender')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								动物性别:
							</span>
						</div>
								<!-- 文本 -->
									<div class="diy_field diy_text">
							<div class="input-block" v-if="(form['animal_gender'] && $check_field('set','animal_gender')) || (!form['animal_gender'] && $check_field('add','animal_gender'))">
								<input type="text" id="form_animal_gender" v-model="form['animal_gender']" placeholder="请输入动物性别" v-if="(form['animal_gender'] && $check_field('set','animal_gender')) || (!form['animal_gender'] && $check_field('add','animal_gender'))"  :disabled="disabledObj['animal_gender_isDisabled']"/>
															</div>
							<span v-else-if="$check_field('get','animal_gender')">{{ form['animal_gender'] }}</span>
						</div>
										</div>
									<div v-if="$check_field('set','ordinary_user') || $check_field('add','ordinary_user') || $check_field('get','ordinary_user')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								普通用户:
							</span>
						</div>
						<div class="diy_field diy_down">
							<select id="form_ordinary_user" :disabled="disabledObj['ordinary_user_isDisabled']" v-model="form['ordinary_user']" v-if="(form['ordinary_user'] && $check_field('set','ordinary_user')) || (!form['ordinary_user'] && $check_field('add','ordinary_user'))" >
								<option v-for="o in list_user_ordinary_user" :value="o['user_id']">
									{{o['nickname'] + '-' + o['username']}}
								</option>
							</select>
							<span v-else-if="$check_field('get','ordinary_user')">{{ get_user_info("ordinary_user", form['ordinary_user']) }}</span>
						</div>
					</div>
									<div v-if="$check_field('set','user_name') || $check_field('add','user_name') || $check_field('get','user_name')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								用户姓名:
							</span>
						</div>
								<!-- 文本 -->
									<div class="diy_field diy_text">
							<div class="input-block" v-if="(form['user_name'] && $check_field('set','user_name')) || (!form['user_name'] && $check_field('add','user_name'))">
								<input type="text" id="form_user_name" v-model="form['user_name']" placeholder="请输入用户姓名" v-if="(form['user_name'] && $check_field('set','user_name')) || (!form['user_name'] && $check_field('add','user_name'))"  :disabled="disabledObj['user_name_isDisabled']"/>
															</div>
							<span v-else-if="$check_field('get','user_name')">{{ form['user_name'] }}</span>
						</div>
										</div>
											<div v-if="$check_field('set','user_phone') || $check_field('add','user_phone') || $check_field('get','user_phone')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								用户电话:
							</span>
						</div>
								<!-- 文本 -->
									<div class="diy_field diy_text">
							<div class="input-block" v-if="(form['user_phone'] && $check_field('set','user_phone')) || (!form['user_phone'] && $check_field('add','user_phone'))">
								<input type="text" id="form_user_phone" v-model="form['user_phone']" placeholder="请输入用户电话" v-if="(form['user_phone'] && $check_field('set','user_phone')) || (!form['user_phone'] && $check_field('add','user_phone'))"  :disabled="disabledObj['user_phone_isDisabled']"/>
															</div>
							<span v-else-if="$check_field('get','user_phone')">{{ form['user_phone'] }}</span>
						</div>
										</div>
											<div v-if="$check_field('set','qualification_for_adoption') || $check_field('add','qualification_for_adoption') || $check_field('get','qualification_for_adoption')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								领养资质:
							</span>
						</div>
								<!-- 文件 -->
						<input type="file" style="display: none;" id="form_file_qualification_for_adoption" title="qualification_for_adoption" @change="change_file($event.target.files,'qualification_for_adoption')"/>
						<!-- 修改权限 -->
						<div class="diy_field diy_img" v-if="form['qualification_for_adoption'] && $check_field('set','qualification_for_adoption')">
							<label for="form_file_qualification_for_adoption">
								<!--<span>{{form['qualification_for_adoption']}} </span>-->
								<a :href="$fullUrl(form['qualification_for_adoption'])" target="_blank" style="color: rgb(64, 158, 255);">点击下载</a>
							</label>
						</div>
						<!-- 添加权限 -->
						<div class="diy_field diy_img" v-else-if="!form['qualification_for_adoption'] && $check_field('add','qualification_for_adoption')">
							<label for="form_file_qualification_for_adoption">
								<div class="btn_add_img">
									<span>+</span>
								</div>
							</label>
						</div>
						<!-- 查询权限 -->
						<div class="diy_field diy_img" v-else-if="$check_field('get','qualification_for_adoption')">
							<span>{{form['qualification_for_adoption']}} </span>
						</div>
							</div>
											<div v-if="$check_field('set','application_date') || $check_field('add','application_date') || $check_field('get','application_date')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								申请日期:
							</span>
						</div>
								<!-- 日期 -->
						<div class="diy_field diy_date">
							<input type="date" :disabled="disabledObj['application_date_isDisabled']" id="form_application_date" v-model="form['application_date']" placeholder="请输入申请日期" v-if="(form['application_date'] && $check_field('set','application_date')) || (!form['application_date'] && $check_field('add','application_date'))"/>
							<span v-else-if="$check_field('get','application_date')">{{ form['application_date'] }}</span>
						</div>
							</div>
											<div v-if="$check_field('set','number_of_adoption') || $check_field('add','number_of_adoption') || $check_field('get','number_of_adoption')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								领养次数:
							</span>
						</div>
								<!-- 选项 -->
						<div class="diy_field diy_down">
							<select id="form_number_of_adoption" v-model="form['number_of_adoption']" v-if="(form['number_of_adoption'] && $check_field('set','number_of_adoption')) || (!form['number_of_adoption'] && $check_field('add','number_of_adoption'))" >
								<option v-for="o in list_number_of_adoption" :value="o">
									{{o}}
								</option>
							</select>
							<span v-else-if="$check_field('get','number_of_adoption')">{{ form['number_of_adoption'] }}</span>
						</div>
							</div>
											<div v-if="$check_field('set','adoption_remarks') || $check_field('add','adoption_remarks') || $check_field('get','adoption_remarks')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								领养备注:
							</span>
						</div>
								<!-- 多文本 -->
						<div class="diy_field diy_desc">
							<textarea id="form_adoption_remarks" v-model="form['adoption_remarks']" v-if="(form['adoption_remarks'] && $check_field('set','adoption_remarks')) || (!form['adoption_remarks'] && $check_field('add','adoption_remarks'))" :disabled="disabledObj['adoption_remarks_isDisabled']" />
							<span v-else-if="$check_field('get','adoption_remarks')">{{ form['adoption_remarks'] }}</span>
						</div>
							</div>
			


					<div v-if="$check_examine()" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								审核状态:
							</span>
						</div>
						<div class="diy_field diy_select" v-if="$check_action('/application_for_adoption/edit','examine')">
							<!--<span> {{ form['examine_state'] }} </span>-->
							<select v-model="form['examine_state']">
								<option value="未审核">
									未审核
								</option>
								<option value="已通过">
									已通过
								</option>
								<option value="未通过">
									未通过
								</option>
							</select>
						</div>
						<div class="diy_field diy_text" v-else>
							<span>
								{{ form['examine_state'] }}
							</span>
						</div>
					</div>
					<div v-if="$check_examine()" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								审核回复:
							</span>
						</div>
						<div class="diy_field diy_desc" v-if="$check_action('/application_for_adoption/edit','examine')">
							<textarea v-model="form['examine_reply']"></textarea>
						</div>
						<div class="diy_field diy_text" v-else>
							<span>
								{{ form['examine_reply'] }}
							</span>
						</div>
					</div>


				</div>
				<div class="diy_edit_submit_box row">
					<div class="col-12">
						<div class="btn_box">
							<button class="btn_submit" @click="submit()">提交</button>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
</template>

<script>
	import mixin from "@/mixins/page.js";
												                        													export default {
		mixins: [mixin],
		components: {
																																																																},
		data() {
			return {
				url_get_obj: "~/api/application_for_adoption/get_obj?",
				url_add: "~/api/application_for_adoption/add?",
				url_set: "~/api/application_for_adoption/set?",
				url_upload: "~/api/application_for_adoption/upload?",
				url_get_list: "~/api/application_for_adoption/get_list?",
																												// 登录权限
				oauth: {
					"signIn": true,
					"user_group": []
				},

				// 查询条件
				query: {
						"animal_name": "",
							"animal_breed": "",
							"pet_type": "",
							"animal_age": "",
							"animal_gender": "",
							"ordinary_user": 0,
							"user_name": "",
							"user_phone": "",
							"qualification_for_adoption": "",
							"application_date": "",
							"number_of_adoption": "",
							"adoption_remarks": "",
						"application_for_adoption_id": 0,
				},

				obj: {
						"animal_name":  '', // 动物名称
							"animal_breed":  '', // 动物品种
							"pet_type":  '', // 动物类型
							"animal_age":  '', // 动物年龄
							"animal_gender":  '', // 动物性别
							"ordinary_user": 0, // 普通用户
							"user_name":  '', // 用户姓名
							"user_phone":  '', // 用户电话
							"qualification_for_adoption":  '', // 领养资质
							"application_date": new Date().getTime(),
							"number_of_adoption":  '', // 领养次数
							"adoption_remarks":  '', // 领养备注
						"examine_state": "未审核",
					"examine_reply": "",
					"application_for_adoption_id": 0,
					"create_by": this.$store.state.user.user_id,
				},

				// 表单字段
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
							"application_date": new Date().getTime(),
							"number_of_adoption":  '', // 领养次数
							"adoption_remarks":  '', // 领养备注
						"examine_state": "未审核",
					"examine_reply": "",
					"application_for_adoption_id": 0,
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
																					// 领养次数选项列表
				list_number_of_adoption: ['1'],
						
				// ID字段
				field: "application_for_adoption_id",

																extra_info: {},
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
																																																																																																																		formatDateValue(value) {
		  const date = new Date(value);
		  return `${date.getFullYear()}-${(date.getMonth() + 1).toString().padStart(2, '0')}-${date.getDate().toString().padStart(2, '0')}`;
		},
		  
		async submit(param, func){
					if (!param) {
				param = this.form;
			}
			param.create_by = this.$store.state.user.user_id;
													if(this.extra_info && Object.keys(this.extra_info).length > 0){
					param.extra = JSON.stringify(this.extra_info);
				}
			var pm = this.events("submit_before", Object.assign({}, param)) || param;
			var msg = await this.events("submit_check", pm);
			var ret;
			if (msg) {
				this.$toast(msg, 'danger');
			} else {
																																																																									if(pm["application_date"]){
				pm["application_date"] = this.$toTime(pm["application_date"], "yyyy-MM-dd");
			}
																				let submitForm = JSON.parse(JSON.stringify(pm));
					ret = this.events("submit_main", submitForm, func);
			}
			return ret;
		},

																																																																																								submit_after(json, func) {
						if(!this.form.application_for_adoption_id){
																					setTimeout(() => {
								this.$router.go(-1);
							}, 1000);
						}else{
							this.$router.go(-1);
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
																				var adoption_remarks_SensitiveWords = await this.filterSensitiveWords(param.adoption_remarks)
		if(adoption_remarks_SensitiveWords.length > 0){
			return '领养备注中包含敏感词: ' + adoption_remarks_SensitiveWords.join(',')
		}
	        return null;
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
					async get_user_session_ordinary_user(){
				var _this = this;
				var json = await this.$get("~/api/user_group/get_obj?name=普通用户");
				if(json.result && json.result.obj){
					var source_table = json.result.obj.source_table;
					var user_id = _this.$store.state.user.user_id;
					if (user_id){
						var url = "~/api/"+source_table+"/get_obj?"
						this.$get(url, {"user_id":_this.$store.state.user.user_id}, function(res) {
							if (res.result && res.result.obj) {
								var arr = []
								for (let key in res.result.obj) {
									arr.push(key)
								}
								var arrForm = []
								for (let key in _this.form) {
									arrForm.push(key)
								}
								_this.form["ordinary_user"] = user_id
								_this.disabledObj['ordinary_user' + '_isDisabled'] = true
								for (var i=0;i<arr.length;i++){
                  if (arr[i]!=='examine_state' && arr[i]!=='examine_reply') {
                    for (var j = 0; j < arrForm.length; j++) {
                      if (arr[i] === arrForm[j]) {
                        if (arr[i] !== "ordinary_user" && arr[i] !== "create_by") {
                          _this.form[arrForm[j]] = res.result.obj[arr[i]]
                          _this.disabledObj[arrForm[j] + '_isDisabled'] = true
                          break;
                        }
                      }
                    }
                  }
								}
							}
						});
					}
				}
				else if(json.error){
					console.error(json.error);
				}
			},
	
				
				
				
				
				
				
		  		get_user_info(name,id){
				var obj = null;
            				  if (name == 'ordinary_user'){
					  obj = this.list_user_ordinary_user.getObj({"user_id":id});
				  }
              				var ret = "";
				if(obj){
				  ret = obj.nickname+"-"+obj.username;
				}
				return ret;
			},
			/**
			 * 修改文件
			 * @param { Object } files 上传文件对象
			 * @param { String } str 表单的属性名
			 */
			change_file(files, str) {
				var form = new FormData();
				form.append("file", files[0]);
				this.$post("~/api/application_for_adoption/upload?", form, (res) => {
					if (res.result) {
						this.form[str] = res.result.url;
					} else if (res.error) {
						this.$toast(res.error.message);
					}
				});
			},
			
			/**
			 * 修改文件
			 * @param { Object } files 上传文件对象
			 * @param { String } str 表单的属性名
			 */
			change_file_multiple(files, str) {
				let _this = this;
				var form = new FormData();
				for (var i = 0; i < files.length; i++) {
					form.set("file", files[i]);
					_this.$post("~/api/application_for_adoption/upload?", form, (res) => {
						if (res.result) {
							if (_this.form[str].length > 0) {
								_this.form[str].push(res.result.url);
							} else {
								_this.form[str] = [res.result.url];
							}
						} else if (res.error) {
							_this.$toast(res.error.message);
						}
					});
				}
			},

			/**
			 * 获取对象后获取缓存表单
			 * @param {Object} json
			 * @param {Object} func
			 */
			get_obj_before(param){
				var extra_info = $.db.get("extra_info");
				if (extra_info) {
					this.extra_info = extra_info;
				}
				$.db.del("extra_info");
				var form = $.db.get("form");
				// if (form) {
        //   delete(form.examine_state)
        //   delete(form.examine_reply)
        //   this.obj = $.push(this.obj ,form);
				// 	this.form = $.push(this.form ,form);
				// }
				// var arr = []
				// for (let key in form) {
				// 	arr.push(key)
				// }
				// for (var i=0;i<arr.length;i++){
				// 	this.disabledObj[arr[i] + '_isDisabled'] = true
				// }
        if (form) {
          var arr = []
          for (let key in form) {
            arr.push(key)
          }
          var arrForm = []
          for (let key in this.form) {
            arrForm.push(key)
          }
          for (var i=0;i<arr.length;i++){
            if (arr[i]!=='examine_state' && arr[i]!=='examine_reply' && arr[i] !== "create_by") {
              for (var j = 0; j < arrForm.length; j++) {
                if (arrForm[j] === arr[i]) {
                  this.form[arrForm[j]] = form[arr[i]]
                  this.obj[arrForm[j]] = form[arr[i]]
                  this.disabledObj[arrForm[j] + '_isDisabled'] = true
                  break;
                }
              }
			  if(arr[i] === "source_table"){
			  	this.form['source_table'] = form[arr[i]]
			  }
			  if(arr[i] === "source_id"){
			  	this.form['source_id'] = form[arr[i]]
			  }
			  if(arr[i] === "source_user_id"){
			  	this.form['source_user_id'] = form[arr[i]]
			  }
            }
          }
        }
																																						        if (this.form["application_date"] && JSON.stringify(this.form["application_date"]).indexOf("-")===-1) {
          this.form["application_date"] = this.$toTime(parseInt(this.form["application_date"]), "yyyy-MM-dd")
        }
											
        $.db.del("form");
				return param;
			},
															/**
			 * 获取对象后获取缓存表单
			 * @param {Object} json
			 * @param {Object} func
			 */
			get_obj_after(json ,func){
				// var form = $.db.get("form");
				// var obj = Object.assign({} ,form ,this.obj);
				// if (obj) {
        //   delete(obj.examine_state)
        //   delete(obj.examine_reply)
				// 	this.obj = $.push(this.obj ,obj);
				// }
				// if (form) {
        //   delete(form.examine_state)
        //   delete(form.examine_reply)
				// 	this.form = $.push(this.form ,form);
				// }

				if(func){
					func(json);
				}
			},

																																																															},
		created() {
																						this.get_user_session_ordinary_user();
					this.get_list_user_ordinary_user();
																																													this.form['number_of_adoption'] = this.list_number_of_adoption[0];
				},
	}
</script>

<style>
	.diy_compute{
		line-height: 40px;
	}
	.diy_field.diy_img_multiple{
		margin: 0;
	}
	.diy_field.diy_img_multiple div{
		float: left;
		position: relative;
		margin: 0 10px 10px 0;
	}
	.diy_field.diy_img_multiple img{
		height: 100px;
		width: auto;
	}
	.diy_field.diy_img_multiple span{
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



.input-block{
    display: flex;
    align-items: center;
}
.input-block .units{
    font-size: 14px;
    color: #666;
}
</style>

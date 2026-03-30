<template>
	<div class="diy_edit page_activity_registration" id="activity_registration_edit">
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
								<div v-if="$check_field('set','activity_name') || $check_field('add','activity_name') || $check_field('get','activity_name')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								活动名称:
							</span>
						</div>
								<!-- 文本 -->
									<div class="diy_field diy_text">
							<div class="input-block" v-if="(form['activity_name'] && $check_field('set','activity_name')) || (!form['activity_name'] && $check_field('add','activity_name'))">
								<input type="text" id="form_activity_name" v-model="form['activity_name']" placeholder="请输入活动名称" v-if="(form['activity_name'] && $check_field('set','activity_name')) || (!form['activity_name'] && $check_field('add','activity_name'))"  :disabled="disabledObj['activity_name_isDisabled']"/>
															</div>
							<span v-else-if="$check_field('get','activity_name')">{{ form['activity_name'] }}</span>
						</div>
										</div>
											<div v-if="$check_field('set','activity_number') || $check_field('add','activity_number') || $check_field('get','activity_number')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								活动编号:
							</span>
						</div>
								<!-- 文本 -->
									<div class="diy_field diy_text">
							<div class="input-block" v-if="(form['activity_number'] && $check_field('set','activity_number')) || (!form['activity_number'] && $check_field('add','activity_number'))">
								<input type="text" id="form_activity_number" v-model="form['activity_number']" placeholder="请输入活动编号" v-if="(form['activity_number'] && $check_field('set','activity_number')) || (!form['activity_number'] && $check_field('add','activity_number'))"  :disabled="disabledObj['activity_number_isDisabled']"/>
															</div>
							<span v-else-if="$check_field('get','activity_number')">{{ form['activity_number'] }}</span>
						</div>
										</div>
											<div v-if="$check_field('set','activity_date') || $check_field('add','activity_date') || $check_field('get','activity_date')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								活动日期:
							</span>
						</div>
								<!-- 日期 -->
						<div class="diy_field diy_date">
							<input type="date" :disabled="disabledObj['activity_date_isDisabled']" id="form_activity_date" v-model="form['activity_date']" placeholder="请输入活动日期" v-if="(form['activity_date'] && $check_field('set','activity_date')) || (!form['activity_date'] && $check_field('add','activity_date'))"/>
							<span v-else-if="$check_field('get','activity_date')">{{ form['activity_date'] }}</span>
						</div>
							</div>
											<div v-if="$check_field('set','activity_location') || $check_field('add','activity_location') || $check_field('get','activity_location')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								活动地点:
							</span>
						</div>
								<!-- 文本 -->
									<div class="diy_field diy_text">
							<div class="input-block" v-if="(form['activity_location'] && $check_field('set','activity_location')) || (!form['activity_location'] && $check_field('add','activity_location'))">
								<input type="text" id="form_activity_location" v-model="form['activity_location']" placeholder="请输入活动地点" v-if="(form['activity_location'] && $check_field('set','activity_location')) || (!form['activity_location'] && $check_field('add','activity_location'))"  :disabled="disabledObj['activity_location_isDisabled']"/>
															</div>
							<span v-else-if="$check_field('get','activity_location')">{{ form['activity_location'] }}</span>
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
									<div v-if="$check_field('set','number_of_enrolment') || $check_field('add','number_of_enrolment') || $check_field('get','number_of_enrolment')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								报名人数:
							</span>
						</div>
								<!-- 数字 -->
						<div class="diy_field diy_number">
							<div class="input-block" v-if="(form['number_of_enrolment'] && $check_field('set','number_of_enrolment')) || (!form['number_of_enrolment'] && $check_field('add','number_of_enrolment'))">
								<input type="number" id="form_number_of_enrolment" v-model.number="form['number_of_enrolment']" placeholder="请输入报名人数" :disabled="disabledObj['number_of_enrolment_isDisabled']" />
															</div>
							<span v-else-if="$check_field('get','number_of_enrolment')">{{ form['number_of_enrolment'] }}</span>
						</div>
							</div>
											<div v-if="$check_field('set','registration_date') || $check_field('add','registration_date') || $check_field('get','registration_date')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								报名日期:
							</span>
						</div>
								<!-- 日期 -->
						<div class="diy_field diy_date">
							<input type="date" :disabled="disabledObj['registration_date_isDisabled']" id="form_registration_date" v-model="form['registration_date']" placeholder="请输入报名日期" v-if="(form['registration_date'] && $check_field('set','registration_date')) || (!form['registration_date'] && $check_field('add','registration_date'))"/>
							<span v-else-if="$check_field('get','registration_date')">{{ form['registration_date'] }}</span>
						</div>
							</div>
											<div v-if="$check_field('set','registration_remarks') || $check_field('add','registration_remarks') || $check_field('get','registration_remarks')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								报名备注:
							</span>
						</div>
								<!-- 多文本 -->
						<div class="diy_field diy_desc">
							<textarea id="form_registration_remarks" v-model="form['registration_remarks']" v-if="(form['registration_remarks'] && $check_field('set','registration_remarks')) || (!form['registration_remarks'] && $check_field('add','registration_remarks'))" :disabled="disabledObj['registration_remarks_isDisabled']" />
							<span v-else-if="$check_field('get','registration_remarks')">{{ form['registration_remarks'] }}</span>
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
				url_get_obj: "~/api/activity_registration/get_obj?",
				url_add: "~/api/activity_registration/add?",
				url_set: "~/api/activity_registration/set?",
				url_upload: "~/api/activity_registration/upload?",
				url_get_list: "~/api/activity_registration/get_list?",
																				// 登录权限
				oauth: {
					"signIn": true,
					"user_group": []
				},

				// 查询条件
				query: {
						"activity_name": "",
							"activity_number": "",
							"activity_date": "",
							"activity_location": "",
							"ordinary_user": 0,
							"number_of_enrolment": 0,
							"registration_date": "",
							"registration_remarks": "",
						"activity_registration_id": 0,
				},

				obj: {
						"activity_name":  '', // 活动名称
							"activity_number":  '', // 活动编号
							"activity_date": new Date().getTime(),
							"activity_location":  '', // 活动地点
							"ordinary_user": 0, // 普通用户
							"number_of_enrolment":  0, // 报名人数
							"registration_date": new Date().getTime(),
							"registration_remarks":  '', // 报名备注
						"activity_registration_id": 0,
					"create_by": this.$store.state.user.user_id,
				},

				// 表单字段
				form: {
						"activity_name":  '', // 活动名称
							"activity_number":  '', // 活动编号
							"activity_date": new Date().getTime(),
							"activity_location":  '', // 活动地点
							"ordinary_user": 0, // 普通用户
							"number_of_enrolment":  0, // 报名人数
							"registration_date": new Date().getTime(),
							"registration_remarks":  '', // 报名备注
						"activity_registration_id": 0,
				},
				disabledObj:{
						"activity_name_isDisabled": false,
							"activity_number_isDisabled": false,
							"activity_date_isDisabled": false,
							"activity_location_isDisabled": false,
							"ordinary_user_isDisabled": false,
									"registration_date_isDisabled": false,
							"registration_remarks_isDisabled": false,
					},

																		// 用户列表
				list_user_ordinary_user: [],
											
				// ID字段
				field: "activity_registration_id",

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
																								if(pm["activity_date"]){
				pm["activity_date"] = this.$toTime(pm["activity_date"], "yyyy-MM-dd");
			}
																																	if(pm["registration_date"]){
				pm["registration_date"] = this.$toTime(pm["registration_date"], "yyyy-MM-dd");
			}
													let submitForm = JSON.parse(JSON.stringify(pm));
					ret = this.events("submit_main", submitForm, func);
			}
			return ret;
		},

																																																																																					  																																				submit_after(json, func) {
						if(!this.form.activity_registration_id){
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
															if (!param.activity_date){
			return "活动日期不能为空";
		}
																											if (!param.registration_date){
			return "报名日期不能为空";
		}
														var registration_remarks_SensitiveWords = await this.filterSensitiveWords(param.registration_remarks)
		if(registration_remarks_SensitiveWords.length > 0){
			return '报名备注中包含敏感词: ' + registration_remarks_SensitiveWords.join(',')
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
				this.$post("~/api/activity_registration/upload?", form, (res) => {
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
					_this.$post("~/api/activity_registration/upload?", form, (res) => {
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
										        if (this.form["activity_date"] && JSON.stringify(this.form["activity_date"]).indexOf("-")===-1) {
          this.form["activity_date"] = this.$toTime(parseInt(this.form["activity_date"]), "yyyy-MM-dd")
        }
																	        if (this.form["registration_date"] && JSON.stringify(this.form["registration_date"]).indexOf("-")===-1) {
          this.form["registration_date"] = this.$toTime(parseInt(this.form["registration_date"]), "yyyy-MM-dd")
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

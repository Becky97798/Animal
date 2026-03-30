<template>
	<div class="diy_edit page_rescue_information" id="rescue_information_edit">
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
								<div v-if="$check_field('set','rescue_title') || $check_field('add','rescue_title') || $check_field('get','rescue_title')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								救助标题:
							</span>
						</div>
								<!-- 文本 -->
									<div class="diy_field diy_text">
							<div class="input-block" v-if="(form['rescue_title'] && $check_field('set','rescue_title')) || (!form['rescue_title'] && $check_field('add','rescue_title'))">
								<input type="text" id="form_rescue_title" v-model="form['rescue_title']" placeholder="请输入救助标题" v-if="(form['rescue_title'] && $check_field('set','rescue_title')) || (!form['rescue_title'] && $check_field('add','rescue_title'))"  :disabled="disabledObj['rescue_title_isDisabled']"/>
															</div>
							<span v-else-if="$check_field('get','rescue_title')">{{ form['rescue_title'] }}</span>
						</div>
										</div>
											<div v-if="$check_field('set','animal_number') || $check_field('add','animal_number') || $check_field('get','animal_number')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								动物编号:
							</span>
						</div>
								<!-- 文本 -->
									<div class="diy_field diy_text">
							<div class="input-block" v-if="(form['animal_number'] && $check_field('set','animal_number')) || (!form['animal_number'] && $check_field('add','animal_number'))">
								<input type="text" id="form_animal_number" v-model="form['animal_number']" placeholder="请输入动物编号" :disabled="true"/>
															</div>
							<span v-else-if="$check_field('get','animal_number')">{{ form['animal_number'] }}</span>
						</div>
										</div>
											<div v-if="$check_field('set','animal_type') || $check_field('add','animal_type') || $check_field('get','animal_type')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								动物类型:
							</span>
						</div>
								<!-- 选项 -->
						<div class="diy_field diy_down">
							<el-cascader id="animal_type" v-model="form['animal_type']" :options="animal_type_tree" :props="animal_type_cascader" :show-all-levels="false" clearable 
								placeholder="请选择动物类型" 								v-if="(form['rescue_information_id'] && $check_field('set', 'animal_type')) || (!form['rescue_information_id'] && $check_field('add', 'animal_type'))">
							</el-cascader>
							<span v-else-if="$check_field('get','animal_type')">{{ form['animal_type'] }}</span>
						</div>
							</div>
											<div v-if="$check_field('set','animal_age') || $check_field('add','animal_age') || $check_field('get','animal_age')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								动物年龄:
							</span>
						</div>
								<!-- 选项 -->
						<div class="diy_field diy_down">
							<select id="form_animal_age" v-model="form['animal_age']" v-if="(form['animal_age'] && $check_field('set','animal_age')) || (!form['animal_age'] && $check_field('add','animal_age'))" >
								<option v-for="o in list_animal_age" :value="o">
									{{o}}
								</option>
							</select>
							<span v-else-if="$check_field('get','animal_age')">{{ form['animal_age'] }}</span>
						</div>
							</div>
											<div v-if="$check_field('set','animal_gender') || $check_field('add','animal_gender') || $check_field('get','animal_gender')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								动物性别:
							</span>
						</div>
								<!-- 选项 -->
						<div class="diy_field diy_down">
							<select id="form_animal_gender" v-model="form['animal_gender']" v-if="(form['animal_gender'] && $check_field('set','animal_gender')) || (!form['animal_gender'] && $check_field('add','animal_gender'))" >
								<option v-for="o in list_animal_gender" :value="o">
									{{o}}
								</option>
							</select>
							<span v-else-if="$check_field('get','animal_gender')">{{ form['animal_gender'] }}</span>
						</div>
							</div>
											<div v-if="$check_field('set','health_status') || $check_field('add','health_status') || $check_field('get','health_status')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								健康状态:
							</span>
						</div>
								<!-- 选项 -->
						<div class="diy_field diy_down">
							<select id="form_health_status" v-model="form['health_status']" v-if="(form['health_status'] && $check_field('set','health_status')) || (!form['health_status'] && $check_field('add','health_status'))" >
								<option v-for="o in list_health_status" :value="o">
									{{o}}
								</option>
							</select>
							<span v-else-if="$check_field('get','health_status')">{{ form['health_status'] }}</span>
						</div>
							</div>
											<div v-if="$check_field('set','whether_relatives') || $check_field('add','whether_relatives') || $check_field('get','whether_relatives')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								是否亲人:
							</span>
						</div>
								<!-- 选项 -->
						<div class="diy_field diy_down">
							<select id="form_whether_relatives" v-model="form['whether_relatives']" v-if="(form['whether_relatives'] && $check_field('set','whether_relatives')) || (!form['whether_relatives'] && $check_field('add','whether_relatives'))" >
								<option v-for="o in list_whether_relatives" :value="o">
									{{o}}
								</option>
							</select>
							<span v-else-if="$check_field('get','whether_relatives')">{{ form['whether_relatives'] }}</span>
						</div>
							</div>
											<div v-if="$check_field('set','animal_photos') || $check_field('add','animal_photos') || $check_field('get','animal_photos')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								动物相片:
							</span>
						</div>
								<!-- 图片 -->
						<input type="file" :disabled="disabledObj['animal_photos_isDisabled']" style="display: none;" id="form_img_animal_photos" title="animal_photos" @change="change_file($event.target.files,'animal_photos')"/>
						<!-- 修改权限 -->
						<div class="diy_field diy_img" v-if="form['animal_photos'] && $check_field('set','animal_photos')">
							<label for="form_img_animal_photos">
								<img :src="$fullUrl(form['animal_photos'])" />
							</label>
						</div>
						<!-- 添加权限 -->
						<div class="diy_field diy_img" v-else-if="!form['animal_photos'] && $check_field('add','animal_photos')">
							<label for="form_img_animal_photos">
								<div class="btn_add_img">
									<span>+</span>
								</div>
							</label>
						</div>
						<!-- 查询权限 -->
						<div class="diy_field diy_img" v-else-if="$check_field('get','animal_photos')">
							<img :src="$fullUrl(form['animal_photos'])" />
						</div>
							</div>
											<div v-if="$check_field('set','discovery_time') || $check_field('add','discovery_time') || $check_field('get','discovery_time')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								发现时间:
							</span>
						</div>
								<!-- 日期 -->
						<div class="diy_field diy_date">
							<input type="date" :disabled="disabledObj['discovery_time_isDisabled']" id="form_discovery_time" v-model="form['discovery_time']" placeholder="请输入发现时间" v-if="(form['discovery_time'] && $check_field('set','discovery_time')) || (!form['discovery_time'] && $check_field('add','discovery_time'))"/>
							<span v-else-if="$check_field('get','discovery_time')">{{ form['discovery_time'] }}</span>
						</div>
							</div>
											<div v-if="$check_field('set','discovery_location') || $check_field('add','discovery_location') || $check_field('get','discovery_location')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								发现地点:
							</span>
						</div>
								<!-- 文本 -->
									<div class="diy_field diy_text">
							<div class="input-block" v-if="(form['discovery_location'] && $check_field('set','discovery_location')) || (!form['discovery_location'] && $check_field('add','discovery_location'))">
								<input type="text" id="form_discovery_location" v-model="form['discovery_location']" placeholder="请输入发现地点" v-if="(form['discovery_location'] && $check_field('set','discovery_location')) || (!form['discovery_location'] && $check_field('add','discovery_location'))"  :disabled="disabledObj['discovery_location_isDisabled']"/>
															</div>
							<span v-else-if="$check_field('get','discovery_location')">{{ form['discovery_location'] }}</span>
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
											<div v-if="$check_field('set','specificss_introduction') || $check_field('add','specificss_introduction') || $check_field('get','specificss_introduction')" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								详情简介:
							</span>
						</div>
								<!-- 多文本 -->
						<div class="diy_field diy_desc">
							<textarea id="form_specificss_introduction" v-model="form['specificss_introduction']" v-if="(form['specificss_introduction'] && $check_field('set','specificss_introduction')) || (!form['specificss_introduction'] && $check_field('add','specificss_introduction'))" :disabled="disabledObj['specificss_introduction_isDisabled']" />
							<span v-else-if="$check_field('get','specificss_introduction')">{{ form['specificss_introduction'] }}</span>
						</div>
							</div>
			


					<div v-if="$check_examine()" class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>
								审核状态:
							</span>
						</div>
						<div class="diy_field diy_select" v-if="$check_action('/rescue_information/edit','examine')">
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
						<div class="diy_field diy_desc" v-if="$check_action('/rescue_information/edit','examine')">
							<textarea v-model="form['examine_reply']"></textarea>
						</div>
						<div class="diy_field diy_text" v-else>
							<span>
								{{ form['examine_reply'] }}
							</span>
						</div>
					</div>


					<!-- 详细地址 -->
					<div class="form-item col-12 col-md-6">
						<div class="diy_title">
							<span>详细地址:
						</span>
						</div>
						<div class="diy_field diy_text">
							<input type="text" id="mark_address" v-model="form['mark_address']" placeholder="请输入详细地址" />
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
	import { baiduMap } from "@/utils/baidu_map.js";
														                            															export default {
		mixins: [mixin],
		components: {
																																																																										},
		data() {
			return {
				url_get_obj: "~/api/rescue_information/get_obj?",
				url_add: "~/api/rescue_information/add?",
				url_set: "~/api/rescue_information/set?",
				url_upload: "~/api/rescue_information/upload?",
				url_get_list: "~/api/rescue_information/get_list?",
										animal_type_cascader: {
					value: 'pet_type',
					label: 'pet_type',
					children: 'children',
					emitPath: false,
					expandTrigger: 'hover',
				},
				// 树形数据
				animal_type_tree: [],
																											// 登录权限
				oauth: {
					"signIn": true,
					"user_group": []
				},

				// 查询条件
				query: {
						"rescue_title": "",
							"animal_number": "",
							"animal_type": "",
							"animal_age": "",
							"animal_gender": "",
							"health_status": "",
							"whether_relatives": "",
							"animal_photos": "",
							"discovery_time": "",
							"discovery_location": "",
							"ordinary_user": 0,
							"user_name": "",
							"user_phone": "",
							"specificss_introduction": "",
						"rescue_information_id": 0,
				},

				obj: {
						"rescue_title":  '', // 救助标题
							"animal_number": this.$get_stamp(), // 动物编号
							"animal_type":  '', // 动物类型
							"animal_age":  '', // 动物年龄
							"animal_gender":  '', // 动物性别
							"health_status":  '', // 健康状态
							"whether_relatives":  '', // 是否亲人
							"animal_photos":  '', // 动物相片
							"discovery_time": new Date().getTime(),
							"discovery_location":  '', // 发现地点
							"ordinary_user": 0, // 普通用户
							"user_name":  '', // 用户姓名
							"user_phone":  '', // 用户电话
							"specificss_introduction":  '', // 详情简介
						"examine_state": "未审核",
					"examine_reply": "",
					"rescue_information_id": 0,
					"create_by": this.$store.state.user.user_id,
				},

				// 表单字段
				form: {
						"rescue_title":  '', // 救助标题
							"animal_number": this.$get_stamp(), // 动物编号
							"animal_type":  '', // 动物类型
							"animal_age":  '', // 动物年龄
							"animal_gender":  '', // 动物性别
							"health_status":  '', // 健康状态
							"whether_relatives":  '', // 是否亲人
							"animal_photos":  '', // 动物相片
							"discovery_time": new Date().getTime(),
							"discovery_location":  '', // 发现地点
							"ordinary_user": 0, // 普通用户
							"user_name":  '', // 用户姓名
							"user_phone":  '', // 用户电话
							"specificss_introduction":  '', // 详情简介
						"examine_state": "未审核",
					"examine_reply": "",
					"rescue_information_id": 0,
					"mark_address": "",	// 详细地址
					},
				disabledObj:{
						"rescue_title_isDisabled": false,
							"animal_number_isDisabled": false,
							"animal_type_isDisabled": false,
							"animal_age_isDisabled": false,
							"animal_gender_isDisabled": false,
							"health_status_isDisabled": false,
							"whether_relatives_isDisabled": false,
							"animal_photos_isDisabled": false,
							"discovery_time_isDisabled": false,
							"discovery_location_isDisabled": false,
							"ordinary_user_isDisabled": false,
							"user_name_isDisabled": false,
							"user_phone_isDisabled": false,
							"specificss_introduction_isDisabled": false,
					},

													// 动物类型选项列表
				list_animal_type: [""],
										// 动物年龄选项列表
				list_animal_age: ['幼崽','青年','成年','老年','未知'],
										// 动物性别选项列表
				list_animal_gender: ['公','母','未知'],
										// 健康状态选项列表
				list_health_status: ['病危','健康','轻微受伤','严重受伤'],
										// 是否亲人选项列表
				list_whether_relatives: ['是','否'],
																		// 用户列表
				list_user_ordinary_user: [],
											
				// ID字段
				field: "rescue_information_id",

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
		mounted() {
		  baiduMap().then((BMap) => {
		    this.initMap(BMap);
		  });
		},
		methods: {
																			initMap(BMap) {
			  // 创建地图实例
			  var ac = new BMap.Autocomplete({
			    input: "mark_address",
			    location: "中国",
			  });
			  // 监听选中地址事件
			  ac.addEventListener("onconfirm", (e) => {
			    const _value = e.item.value;
			    const value =
			      _value.province +
			      _value.city +
			      _value.district +
			      _value.street +
			      _value.business;
			    this.form.mark_address = value;
			  });
			},
			// 创建地址转经纬度
			getCoordinates(address) {
			  return new Promise((resolve, reject) => {
			    var myGeo = new BMap.Geocoder();
			    myGeo.getPoint(
			      address,
			      function (point) {
			        if (point) {
			          resolve(point);
			        } else {
			          reject("无法获取坐标，请检查地址是否正确");
			        }
			      },
			      "中国"
			    );
			  });
			},
																																																																																																																						formatDateValue(value) {
		  const date = new Date(value);
		  return `${date.getFullYear()}-${(date.getMonth() + 1).toString().padStart(2, '0')}-${date.getDate().toString().padStart(2, '0')}`;
		},
		  
		async submit(param, func){
					if (!param) {
				param = this.form;
			}
			param.create_by = this.$store.state.user.user_id;
							if (param["mark_address"]) {
				  const point = await this.getCoordinates(param["mark_address"]);
				  param["mark_lng"] = Number(point.lng.toFixed(8));
				  param["mark_lat"] = Number(point.lat.toFixed(8));
				};
													if(this.extra_info && Object.keys(this.extra_info).length > 0){
					param.extra = JSON.stringify(this.extra_info);
				}
			var pm = this.events("submit_before", Object.assign({}, param)) || param;
			var msg = await this.events("submit_check", pm);
			var ret;
			if (msg) {
				this.$toast(msg, 'danger');
			} else {
																																																																		if(pm["discovery_time"]){
				pm["discovery_time"] = this.$toTime(pm["discovery_time"], "yyyy-MM-dd");
			}
																																									let submitForm = JSON.parse(JSON.stringify(pm));
					ret = this.events("submit_main", submitForm, func);
			}
			return ret;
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
																																						var specificss_introduction_SensitiveWords = await this.filterSensitiveWords(param.specificss_introduction)
		if(specificss_introduction_SensitiveWords.length > 0){
			return '详情简介中包含敏感词: ' + specificss_introduction_SensitiveWords.join(',')
		}
	        return null;
      },
			
				
					/**
			 * 获取动物类型列表
			 */
			async get_list_animal_type() {
				let param = {}
																																																																																	var json = await this.$get("~/api/pet_type/get_list?",param);
				if(json.result && json.result.list){
					if (json.result.list.length > 0 && 'type' in json.result.list[0]) {
						json.result.list = json.result.list.filter(item => item.type == 1);
					}
			  					const hasFatherId = json.result.list.some(item => 'father_id' in item);
					if (hasFatherId) {
						this.animal_type_tree = this.build_animal_type_tree(json.result.list, 0);
					} else {
						this.animal_type_tree = json.result.list;
					}
			  				}
				else if(json.error){
					console.error(json.error);
				}
			},
									build_animal_type_tree(list, fatherId) {
				const tree = [];
				for (let item of list) {
					if (item.father_id === fatherId) {
					const children = this.build_animal_type_tree(list, item.pet_type_id);
					if (children.length > 0) {
						item.children = children;
					}
					tree.push(item);
					}
				}
				return tree;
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
				this.$post("~/api/rescue_information/upload?", form, (res) => {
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
					_this.$post("~/api/rescue_information/upload?", form, (res) => {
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
																																		        if (this.form["discovery_time"] && JSON.stringify(this.form["discovery_time"]).indexOf("-")===-1) {
          this.form["discovery_time"] = this.$toTime(parseInt(this.form["discovery_time"]), "yyyy-MM-dd")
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
										this.get_list_animal_type();
																															this.get_user_session_ordinary_user();
					this.get_list_user_ordinary_user();
																															this.form['animal_age'] = this.list_animal_age[0];
					this.form['animal_gender'] = this.list_animal_gender[0];
					this.form['health_status'] = this.list_health_status[0];
					this.form['whether_relatives'] = this.list_whether_relatives[0];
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

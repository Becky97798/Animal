<template>
	<el-main class="bg edit_wrap comtable_e">
		<el-form ref="form" :model="form" status-icon label-width="120px" v-if="is_view()">
		<el-row class="row_ce"> 
												<el-col v-if="$check_field('get','rescue_title') || $check_field('add','rescue_title') || $check_field('set','rescue_title')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="救助标题" prop="rescue_title">
															<el-input id="rescue_title" v-model="form['rescue_title']" placeholder="请输入救助标题"
							  v-if="(form['rescue_information_id'] && $check_field('set','rescue_title')) || (!form['rescue_information_id'] && $check_field('add','rescue_title'))" :disabled="disabledObj['rescue_title_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','rescue_title')">
						{{form['rescue_title']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','animal_number') || $check_field('add','animal_number') || $check_field('set','animal_number')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="动物编号" prop="animal_number">
															<el-input id="animal_number" v-model="form['animal_number']" placeholder="请输入动物编号"
							  v-if="(form['rescue_information_id'] && $check_field('set','animal_number')) || (!form['rescue_information_id'] && $check_field('add','animal_number'))" :disabled="true">
				  					</el-input>
					<div v-else-if="$check_field('get','animal_number')">
						{{form['animal_number']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','animal_type') || $check_field('add','animal_type') || $check_field('set','animal_type')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="动物类型" prop="animal_type">
											<el-cascader id="animal_type" v-model="form['animal_type']" :options="animal_type_tree" :props="animal_type_cascader" :show-all-levels="false" clearable 
      					placeholder="请选择动物类型" 
      					v-if="(form['rescue_information_id'] && $check_field('set', 'animal_type')) || (!form['rescue_information_id'] && $check_field('add', 'animal_type'))">
   		 			</el-cascader>
					<div v-else-if="$check_field('get','animal_type')">{{form['animal_type']}}</div>
										</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','animal_age') || $check_field('add','animal_age') || $check_field('set','animal_age')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="动物年龄" prop="animal_age">
											<el-select id="animal_age" v-model="form['animal_age']"
						v-if="(form['rescue_information_id'] && $check_field('set','animal_age')) || (!form['rescue_information_id'] && $check_field('add','animal_age'))">
						<el-option v-for="o in list_animal_age" :key="o" :label="o" :value="o">
						</el-option>
					</el-select>
					<div v-else-if="$check_field('get','animal_age')">{{form['animal_age']}}</div>
										</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','animal_gender') || $check_field('add','animal_gender') || $check_field('set','animal_gender')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="动物性别" prop="animal_gender">
											<el-select id="animal_gender" v-model="form['animal_gender']"
						v-if="(form['rescue_information_id'] && $check_field('set','animal_gender')) || (!form['rescue_information_id'] && $check_field('add','animal_gender'))">
						<el-option v-for="o in list_animal_gender" :key="o" :label="o" :value="o">
						</el-option>
					</el-select>
					<div v-else-if="$check_field('get','animal_gender')">{{form['animal_gender']}}</div>
										</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','health_status') || $check_field('add','health_status') || $check_field('set','health_status')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="健康状态" prop="health_status">
											<el-select id="health_status" v-model="form['health_status']"
						v-if="(form['rescue_information_id'] && $check_field('set','health_status')) || (!form['rescue_information_id'] && $check_field('add','health_status'))">
						<el-option v-for="o in list_health_status" :key="o" :label="o" :value="o">
						</el-option>
					</el-select>
					<div v-else-if="$check_field('get','health_status')">{{form['health_status']}}</div>
										</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','whether_relatives') || $check_field('add','whether_relatives') || $check_field('set','whether_relatives')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="是否亲人" prop="whether_relatives">
											<el-select id="whether_relatives" v-model="form['whether_relatives']"
						v-if="(form['rescue_information_id'] && $check_field('set','whether_relatives')) || (!form['rescue_information_id'] && $check_field('add','whether_relatives'))">
						<el-option v-for="o in list_whether_relatives" :key="o" :label="o" :value="o">
						</el-option>
					</el-select>
					<div v-else-if="$check_field('get','whether_relatives')">{{form['whether_relatives']}}</div>
										</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','animal_photos') || $check_field('add','animal_photos') || $check_field('set','animal_photos')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="动物相片" prop="animal_photos">
											<el-upload :disabled="disabledObj['animal_photos_isDisabled']" class="avatar-uploader" drag
						accept="image/gif, image/jpeg, image/png, image/jpg" action="" :http-request="upload_animal_photos"
						:show-file-list="false" v-if="(form['rescue_information_id'] && $check_field('set','animal_photos')) || (!form['rescue_information_id'] && $check_field('add','animal_photos'))">
						<img id="animal_photos" v-if="form['animal_photos']" :src="$fullUrl(form['animal_photos'])" class="avatar">
						<i v-else class="el-icon-plus avatar-uploader-icon"></i>
					</el-upload>
					<el-image v-else-if="$check_field('get','animal_photos')" style="width: 100px; height: 100px"
						:src="$fullUrl(form['animal_photos'])" :preview-src-list="[$fullUrl(form['animal_photos'])]">
						<div slot="error" class="image-slot">
							<img src="../../../public/img/error.png" style="width: 90px; height: 90px" />
						</div>
					</el-image>
										</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','discovery_time') || $check_field('add','discovery_time') || $check_field('set','discovery_time')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="发现时间" prop="discovery_time">
											<el-date-picker :disabled="disabledObj['discovery_time_isDisabled']" v-if="(form['rescue_information_id'] && $check_field('set','discovery_time')) || (!form['rescue_information_id'] && $check_field('add','discovery_time'))" id="discovery_time"
						v-model="form['discovery_time']" type="date" placeholder="选择日期" value-format="yyyy-MM-dd">
					</el-date-picker>
					<div v-else-if="$check_field('get','discovery_time')">{{form['discovery_time']}}</div>
										</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','discovery_location') || $check_field('add','discovery_location') || $check_field('set','discovery_location')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="发现地点" prop="discovery_location">
															<el-input id="discovery_location" v-model="form['discovery_location']" placeholder="请输入发现地点"
							  v-if="(form['rescue_information_id'] && $check_field('set','discovery_location')) || (!form['rescue_information_id'] && $check_field('add','discovery_location'))" :disabled="disabledObj['discovery_location_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','discovery_location')">
						{{form['discovery_location']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','ordinary_user') || $check_field('add','ordinary_user') || $check_field('set','ordinary_user')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="普通用户" prop="ordinary_user">
																					<div v-if="user_group !== '管理员'">
							{{ get_user_session_ordinary_user(form['ordinary_user']) }}
							<el-select v-if="(form['rescue_information_id'] && $check_field('set','ordinary_user')) || (!form['rescue_information_id'] && $check_field('add','ordinary_user'))" id="ordinary_user" v-model="form['ordinary_user']" :disabled="disabledObj['ordinary_user_isDisabled']">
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
							  v-if="(form['rescue_information_id'] && $check_field('set','user_name')) || (!form['rescue_information_id'] && $check_field('add','user_name'))" :disabled="disabledObj['user_name_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','user_name')">
						{{form['user_name']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','user_phone') || $check_field('add','user_phone') || $check_field('set','user_phone')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="用户电话" prop="user_phone">
															<el-input id="user_phone" v-model="form['user_phone']" placeholder="请输入用户电话"
							  v-if="(form['rescue_information_id'] && $check_field('set','user_phone')) || (!form['rescue_information_id'] && $check_field('add','user_phone'))" :disabled="disabledObj['user_phone_isDisabled']">
				  					</el-input>
					<div v-else-if="$check_field('get','user_phone')">
						{{form['user_phone']}}
				  					</div>
														</el-form-item>
			</el-col>
																<el-col v-if="$check_field('get','specificss_introduction') || $check_field('add','specificss_introduction') || $check_field('set','specificss_introduction')" :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
							<el-form-item label="详情简介" prop="specificss_introduction">
											<el-input type="textarea" id="specificss_introduction" v-model="form['specificss_introduction']" placeholder="请输入详情简介"
						v-if="(form['rescue_information_id'] && $check_field('set','specificss_introduction')) || (!form['rescue_information_id'] && $check_field('add','specificss_introduction'))" :disabled="disabledObj['specificss_introduction_isDisabled']"></el-input>
					<div v-else-if="$check_field('get','specificss_introduction')">{{form['specificss_introduction']}}</div>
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
	
	
	
	
		
				<el-col :xs="24" :sm="12" :lg="8" class="el_form_item_warp">
			  <el-form-item label="详细地址">
			    <el-autocomplete v-if="(form['rescue_information_id}'] && $check_action('/rescue_information/view', 'set')) || (!form['rescue_information_id}'] && $check_action('/rescue_information/view', 'add'))"
							id="mark_address" v-model="form['mark_address']"
							:fetch-suggestions="querySearchAddress" placeholder="请输入详细地址"
							:trigger-on-focus="false"></el-autocomplete>
					<div v-else-if="$check_action('/rescue_information/view', 'get')" v-html="form['mark_address']"></div>
			  </el-form-item>
			</el-col>
		
						<el-col :xs="24" :sm="12" :lg="8" class="el_form_item_warp" v-if="!form['source_user_id'] && 0 > 0">
			  <el-form-item label="安排限次">
				<el-input id="limit_times" v-model="form['salvage_arrangements_limit_times']" placeholder="安排限制次数，0为不限"
						  v-if="$check_option('/rescue_information/view','can_limits')"
				></el-input>
				<div v-else-if="$check_action('/rescue_information/view','get')" v-html="form['salvage_arrangements_limit_times']"></div>
			  </el-form-item>
			</el-col>
			
	
	
		
		
		
		</el-row>
					<el-col :xs="24" :sm="12" :lg="8" class="el_form_btn_warp">
				<el-form-item v-if="$check_action('/rescue_information/view','set') || $check_action('/rescue_information/view','add')">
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
	import AMapLoader from '@amap/amap-jsapi-loader';
														                            		import { searchPoiByApi } from "@/utils/gaode_map.js";
		export default {
		mixins: [mixin],
		components: {
																},
		data() {
			return {
				field: "rescue_information_id",
				url_add: "~/api/rescue_information/add?",
				url_set: "~/api/rescue_information/set?",
				url_get_obj: "~/api/rescue_information/get_obj?",
				url_get_list: "~/api/rescue_information/get_list?",
				url_upload: "~/api/rescue_information/upload?",

				query: {
					"rescue_information_id": 0,
					like: 0,
				},

				form: {
								"rescue_title":  '', // 救助标题
										"animal_number": this.$get_stamp(), // 动物编号
										"animal_type":  '', // 动物类型
										"animal_age":  '', // 动物年龄
										"animal_gender":  '', // 动物性别
										"health_status":  '', // 健康状态
										"whether_relatives":  '', // 是否亲人
										"animal_photos":  '', // 动物相片
										"discovery_time":  '', // 发现时间
										"discovery_location":  '', // 发现地点
										"ordinary_user": 0, // 普通用户
										"user_name":  '', // 用户姓名
										"user_phone":  '', // 用户电话
										"specificss_introduction":  '', // 详情简介
										"examine_state": "未审核",
							"examine_reply": "",
							"rescue_information_id": 0, // ID
													"salvage_arrangements_limit_times": 0, // 安排限制次数
											"mark_address": "", // 详细地址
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
										"animal_photos_isDisabled": false,
										"discovery_time_isDisabled": false,
										"discovery_location_isDisabled": false,
										"ordinary_user_isDisabled": false,
										"user_name_isDisabled": false,
										"user_phone_isDisabled": false,
										"specificss_introduction_isDisabled": false,
										},

																							animal_type_cascader: {
					value: 'pet_type',
					label: 'pet_type',
					children: 'children',
					emitPath: false,
					expandTrigger: 'hover',
				},
				// 商品分类树形数据
				animal_type_tree: [],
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
						// 用户组
				group_user_ordinary_user: "",
																												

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
																	// 创建地址转经纬度
			getCoordinates(address) {
			  return new Promise((resolve, reject) => {
					const key = "7a197d3785dc29b7e53d2d9c27f4f76e";
					const securityJsCode = "1d361eb52f5895510a1636216b209f3a";
					if (securityJsCode) {
						// 安全密钥配置需在加载前设置到全局
						window._AMapSecurityConfig = { securityJsCode };
					}

					let done = false;
					const finish = (result) => { if (!done) { done = true; resolve(result); } };
					const fail = (err) => { if (!done) { done = true; reject(err); } };
					const timeoutId = setTimeout(() => {
						// 使用 REST 接口回退
						const url = 'https://restapi.amap.com/v3/geocode/geo?address=' + encodeURIComponent(address) + '&key=' + key;
						fetch(url)
							.then((r) => r.json())
							.then((json) => {
								if (json.status === '1' && json.geocodes && json.geocodes.length > 0) {
									const locStr = json.geocodes[0].location; // "lng,lat"
									const [lngStr, latStr] = locStr.split(',');
									const lng = Number(lngStr);
									const lat = Number(latStr);
									finish({ lng, lat });
								} else {
									const msg = json.info || 'REST 地理编码失败';
									fail(msg);
								}
							})
							.catch((e) => {
								fail(e && e.message ? e.message : e);
							});
					}, 5000); // 5s 内未回调则回退

					AMapLoader.load({
						key,
						version: '2.0',
						plugins: ['AMap.Geocoder'],
					})
						.then((AMap) => {
							const geocoder = new AMap.Geocoder({ city: '全国' });
							// 部分环境下 v2.0 支持 Promise
							try {
								const maybePromise = geocoder.getLocation(address, (status, result) => {
									clearTimeout(timeoutId);
									if (
										status === 'complete' &&
										result && result.info === 'OK' &&
										result.geocodes && result.geocodes.length > 0
									) {
										const loc = result.geocodes[0].location;
										finish({ lng: loc.lng, lat: loc.lat });
									} else {
										const msg = (result && result.info) ? result.info : '无法获取坐标，请检查地址是否正确';
										fail(msg);
									}
								});
								// 如果返回的是 Promise，则采用 Promise 处理
								if (maybePromise && typeof maybePromise.then === 'function') {
									maybePromise.then((result) => {
										clearTimeout(timeoutId);
										if (
											result && result.info === 'OK' &&
											result.geocodes && result.geocodes.length > 0
										) {
											const loc = result.geocodes[0].location;
											finish({ lng: loc.lng, lat: loc.lat });
										} else {
											const msg = (result && result.info) ? result.info : '无法获取坐标，请检查地址是否正确';
											fail(msg);
										}
									}).catch((e) => {
										clearTimeout(timeoutId);
										fail(e && e.message ? e.message : e);
									});
								}
							} catch (e) {
								clearTimeout(timeoutId);
								fail(e && e.message ? e.message : e);
							}
						})
						.catch((e) => {
							clearTimeout(timeoutId);
							fail(e && e.message ? e.message : e);
						});
				});
			},

																querySearchAddress(queryString, cb) {
			if (!queryString) {
				cb([]);
				return;
			}
			searchPoiByApi(queryString).then((list) => {
				const results = list.map(item => ({
					value: item.fullAddress || item.name || "",
					address: item.fullAddress || item.name || "",
					location: item.location
				}));
				cb(results);
			}).catch((err) => {
				console.error(err);
				cb([]);
			});
		},
			openPreview(file) {
			    window.open(file.url)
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
					if (!this.query.rescue_information_id && this.animal_type_tree.length > 0) {
										this.form["animal_type"] = this.animal_type_tree[0]["pet_type"];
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
			 * 上传动物相片
			 * @param {Object} param 图片参数
			 */
			upload_animal_photos(param){
									this.uploadFile(param.file, "animal_photos");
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
																																															
			},

																																																																																																														async submit(param, func){
								if (!param) {
					param = this.form;
				}
				if(!this.form.rescue_information_id){
					param.create_by = this.$store.state.user.user_id;
				}
								if (param["mark_address"]) {
				  const point = await this.getCoordinates(param["mark_address"]);
				  param["mark_lng"] = Number(point.lng.toFixed(8));
				  param["mark_lat"] = Number(point.lat.toFixed(8));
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
								if(!this.form.rescue_information_id){
						  		  							  		  							  		  							  		  							  		  							  		  																				  		  																				  		  																											  		  							  		  							  		  							  		  																				  		  							  		  							  		  														let message_inform = {
								title: '救助信息',
								type: '消息',
								content: this.$store.state.user.username + '-' + this.$store.state.user.nickname + '提交了一条救助信息数据',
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
					bl = this.$check_action('/rescue_information/table','add');
					console.log(bl ? "你有表格添加权限视作有添加权限" : "你没有表格添加权限");
				}
				if(!bl){
					bl = this.$check_action('/rescue_information/table','set');
					console.log(bl ? "你有表格添加权限视作有修改权限" : "你没有表格修改权限");
				}
				if(!bl){
					bl = this.$check_action('/rescue_information/view','add');
					console.log(bl ? "你有视图添加权限视作有添加权限" : "你没有视图添加权限");
				}
				if(!bl){
					bl = this.$check_action('/rescue_information/view','set');
					console.log(bl ? "你有视图修改权限视作有修改权限" : "你没有视图修改权限");
				}
				if(!bl){
					bl = this.$check_action('/rescue_information/view','get');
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
												this.get_list_animal_type();
								if(!this.query.rescue_information_id){
			this.form["animal_age"] = this.list_animal_age[0];
		}
						if(!this.query.rescue_information_id){
			this.form["animal_gender"] = this.list_animal_gender[0];
		}
						if(!this.query.rescue_information_id){
			this.form["health_status"] = this.list_health_status[0];
		}
						if(!this.query.rescue_information_id){
			this.form["whether_relatives"] = this.list_whether_relatives[0];
		}
																			this.get_list_user_ordinary_user();
					this.get_group_user_ordinary_user();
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

<template>
	<div>
			<el-form-item v-if="$check_register_field('add','volunteer_name','/volunteer_users/view')" label=" 志愿姓名" prop="volunteer_name">
				<el-input id="volunteer_name" v-model="form['volunteer_name']" placeholder="请输入 志愿姓名" >
		  		</el-input>
				</el-form-item>
				<el-form-item v-if="$check_register_field('add','volunteer_specialty','/volunteer_users/view')" label=" 志愿特长" prop="volunteer_specialty">
				<el-select id="volunteer_specialty" v-model="form['volunteer_specialty']">
			<el-option v-for="o in list_volunteer_specialty" :key="o" :label="o" :value="o">
			</el-option>
		</el-select>
				</el-form-item>
				<el-form-item v-if="$check_register_field('add','volunteer_phone','/volunteer_users/view')" label="志愿电话" prop="volunteer_phone">
				<el-input id="volunteer_phone" v-model="form['volunteer_phone']" placeholder="请输入志愿电话" >
		  		</el-input>
				</el-form-item>
				<el-form-item v-if="$check_register_field('add','voluntary_gender','/volunteer_users/view')" label="志愿性别" prop="voluntary_gender">
				<el-select id="voluntary_gender" v-model="form['voluntary_gender']">
			<el-option v-for="o in list_voluntary_gender" :key="o" :label="o" :value="o">
			</el-option>
		</el-select>
				</el-form-item>
				<el-form-item v-if="$check_register_field('add','qualification_document','/volunteer_users/view')" label="资质文档" prop="qualification_document">
				<el-upload class="upload-demo" drag
			action="" :http-request="uploadfile">
			<i class="el-icon-upload"></i>
			<div class="el-upload__text">将文件拖到此处，或<em>点击上传</em></div>
		</el-upload>
				</el-form-item>
				<el-form-item v-if="$check_register_field('add','skill_label','/volunteer_users/view')" label="技能标签" prop="skill_label">
				<el-input id="skill_label" v-model="form['skill_label']" placeholder="请输入技能标签" >
		  		</el-input>
				</el-form-item>
	
	</div>
</template>

<script>
	import mixin from "@/mixins/component.js";
	  	  	  	  	  	  	
	export default {
		mixins: [mixin],
		props:{

			form:{
				type: Object,
				default: function(){
					return {
							"volunteer_name":  '' ,
								"volunteer_specialty":  '' ,
								"volunteer_phone":  '' ,
								"voluntary_gender":  '' ,
								"qualification_document":  '' ,
								"skill_label":  '' ,
						}
				}
			},

		},
		data() {
			return {
				field: "volunteer_users_id",
				url_add: "~/api/volunteer_users/add?",
				url_set: "~/api/volunteer_users/set?",
				url_upload: "~/api/volunteer_users/upload?",
												list_volunteer_specialty: ['护理','驾驶','无'],
															list_voluntary_gender: ['男','女'],
													rules: {
					"volunteer_name": [    {required: true,message: ' 志愿姓名不能为空'},  ],
					"volunteer_specialty": [    {required: true,message: ' 志愿特长不能为空'},  ],
					"volunteer_phone": [    {required: true,message: '志愿电话不能为空'},  ],
					"voluntary_gender": [    {required: true,message: '志愿性别不能为空'},  ],
					"qualification_document": [    {required: true,message: '资质文档不能为空'},  ],
					"skill_label": [    {required: true,message: '技能标签不能为空'},  ],
				}

			}
		},
		methods: {
							
	
		
	
		
	
		
	
		
				/**
			 * 上传资质文档
			 * @param {Object} param 文件参数
			 */
			uploadfile(param) {
				this.uploadFile(param.file, "qualification_document");
			},
	
		
	
			},
		created() {
								this.$set(this.form, "volunteer_specialty", this.list_volunteer_specialty[0]);
									this.$set(this.form, "voluntary_gender", this.list_voluntary_gender[0]);
									}
	}
</script>

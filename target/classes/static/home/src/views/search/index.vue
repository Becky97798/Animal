<template>
  <div class="page_search search_index">
	<div class="warp">
	  <div class="container">
		<div class="row">
		  <div class="col-12">
			<div class="card_result_search">
			  <div class="title">搜索结果</div>

				<!-- 文章搜索结果 -->
			  <list_result_search
				:list="result_article"
				title="新闻资讯"
				source_table="article"
			  ></list_result_search>

				<!-- 论坛搜索结果 -->
			  <list_result_search
				:list="result_forum"
				title="交流论坛"
				source_table="forum"
			  ></list_result_search>

						  <list_result_search
				v-if="$check_action('/ordinary_user/list', 'get')"
				:list="result_ordinary_user_user_name"
				title="普通用户用户姓名"
				source_table="ordinary_user"
			  ></list_result_search>
															  <list_result_search
				v-if="$check_action('/volunteer_users/list', 'get')"
				:list="result_volunteer_users_volunteer_name"
				title=" 志愿用户 志愿姓名"
				source_table="volunteer_users"
			  ></list_result_search>
																								  <list_result_search
				v-if="$check_action('/volunteer_information/list', 'get')"
				:list="result_volunteer_information_message_title"
				title="志愿者信息信息标题"
				source_table="volunteer_information"
			  ></list_result_search>
																																													  <list_result_search
				v-if="$check_action('/pet_type/list', 'get')"
				:list="result_pet_type_pet_type"
				title="动物类型动物类型"
				source_table="pet_type"
			  ></list_result_search>
									  <list_result_search
				v-if="$check_action('/popular_science_information/list', 'get')"
				:list="result_popular_science_information_pet_name"
				title="科普信息动物名称"
				source_table="popular_science_information"
			  ></list_result_search>
								  <list_result_search
				v-if="$check_action('/popular_science_information/list', 'get')"
				:list="result_popular_science_information_pet_type"
				title="科普信息动物类型"
				source_table="popular_science_information"
			  ></list_result_search>
																					  <list_result_search
				v-if="$check_action('/rescue_information/list', 'get')"
				:list="result_rescue_information_rescue_title"
				title="救助信息救助标题"
				source_table="rescue_information"
			  ></list_result_search>
																																																  <list_result_search
				v-if="$check_action('/salvage_arrangements/list', 'get')"
				:list="result_salvage_arrangements_rescue_title"
				title="救助安排救助标题"
				source_table="salvage_arrangements"
			  ></list_result_search>
																																																																																																  <list_result_search
				v-if="$check_action('/task_status/list', 'get')"
				:list="result_task_status_task_status"
				title="任务状态任务状态"
				source_table="task_status"
			  ></list_result_search>
																																										  <list_result_search
				v-if="$check_action('/animal_archives/list', 'get')"
				:list="result_animal_archives_animal_state"
				title="动物档案动物状态"
				source_table="animal_archives"
			  ></list_result_search>
																																																  <list_result_search
				v-if="$check_action('/treatment_record/list', 'get')"
				:list="result_treatment_record_rehabilitation_progress"
				title="救治记录康复进度"
				source_table="treatment_record"
			  ></list_result_search>
															  <list_result_search
				v-if="$check_action('/adoption_information/list', 'get')"
				:list="result_adoption_information_animal_name"
				title="领养信息动物名称"
				source_table="adoption_information"
			  ></list_result_search>
											  <list_result_search
				v-if="$check_action('/adoption_information/list', 'get')"
				:list="result_adoption_information_pet_type"
				title="领养信息动物类型"
				source_table="adoption_information"
			  ></list_result_search>
																											  <list_result_search
				v-if="$check_action('/application_for_adoption/list', 'get')"
				:list="result_application_for_adoption_animal_name"
				title="领养申请动物名称"
				source_table="application_for_adoption"
			  ></list_result_search>
																																										  <list_result_search
				v-if="$check_action('/adoption_return_visit/list', 'get')"
				:list="result_adoption_return_visit_animal_name"
				title="领养回访动物名称"
				source_table="adoption_return_visit"
			  ></list_result_search>
																											  <list_result_search
				v-if="$check_action('/voluntary_activities/list', 'get')"
				:list="result_voluntary_activities_activity_name"
				title="志愿活动活动名称"
				source_table="voluntary_activities"
			  ></list_result_search>
														  <list_result_search
				v-if="$check_action('/voluntary_activities/list', 'get')"
				:list="result_voluntary_activities_activity_location"
				title="志愿活动活动地点"
				source_table="voluntary_activities"
			  ></list_result_search>
																		  <list_result_search
				v-if="$check_action('/activity_registration/list', 'get')"
				:list="result_activity_registration_activity_name"
				title="活动报名活动名称"
				source_table="activity_registration"
			  ></list_result_search>
																											</div>
		  </div>
		</div>
	  </div>
	</div>
  </div>
</template>

<script>
import mixin from "../../mixins/page.js";
import list_result_search from "../../components/diy/list_result_search.vue";

export default {
  mixins: [mixin],
  data() {
	return {
	  "query": {
		word: "",
	  },
	  "result_article": [],
	  "result_forum": [],
						"result_ordinary_user_user_name":[],
															"result_volunteer_users_volunteer_name":[],
																								"result_volunteer_information_message_title":[],
																																													"result_pet_type_pet_type":[],
									"result_popular_science_information_pet_name":[],
								"result_popular_science_information_pet_type":[],
																					"result_rescue_information_rescue_title":[],
																																																"result_salvage_arrangements_rescue_title":[],
																																																																																																"result_task_status_task_status":[],
																																										"result_animal_archives_animal_state":[],
																																																"result_treatment_record_rehabilitation_progress":[],
															"result_adoption_information_animal_name":[],
											"result_adoption_information_pet_type":[],
																											"result_application_for_adoption_animal_name":[],
																																										"result_adoption_return_visit_animal_name":[],
																											"result_voluntary_activities_activity_name":[],
														"result_voluntary_activities_activity_location":[],
																		"result_activity_registration_activity_name":[],
																									};
  },
  methods: {
	/**
	 * 获取文章
	 */
	get_article() {
	  this.$get("~/api/article/get_list", { page: 1, size: 10, title: this.query.word }, (json) => {
		if (json.result) {
		  this.result_article = json.result.list;
		}
	  });
	},
	/**
	 * 获取交流论坛
	 */
	get_forum() {
	  this.$get("~/api/forum/get_list", { page: 1, size: 10, title: this.query.word }, (json) => {
		if (json.result) {
		  this.result_forum = json.result.list;
		}
	  });
	},

				/**
	 * 获取user_name
	 */
	get_ordinary_user_user_name(){
		let url = "~/api/ordinary_user/get_list";
		let params = { 
			page: 1,
		 	size: 10,
			"user_name": this.query.word,
					};
		this.$get(url, params, (json) => {
		  if (json.result) {
			var result_ordinary_user_user_name = json.result.list;
			result_ordinary_user_user_name.map(o => o.title = o['user_name'])
	  			this.result_ordinary_user_user_name = result_ordinary_user_user_name
		 	}
		});
	},
													/**
	 * 获取volunteer_name
	 */
	get_volunteer_users_volunteer_name(){
		let url = "~/api/volunteer_users/get_list";
		let params = { 
			page: 1,
		 	size: 10,
			"volunteer_name": this.query.word,
						examine_state: "${tableConfig.examine_alias_two}",
					};
		this.$get(url, params, (json) => {
		  if (json.result) {
			var result_volunteer_users_volunteer_name = json.result.list;
			result_volunteer_users_volunteer_name.map(o => o.title = o['volunteer_name'])
	  			this.result_volunteer_users_volunteer_name = result_volunteer_users_volunteer_name
		 	}
		});
	},
																						/**
	 * 获取message_title
	 */
	get_volunteer_information_message_title(){
		let url = "~/api/volunteer_information/get_list";
		let params = { 
			page: 1,
		 	size: 10,
			"message_title": this.query.word,
					};
		this.$get(url, params, (json) => {
		  if (json.result) {
			var result_volunteer_information_message_title = json.result.list;
			result_volunteer_information_message_title.map(o => o.title = o['message_title'])
	  			this.result_volunteer_information_message_title = result_volunteer_information_message_title
		 	}
		});
	},
																																											/**
	 * 获取pet_type
	 */
	get_pet_type_pet_type(){
		let url = "~/api/pet_type/get_list";
		let params = { 
			page: 1,
		 	size: 10,
			"pet_type": this.query.word,
					};
		this.$get(url, params, (json) => {
		  if (json.result) {
			var result_pet_type_pet_type = json.result.list;
			result_pet_type_pet_type.map(o => o.title = o['pet_type'])
	  			this.result_pet_type_pet_type = result_pet_type_pet_type
		 	}
		});
	},
							/**
	 * 获取pet_name
	 */
	get_popular_science_information_pet_name(){
		let url = "~/api/popular_science_information/get_list";
		let params = { 
			page: 1,
		 	size: 10,
			"pet_name": this.query.word,
					};
		this.$get(url, params, (json) => {
		  if (json.result) {
			var result_popular_science_information_pet_name = json.result.list;
			result_popular_science_information_pet_name.map(o => o.title = o['pet_name'])
	  			this.result_popular_science_information_pet_name = result_popular_science_information_pet_name
		 	}
		});
	},
						/**
	 * 获取pet_type
	 */
	get_popular_science_information_pet_type(){
		let url = "~/api/popular_science_information/get_list";
		let params = { 
			page: 1,
		 	size: 10,
			"pet_type": this.query.word,
					};
		this.$get(url, params, (json) => {
		  if (json.result) {
			var result_popular_science_information_pet_type = json.result.list;
			result_popular_science_information_pet_type.map(o => o.title = o['pet_type'])
	  			this.result_popular_science_information_pet_type = result_popular_science_information_pet_type
		 	}
		});
	},
																			/**
	 * 获取rescue_title
	 */
	get_rescue_information_rescue_title(){
		let url = "~/api/rescue_information/get_list";
		let params = { 
			page: 1,
		 	size: 10,
			"rescue_title": this.query.word,
						examine_state: "${tableConfig.examine_alias_two}",
					};
		this.$get(url, params, (json) => {
		  if (json.result) {
			var result_rescue_information_rescue_title = json.result.list;
			result_rescue_information_rescue_title.map(o => o.title = o['rescue_title'])
	  			this.result_rescue_information_rescue_title = result_rescue_information_rescue_title
		 	}
		});
	},
																																														/**
	 * 获取rescue_title
	 */
	get_salvage_arrangements_rescue_title(){
		let url = "~/api/salvage_arrangements/get_list";
		let params = { 
			page: 1,
		 	size: 10,
			"rescue_title": this.query.word,
					};
		this.$get(url, params, (json) => {
		  if (json.result) {
			var result_salvage_arrangements_rescue_title = json.result.list;
			result_salvage_arrangements_rescue_title.map(o => o.title = o['rescue_title'])
	  			this.result_salvage_arrangements_rescue_title = result_salvage_arrangements_rescue_title
		 	}
		});
	},
																																																																																														/**
	 * 获取task_status
	 */
	get_task_status_task_status(){
		let url = "~/api/task_status/get_list";
		let params = { 
			page: 1,
		 	size: 10,
			"task_status": this.query.word,
					};
		this.$get(url, params, (json) => {
		  if (json.result) {
			var result_task_status_task_status = json.result.list;
			result_task_status_task_status.map(o => o.title = o['task_status'])
	  			this.result_task_status_task_status = result_task_status_task_status
		 	}
		});
	},
																																								/**
	 * 获取animal_state
	 */
	get_animal_archives_animal_state(){
		let url = "~/api/animal_archives/get_list";
		let params = { 
			page: 1,
		 	size: 10,
			"animal_state": this.query.word,
					};
		this.$get(url, params, (json) => {
		  if (json.result) {
			var result_animal_archives_animal_state = json.result.list;
			result_animal_archives_animal_state.map(o => o.title = o['animal_state'])
	  			this.result_animal_archives_animal_state = result_animal_archives_animal_state
		 	}
		});
	},
																																														/**
	 * 获取rehabilitation_progress
	 */
	get_treatment_record_rehabilitation_progress(){
		let url = "~/api/treatment_record/get_list";
		let params = { 
			page: 1,
		 	size: 10,
			"rehabilitation_progress": this.query.word,
					};
		this.$get(url, params, (json) => {
		  if (json.result) {
			var result_treatment_record_rehabilitation_progress = json.result.list;
			result_treatment_record_rehabilitation_progress.map(o => o.title = o['rehabilitation_progress'])
	  			this.result_treatment_record_rehabilitation_progress = result_treatment_record_rehabilitation_progress
		 	}
		});
	},
													/**
	 * 获取animal_name
	 */
	get_adoption_information_animal_name(){
		let url = "~/api/adoption_information/get_list";
		let params = { 
			page: 1,
		 	size: 10,
			"animal_name": this.query.word,
					};
		this.$get(url, params, (json) => {
		  if (json.result) {
			var result_adoption_information_animal_name = json.result.list;
			result_adoption_information_animal_name.map(o => o.title = o['animal_name'])
	  			this.result_adoption_information_animal_name = result_adoption_information_animal_name
		 	}
		});
	},
									/**
	 * 获取pet_type
	 */
	get_adoption_information_pet_type(){
		let url = "~/api/adoption_information/get_list";
		let params = { 
			page: 1,
		 	size: 10,
			"pet_type": this.query.word,
					};
		this.$get(url, params, (json) => {
		  if (json.result) {
			var result_adoption_information_pet_type = json.result.list;
			result_adoption_information_pet_type.map(o => o.title = o['pet_type'])
	  			this.result_adoption_information_pet_type = result_adoption_information_pet_type
		 	}
		});
	},
																									/**
	 * 获取animal_name
	 */
	get_application_for_adoption_animal_name(){
		let url = "~/api/application_for_adoption/get_list";
		let params = { 
			page: 1,
		 	size: 10,
			"animal_name": this.query.word,
						examine_state: "${tableConfig.examine_alias_two}",
					};
		this.$get(url, params, (json) => {
		  if (json.result) {
			var result_application_for_adoption_animal_name = json.result.list;
			result_application_for_adoption_animal_name.map(o => o.title = o['animal_name'])
	  			this.result_application_for_adoption_animal_name = result_application_for_adoption_animal_name
		 	}
		});
	},
																																								/**
	 * 获取animal_name
	 */
	get_adoption_return_visit_animal_name(){
		let url = "~/api/adoption_return_visit/get_list";
		let params = { 
			page: 1,
		 	size: 10,
			"animal_name": this.query.word,
					};
		this.$get(url, params, (json) => {
		  if (json.result) {
			var result_adoption_return_visit_animal_name = json.result.list;
			result_adoption_return_visit_animal_name.map(o => o.title = o['animal_name'])
	  			this.result_adoption_return_visit_animal_name = result_adoption_return_visit_animal_name
		 	}
		});
	},
																									/**
	 * 获取activity_name
	 */
	get_voluntary_activities_activity_name(){
		let url = "~/api/voluntary_activities/get_list";
		let params = { 
			page: 1,
		 	size: 10,
			"activity_name": this.query.word,
					};
		this.$get(url, params, (json) => {
		  if (json.result) {
			var result_voluntary_activities_activity_name = json.result.list;
			result_voluntary_activities_activity_name.map(o => o.title = o['activity_name'])
	  			this.result_voluntary_activities_activity_name = result_voluntary_activities_activity_name
		 	}
		});
	},
												/**
	 * 获取activity_location
	 */
	get_voluntary_activities_activity_location(){
		let url = "~/api/voluntary_activities/get_list";
		let params = { 
			page: 1,
		 	size: 10,
			"activity_location": this.query.word,
					};
		this.$get(url, params, (json) => {
		  if (json.result) {
			var result_voluntary_activities_activity_location = json.result.list;
			result_voluntary_activities_activity_location.map(o => o.title = o['activity_location'])
	  			this.result_voluntary_activities_activity_location = result_voluntary_activities_activity_location
		 	}
		});
	},
																/**
	 * 获取activity_name
	 */
	get_activity_registration_activity_name(){
		let url = "~/api/activity_registration/get_list";
		let params = { 
			page: 1,
		 	size: 10,
			"activity_name": this.query.word,
					};
		this.$get(url, params, (json) => {
		  if (json.result) {
			var result_activity_registration_activity_name = json.result.list;
			result_activity_registration_activity_name.map(o => o.title = o['activity_name'])
	  			this.result_activity_registration_activity_name = result_activity_registration_activity_name
		 	}
		});
	},
																								
  },
  components: { list_result_search },
	created(){
    this.query.word = this.$route.query.word || "";
  },
  mounted() {
	this.get_article();
	this.get_forum();
					this.get_ordinary_user_user_name();
														this.get_volunteer_users_volunteer_name();
																							this.get_volunteer_information_message_title();
																																												this.get_pet_type_pet_type();
								this.get_popular_science_information_pet_name();
							this.get_popular_science_information_pet_type();
																				this.get_rescue_information_rescue_title();
																																															this.get_salvage_arrangements_rescue_title();
																																																																																															this.get_task_status_task_status();
																																									this.get_animal_archives_animal_state();
																																															this.get_treatment_record_rehabilitation_progress();
														this.get_adoption_information_animal_name();
										this.get_adoption_information_pet_type();
																										this.get_application_for_adoption_animal_name();
																																									this.get_adoption_return_visit_animal_name();
																										this.get_voluntary_activities_activity_name();
													this.get_voluntary_activities_activity_location();
																	this.get_activity_registration_activity_name();
																								  },
  watch: {
	$route() {
	  $.push(this.query, this.$route.query);
	  this.get_article();
	  this.get_forum();
				  this.get_ordinary_user_user_name();
													  this.get_volunteer_users_volunteer_name();
																						  this.get_volunteer_information_message_title();
																																											  this.get_pet_type_pet_type();
							  this.get_popular_science_information_pet_name();
						  this.get_popular_science_information_pet_type();
																			  this.get_rescue_information_rescue_title();
																																														  this.get_salvage_arrangements_rescue_title();
																																																																																														  this.get_task_status_task_status();
																																								  this.get_animal_archives_animal_state();
																																														  this.get_treatment_record_rehabilitation_progress();
													  this.get_adoption_information_animal_name();
									  this.get_adoption_information_pet_type();
																									  this.get_application_for_adoption_animal_name();
																																								  this.get_adoption_return_visit_animal_name();
																									  this.get_voluntary_activities_activity_name();
												  this.get_voluntary_activities_activity_location();
																  this.get_activity_registration_activity_name();
																									},
  },
};
</script>

<style scoped>
.card_search {
  text-align: center;
}
.card_result_search>.title {
  text-align: center;
  padding: 10px 0;
}
</style>

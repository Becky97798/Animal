<template>
	<div class="diy_list page_adoption_information" id="adoption_information_list">
		<div class="warp">
			<div class="container diy_list_container">
				<div class="diy_list_title">
					<div class="col">
						<span class="title">领养信息列表</span>
					</div>
				</div>
				<div class="leis_box"> 
				<div class="iudis_box">
																			<div class="row diy_list_search">
					<div class="col">
						<!-- 搜索栏 -->
						<div class="view Search">
							<span class="diy_list_search_title">关键字搜索：</span>
																															<b-form-input size="sm" class="mr-sm-2" placeholder="动物名称搜索" v-model="query['animal_name']" />
																																																											<b-form-input size="sm" class="mr-sm-2" placeholder="动物类型搜索" v-model="query['pet_type']" />
																																																																																																																<b-button size="sm" @click="search()" >
								<b-icon icon="search"/>
							</b-button>
						</div>
						<!-- /搜索栏 -->
					</div>
				</div>
				<div class="diy_list_select_box">
					<span class="diy_list_select_title">下拉搜索：</span>
						<div class="diy_list_dropdown_box">
						<div class="col">
							<!-- 筛选 -->
							<div class="view sift">
																<el-cascader v-model="pet_type_value" :options="list_pet_type" :show-all-levels="false"
									:props="pet_type_cascader" placeholder="动物类型"  @change="handle_pet_type_change">
								</el-cascader>
																	<!-- 排序 -->
								<el-select v-model="selectedSortValue" placeholder="排序" @change="set_sort">
									<el-option v-for="item in list_sort" :key="item.value" :label="item.name" :value="item.value"></el-option>
								</el-select>
							</div>
							<!-- /筛选 -->
						</div>
					</div>
				
				</div>
							</div>
				<div class="row diy_list_box">
						<div class="col">
						<!-- 列表 -->
												<list_adoption_information ref="adoption_information" :list="list"  />
												<!-- /列表 -->
											</div>
				</div>
	</div>
	<!-- 大盒子结尾 -->
				<div class="row diy_list_page_box">
					<div class="col overflow-auto flex_cc">
						<!-- 分页器 -->
<!--						<diy_pager v-model="query['page']" :size="query['size']" :count="count" v-on:toPage="toPage" v-on:toSize="toSize" ></diy_pager>-->
            <b-pagination
                v-model="query.page"
                :total-rows="count"
                :per-page="query.size"
                @change="goToPage"
            />
						<!-- /分页器 -->
					</div>
				</div>
			</div>
		</div>
	</div>
</template>

<script>
	import list_adoption_information from "@/components/diy/list_adoption_information.vue";
	import diy_pager from "@/components/diy/diy_pager";
	import mixin from "@/mixins/page.js";

	export default {
		mixins: [mixin],
		components: {
			diy_pager,
			list_adoption_information,
		},
		data() {
			return {
				url_get_list: "~/api/adoption_information/get_list",

				// 查询条件
				query: {
					keyword: "",
					page: 1,
					size: 12,
								"animal_name": "", // 动物名称
												"pet_type": "", // 动物类型
													},
												pet_type_value: '全部',
				pet_type_cascader: {
					value: 'pet_type',
					label: 'pet_type',
					children: 'children',
					emitPath: false,
					expandTrigger: 'hover',
				},
													selectedSortValue: '',
				// 排序内容
				list_sort: [{
						name: "创建时间从高到低",
						value: "create_time desc",
					},
					{
						name: "创建时间从低到高",
						value: "create_time asc",
					},
					{
						name: "更新时间从高到低",
						value: "update_time desc",
					},
					{
						name: "更新时间从低到高",
						value: "update_time asc",
					},
													],

									// 动物类型列表
				"list_pet_type": [""],
														
			}
		},
		methods: {
      get_list_before(param) {
      },
			/**
			 * 筛选选择
			 */
			filter_set(o,key) {
			    if (o == "全部") {
			        this.query[key] = "";
			    } else {
			        this.query[key] = o;
			    }
			    this.search();
			},

			/**
			 * 排序
			 */
			set_sort(o) {
			    this.query.orderby = o;
			    this.search();
			},
				/**
				 * 获取列表后
				 * @param {Object} json
				 * @param {Object} func
				 */
				get_list_after(json ,func){
									
				},
															/**
			 * 获取动物类型列表
			 */
			async get_list_pet_type() {
				var json = await this.$get("~/api/pet_type/get_list?");
				if (json.result && json.result.list) {
					if (json.result.list.length > 0 && 'type' in json.result.list[0]) {
						json.result.list = json.result.list.filter(item => item.type == 1);
					}
					const hasFatherId = json.result.list.some(item => 'father_id' in item);
					let classificationTree = []
					if (hasFatherId) {
						classificationTree = this.build_pet_type_tree(json.result.list, 0);
					} else {
						classificationTree = json.result.list;
					}
					this.list_pet_type = [
						{
							pet_type: '全部',
						},
						...classificationTree
					];
				} else if (json.error) {
					console.log(json.error);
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
			handle_pet_type_change(value) {
				if (value && value !== '全部') {
					this.query.pet_type = value;
				} else {
					this.query.pet_type = '';
				}
				this.search();
			},
										/**
			 * 筛选
			 */
													filter_pet_type(o) {
				if (o == "全部") {
					this.query["pet_type"] = "";
				} else {
					this.query["pet_type"] = o;
				}
				this.search();
			},
														/**
			 * 重置
			 */
			reset() {
							this.query.animal_name = ""
											this.query.pet_type = ""
													this.search();
			},

			// 返回条数
			toSize(i){
				this.query.size = i;
				this.first();
			},

			// 返回页数
			toPage(i){
				this.query.page = i;
				this.first();
			},

      goToPage(v){
        this.query.page = v;
        this.goToNew(v)
      },

		},
		computed: {
		},
		created() {
								/**
			 * 获取动物类型列表
			 */
			this.get_list_pet_type();
																}
	}
</script>

<style>
.el-date-editor--datetimerange.el-input, .el-date-editor--datetimerange.el-input__inner,.el-date-editor--daterange.el-input, .el-date-editor--daterange.el-input__inner, .el-date-editor--timerange.el-input, .el-date-editor--timerange.el-input__inner{
	width: 100%;
}
.el-date-editor .el-range-separator{
	width: 11% !important;
}
.num_range {
  display: flex;
  align-items: center;
}

.num_range_span {
  font-size: 28px;
}
</style>

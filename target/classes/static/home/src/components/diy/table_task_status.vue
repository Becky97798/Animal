<template>
  <el-main class="bg table_wrap">
    <el-form label-position="right" :model="query" class="form p_4" label-width="120">
      <el-row class="rows row1">

          
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              <el-col :xs="24" :sm="24" :lg="8" class="el_form_search_wrap">
                      <el-form-item label="任务状态">
                                                      <el-select v-model="query.task_status">
                                                                  <el-option v-for="o in list_task_status" :key="o" :label="o"
                                             :value="o">
                                  </el-option>
                                                            </el-select>
                                                </el-form-item>
                    </el-col>
                                                                                                                                        </el-row>
      <el-row class="rows row2">
      	<el-col :xs="24" :sm="24" :lg="24" class="search_btn_wrap search_btns">
         <el-col :xs="24" :sm="10" :lg="8" class="search_btn_1 search_btn_wrap_1 btns">
                              <el-button type="primary" @click="search()" class="search_btn_find">查询</el-button>
                <el-button @click="reset()" style="margin-right: 74px;" class="search_btn_reset">重置</el-button>
                                                                    <el-button v-if="$check_action('/task_status/table','del') || $check_action('/task_status/view','del')" class="search_btn_del" type="danger" @click="delInfo()">删除</el-button>
                        </el-col>
       
        </el-col>
      </el-row>
    </el-form>
	    <el-table :data="list" @selection-change="selectionChange" @sort-change="$sortChange" style="width: 100%" id="dataTable" row-key="task_status_id" :tree-props="{ children: 'children', hasChildren: 'hasChildren' }"
			:default-expand-all="isExpandAll" ref="tableRef">
	                <el-table-column fixed type="selection" tooltip-effect="dark" width="55">
            </el-table-column>
                                                  <el-table-column prop="rescue_title" @sort-change="$sortChange" label="救助标题"                                v-if="$check_field('get','rescue_title')" min-width="200">
                  {
                    <template slot-scope="scope">
                                          {{ scope.row['rescue_title'] }}
                                                            </template>
                  }
                                </el-table-column>
                                              <el-table-column prop="animal_number" @sort-change="$sortChange" label="动物编号"                                v-if="$check_field('get','animal_number')" min-width="200">
                  {
                    <template slot-scope="scope">
                                          {{ scope.row['animal_number'] }}
                                                            </template>
                  }
                                </el-table-column>
                                              <el-table-column prop="animal_type" @sort-change="$sortChange" label="动物类型"                                v-if="$check_field('get','animal_type')" min-width="200">
                  {
                    <template slot-scope="scope">
                                          {{ scope.row['animal_type'] }}
                                                            </template>
                  }
                                </el-table-column>
                                              <el-table-column prop="animal_age" @sort-change="$sortChange" label="动物年龄"                                v-if="$check_field('get','animal_age')" min-width="200">
                  {
                    <template slot-scope="scope">
                                          {{ scope.row['animal_age'] }}
                                                            </template>
                  }
                                </el-table-column>
                                              <el-table-column prop="animal_gender" @sort-change="$sortChange" label="动物性别"                                v-if="$check_field('get','animal_gender')" min-width="200">
                  {
                    <template slot-scope="scope">
                                          {{ scope.row['animal_gender'] }}
                                                            </template>
                  }
                                </el-table-column>
                                              <el-table-column prop="health_status" @sort-change="$sortChange" label="健康状态"                                v-if="$check_field('get','health_status')" min-width="200">
                  {
                    <template slot-scope="scope">
                                          {{ scope.row['health_status'] }}
                                                            </template>
                  }
                                </el-table-column>
                                              <el-table-column prop="whether_relatives" @sort-change="$sortChange" label="是否亲人"                                v-if="$check_field('get','whether_relatives')" min-width="200">
                  {
                    <template slot-scope="scope">
                                          {{ scope.row['whether_relatives'] }}
                                                            </template>
                  }
                                </el-table-column>
                                              <el-table-column prop="discovery_time" @sort-change="$sortChange" label="发现时间"                                v-if="$check_field('get','discovery_time')" min-width="200">
                                      <template slot-scope="scope">
                                          {{ $toTime(scope.row["discovery_time"],"yyyy-MM-dd") }}
                                                            </template>
                                </el-table-column>
                                              <el-table-column prop="discovery_location" @sort-change="$sortChange" label="发现地点"                                v-if="$check_field('get','discovery_location')" min-width="200">
                  {
                    <template slot-scope="scope">
                                          {{ scope.row['discovery_location'] }}
                                                            </template>
                  }
                                </el-table-column>
                                              <el-table-column prop="ordinary_user" @sort-change="$sortChange" label="普通用户"                                v-if="$check_field('get','ordinary_user')" min-width="200">
                                      <template slot-scope="scope">
                      {{ get_user_ordinary_user(scope.row['ordinary_user']) }}
                    </template>
                                </el-table-column>
                                              <el-table-column prop="user_name" @sort-change="$sortChange" label="用户姓名"                                v-if="$check_field('get','user_name')" min-width="200">
                  {
                    <template slot-scope="scope">
                                          {{ scope.row['user_name'] }}
                                                            </template>
                  }
                                </el-table-column>
                                              <el-table-column prop="user_phone" @sort-change="$sortChange" label="用户电话"                                v-if="$check_field('get','user_phone')" min-width="200">
                  {
                    <template slot-scope="scope">
                                          {{ scope.row['user_phone'] }}
                                                            </template>
                  }
                                </el-table-column>
                                              <el-table-column prop="volunteer_users" @sort-change="$sortChange" label="志愿用户"                                v-if="$check_field('get','volunteer_users')" min-width="200">
                                      <template slot-scope="scope">
                      {{ get_user_volunteer_users(scope.row['volunteer_users']) }}
                    </template>
                                </el-table-column>
                                              <el-table-column prop="completion_date" @sort-change="$sortChange" label="完成日期"                                v-if="$check_field('get','completion_date')" min-width="200">
                                      <template slot-scope="scope">
                                          {{ $toTime(scope.row["completion_date"],"yyyy-MM-dd") }}
                                                            </template>
                                </el-table-column>
                                              <el-table-column prop="number_of_rescues" @sort-change="$sortChange" label="救助数量"                                v-if="$check_field('get','number_of_rescues')" min-width="200">
                  {
                    <template slot-scope="scope">
                                          {{ scope.row['number_of_rescues'] }}
                                                            </template>
                  }
                                </el-table-column>
                                              <el-table-column prop="task_status" @sort-change="$sortChange" label="任务状态"                                v-if="$check_field('get','task_status')" min-width="200">
                  {
                    <template slot-scope="scope">
                                          {{ scope.row['task_status'] }}
                                                            </template>
                  }
                                </el-table-column>
                                              <el-table-column prop="service_duration" @sort-change="$sortChange" label="服务时长"                                v-if="$check_field('get','service_duration')" min-width="200">
                  {
                    <template slot-scope="scope">
                                          {{ scope.row['service_duration'] }}
                                                            </template>
                  }
                                </el-table-column>
                                              <el-table-column prop="service_records" @sort-change="$sortChange" label="服务记录"                                v-if="$check_field('get','service_records')" min-width="200">
                  {
                    <template slot-scope="scope">
                                          {{ scope.row['service_records'] }}
                                                            </template>
                  }
                                </el-table-column>
                    				        
        
                                      <el-table-column prop="extra" @sort-change="$sortChange" label="信息" min-width="300" v-if="hasExtraData" >
        <template slot-scope="scope">
          <div v-for="(value, key) in JSON.parse(scope.row.extra || '{}')" :key="key">{{ key }}：{{ value }}</div>
        </template>
      </el-table-column>
      <el-table-column sortable prop="create_time" label="创建时间" min-width="200">
        <template slot-scope="scope">
          {{ $toTime(scope.row["create_time"],"yyyy-MM-dd hh:mm:ss") }}
        </template>
      </el-table-column>

      <el-table-column sortable prop="update_time" label="更新时间" min-width="200">
        <template slot-scope="scope">
          {{ $toTime(scope.row["update_time"],"yyyy-MM-dd hh:mm:ss") }}
        </template>
      </el-table-column>

        
        
        
        
                        <el-table-column fixed="right" label="操作" min-width="120" v-if="$check_action('/task_status/table','set') || $check_action('/task_status/view','set') || $check_action('/task_status/view','get')
												|| $check_action('/animal_archives/table','add') || $check_action('/animal_archives/view','add')
						|| $check_action('/treatment_record/table','add') || $check_action('/treatment_record/view','add')
											 ">
        

      <template slot-scope="scope">
        <router-link class="el-button el-button--small is-plain el-button--success" style="margin: 5px !important;"
                     v-if="$check_action('/task_status/table','set') || $check_action('/task_status/view','set') || $check_action('/task_status/view','get')"
                                 :to="'./view?' + field + '=' + scope.row[field]"
                                 size="small">
          <span>详情</span>
        </router-link>
                                        <!--跨表按钮-->
                  					                    <el-button class="el-button el-button--small is-plain el-button--default" style="margin: 5px !important;" size="small"  @click="to_table(scope.row,'/animal_archives/view')" v-if="($check_action('/animal_archives/table','add') || $check_action('/animal_archives/view','add')) && !scope.row['animal_archives_limit'] && !scope.row['animal_archives_status_limit']">
                      <span>档案</span>
                    </el-button>
					                  					                    <el-button class="el-button el-button--small is-plain el-button--default" style="margin: 5px !important;" size="small"  @click="to_table(scope.row,'/treatment_record/view')" v-if="($check_action('/treatment_record/table','add') || $check_action('/treatment_record/view','add')) && !scope.row['treatment_record_limit'] && !scope.row['treatment_record_status_limit']">
                      <span>记录</span>
                    </el-button>
					                                                                        		  		                    </template>
    </el-table-column>

    </el-table>
																		    <!-- 分页器 -->
    <div class="mt text_center">
      <el-pagination @size-change="handleSizeChange" @current-change="handleCurrentChange"
                     :current-page="query.page" :page-sizes="[7, 10, 30, 100]" :page-size="query.size"
                     layout="total, sizes, prev, pager, next, jumper" :total="count">
      </el-pagination>
    </div>
    <!-- /分页器 -->
                                                                                                                                                                                                                                                                                                                      <el-dialog title="重要提醒" :visible.sync="showModal" width="400px" :before-close="closeModal">
			<div style="text-align: center">
				<p style="margin-bottom: 16px; font-size: 16px; color: #333;">
				当前有数据达到预警值！
				</p>
				<p style="color: #666;">{{ message }}</p>
			</div>
			<div slot="footer" class="dialog-footer">
				<el-button @click="closeModal">取消</el-button>
				<el-button type="primary" @click="closeModal">确定</el-button>
			</div>
		</el-dialog>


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
																		    			        // 弹框
        showModal: false,
        // 获取数据地址
        url_get_list: "~/api/task_status/get_list",
        url_del: "~/api/task_status/del?",

        // 字段ID
        field: "task_status_id",
															        // 查询
        query: {
          "size":  7,
          "page": 1,
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          "task_status": "",
                                                                                                                                                            "login_time": "",
          "create_time": "",
					"orderby": `create_time desc`
        },

                  // 数据
        list: [],
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      // 用户列表
                list_user_ordinary_user: [],
                                                                                                                                                                  // 用户列表
                list_user_volunteer_users: [],
                                                                                                                                  // 任务状态列表
                list_task_status: ['已出发','正在救助','已送医院'],
                                                                                                                  		  		  message: '',
		        // 控制展开状态
				isExpandAll: true,
				// 存储展开的行
				expandKeys: [],
        prevSelection: [],
      }
    },
    methods: {
                                	            // 关闭弹框
      closeModal(){
        this.showModal = false;
      },
        		  /**
		   * @description 获取到列表事件
		   * @param {Object} res 响应结果
		   */
		  get_list_after: function get_list_after(res, func, url) {
		  	let _this = this
			      
						  			  	_this.list.map((item) => {
		  		let param = {
		  			source_table: "task_status",
		  			source_id: item.task_status_id,
		  			source_user_id: _this.user.user_id
		  		};
		  		if(item.animal_archives_limit_times > 0){
		  			_this.$get("~/api/animal_archives/count?",param,(result)=>{
		  				if(result){
		  					if(result.result >= item.animal_archives_limit_times){
		  						_this.$set(item,'animal_archives_limit',true);
		  					}else{
		  						_this.$set(item,'animal_archives_limit',false);
		  					}
		  				}
		  			})
		  		}else{
		  			_this.$set(item,'animal_archives_limit',false);
		  		}
		  		Object.assign(item, param)
		  	})
		  			  	_this.list.map((item) => {
		  		let param = {
		  			source_table: "task_status",
		  			source_id: item.task_status_id,
		  			source_user_id: _this.user.user_id
		  		};
		  		if(item.treatment_record_limit_times > 0){
		  			_this.$get("~/api/treatment_record/count?",param,(result)=>{
		  				if(result){
		  					if(result.result >= item.treatment_record_limit_times){
		  						_this.$set(item,'treatment_record_limit',true);
		  					}else{
		  						_this.$set(item,'treatment_record_limit',false);
		  					}
		  				}
		  			})
		  		}else{
		  			_this.$set(item,'treatment_record_limit',false);
		  		}
		  		Object.assign(item, param)
		  	})
		  							    			    			    			    			    			    			    			    			    			    			    			    			    			    			    			    			    			    			  },
        
                  get_list_before(param){
            var user_group = this.$store.state.user.user_group;
            if(user_group != "管理员"){
                                  let sqlwhere = "(";
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  if(user_group=="普通用户"){
                            sqlwhere+= "ordinary_user = " + this.$store.state.user.user_id + " or ";
                          }
                                                                                                                                                                                      if(user_group==" 志愿用户"){
                            sqlwhere+= "volunteer_users = " + this.$store.state.user.user_id + " or ";
                          }
                                                                                                                                                                                                                                                                                          if (sqlwhere.length>1){
                    sqlwhere = sqlwhere.substr(0,sqlwhere.length-4);
                    sqlwhere += ")";
                    param["sqlwhere"] = sqlwhere;
                  }
                            }
            return param;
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

              get_user_ordinary_user(id){
                var obj = this.list_user_ordinary_user.getObj({"user_id":id});
                var ret = "";
                if(obj){
                  ret = obj.nickname+"-"+obj.username;
                  // if(obj.nickname){
                  // 	ret = obj.nickname;
                  // }
                  // else{
                  // 	ret = obj.username;
                  // }
                }
                return ret;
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
                  ret = obj.nickname+"-"+obj.username;
                  // if(obj.nickname){
                  // 	ret = obj.nickname;
                  // }
                  // else{
                  // 	ret = obj.username;
                  // }
                }
                return ret;
              },
                                                                                                                                                                                                                          async delInfo() {
            var list = this.selection;
            if (list.length === 0) {
              this.$message({
                type: 'info',
                message: '选择对象不能为空!'
              });
              return;
            }
        for (let i = 0; i < list.length; i++) {
					let type = list[i];
					let res
                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        				}
            this.$confirm('删除后数据将无法恢复，请确认是否删除？', '提示', {
              confirmButtonText: '确定',
              cancelButtonText: '取消',
              type: 'warning'
            }).then(async () => {
                      await this.delAll(list);
                    }).catch(() => {
              this.$message({
                type: 'info',
                message: '已取消删除'
              });
            });
          },
		      deleteRow(index, rows) {
        rows.splice(index, 1);
      },
          },
	    created() {
                                                                                                                                                                                                                                                                                                                                                                      this.get_list_user_ordinary_user();
                                                                                                                                          this.get_list_user_volunteer_users();
                                                                                                                                                                                                },
    computed: {
			hasExtraData() {
				return this.list.some(item => item.extra && item.extra.trim() !== '');
			}
		}
  }
</script>

<style type="text/css">
  .bg {
    background: white;
  }

  .form.p_4 {
    padding: 1rem;
  }

  .form .el-input {
    width: initial;
  }

  .mt {
    margin-top: 1rem;
  }

  .text_center {
    text-align: center;
  }

  .float-right {
    float: right;
  }


  .modal_wrap{
    width: 100vw;
    height: 100vh;
    position: fixed;
    top: 0;
    left: 0;
    background: rgba(0,0,0,0.5);
    z-index: 9999999999;
  }
  .el-date-editor .el-range-separator{
  	width: 10% !important;
  }
  .num_range {
    display: flex;
    align-items: center;
  }
  
  .num_range_span {
    font-size: 28px;
  }
  td > .cell > a, td > .cell > span, td > .cell {
		display: -webkit-box;
		-webkit-box-orient: vertical;
		-webkit-line-clamp: 3;
		overflow: hidden;
		text-overflow: ellipsis;
	}
  .expand-all {
		margin-top: 10px;
	}
	.el-table__indent, .el-table__placeholder {
		display: inline-block !important;
	}
.route-map-dialog {
  display: flex;
  height: 500px;
}

.route-map-left {
  flex: 1;
  position: relative;
  height: 100%;
  background: #f5f5f5;
}

.route-map-container {
  width: 100%;
  height: 100%;
}

.route-map-loading {
  position: absolute;
  top: 0;
  left: 0;
  width: 100%;
  height: 100%;
  background: rgba(255, 255, 255, 0.8);
  display: flex;
  justify-content: center;
  align-items: center;
  z-index: 10;
  color: #409eff;
  font-size: 14px;
}

.route-map-right {
  width: 320px;
  padding-left: 20px;
  overflow-y: auto;
  border-left: 1px solid #eee;
}

.route-map-info-row {
  margin-bottom: 15px;
  display: flex;
  flex-direction: column;
}

.route-map-info-label {
  font-weight: bold;
  margin-bottom: 5px;
  color: #333;
}

.route-map-info-value {
  color: #666;
  line-height: 1.5;
  font-size: 14px;
}
</style>

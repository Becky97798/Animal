import Vue from 'vue';
import VueRouter from 'vue-router';
import index from '../views/index.vue';
import login from '../views/login.vue';
import forgot from '../views/forgot.vue';
import register from '../views/register.vue';
Vue.use(VueRouter)

const routes = [
    // 主页
    {
        path: '/',
        name: 'index',
        component: index,
        meta: {
            index: 0,
            title: '首页'
        }
    },

    // 登录
    {
        path: '/login',
        name: 'login',
        component: login,
        meta: {
            index: 0,
            title: '登录'
        }
    },
    {
        path: "/filePreview",
        name: "filePreview",
        component: () => import("../views/filePreview/filePreview.vue"),
        meta: {
            title: "文件预览",
        },
    },
                                                            
            // 注册
        {
            path: '/register',
            name: 'register',
            component: register,
            meta: {
                index: 0,
                title: '注册'
            }
        },
    
	    
    // 忘记密码
    {
        path: '/forgot',
        name: "forgot",
        component: forgot,
        meta: {
            index: 0,
            title: '忘记密码'
        }
    },

    // 修改密码
    {
        path: '/user/password',
        name: "password",
        component: () => import("../views/user/password.vue"),
        meta: {
            index: 0,
            title: '修改密码'
        }
    },

    
    
                // 轮播图路由
        {
            path: '/slides/table',
            name: 'slides_table',
            component: () => import('../views/slides/table.vue'),
            meta: {
                index: 0,
                title: '轮播图列表'
            }
        },
        {
            path: '/slides/view',
            name: 'slides_view',
            component: () => import('../views/slides/view.vue'),
            meta: {
                index: 0,
                title: '轮播图详情'
            }
        },
                    // 文章路由
            {
                path: '/article/table',
                name: 'article_table',
                component: () => import('../views/article/table.vue'),
                meta: {
                    index: 0,
                    title: '新闻资讯列表'
                }
            },
            {
                path: '/article/view',
                name: 'article_view',
                component: () => import('../views/article/view.vue'),
                meta: {
                    index: 0,
                    title: '新闻资讯详情'
                }
            },

            // 文章分类路由
            {
                path: '/article_type/table',
                name: 'article_type_table',
                component: () => import('../views/article_type/table.vue'),
                meta: {
                    index: 0,
                    title: '新闻资讯分类列表'
                }
            },
            {
                path: '/article_type/view',
                name: 'article_type_view',
                component: () => import('../views/article_type/view.vue'),
                meta: {
                    index: 0,
                    title: '新闻资讯分类详情'
                }
            },
                        // 敏感词路由
        {
            path: '/sensitive_vocabulary/table',
            name: 'sensitive_vocabulary_table',
            component: () => import('../views/sensitive_vocabulary/table.vue'),
            meta: {
                index: 0,
                title: '敏感词列表'
            }
        },
        {
            path: '/sensitive_vocabulary/view',
            name: 'sensitive_vocabulary_view',
            component: () => import('../views/sensitive_vocabulary/view.vue'),
            meta: {
                index: 0,
                title: '敏感词详情'
            }
        },
                    
    
            // 论坛路由
        {
            path: '/forum/table',
            name: 'forum_table',
            component: () => import('../views/forum/table.vue'),
            meta: {
                index: 0,
                title: '论坛列表'
            }
        },
        {
            path: '/forum/view',
            name: 'forum_view',
            component: () => import('../views/forum/view.vue'),
            meta: {
                index: 0,
                title: '论坛详情'
            }
        },

        // 论坛分类路由
        {
            path: '/forum_type/table',
            name: 'forum_type_table',
            component: () => import('../views/forum_type/table.vue'),
            meta: {
                index: 0,
                title: '论坛分类列表'
            }
        },
        {
            path: '/forum_type/view',
            name: 'forum_type_view',
            component: () => import('../views/forum_type/view.vue'),
            meta: {
                index: 0,
                title: '论坛分类详情'
            }
        },
    
            // 公告路由
        {
            path: '/notice/table',
            name: 'notice_table',
            component: () => import('../views/notice/table.vue'),
            meta: {
                index: 0,
                title: '通知公告列表'
            }
        },
        {
            path: '/notice/view',
            name: 'notice_view',
            component: () => import('../views/notice/view.vue'),
            meta: {
                index: 0,
                title: '通知公告详情'
            }
        },
            	        
            // 评论路由
        {
            path: '/comment/table',
            name: 'comment_table',
            component: () => import('../views/comment/table.vue'),
            meta: {
                index: 0,
                title: '评论列表'
            }
        },
        {
            path: '/comment/view',
            name: 'comment_view',
            component: () => import('../views/comment/view.vue'),
            meta: {
                index: 0,
                title: '评论详情'
            }
        },
        	            // 普通用户路由
        {
            path: '/ordinary_user/table',
            name: 'ordinary_user_table',
            component: () => import('../views/ordinary_user/table.vue'),
            meta: {
                index: 0,
                title: '普通用户列表'
            }
        },
        {
            path: '/ordinary_user/view',
            name: 'ordinary_user_view',
            component: () => import('../views/ordinary_user/view.vue'),
            meta: {
                index: 0,
                title: '普通用户详情'
            }
        },
		                				            //  志愿用户路由
        {
            path: '/volunteer_users/table',
            name: 'volunteer_users_table',
            component: () => import('../views/volunteer_users/table.vue'),
            meta: {
                index: 0,
                title: ' 志愿用户列表'
            }
        },
        {
            path: '/volunteer_users/view',
            name: 'volunteer_users_view',
            component: () => import('../views/volunteer_users/view.vue'),
            meta: {
                index: 0,
                title: ' 志愿用户详情'
            }
        },
		                				            // 志愿者信息路由
        {
            path: '/volunteer_information/table',
            name: 'volunteer_information_table',
            component: () => import('../views/volunteer_information/table.vue'),
            meta: {
                index: 0,
                title: '志愿者信息列表'
            }
        },
        {
            path: '/volunteer_information/view',
            name: 'volunteer_information_view',
            component: () => import('../views/volunteer_information/view.vue'),
            meta: {
                index: 0,
                title: '志愿者信息详情'
            }
        },
		                				            // 动物类型路由
        {
            path: '/pet_type/table',
            name: 'pet_type_table',
            component: () => import('../views/pet_type/table.vue'),
            meta: {
                index: 0,
                title: '动物类型列表'
            }
        },
        {
            path: '/pet_type/view',
            name: 'pet_type_view',
            component: () => import('../views/pet_type/view.vue'),
            meta: {
                index: 0,
                title: '动物类型详情'
            }
        },
		                				            // 科普信息路由
        {
            path: '/popular_science_information/table',
            name: 'popular_science_information_table',
            component: () => import('../views/popular_science_information/table.vue'),
            meta: {
                index: 0,
                title: '科普信息列表'
            }
        },
        {
            path: '/popular_science_information/view',
            name: 'popular_science_information_view',
            component: () => import('../views/popular_science_information/view.vue'),
            meta: {
                index: 0,
                title: '科普信息详情'
            }
        },
		                				            // 救助信息路由
        {
            path: '/rescue_information/table',
            name: 'rescue_information_table',
            component: () => import('../views/rescue_information/table.vue'),
            meta: {
                index: 0,
                title: '救助信息列表'
            }
        },
        {
            path: '/rescue_information/view',
            name: 'rescue_information_view',
            component: () => import('../views/rescue_information/view.vue'),
            meta: {
                index: 0,
                title: '救助信息详情'
            }
        },
				{
		    path: '/rescue_information/map',
		    name: '/rescue_information_map',
		    component: () => import('../views/rescue_information/map.vue'),
		    meta: {
		        index: 0,
		        title: '救助信息地图'
		    }
		},
		                				            // 救助安排路由
        {
            path: '/salvage_arrangements/table',
            name: 'salvage_arrangements_table',
            component: () => import('../views/salvage_arrangements/table.vue'),
            meta: {
                index: 0,
                title: '救助安排列表'
            }
        },
        {
            path: '/salvage_arrangements/view',
            name: 'salvage_arrangements_view',
            component: () => import('../views/salvage_arrangements/view.vue'),
            meta: {
                index: 0,
                title: '救助安排详情'
            }
        },
		                				            // 任务状态路由
        {
            path: '/task_status/table',
            name: 'task_status_table',
            component: () => import('../views/task_status/table.vue'),
            meta: {
                index: 0,
                title: '任务状态列表'
            }
        },
        {
            path: '/task_status/view',
            name: 'task_status_view',
            component: () => import('../views/task_status/view.vue'),
            meta: {
                index: 0,
                title: '任务状态详情'
            }
        },
		                				            // 动物档案路由
        {
            path: '/animal_archives/table',
            name: 'animal_archives_table',
            component: () => import('../views/animal_archives/table.vue'),
            meta: {
                index: 0,
                title: '动物档案列表'
            }
        },
        {
            path: '/animal_archives/view',
            name: 'animal_archives_view',
            component: () => import('../views/animal_archives/view.vue'),
            meta: {
                index: 0,
                title: '动物档案详情'
            }
        },
		                				            // 救治记录路由
        {
            path: '/treatment_record/table',
            name: 'treatment_record_table',
            component: () => import('../views/treatment_record/table.vue'),
            meta: {
                index: 0,
                title: '救治记录列表'
            }
        },
        {
            path: '/treatment_record/view',
            name: 'treatment_record_view',
            component: () => import('../views/treatment_record/view.vue'),
            meta: {
                index: 0,
                title: '救治记录详情'
            }
        },
		                				            // 领养信息路由
        {
            path: '/adoption_information/table',
            name: 'adoption_information_table',
            component: () => import('../views/adoption_information/table.vue'),
            meta: {
                index: 0,
                title: '领养信息列表'
            }
        },
        {
            path: '/adoption_information/view',
            name: 'adoption_information_view',
            component: () => import('../views/adoption_information/view.vue'),
            meta: {
                index: 0,
                title: '领养信息详情'
            }
        },
		                				            // 领养申请路由
        {
            path: '/application_for_adoption/table',
            name: 'application_for_adoption_table',
            component: () => import('../views/application_for_adoption/table.vue'),
            meta: {
                index: 0,
                title: '领养申请列表'
            }
        },
        {
            path: '/application_for_adoption/view',
            name: 'application_for_adoption_view',
            component: () => import('../views/application_for_adoption/view.vue'),
            meta: {
                index: 0,
                title: '领养申请详情'
            }
        },
		                				            // 领养回访路由
        {
            path: '/adoption_return_visit/table',
            name: 'adoption_return_visit_table',
            component: () => import('../views/adoption_return_visit/table.vue'),
            meta: {
                index: 0,
                title: '领养回访列表'
            }
        },
        {
            path: '/adoption_return_visit/view',
            name: 'adoption_return_visit_view',
            component: () => import('../views/adoption_return_visit/view.vue'),
            meta: {
                index: 0,
                title: '领养回访详情'
            }
        },
		                				            // 志愿活动路由
        {
            path: '/voluntary_activities/table',
            name: 'voluntary_activities_table',
            component: () => import('../views/voluntary_activities/table.vue'),
            meta: {
                index: 0,
                title: '志愿活动列表'
            }
        },
        {
            path: '/voluntary_activities/view',
            name: 'voluntary_activities_view',
            component: () => import('../views/voluntary_activities/view.vue'),
            meta: {
                index: 0,
                title: '志愿活动详情'
            }
        },
		                				            // 活动报名路由
        {
            path: '/activity_registration/table',
            name: 'activity_registration_table',
            component: () => import('../views/activity_registration/table.vue'),
            meta: {
                index: 0,
                title: '活动报名列表'
            }
        },
        {
            path: '/activity_registration/view',
            name: 'activity_registration_view',
            component: () => import('../views/activity_registration/view.vue'),
            meta: {
                index: 0,
                title: '活动报名详情'
            }
        },
		                				    	        {
        path: "/releasing_notices/table",
        name: "releasing_notices_table",
        component: () => import("../views/releasing_notices/table.vue"),
        meta: {
        index: 0,
        title: "通知发布",
        },
    },
    {
        path: "/releasing_notices/view",
        name: "releasing_notices_view",
        component: () => import("../views/releasing_notices/view.vue"),
        meta: {
        index: 0,
        title: "通知发布",
        },
    },
        // 用户路由
    {
        path: '/user/table',
        name: 'user_table',
        component: () => import('../views/user/table.vue'),
        meta: {
            index: 0,
            title: '用户列表'
        }
    },
    {
        path: '/user/view',
        name: 'user_view',
        component: () => import('../views/user/view.vue'),
        meta: {
            index: 0,
            title: '用户详情'
        }
    },
    {
        path: '/user/info',
        name: 'user_info',
        component: () => import('../views/user/info.vue'),
        meta: {
            index: 0,
            title: '个人信息'
        }
    },
    // 用户组路由
    {
        path: '/user_group/table',
        name: 'user_group_table',
        component: () => import('../views/user_group/table.vue'),
        meta: {
            index: 0,
            title: '用户组列表'
        }
    },
    {
        path: '/user_group/view',
        name: 'user_group_view',
        component: () => import('../views/user_group/view.vue'),
        meta: {
            index: 0,
            title: '用户组详情'
        }
    }
]

const router = new VueRouter({
    mode: 'hash',
    base: process.env.BASE_URL,
    routes
})

router.beforeEach((to, from, next) => {
    let token = to.query.token;
    if (token) {
        $.db.set("token", token, 120);
    }
    next();
})

router.afterEach((to, from, next) => {
    let title = "流浪动物救助与领养系统-admin";
    document.title = title;
})

// 解决重载报错
const VueRouterPush = VueRouter.prototype.push;
VueRouter.prototype.push = function push(location) {
  return VueRouterPush.call(this, location).catch((err) => err);
};

export default router

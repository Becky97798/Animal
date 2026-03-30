import Vue from 'vue';
import VueRouter from 'vue-router';
import index from '../views/index.vue'
import login from '../views/account/login.vue';
Vue.use(VueRouter)

const routes = [
	// 主页
	{
		path: '/',
		name: 'index',
		component: index
	},
	// 登录
	{
		path: '/account/login',
		name: 'login',
		component: login
	},
	// 忘记密码
	{
		path: '/account/forgot',
		name: 'forgot',
		component: () => import('../views/account/forgot.vue')
	},
	// 注册账号
	{
		path: '/account/register',
		name: 'register',
		component: () => import('../views/account/register.vue')
	},
	{
    path: "/filePreview",
    name: "filePreview",
    component: () => import("../views/filePreview/filePreview.vue"),
    meta: {
			title: "文件预览",
    },
  },
																// 二维码生成结束
		// 媒体图片
	{
		path: '/media/image',
		name: 'media_image',
		component: () => import('../views/media/image.vue')
	},

	// 音乐
	// {
	// 	path: '/media/music',
	// 	name: 'media_music',
	// 	component: () => import('../views/media/music.vue')
	// },
	// 媒体视频
	{
		path: '/media/video',
		name: 'media_video',
		component: () => import('../views/media/video.vue')
	},
	// 媒体视频
	{
		path: '/user_center/index',
		name: 'user_center_index',
		component: () => import('../views/user_center/index.vue')
	},
	// 文章路由
	{
		path: '/article/list',
		name: 'article_list',
		component: () => import('../views/article/list.vue')
	},
	{
		path: '/article/details',
		name: 'article_details',
		component: () => import('../views/article/details.vue')
	},
	// 浏览网站
	// 收藏路由
	{
		path: '/user/collect',
		name: 'collect_list',
		component: () => import('../views/user/collect.vue')
	},
	// 点赞路由
	{
		path: '/user/praise',
		name: 'praise_list',
		component: () => import('../views/user/praise.vue')
	},
	// 论坛路由
	{
		path: '/forum/list',
		name: 'forum_list',
		component: () => import('../views/forum/list.vue')
	},

	{
		path: '/forum/details',
		name: 'forum_details',
		component: () => import('../views/forum/details.vue')
	},
	{
		path: '/forum/edit',
		name: 'forum_edit',
		component: () => import('../views/forum/edit.vue')
	},
	{
		path: '/forum/table',
		name: 'forum_table',
		component: () => import('../views/forum/table.vue')
	},
	{
		path: '/forum/view',
		name: 'forum_view',
		component: () => import('../views/forum/view.vue')
	},

	{
		path: '/comment/table',
		name: 'comment_table',
		component: () => import('../views/comment/table.vue')
	},
	{
		path: '/comment/view',
		name: 'comment_view',
		component: () => import('../views/comment/view.vue')
	},

	


	// 公告路由
	{
		path: '/notice/list',
		name: 'notice_list',
		component: () => import('../views/notice/list.vue')
	},
	{
		path: '/notice/details',
		name: 'notice_details',
		component: () => import('../views/notice/details.vue')
	},
	// 动物识别
	{
		path: '/web/index4',
		name: 'web_index4',
		component: () => import('../views/web/index4.vue')
	},
	// 普通用户表格路由
	{
		path: '/ordinary_user/table',
		name: '/ordinary_user_table',
		component: () => import('../views/ordinary_user/table.vue')
	},
	// 普通用户详情路由
	{
		path: '/ordinary_user/view',
		name: '/ordinary_user_view',
		component: () => import('../views/ordinary_user/view.vue')
	},
	
	
	
	
	
	//  志愿用户表格路由
	{
		path: '/volunteer_users/table',
		name: '/volunteer_users_table',
		component: () => import('../views/volunteer_users/table.vue')
	},
	//  志愿用户详情路由
	{
		path: '/volunteer_users/view',
		name: '/volunteer_users_view',
		component: () => import('../views/volunteer_users/view.vue')
	},
	
	
	
	
	
	// 志愿者信息表格路由
	{
		path: '/volunteer_information/table',
		name: '/volunteer_information_table',
		component: () => import('../views/volunteer_information/table.vue')
	},
	// 志愿者信息详情路由
	{
		path: '/volunteer_information/view',
		name: '/volunteer_information_view',
		component: () => import('../views/volunteer_information/view.vue')
	},
	
		// 志愿者信息列表路由
	{
		path: '/volunteer_information/list',
		name: '/volunteer_information_list',
		component: () => import('../views/volunteer_information/list.vue')
	},
	
		// 志愿者信息详情路由
	{
		path: '/volunteer_information/details',
		name: '/volunteer_information_details',
		component: () => import('../views/volunteer_information/details.vue')
	},
	
	
	
	// 动物类型表格路由
	{
		path: '/pet_type/table',
		name: '/pet_type_table',
		component: () => import('../views/pet_type/table.vue')
	},
	// 动物类型详情路由
	{
		path: '/pet_type/view',
		name: '/pet_type_view',
		component: () => import('../views/pet_type/view.vue')
	},
	
	
	
	
	
	// 科普信息表格路由
	{
		path: '/popular_science_information/table',
		name: '/popular_science_information_table',
		component: () => import('../views/popular_science_information/table.vue')
	},
	// 科普信息详情路由
	{
		path: '/popular_science_information/view',
		name: '/popular_science_information_view',
		component: () => import('../views/popular_science_information/view.vue')
	},
	
		// 科普信息列表路由
	{
		path: '/popular_science_information/list',
		name: '/popular_science_information_list',
		component: () => import('../views/popular_science_information/list.vue')
	},
	
		// 科普信息详情路由
	{
		path: '/popular_science_information/details',
		name: '/popular_science_information_details',
		component: () => import('../views/popular_science_information/details.vue')
	},
	
	
	
	// 救助信息表格路由
	{
		path: '/rescue_information/table',
		name: '/rescue_information_table',
		component: () => import('../views/rescue_information/table.vue')
	},
	// 救助信息详情路由
	{
		path: '/rescue_information/view',
		name: '/rescue_information_view',
		component: () => import('../views/rescue_information/view.vue')
	},
		// 救助信息添加路由
	{
		path: '/rescue_information/edit',
		name: '/rescue_information_edit',
		component: () => import('../views/rescue_information/edit.vue')
	},
	
	
	
		// 救助信息地图路由
	{
		path: '/rescue_information/map',
		name: '/rescue_information_map',
		component: () => import('../views/rescue_information/map.vue')
	},
	
	
	// 救助安排表格路由
	{
		path: '/salvage_arrangements/table',
		name: '/salvage_arrangements_table',
		component: () => import('../views/salvage_arrangements/table.vue')
	},
	// 救助安排详情路由
	{
		path: '/salvage_arrangements/view',
		name: '/salvage_arrangements_view',
		component: () => import('../views/salvage_arrangements/view.vue')
	},
	
	
	
	
	
	// 任务状态表格路由
	{
		path: '/task_status/table',
		name: '/task_status_table',
		component: () => import('../views/task_status/table.vue')
	},
	// 任务状态详情路由
	{
		path: '/task_status/view',
		name: '/task_status_view',
		component: () => import('../views/task_status/view.vue')
	},
	
	
	
	
	
	// 动物档案表格路由
	{
		path: '/animal_archives/table',
		name: '/animal_archives_table',
		component: () => import('../views/animal_archives/table.vue')
	},
	// 动物档案详情路由
	{
		path: '/animal_archives/view',
		name: '/animal_archives_view',
		component: () => import('../views/animal_archives/view.vue')
	},
	
	
	
	
	
	// 救治记录表格路由
	{
		path: '/treatment_record/table',
		name: '/treatment_record_table',
		component: () => import('../views/treatment_record/table.vue')
	},
	// 救治记录详情路由
	{
		path: '/treatment_record/view',
		name: '/treatment_record_view',
		component: () => import('../views/treatment_record/view.vue')
	},
	
	
	
	
	
	// 领养信息表格路由
	{
		path: '/adoption_information/table',
		name: '/adoption_information_table',
		component: () => import('../views/adoption_information/table.vue')
	},
	// 领养信息详情路由
	{
		path: '/adoption_information/view',
		name: '/adoption_information_view',
		component: () => import('../views/adoption_information/view.vue')
	},
	
		// 领养信息列表路由
	{
		path: '/adoption_information/list',
		name: '/adoption_information_list',
		component: () => import('../views/adoption_information/list.vue')
	},
	
		// 领养信息详情路由
	{
		path: '/adoption_information/details',
		name: '/adoption_information_details',
		component: () => import('../views/adoption_information/details.vue')
	},
	
	
	
	// 领养申请表格路由
	{
		path: '/application_for_adoption/table',
		name: '/application_for_adoption_table',
		component: () => import('../views/application_for_adoption/table.vue')
	},
	// 领养申请详情路由
	{
		path: '/application_for_adoption/view',
		name: '/application_for_adoption_view',
		component: () => import('../views/application_for_adoption/view.vue')
	},
		// 领养申请添加路由
	{
		path: '/application_for_adoption/edit',
		name: '/application_for_adoption_edit',
		component: () => import('../views/application_for_adoption/edit.vue')
	},
	
	
	
	
	
	// 领养回访表格路由
	{
		path: '/adoption_return_visit/table',
		name: '/adoption_return_visit_table',
		component: () => import('../views/adoption_return_visit/table.vue')
	},
	// 领养回访详情路由
	{
		path: '/adoption_return_visit/view',
		name: '/adoption_return_visit_view',
		component: () => import('../views/adoption_return_visit/view.vue')
	},
	
	
	
	
	
	// 志愿活动表格路由
	{
		path: '/voluntary_activities/table',
		name: '/voluntary_activities_table',
		component: () => import('../views/voluntary_activities/table.vue')
	},
	// 志愿活动详情路由
	{
		path: '/voluntary_activities/view',
		name: '/voluntary_activities_view',
		component: () => import('../views/voluntary_activities/view.vue')
	},
	
		// 志愿活动列表路由
	{
		path: '/voluntary_activities/list',
		name: '/voluntary_activities_list',
		component: () => import('../views/voluntary_activities/list.vue')
	},
	
		// 志愿活动详情路由
	{
		path: '/voluntary_activities/details',
		name: '/voluntary_activities_details',
		component: () => import('../views/voluntary_activities/details.vue')
	},
	
	
	
	// 活动报名表格路由
	{
		path: '/activity_registration/table',
		name: '/activity_registration_table',
		component: () => import('../views/activity_registration/table.vue')
	},
	// 活动报名详情路由
	{
		path: '/activity_registration/view',
		name: '/activity_registration_view',
		component: () => import('../views/activity_registration/view.vue')
	},
		// 活动报名添加路由
	{
		path: '/activity_registration/edit',
		name: '/activity_registration_edit',
		component: () => import('../views/activity_registration/edit.vue')
	},
	
	
	
	
	

	// 用户路由
	{
		path: '/user/index',
		name: 'user_index',
		component: () => import('../views/user/index.vue')
	},
	// 基本信息
	{
		path: '/user/info',
		name: 'user_info',
		component: () => import('../views/user/info.vue')
	},
	{
	    path: "/user/my_home_page",
	    name: "my_home_page",
	    component: () => import("../views/user/my_home_page.vue"),
	},
	// 找回密码
	{
		path: '/user/password',
		name: 'user_password',
		component: () => import('../views/user/password.vue')
	},

	// 搜索
	{
		path: '/search',
		name: 'search',
		component: () => import('../views/search/index.vue')
	},
	// 局部搜索
	{
		path: '/search/details',
		name: 'search_details',
		component: () => import('../views/search/details.vue')
	}
]

const router = new VueRouter({
	mode: 'hash',
	base: process.env.BASE_URL,
	routes
})

router.afterEach((to, from, next) => {
	let title = "流浪动物救助与领养系统-home";
	document.title = title;
	document.logo = "流浪动物救助与领养系统"
})


router.beforeEach((to, from, next) => {
  window.scrollTo(0, 0);
  next();
});

export default router

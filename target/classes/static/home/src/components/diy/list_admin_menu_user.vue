<template>
  <div class="list_menu diy_menu">
    <router-link
            to="/user_center/index"
            class="menu_item"
            :class="{ selected: this.$route.path=== '/user_center/index'}"
     >
      <span class="left_span">个人首页</span>
      <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
    </router-link>
                              <router-link
          to="/ordinary_user/table"
          class="menu_item"
          :class="{ selected: this.$route.path=== '/ordinary_user/table'}"
          v-if="$check_action('/ordinary_user/table','get')">
        <span class="left_span">{{ $page_title("/ordinary_user/table") || "普通用户" }}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
      </router-link>
                                                                                                                                                                                                                                                                                                                                                                                          <router-link
          to="/volunteer_users/table"
          class="menu_item"
          :class="{ selected: this.$route.path=== '/volunteer_users/table'}"
          v-if="$check_action('/volunteer_users/table','get')">
        <span class="left_span">{{ $page_title("/volunteer_users/table") || " 志愿用户" }}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
      </router-link>
                                                                                                                                                                                                                                                                                                                                                                                          <router-link
          to="/volunteer_information/table"
          class="menu_item"
          :class="{ selected: this.$route.path=== '/volunteer_information/table'}"
          v-if="$check_action('/volunteer_information/table','get')">
        <span class="left_span">{{ $page_title("/volunteer_information/table") || "志愿者信息" }}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
      </router-link>
                                                                                                                                                                                                                                                                                                                                                                                          <router-link
          to="/pet_type/table"
          class="menu_item"
          :class="{ selected: this.$route.path=== '/pet_type/table'}"
          v-if="$check_action('/pet_type/table','get')">
        <span class="left_span">{{ $page_title("/pet_type/table") || "动物类型" }}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
      </router-link>
                                                                                                                                                                                                                                                                                                                                                                                          <router-link
          to="/popular_science_information/table"
          class="menu_item"
          :class="{ selected: this.$route.path=== '/popular_science_information/table'}"
          v-if="$check_action('/popular_science_information/table','get')">
        <span class="left_span">{{ $page_title("/popular_science_information/table") || "科普信息" }}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
      </router-link>
                                                                                                                                                                                                                                                                                                                                                                                          <router-link
          to="/rescue_information/table"
          class="menu_item"
          :class="{ selected: this.$route.path=== '/rescue_information/table'}"
          v-if="$check_action('/rescue_information/table','get')">
        <span class="left_span">{{ $page_title("/rescue_information/table") || "救助信息" }}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
      </router-link>
                                                                                                                                                                                                                                                                                                                                                                                          <router-link
          to="/salvage_arrangements/table"
          class="menu_item"
          :class="{ selected: this.$route.path=== '/salvage_arrangements/table'}"
          v-if="$check_action('/salvage_arrangements/table','get')">
        <span class="left_span">{{ $page_title("/salvage_arrangements/table") || "救助安排" }}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
      </router-link>
                                                                                                                                                                                                                                                                                                                                                                                          <router-link
          to="/task_status/table"
          class="menu_item"
          :class="{ selected: this.$route.path=== '/task_status/table'}"
          v-if="$check_action('/task_status/table','get')">
        <span class="left_span">{{ $page_title("/task_status/table") || "任务状态" }}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
      </router-link>
                                                                                                                                                                                                                                                                                                                                                                                          <router-link
          to="/animal_archives/table"
          class="menu_item"
          :class="{ selected: this.$route.path=== '/animal_archives/table'}"
          v-if="$check_action('/animal_archives/table','get')">
        <span class="left_span">{{ $page_title("/animal_archives/table") || "动物档案" }}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
      </router-link>
                                                                                                                                                                                                                                                                                                                                                                                          <router-link
          to="/treatment_record/table"
          class="menu_item"
          :class="{ selected: this.$route.path=== '/treatment_record/table'}"
          v-if="$check_action('/treatment_record/table','get')">
        <span class="left_span">{{ $page_title("/treatment_record/table") || "救治记录" }}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
      </router-link>
                                                                                                                                                                                                                                                                                                                                                                                          <router-link
          to="/adoption_information/table"
          class="menu_item"
          :class="{ selected: this.$route.path=== '/adoption_information/table'}"
          v-if="$check_action('/adoption_information/table','get')">
        <span class="left_span">{{ $page_title("/adoption_information/table") || "领养信息" }}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
      </router-link>
                                                                                                                                                                                                                                                                                                                                                                                          <router-link
          to="/application_for_adoption/table"
          class="menu_item"
          :class="{ selected: this.$route.path=== '/application_for_adoption/table'}"
          v-if="$check_action('/application_for_adoption/table','get')">
        <span class="left_span">{{ $page_title("/application_for_adoption/table") || "领养申请" }}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
      </router-link>
                                                                                                                                                                                                                                                                                                                                                                                          <router-link
          to="/adoption_return_visit/table"
          class="menu_item"
          :class="{ selected: this.$route.path=== '/adoption_return_visit/table'}"
          v-if="$check_action('/adoption_return_visit/table','get')">
        <span class="left_span">{{ $page_title("/adoption_return_visit/table") || "领养回访" }}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
      </router-link>
                                                                                                                                                                                                                                                                                                                                                                                          <router-link
          to="/voluntary_activities/table"
          class="menu_item"
          :class="{ selected: this.$route.path=== '/voluntary_activities/table'}"
          v-if="$check_action('/voluntary_activities/table','get')">
        <span class="left_span">{{ $page_title("/voluntary_activities/table") || "志愿活动" }}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
      </router-link>
                                                                                                                                                                                                                                                                                                                                                                                          <router-link
          to="/activity_registration/table"
          class="menu_item"
          :class="{ selected: this.$route.path=== '/activity_registration/table'}"
          v-if="$check_action('/activity_registration/table','get')">
        <span class="left_span">{{ $page_title("/activity_registration/table") || "活动报名" }}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
      </router-link>
                                                                                                                          <router-link
          to="/forum/table"
          class="menu_item"
          :class="{ selected: this.$route.path=== '/forum/table'}"
          v-if="$check_action('/forum/table','get')">
        <span class="left_span">{{$page_title("/forum/table") || "论坛"}}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
      </router-link>
                                                  <router-link
              to="/user/collect"
              class="menu_item"
              :class="{ selected: this.$route.path=== '/user/collect'}"
              v-if="$check_action('/collect/list','get')">
        <span class="left_span">{{$page_title("/collect/list") || "收藏记录"}}</span>
        <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
  </router-link>
  <router-link
      to="/user/praise"
      class="menu_item"
      :class="{ selected: this.$route.path === '/user/praise' }" 
      v-if="$check_action('/praise/list','get')">
      <span class="left_span">{{$page_title("/praise/list") || "点赞记录"}}</span>
      <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
    </router-link>
	<router-link
	            to="/comment/table"
	            class="menu_item"
	            :class="{ selected: this.$route.path=== '/comment/table'}"
	            v-if="$check_action('/comment/table','get')">
	      <span class="left_span">{{$page_title("/comment/table") || "评论管理"}}</span>
	      <span class="right_span"><b-icon icon="house-fill"></b-icon></span>
	</router-link>
  </div>
</template>

<script>
import mixin from "@/mixins/page.js";
export default {
  mixins: [mixin],
  data() {
    return {
    };
  },
  mounted() {
  },
  methods: {
  },

  components: {
  },
};
</script>

<style scoped>
.list_menu {
  flex: 0 0 25%;
  border-bottom: 1px solid #eee;
}
.menu_item {
  display: flex;
  justify-content: space-between;
  padding: 15px 20px;
  border: 1px solid #eee;
  border-bottom: none;
  background-color: #fff;
}
.menu_item.selected {
  background-color: #000;
}
.menu_item.selected span {
  color: #fff ;
}
.content {
  flex: 0 0 74%;
}
</style>

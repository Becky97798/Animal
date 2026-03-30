<template>
	<div class="page_user" id="user_address">
		<div class="warp">
			<div class="container">
				<div class="row justify-content-between">
					<div class="col-12 col-md-3">
						<div class="card_menu">
							<!-- 左侧边栏 -->
							<list_admin_menu_user></list_admin_menu_user>
						</div>
					</div>
					<div class="col-12 col-md-9">
						<div class="card_addres pl-2">
							<!-- 科普信息 -->
							<div><span>科普信息</span></div>
							<table_popular_science_information v-if="$check_action('/popular_science_information/table','get')"></table_popular_science_information>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
</template>


<script>
	import list_admin_menu_user from "@/components/diy/list_admin_menu_user.vue";
	import table_popular_science_information from "../../components/diy/table_popular_science_information.vue";
	export default {
		data() {
			return {
			};
		},
		mounted() {
		},
		methods: {
		},

		components: {
			list_admin_menu_user,
			table_popular_science_information,
		},
	};
</script>

<style scoped>
	.container {
		min-height: 800px;
	}
</style>

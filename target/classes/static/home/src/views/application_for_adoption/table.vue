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
							<!-- 领养申请 -->
							<div><span>领养申请</span></div>
							<table_application_for_adoption v-if="$check_action('/application_for_adoption/table','get')"></table_application_for_adoption>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
</template>


<script>
	import list_admin_menu_user from "@/components/diy/list_admin_menu_user.vue";
	import table_application_for_adoption from "../../components/diy/table_application_for_adoption.vue";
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
			table_application_for_adoption,
		},
	};
</script>

<style scoped>
	.container {
		min-height: 800px;
	}
</style>

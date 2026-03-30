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
							<!-- 领养回访 -->
							<div><span>领养回访</span></div>
							<table_adoption_return_visit v-if="$check_action('/adoption_return_visit/table','get')"></table_adoption_return_visit>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
</template>


<script>
	import list_admin_menu_user from "@/components/diy/list_admin_menu_user.vue";
	import table_adoption_return_visit from "../../components/diy/table_adoption_return_visit.vue";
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
			table_adoption_return_visit,
		},
	};
</script>

<style scoped>
	.container {
		min-height: 800px;
	}
</style>

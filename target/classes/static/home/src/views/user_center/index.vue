<template>
	<div class="page_user my_home" id="user_address">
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
							<div class="warp">
								<div class="container-fluid">
									<el-row>
										<div>欢迎来到个人中心</div>
									</el-row>
									<el-row>

										<el-col :span="24">
											<div class="screen-container">
												<iframe v-if="iframeSrc" ref="dynamicIframe" :src="iframeSrc" frameborder="0" :style="{ width: '100%', border: 'none', height: 'auto' }" @load="adjustIframeHeight"></iframe>
											</div>
										</el-col>
                              									</el-row>
								</div>
							</div>
						</div>
					</div>
				</div>
			</div>
		</div>
	</div>
</template>

<script>
	import list_admin_menu_user from "@/components/diy/list_admin_menu_user.vue";
	export default {
		data() {
			return {
				iframeSrc: null,
																		};
		},
		mounted() {
			this.initScreenIframe();
		},
		methods: {
			initScreenIframe() {
				this.iframeSrc = null;
				let href = window.location.href;
				if (href.indexOf('/home/dist/index.html') !== -1) {
					href = href.split('/home/dist/index.html')[0]
					href = href + '/home/dist/screen/main.html'
				} else {
					href = window.location.origin + '/screen/main.html'
				}
				setTimeout(() => {
					this.iframeSrc = href + '?user_id=' + this.$store.state.user.user_id + "&user_group=" + this.$store.state.user.user_group
				}, 500);
			},
			adjustIframeHeight() {
				const iframe = this.$refs.dynamicIframe;
				try {
					const contentHeight = iframe.contentDocument.body.scrollHeight;
					iframe.style.height = contentHeight + 'px';
					// 监听内部 DOM 变化（动态内容）
					const observer = new MutationObserver(() => {
						const newHeight = iframe.contentDocument.body.scrollHeight;
						iframe.style.height = newHeight + 'px';
					});

					observer.observe(iframe.contentDocument.body, {
						childList: true, // 监听子元素变化
						subtree: true, // 监听所有后代元素
						attributes: true, // 监听属性变化
					});

					// 在组件销毁时停止监听（避免内存泄漏）
					this.$once('hook:beforeDestroy', () => {
						observer.disconnect();
					});
				} catch (e) {
					console.error("无法访问DOM，可能是跨域限制", e);
				}
			},
			async get_nickname(list,flag){
				if (flag) {
					for (let i=0;i<list.length;i++){
						await this.$get(
								"~/api/user/get_obj?user_id="+list[i],
								null,
								(json) => {
									if (json.result) {
										list[i] = json.result.obj.nickname;
									}
								});
					}
				}else {
					for (let i=0;i<list.length;i++){
						await this.$get(
								"~/api/user/get_obj?user_id="+list[i].name,
								null,
								(json) => {
									if (json.result) {
										list[i].name = json.result.obj.nickname;
									}
								});
					}
				}
			},
                              		},
		created() {
                              		},
		components: {
			list_admin_menu_user
		},
	};
</script>

<style scoped>
	.container {
		min-height: 800px;
	}
	.progress-item {
		width: 100%;
		display: flex;
		flex-direction: row;
		align-items: center;
		margin-bottom: 20px;
	}

	.progress-item .progress-item-content {
		width: 65%;
		display: flex;
		flex-direction: column;
		height: 80px;
		margin-left: 10px;
		font-size: 14px;
	}

	.progress-item .progress-item-content > p {
		margin-bottom: 5px;
	}

	.progress-item .progress-item-content .progress-item-content-progress {
		display: flex;
		flex-direction: row;
		align-items: center;
		margin-top: auto;
	}
</style>

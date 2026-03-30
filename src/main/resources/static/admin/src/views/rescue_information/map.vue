<template>
  <div id="map"></div>
</template>
<script>
import mixin from "@/mixins/page.js";
import AMapLoader from '@amap/amap-jsapi-loader';

export default {
  mixins: [mixin],
  data() {
    return {
      map: null,
    };
  },
  mounted() {
    const key = "7a197d3785dc29b7e53d2d9c27f4f76e";
    AMapLoader.load({
      key,
      version: '2.0',
      plugins: ['AMap.Scale', 'AMap.ToolBar', 'AMap.HawkEye', 'AMap.MapType', 'AMap.InfoWindow'],
    })
      .then((AMap) => {
        this.initMap(AMap);
      })
      .catch((e) => {
        console.error('AMap JSAPI 加载失败，请检查 VITE_AMAP_KEY 是否配置正确', e);
      });
  },
  methods: {
    async get_list() {
      const res = await this.$get("~/api/rescue_information/get_list", {
        page: 1,
        size: 9999,
      });
      return res.result.list || [];
    },

    // 初始化地图（高德）
    async initMap(AMap) {
      this.map = new AMap.Map('map', {
        center: [116.404, 39.915],
        zoom: 15,
        viewMode: '2D',
      });

      const list = await this.get_list();
      const markers = [];

      if (list && list.length) {
        list.forEach((item) => {
          if (item.mark_address) {
            const position = [item.mark_lng, item.mark_lat];
            const marker = new AMap.Marker({
              position,
              label: {
                content: item.mark_address,
                direction: 'bottom',
                offset: new AMap.Pixel(0, 2),
              },
            });

            marker.on('click', () => {
              const content =
                '<div class="map_tips" style="height: 200px; overflow-y: auto;padding-bottom: 20px;">' +
                // 动态字段展示（Velocity 模板在构建期展开）
                ''
                + ''
                + ''
                + ''
                + ''
                + ''
                + ''
                + ''
                + ''
                + ''
                + ''
                + ''
                + ''
                + ''
                + ''
                + ''
                + ''
                + ''
                + ''
                + ''
                + ''
                + ''
                + ''
                + ''
                + ''
                + ''
                + ''
                + ''
                + ''
                + '</div>';
              this.openInfo(content, position, AMap);
            });

            markers.push(marker);
          }
        });

        this.map.add(markers);
        this.map.setFitView(markers);
      }

      // 添加控件（高德）
      this.map.addControl(new AMap.ToolBar());
      this.map.addControl(new AMap.Scale());
      this.map.addControl(new AMap.HawkEye());
      this.map.addControl(new AMap.MapType());
    },

    // 打开信息窗口（高德）
    openInfo(content, position, AMap) {
      const infoWindow = new AMap.InfoWindow({
        content,
        anchor: 'bottom-center',
        offset: new AMap.Pixel(0, -40),
        autoMove: true,
      });
      infoWindow.open(this.map, position);
    },
  },
};
</script>

<style type="text/css">
#map {
  width: 100%;
  min-height: 700px;
  max-height: 100%;
}
</style>

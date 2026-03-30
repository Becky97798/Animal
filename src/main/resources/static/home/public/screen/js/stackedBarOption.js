// 堆叠条形图 option 封装
// data: 数据数组，格式为 [[分类名称1, 定制库存, 定制价格], [分类名称2, 定制库存, 定制价格], ...]
// labels: 标签数组，对应data中每个子数组的第一个元素
// seriesNames: 系列名称数组，如 ['定制库存', '定制价格']
function getStackedBarOption(data, labels, seriesNames) {

    var values = [];
    data.forEach(o => {
        values.push(o.splice(1));
    });

    var series = [];
    for (let i = 0; i < seriesNames.length; i++) {
        series.push({
            name: seriesNames[i],
            type: 'bar',
            stack: 'total',
            data: values.map(v => v[i]),
            itemStyle: { color: stackedBarColors.colorList[i % stackedBarColors.colorList.length] }
        });
    }
    return {
		grid: {
			left: '15%',
		},
        tooltip: {
            trigger: 'axis',
            axisPointer: {
                type: 'shadow'
            }
        },
        legend: {
            data: seriesNames,
            textStyle: { color: stackedBarColors.legend }
        },
        xAxis: {
            type: 'value',
            axisLabel: { color: stackedBarColors.xAxis }
        },
        yAxis: {
            type: 'category',
            data: labels,
            axisLabel: { 
				color: stackedBarColors.yAxis,
				formatter: function(value) {
					return value.length > 6 ? value.substring(0,6)+'...' : value;
				}
			}
        },
		dataZoom: [
            {
                type: 'slider',
                yAxisIndex: 0, // 注意这里改为yAxis
                show: false,
                start: 0,
                end: (6 / labels.length) * 100,
                height: 20,
                left: '15%',
                right: '5%',
                bottom: 0,
            },
            {
                type: 'inside',
                yAxisIndex: 0, // 注意这里改为yAxis
                start: 0,
                end: (6 / labels.length) * 100
            }
        ],
        series: series
    };
}
function initStackedBarWithAutoScroll(domElement, data, labels, seriesNames) {
    const chart = echarts.init(domElement);
    const option = getStackedBarOption(data, labels, seriesNames);
    chart.setOption(option);

    const showCount = 6;
    const totalCount = labels.length;
    
    // 数据不足时不启用滚动
    if (totalCount <= showCount) return { chart };

    let currentIndex = 0;
    const intervalId = setInterval(() => {
        currentIndex = (currentIndex + 1) % totalCount;
        
        // 处理末尾情况
        let start, end;
        if (currentIndex + showCount > totalCount) {
            start = totalCount - showCount;
            end = totalCount - 1;
            currentIndex = -1; // 下次会变成0
        } else {
            start = currentIndex;
            end = currentIndex + showCount - 1;
        }
        
        chart.dispatchAction({
            type: 'dataZoom',
            startValue: labels[start],
            endValue: labels[end],
            yAxisIndex: 0 // 注意这里改为yAxis
        });
    }, 2500);

    return { chart, intervalId };
}

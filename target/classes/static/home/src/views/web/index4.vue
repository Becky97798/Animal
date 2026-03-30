<template>
  <div id ="outerdiv">
    <iframe src="https://app.xunjiepdf.com/ocranimal/" id ='inneriframe' scrolling="no"></iframe>
  </div>
</template>

<script>
	export default {

	}
</script>

<style scoped="scoped">
    #outerdiv
    {
      margin: 0 auto;
      width:1600px;
      height:580px;
      overflow:hidden;
      position:relative;
    }

    #inneriframe
    {
      position:absolute;
      top:-120px;
      left:-230px;
      width:1600px;
      height:800px;
    }
</style>

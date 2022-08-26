<script>
	export default {
		onLaunch: function() {
			console.log('App Launch')
		},
		onShow: function() {
			console.log('App Show')
		},
		onHide: function() {
			console.log('App Hide')
		}
	}
</script>

<style lang="scss">
	/*#ifndef APP-NVUE*/  
		@import "./style/common.scss";
		 page {
			background-color: #f5f5f5;
		}
	/*#endif*/
</style>

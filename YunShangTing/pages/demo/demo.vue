<template>
	<view>
		<button class="uni-btn"  type="warn" @tap="getLocation" >获取位置</button>
		<view>{{city}}</view>
	</view>
</template>

<script>
	export default {
		data() {
			return {
				city:0,
			}
		},
		onReady() {
			// getLocation(){
			// 	uni.getLocation({
			// 		type: 'gcj02',
			// 		//geocode:true,
			// 		success: function (res) {
			// 			this.city=res.longitude;
			// 			console.log(this.city)
			// 			this.changgecity(res.longitude)
			// 		}
			// 	});
			// 	console.log(this.city)
			// }
		},
		methods: {
			getLocation(){
				console.log("点击了getLocation()")
				uni.getLocation({
					type: 'gcj02',
					//geocode:true,
					success: (res) =>  {
						this.city=res.longitude;
						console.log(this.city)
						this.changgecity(res.longitude)
					}
				});
				console.log(this.city)
			},
			changgecity(e){
				this.city=e
			}
		}
	}
</script>

<style>

</style>

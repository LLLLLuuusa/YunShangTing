<template>
	<view class="content">
		<!-- <view>
			<nv :config="config"></nv>
		</view> -->
		<view>
			<map class='map' 
			:longitude="myLonggitude" 
			:latitude="myLatitude" 
			:scale='scale' 
			:markers='markers'
			:polyline='polyline'
			@callouttap='labeltap()'>
			</map>
		</view>
		
		<view class="card">
			<text class="welcome">
				欢迎使用
			</text>
			<view class="newcard">
				<view>
					<button class='saomaButton' @click="saoma()">
						<icon class="icon-link iconfont" size="26">&#xe8b5;</icon>
						扫码租用
					</button>
				</view>
				<view>
					<uni-search-bar class="uni-mt-10" radius="5" placeholder="请输入查找的车位" clearButton="auto" cancelButton="none" @confirm="search" bgColor="#F1F4F8" />
				</view>
			</view>
			
		</view>
		
	</view>
</template>

<script>
	import Amap from '@/components/Lyn4ever-gaodeRoutePlanning/lyn4ever-gaode.js';
	
	export default {
		data() {
			return {
				myLonggitude:0,
				myLatitude:0,
				scale:18,
				markers:[
					{
						id:98,
						longitude:119.205675,
						latitude:26.032491,
						iconPath:'/static/parking.png',
						width: 30,
						height: 30,
						callout:{
							content:'立即租用',
							borderRadius:'20rpx',
							borderWidth:'20rpx',
						}
						
					},
				],
				polyline: [{
					points: [
						{longitude:119.205675,latitude:26.032491,},
						{longitude:119.208175,latitude:26.032491,},
					],
					color: "#31c27c",
					width: 50,
					// dottedLine:true,
					arrowLine: true,
					// dottedLine
					// arrowIconPath:"/static/traffic_texture_darkred.png",
					borderColor:"#800000",
					borderWidth:10,
					
					
					
					
				}],
				
				searchValue: '123123',
			}
		},
		onReady() {
			uni.getLocation({
					type: 'gcj02',	
					success: (res) => {
						this.myLonggitude =res.longitude;
						this.myLatitude = res.latitude;				
						let arr=[
							{
								id:0,
								longitude:res.longitude,
								latitude:res.latitude,
								iconPath:'/static/greenMark.png',
								width: '50rpx',
								height: '50rpx',
							}
						]
						this.markers=[...this.markers,...arr];
					},
					address:(res) =>{
						console.log('address',res)
					},
											
				});
											
		},
		onLoad(){
			let that = this
			var startPoi = "119.208175,26.031241";
			var wayPoi = "";
			var endPoi = "119.205675,26.03249";
			Amap.line(startPoi, endPoi, wayPoi,function(res){
					// console.log(res.width)
			        // that.polyline.push(res)
					that.polyline.push(res)
			});
		},
		methods: {
			search(res) {
				uni.showToast({
					title: '搜索：' + res.value,
					icon: 'none'
				})
			},
			saoma(){
				console.log("我被点击了")
				console.log(this.polyline)
			},
			labeltap(res){
				console.log("气泡被点击了")
				uni.navigateTo({
					url:"/pages/tabel/hireTabel"
				})
			},
			
		},
		
	}
</script>

<style lang="scss">
	
	// @import url('https://at.alicdn.com/t/font_3342937_lb62hwtemv.css');
	
	.welcome{
		font-weight: bold;
		padding-left: 40rpx;//字向右移动
		color:#7f7f7f ;
	}
	.constant{
		height: 100vh;
		width: 100vw;
		overflow: hidden;
	}
	.iconfont {
		font-size: 20px;
	}
	.map{
		width: 100%;
		height: 79vh;
	}
	.search{
		radio: 10;
		width: 450rpx;
		margin: 10px;
	}
	// 卡片状态
	.card{
		background-color: #93C5F6;
		border-top-left-radius: 20rpx;
		border-top-right-radius: 20rpx;
		padding-top: 10rpx;
		height:13vh ;
	}
	.newcard{
		background-color: #FFFFFF;
		margin-top: 20rpx;//间距-蓝与白
		padding-top: 20rpx;
		padding-bottom: 10rpx;
		height:13vh ;
	}
	.saomaButton{
		color: #FFFFFF;
		width: 375rpx;
		background-color: #34C0CF;
	}
	//搜索框
	.search-result {
		padding-top: 10px;
		padding-bottom: 20px;
		text-align: center;
		bgColor:"#F1F4F8";
	}
	
	.search-result-text {
		text-align: center;
		font-size: 14px;
		color:#666;
	}
	
	.example-body {
		/* #ifndef APP-NVUE */
		display: block;
		/* #endif */
		padding: 0px;
	}
	
	.uni-mt-10 {
		padding-top: 10px;
	}
	
</style>
<template>
	<view class="content">
		<!-- <view>
			<nv :config="config"></nv>
		</view> -->
		<view>
			<map 
			id="1"
			class='map' 
			:longitude="myLonggitude" 
			:latitude="myLatitude" 
			:scale='scale' 
			:markers='markers'
			:controls="controls" 
			:enable-poi=true
			@callouttap='labeltap()'
			@regionchange='getCenterLocation'
			>
			
				<cover-view class='demos'>测试</cover-view>
			</map>
		</view>
		
		<view class="card">
			<text class="welcome">
				欢迎使用
			</text>
			<view class="newcard">
				<view>
					<uni-search-bar class="uni-mt-10" radius="5" placeholder="请输入查找的车位" clearButton="auto" cancelButton="none" @confirm="search" bgColor="#F1F4F8" />
				</view>
			</view>
			``
		</view>
		
	</view>
</template>

<script>
	export default {
		data() {
			return {
				myLonggitude:0,
				myLatitude:0,
				scale:18,
				markers:[
					{
						id:1,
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
						
					}
				],
				controls:[{
					id:111,
					iconPath:'/static/centenMark.png',
					position:{
						left:161,
						top:285,
					},
					clickable:true

				}],
				searchValue: '123123',
			}
		},
		onReady(){
			uni.getLocation({
					type: 'gcj02',	
					success: (res) => {
						console.log(res,'获取当前位置')
						console.log(this.myLonggitude,this.myLatitude,'默认位置')
						this.myLonggitude =res.longitude;
						this.myLatitude = res.latitude;
						console.log(this.myLonggitude,this.myLatitude,'当前位置');
						
						let arr=[
							{
								id:0,
								longitude:res.longitude,
								latitude:res.latitude,
								iconPath:'/static/greenMark.png',
								width: 30,
								height: 30,
							}
						]
						this.markers=[...this.markers,...arr];
						
					},
					address:(res) =>{
						console.log('address',res)
					},
											
				});
		},
		onShow() {
			
											
		},
		methods: {
			getCenterLocation(){
				let mapContext = uni.createMapContext("1",this);
				mapContext.getCenterLocation({
					success:(res=>{
						console.log(res.longitude,res.latitude)
					})
				})
				
			},
			search(res) {
				uni.showToast({
					title: '搜索：' + res.value,
					icon: 'none'
				})
			},
			saoma(){
				console.log("我被点击了")
				
			},
			labeltap(res){
				console.log("气泡被点击了")
				uni.navigateTo({
					url:"/pages/tabel/hireTabel"
				})
			}
			
		},
		
	}
</script>

<style lang="scss">
	.demos{
		padding: 10%;
	}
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
		height: 85vh;
		text-align: center;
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
		height:8vh ;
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
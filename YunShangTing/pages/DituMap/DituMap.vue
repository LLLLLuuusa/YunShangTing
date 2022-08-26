<template>
	<view>
		<view>
			<nv :config="config"></nv>
		</view>
		<view>
			<map class='map' 
			:longitude="longgitude" 
			:latitude="latitude" 
			:scale='scale' 
			:markers="markers">
			</map>
		</view>
	</view>
		
		
</template>

<script>
	
	export default {
		data() {
			return {
				config:{
					// title:"导航栏",
					bgColor:"#34C0CF",
					type:"search",
					search:{
						value:"",
						placeholder:"搜索",
					},
					address:
					{
						province:'福州',
						bgColor:"#34C0CF"
					},
					hideback:true,
					btn:[
						{
							icon:"/static/saoyisao.png"
						}
					]
				},
				// 26.032491,119.205675
				longgitude:119.205675,
				latitude:26.032491,
				scale:20,
				markers:[
					{
						longitude:119.205675,
						latitude:26.032491,
						iconPath:'/static/locationCallOut.png',
						width: 30,
						height: 30,
						callout:{
							content:'停车位一'
						}
						
					}
				]
			}
		},
		methods: {
		        
		 }
			 
	}
</script>
	
<style lang="scss">
	.map{
		width: 750rpx;
		height: 1500rpx;
	}
	.search{
		radio: 10;
		width: 400rpx;
		margin: 10px;
	}
	
</style>

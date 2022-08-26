<template>
	<view class="content">
		<!-- 公共组件-每个页面必须引入 -->
		<public-module></public-module>
		<view class="avatorWrapper">
			<view class="avator">
				<image class="img" src="../../static/haircut.png" mode="widthFix"></image>
			</view>
		</view>
		<view class="form">
			<uni-forms  ref="form" :modelValue="formData" :rules="rules">
				<uni-forms-item name="licenseNumber">
					<input class="input" type="text" value="" v-model="formData.licenseNumber" placeholder="请输入车牌号" />
				</uni-forms-item>
				<uni-forms-item name="password">
					<input class="input" type="password" value="" v-model="formData.password" placeholder="请输入密码" />
				</uni-forms-item>
			</uni-forms>
			<text class="erroeLogin" :style="{'display':(state?'none':'block')}">车牌号/密码错误</text>

			<view class="loginBtn" @click="submit">
				<text class="btnValue">登录</text>
			</view>
		</view>

		<view class="forgotBtn">
			<navigator url="../register/register"><text>- 注册 -</text></navigator>
		</view>
		
	</view>
	</view>
</template>



<script>
	import { mapState, mapMutations } from 'vuex';
	import base from '@/config/baseUrl';
	export default {
		data() {
			return {
				baseUrl:base.baseUrl,
				formData: {
					licenseNumber: '闽A88888',
					password:'123456',
					// licenseNumber: '',
					// password:'',
				},
				rules: {
					licenseNumber: {
						rules: [{
							required: true,
							errorMessage: '请输入注册车牌号'
						}, {
							validateFunction: function(rule, value, data, callback) {
								let licenseNumberReg = /^[京津晋冀蒙辽吉黑沪苏浙皖闽赣鲁豫鄂湘粤桂琼渝川贵云藏陕甘青宁新][ABCDEFGHJKLMNPQRSTUVWXY][\dABCDEFGHJKLNMxPQRSTUVWXYZ]{5}$/
								if (!licenseNumberReg.test(value)) {
									callback('输入的车牌号格式不正确，请重新填写')
								}
								return true
							}
						}]
					}
				},
				state:true,
			}
		},
		onLoad() {
			console.log('进入登录页面')
		},
		methods: {
			...mapMutations(['setUserInfo']),
			 submit() {
			            this.$refs.form.validate().then(res=>{
			                console.log('表单数据信息：', res);
							this.login(res)
			            }).catch(err =>{
			                console.log('表单错误信息：', err);
			            })
			        },
			
			req() {
				uni.showLoading({
					title: '登录中'
				})
				console.log("demo")
				return new Promise((resolve) => {
					uni.request({
					url: this.baseUrl+'login/loginService',  
					data: {  
						licenseNumber: this.formData.licenseNumber,
						password: this.formData.password,
					},
					header: {  
						"Content-type": "application/json"  
					}, 
					method: "POST",  
					dataType:'json', 
					success: (res) => {  
						console.log("登录成功")
						this.state=res.data.flag
						uni.hideLoading()
						resolve(res.data);
					},
					fail: res => {
						console.log("登录失败,账号或密码错误")
						console.log(this.baseUrl+'login/loginService')
						uni.hideLoading()
						resolve(res)
					}
				})
				})
			},
			
			
			login(e) {
				this.req().then(res => {
					console.log(this.state)
					console.log("准备跳转")
					if(this.state){
						let userInfo = {
						    ...res,
						    token:true,//token用于判断是否登录
						}
						this.setUserInfo(userInfo)
						uni.switchTab({
							url: '/pages/hire/hire'
						});
					}
					

				})
			},




		}
	}
</script>



<style>
	.content {
		width: 100vw;
		height: 100vh;
	}

	.avatorWrapper {
		margin-top: 16px;
		height: 30vh;
		width: 100vw;
		display: flex;
		justify-content: center;
		align-items: flex-end;
	}

	.avator {
		width: 300upx;
		height: 300upx;
		overflow: hidden;
	}

	.avator .img {
		width: 100%
	}

	.form {
		padding: 0 100upx;
		margin-top: 40px;
	}

	.input {
		flex: 1;
		font-size: 14px;
		color: #666;
		border: 1px #e5e5e5 solid;
		border-radius: 5px;
		padding: 10px;
	}

	.loginBtn {
		width: 100%;
		height: 80upx;
		background: #a3a3a3;
		border-radius: 50upx;
		margin-top: 50px;
		display: flex;
		justify-content: center;
		align-items: center;

	}

	.loginBtn .btnValue {
		color: white;
	}

	.forgotBtn {
		text-align: center;
		color: #8d8d8d;
		font-size: 15px;
		margin-top:20px;
	}
	
	.erroeLogin{
		color: #DC143C;
		font-size: 15px;
	}
</style>

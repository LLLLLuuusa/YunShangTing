const code = [{
	formTitle: "基本信息",
	id: "469823830580379648",
	object: [{
		textName: "patientName",
		subject: "车位ID",
		controlType: "text",
		isMustfill: true,
		maxlength: 12
	}, {
		textName: "phoneNumber",
		subject: "手机号码",
		controlType: "number",
		isMustfill: true,
		checkRegular: "^1[3456789]\\d{9}$"
	}, {
		textName: "startDate",
		subject: "租用起始时间",
		controlType: "date"
	}, {
		textName: "endDate",
		subject: "租用结束时间",
		controlType: "date"
	}, {
		textName: "homeAddress",
		subject: "留言",
		controlType: "textarea",
		placeholder: "给出租者的留言"
	}]
}, {
	formTitle: "租用说明",
	id: "469823830580371092",
	object: [{
		controlType: "html",
		fontSize: "16px",
		fontColor: "#f55347",
		content: "租用期间,请您遵守租用停车位规则,按时离开车位,违规超时将额外进行计费，谢谢您的合作！"
	}]
}];

export default code;
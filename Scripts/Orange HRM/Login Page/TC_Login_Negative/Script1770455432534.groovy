List<HashMap<String, String>> datas =
CustomKeywords.'data.ExcelDataReader.readExcel'(
	'LoginDataOrangeHRM.xlsx',
	'Negative',
	true
)

CustomKeywords.'base.BaseTest.openApp'()
for (HashMap data : datas) {
    CustomKeywords.'login.LoginActions.login'(data.username, data.password)
    CustomKeywords.'login.LoginVerify.invalidCredential'()
}
CustomKeywords.'base.BaseTest.closeApp'()
List<HashMap<String, String>> datas =
CustomKeywords.'data.ExcelDataReader.readExcel'(
    'LoginDataOrangeHRM.xlsx',
    'Positive',
    true
)

HashMap<String, String> data = datas[0]

CustomKeywords.'base.BaseTest.openApp'()
CustomKeywords.'login.LoginActions.login'(data.username, data.password)
CustomKeywords.'login.LoginVerify.success'()
CustomKeywords.'base.BaseTest.closeApp'()
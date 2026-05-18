import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.webui.keyword.internal.WebUIAbstractKeyword

List<HashMap<String, String>> datas =
CustomKeywords.'data.ExcelDataReader.readExcel'(
	'LoginDataOrangeHRM.xlsx',
	'Blank',
	true
)

CustomKeywords.'base.BaseTest.openApp'()

for (HashMap data : datas) {
    CustomKeywords.'login.LoginActions.login'(data.username, data.password )
    CustomKeywords.'login.LoginVerify.requiredField'(data.blank)
	WebUI.refresh()
}

CustomKeywords.'base.BaseTest.closeApp'()
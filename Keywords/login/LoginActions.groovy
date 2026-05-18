package login

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable

class LoginActions {
	@Keyword
	def login(String username, String password) {
		WebUI.setText(findTestObject('Orange HRM/Login/input_username'), username)
		WebUI.setText(findTestObject('Orange HRM/Login/input_password'), password)
		WebUI.click(findTestObject('Orange HRM/Login/button_login'))
	}
}

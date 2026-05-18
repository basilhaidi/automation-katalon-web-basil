package base

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

import internal.GlobalVariable

public class BaseTest {
	@Keyword
	def openApp() {
		WebUI.openBrowser('')
		WebUI.navigateToUrl(GlobalVariable.baseUrl)
		WebUI.maximizeWindow()
	}

	@Keyword
	def closeApp() {
		WebUI.closeBrowser()
	}

	@Keyword
	def resetToLogin() {
		WebUI.navigateToUrl(GlobalVariable.baseUrl)
	}
}


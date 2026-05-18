package login

import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI


public class LoginVerify {
	@Keyword
	def success() {
		WebUI.verifyElementPresent(findTestObject('Orange HRM/Dashboard/text_dashboard'), 5)
	}

	@Keyword
	def invalidCredential() {
		WebUI.verifyElementText(findTestObject('Orange HRM/Login/text_error_invalid'),'Invalid credentials')
		WebUI.verifyElementVisible(findTestObject('Orange HRM/Login/icon_error_invalid'),
				FailureHandling.OPTIONAL
				)
	}

	@Keyword
    def requiredField(String blank) {
        // normalize dari Excel
        blank = blank == null ? "" : blank.trim().toLowerCase()

        Map<String, Integer> requiredMap = [
            'username': 1,
            'password': 1,
            'both'    : 2
        ]

        if (!requiredMap.containsKey(blank)) {
            KeywordUtil.markWarning("Unknown blank type: [" + blank + "]")
			return
        }

        int requiredCount = requiredMap.get(blank)

        for (int i = 1; i <= requiredCount; i++) {
            WebUI.verifyElementText(findTestObject('Orange HRM/Login/text_error_required',['index': i.toString()]),'Required')
        }
    }
}


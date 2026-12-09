package cura

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
import com.kms.katalon.core.util.KeywordUtil
import com.kms.katalon.core.checkpoint.Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.llm.keyword.LlmKeywords as LLM
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.testcase.TestCase
import com.kms.katalon.core.testdata.TestData
import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows

import internal.GlobalVariable

class LoginKeywords {
	@Keyword
	def openCura() {
		WebUI.openBrowser('')
		WebUI.navigateToUrl(GlobalVariable.baseUrl)
	}
	
	@Keyword
	def login(String username, String password) {
		WebUI.click(findTestObject('Page_CURA/lnk_MakeAppointment'))
		WebUI.setText(findTestObject('Page_Login/txt_Username'), username)
		WebUI.setText(findTestObject('Page_Login/txt_Password'), password)
		WebUI.click(findTestObject('Page_Login/btn_Login'))
	}
	
	@Keyword
	def loginTimed(String username, String password) {
		long start = System.currentTimeMillis()
		login(username, password)
		WebUI.waitForElementVisible(findTestObject('Page_Appointment/sel_Facility'), 10)
		long ms = System.currentTimeMillis() - start
		String url = WebUI.getUrl()
		WebUI.comment("Login took ${ms} ms, now on ${url}")
		return ms
	}
	
	@Keyword
	def investigateLogin(String username, String password) {
		long start = System.currentTimeMillis()
		login(username, password)
		long ms = System.currentTimeMillis() - start 
		Map result = [username: username, ms: ms, outcome: 'unknown']
		if (WebUI.waitForElementVisible(findTestObject('Page_Appointment/sel_Facility'), 3, FailureHandling.OPTIONAL)) {
			result.outcome = 'success'
		} else if (WebUI.waitForElementVisible(findTestObject('Page_Login/lbl_Error'), 3, FailureHandling.OPTIONAL)) {
			result.outcome = 'error'
			result.message = WebUI.getText(findTestObject('Page_Login/lbl_Error'))
		} else {
			KeywordUtil.markWarning("Login as '${username}' showed neither the form nor an error")
		}
		result.url = WebUI.getUrl()
		KeywordUtil.logInfo("Login as '${username}': ${result.outcome} in ${ms} ms")
		return result
	}
}
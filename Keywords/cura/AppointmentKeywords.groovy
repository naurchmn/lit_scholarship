package cura

import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject

import com.kms.katalon.core.annotation.Keyword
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

public class AppointmentKeywords {
	
	@Keyword
	def bookAppointment(String facility, String date, String comment, boolean readmission = false){
		WebUI.selectOptionByLabel(findTestObject('Page_Appointment/sel_Facility'), facility, false)
			if (readmission) {
				WebUI.check(findTestObject('Page_Appointment/chk_Readmission'))	
			}
			WebUI.setText(findTestObject('Page_Appointment/txt_Date'), date)
			WebUI.setText(findTestObject('Page_Appointment/txt_Comment'), comment)
			WebUI.click(findTestObject('Page_Appointment/btn_BookAppointment'))
	}

	@Keyword
	def verifyConfirmation(String facility, String comment) {
		WebUI.verifyElementText(findTestObject('Page_Appointment/lbl_AppointmentConfirmation'), 'Appointment Confirmation')
		WebUI.verifyElementText(findTestObject('Page_Confirmation/lbl_Facility'), facility, FailureHandling.CONTINUE_ON_FAILURE)
		WebUI.verifyElementText(findTestObject('Page_Confirmation/lbl_Comment'),comment, FailureHandling.CONTINUE_ON_FAILURE)
	}
}

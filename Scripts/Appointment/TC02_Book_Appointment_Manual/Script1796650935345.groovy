import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.llm.keyword.LlmKeywords as LLM
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys

CustomKeywords.'cura.LoginKeywords.openCura'()

try {
    not_run: CustomKeywords.'cura.LoginKeywords.login'('John Doe', 'ThisIsNotAPassword')

    WebUI.callTestCase(findTestCase('Common/Login'), [('username') : 'John Doe', ('password') : 'ThisIsNotAPassword'], FailureHandling.STOP_ON_FAILURE)

    WebUI.waitForElementVisible(findTestObject('Page_Appointment/sel_Facility'), 10)

    WebUI.selectOptionByLabel(findTestObject('Page_Appointment/sel_Facility'), 'Hongkong CURA Healthcare Center', false, 
        FailureHandling.CONTINUE_ON_FAILURE)

    WebUI.setText(findTestObject('Page_Appointment/txt_Date'), '10/12/2026')

    WebUI.setText(findTestObject('Page_Appointment/txt_Comment'), 'Booked by TC02')

    WebUI.click(findTestObject('Page_Appointment/btn_BookAppointment'))

    WebUI.verifyElementText(findTestObject('Page_Appointment/lbl_AppointmentConfirmation'), 'Appointment Confirmation')
}
finally { 
    WebUI.closeBrowser()
}


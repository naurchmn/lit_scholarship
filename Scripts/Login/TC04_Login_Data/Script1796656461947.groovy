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

String ERROR = 'Login failed! Please ensure the username and password are valid.'
def data = findTestData('LoginData')

for (int row = 1; row <= data.getRowNumbers(); row++) {
	String user = data.getValue('username', row)
	String expected = data.getValue('expected', row)
	WebUI.comment("Row ${row}: '${user}' should give ${expected}")
	WebUI.openBrowser('')
	try {
		WebUI.navigateToUrl(GlobalVariable.baseUrl)
		WebUI.callTestCase(findTestCase('Common/Login'),
		[('username') : user, ('password') : data.getValue('password', row)])
		
		if (expected == 'success') {
		
		WebUI.verifyMatch(WebUI.getUrl(), '.*#appointment.*', true, FailureHandling.CONTINUE_ON_FAILURE)
		} else {
		WebUI.verifyElementText(findTestObject('Page_Login/lbl_Error'), ERROR, FailureHandling.CONTINUE_ON_FAILURE)
		}
	} finally {
		WebUI.closeBrowser()
	}
}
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

long timeLogin(String user, String pass) {
	CustomKeywords.'cura.LoginKeywords.openCura'()
		try {
			def result = CustomKeywords.'cura.LoginKeywords.investigateLogin'(user, pass)
			CustomKeywords.'cura.EvidenceKeywords.captureEvidence'(user)
			return result.ms
		} finally {
			WebUI.closeBrowser()
		}
	}
long median(List times) { times.sort(false)[times.size().intdiv(2)] }
List valid = (1..5).collect { timeLogin('John Doe', 'ThisIsNotAPassword') }
List invalid = (1..5).collect { timeLogin('John Doe', 'WrongPass1') }
WebUI.comment("Valid: ${valid} ms, median ${median(valid)}")
WebUI.comment("Invalid: ${invalid} ms, median ${median(invalid)}")

['John Doe', "' OR 1=1 --"].each { payload ->
	CustomKeywords.'cura.LoginKeywords.openCura'()
	try {
		CustomKeywords.'cura.ProbeKeywords.probeLoginInput'(payload)
		CustomKeywords.'cura.EvidenceKeywords.captureEvidence'(payload.replaceAll('[^a-zA-Z0-9_-]', '_'))
	} finally {
		WebUI.closeBrowser()
	}
}
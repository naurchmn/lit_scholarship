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
import com.kms.katalon.core.configuration.RunConfiguration

import internal.GlobalVariable

public class EvidenceKeywords {
	@Keyword
	def captureEvidence(String label) {
		String name = label.replaceAll('[^A-Za-z0-9_-]', '_')
		String path = RunConfiguration.getProjectDir() +
		"/Evidence/${name}_${System.currentTimeMillis()}.png"
		
		WebUI.takeScreenshot(path)
		KeywordUtil.logInfo("Evidence: ${path}")
		return path
	}
	
	@Keyword
	def followUpQuestions(Map r, long usualMs = 2000) {
		List questions = []
		if (r.ms > usualMs) {
			questions << "Took ${r.ms} ms. Always, or only now?"
		}
		if (r.outcome == 'success' && r.username != 'John Doe') {
			questions << "Why could '${r.username}' log in?"
		}
		if (r.outcome == 'unknown') {
			questions << "Where did it end up? ${r.url}"
		}
		questions.each { KeywordUtil.logInfo("Question: ${it}") }
		return questions
	}
}

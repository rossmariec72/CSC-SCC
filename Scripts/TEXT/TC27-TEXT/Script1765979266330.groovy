import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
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

result1 = WebUI.verifyMatch('hello', 'hello', false)

printIn('Result1 is ' + result1)

result2 = WebUI.verifyNotMatch('hello', 'hi', false)

printIn('Result2 is ' + result2)

result3 = WebUI.concatenate(((['Welcome', 'Katalon Studio']) as String[]))

printIn('Result3 is ' + result3)

WebUI.openBrowser('https://blazedemo.com/login')

result4 = WebUI.verifyTextPresent('Login', false)

printIn('Result4 is ' + result4)

result5 = WebUI.verifyTextPresent('BlazeDemo', false)

printIn('Result5 is ' + result5)

result6 = WebUI.verifyTextNotPresent('Marie', false)

printIn('Result6 is ' + result6)

WebUI.setText(findTestObject('ELEMENT_KEYWORDS/OR_EMAIL'), 'Katalon@gmail.com')

WebUI.setEncryptedText(findTestObject('ELEMENT_KEYWORDS/OR_PWD'), 'u75HRFAbs9s=')

WebUI.setMaskedText(findTestObject('ELEMENT_KEYWORDS/OR_EMAIL'), 'Blabla@Blabla.com')

result7 = WebUI.getText(findTestObject('ELEMENT_KEYWORDS/OR_LOGIN'))

printIn('Result7 is ' + result7)

WebUI.closeBrowser()


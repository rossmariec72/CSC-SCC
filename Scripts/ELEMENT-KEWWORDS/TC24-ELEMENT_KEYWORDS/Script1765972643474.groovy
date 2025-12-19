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

WebUI.openBrowser('https://blazedemo.com/login')

WebUI.maximizeWindow()

idForEmail = WebUI.getAttribute(findTestObject('ELEMENT_KEYWORDS/OR_EMAIL'), 'id')

nameForEmail = WebUI.getAttribute(findTestObject('ELEMENT_KEYWORDS/OR_EMAIL'), 'name')

printIn('ID attribute value for email fiels is ' + idForEmail)

printIn('ID attribute value for email fiels is ' + nameForEmail)

idForLogin = WebUI.getAttribute(findTestObject('ELEMENT_KEYWORDS/OR_LOGIN'), 'id')

nameForLogin = WebUI.getAttribute(findTestObject('ELEMENT_KEYWORDS/OR_LOGIN'), 'name')

printIn('ID attribute value for Login fiels is ' + idForLogin)

printIn('Name attribute value for Login fiels is ' + nameForLogin)

emailFontSize = WebUI.getCSSValue(findTestObject('ELEMENT_KEYWORDS/OR_EMAIL'), 'font-size')

emailHeight = WebUI.getCSSValue(findTestObject('ELEMENT_KEYWORDS/OR_EMAIL'), 'height')

emailBackgroundColor = WebUI.getCSSValue(findTestObject('ELEMENT_KEYWORDS/OR_EMAIL'), 'background-color')

printIn('Email Font Size : ' + emailFontSize)

printIn('Email Height : ' + emailHeight)

printIn('Email Background Color : ' + emailBackgroundColor)

WebUI.closeBrowser()


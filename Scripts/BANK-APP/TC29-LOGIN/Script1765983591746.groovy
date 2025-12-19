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

WebUI.openBrowser('https://demo.testfire.net/login.jsp')

WebUI.maximizeWindow()

WebUI.setText(findTestObject('Page_Altoro Mutual/UN_TEXTBOX'), 'jsmith')

WebUI.setText(findTestObject('Page_Altoro Mutual/PWD-TEXTBOX'), 'demo1234')

WebUI.click(findTestObject('Page_Altoro Mutual/LOGIN_BUTTON'))

WebUI.waitForPageLoad(5)

WebUI.takeScreenshot('C:\\Users\\PC1\\Documents\\Katalon\\Log.jpg')

WebUI.click(findTestObject('Page_Altoro Mutual/LOGOUT_BUTTON'))

WebUI.takeScreenshot('C:\\Users\\PC1\\Documents\\Katalon\\Log2.jpg')

WebUI.closeBrowser()


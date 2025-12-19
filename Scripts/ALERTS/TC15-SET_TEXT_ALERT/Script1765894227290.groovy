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

WebUI.openBrowser('')

WebUI.navigateToMaskedUrl('https://testpages.herokuapp.com/pages/basics/alerts-javascript/')

WebUI.maximizeWindow()

WebUI.scrollToPosition(0, 500)

WebUI.click(findTestObject('ALERTS/OR_ALERT3'))

WebUI.verifyAlertPresent(2)

WebUI.setAlertText('Hello Marie-Christine')

WebUI.acceptAlert()

WebUI.takeScreenshot('C:\\Users\\PC1\\AppData\\Local\\Temp\\Katalon\\Test Cases\\ALERTS/ss1.jpg')

WebUI.verifyAlertNotPresent(2)

WebUI.delay(4)

WebUI.click(findTestObject('ALERTS/OR_ALERT3'))

WebUI.verifyAlertNotPresent(2)

WebUI.setAlertText('Katalon Studio')

WebUI.dismissAlert()

WebUI.takeScreenshot('C:\\Users\\PC1\\AppData\\Local\\Temp\\Katalon\\Test Cases\\ALERTS/ss2.jpg')

WebUI.verifyAlertNotPresent(2)

WebUI.closeBrowser()


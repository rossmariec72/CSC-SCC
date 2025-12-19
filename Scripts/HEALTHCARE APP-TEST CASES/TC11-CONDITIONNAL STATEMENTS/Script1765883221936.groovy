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

WebUI.deleteAllCookies()

WebUI.navigateToUrl('https://katalon-demo-cura.herokuapp.com/profile.php#login')

WebUI.maximizeWindow()

WebUI.setText(findTestObject('Cura-Application/OR_Un_TextBox'), 'John Doe')

WebUI.setEncryptedText(findTestObject('Cura-Application/OR-Pwd_TextBox'), 'g3/DOGG74jC3Flrr3yH+3D/yKbOqqUNM')

WebUI.click(findTestObject('Cura-Application/OR_Login_Button'))

WebUI.selectOptionByIndex(findTestObject('Cura-Application/OR_Facility_DropDown'), 2)

checkboxStatus = WebUI.verifyElementNotChecked(findTestObject('Cura-Application/OR_CheckBox'), 4)

if (checkboxStatus == true) {
    printIn('The checkbox is not selected')

    WebUI.click(findTestObject('Cura-Application/OR_None-CheckBox'))

    WebUI.takeScreenshot("C:\Users\PC1\AppData\Local\Temp\Katalon\Test Cases\Login Test-Case\TC04-E2E-SCREENSHOTS\20251215_222843")

    WebUI.check(findTestObject('Cura-Application/OR_CheckBox'))

    WebUI.delay(3)
	
	printIn('The checkbox is now selected')
} else {
    printIn('The checkbox is selected')
	WebUI.click(findTestObject('Cura-Application/OR_None-CheckBox'))
	WebUI.uncheck(findTestObject('Cura-Application/OR_CheckBox

WebUI.setText(findTestObject('Cura-Application/OR_VisitDate'), '30/12/2025')

WebUI.click(findTestObject('Cura-Application/OR_Comment'))

WebUI.setText(findTestObject('Cura-Application/OR_Comment'), 'Fever checkup')

WebUI.delay(5)

WebUI.click(findTestObject('Cura-Application/OR_BookAppointment'))

WebUI.click(findTestObject('Cura-Application/OR_Menu'))

WebUI.click(findTestObject('Cura-Application/OR_LOGOUT'))

WebUI.closeBrowser()

WebUI.delay(3)


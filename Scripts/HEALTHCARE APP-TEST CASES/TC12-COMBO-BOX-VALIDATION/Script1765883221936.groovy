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

totalCount = WebUI.getNumberOfTotalOption(findTestObject('Cura-Application/OR_Facility_DropDown'))

isHongkongPresent = WebUI.verifyOptionPresentByValue(findTestObject('Cura-Application/OR_Facility_DropDown'), 'Hongkong CURA Healthcare Center', false, 3)
isTokyoPresent = WebUI.verifyOptionPresentByValue(findTestObject('Cura-Application/OR_Facility_DropDown'), 'Tokyo CURA Healthcare Center', false, 3)
isSeoulPresent = WebUI.verifyOptionPresentByValue(findTestObject('Cura-Application/OR_Facility_DropDown'), 'Seoul CURA Healthcare Center', false, 3)

if (isHongkongPresent) {
	printIn("Hongkong is present in the drop-down")
}
if (isTokyoPresent) {
	printIn("Tokyo is present in the drop-down")
}
if (isSeoulPresent) {
	printIn("Seoul is present in the drop-down")
}
else {
	printIn("Hongkong, Tokyo, Seoul are not present in the drop-down")
}

if (totalCount == 3) {
	printIn("The facility drop down has "+ totalCount +" elements")
	
	WebUI.selectOptionByIndex(findTestObject('Cura-Application/OR_Facility_DropDown'), 1)
	
	WebUI.check(findTestObject('Cura-Application/OR_CheckBox'))
	
	WebUI.click(findTestObject('Cura-Application/OR_VisitDate'), '30/12/2025')
	
	WebUI.click(findTestObject('Cura-Application/OR_Comment'))
	
	WebUI.setText(findTestObject('Cura-Application/OR_Comment') + 'Cough & Cold')
	
	WebUI.delay(5)
	
	WebUI.click(findTestObject('Cura-Application/OR_BookAppointment'))
	
}

if (isHongkongPresent) {
	printIn(('The facility drop down has ' + totalCount) + 'elements')
}
if (isTokyoPresent) {
	printIn(('The facility drop down has ' + totalCount) + 'elements')
}
if (isSeoulPresent) {
	printIn(('The facility drop down has ' + totalCount) + 'elements')
}
else {
	printIn("Hongkong, Tokyo, Seoul are not present in the drop-down")
	
	WebUI.closeBrowser()

}

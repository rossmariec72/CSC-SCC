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

WebUI.selectOptionByValue(findTestObject('Cura-Application/OR_Facility_DropDown'), 'Hongkong CURA Healthcare Center', false)

WebUI.check(findTestObject('Cura-Application/OR_CheckBox'))

WebUI.click(findTestObject('Cura-Application/OR_Medicaide_RadioButton'))

WebUI.setText(findTestObject('Cura-Application/OR_VisitDate'), '30/12/2025')

WebUI.click(findTestObject('Cura-Application/OR_Comment'))

WebUI.setText(findTestObject('Cura-Application/OR_Comment'), 'Fever checkup')

Mobile.delay(5)

WebUI.click(findTestObject('Cura-Application/OR_BookAppointment'))

Mobile.delay(5)

WebUI.verifyTextPresent('Appointment Confirmation', false)


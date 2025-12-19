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

WebUI.openBrowser('https://katalon-demo-cura.herokuapp.com/profile.php')

WebUI.deleteAllCookies()

WebUI.maximizeWindow()

WebUI.setText(findTestObject('Cura-Application/OR_Un_TextBox'), 'John Doe')

WebUI.setText(findTestObject('Cura-Application/OR-Pwd_TextBox'), 'ThisIsNotAPassword')

WebUI.setViewPortSize(500, 500)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR_Un_TextBox'), 2)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR-Pwd_TextBox'), 2)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR_Login_Button'), 2)

WebUI.setViewPortSize(500, 400)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR_Un_TextBox'), 2)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR-Pwd_TextBox'), 2)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR_Login_Button'), 2)

WebUI.setViewPortSize(600, 350)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR_Un_TextBox'), 2)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR-Pwd_TextBox'), 2)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR_Login_Button'), 2)

WebUI.setViewPortSize(1000, 500)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR_Un_TextBox'), 2)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR-Pwd_TextBox'), 2)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR_Login_Button'), 2)

WebUI.setViewPortSize(300, 500)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR_Un_TextBox'), 2)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR-Pwd_TextBox'), 2)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR_Login_Button'), 2)

WebUI.setViewPortSize(1000, 500)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR_Un_TextBox'), 2)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR-Pwd_TextBox'), 2)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR_Login_Button'), 2)

WebUI.setViewPortSize(100, 300)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR_Un_TextBox'), 2)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR-Pwd_TextBox'), 2)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR_Login_Button'), 2)

WebUI.setViewPortSize(1200, 500)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR_Un_TextBox'), 2)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR-Pwd_TextBox'), 2)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR_Login_Button'), 2)

WebUI.setViewPortSize(200, 500)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR_Un_TextBox'), 2)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR-Pwd_TextBox'), 2)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR_Login_Button'), 2)

WebUI.setViewPortSize(1200, 500)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR_Un_TextBox'), 2)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR-Pwd_TextBox'), 2)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR_Login_Button'), 2)

WebUI.setViewPortSize(1000, 450)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR_Un_TextBox'), 2)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR-Pwd_TextBox'), 2)

WebUI.verifyElementVisibleInViewport(findTestObject('Cura-Application/OR_Login_Button'), 2)

WebUI.setViewPortSize(600, 400)

WebUI.closeBrowser()


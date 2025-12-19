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

WebUI.maximizeWindow()

unHeight = WebUI.getElementHeight(findTestObject('Cura-Application/OR_Un_TextBox'))

unWidth = WebUI.getElementWidth(findTestObject('Cura-Application/OR_Un_TextBox'))

pwdHeight = WebUI.getElementHeight(findTestObject('Cura-Application/OR-Pwd_TextBox'))

pwdWidth = WebUI.getElementWidth(findTestObject('Cura-Application/OR-Pwd_TextBox'))

loginHeight = WebUI.getElementHeight(findTestObject('Cura-Application/OR_Login_Button'))

loginWidth = WebUI.getElementWidth(findTestObject('Cura-Application/OR_Login_Button'))

printIn('Username Height >> ' + unHeight)

printIn('Username Width >> ' + unWidth)

printIn('Password Height >> ' + pwdHeight)

printIn('Password Width >> ' + pwdWidth)

printIn('Login Height >> ' + loginHeight)

printIn('Login Width >> ' + loginWidth)

idLogin = WebUI.getAttribute(findTestObject('Cura-Application/OR_Login_Button'), 'id')

printIn('Login ID attribute is  ' + idLogin)

nameUN = WebUI.getAttribute(findTestObject('Cura-Application/OR_Un_TextBox'), 'name')

printIn('Username Name attribute is  ' + nameUN)

WebUI.closeBrowser()


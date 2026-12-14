import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')
WebUI.navigateToUrl('https://matematikafst.unja.ac.id/index.php/tenaga-pendidik-dosen/')
WebUI.waitForPageLoad(30)

WebUI.verifyTextPresent('SYAMSYIDA ROZI', false)
WebUI.verifyTextPresent('SARMADA', false)
WebUI.takeScreenshot('TC-DOSEN-01.png')
WebUI.closeBrowser()

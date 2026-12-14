import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')
WebUI.navigateToUrl('https://matematikafst.unja.ac.id/')
WebUI.waitForPageLoad(30)

WebUI.verifyTextPresent('Kenapa Harus Kuliah di Matematika', false)
WebUI.verifyTextPresent('Akreditasi Baik', false)
WebUI.takeScreenshot('TC-HOME-01.png')
WebUI.closeBrowser()

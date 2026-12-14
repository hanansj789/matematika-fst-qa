import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')
WebUI.navigateToUrl('https://matematikafst.unja.ac.id/halaman-tidak-ada-xyz/')
WebUI.waitForPageLoad(30)

WebUI.verifyTextPresent('Oops! That page can', false)
WebUI.verifyTextPresent('Maybe try one of the links below', false)
WebUI.takeScreenshot('TC-ERROR-01.png')
WebUI.closeBrowser()

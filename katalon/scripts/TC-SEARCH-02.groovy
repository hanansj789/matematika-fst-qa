import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')
WebUI.navigateToUrl('https://matematikafst.unja.ac.id/?s=zzzzqqqq')
WebUI.waitForPageLoad(30)

WebUI.verifyTextPresent('Nothing Found', false)
WebUI.takeScreenshot('TC-SEARCH-02.png')
WebUI.closeBrowser()

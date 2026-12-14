import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')
WebUI.navigateToUrl('https://matematikafst.unja.ac.id/?s=matematika')
WebUI.waitForPageLoad(30)

WebUI.verifyTextPresent('Search Results for: matematika', false)
WebUI.verifyTextPresent('Matematika Terapan', false)
WebUI.takeScreenshot('TC-SEARCH-01.png')
WebUI.closeBrowser()

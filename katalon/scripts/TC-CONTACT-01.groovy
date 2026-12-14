import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')
WebUI.navigateToUrl('https://matematikafst.unja.ac.id/index.php/form-kontak/')
WebUI.waitForPageLoad(30)

TestObject submit = new TestObject()
submit.addProperty('css', ConditionType.EQUALS, '#wpforms-submit-6055')
WebUI.waitForElementVisible(submit, 15)
WebUI.click(submit)
WebUI.delay(1)

def err = WebUI.executeJavaScript("return document.querySelectorAll('.wpforms-error').length", null)
assert (err as int) >= 3

WebUI.takeScreenshot('TC-CONTACT-01.png')
WebUI.closeBrowser()

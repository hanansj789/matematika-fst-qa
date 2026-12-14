import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')
WebUI.navigateToUrl('https://matematikafst.unja.ac.id/')
WebUI.waitForPageLoad(30)

TestObject profil = new TestObject()
profil.addProperty('xpath', ConditionType.EQUALS, "//a[normalize-space()='PROFIL']")
WebUI.waitForElementVisible(profil, 15)
WebUI.mouseOver(profil)
WebUI.delay(1)

TestObject sejarah = new TestObject()
sejarah.addProperty('xpath', ConditionType.EQUALS, "//a[normalize-space()='Sejarah']")
WebUI.waitForElementVisible(sejarah, 10)
WebUI.click(sejarah)
WebUI.waitForPageLoad(30)

assert WebUI.getUrl().contains('/sejarah/')
WebUI.takeScreenshot('TC-NAV-01.png')
WebUI.closeBrowser()

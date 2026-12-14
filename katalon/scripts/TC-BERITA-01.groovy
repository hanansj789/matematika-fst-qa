import com.kms.katalon.core.testobject.TestObject
import com.kms.katalon.core.testobject.ConditionType
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')
WebUI.navigateToUrl('https://matematikafst.unja.ac.id/index.php/akreditasi-sertifikasi-2/')
WebUI.waitForPageLoad(30)

WebUI.verifyTextPresent('Berita Prodi', false)
def jumlah = WebUI.executeJavaScript("return Array.from(document.querySelectorAll('a')).filter(a => a.innerText.includes('Baca Selengkapnya')).length", null)
assert (jumlah as int) >= 10

WebUI.takeScreenshot('TC-BERITA-01.png')
WebUI.closeBrowser()

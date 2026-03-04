package aces.webctrl.globalmodify;
import com.controlj.green.addonsupport.*;
import com.controlj.green.addonsupport.access.*;
import com.controlj.green.addonsupport.web.menus.*;
public class SystemMenuEditor implements SystemMenuProvider {
  private volatile static String JS = null;
  private static String getJS(){
    if (JS==null){
      final String name = AddOnInfo.getAddOnInfo().getName();
      try{
        JS = Utility.loadResourceAsString("aces/webctrl/globalmodify/popup.js").replace("__NAME__", name);
      }catch(Throwable t){
        JS = "alert('Failed to load.');";
      }
    }
    return JS;
  }
  
  @Override public void updateMenu(Operator op, Menu menu){
    final String JS = getJS();
    menu.addMenuEntry(MenuEntryFactory
      .newEntry("aces.webctrl.globalmodify")
      .display("Adv. Global Modify")
      .action(new Action(){
        @Override public String getJavaScript(){
          return JS;
        }
      })
      .create()
    );
  }
}
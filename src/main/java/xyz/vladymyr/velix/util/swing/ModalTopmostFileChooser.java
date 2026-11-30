package xyz.vladymyr.velix.util.swing;

import java.awt.Component;
import java.awt.HeadlessException;
import java.io.File;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import me.remix.ui.menu.altmanager.AltListPanel;

public class ModalTopmostFileChooser extends JFileChooser {
   final AltListPanel owner;

   @Override
   protected JDialog createDialog(Component component) throws HeadlessException {
      JDialog var2 = super.createDialog(component);
      var2.setModal(true);
      var2.setAlwaysOnTop(true);
      return var2;
   }

   public ModalTopmostFileChooser(AltListPanel bD, File file) {
      super(file);
      this.owner = bD;
   }
}

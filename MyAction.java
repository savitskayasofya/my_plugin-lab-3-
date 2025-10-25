import com.intellij.openapi.actionSystem.AnAction;
import com.intellij.openapi.actionSystem.AnActionEvent;
import com.intellij.openapi.ui.Messages;
import org.jetbrains.annotations.NotNull;

public class MyAction extends AnAction {
    @Override
    public void actionPerformed(@NotNull AnActionEvent e) {
        String info = "Плагин работает!\n" +
                "ФИО: Савитская Софья Алексеевна\n" +
                "Группа: М3111";
        Messages.showInfoMessage(info, "Мой плагин");
    }
}
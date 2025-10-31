import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;

public class Controller implements EventHandler<ActionEvent> {
  private final Model model;

  public Controller(Viewer viewer) {
    this.model = new Model(viewer);
  }

  @Override
  public void handle(ActionEvent event) {
    Object source = event.getSource();
    if (source instanceof Button) {
      Button button = (Button) source;
      model.doAction(button.getText());
    }
  }
}

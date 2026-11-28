package view;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
public final class HistoryView extends VBox {
 public final TextArea history = new TextArea();
 public HistoryView() {
  super(10); setPadding(new Insets(18)); history.setEditable(false);
  history.setStyle("-fx-font-family: monospace;"); history.setId("history");
  getChildren().addAll(new Label("Recorded sales and inventory movements"),
   new Label("Prototype data lasts for this application session only."),history);
  VBox.setVgrow(history,Priority.ALWAYS);
 }
}

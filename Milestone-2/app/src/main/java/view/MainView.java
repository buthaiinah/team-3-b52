package view;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
/** Composes the three screens; does not create services or handle workflow events. */
public final class MainView extends BorderPane {
 public final InventoryView inventory = new InventoryView();
 public final SaleView sale = new SaleView();
 public final HistoryView history = new HistoryView();
 public final TabPane tabs = new TabPane();
 public final Label message = new Label("Ready. Sample inventory is loaded.");
 public MainView() {
  Label title = new Label("PearlMart");
  title.setStyle("-fx-font-size: 30; -fx-font-weight: bold; -fx-text-fill: #153d4a;");
  Label subtitle = new Label("Inventory and sales  |  Milestone 2 prototype | Authorized role per workflow");
  VBox header = new VBox(3,title,subtitle); header.setPadding(new Insets(20));
  tabs.getTabs().addAll(tab("Inventory & Add Goods",inventory),tab("Process Sale",sale),tab("Transaction history",history));
  tabs.setId("tabs"); message.setId("message"); message.setWrapText(true);
  message.setPadding(new Insets(14)); message.setMinHeight(52);
  setCenter(tabs); setTop(header); setBottom(message);
  setStyle("-fx-font-family: 'Arial'; -fx-font-size: 13; -fx-background-color: #f4f7f8;");
 }
 private Tab tab(String text, Node content) { Tab tab = new Tab(text,content); tab.setClosable(false); return tab; }
 public void showSuccess(String text) { message.setText(text); message.setStyle("-fx-text-fill:#126044;"); }
 public void showError(String text) { message.setText("Not completed: "+text); message.setStyle("-fx-text-fill:#ad2635;"); }
}

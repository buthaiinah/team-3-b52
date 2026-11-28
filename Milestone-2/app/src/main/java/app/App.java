package app;
import controller.MainController;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import model.*;
import view.MainView;
/** Application startup only: one shared model, one root view and its controllers. */
public final class App extends Application {
 @Override public void start(Stage stage) {
  InMemoryStore store=new InMemoryStore();
  InventoryService inventory=new InventoryService(store);
  SalesService sales;
  try { sales=new SalesService(store,PricingConfig.load()); }
  catch(Exception ex) {
   new Alert(Alert.AlertType.ERROR,"Pricing configuration invalid: "+ex.getMessage()).showAndWait();
   Platform.exit(); return;
  }
  SampleData.load(inventory);
  MainView view=new MainView();
  new MainController(store,inventory,sales,view);
  Scene scene=new Scene(view,1120,900);
  scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
  stage.setTitle("PearlMart Inventory Management"); stage.setScene(scene);
  stage.setMinWidth(1000); stage.setMinHeight(720); stage.show();
 }
}

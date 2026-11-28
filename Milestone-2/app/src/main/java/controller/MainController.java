package controller;
import model.*;
import view.MainView;
/** Wires child controllers to the same model and refreshes every screen after an action. */
public final class MainController {
 private final MainView view;
 private final InventoryController inventoryController;
 private final SaleController saleController;
 private final HistoryController historyController;
 public MainController(InMemoryStore store, InventoryService inventory, SalesService sales, MainView view) {
  this.view=view;
  inventoryController=new InventoryController(inventory,view.inventory,this::execute);
  saleController=new SaleController(sales,view.sale,this::execute);
  historyController=new HistoryController(store,view.history);
  view.tabs.getSelectionModel().selectedItemProperty().addListener((o,oldTab,newTab) -> refresh());
  refresh();
 }
 private void execute(Runnable operation, String successMessage) {
  try { operation.run(); view.showSuccess(successMessage); }
  catch(Exception ex) { view.showError(ex.getMessage()==null ? ex.getClass().getSimpleName() : ex.getMessage()); }
  refresh();
 }
 public void refresh() { inventoryController.refresh(); saleController.refresh(); historyController.refresh(); }
 public SaleController getSaleController() { return saleController; }
}

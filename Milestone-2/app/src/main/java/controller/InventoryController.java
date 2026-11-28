package controller;
import java.math.BigDecimal;
import java.util.Locale;
import javafx.collections.FXCollections;
import model.*;
import view.InventoryView;
/** Converts inventory UI input into model operations. */
public final class InventoryController {
 private final InventoryService inventory;
 private final InventoryView view;
 InventoryController(InventoryService inventory, InventoryView view, ActionHandler actions) {
  this.inventory=inventory; this.view=view;
  view.search.textProperty().addListener((o,oldValue,newValue) -> refresh());
  view.create.setOnAction(e -> actions.run(() -> inventory.addNew(new Item(
   view.id.getText(),view.barcode.getText(),view.name.getText(),new BigDecimal(view.price.getText().trim()),
   InputParser.quantity(view.quantity.getText()),view.manufacturer.getText(),view.origin.getText(),
   view.expiry.getValue(),view.comments.getText())),"New item registered; stock movement recorded."));
  view.add.setOnAction(e -> actions.run(() -> inventory.addExisting(view.existing.getText(),
   InputParser.quantity(view.extra.getText())),"Stock addition saved; quantity and movement updated together."));
  view.find.setOnAction(e -> actions.run(() -> view.search.setText(inventory.find(view.existing.getText()).id()),
   "Item found in shared inventory."));
 }
 public void refresh() {
  String query=view.search.getText().trim().toLowerCase(Locale.ROOT);
  view.stock.setItems(FXCollections.observableArrayList(inventory.list().stream()
   .filter(i -> (i.id()+" "+i.barcode()+" "+i.name()).toLowerCase(Locale.ROOT).contains(query)).toList()));
 }
}

package view;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
import model.SaleLine;
import static view.ViewSupport.*;
/** Sale controls and layout only; SaleController owns sale state and events. */
public final class SaleView extends VBox {
 public final TextField item = field("saleItem", "Item ID or barcode");
 public final TextField quantity = field("saleQty", "Quantity");
 public final TableView<SaleLine> cart = new TableView<>();
 public final Label totals = new Label("Add an item to calculate the amount payable.");
 public final Label status = new Label("No sale started");
 public final TextArea receipt = new TextArea();
 public final Button start = new Button("Start new sale");
 public final Button add = new Button("Add to sale");
 public final Button remove = new Button("Remove selected line");
 public final Button confirm = new Button("Confirm sale");
 public final Button cancel = new Button("Cancel pending sale");
 public SaleView() {
  super(10); setPadding(new Insets(18)); quantity.setText("1");
  start.setId("startSale"); add.setId("addLine"); remove.setId("removeLine");
  confirm.setId("confirmSale"); cancel.setId("cancelSale"); receipt.setId("receipt");
  column(cart,"Item ID",SaleLine::itemId,85); column(cart,"Product",SaleLine::name,300);
  column(cart,"Quantity",l -> Integer.toString(l.quantity()),90);
  column(cart,"Unit price",l -> l.unitPrice().toString(),100);
  column(cart,"Line total",l -> l.amount().toString(),120); cart.setPrefHeight(185);
  receipt.setEditable(false); receipt.setPrefRowCount(9); receipt.setStyle("-fx-font-family: monospace; -fx-font-size: 12;");
  totals.setStyle("-fx-font-size: 17; -fx-font-weight: bold;");
  getChildren().addAll(new HBox(16,start,status),new HBox(10,item,quantity,add,remove),cart,totals,
   new HBox(10,confirm,cancel),new Label("Completed sales receipt"),receipt);
  VBox.setVgrow(receipt,Priority.ALWAYS);
 }
 /** A presentation dialog; no model is changed here. */
 public boolean confirmCancellation() {
  Alert alert = new Alert(Alert.AlertType.CONFIRMATION,
   "Cancel this pending sale? Stock will remain unchanged.",ButtonType.YES,ButtonType.NO);
  alert.setHeaderText("Confirm cancellation");
  return alert.showAndWait().orElse(ButtonType.NO)==ButtonType.YES;
 }
}

package controller;
import javafx.collections.FXCollections;
import model.*;
import view.SaleView;
import static model.Domain.Status;
/** Owns the selected draft ID and delegates all business rules to SalesService. */
public final class SaleController {
 private final SalesService sales;
 private final SaleView view;
 private String currentSale;
 SaleController(SalesService sales, SaleView view, ActionHandler actions) {
  this.sales=sales; this.view=view;
  view.start.setOnAction(e -> actions.run(() -> {
   if(currentSale!=null && sales.get(currentSale).status()==Status.PENDING)
    throw new IllegalStateException("Confirm or cancel the current sale first.");
   currentSale=sales.start().id(); view.receipt.clear();
  },"Pending sale started. Stock is unchanged."));
  view.add.setOnAction(e -> actions.run(() -> sales.addLine(currentSale,view.item.getText(),
   InputParser.quantity(view.quantity.getText())),"Item added to the pending sale. Stock is unchanged."));
  view.remove.setOnAction(e -> actions.run(() -> {
   SaleLine selected=view.cart.getSelectionModel().getSelectedItem();
   if(selected==null) throw new IllegalArgumentException("Select a line first.");
   sales.removeLine(currentSale,selected.itemId());
  },"Line removed. Stock is unchanged."));
  view.confirm.setOnAction(e -> actions.run(() -> view.receipt.setText(sales.confirm(currentSale).text()),
   "Sale completed. Receipt generated and stock deducted exactly once."));
  view.cancel.setOnAction(e -> {
   if(view.confirmCancellation()) actions.run(() -> { sales.cancel(currentSale); view.receipt.clear(); },
    "Sale cancelled and recorded. Stock is unchanged.");
  });
 }
 public String getCurrentSaleId() { return currentSale; }
 public void refresh() {
  boolean pending=currentSale!=null && sales.get(currentSale).status()==Status.PENDING;
  view.add.setDisable(!pending); view.remove.setDisable(!pending);
  view.cancel.setDisable(!pending); view.confirm.setDisable(!pending);
  if(currentSale==null) return;
  Sale sale=sales.get(currentSale);
  view.status.setText("Status: "+sale.status()+" | "+sale.id().substring(0,8));
  view.cart.setItems(FXCollections.observableArrayList(sale.lines()));
  if(sale.lines().isEmpty() || sale.status()==Status.CANCELLED) {
   view.totals.setText("No payable amount"); view.confirm.setDisable(true);
  } else {
   try {
    Domain.Totals totals=pending ? sales.calculate(currentSale) : sale.totals();
    view.totals.setText("Subtotal "+totals.subtotal()+"   - Discount "+totals.discount()+
     "   + Tax "+totals.tax()+"   = Total "+totals.payable());
   } catch(Exception ex) { view.totals.setText("Calculation unavailable: "+ex.getMessage()); view.confirm.setDisable(true); }
  }
 }
}

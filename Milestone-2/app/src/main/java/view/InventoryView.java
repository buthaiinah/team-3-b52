package view;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;
import model.Item;
import static view.ViewSupport.*;
/** Builds the inventory screen. Events are connected by InventoryController. */
public final class InventoryView extends VBox {
 public final TableView<Item> stock = new TableView<>();
 public final TextField search = field("search", "Filter by ID, barcode or name");
 public final TextField id = field("itemId", "Item ID");
 public final TextField barcode = field("barcode", "Unique barcode");
 public final TextField name = field("itemName", "Name");
 public final TextField price = field("price", "e.g. 12.50");
 public final TextField quantity = field("newQty", "Positive quantity");
 public final TextField manufacturer = field("manufacturer", "Manufacturer");
 public final TextField origin = field("origin", "Origin");
 public final TextField comments = field("comments", "Optional comments");
 public final DatePicker expiry = new DatePicker();
 public final TextField existing = field("existingId", "Existing ID or barcode");
 public final TextField extra = field("existingQty", "Quantity to add");
 public final Button create = new Button("Register new item");
 public final Button add = new Button("Add to existing");
 public final Button find = new Button("Find item");
 public InventoryView() {
  super(10); setPadding(new Insets(18));
  column(stock,"Item ID",Item::id,85); column(stock,"Barcode",Item::barcode,100);
  column(stock,"Name",Item::name,260); column(stock,"Unit price",i -> i.price().toString(),95);
  column(stock,"In stock",i -> Integer.toString(i.quantity()),85); column(stock,"Origin",Item::origin,100);
  column(stock,"Expiry",i -> i.expiry()==null ? "None" : i.expiry().toString(),120);
  stock.setPrefHeight(245); expiry.setPromptText("Optional expiry"); expiry.setEditable(false);
  create.setId("createItem"); add.setId("addExisting"); find.setId("findItem");
  GridPane grid = new GridPane(); grid.setHgap(12); grid.setVgap(8);
  grid.addRow(0,new Label("Item ID"),id,new Label("Barcode"),barcode,new Label("Name"),name);
  grid.addRow(1,new Label("Selling price"),price,new Label("Quantity"),quantity,new Label("Manufacturer"),manufacturer);
  grid.addRow(2,new Label("Origin"),origin,new Label("Expiry"),expiry,new Label("Comments"),comments);
  getChildren().addAll(new Label("Shared inventory"),search,stock,new Label("Register a new product"),grid,create,
   new Separator(),new Label("Increase existing stock"),new HBox(10,existing,extra,find,add));
 }
}

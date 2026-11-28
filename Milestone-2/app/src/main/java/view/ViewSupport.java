package view;
import javafx.beans.property.SimpleStringProperty;
import javafx.scene.control.*;
import java.util.function.Function;
/** Reusable presentation helpers; contains no business operations. */
final class ViewSupport {
 private ViewSupport() {}
 static TextField field(String id, String prompt) {
  TextField field = new TextField(); field.setId(id); field.setPromptText(prompt); return field;
 }
 static <T> void column(TableView<T> table, String title, Function<T,String> text, double width) {
  TableColumn<T,String> column = new TableColumn<>(title);
  column.setCellValueFactory(cell -> new SimpleStringProperty(text.apply(cell.getValue())));
  column.setPrefWidth(width); table.getColumns().add(column);
 }
}

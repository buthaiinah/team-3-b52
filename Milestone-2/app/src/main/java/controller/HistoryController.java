package controller;
import java.util.Comparator;
import model.*;
import view.HistoryView;
public final class HistoryController {
 private final InMemoryStore store;
 private final HistoryView view;
 HistoryController(InMemoryStore store, HistoryView view) { this.store=store; this.view=view; }
 public void refresh() {
  InMemoryStore.State state=store.snapshot();
  StringBuilder text=new StringBuilder("SALES\n");
  state.sales().values().stream().sorted(Comparator.comparing(Sale::created))
   .forEach(s -> text.append(s.getSummary()).append('\n'));
  text.append("\nINVENTORY MOVEMENTS\n");
  for(StockMovement movement:state.movements()) text.append(movement.at()).append(" | ")
   .append(movement.itemId()).append(" | ").append(movement.delta()).append(" | ")
   .append(movement.reason()).append(" | ").append(movement.reference()).append('\n');
  text.append("\nACTIVITY RECORDS\n");
  for(ActivityRecord activity:state.activities()) text.append(activity.getSummary()).append('\n');
  view.history.setText(text.toString());
 }
}

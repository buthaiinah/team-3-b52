package model;
import java.util.List;
import static model.Domain.*;
/** Behavioral Strategy: SalesService delegates calculation through this interface. */
public interface PricingPolicy { Totals calculate(List<SaleLine> lines); }

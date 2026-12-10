package ma.eniad.app.service;

import jakarta.ejb.ApplicationException;

@ApplicationException(rollback = true)
public class StockInsuffisantException extends RegleMetierException {
    public StockInsuffisantException(String message) {
        super(message);
    }
}

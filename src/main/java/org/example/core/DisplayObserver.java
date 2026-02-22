package org.example.core;

import java.util.List;
import java.math.BigDecimal;

public interface DisplayObserver {

    void onDisplayUpdate(List<BigDecimal> top4, String modeLine, String message);
}

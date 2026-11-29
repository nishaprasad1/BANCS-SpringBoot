
package com.example.demo.model.dto;

import java.math.BigDecimal;

public record SecurityMovementResponse(

        int secMvmntId,

        String orderId,

        Integer custId,

        Integer instrumentId,

        String isin,

        String shrtName,

        BigDecimal quantity,

        String crDrFlag

) {
}

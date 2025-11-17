package com.fx.forex_order_management_service.exceptions;

public class KafkaPublishException extends OmsException {

    public KafkaPublishException(String message) {
        super("KAFKA_PUBLISH_FAILED", message);
    }
}

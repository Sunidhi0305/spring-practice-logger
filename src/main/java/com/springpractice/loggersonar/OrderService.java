package com.springpractice.loggersonar;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OrderService {

    private static final Logger logger =
            LoggerFactory.getLogger(OrderService.class);

    public boolean placeOrder(String product, int quantity, int stock) {

        logger.info("Order processing started");

        logger.debug("Product: {}, Quantity: {}, Stock: {}",
                product, quantity, stock);

        if (quantity <= 0) {
            logger.error("Order failed: Invalid quantity");
            return false;
        }

        if (quantity > stock) {
            logger.warn("Order cannot be placed: Insufficient stock");
            return false;
        }

        logger.info("Order placed successfully for {}", product);
        return true;
    }}
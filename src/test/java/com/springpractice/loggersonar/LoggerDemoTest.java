package com.springpractice.loggersonar;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class LoggerDemoTest {

    @Test
    void testLoggerDemo() {
        assertDoesNotThrow(() -> LoggerDemo.main(new String[]{}));
    }
}

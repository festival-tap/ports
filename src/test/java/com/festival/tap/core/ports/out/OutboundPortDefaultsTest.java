package com.festival.tap.core.ports.out;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class OutboundPortDefaultsTest {

    @Test
    void defaultMethodsProvideExpectedValues() {
        PricingPort pricingPort = new PricingPort() {};
        TimeProviderPort timeProviderPort = new TimeProviderPort() {};

        assertThat(pricingPort.getPricePerLiter()).isEqualTo(12.25);
        assertThat(timeProviderPort.now()).isNotNull();
    }
}

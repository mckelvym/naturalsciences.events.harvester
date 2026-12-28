package naturalsciences.events.config.impl;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Unit tests for ScraperConfigurationImpl.
 */
class ScraperConfigurationImplTest {

    private ScraperConfigurationImpl config;

    @BeforeEach
    void setUp() {
        config = new ScraperConfigurationImpl();
    }

    @Test
    void testGetBaseUrl() {
        assertThat(config.getBaseUrl())
                .startsWith("https://www.naturalsciences.org/events?")
                .contains("field_event_types_target_id%5B4%5D=4");
    }

    @Test
    void testGetPageLoadSelector() {
        assertThat(config.getPageLoadSelector())
                .isEqualTo("form#views-exposed-form-events-block-1");
    }

    @Test
    void testGetPageLoadTimeout() {
        assertThat(config.getPageLoadTimeout().toSecondsPart())
                .isEqualTo(10);
    }

    @Test
    void testGetRetentionDays() {
        assertThat(config.getRetentionDays())
                .isEqualTo(7);
    }

    @Test
    void testGetUserAgent() {
        assertThat(config.getUserAgent())
                .contains("Mozilla")
                .contains("Chrome");
    }

    @Test
    void testGetUrlForPage() {
        assertThat(config.getUrlForPage(1))
                .doesNotContain("&page=");
        assertThat(config.getUrlForPage(2))
                .endsWith("&page=1");
        assertThat(config.getUrlForPage(5))
                .endsWith("&page=4");
    }
}

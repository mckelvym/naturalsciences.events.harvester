package naturalsciences.events.scraper.impl;

import static org.assertj.core.api.Assertions.assertThat;

import org.jsoup.Jsoup;
import org.junit.jupiter.api.Test;

class PaginationParserTest {

    private final PaginationParser parser = new PaginationParser();

    @Test
    void hasNextPageWithLoadMoreLink() {
        final String html = "<div class='pager-show-more js-pager__items'>"
            + "<a href='?field_event_types_target_id%5B4%5D=4&amp;page=1'>Load More</a></div>";

        assertThat(parser.hasNextPage(Jsoup.parse(html))).isTrue();
    }

    @Test
    void hasNoNextPageWithoutPager() {
        assertThat(parser.hasNextPage(Jsoup.parse("<a href='?page=1'>elsewhere</a>"))).isFalse();
    }
}

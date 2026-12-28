package naturalsciences.events.parser.impl;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import naturalsciences.events.domain.EventItem;
import org.jsoup.Jsoup;
import org.junit.jupiter.api.Test;

class NewSiteEventParserTest {

    private static final String URL =
        "https://www.naturalsciences.org/calendar/event/science-cafe-1";

    @Test
    void parsesAnEventDetailPage() {
        final String html = "<body><header><img src='/header-logo.png'></header>"
            + "<main id='main-content'><h1 class='hero-title'> Science Caf\u00e9 </h1>"
            + "<div class='info-content-item'><span></span><span>Thursday, January 21, 2027</span>"
            + "</div><div class='info-content-item'><span>07:00pm - 08:00pm</span></div>"
            + "<div class='carousel-component--v6__slider'>"
            + "<img src='/sites/default/files/cafe.jpg'></div>"
            + "<div class='carousel-component--v6__text'><p>Grab a bite.</p></div></main></body>";

        final EventItem event = new EventParserImpl()
            .parseEvent(Jsoup.parse(html, URL), URL).orElseThrow();

        assertThat(event.title()).isEqualTo("Science Caf\u00e9");
        assertThat(event.eventDateStart()).isEqualTo(LocalDate.of(2027, 1, 21));
        assertThat(event.description()).isEqualTo("Grab a bite.");
        assertThat(event.imageUrl())
            .isEqualTo("https://www.naturalsciences.org/sites/default/files/cafe.jpg");
        assertThat(event.guid()).isEqualTo(URL);
    }
}

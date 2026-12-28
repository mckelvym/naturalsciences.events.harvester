package naturalsciences.events.scraper.impl;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.jsoup.Jsoup;
import org.junit.jupiter.api.Test;

class EventLinkDiscovererTest {

    private final EventLinkDiscoverer discoverer = new EventLinkDiscoverer();

    private static String card(final String title, final String href) {
        return "<div class='cards-component__card'><h3>" + title + "</h3>"
            + "<a href='/plan-your-visit-direction-parking'>Downtown Raleigh</a>"
            + "<a href='" + href + "'>Learn More</a></div>";
    }

    private List<String> discover(final String cards) {
        final String html = "<div class='cards-component__list'>" + cards + "</div>";
        return discoverer.discoverEventLinks(
            Jsoup.parse(html, "https://www.naturalsciences.org/events"));
    }

    @Test
    void keepsScienceCafesWithOrWithoutTheAccent() {
        final List<String> links = discover(card("Science Café", "/calendar/event/science-cafe-1")
            + card("Teen Science Cafe: Robots", "/calendar/event/teen-science-cafe-robots"));

        assertThat(links).containsExactly(
            "https://www.naturalsciences.org/calendar/event/science-cafe-1",
            "https://www.naturalsciences.org/calendar/event/teen-science-cafe-robots");
    }

    @Test
    void skipsOtherDiscussionsAndNonEventLinks() {
        assertThat(discover(card("Book Club", "/calendar/event/book-club")
            + card("Science Cafe archive", "/about"))).isEmpty();
    }

    @Test
    void ignoresCardsOutsideTheResultList() {
        final String html = card("Science Cafe", "/calendar/event/featured");

        assertThat(discoverer.discoverEventLinks(
            Jsoup.parse(html, "https://www.naturalsciences.org/events"))).isEmpty();
    }
}

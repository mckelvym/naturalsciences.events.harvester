package naturalsciences.events.scraper.impl;

import static naturalsciences.events.parser.impl.CssSelectors.EVENT_LISTING_CARD;
import static naturalsciences.events.parser.impl.CssSelectors.EVENT_LISTING_LINK;
import static naturalsciences.events.parser.impl.CssSelectors.EVENT_LISTING_TITLE;
import static naturalsciences.events.parser.impl.HtmlConstants.ABS_HREF_ATTR;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Discovers event links on Natural Sciences event listing pages.
 * Filters links to ensure they match expected event URL patterns.
 */
public final class EventLinkDiscoverer {

    private static final Pattern EVENT_URL_PATTERN =
        Pattern.compile("^https://(www\\.)?naturalsciences\\.org/calendar/event/[^/]+/?.*$");
    private static final Logger LOG =
        LoggerFactory.getLogger(EventLinkDiscoverer.class);

    /**
     * Discovers all event links on a page.
     *
     * @param doc JSoup document of the event listing page
     * @return list of event URLs
     */
    public List<String> discoverEventLinks(final Document doc) {
        final List<String> links = new ArrayList<>();

        for (final Element card : doc.select(EVENT_LISTING_CARD)) {
            if (!isScienceCafe(card)) {
                continue;
            }
            final Element link = card.selectFirst(EVENT_LISTING_LINK);
            final String href = link == null ? "" : link.attr(ABS_HREF_ATTR);
            if (isValidEventUrl(href) && !links.contains(href)) {
                links.add(href);
            }
        }

        LOG.info("Discovered {} event link(s)", links.size());
        return links;
    }

    private boolean isScienceCafe(final Element card) {
        final Element title = card.selectFirst(EVENT_LISTING_TITLE);
        if (title == null) {
            return false;
        }
        // The site writes both "Cafe" and "Café"
        final String plain = Normalizer.normalize(title.text(), Normalizer.Form.NFD)
            .replaceAll("\\p{M}", "");
        return plain.toLowerCase(Locale.ROOT).contains("science cafe");
    }

    private boolean isValidEventUrl(final String url) {
        if (url == null || url.isBlank()) {
            return false;
        }
        return EVENT_URL_PATTERN.matcher(url).matches();
    }
}

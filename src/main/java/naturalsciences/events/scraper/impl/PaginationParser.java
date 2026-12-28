package naturalsciences.events.scraper.impl;

import static naturalsciences.events.parser.impl.CssSelectors.PAGINATION_NEXT_LINK;

import org.jsoup.nodes.Document;

/**
 * Parses pagination information from Natural Sciences event listing pages.
 */
public final class PaginationParser {

    /**
     * Checks whether a listing page links to a further page.
     *
     * @param doc JSoup document of a listing page
     * @return true if there is a next page
     */
    public boolean hasNextPage(final Document doc) {
        return doc.selectFirst(PAGINATION_NEXT_LINK) != null;
    }
}

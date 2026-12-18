/*
 * Load Statistics
 * Loads account statistics for November 2026.
 *
 * Required access level: ViewReports
 */

import com.elasticemail.api.StatisticsApi;
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.ApiKeyAuth;
import com.elasticemail.model.StatisticsSummary;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;

public class loadStatistics {
    public static void main(String[] args) {
        String apiKey = System.getenv("ELASTICEMAIL_API_KEY");
        if (apiKey == null || apiKey.isEmpty()) {
            System.err.println("Set the ELASTICEMAIL_API_KEY environment variable to your Elastic Email API key.");
            System.exit(1);
        }

        ApiClient client = Configuration.getDefaultApiClient();
        client.setBasePath("https://api.elasticemail.com/v5");
        ApiKeyAuth apikey = (ApiKeyAuth) client.getAuthentication("apikey");
        apikey.setApiKey(apiKey);

        StatisticsApi statistics = new StatisticsApi(client);

        OffsetDateTime from = OffsetDateTime.of(2026, 11, 1, 0, 0, 0, 0, ZoneOffset.UTC);
        OffsetDateTime to = OffsetDateTime.of(2026, 11, 30, 0, 0, 0, 0, ZoneOffset.UTC); // optional, null counts up to now

        try {
            StatisticsSummary summary = statistics.statisticsGet(from, to, null).getData();
            System.out.println("Statistics from 2026-11-01 to 2026-11-30");
            System.out.println("Recipients: " + summary.getRecipients());
            System.out.println("Delivered: " + summary.getDelivered());
            System.out.println("Opened: " + summary.getOpened());
            System.out.println("Clicked: " + summary.getClicked());
            System.out.println("Bounced: " + summary.getBounced());
            System.out.println("Unsubscribed: " + summary.getUnsubscribed());
        } catch (ApiException e) {
            System.err.println("Elastic Email API error " + e.getCode() + ": " + e.getResponseBody());
            System.exit(1);
        }
    }
}

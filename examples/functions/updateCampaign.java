/*
 * Update Campaign
 * Updates an existing campaign by name. Status DRAFT keeps it unsent; ACTIVE sends it.
 *
 * Required access level: ModifyCampaigns
 */

import com.elasticemail.api.CampaignsApi;
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.ApiKeyAuth;
import com.elasticemail.model.CampaignContent;
import com.elasticemail.model.CampaignDetailsApi5Envelope;
import com.elasticemail.model.CampaignRecipients;
import com.elasticemail.model.CampaignStatus;
import com.elasticemail.model.CampaignToSave;

public class updateCampaign {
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

        CampaignsApi campaigns = new CampaignsApi(client);

        String name = "hello campaign";

        CampaignToSave campaign = new CampaignToSave()
            .name(name)
            .status(CampaignStatus.DRAFT)
            .addContentItem(new CampaignContent()
                .from("myemail@domain.com")
                .replyTo("myemail@domain.com")
                .subject("Hello again")
                .templateName("hello_template"))
            .recipients(new CampaignRecipients()
                .addListNamesItem("my list name"));

        try {
            CampaignDetailsApi5Envelope updated = campaigns.campaignsByCampaignnamePut(name, campaign, null);
            System.out.println(updated.getData());
        } catch (ApiException e) {
            System.err.println("Elastic Email API error " + e.getCode() + ": " + e.getResponseBody());
            System.exit(1);
        }
    }
}

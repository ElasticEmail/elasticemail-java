/*
 * Add List
 * Creates a new contact list and adds existing contacts to it.
 *
 * Required access level: ModifyContacts
 */

import com.elasticemail.api.ListsApi;
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.ApiKeyAuth;
import com.elasticemail.model.ListContactChangesApi5Envelope;
import com.elasticemail.model.ListToAdd;

public class addList {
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

        ListsApi lists = new ListsApi(client);

        ListToAdd list = new ListToAdd()
            .name("Best contacts")
            .allowUnsubscribe(true)
            .addEmailsItem("johnsmith@domain.com");

        try {
            ListContactChangesApi5Envelope created = lists.listsPost(list, null);
            System.out.println(created.getData());
        } catch (ApiException e) {
            System.err.println("Elastic Email API error " + e.getCode() + ": " + e.getResponseBody());
            System.exit(1);
        }
    }
}

/*
 * Load Template
 * Loads one template by name, including its body.
 *
 * Required access level: ViewTemplates
 */

import com.elasticemail.api.TemplatesApi;
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.ApiKeyAuth;
import com.elasticemail.model.TemplateDetailsApi5Envelope;

public class loadTemplate {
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

        TemplatesApi templates = new TemplatesApi(client);

        String name = "hello_template";

        try {
            TemplateDetailsApi5Envelope template = templates.templatesByTemplatenameGet(name, null);
            System.out.println(template.getData());
        } catch (ApiException e) {
            System.err.println("Elastic Email API error " + e.getCode() + ": " + e.getResponseBody());
            System.exit(1);
        }
    }
}

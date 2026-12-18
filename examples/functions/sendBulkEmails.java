/*
 * Send Bulk Emails
 * Sends one bulk email job with per-recipient merge fields, passing an Idempotency-Key.
 *
 * Required access level: SendHttp
 */

import com.elasticemail.api.EmailsApi;
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.ApiKeyAuth;
import com.elasticemail.model.BulkEmail;
import com.elasticemail.model.BulkEmailRecipient;
import com.elasticemail.model.EmailBodyPart;
import com.elasticemail.model.EmailBodyType;
import com.elasticemail.model.EmailContent;
import com.elasticemail.model.EmailMergeField;
import com.elasticemail.model.EmailSendResult;

import java.util.UUID;

public class sendBulkEmails {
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

        EmailsApi emails = new EmailsApi(client);

        BulkEmail message = new BulkEmail()
            .addRecipientsItem(new BulkEmailRecipient()
                .email("johnsmith@domain.com")
                .addFieldsItem(new EmailMergeField().name("name").value("John")))
            .content(new EmailContent()
                .from("myemail@domain.com")
                .replyTo("myemail@domain.com")
                .subject("Example email")
                .addBodyItem(new EmailBodyPart()
                    .contentType(EmailBodyType.HTML)
                    .content("<strong>Hi {name}!</strong>")
                    .charset("utf-8"))
                .addBodyItem(new EmailBodyPart()
                    .contentType(EmailBodyType.PLAIN_TEXT)
                    .content("Hi {name}!")
                    .charset("utf-8")));

        // One key per logical send. Reuse it only to retry this same send.
        String idempotencyKey = UUID.randomUUID().toString();

        try {
            EmailSendResult result = emails.emailsPost(message, idempotencyKey, null).getData();
            System.out.println("TransactionID: " + result.getTransactionId()
                + ", Idempotency-Key: " + idempotencyKey);
        } catch (ApiException e) {
            System.err.println("Elastic Email API error " + e.getCode() + ": " + e.getResponseBody());
            System.exit(1);
        }
    }
}

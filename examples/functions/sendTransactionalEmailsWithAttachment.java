/*
 * Send Transactional Emails with an Attachment
 * Sends a transactional email with a file attached, passing an Idempotency-Key.
 * Pass the file path as the first argument (default: invoice.pdf in the current directory).
 *
 * Required access level: SendHttp
 */

import com.elasticemail.api.EmailsApi;
import com.elasticemail.client.ApiClient;
import com.elasticemail.client.ApiException;
import com.elasticemail.client.Configuration;
import com.elasticemail.client.auth.ApiKeyAuth;
import com.elasticemail.model.EmailBodyPart;
import com.elasticemail.model.EmailBodyType;
import com.elasticemail.model.EmailContent;
import com.elasticemail.model.EmailSendResult;
import com.elasticemail.model.TransactionalEmail;
import com.elasticemail.model.TransactionalEmailRecipients;

import java.io.File;
import java.util.Collections;
import java.util.UUID;

public class sendTransactionalEmailsWithAttachment {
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

        File attachment = new File(args.length > 0 ? args[0] : "invoice.pdf");
        if (!attachment.isFile()) {
            System.err.println("Attachment file not found: " + attachment.getAbsolutePath());
            System.exit(1);
        }

        EmailsApi emails = new EmailsApi(client);

        TransactionalEmail message = new TransactionalEmail()
            .recipients(new TransactionalEmailRecipients()
                .addToItem("johnsmith@domain.com"))
            .content(new EmailContent()
                .from("myemail@domain.com")
                .replyTo("myemail@domain.com")
                .subject("Example transactional email with attachment")
                .addBodyItem(new EmailBodyPart()
                    .contentType(EmailBodyType.HTML)
                    .content("<strong>Your invoice is attached.</strong>")
                    .charset("utf-8"))
                .addBodyItem(new EmailBodyPart()
                    .contentType(EmailBodyType.PLAIN_TEXT)
                    .content("Your invoice is attached.")
                    .charset("utf-8")));

        // One key per logical send. Reuse it only to retry this same send.
        String idempotencyKey = UUID.randomUUID().toString();

        try {
            EmailSendResult result = emails.emailsTransactionalWithAttachmentsPost(
                message, Collections.singletonList(attachment), idempotencyKey, null).getData();
            System.out.println("TransactionID: " + result.getTransactionId()
                + ", MessageID: " + result.getMessageId()
                + ", Idempotency-Key: " + idempotencyKey);
        } catch (ApiException e) {
            System.err.println("Elastic Email API error " + e.getCode() + ": " + e.getResponseBody());
            System.exit(1);
        }
    }
}

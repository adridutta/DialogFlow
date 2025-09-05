package ai_response;

import com.google.cloud.dialogflow.v2.*;
import com.google.protobuf.Struct;
import com.google.protobuf.Value;

import java.util.UUID;

public class App {
    public String getGreeting() {
        return "Hello World!";
    }

    public static void main(String[] args) {

        System.setProperty("GOOGLE_APPLICATION_CREDENTIALS", "C:\\Users\\dutta\\OneDrive\\Documents\\AI_Response\\academic-aloe-471201-v2-afdce7f657e4.json");

        System.out.println(new App().getGreeting());

        String projectId = "academic-aloe-471201-v2";
        String sessionId = UUID.randomUUID().toString();
        String languageCode = "en-US";
        String queryText = "Hello, what color is the sun?";

        try (SessionsClient sessionsClient = SessionsClient.create()) {
            SessionName session = SessionName.of(projectId, sessionId);
            TextInput.Builder textInput = TextInput.newBuilder().setText(queryText).setLanguageCode(languageCode);
            QueryInput queryInput = QueryInput.newBuilder().setText(textInput).build();
            DetectIntentRequest request = DetectIntentRequest.newBuilder()
                .setSession(session.toString())
                .setQueryInput(queryInput)
                .build();

            DetectIntentResponse response = sessionsClient.detectIntent(request);
            QueryResult queryResult = response.getQueryResult();
            System.out.println("Query Text: " + queryResult.getQueryText());
            System.out.println("Detected Intent: " + queryResult.getIntent().getDisplayName());
            System.out.println("Confidence: " + queryResult.getIntentDetectionConfidence());
            System.out.println("Fulfillment Text: " + queryResult.getFulfillmentText());
            sessionsClient.close();

        }catch(Exception exception) {
            System.out.println(exception);
        }

    }
}

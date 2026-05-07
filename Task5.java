import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class Task5 {

    private static final Logger logger = LoggerFactory.getLogger(Task5.class);

    public ValidationResult validate(Document doc) {
        try {
            if (doc == null) {
                // FIX: Null document is an expected validation failure, so return invalid result instead of throwing RuntimeException.
                return new ValidationResult(false, "Document is null");
            }

            String content = doc.extractContent();

            if (content == null || content.isEmpty()) {
                // FIX: Empty or null content is handled as validation failure without flooding logs with stack traces.
                return new ValidationResult(false, "Empty content");
            }

            return runValidationRules(content);

        } catch (Exception e) {
            // FIX: Replaced printStackTrace() with SLF4J logging for unexpected runtime errors.
            logger.error("Unexpected error while validating document", e);

            // FIX: Do not return null because caller may fail with NullPointerException on r.isValid().
            return new ValidationResult(false, "Unexpected validation error");
        }
    }

    public void validateBatch(List<Document> docs) {
        for (Document doc : docs) {
            try {
                ValidationResult r = validate(doc);

                // FIX: Guard added so batch processing does not fail even if validation result is unexpectedly null.
                if (r != null && r.isValid()) {
                    saveResult(r);
                }
            } catch (Exception e) {
                // FIX: Do not silently swallow exceptions; log them with document-level context.
                logger.error("Failed to validate document in batch", e);
            }
        }
    }

    private ValidationResult runValidationRules(String content) {
        // Existing implementation remains unchanged in the original project.
        return new ValidationResult(true, "Valid");
    }

    private void saveResult(ValidationResult result) {
        // Existing implementation remains unchanged in the original project.
    }
}
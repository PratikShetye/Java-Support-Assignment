package com.tyss;

import java.util.List;

public class Task5 {

    public ValidationResult validate(Document doc) {

        try {

            // FIX: Handle null document
            if (doc == null) {
                System.out.println("Document is null");
                return null;
            }

            String content = doc.extractContent();

            // FIX: Handle empty content
            if (content == null || content.isEmpty()) {
                System.out.println("Empty content");
                return null;
            }

            return runValidationRules(content);

        } catch (Exception e) {

            // FIX: Use proper error handling instead of silent failure
            e.printStackTrace();

            // FIX: Avoid swallowing exception silently
            return null;
        }
    }

    public void validateBatch(List<Document> docs) {

        for (Document doc : docs) {

            try {

                ValidationResult r = validate(doc);

                // FIX: Prevent NullPointerException
                if (r != null && r.isValid()) {
                    saveResult(r);
                }

            } catch (Exception e) {

                // FIX: Do not swallow exceptions silently
                e.printStackTrace();
            }
        }
    }

    // Existing methods (assumed to be present)
    public ValidationResult runValidationRules(String content) {
        return null;
    }

    public void saveResult(ValidationResult r) {

    }
}
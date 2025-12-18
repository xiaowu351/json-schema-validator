package com.networknt.schema;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.networknt.schema.dialect.Dialect;
import com.networknt.schema.dialect.Dialects;
import com.networknt.schema.keyword.ForbiddenNameKeyword;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

public class ForbiddenNameKeywordTest {
    private static final String schemaJson = "{ \"$schema\": \"https://json-schema.org/draft/2020-12/schema\", \"forbidden-name\": \"forbidden\" }";
    private static final ObjectMapper MAPPER = new ObjectMapper();

    protected Schema getJsonSchema(String schemaJson) {
        SchemaRegistry schemaRegistry = SchemaRegistry.withDefaultDialect(SpecificationVersion.DRAFT_2020_12);
        return schemaRegistry.getSchema(schemaJson, InputFormat.JSON);
    }

    protected JsonNode getJsonNode(String json) throws Exception {
        return MAPPER.readTree(json);
    }

    @Test
    public void testForbiddenName() throws Exception {
        Schema schema = getJsonSchema(schemaJson);

        // Test with a forbidden name
        JsonNode node = getJsonNode("\"forbidden\"");
        List<Error> errors = schema.validate(node);
        assertEquals(1, errors.size());
        assertEquals("forbidden-name", errors.get(0).getKeyword());

        // Test with an allowed name
        node = getJsonNode("\"allowed\"");
        errors = schema.validate(node);
        assertTrue(errors.isEmpty());

        // Test with non-string
        node = getJsonNode("123");
        errors = schema.validate(node);
        assertTrue(errors.isEmpty());
    }
}

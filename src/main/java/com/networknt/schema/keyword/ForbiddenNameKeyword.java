package com.networknt.schema.keyword;

import com.networknt.schema.Schema;
import com.networknt.schema.SchemaContext;
import com.networknt.schema.SchemaLocation;
import tools.jackson.databind.JsonNode;

public class ForbiddenNameKeyword implements Keyword {
    private static final String KEYWORD = "forbidden-name";

    @Override
    public String getValue() {
        return KEYWORD;
    }

    @Override
    public KeywordValidator newValidator(SchemaLocation schemaLocation, JsonNode schemaNode, Schema parentSchema, SchemaContext schemaContext) {
        return new ForbiddenNameValidator(schemaLocation, schemaNode, parentSchema, this, schemaContext);
    }
}

package com.networknt.schema.keyword;

import com.networknt.schema.ExecutionContext;
import com.networknt.schema.Schema;
import com.networknt.schema.SchemaContext;
import com.networknt.schema.SchemaLocation;
import com.networknt.schema.path.NodePath;
import tools.jackson.databind.JsonNode;

public class ForbiddenNameValidator extends BaseKeywordValidator {
    private final String forbiddenName;

    public ForbiddenNameValidator(SchemaLocation schemaLocation, JsonNode schemaNode, Schema parentSchema, Keyword keyword, SchemaContext schemaContext) {
        super(keyword, schemaNode, schemaLocation, parentSchema, schemaContext);
        this.forbiddenName = schemaNode.textValue();
    }

    @Override
    public void validate(ExecutionContext executionContext, JsonNode node, JsonNode rootNode,
            NodePath instanceLocation) {
        if (node.isTextual() && node.textValue().equals(forbiddenName)) {
            executionContext.addError(error().instanceNode(node).instanceLocation(instanceLocation)
                    .evaluationPath(executionContext.getEvaluationPath()).arguments(this.forbiddenName).build());
        }
    }
}

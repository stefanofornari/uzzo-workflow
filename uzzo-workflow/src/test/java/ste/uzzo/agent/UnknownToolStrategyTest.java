/*
 * Copyright 2026 the original author or authors from the Uzzo and Uzzo Workflow project
 * (https://stefanofornari.github.io/uzzo-workflow).
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package ste.uzzo.agent;

import static org.assertj.core.api.BDDAssertions.then;

import dev.langchain4j.agent.tool.ToolExecutionRequest;
import dev.langchain4j.data.message.ToolExecutionResultMessage;
import org.junit.jupiter.api.Test;

/**
 * A call to a tool that does not exist is answered with an error result for the
 * LLM instead of an exception, so the conversation can go on.
 */
public class UnknownToolStrategyTest {

    @Test
    void unknown_tool_is_answered_with_an_error_result_for_the_same_call() {
        final ToolExecutionRequest request = ToolExecutionRequest.builder()
            .id("call-1").name("Grep").arguments("{\"pattern\":\"x\"}").build();

        final ToolExecutionResultMessage result = new UnknownToolStrategy().apply(request);

        then(result.id()).isEqualTo("call-1");
        then(result.toolName()).isEqualTo("Grep");
        then(result.text())
            .isEqualTo("Error: there is no tool named 'Grep'. Use only the tools you were given, or try another way.");
    }
}

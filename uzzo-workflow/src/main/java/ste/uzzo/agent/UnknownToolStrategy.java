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

import java.util.function.Function;

import dev.langchain4j.agent.tool.ToolExecutionRequest;
import dev.langchain4j.data.message.ToolExecutionResultMessage;

/**
 * Hallucinated tool name strategy for LangChain4j AI services: when the LLM
 * calls a tool that does not exist, the call is answered with an error result
 * instead of failing the whole request (LangChain4j's default), so that the
 * LLM can read the error and try something else.
 *
 * <p>Set it with {@code AiServices.hallucinatedToolNameStrategy(new UnknownToolStrategy())}.
 */
public class UnknownToolStrategy implements Function<ToolExecutionRequest, ToolExecutionResultMessage> {

    /**
     * Answers a call to an unknown tool.
     *
     * @param request the call to a tool that does not exist
     * @return an error result for the same call, telling the LLM the tool does not exist
     */
    @Override
    public ToolExecutionResultMessage apply(final ToolExecutionRequest request) {
        return ToolExecutionResultMessage.from(request,
            "Error: there is no tool named '" + request.name()
            + "'. Use only the tools you were given, or try another way.");
    }
}

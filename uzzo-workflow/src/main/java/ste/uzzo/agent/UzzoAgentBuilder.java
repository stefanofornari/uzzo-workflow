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

import dev.langchain4j.service.AiServices;
import ste.uzzo.agent.scope.UzzoScopeAgent;
import ste.uzzo.agent.story.UzzoStoryAgent;
import ste.uzzo.agent.code.UzzoCodeAgent;

/**
 *
 */
public class UzzoAgentBuilder {

    /**
     * Maximum number of tool calling round trips an agent may do to answer a single request
     * (LangChain4j default is 100). A host can override it on the returned builder.
     */
    public static final int MAX_TOOL_CALLING_ROUND_TRIPS = 500;

    private static final AgentSystemMessage SKILLS = new AgentSystemMessage();

    public static AiServices<UzzoScopeAgent> ScopeAgentBuilder() {
        return ScopeAgentBuilder(SKILLS);
    }

    /**
     * Same as {@link #ScopeAgentBuilder()}, but the skills are loaded through the given
     * {@link AgentSystemMessage}, so that a host can change where skills come from.
     */
    public static AiServices<UzzoScopeAgent> ScopeAgentBuilder(final AgentSystemMessage skills) {
        final AgentSkills agentSkills = new AgentSkills(skills, "uzzo-scope");
        return AiServices.builder(UzzoScopeAgent.class)
            .systemMessageProvider(chatMemoryId -> agentSkills.systemMessage())
            .toolProvider(agentSkills.toolProvider())
            .maxToolCallingRoundTrips(MAX_TOOL_CALLING_ROUND_TRIPS)
            .hallucinatedToolNameStrategy(new UnknownToolStrategy());
    }

    public static AiServices<UzzoStoryAgent> StoryAgentBuilder() {
        return StoryAgentBuilder(SKILLS);
    }

    /**
     * Same as {@link #StoryAgentBuilder()}, but the skills are loaded through the given
     * {@link AgentSystemMessage}, so that a host can change where skills come from.
     */
    public static AiServices<UzzoStoryAgent> StoryAgentBuilder(final AgentSystemMessage skills) {
        final AgentSkills agentSkills = new AgentSkills(skills, "uzzo-story");
        return AiServices.builder(UzzoStoryAgent.class)
            .systemMessageProvider(chatMemoryId -> agentSkills.systemMessage())
            .toolProvider(agentSkills.toolProvider())
            .maxToolCallingRoundTrips(MAX_TOOL_CALLING_ROUND_TRIPS)
            .hallucinatedToolNameStrategy(new UnknownToolStrategy());
    }

    public static AiServices<UzzoCodeAgent> CodeAgentBuilder() {
        return CodeAgentBuilder(SKILLS);
    }

    /**
     * Same as {@link #CodeAgentBuilder()}, but the skills are loaded through the given
     * {@link AgentSystemMessage}, so that a host can change where skills come from.
     */
    public static AiServices<UzzoCodeAgent> CodeAgentBuilder(final AgentSystemMessage skills) {
        final AgentSkills agentSkills = new AgentSkills(skills, "uzzo-code");
        return AiServices.builder(UzzoCodeAgent.class)
            .systemMessageProvider(chatMemoryId -> agentSkills.systemMessage())
            .toolProvider(agentSkills.toolProvider())
            .maxToolCallingRoundTrips(MAX_TOOL_CALLING_ROUND_TRIPS)
            .hallucinatedToolNameStrategy(new UnknownToolStrategy());
    }
}

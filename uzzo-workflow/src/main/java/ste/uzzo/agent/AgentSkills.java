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

import java.util.List;

import dev.langchain4j.service.tool.ToolProvider;
import dev.langchain4j.skills.Skill;
import dev.langchain4j.skills.Skills;

/**
 * Loads an agent's primary skill into its system message and exposes the other
 * workflow skills through LangChain4j's on-demand skill tool.
 */
class AgentSkills {

    private static final List<SkillDefinition> SKILLS = List.of(
        new SkillDefinition(
            "uzzo-kb",
            "Manage and structure knowledge base articles across library, project, and user story folders. "
                + "Use when creating, updating, or organizing markdown documentation, requirements, and user stories.",
            "uzz/skills/kb/SKILL.md",
            "You are the Knowledge Base agent."
        ),
        new SkillDefinition(
            "uzzo-scope",
            "Scope a new feature or review an existing scope from a description or high-level requirements; "
                + "interactively ask clarifying questions, fix in/out boundaries, and write a standard scope.md.",
            "uzz/skills/scope/SKILL.md",
            "You are the Scope agent."
        ),
        new SkillDefinition(
            "uzzo-story",
            "Analyzes a scope.md file (and users.md for persona/actor mapping) to break its functional "
                + "domains into actionable, INVEST-compliant user stories with BDD/Gherkin acceptance criteria. "
                + "Writes one markdown file per story under uzz/stories/[DOMAIN]/[US-ID]/, plus a domain-indexed index.md. "
                + "Use this skill whenever the user asks to generate, break down, split, or update user stories from "
                + "a scope or requirements document, mentions INVEST criteria or Gherkin/BDD acceptance criteria, or "
                + "wants a scope.md turned into a backlog of stories — even if they don't say \"user story generator\" by name.",
            "uzz/skills/story/SKILL.md",
            "You are the Story agent."
        ),
        new SkillDefinition(
            "uzzo-code",
            "Safely and systematically evaluates, plans, and implements a vertical user story using TDD while "
                + "updating an active notes.md file and the story's status. Use whenever the user asks to implement, "
                + "build, or code up a user story (especially one produced by uzzo-story), or asks to work a story "
                + "from spec to tested code.",
            "uzz/skills/code/SKILL.md",
            "You are the Code agent."
        ),
        new SkillDefinition(
            "uzzo-init",
            "Initializes a Uzzo knowledge base by creating the uzz/ directory tree (library, project, skills, stories) "
                + "and seeding its core articles and workflow skills. Use when starting a new project with Uzzo Workflow, "
                + "when the user asks to set up, scaffold, initialize, or repair the uzz knowledge base, or when the "
                + "uzz/ folder is missing or incomplete.",
            "uzz/skills/uzzo-init/SKILL.md",
            "You are the Uzzo initialization agent."
        )
    );

    private final AgentSystemMessage resources;
    private final SkillDefinition primarySkill;
    private final List<SkillDefinition> supportingSkills;

    AgentSkills(final AgentSystemMessage resources, final String primarySkillName) {
        this.resources = resources;
        this.primarySkill = SKILLS.stream()
            .filter(skill -> skill.name().equals(primarySkillName))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Unknown primary skill: " + primarySkillName));
        this.supportingSkills = SKILLS.stream()
            .filter(skill -> !skill.equals(primarySkill))
            .toList();
    }

    String systemMessage() {
        return resources.loadSkill(primarySkill.resource())
            + "\n\n" + primarySkill.role()
            + " Follow this skill as your primary workflow. Other skills are supplementary and must not replace this role."
            + "\n\n" + catalogue();
    }

    ToolProvider toolProvider() {
        return request -> skills().toolProvider().provideTools(request);
    }

    private String catalogue() {
        return "You have access to the following supporting skills:\n" + skills().formatAvailableSkills()
            + "\nWhen the user's request needs one of these supporting skills, activate it using the `activate_skill` "
            + "tool before proceeding. Supporting skills must not replace your primary workflow.";
    }

    private Skills skills() {
        return Skills.from(supportingSkills.stream()
            .map(this::load)
            .toArray(Skill[]::new));
    }

    private Skill load(final SkillDefinition definition) {
        return Skill.builder()
            .name(definition.name())
            .description(definition.description())
            .content(resources.loadSkill(definition.resource()))
            .build();
    }

    private record SkillDefinition(String name, String description, String resource, String role) {
    }
}

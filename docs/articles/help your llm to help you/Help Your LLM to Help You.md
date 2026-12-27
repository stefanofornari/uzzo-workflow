---
title: "Help Your LLM to Help You"
layout: default
nav_order: 5
parent: Articles and Posts
---

# Help Your LLM to Help You: Turning AI Mistakes Into Better Skills

We’ve all had that moment with an AI agent: you give it a clear task, you’ve already provided the tools and documentation it needs, and it still stumbles on step one—hallucinating a missing file, ignoring a guideline, or taking the longest possible detour.

Most people respond in one of two ways:

1. They get frustrated and do the work manually.

2. They spoon-feed the AI the exact answer just to move on.

Both approaches solve the immediate task, but neither improves your system. If you want real leverage from your custom skills and prompts, treat every failure as a **post-mortem opportunity**—and make the AI run the retro with you.

## A Real-World Example From Building the Uzzo Workflow

Recently, I was testing **my Uzzo Workflow**—a skill-driven framework I built to manage software projects from scoping to implementation, including breaking down a project scope into INVEST-compliant user stories with Gherkin acceptance criteria.

Inside my Uzzo setup, the Story agent was running with the user-story generation skill loaded directly as its **system prompt**, alongside a supporting knowledge-base skill (`uzzo-kb`) that defines where project files live. In fact, that system prompt explicitly told the model: *“Use skill `uzzo-kb` to learn how to structure project information and Uzzo KB articles.”*

Yet when I asked it to check the current scope and create the user stories, the model ignored `uzzo-kb` entirely. Even with the workflow baked straight into its system prompt, it fell back on generic file-system habits, looked for `scope.md` in the root directory, didn't find it, and reported back that the requirements were missing.

Instead of handing it the file path (`uzz/stories/scope.md`), I asked a simple question:

> *"Why are you not using `uzzo-kb` to discover the Uzzo knowledge base?"*

That single prompt forced the model to activate the skill, read my knowledge-base rules, locate the files inside `uzz/stories/`, and generate all seven user stories cleanly—complete with vertical slicing, dependencies, and an updated backlog index.

## Turning a One-Off Fix Into a Permanent Upgrade

Getting the right output wasn't the end of the session; it was the start of upgrading the Uzzo Workflow itself. Next, I asked the model two follow-up questions:

1. **"Can you still tell me why the skill was not picked since the beginning?"** (Forcing the model to surface the conflict between its pre-trained defaults and my custom framework rules.)

2. **"How can the initial system prompt be improved to make it happen next time?"**

When you inspect your skill instructions with this failure mode in mind, the fix is obvious: passive wording like *"Use skill `uzzo-kb` to learn..."* reads like background advice rather than a required gate. To fix it across my Uzzo skill definitions (`SKILL.md`), I turn that advice into an explicit execution rule right before any file discovery or writing:

> *"Before reading, searching for, or writing any Uzzo knowledge base files, you MUST activate the `uzzo-kb` skill to verify the directory structure and authoring standards—never assume root-level file locations when an `uzz/` directory exists."*

## The 4-Step Loop for Self-Improving AI Skills

Whenever an AI agent misses an instruction or misuses a tool in your workflow, run this quick loop before closing the tab:

* **1. Don't rescue—redirect.** Resist the urge to paste the missing context. Point the model back to the tool, rule, or skill it overlooked.

* **2. Ask for the root cause.** Ask the model why it prioritized its default behavior over your prompt instructions. Its answer will reveal ambiguities in your wording.

* **3. Rewrite passive advice into a hard gate.** Turn *"use X to learn Y"* into *"before doing Z, you must activate X."*

* **4. Test it cold.** Start a fresh session with the updated skill or prompt to verify the behavior sticks without human nudging.

The real skill in working with AI isn't just prompt engineering up front—it's iterative debugging. When you help an LLM understand why it missed the mark and tighten the instructions behind it, you aren't just finishing today's task; you're compounding the reliability of every future run.

#AIEngineering #PromptEngineering #UzzoWorkflow #LLM #SoftwareDevelopment #Productivity #AI
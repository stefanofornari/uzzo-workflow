---
title: "Uzzo Workflow: Why User Stories?"
layout: default
nav_order: 3
parent: Articles and Posts
has_children: true
---

# Uzzo Workflow: Why User Stories?

*Estimated reading time: ~7 minutes*

[**Uzzo Workflow**](https://stefanofornari.github.io/uzzo-workflow/) is an open-source, AI-assisted software development workflow built to give anyone with an idea the ability to build, maintain, and evolve it. It achieves this by combining a structured way to organize high-level ideas and requirements, a lean development process, and dedicated tools for AI agents—all designed to be equally intuitive for humans to manage and for AI to execute.

In this article, I will focus on a foundational choice made from the very beginning: using User Stories as the building blocks of the final application.

But there is more to this choice than simply adopting an established Agile practice. In Uzzo Workflow, User Stories serve a much more fundamental purpose: **they provide a common interface between human product intent and AI-driven execution.**

They also establish a continuous steering mechanism: instead of committing to an entire product upfront, the Product Owner can progressively prioritize what comes next, evaluate each increment, and redirect development based on what has been learned.

# User Stories

At its core, a User Story is a concise, user-centric description of a software feature written from the perspective of an end user. Traditionally expressed through the classic template—*"As a [role], I want [goal/capability], so that [benefit/value]"*—it shifts the focus from writing dense, exhaustive technical specifications to capturing genuine user intent and business value.

A story is not intended to be a comprehensive contract or an exhaustive implementation specification. Rather, it is an invitation to a conversation, supported by explicit acceptance criteria that establish observable expectations and define what "done" looks like before implementation begins.

To serve as effective building blocks, good stories should follow the INVEST principle: Independent, Negotiable, Valuable, Estimable, Small, and Testable ([INVEST](https://en.wikipedia.org/wiki/INVEST_\(mnemonic\))).

When applied to Uzzo Workflow, this approach establishes a clear operational rhythm:

- **Clear separation between product intent and technical execution:** Separating what value should be delivered and why (the **Product Owner** perspective) from how it is architected, verified, and implemented (the **Product Engineer and AI execution** perspective), without turning them into an adversarial "throw specs over the wall" handoff.
- **Small, value-sliced work units:** Using INVEST to establish the quality of individual stories, while applying vertical slicing to ensure that each increment delivers observable user or business value across the necessary technical layers, rather than producing massive upfront specifications or purely horizontal technical tasks.
- **Executable expectations (BDD / Gherkin & TDD):** Describing expected behavior through concrete `Given / When / Then` scenarios (BDD), and using automated tests to drive implementation and verify correctness through the red-green-refactor cycle (TDD).
- **Iterative development:** Treating requirements as negotiated boundaries that evolve as assumptions are tested and understanding improves, rather than freezing a giant master document before building.
- **Cohesive units of product intent:** Keeping the purpose, expected behavior, and value of each feature understandable within a single story, while relying on shared domain knowledge and architectural context from the Knowledge Base rather than duplicating everything inside every story.

# User Stories: The Interface Between Humans and AI

User Stories occupy a particularly interesting position in modern software engineering: the properties that make them effective tools for human product ownership also make them excellent units of work for Large Language Model (LLM) agents.

Traditionally, User Stories facilitate collaboration between business stakeholders and development teams. They establish a common understanding of what needs to be delivered without unnecessarily prescribing how it should be implemented.

Uzzo extends this concept to AI-assisted development.

A User Story becomes the shared interface through which a human expresses product intent and an AI agent understands what it is expected to build. Both operate on the same artifact, but from different perspectives:

- The **Product Owner** focuses on user needs, business value, priorities, and expected outcomes.
- The **AI agent**, acting within the Product Engineer role, focuses on understanding the requirements, analyzing the existing system, making technical decisions, implementing the functionality, and verifying the result.

The story provides the common ground on which these two perspectives can align.

This is important because AI does not eliminate the need for product ownership, nor does it eliminate the need for engineering judgment. It changes how implementation work is performed and how quickly it can be accomplished. The challenge is to preserve meaningful human direction without turning the Product Owner into a full-time reviewer of AI-generated technical artifacts.

## Core Principles Rooted in Agile Foundations

Decades of Agile practice have refined User Stories precisely because human teams struggle with monolithic specifications. When revisited in an AI-assisted context, those hard-won principles remain more relevant than ever:

- **Low cognitive load:** A well-scoped story fits naturally within human working memory. By focusing on a single user intent and observable outcome instead of a sprawling system specification, it reduces mental overhead and clarifies the definition of success.
- **Shared understanding and alignment:** In the framing popularized by Jeff Patton, stories are not comprehensive contracts; they are "tokens for a conversation." They shift teams away from passive document handoffs toward active alignment around genuine user value.
- **Vertical slicing and incremental value:** Drawing on the INVEST principles popularized by Mike Cohn, stories should be decomposed into end-to-end increments that deliver observable value early, avoiding the deferred integration traps of horizontal or phase-based planning. INVEST helps establish story quality; vertical slicing determines how functionality is decomposed into valuable increments.
- **Just-in-time elaboration:** Stories defer fine-grained technical detail until implementation time, preventing premature over-specification that can become stale before code is written.

## Continuous Steering Through Incremental Development

One of the most important contributions of the User Stories approach to software development is not simply breaking work into smaller pieces. It is enabling the continuous steering of product evolution.

Traditional software development learned, sometimes painfully, that attempting to specify and implement everything upfront creates significant risks. Requirements evolve, assumptions prove wrong, and users discover what they actually need only after interacting with working software.

User Stories, combined with iterative development and continuous prioritization, provide a way to address this uncertainty. Instead of committing to a complete implementation plan upfront, development proceeds through small, valuable increments. Each increment creates an opportunity to collect feedback, reassess priorities, challenge assumptions, and adjust the direction of subsequent work.

**The objective is not merely to build incrementally, but to continuously decide what should be built next based on what has been learned so far.**

This principle becomes even more important with AI-assisted development.

As LLMs become increasingly capable of implementing large amounts of functionality autonomously, a tempting pattern emerges: describe everything you want upfront, hand it to the AI, and wait until the entire implementation is complete.

The apparent efficiency is attractive. AI can generate in hours what might previously have taken a development team weeks. But this approach introduces a different kind of risk: the AI can take an unwanted direction, make incorrect assumptions, or build on misunderstandings that remain unnoticed until a substantial amount of work has already been completed.

Modern AI agents have certainly reduced the cost of rewriting and rebuilding software. However, the cost of implementation is only one part of the equation. Reviewing, understanding, validating, and redirecting increasingly complex implementations still requires human attention. As the product grows, repeatedly rebuilding large portions of it because of decisions made too early becomes an increasingly unsustainable way to work.

Uzzo Workflow embraces a different approach: **preserve the speed of AI execution without sacrificing the continuous steering that makes iterative development effective.**

By organizing development around prioritized User Stories, the Product Owner can continuously decide what should be built next, inspect the results of completed increments, provide feedback, and adjust the direction of the product before too many assumptions become embedded in the implementation.

The AI is free to work quickly within a clearly defined scope, while the human remains actively involved in deciding where the product goes next.

This combines the best of both worlds: the execution speed of modern AI agents and the adaptability of incremental, value-driven development.

Rather than asking AI to build everything we can imagine today, we let it help us build what makes the most sense next, informed by what we have learned along the way.

## Vital for the Product Owner in the AI Era

As AI dramatically accelerates code generation, an insidious counter-pattern has emerged across many modern development setups: **artifact proliferation**.

When agents can draft documentation in seconds, workflows often produce dozens of pages of functional specifications, design documents, and intermediate requirement matrices. Yet this creates an illusion of rigor: no human will ever read them.

These increasingly bloated artifacts often end up serving primarily as context for subsequent LLM sessions, rather than as meaningful communication with the Product Owner. The result is a growing gap between the volume of generated documentation and the amount of information humans can realistically review, understand, and own.

The Product Owner is left outside the feedback loop, buried under an ever-growing review burden.

User Stories help prevent this trap. Because each story is strictly bounded in cognitive scope, a human Product Owner can realistically read, understand, prioritize, negotiate, and genuinely own every increment steering the product.

This is particularly important in an AI-driven environment: as the cost of implementation decreases, the ability to maintain meaningful human oversight becomes an increasingly important constraint.

**The objective should not be to make the Product Owner read more documentation, but to give them better control over what gets built.**

## Why User Stories Are Equally Effective for LLMs

When handed to an LLM, the same boundaries that protect human attention also help address some of the most common operational weaknesses of AI agents.

- **Bounded product intent and constrained breadth of analysis:** Because a story isolates a narrow slice of user capability, it establishes a boundary for the LLM's analysis. The model can investigate that specific problem space deeply without unnecessarily expanding its scope across unrelated domains, files, and requirements of the broader system.
- **Countering the "over-crunching" tendency:** Without clear boundaries, LLMs tend to over-analyze, ingesting unnecessary source files and tangentially related requirements. This can cause context dilution, unintended architectural churn, and over-engineered solutions. A cohesive story, supported by relevant context and grounded in BDD scenarios, anchors the model to the requested capability. The workflow and agent instructions then help translate that boundary into disciplined implementation, while automated tests and verification provide evidence that the result meets expectations.
- **Preserving model agency and future-proofing across stronger LLMs:** Some AI workflows attempt to produce exhaustive specifications so that different LLMs will deterministically generate the same code. While appealing on paper, this approach risks reproducing the limitations of traditional handoffs: prescribing implementation details prematurely and leaving little room for the engineering judgment of the developer. With AI, it can be even more problematic: hyper-detailed specifications may lock execution into the reasoning capabilities and blind spots of whichever model generated them. Keeping product intent separate from implementation details allows future, more capable models to make better technical decisions without requiring the Product Owner to rewrite requirements or commit prematurely to a particular implementation strategy.

The distinction is important: **a User Story establishes the boundary of intent, not the entirety of the context needed to implement it.**

An LLM still needs to understand the existing architecture, domain concepts, technical constraints, and relevant decisions. The story tells it what it is trying to accomplish; the surrounding knowledge and workflow help it understand how to accomplish it responsibly.

# A Shared Markdown Knowledge Base as the Glue

A long-standing critique of Agile workflows is their tendency to slip toward an *oral-only culture*: critical context, negotiated trade-offs, and strategic decisions often live only in Slack threads, standups, or people's heads, leaving written documentation perpetually lagging behind reality.

In AI-assisted development, the exact same failure mode re-emerges between the Product Owner and the LLM when product direction is entrusted to ephemeral chat sessions. Once a chat window closes or context limits reset, the rationale behind design choices, agreed boundaries, and evolving requirements can disappear.

A product cannot iteratively evolve and mature if every development session is forced to start from scratch or rely on fragile conversational memory.

Stories alone cannot solve this problem. Nor should they be expected to contain every technical detail or every piece of domain knowledge needed for implementation. Their purpose is to express cohesive units of product intent. The surrounding knowledge provides the context that allows both humans and AI agents to understand that intent within the broader system.

Uzzo Workflow addresses this by transforming the ongoing conversation into a structured, persistent, and version-controlled **Uzzo Knowledge Base** (`uzz/`).

Stored in plain Markdown alongside the code, it organizes project knowledge into clean, human-readable conventions (`library/`, `project/`, `skills/`, and `stories/`, alongside domain `scope.md` files, `users.md`, and `index.md`).

The Knowledge Base and User Stories therefore complement each other:

- **Stories** capture what should be built, why it matters, and how its expected behavior can be verified.
- **The Knowledge Base** captures the surrounding domain knowledge, project context, architectural decisions, and other information needed to understand and evolve the product.
- **The workflow and AI agents** use both to guide analysis, implementation, and verification.

Together, they turn what would otherwise be disconnected interactions into a continuous, long-running dialogue between the Product Owner and AI agents across sessions, tooling, and time.

This setup:

- **Encourages iterative cadence:** Product Owners maintain the rapid feedback cycles of user-story-driven development without succumbing to documentation overhead or lost context.
- **Provides durable, diffable memory in plain Markdown:** Human reviewers, AI agents, Git history, IDEs, and CI pipelines share a single portable source of truth, avoiding lock-in to proprietary SaaS platforms, runtime environments, or specific AI models.

Most importantly, product knowledge survives individual conversations, development sessions, and even changes in the AI models performing the work.

# Conclusion: Keeping Intent Human and Execution Portable

AI is changing the economics of software development, but it does not change the fundamental challenge: understanding what should be built, why it matters, and how to know when it is done.

User Stories provide a natural bridge between human product ownership and AI-driven implementation. They keep product intent understandable, negotiable, and focused on delivering value, while giving AI agents well-defined units of work they can analyze, implement, and verify.

They also make continuous steering possible. Instead of committing to an entire product upfront and discovering too late that implementation has gone in the wrong direction, the Product Owner can progressively prioritize, evaluate, and redirect development as the product takes shape.

Combined with a persistent, shared Markdown Knowledge Base, they provide something even more important: continuity. Product knowledge survives individual conversations, development sessions, tools, and even changes in AI models.

This is the philosophy behind Uzzo Workflow: **keep intent human, make execution collaborative, and keep knowledge portable.**

Explore [**Uzzo Workflow**](https://stefanofornari.github.io/uzzo-workflow/) and see how putting User Stories at the center of your development process can help humans steer product evolution while AI agents take on an increasingly important role in building it.

Uzzo Workflow is still in its early stages, and there is much more to come. Feedback, ideas, and real-world experiences are warmly welcomed as the workflow continues to evolve.
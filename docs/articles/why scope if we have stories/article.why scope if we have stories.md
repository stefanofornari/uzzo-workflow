---
title: "LinkedIn Article"
layout: default
nav_order: 1
parent: "Why Scope If We Have Stories?"
grand_parent: Articles and Posts
---

# Uzzo Workflow Is User-Story-Centric: Why Do We Need Scoping?

If User Stories are the building blocks of an application, describing what users need and the value they expect to receive, why do we need a separate scoping activity?

Isn't scoping just another way of gathering requirements? And if User Stories already exist, doesn't maintaining a separate scope document duplicate information?

These are reasonable questions, particularly in an AI-assisted development workflow.

However, User Stories and scoping address different concerns:

**User Stories describe the capabilities the product should deliver. Scoping establishes the shared understanding of the product in which those capabilities make sense.**

A collection of well-written User Stories does not necessarily describe a coherent product. Individual stories may be understandable in isolation, but they still depend on shared concepts, assumptions, constraints, and decisions that cannot reasonably be repeated in every story.

This distinction becomes particularly important when AI agents are involved. An agent can implement a User Story without necessarily understanding the broader product it belongs to. It may make locally reasonable assumptions that are inconsistent with other parts of the application.

Scoping addresses this problem by making the broader product context explicit and available throughout development.

This is the approach behind **[Uzzo Workflow](https://stefanofornari.github.io/uzzo-workflow/)**, a workflow designed to support AI-assisted application development through a shared Knowledge Base connecting scoping, User Stories, and coding.

## What Does Scoping Establish?

Scoping is the activity through which the Product Owner explores and establishes an understanding of the product, its purpose, its boundaries, and the decisions that will guide its development.

It is not simply about collecting a list of features. It is about understanding the problem space well enough to make informed product decisions.

In practice, scoping addresses several complementary aspects:

**1. Domain context**

An application is rarely just a collection of independent features. Its capabilities are connected through shared concepts, relationships, and business rules.

For example, a booking application may include stories about creating, cancelling, and checking the availability of bookings.

All these stories depend on a common understanding of concepts such as bookings, resources, customers, availability, and booking status.

Scoping makes this domain context explicit, providing a shared vocabulary and conceptual framework for the application.

**2. Motivations, needs, and constraints**

User Stories express user needs and the value of satisfying them. Scoping helps identify the broader reasons behind those needs.

It also captures relevant stakeholders, business objectives, assumptions, and constraints.

For example, understanding why customers need to cancel bookings may reveal additional considerations: cancellation penalties, deadlines, or rules for making resources available again.

These considerations may affect several stories and should be understood in the broader product context.

**3. Feasibility and uncertainty**

A product idea may be attractive without necessarily being straightforward or feasible to implement.

Scoping provides an opportunity to identify important unknowns, such as data availability, external dependencies, platform limitations, security requirements, or technical constraints.

The objective is not to solve every technical problem upfront. Sometimes identifying an uncertainty and agreeing to validate it through a prototype or technical investigation is enough.

**4. Product and technical decisions**

Some decisions have an impact beyond individual User Stories.

Examples include whether an application should support multiple organizations, which authentication provider to use, or whether an existing service should be integrated.

These decisions should be visible in the shared product context rather than rediscovered independently during implementation.

It is also important to record the reasoning behind significant decisions, so they can be understood and reconsidered when circumstances change.

**5. Boundaries and priorities**

Scoping establishes what the product is intended to provide, what is explicitly excluded, and what may be considered in the future.

It is equally important to distinguish product scope from delivery priority.

A capability can be part of the intended product without needing to be implemented immediately. Priorities can change as the product evolves and new information becomes available.

Scope is therefore not a frozen contract, but an evolving representation of product intent.

## What Does Scoping Produce?

Scoping should produce a tangible artifact that preserves the knowledge accumulated during the activity.

In Uzzo Workflow, this artifact is the `scope.md` document associated with the application or one of its domains.

Depending on the application, it may contain:

- **Product description:** What the application or domain is about.
- **Goals and motivations:** Why it is being built and what it should achieve.
- **Domain concepts:** The vocabulary, entities, and relationships that provide shared context.
- **Capabilities:** What the application is expected to provide.
- **Constraints and assumptions:** Conditions that influence the solution.
- **Technical context:** Relevant technologies, infrastructure, and dependencies.
- **Decisions and rationale:** Important product and technical choices.
- **Scope boundaries:** What is included, excluded, or postponed.

The scope document should be as concise as possible while preserving the information needed to guide subsequent work.

Its purpose is not to replace User Stories or implementation documentation. It provides the shared context that makes those artifacts meaningful.

## How Does Scoping Support the Entire Development Workflow?

Scoping, User Story writing, and coding are closely connected activities.

The scope provides the context from which User Stories can be derived. It helps ensure that stories address actual product goals, use consistent terminology, respect established constraints, and describe meaningful capabilities.

Without this context, an AI agent generating User Stories may invent missing concepts, make inconsistent assumptions, overlook dependencies, or introduce functionality unrelated to the product's purpose.

The same applies to coding.

A User Story tells the coding agent what capability to implement, why it matters, and how its expected behaviour will be verified. But it deliberately does not contain every piece of information needed for implementation.

The coding agent also needs to understand the domain, the technical environment, existing architectural decisions, relevant dependencies, and the boundaries of the intended implementation.

Scoping provides this broader context, helping agents make fewer assumptions, maintain consistency across different stories, reduce rework, and make implementation-level decisions without second-guessing established product and technical directions.

However, scoping is not a preliminary phase that must be completed before writing stories or starting implementation.

**It is an iterative activity that evolves alongside User Story writing and coding.**

While writing stories, a missing business rule or an unclear domain concept may emerge. During implementation, a technical constraint or architectural dependency may become apparent.

In both cases, the Product Owner can return to scoping, update the shared understanding, and refine the relevant stories or decisions.

This is why Uzzo Workflow activities share the same Knowledge Base. Scope, User Stories, and supporting knowledge are connected artifacts that evolve together, rather than independent documents exchanged between sequential phases.

The objective is not to decide everything upfront, but to make enough decisions to move forward responsibly and incorporate what is learned along the way.

## Conclusion: Scope Gives Stories Their Context and Code Its Direction

Scoping, User Stories, and coding address different but complementary concerns.

- **Scoping** establishes and maintains the shared understanding of the product: its goals, domain, constraints, decisions, and boundaries.
- **User Stories** translate product intent into manageable units of user value that can be prioritized and delivered incrementally.
- **Coding** turns these intentions into working software while providing feedback that may challenge or enrich the existing understanding.

These are not sequential phases, but iterative activities that continuously inform one another.

**Scoping provides the context and direction, User Stories make product intent actionable, and coding turns it into reality.**

---

**Learn more about Uzzo Workflow:**

[https://stefanofornari.github.io/uzzo-workflow/](https://stefanofornari.github.io/uzzo-workflow/)

---

#UserStories #AIassistedDevelopment #AIAgents #DomainKnowledge #Agile #UzzoWorkflow
---
title: "Why Scope If We Have Stories?"
layout: default
nav_order: 6
parent: Articles and Posts
has_children: true
---

# Uzzo Workflow Is User-Story-Centric: What Is Scoping For?

If User Stories are the building blocks of an application, and they describe what users need and the value they expect to receive, why do we need a separate scoping activity?

Isn't scoping simply another way of gathering requirements? And if User Stories already exist, isn't maintaining a separate scope document duplicating information?

These are reasonable questions, particularly in an AI-assisted development workflow. After all, one of the main advantages of User Stories is that they allow requirements to be expressed in small, understandable units, avoiding the need for large and exhaustive specifications.

However, User Stories and scoping address different concerns.

**User Stories describe the capabilities the product should deliver. Scoping establishes the shared understanding of the product in which those capabilities make sense.**

A collection of perfectly written User Stories does not necessarily describe a coherent product. Individual stories may be understandable in isolation, but they still depend on shared concepts, assumptions, constraints, and decisions that cannot reasonably be repeated in every story.

This distinction becomes particularly important when AI agents are involved. An agent can implement a User Story without necessarily understanding the broader product it belongs to. It may make assumptions that are locally reasonable but globally inconsistent, overlook dependencies, or introduce functionality that contradicts decisions made elsewhere.

Scoping addresses this problem by making the broader product context explicit, persistent, and available throughout development.

## Scoping: Establishing Shared Understanding

Scoping is the activity through which the Product Owner explores and establishes an understanding of the product, its purpose, its boundaries, and the decisions that will guide its development.

It is not simply about collecting a list of features. It is about understanding the problem space well enough to make informed decisions about what the product should include.

There are several complementary responsibilities involved.

### 1. Establishing a Shared Domain Context

An application is rarely just a collection of independent features. Its capabilities are connected through concepts, relationships, rules, and dependencies.

Consider an application for managing bookings. A Product Owner might identify User Stories such as:

- As a customer, I want to create a booking so that I can reserve a resource.
- As a customer, I want to cancel a booking so that I can release a resource I no longer need.
- As a customer, I want to check availability so that I can choose a suitable time.
- As an administrator, I want to manage resources so that they can be made available for booking.

Each story describes a useful capability. But they all depend on a common understanding of concepts such as bookings, resources, customers, availability, and booking status.

What exactly is a booking? What makes a resource available? What happens when a booking is cancelled? Can a booking be modified? What is the relationship between customers and resources?

These questions are not necessarily specific to any one User Story. Their answers establish the domain context shared by several stories.

Scoping makes this context explicit, providing a common vocabulary and conceptual framework for the entire application or for individual domains within it.

This is particularly valuable when different people or AI agents work on different parts of the application. A shared scope ensures that they use the same concepts and respect the same relationships, rather than independently inventing interpretations of the domain.

The scope can also be organized at different levels. An application can have an overall scope, while individual architectural or functional domains can have their own more detailed scopes. This allows different areas to be explored and developed independently while remaining connected to the overall product.

### 2. Understanding Motivations, Needs, and Constraints

User Stories express user needs and the value of satisfying them. Scoping helps identify the broader reasons behind those needs.

It should capture the motivations and goals that explain why the application or a particular capability is being built.

It should also identify relevant stakeholders, business needs, assumptions, and constraints.

For example, consider the User Story:

"As a customer, I want to cancel a booking so that I can release a resource I no longer need."

Understanding the motivation behind this story may reveal additional considerations:

- Customers need flexibility when their plans change.
- Cancelled resources should become available again.
- Some cancellations may incur penalties.
- Cancellation may be restricted close to the booking date.

These considerations may lead to additional User Stories, shared business rules, or constraints that affect several capabilities.

Without the broader context, there is a risk of treating each story as an isolated request and overlooking implications that become apparent only when considering the product as a whole.

Scoping helps identify not just what people ask for, but why they need it and what conditions must be respected when satisfying those needs.

### 3. Exploring Feasibility and Uncertainty

A product idea may be attractive without necessarily being straightforward or even feasible to implement.

Scoping provides an opportunity to investigate important unknowns before they become expensive implementation problems.

Questions may include:

- Is the necessary data available?
- Are external systems or services involved?
- Are there platform limitations?
- Are there security, privacy, or regulatory constraints?
- Are there technical dependencies that could affect the solution?
- Are there assumptions that need to be validated?

The objective is not to solve every technical problem upfront. Nor should scoping become an exhaustive technical investigation.

Sometimes the right outcome is simply to identify an uncertainty and agree on how to address it. A prototype, technical spike, or proof of concept may be more appropriate than making an immediate commitment.

What matters is that significant unknowns are made visible and that their potential impact on the product is understood.

This is particularly important with AI-assisted development. An AI agent can produce a technically plausible implementation based on an assumption that was never validated. Making uncertainty explicit helps prevent this kind of misunderstanding.

### 4. Making Product and Technical Decisions

Scoping is also where important decisions that have an impact beyond individual User Stories are identified and recorded.

Some decisions concern the product itself:

- Should the application support multiple organizations or just one?
- Should users be able to register themselves, or must administrators create accounts?
- Should the application support mobile devices?
- Should an existing service be integrated, or should the functionality be provided directly?

Other decisions concern the technical direction:

- Should an existing library be used, or should the functionality be built from scratch?
- Should a relational or document database be used?
- Should an existing authentication provider be integrated?
- Should the application be deployed as a monolith or should separate services be introduced?

These decisions can influence many User Stories and multiple parts of the implementation. They should therefore be visible in the shared product context rather than being rediscovered independently during each implementation.

It is equally important to record the reasoning behind significant decisions.

For example, recording that mobile applications are out of scope is useful. Recording that they are excluded because the initial target audience exclusively uses desktop workstations is even more useful.

The rationale makes the decision understandable and provides a basis for reconsidering it when circumstances change.

Scoping does not mean deciding every implementation detail in advance. There is a distinction between establishing a technical direction and prescribing the exact implementation.

Deciding to use an existing authentication library may be a scope-level decision. Deciding the precise class structure used to integrate that library is generally an implementation concern.

A useful principle is to make decisions at the level where they have a meaningful impact, leaving lower-level decisions to the activity best positioned to make them.

This preserves engineering autonomy while ensuring that important choices remain consistent across the product.

### 5. Defining Boundaries: What Is In Scope and What Is Not

One of the most important responsibilities of scoping is establishing boundaries.

Ideas tend to expand as a product is explored. Every discussion reveals another potentially useful feature, integration, or improvement. Without explicit boundaries, it becomes difficult to distinguish what the Product Owner actually intends to build from everything that could potentially be built.

Scoping helps identify:

- What the product is intended to provide.
- What is explicitly excluded.
- What may be considered in the future.

The distinction between out-of-scope items and future enhancements is particularly useful.

Something might be excluded because it is unrelated to the product's purpose, too expensive, too complex, or better handled by another system.

Other capabilities may be desirable but simply not worth implementing at the moment.

Making these decisions explicit helps both people and AI agents understand the intended boundaries of the product.

It also provides a reference when new ideas emerge during development. Rather than automatically expanding the implementation, a proposal can be evaluated against the existing scope to determine whether the boundary should change.

### 6. Prioritizing and Managing Scope Evolution

Scope should not be confused with a commitment to implement everything it contains immediately.

It is useful to distinguish between three concepts:

- **Product scope:** Everything currently considered part of the intended product.
- **Delivery priority:** What should be implemented first.
- **Out of scope:** What has been explicitly excluded, at least for now.

A capability can be in scope but have low priority. Another capability might be postponed until more information is available or until other capabilities have been delivered.

And priorities can change.

For example, a Product Owner might initially decide that reporting is unnecessary. After the core booking functionality has been delivered, feedback from users might show that reporting is essential.

Scoping allows that decision to be revisited.

This means scope is not a frozen contract. It is an evolving representation of product intent and the decisions made along the way.

Scoping is not about deciding everything once. It is about making the current understanding explicit and providing a basis for revisiting it as new information becomes available.

## What Does Scoping Produce?

Scoping should not be just a conversation or a brainstorming exercise. It should produce a tangible artifact that preserves the knowledge accumulated during the activity.

In Uzzo Workflow, this artifact is the `scope.md` document associated with the application or one of its domains.

The document provides a persistent representation of the current understanding of the product. Depending on the application and the domain, it may contain:

- **Overall description:** What the application or domain is about.
- **Motivations and goals:** Why it is being built and what it should achieve.
- **Domain concepts:** The vocabulary, entities, and relationships that provide shared context.
- **Capabilities:** What the application or domain is expected to provide.
- **Constraints and assumptions:** Conditions and assumptions that influence the solution.
- **Technical context:** Relevant platforms, technologies, infrastructure, and dependencies.
- **Decisions and rationale:** Important product and technical choices and why they were made.
- **In-scope boundaries:** What is currently intended to be built.
- **Out-of-scope and future enhancements:** What has been excluded or postponed.

This should not become an invitation to produce an exhaustive specification. The scope document should be as concise as possible while preserving the information needed to guide subsequent work.

Its purpose is not to replace User Stories or implementation documentation. It is to provide the shared context that makes those artifacts meaningful.

## How Does Scoping Help Writing User Stories?

Scoping and User Stories address different concerns, but they complement each other.

The scope provides the context from which User Stories can be derived.

Without that context, story writing risks becoming a collection of disconnected feature requests. An AI agent generating stories may invent missing concepts, make inconsistent assumptions, overlook dependencies, or introduce capabilities unrelated to the product's actual goals.

With a shared scope, the agent can generate stories that:

- Address the product's actual goals and motivations.
- Use consistent domain terminology.
- Respect established constraints and decisions.
- Cover the intended capabilities without introducing unrelated functionality.
- Identify missing requirements and questions that need clarification.
- Provide cohesive, independently valuable increments.

The scope also helps avoid duplicating information across stories. Stories should remain focused on individual user needs and their expected outcomes. They should not have to repeat the entire domain model, architectural context, or technical decisions every time those elements are relevant.

This is consistent with the purpose of User Stories in Uzzo Workflow: they are manageable units of product intent, not exhaustive specifications.

There is also a reciprocal relationship between scoping and story writing.

While writing stories, a Product Owner or an AI agent may discover that the scope is incomplete, ambiguous, or based on an incorrect assumption. That discovery should lead back to scoping to clarify the context or reconsider a decision.

The result is a progressively better understanding of both the product and the individual capabilities it should deliver.

## How Does Scoping Help Coding?

The same distinction applies to implementation.

A User Story tells the coding agent what capability it needs to implement, why it matters, and how its expected behaviour will be verified.

But a story deliberately does not contain every piece of information needed to implement that capability.

The coding agent also needs to understand:

- The domain in which the functionality operates.
- The meaning of the concepts used in the story.
- The technical environment and constraints.
- The architectural decisions already made.
- The responsibilities of the domain being modified.
- Which libraries, services, and existing components should be reused.
- What is explicitly outside the intended implementation.

Scoping provides much of this information.

This has several benefits.

**Consistency.** Different stories implemented at different times can follow the same product and architectural decisions.

**Less guesswork.** The agent has fewer opportunities to invent requirements or make assumptions that contradict the product's intent.

**Reduced rework.** Important decisions and constraints are identified before they become embedded in the implementation.

**Better technical autonomy.** The agent can make implementation-level decisions without having to rediscover or second-guess decisions that have already been made.

**Controlled implementation.** The agent understands not only what it should implement but also which adjacent capabilities it should leave alone.

Scoping does not replace the technical analysis performed during coding. It provides the baseline against which that analysis takes place.

The User Story establishes the boundary of the work to be delivered. The scope provides the broader context needed to deliver it consistently.

## Scoping Is Iterative, Not a Phase

There is one final aspect that is particularly important to the way Uzzo Workflow approaches scoping.

Scoping is not a preliminary phase that must be completed before writing User Stories or starting implementation.

Uzzo Workflow deliberately avoids describing scope, story writing, and coding as sequential phases because they are not a fixed progression: first finish scoping, then finish writing stories, and finally implement everything.

Scoping, story writing, and coding are three complementary activities that the Product Owner and AI agents move between as their understanding evolves.

A Product Owner might start by scoping an application or a particular domain, write some User Stories, and begin implementing them. During implementation, an architectural constraint that was not previously considered may emerge. The Product Owner can then return to scoping, clarify the constraint, and update the scope.

Similarly, while writing User Stories, a missing business rule or a dependency between apparently independent capabilities might be discovered. The Product Owner can revisit the scope, update the shared understanding, and refine the stories accordingly.

Even splitting a User Story into smaller increments may reveal that the original scope needs to be reconsidered.

This is why the Uzzo Workflow activities share the same Knowledge Base. The scope, User Stories, and supporting knowledge are not independent documents exchanged between sequential activities. They are connected artifacts that evolve together.

Uzzo Workflow encourages the Product Owner to make enough decisions to move forward responsibly, learn from what is discovered, and incorporate that knowledge into the product context.

## Conclusion: Scope Gives Stories Their Context and Code Their Technical Boundaries

Scoping, User Stories, and coding address different but complementary concerns.

Scoping establishes and maintains the shared understanding of the product: its goals, domain, constraints, decisions, and boundaries. It provides User Stories with the high-level context needed to express meaningful user needs, and coding with the high-level directions needed to implement them consistently.

User Stories translate product intent into manageable units of user value that can be prioritized and delivered incrementally.

Coding turns these intentions into working software, while continuously providing feedback that may challenge or enrich the existing understanding.

These are not sequential phases but iterative activities. What is learned while writing stories or implementing them can lead back to scoping, just as a better understanding of the scope can lead to new or revised stories.

**Scoping provides the context and direction, User Stories make product intent actionable, and coding turns it into reality.**

---

### Keywords

#User Stories, #AI-assisted development, #AI agents, #Domain Knowledge, #Agile, #Uzzo Workflow
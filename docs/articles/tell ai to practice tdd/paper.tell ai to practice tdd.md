---
title: "Tell AI to Practice TDD"
layout: default
nav_order: 4
parent: Articles and Posts
has_children: true
---

# Don't Tell AI to Write Good Quality Code. Tell It to Practice TDD.

How many times have we started working on a specific feature, only to realize afterwards that we had spent twice as much time as expected because we had inadvertently gone off-road? We built something nice, perhaps even something useful, but not something the feature actually required.

Maybe we anticipated a future requirement, introduced a more generic solution than necessary, or decided that while we were touching a particular piece of code, it was a good opportunity to improve a few other things.

We've all been there. And I'm sure the result was technically better than what we originally intended. But it still came at a cost: more code to write, more code to review, more code to test, and more code to maintain.

Now, imagine giving the same task to an LLM.

If anything, the problem can become worse. LLMs are remarkably good at identifying patterns, anticipating possible needs, and producing comprehensive solutions. But unless properly constrained, they tend to widen the scope of the changes they make. What starts as a relatively small feature can quickly turn into an implementation that addresses several problems we never actually asked to solve.

This is not necessarily a failure of the model. It is partly a consequence of how we interact with it: a broad instruction leaves a lot of room for interpretation.

How do we address this?

My answer is surprisingly old-fashioned: Test-Driven Development (TDD).

In the `uzzo-code` skill of [Uzzo Workflow](https://stefanofornari.github.io/uzzo-workflow/), we explicitly instruct the LLM to implement user stories using TDD. Not primarily because we want more test coverage, but because we believe TDD is one of the most effective ways to guide the development of good software.

And this is particularly true when the developer is an LLM.

## TDD is much more than test coverage

When people talk about TDD, the first benefits that usually come to mind are test coverage, regression prevention, and the confidence to refactor code. All very good reasons to practice it.

But I think its most important benefits go much deeper.

TDD is fundamentally a way of organizing the process of problem-solving. By forcing us to work in small increments, each driven by a small, explicit specification, it changes how we approach implementation and design.

The familiar Red-Green-Refactor cycle captures this idea:

- **Red:** Write a test describing one small piece of expected behavior, and see it fail.
- **Green:** Write the simplest possible implementation that makes the test pass.
- **Refactor:** Improve the implementation while keeping the tests green.

This cycle introduces a powerful discipline: solve only the problem currently specified.

It sounds trivial, but it has profound consequences.

**It encourages focus.** Instead of trying to solve an entire problem at once, we concentrate on one small behavior. We don't need to keep the whole problem in our head, and we have a concrete definition of what we are trying to achieve at each step.

**It encourages simplicity.** The Green step explicitly asks us to write the simplest implementation that satisfies the current test. There is no reason to introduce generality, flexibility, or additional functionality that no test requires.

**It encourages better architecture.** Code that is easy to test tends to have clearer responsibilities, more explicit dependencies, and better-defined interfaces. When something is difficult to test, it is often a signal that responsibilities are too tightly coupled or that the design is unnecessarily complicated.

**It encourages incremental design.** Rather than trying to anticipate every possible future requirement, we let the design evolve as new requirements become explicit. Architecture is progressively shaped by actual needs instead of speculation.

Of course, TDD doesn't magically guarantee good design. It is perfectly possible to write tests for poorly designed code. But making testability and small, independently verifiable behaviors part of the development discipline creates strong incentives for better design.

In other words, TDD is not just about verifying code. It is about influencing the code we choose to write.

## AI-generated code: a problem of scope and discipline

These are benefits we have known about for a long time. Experienced developers have learned, sometimes the hard way, that small increments and continuous feedback are effective ways to manage complexity.

Yet, when we start working with AI, we seem tempted to forget some of these lessons.

Perhaps this is because LLMs are so good at producing code that we focus on the impressive amount of work they can accomplish in a single interaction. We give them increasingly elaborate instructions, hoping to make them produce increasingly sophisticated solutions.

But there are at least two problems with this approach.

First, LLMs tend to widen the scope of the changes they make unless explicitly constrained. They may implement anticipated requirements, introduce unnecessary abstractions, or modify code beyond what is needed to satisfy the request.

This is not necessarily a failure of the model. It is partly a consequence of how we interact with it: a broad instruction leaves a lot of room for interpretation.

Second, telling an LLM to write "clean, maintainable, modular, loosely coupled, extensible code" is not particularly effective as a complete solution.

What do these qualities mean in a specific project? How should they be balanced against each other? How much abstraction is enough? When does extensibility become overengineering?

We can certainly provide coding standards and architectural guidelines, and we should. But we cannot realistically expect to solve the problem by continuously adding more instructions to the prompt.

There is a more interesting alternative.

## TDD as a steering mechanism for LLMs

Instead of trying to describe every quality we want in the resulting code, we can constrain the process through which the LLM produces it.

This is where TDD becomes particularly powerful.

A test is a small, explicit, executable specification. It tells the LLM what behavior is required, and it provides immediate feedback on whether the implementation satisfies that requirement.

Rather than asking the LLM to implement an entire feature, we ask it to:

1. Pick one small scenario.
2. Write a test for that scenario.
3. Run the test and verify that it fails.
4. Implement the simplest solution that makes it pass.
5. Introduce another test that requires additional behavior.
6. Generalize the implementation only when the new test demands it.

This changes the nature of the task.

The LLM is no longer free to interpret the entire feature and produce what it considers a comprehensive solution. It must earn every increment of complexity through a test that requires it.

The tests become guardrails that keep implementation aligned with the actual requirements.

This is especially valuable because it reduces the amount of judgment we need to encode in instructions. We don't have to explain in great detail what minimalism means: we tell the LLM not to generalize before a test requires it.

We don't have to repeatedly remind it to stay focused: we give it one small behavior to implement at a time.

We don't have to ask it to avoid speculative functionality: the next test defines when additional functionality is actually needed.

TDD provides a process that naturally encourages many of the qualities we want in the resulting code.

## Why triangulation matters

In the `uzzo-code` skill, we go a little further than the traditional Red-Green-Refactor description.

We explicitly introduce a step called **Triangulate**.

The idea is simple: after making the first test pass, we write a second test that the current implementation cannot satisfy.

Consider a simple example. Suppose the first test requires a function to return `10` for a particular input.

The simplest implementation might simply return the constant `10`.

That's perfectly fine at this point! The first test doesn't require anything more.

Now we introduce a second test, using a different input, for which the expected result is `20`.

The constant implementation fails, so we now have evidence that we need a more general solution. We evolve the implementation just enough to satisfy both tests.

We repeat this process, introducing one differentiating test at a time.

There is an important detail here: if the current implementation already satisfies the second test, we don't need to change it or add redundant tests. We simply move to the next scenario.

Why is this useful?

Because it makes generalization evidence-driven rather than speculative.

LLMs are particularly good at recognizing patterns and extrapolating from them. That is a strength, but in software development it can also lead to premature abstractions and unnecessary complexity.

Triangulation gives the model a very concrete rule: don't generalize because you can imagine a more general solution. Generalize because a new requirement demonstrates that the current solution is insufficient.

This is one of the most important instructions in our coding skill:

> Do not generalize ahead of a test that demands it — an untested generalization is exactly the code TDD exists to avoid writing.

I believe this principle is valuable for both AI and human developers.

## How we apply this in Uzzo Workflow

In Uzzo Workflow, TDD is not an isolated instruction appended to a generic code-generation prompt. It is part of a broader process for implementing user stories.

The `uzzo-code` skill defines a sequence of steps that provides the LLM with context, constraints, and a disciplined implementation process.

Before writing any code, the LLM must:

- Assess the user story against the INVEST principles.
- Stop and propose a breakdown if the story is too large or spans unrelated domains.
- Inspect the codebase and the existing domain specifications.
- Read the project's coding standards and development framework documentation.
- Identify the affected files, modules, and dependencies.
- Produce a concise technical implementation plan.

Only then does the TDD cycle begin.

Once implementation is complete, the skill requires the LLM to run the full test suite, verify the implementation against the acceptance criteria, and check that no out-of-scope functionality has leaked into the solution.

It also keeps track of technical decisions and trade-offs in a `notes.md` file associated with the user story.

This surrounding process matters. TDD works best when the LLM has a good understanding of the project and the problem it is solving. Small implementation increments don't mean ignoring the bigger picture. They mean using that understanding to make small, controlled changes.

The result is a workflow in which product intent is progressively translated into working software:

**User story → Acceptance criteria → Tests → Implementation**

Each step makes the requirements more concrete and the implementation more verifiable.

## Focus on working software, not on describing good code

The broader lesson I take from this is that we should spend less time trying to teach LLMs what good code looks like and more time designing processes that encourage them to produce it.

This is also very much in line with the target audience of Uzzo Workflow: product owners.

Product owners care primarily about working software that delivers value. They are generally less concerned with the intrinsic qualities of the source code, as long as it remains sustainable and can evolve with the product. Developers, on the other hand, often spend considerable time discussing code quality attributes, architectural patterns, and implementation details.

Those things still matter, of course. But in an era where AI can generate and modify code at an unprecedented pace, perhaps we should reconsider where we invest our attention.

Rather than asking AI to write better code through increasingly elaborate instructions, we can ask it to follow a disciplined development process. TDD is one such process: it keeps the implementation focused on actual requirements, encourages simplicity, and lets the design evolve through small, verifiable increments.
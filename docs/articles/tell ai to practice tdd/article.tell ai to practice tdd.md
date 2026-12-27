---
title: "LinkedIn Article"
layout: default
nav_order: 1
parent: "Tell AI to Practice TDD"
grand_parent: Articles and Posts
---

# Don't Tell AI to Write Good Quality Code. Tell It to Practice TDD.

How many times have we started working on a feature, only to spend twice as much time as expected because we went off-road? We anticipated future requirements, introduced unnecessary abstractions, or improved things that weren't part of the original request.

We've all been there. And I'm sure the result was technically better than what we originally intended. But it still came at a cost: more code to write, review, test, and maintain.

Now imagine giving the same task to an LLM.

Most likely, the problem is even worse. LLMs are remarkably good at recognizing patterns and anticipating needs, but unless properly constrained, they tend to widen the scope of their changes. A small feature can quickly become an implementation of several things we never actually asked for.

How do we prevent this?

My answer is surprisingly old-fashioned: **Test-Driven Development (TDD).**

## TDD is more than test coverage

We often associate TDD with regression prevention, test coverage, and confidence when refactoring. But its most interesting benefits go much deeper.

TDD is a way of organizing problem-solving through small increments, each driven by an explicit, executable specification.

The Red-Green-Refactor cycle encourages:

- **Focus:** solve one small behavior at a time.
- **Simplicity:** implement only what the current test requires.
- **Better architecture:** make responsibilities, dependencies, and interfaces easier to test.
- **Incremental design:** let the architecture evolve as requirements become explicit, rather than anticipating every possible future need.

TDD doesn't guarantee good design, but it creates strong incentives for it.

## TDD as a steering mechanism for AI

Instead of trying to explain to an LLM, through increasingly elaborate prompts, what clean, maintainable, modular code should look like, we can constrain the process through which it produces code.

We ask it to:

1. Write one test for a small scenario.
2. Verify that the test fails.
3. Implement the simplest solution that makes it pass.
4. Introduce another test that requires additional behavior.
5. Generalize only when the new test demands it.

The tests become guardrails. The LLM must earn every increment of complexity through an explicit requirement.

This is particularly important because LLMs are very good at generalizing. Sometimes too good.

## The power of triangulation

In the `uzzo-code` skill of [Uzzo Workflow](https://stefanofornari.github.io/uzzo-workflow/), we go one step further and explicitly introduce **Triangulation**.

Suppose the first test requires a function to return `10`. The simplest implementation is simply to return the constant `10`.

That's fine. We don't need anything more yet.

Now introduce a second test, with a different input, expecting `20`. The constant implementation fails, and we now have evidence that a more general solution is needed.

We generalize just enough to satisfy both tests.

If the second test already passes, we don't need to change anything. We move on.

This is a simple but powerful idea: **generalization should be driven by evidence, not speculation.**

As our coding skill puts it:

> Do not generalize ahead of a test that demands it — an untested generalization is exactly the code TDD exists to avoid writing.

## What this means for Uzzo Workflow

TDD is not an isolated instruction in Uzzo. It is part of a broader process for implementing user stories.

Before writing code, the LLM must assess the story's size, inspect the project specifications and coding standards, identify affected components, and produce a technical plan.

After implementation, it must run the full test suite, verify the acceptance criteria, and check that no out-of-scope functionality has leaked into the solution.

The overall chain is:

**User story → Acceptance criteria → Tests → Implementation**

Each step progressively translates product intent into something concrete and verifiable.

## Focus on working software

This is also consistent with the target audience of Uzzo Workflow: product owners.

Product owners care primarily about working software that delivers value. They should care about code quality insofar as it affects the sustainability and evolution of the product. But they don't need to prescribe every architectural quality or implementation detail.

Rather than asking AI to write better code through increasingly elaborate instructions, we can ask it to follow a disciplined process that naturally encourages better code.

TDD is one such process.

And perhaps that's the point: **we don't need to teach AI every quality we want in the code. We need to give it a process that helps produce those qualities while keeping its attention on delivering the right software.**
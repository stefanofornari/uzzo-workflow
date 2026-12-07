---
name: uzzo-kb
description: Manage and structure knowledge base articles across library, project, and user story folders. Use when creating, updating, or organizing markdown documentation, requirements, and user stories.
metadata:
  version: "20261117"
---

# Knowledge Base Management

Standard instructions and guidelines for structuring, organizing, and writing markdown articles within the knowledge base directory structure.

## Knowledge Base Structure

The knowledge base consists of articles written in Markdown, organized into four
primary top-level content directories:

- **`library/`**: General reference information, development practices, programming language guides, frameworks, and standard definitions.
- **`project/`**: Project-specific information such as name, version, summary, team roles/people, timeline, online repositories, and architectural overviews.
- **`skills/`**: Uzzo workflow skills
- **`stories/`**: User stories (implemented, in progress, or planned). Each file represents exactly **one** user story.

### File & Path Rules

- **Four content directories**: Store articles under `library/`, `project/`, `skills/`, or `stories/`; do not place articles directly under the root.
- **Version metadata exception**: The root-level `version.md` is reserved for the
  knowledge base distribution version. It is generated from the
  `uzzo-workflow-kb` Maven artifact version and is metadata, not an article. Do
  not create other root-level files.
- **Subdirectories**: Categorize articles into nested subdirectories under the main folders as appropriate.
- **Full Relative Path References**: Identify and reference articles by their complete relative path (e.g., `stories/auth/US-000101/US-000101.md`).
- **Keywords Requirement**: Every knowledge base article MUST conclude with a
  `### Keywords` section containing relevant search and categorization tags.
  This does not apply to `version.md`, which is metadata.

## Initialization Precondition

Before creating, moving, or updating knowledge base articles, verify that the target knowledge base root `uzz/` exists and has its required layout (`library/`, `project/`, `skills/`, `stories/`).

- **If missing or incomplete:** Follow the **`uzzo-init`** skill first to create or repair the directory skeleton and baseline files (respecting `uzzo-init`'s idempotent and non-destructive rules), then carry out the requested `uzzo-kb` task.
- **If already present:** Skip initialization and apply the `uzzo-kb` rules below directly.

---

## Knowledge Base Version

When asked for the knowledge base version, read `uzz/version.md` and report its
version. This is the version of the shipped knowledge base content, not the
version of the user's project.

---

## User Story Specification (`stories/`)

Each article in `stories/` must contain exactly **one** user story.

For the complete template, field specifications, INVEST principles, identifier format, acceptance criteria rules, and all authoring standards, refer to the shared reference:

→ **[User Story Standard Reference](references/user_story.md)**

### User Stories Scope

The overall scope of the project or of a domain is summarized in a `scope.md` document under `stories/` or the domain's folder.
Unlike `index.md`, which is a structured table of stories, `scope.md` is a descriptive narrative that summarizes the user stories contained in the folder. Its goal is to serve as a first read that gives enough context to understand the domain without having to open each individual story file.
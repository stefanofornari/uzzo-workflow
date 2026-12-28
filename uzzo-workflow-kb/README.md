# Uzzo Workflow Knowledge Base Content

`uzzo-workflow-kb` is a lean artifact that ships the canonical Uzzo knowledge
base content (skills, standards, and seed articles) as classpath resources under
the `uzz/` prefix. It declares no compile or runtime dependencies, so consumers
can initialize a knowledge base programmatically without pulling in the agent
dependencies.

## Maven Dependency

```xml
<dependency>
    <groupId>com.github.stefanofornari</groupId>
    <artifactId>uzzo-workflow-kb</artifactId>
    <version>0.0.3-SNAPSHOT</version>
</dependency>
```

## Content Layout

All content is available as classpath resources under `/uzz/`:

- `uzz/version.md` - knowledge base version, taken from this module's Maven
  version at package time
- `uzz/skills/` - Uzzo workflow skills (reusable agent instructions)
- `uzz/skills/kb/` - knowledge base skill and references (`references/user_story.md`, `references/search.md`)
- `uzz/skills/scope/` - scope authoring skill
- `uzz/skills/story/` - user-story generation skill
- `uzz/skills/code/` - story implementation (TDD) skill
- `uzz/skills/uzzo-init/` - initialization skill and seed templates (`references/templates.md`)

The sources live in this module under `src/main/resources/uzz/`, so the module
is self-contained and can be built independently of the parent repository.

## Usage

Resources can be read directly from the classpath, e.g.
`/uzz/skills/kb/SKILL.md`. Consumers locate content from a known resource and
list it through the location it resolves to (jar or directory).

## Building

```bash
mvn clean compile
```

## License

Apache License 2.0 - see [LICENSE](../LICENSE) for details.

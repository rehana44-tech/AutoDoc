# AutoDoc

**An extensible, multi-language automated project documentation generator.**

AutoDoc is a software tool designed to analyze software projects and automatically generate structured, professional documentation from their source code and project files.

It aims to help developers understand, document, and maintain software projects more efficiently.

## Problem Statement

Software projects often contain many source files, classes, functions, modules, and dependencies. Understanding and documenting these components manually can be time-consuming and difficult, especially as projects grow.

Documentation may also become outdated when developers modify their code without updating the corresponding documents.

AutoDoc aims to address these challenges by automatically analyzing software projects and generating structured documentation from their source code and relevant project files.

## Project Objectives

The main objectives of AutoDoc are:

- To automatically scan software projects and identify their source files.
- To support multiple programming languages through language-specific analyzers.
- To extract important code structures such as classes, methods, functions, and relationships.
- To organize extracted information into a common project model.
- To generate structured and professional software documentation.
- To provide different documentation templates, including academic, technical, and API documentation formats.
- To generate UML diagrams where supported.
- To allow users to export documentation in formats such as Markdown, HTML, and PDF.
## Key Features

AutoDoc is planned to include the following features:

- **Project Input:** Select a project folder or upload a ZIP archive.
- **Multi-language Support:** Analyze projects written in different programming languages.
- **Automatic Code Analysis:** Identify classes, methods, functions, interfaces, and other code structures.
- **Project Structure Analysis:** Examine relationships between different components of a project.
- **Documentation Templates:** Choose from predefined templates or customize documentation sections.
- **UML Diagram Generation:** Generate diagrams to represent supported software structures and relationships.
- **Multiple Export Formats:** Export generated documentation as Markdown, HTML, or PDF.
- **Extensible Architecture:** Allow support for additional programming languages and documentation formats to be added over time.

## Supported Input and Output

### Input

AutoDoc is planned to accept:

- Software project folders from a user's local system.
- ZIP archives containing software projects.

### Output

AutoDoc aims to generate:

- Structured software documentation.
- UML diagrams for supported project structures.
- Documentation in Markdown, HTML, and PDF formats.

The generated documentation will be organized according to the selected documentation template.
## Technology Stack

AutoDoc will be developed using the following technologies:

| Technology | Purpose |
|---|---|
| Java | Core application development |
| Maven | Dependency management and project building |
| JavaParser | Analyzing Java source code |
| JavaFX | Desktop user interface |
| SQLite | Local data storage |
| JDBC | Connecting Java with the database |
| Graphviz | Generating software diagrams |
| JUnit | Testing application components |
| Git and GitHub | Version control and source code hosting |

Additional language-specific parsing tools will be selected to support languages such as Python, C#, JavaScript, and TypeScript.
## Project Status

AutoDoc is currently in its initial development stage.

The project is being developed incrementally, beginning with the core architecture and project scanning functionality. Features such as multi-language code analysis, documentation generation, UML diagrams, and desktop interface integration will be implemented in subsequent development phases.
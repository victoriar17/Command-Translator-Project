
# Windows Command Assistant

A Java-based command assistant that uses a locally hosted AI model through Ollama to translate natural language requests into PowerShell commands.

## Features

- Converts natural language requests into PowerShell commands.
- Uses a local Llama model through the Ollama API.
- Provides command explanations and risk assessments.
- Supports user review before executing generated commands.

## Technologies

- Java
- Ollama
- Llama 3.2
- Jackson
- PowerShell

## Getting Started

### Prerequisites

- Java Development Kit (JDK)
- Maven
- Ollama

### Installation

1. Clone the repository:

   ```bash
   git clone https://github.com/victoriar17/Command-Translator-Project.git
   ```

2. Navigate to the project directory:

   ```bash
   cd "Command Translator Project"
   ```

3. Download the Llama 3.2 model:

   ```bash
   ollama pull llama3.2
   ```

4. Ensure Ollama is running:

   ```text
   ollama serve
   ```

5. Build the project:

   ```bash
   mvn clean compile
   ```

6. Run the Java application.

## Examples

Image Description:

Blue rectangle outlines the inputted natural text request. 

Red rectangle outlines the successfully generated command. 

Green rectangle outlines the request to run the command and its successful execution.
<br><br>

Example 1: Test Connection

<img width="420" height="322" alt="image" src="https://github.com/user-attachments/assets/b928db50-6eaf-46da-adc6-8cf9eae2a4c2" />
 
<br><br>
Example 2: Create a File

<img width="485" height="491" alt="image" src="https://github.com/user-attachments/assets/8ca8fc95-2889-4e4e-b3e2-8cd774682d1d" />




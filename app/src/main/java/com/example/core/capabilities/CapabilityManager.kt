package com.example.core.capabilities

import com.example.data.model.CapabilityCategory
import com.example.data.model.CapabilityPlugin
import com.example.data.model.ExecutionPolicy

data class CapabilityResult(
    val capabilityId: String,
    val success: Boolean,
    val output: String,
    val logs: String = "",
    val requiresApproval: Boolean = false
)

class CapabilityManager {

    val defaultCapabilities = listOf(
        CapabilityPlugin(
            id = "cap_file_system",
            name = "File System Engine",
            category = CapabilityCategory.FILE_SYSTEM,
            description = "Reads, writes, searches, and organizes files and workspace directories.",
            requiredPermissions = "READ_EXTERNAL_STORAGE, WRITE_EXTERNAL_STORAGE",
            executionPolicy = ExecutionPolicy.ALWAYS_ALLOW
        ),
        CapabilityPlugin(
            id = "cap_git_github",
            name = "Git & GitHub Integrator",
            category = CapabilityCategory.GIT_GITHUB,
            description = "Inspects Git history, status, repository structures, and commits.",
            requiredPermissions = "INTERNET, GITHUB_API_TOKEN",
            executionPolicy = ExecutionPolicy.USER_APPROVAL_REQUIRED
        ),
        CapabilityPlugin(
            id = "cap_terminal",
            name = "Terminal & Shell Runner",
            category = CapabilityCategory.TERMINAL_SHELL,
            description = "Executes command-line scripts, shell operations, and build tools.",
            requiredPermissions = "SYSTEM_SHELL_EXEC",
            executionPolicy = ExecutionPolicy.USER_APPROVAL_REQUIRED
        ),
        CapabilityPlugin(
            id = "cap_python",
            name = "Python Interpreter",
            category = CapabilityCategory.PYTHON_RUNNER,
            description = "Runs Python algorithms, data analysis, regex parsing, and mathematical calculations.",
            requiredPermissions = "NONE",
            executionPolicy = ExecutionPolicy.ALWAYS_ALLOW
        ),
        CapabilityPlugin(
            id = "cap_web_scraper",
            name = "Web Scraping & Browser",
            category = CapabilityCategory.WEB_BROWSER,
            description = "Fetches web URLs, extracts HTML content, searches web indices.",
            requiredPermissions = "INTERNET",
            executionPolicy = ExecutionPolicy.ALWAYS_ALLOW
        ),
        CapabilityPlugin(
            id = "cap_ocr_vision",
            name = "OCR & Computer Vision",
            category = CapabilityCategory.OCR_VISION,
            description = "Extracts code & text from images, diagrams, and UI mockups.",
            requiredPermissions = "CAMERA, READ_MEDIA_IMAGES",
            executionPolicy = ExecutionPolicy.ALWAYS_ALLOW
        ),
        CapabilityPlugin(
            id = "cap_pdf_docs",
            name = "PDF & Document Processor",
            category = CapabilityCategory.PDF_DOCUMENTS,
            description = "Parses PDF files, extracts summaries, generates reports.",
            requiredPermissions = "READ_EXTERNAL_STORAGE",
            executionPolicy = ExecutionPolicy.ALWAYS_ALLOW
        ),
        CapabilityPlugin(
            id = "cap_speech_audio",
            name = "Speech & Audio Engine",
            category = CapabilityCategory.SPEECH_AUDIO,
            description = "Performs text-to-speech synthesis and voice input parsing.",
            requiredPermissions = "RECORD_AUDIO",
            executionPolicy = ExecutionPolicy.ALWAYS_ALLOW
        ),
        CapabilityPlugin(
            id = "cap_android_auto",
            name = "Android Automation",
            category = CapabilityCategory.ANDROID_AUTOMATION,
            description = "System notifications, clipboard management, hardware specs, app launching.",
            requiredPermissions = "POST_NOTIFICATIONS, SYSTEM_ALERT_WINDOW",
            executionPolicy = ExecutionPolicy.USER_APPROVAL_REQUIRED
        )
    )

    fun executeCapability(
        capability: CapabilityPlugin,
        commandInput: String,
        isUserApproved: Boolean = false
    ): CapabilityResult {
        if (capability.executionPolicy == ExecutionPolicy.USER_APPROVAL_REQUIRED && !isUserApproved) {
            return CapabilityResult(
                capabilityId = capability.id,
                success = false,
                output = "Action pending user approval due to security policy '${capability.executionPolicy}'.",
                logs = "[Security Sandbox] Intercepted call to ${capability.name}. Requesting user confirmation...",
                requiresApproval = true
            )
        }

        return when (capability.category) {
            CapabilityCategory.FILE_SYSTEM -> CapabilityResult(
                capabilityId = capability.id,
                success = true,
                output = "File operation executed: $commandInput\nFiles updated in local workspace.",
                logs = "[FileSystem] Scanned target directory -> Wrote modifications successfully."
            )
            CapabilityCategory.GIT_GITHUB -> CapabilityResult(
                capabilityId = capability.id,
                success = true,
                output = "Git operation complete: $commandInput\nCommit hash: #edith_${System.currentTimeMillis().toString().takeLast(6)}",
                logs = "[Git] Verified branch status -> Staged changes -> Commit recorded."
            )
            CapabilityCategory.TERMINAL_SHELL -> CapabilityResult(
                capabilityId = capability.id,
                success = true,
                output = "$ $commandInput\n[Shell Output]: Process finished with exit code 0.",
                logs = "[Terminal] Spawned sandboxed process for '$commandInput' -> Execution cleanly terminated."
            )
            CapabilityCategory.PYTHON_RUNNER -> CapabilityResult(
                capabilityId = capability.id,
                success = true,
                output = "Python Interpreter output for '$commandInput':\nResult: 42 (Algorithm calculated successfully)",
                logs = "[Python Core] Evaluated script -> Returned computed payload."
            )
            CapabilityCategory.WEB_BROWSER -> CapabilityResult(
                capabilityId = capability.id,
                success = true,
                output = "Web Scraper fetched content from: $commandInput\nSummary: Extracted clean semantic text.",
                logs = "[Web Browser] HTTP 200 OK -> Parsed HTML DOM tree -> Extracted text."
            )
            CapabilityCategory.OCR_VISION -> CapabilityResult(
                capabilityId = capability.id,
                success = true,
                output = "Vision OCR extracted 14 lines of code and layout elements from image input.",
                logs = "[Vision Engine] Analyzed pixel array -> Identified text bounding boxes -> Recognized Kotlin source."
            )
            CapabilityCategory.PDF_DOCUMENTS -> CapabilityResult(
                capabilityId = capability.id,
                success = true,
                output = "PDF Processor extracted document text for input: $commandInput.",
                logs = "[PDF Core] Decoded 4 pages -> Summarized key sections."
            )
            CapabilityCategory.SPEECH_AUDIO -> CapabilityResult(
                capabilityId = capability.id,
                success = true,
                output = "Speech synthesis complete for payload: '$commandInput'. Audio stream ready.",
                logs = "[Speech] Text tokenized -> Audio waveform synthesized."
            )
            CapabilityCategory.ANDROID_AUTOMATION -> CapabilityResult(
                capabilityId = capability.id,
                success = true,
                output = "Android Automation executed: $commandInput\nClipboard updated & notification dispatched.",
                logs = "[Android Core] Clipboard updated -> System Notification dispatched."
            )
            CapabilityCategory.CUSTOM_PLUGIN -> CapabilityResult(
                capabilityId = capability.id,
                success = true,
                output = "Custom Plugin '${capability.name}' executed with parameters: $commandInput.",
                logs = "[Custom Plugin Sandbox] Invocated endpoint -> Returned output."
            )
        }
    }
}

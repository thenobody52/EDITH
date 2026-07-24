package com.example.core.skills

import com.example.data.model.SkillWorkflow

class SkillManager {

    val defaultPresetSkills = listOf(
        SkillWorkflow(
            id = "skill_repo_audit",
            name = "Repo Architecture Audit",
            description = "Indexes workspace files, generates architecture graph, scans for bugs, and formats a markdown summary.",
            category = "Code Quality",
            requiredCapabilityIds = "cap_file_system,cap_python",
            stepsJson = """
                [
                  {"stepNumber": 1, "title": "Index Workspace Files", "capabilityId": "cap_file_system", "actionCommand": "list_files ."},
                  {"stepNumber": 2, "title": "Analyze Architecture & Dependencies", "capabilityId": "cap_python", "actionCommand": "parse_gradle_tree"},
                  {"stepNumber": 3, "title": "Generate Audit Report", "capabilityId": "cap_file_system", "actionCommand": "write_file AUDIT.md"}
                ]
            """.trimIndent(),
            isPreset = true
        ),
        SkillWorkflow(
            id = "skill_bug_autofix",
            name = "Bug Finder & Auto-Fixer",
            description = "Scans codebase for potential exceptions, runs test suite, suggests fixes, and applies patches.",
            category = "Developer Tools",
            requiredCapabilityIds = "cap_file_system,cap_terminal",
            stepsJson = """
                [
                  {"stepNumber": 1, "title": "Execute Test Suite", "capabilityId": "cap_terminal", "actionCommand": "gradle test"},
                  {"stepNumber": 2, "title": "Analyze Stacktraces & Logs", "capabilityId": "cap_file_system", "actionCommand": "read_file build/reports/tests.txt"},
                  {"stepNumber": 3, "title": "Apply Targeted Fixes", "capabilityId": "cap_file_system", "actionCommand": "apply_code_patch"}
                ]
            """.trimIndent(),
            isPreset = true
        ),
        SkillWorkflow(
            id = "skill_feature_gen",
            name = "Autonomous Feature Generator",
            description = "Deconstructs feature specs into data classes, room schemas, UI composables, and viewmodels.",
            category = "Architecture",
            requiredCapabilityIds = "cap_file_system,cap_git_github",
            stepsJson = """
                [
                  {"stepNumber": 1, "title": "Generate Data Models & Room DAOs", "capabilityId": "cap_file_system", "actionCommand": "create_models"},
                  {"stepNumber": 2, "title": "Generate ViewModels & Core State", "capabilityId": "cap_file_system", "actionCommand": "create_viewmodels"},
                  {"stepNumber": 3, "title": "Generate Jetpack Compose Views", "capabilityId": "cap_file_system", "actionCommand": "create_ui_screens"}
                ]
            """.trimIndent(),
            isPreset = true
        ),
        SkillWorkflow(
            id = "skill_daily_briefing",
            name = "Daily OS Briefing & Digest",
            description = "Gathers system notifications, project tasks, memory notes, and summarizes daily action items.",
            category = "Productivity",
            requiredCapabilityIds = "cap_android_auto,cap_pdf_docs",
            stepsJson = """
                [
                  {"stepNumber": 1, "title": "Collect System Notifications & Notes", "capabilityId": "cap_android_auto", "actionCommand": "read_notifications"},
                  {"stepNumber": 2, "title": "Synthesize Daily Briefing", "capabilityId": "cap_pdf_docs", "actionCommand": "format_briefing"}
                ]
            """.trimIndent(),
            isPreset = true
        )
    )
}

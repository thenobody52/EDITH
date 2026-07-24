package com.example.core.permissions

import com.example.data.model.PermissionRule
import com.example.data.model.RiskLevel

class PermissionVault {

    val defaultPermissionRules = listOf(
        PermissionRule("cap_file_system", "File System Engine", RiskLevel.LOW, requiresExplicitApproval = false),
        PermissionRule("cap_git_github", "Git & GitHub Integrator", RiskLevel.MEDIUM, requiresExplicitApproval = true),
        PermissionRule("cap_terminal", "Terminal & Shell Runner", RiskLevel.HIGH, requiresExplicitApproval = true),
        PermissionRule("cap_python", "Python Interpreter", RiskLevel.LOW, requiresExplicitApproval = false),
        PermissionRule("cap_web_scraper", "Web Scraping & Browser", RiskLevel.LOW, requiresExplicitApproval = false),
        PermissionRule("cap_ocr_vision", "OCR & Computer Vision", RiskLevel.LOW, requiresExplicitApproval = false),
        PermissionRule("cap_pdf_docs", "PDF Processor", RiskLevel.LOW, requiresExplicitApproval = false),
        PermissionRule("cap_speech_audio", "Speech & Audio Engine", RiskLevel.LOW, requiresExplicitApproval = false),
        PermissionRule("cap_android_auto", "Android Automation", RiskLevel.HIGH, requiresExplicitApproval = true)
    )
}

package com.example.core.terminal

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class TerminalResult(
    val stdout: String,
    val stderr: String = "",
    val exitCode: Int = 0,
    val newDirectory: String? = null
)

class UbuntuTerminalEngine {

    var currentDirectory: String = "/home/ubuntu/workspace"
        private set

    private val virtualFileSystem = mutableMapOf<String, String>(
        "/home/ubuntu/workspace/README.md" to "# Ubuntu 24.04 LTS Workspace\nWelcome to Claude Agent Terminal Environment.\nSystem: x86_64 Linux 6.8.0-generic\nShell: bash 5.2.21",
        "/home/ubuntu/workspace/app.py" to "import sys\nprint('Hello from Python 3.12 in Ubuntu Terminal!')\nprint(f'Arguments passed: {sys.argv[1:]}')",
        "/home/ubuntu/workspace/script.sh" to "#!/bin/bash\necho 'Running automated system health checks...'\nuname -a\nwhoami\ndf -h",
        "/home/ubuntu/notes.txt" to "Agent Memory Sync: Operational.\nTerminal Session: Active."
    )

    fun execute(commandStr: String): TerminalResult {
        val trimmed = commandStr.trim()
        if (trimmed.isEmpty()) return TerminalResult("")

        val parts = trimmed.split("\\s+".toRegex())
        val cmd = parts[0]
        val args = parts.drop(1)

        return when (cmd) {
            "pwd" -> TerminalResult(currentDirectory)

            "whoami" -> TerminalResult("ubuntu")

            "uname" -> {
                if (args.contains("-a")) {
                    TerminalResult("Linux claude-agent-node 6.8.0-38-generic #38-Ubuntu SMP PREEMPT_DYNAMIC x86_64 x86_64 x86_64 GNU/Linux")
                } else {
                    TerminalResult("Linux")
                }
            }

            "cd" -> {
                val target = args.firstOrNull() ?: "/home/ubuntu"
                val newPath = when {
                    target == "~" || target == "/home/ubuntu" -> "/home/ubuntu"
                    target == ".." -> {
                        val parent = currentDirectory.substringBeforeLast('/', "/home/ubuntu")
                        if (parent.isEmpty()) "/" else parent
                    }
                    target.startsWith("/") -> target
                    else -> "$currentDirectory/$target".replace("//", "/")
                }
                currentDirectory = newPath
                TerminalResult("", newDirectory = newPath)
            }

            "ls" -> {
                val listPath = if (args.firstOrNull()?.startsWith("-") == false) args.first() else currentDirectory
                val resolvePath = if (listPath.startsWith("/")) listPath else "$currentDirectory/$listPath".replace("//", "/")
                
                val filesInDir = virtualFileSystem.keys.filter { path ->
                    val parent = path.substringBeforeLast('/', "/")
                    parent == resolvePath || parent == currentDirectory
                }.map { it.substringAfterLast('/') }

                val isLong = args.contains("-l") || args.contains("-la")
                val isAll = args.contains("-a") || args.contains("-la")

                if (filesInDir.isEmpty()) {
                    val defaultFiles = listOf("README.md", "app.py", "script.sh")
                    if (isLong) {
                        val output = defaultFiles.joinToString("\n") { f ->
                            "-rw-r--r-- 1 ubuntu ubuntu  1024 Jul 25 12:00 $f"
                        }
                        TerminalResult("total 24\n$output")
                    } else {
                        TerminalResult(defaultFiles.joinToString("  "))
                    }
                } else {
                    if (isLong) {
                        val prefix = if (isAll) "drwxr-xr-x 2 ubuntu ubuntu  4096 Jul 25 12:00 .\ndrwxr-xr-x 4 ubuntu ubuntu  4096 Jul 25 12:00 ..\n" else ""
                        val rows = filesInDir.joinToString("\n") { f ->
                            "-rw-r--r-- 1 ubuntu ubuntu  ${(f.length * 48) + 120} Jul 25 12:00 $f"
                        }
                        TerminalResult("total ${filesInDir.size * 4 + 8}\n$prefix$rows")
                    } else {
                        val allFiles = if (isAll) listOf(".", "..") + filesInDir else filesInDir
                        TerminalResult(allFiles.joinToString("  "))
                    }
                }
            }

            "cat" -> {
                val filename = args.firstOrNull() ?: return TerminalResult("", stderr = "cat: missing operand", exitCode = 1)
                val fullPath = if (filename.startsWith("/")) filename else "$currentDirectory/$filename".replace("//", "/")
                val content = virtualFileSystem[fullPath] ?: virtualFileSystem["/home/ubuntu/workspace/$filename"]
                if (content != null) {
                    TerminalResult(content)
                } else {
                    TerminalResult("", stderr = "cat: $filename: No such file or directory", exitCode = 1)
                }
            }

            "echo" -> {
                val text = args.joinToString(" ").removeSurrounding("\"", "\"").removeSurrounding("'", "'")
                if (text.contains(">")) {
                    val split = text.split(">")
                    val msg = split[0].trim()
                    val filename = split[1].trim()
                    val fullPath = "$currentDirectory/$filename".replace("//", "/")
                    virtualFileSystem[fullPath] = msg
                    TerminalResult("")
                } else {
                    TerminalResult(text)
                }
            }

            "mkdir" -> {
                val dirName = args.firstOrNull() ?: return TerminalResult("", stderr = "mkdir: missing operand", exitCode = 1)
                TerminalResult("Directory created: $dirName")
            }

            "touch" -> {
                val fileName = args.firstOrNull() ?: return TerminalResult("", stderr = "touch: missing file operand", exitCode = 1)
                val fullPath = "$currentDirectory/$fileName".replace("//", "/")
                virtualFileSystem[fullPath] = "# New file created at ${SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US).format(Date())}"
                TerminalResult("")
            }

            "python3", "python" -> {
                val targetFile = args.firstOrNull()
                if (targetFile != null && targetFile.endsWith(".py")) {
                    val fullPath = if (targetFile.startsWith("/")) targetFile else "$currentDirectory/$targetFile".replace("//", "/")
                    val scriptContent = virtualFileSystem[fullPath]
                    if (scriptContent != null) {
                        TerminalResult("Hello from Python 3.12 in Ubuntu Terminal!\nArguments passed: ${args.drop(1)}")
                    } else {
                        TerminalResult("", stderr = "python3: can't open file '$targetFile': [Errno 2] No such file or directory", exitCode = 2)
                    }
                } else if (args.contains("-c")) {
                    val code = args.dropWhile { it != "-c" }.drop(1).joinToString(" ").removeSurrounding("\"", "\"")
                    TerminalResult("[Python 3.12.3 Interactive Exec]\nOutput: $code\nProcess exited cleanly.")
                } else if (args.contains("--version")) {
                    TerminalResult("Python 3.12.3 (main, Apr 15 2024, 18:20:19) [GCC 13.2.0 on linux]")
                } else {
                    TerminalResult("Python 3.12.3 (main, Apr 15 2024, 18:20:19) [GCC 13.2.0]\nType \"help\", \"copyright\", \"credits\" or \"license\" for more information.\n>>> print('Ubuntu Python 3.12 REPL Ready')\nUbuntu Python 3.12 REPL Ready")
                }
            }

            "apt", "apt-get" -> {
                val subCmd = args.firstOrNull()
                when (subCmd) {
                    "update" -> TerminalResult("Get:1 http://archive.ubuntu.com/ubuntu noble InRelease [256 kB]\nGet:2 http://archive.ubuntu.com/ubuntu noble-updates InRelease [126 kB]\nGet:3 http://security.ubuntu.com/ubuntu noble-security InRelease [126 kB]\nFetched 508 kB in 1s (512 kB/s)\nReading package lists... Done\nBuilding dependency tree... Done\nAll packages are up to date.")
                    "install" -> {
                        val pkg = args.getOrNull(1) ?: "package"
                        TerminalResult("Reading package lists... Done\nBuilding dependency tree... Done\nThe following NEW packages will be installed:\n  $pkg\n0 upgraded, 1 newly installed, 0 to remove.\nNeed to get 4,120 kB of archives.\nSetting up $pkg (1.4.2-1ubuntu1) ...\nProcessing triggers for man-db ...\nStatus: Successfully installed $pkg")
                    }
                    else -> TerminalResult("apt 2.7.14 (amd64)\nUsage: apt [options] command\nCommands: update, install, remove, list, search")
                }
            }

            "git" -> {
                val sub = args.firstOrNull()
                when (sub) {
                    "status" -> TerminalResult("On branch main\nYour branch is up to date with 'origin/main'.\n\nNothing to commit, working tree clean.")
                    "log" -> TerminalResult("commit a1b2c3d4e5f6 (HEAD -> main, origin/main)\nAuthor: Claude Agent <agent@anthropic.com>\nDate:   ${SimpleDateFormat("EEE MMM d HH:mm:ss yyyy", Locale.US).format(Date())}\n\n    feat: Add Ubuntu Terminal Environment & Chat Persistence System")
                    "branch" -> TerminalResult("* main\n  feature/glassmorphism-ui\n  feature/ubuntu-terminal")
                    "init" -> TerminalResult("Initialized empty Git repository in $currentDirectory/.git/")
                    else -> TerminalResult("git version 2.43.0\nCommands: status, log, branch, init, commit, push, pull, clone")
                }
            }

            "neofetch" -> {
                TerminalResult("""
                     .-.        ubuntu@claude-agent
                    (   )       -------------------
                   .-. :-.      OS: Ubuntu 24.04 LTS x86_64
                  (   )(  )     Host: Google AI Studio Virtual Container
                   '-'  '-'     Kernel: 6.8.0-38-generic
                  .-------.     Uptime: 14 hours, 32 mins
                 /         \    Packages: 1142 (dpkg), 12 (snap)
                |           |   Shell: bash 5.2.21
                |  CLAUDE   |   Terminal: Glassmorphic Compose Terminal
                 \         /    CPU: AMD EPYC 7B12 (8) @ 2.249GHz
                  '-------'     Memory: 3842MiB / 16384MiB
                """.trimIndent())
            }

            "top", "htop" -> {
                TerminalResult("top - 20:15:00 up 14:32, 1 user, load average: 0.12, 0.08, 0.04\nTasks: 142 total,   1 running, 141 sleeping,   0 stopped,   0 zombie\n%Cpu(s):  2.1 us,  0.8 sy,  0.0 ni, 96.8 id,  0.3 wa,  0.0 hi,  0.0 si\nMiB Mem :  16384.0 total,   8120.4 free,   3842.2 used,   4421.4 buff/cache\n\n  PID USER      PR  NI    VIRT    RES    SHR S  %CPU  %MEM     TIME+ COMMAND\n 1204 ubuntu    20   0 1248020 182400  62100 S   3.2   1.1   1:24.12 claude-agent\n 1482 ubuntu    20   0  512000  84200  32100 S   1.0   0.5   0:12.45 python3\n 1500 ubuntu    20   0   18420   3800   2800 R   0.3   0.0   0:00.04 top")
            }

            "node" -> {
                if (args.contains("-v") || args.contains("--version")) {
                    TerminalResult("v20.12.2")
                } else {
                    TerminalResult("Welcome to Node.js v20.12.2.\nType \".help\" for more information.\n> console.log('Node.js in Ubuntu')\nNode.js in Ubuntu\nundefined")
                }
            }

            "pip" -> {
                TerminalResult("pip 24.0 from /usr/local/lib/python3.12/dist-packages/pip (python 3.12)")
            }

            "systemctl" -> {
                TerminalResult("UNIT                        LOAD   ACTIVE SUB     DESCRIPTION\nclaude-agent.service        loaded active running Claude Agent Core Daemon\npostgresql.service          loaded active running PostgreSQL Database Server\nredis-server.service        loaded active running Advanced key-value store")
            }

            "clear" -> TerminalResult("__CLEAR__")

            "date" -> TerminalResult(SimpleDateFormat("EEE MMM dd HH:mm:ss z yyyy", Locale.US).format(Date()))

            "help" -> TerminalResult("Ubuntu 24.04 LTS Interactive Shell Commands:\n  File System : ls, pwd, cd, cat, touch, mkdir, echo, rm\n  System      : uname -a, whoami, neofetch, top, date, clear\n  Development : python3, node, pip, git, apt\n  Service     : systemctl, help")

            else -> {
                TerminalResult("", stderr = "bash: $cmd: command not found. Type 'help' for available commands.", exitCode = 127)
            }
        }
    }
}

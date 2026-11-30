import java.io.File

plugins {
    java
    application
}

group = "me.remix"
version = "1.0.0"

// JDK 8 定位顺序：-Pjdk8=<path> > 环境变量 JAVA8_HOME > 本机历史默认路径 > 当前 JVM
val jdk8Home: File = run {
    val candidates = listOfNotNull(
        (project.findProperty("jdk8") as String?)?.let(::File),
        System.getenv("JAVA8_HOME")?.let(::File),
        File("C:/Users/winxp/.jdks/temurin-1.8.0_482")
    )
    candidates.firstOrNull { File(it, "bin/javac.exe").isFile || File(it, "bin/javac").isFile }
        ?: File(System.getProperty("java.home"))
}
logger.lifecycle("using JDK8: ${jdk8Home.absolutePath}")

java {
    sourceCompatibility = JavaVersion.VERSION_1_8
    targetCompatibility = JavaVersion.VERSION_1_8
}

dependencies {
    implementation(fileTree(mapOf("dir" to "libs", "include" to listOf("*.jar"))))
}

application {
    mainClass.set("Start")
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    options.isFork = true
    options.forkOptions.javaHome = jdk8Home
    options.forkOptions.memoryMaximumSize = "4g"
    options.compilerArgs.addAll(listOf("-XDignore.symbol.file", "-nowarn", "-Xmaxerrs", "2000"))
}

tasks.named<JavaExec>("run") {
    val runDir = file("run")
    val nativesDir = file("natives")
    doFirst {
        runDir.mkdirs()
        File(runDir, "logs").mkdirs()
    }
    executable(File(jdk8Home, "bin/java.exe").absolutePath)
    workingDir = runDir
    jvmArgs(
        "-Xverify:all",
        "-Xmx2G",
        "-Djava.library.path=${nativesDir.absolutePath}"
    )
}

tasks.named<Jar>("jar") {
    manifest {
        attributes(mapOf("Main-Class" to "net.minecraft.client.main.Main"))
    }
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
}

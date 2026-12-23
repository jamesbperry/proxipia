# Sourced by the scripts in this folder: finds a JDK when JAVA_HOME is not set.
if [ -z "${JAVA_HOME:-}" ]; then
    brew_jdk=/opt/homebrew/opt/openjdk/libexec/openjdk.jdk/Contents/Home
    if [ -x "$brew_jdk/bin/java" ]; then export JAVA_HOME="$brew_jdk"; fi
fi

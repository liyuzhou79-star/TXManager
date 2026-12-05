# Project specific ProGuard rules. v0.1.0 has no reflection or
# native entry points, so nothing needs keeping beyond the defaults.

# v0.1.1: keep R8 shrinking and dead-code removal, but do not
# obfuscate names. A crash stack with shortened class names is
# unreadable, and the next crash report would be useless.
# (NDPlayer does the same with -dontobfuscate.)
-dontobfuscate

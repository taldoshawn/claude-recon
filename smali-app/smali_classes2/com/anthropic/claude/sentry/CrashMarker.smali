.class public final Lcom/anthropic/claude/sentry/CrashMarker;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/ct;


# virtual methods
.method public final F(Lio/sentry/SentryOptions;)V
    .locals 4

    new-instance v3, Ljava/io/File;

    invoke-virtual {p1}, Lio/sentry/SentryOptions;->getCacheDirPath()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-direct {v3, p1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-static {}, Ljava/lang/Thread;->getDefaultUncaughtExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;

    move-result-object v0

    if-nez v0, :cond_1

    :cond_0
    return-void

    :cond_1
    new-instance v1, Lj07/p;

    const/4 v2, 0x0

    invoke-direct {v1, v3, v0, v2}, Lj07/p;-><init>(Ljava/lang/Object;Ljava/lang/Thread$UncaughtExceptionHandler;B)V

    invoke-static {v1}, Ljava/lang/Thread;->setDefaultUncaughtExceptionHandler(Ljava/lang/Thread$UncaughtExceptionHandler;)V

    return-void
.end method

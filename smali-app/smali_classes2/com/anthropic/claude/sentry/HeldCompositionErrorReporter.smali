.class public final Lcom/anthropic/claude/sentry/HeldCompositionErrorReporter;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/ct;


# instance fields
.field public final CF:Lp69/b;


# direct methods
.method public constructor <init>()V
    .locals 1

    sget-object v0, Lj07/x;->CF:Lj07/x;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/sentry/HeldCompositionErrorReporter;->CF:Lp69/b;

    return-void
.end method


# virtual methods
.method public final F(Lio/sentry/SentryOptions;)V
    .locals 3

    invoke-static {}, Ljava/lang/Thread;->getDefaultUncaughtExceptionHandler()Ljava/lang/Thread$UncaughtExceptionHandler;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    new-instance v1, Lj07/p;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v0, v2}, Lj07/p;-><init>(Ljava/lang/Object;Ljava/lang/Thread$UncaughtExceptionHandler;B)V

    invoke-static {v1}, Ljava/lang/Thread;->setDefaultUncaughtExceptionHandler(Ljava/lang/Thread$UncaughtExceptionHandler;)V

    return-void
.end method

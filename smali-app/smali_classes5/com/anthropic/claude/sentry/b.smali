.class public final synthetic Lcom/anthropic/claude/sentry/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Lp77/c;

    check-cast p2, Ljava/lang/Throwable;

    new-instance v0, Lcom/anthropic/claude/sentry/HeldCompositionError;

    invoke-static {p1}, Lk30/b;->V(Lp77/c;)Ljava/lang/String;

    move-result-object v1

    const-string v2, " (message removed)"

    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v0
.end method

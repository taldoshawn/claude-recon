.class public final synthetic Lcom/anthropic/claude/artifact/frame/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Ljava/lang/Throwable;

    instance-of v0, p1, Lcom/anthropic/claude/artifact/frame/OwnArtifactPages$TimedOut;

    if-nez v0, :cond_0

    invoke-static {p1}, Lg59/q;->Q(Ljava/lang/Throwable;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    :cond_0
    const/4 v1, 0x1

    :cond_1
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

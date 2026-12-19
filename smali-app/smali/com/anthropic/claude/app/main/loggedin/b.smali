.class public abstract Lcom/anthropic/claude/app/main/loggedin/b;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;Lg66/b4;)V
    .locals 1

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    iget-object v0, p1, Lg66/b4;->B:Ljava/lang/String;

    :cond_0
    invoke-interface {p0, v0}, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;->WS(Ljava/lang/String;)V

    return-void
.end method

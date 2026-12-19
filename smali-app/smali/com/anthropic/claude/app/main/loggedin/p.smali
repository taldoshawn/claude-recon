.class public abstract Lcom/anthropic/claude/app/main/loggedin/p;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lg16/b2;)Z
    .locals 3

    const-class v0, Lg66/bg;

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lg66/bg;

    if-eqz v2, :cond_0

    const-class v0, Lg21/k;

    invoke-virtual {p0, v0, v1}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg21/k;

    if-nez v0, :cond_1

    :cond_0
    return v1

    :cond_1
    new-instance v1, Ld37/f9;

    invoke-direct {v1, v0}, Ld37/f9;-><init>(Lg21/k;)V

    invoke-static {v2, v1}, Lcom/anthropic/claude/app/main/loggedin/p;->C(Lg66/bg;Ld37/f9;)Z

    move-result v0

    return v0
.end method

.method public static final C(Lg66/bg;Ld37/f9;)Z
    .locals 1

    invoke-static {p0, p1}, Lcom/anthropic/claude/app/main/loggedin/n;->B(Lg66/bg;Ld37/f9;)Lcom/anthropic/claude/app/main/loggedin/LoggedInScreens;

    move-result-object p0

    sget-object v0, Lcom/anthropic/claude/app/main/loggedin/LoggedInScreens$ClaudeApp;->INSTANCE:Lcom/anthropic/claude/app/main/loggedin/LoggedInScreens$ClaudeApp;

    invoke-static {p0, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    return v0
.end method

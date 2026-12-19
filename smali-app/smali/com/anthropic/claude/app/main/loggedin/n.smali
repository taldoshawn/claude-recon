.class public final Lcom/anthropic/claude/app/main/loggedin/n;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public static B(Lg66/bg;Ld37/f9;)Lcom/anthropic/claude/app/main/loggedin/LoggedInScreens;
    .locals 1

    invoke-static {p0, p1}, Lcom/anthropic/claude/app/main/loggedin/n;->C(Lg66/bg;Ld37/f9;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/app/main/loggedin/LoggedInScreens$Onboarding;->INSTANCE:Lcom/anthropic/claude/app/main/loggedin/LoggedInScreens$Onboarding;

    return-object v0

    :cond_0
    invoke-virtual {p0}, Lg66/bg;->F()Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Lcom/anthropic/claude/app/main/loggedin/LoggedInScreens$AccountVerification;->INSTANCE:Lcom/anthropic/claude/app/main/loggedin/LoggedInScreens$AccountVerification;

    return-object v0

    :cond_1
    invoke-virtual {p0}, Lg66/bg;->C()Z

    move-result p0

    if-nez p0, :cond_2

    iget-object p1, p1, Ld37/f9;->B:Lg21/k;

    sget-object v0, Ld38/t;->C:Ld38/t;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ld38/t;->J()Lg21/n;

    move-result-object v0

    invoke-static {p1, v0}, Lg21/p;->N(Lg21/r;Lg21/n;)Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object v0, Lcom/anthropic/claude/app/main/loggedin/LoggedInScreens$AgeVerification;->INSTANCE:Lcom/anthropic/claude/app/main/loggedin/LoggedInScreens$AgeVerification;

    return-object v0

    :cond_2
    sget-object v0, Lcom/anthropic/claude/app/main/loggedin/LoggedInScreens$ClaudeApp;->INSTANCE:Lcom/anthropic/claude/app/main/loggedin/LoggedInScreens$ClaudeApp;

    return-object v0
.end method

.method public static C(Lg66/bg;Ld37/f9;)Z
    .locals 1

    iget-object p1, p1, Ld37/f9;->B:Lg21/k;

    sget-object v0, Ld38/t;->C:Ld38/t;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ld38/t;->B1()Lg21/n;

    move-result-object v0

    invoke-static {p1, v0}, Lg21/p;->C(Lg21/r;Lg21/n;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Lg66/bg;->B:Lg67/h;

    invoke-virtual {p0}, Lg67/h;->G()Lc78/j;

    move-result-object v0

    iget-boolean v0, v0, Lc78/j;->M:Z

    xor-int/lit8 v0, v0, 0x1

    return v0

    :cond_0
    iget-object p0, p0, Lg66/bg;->K:Lh9/b3;

    invoke-virtual {p0}, Lh9/b3;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

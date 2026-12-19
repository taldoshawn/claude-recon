.class public final Lcom/anthropic/claude/app/main/m;
.super Lg51/l;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public final synthetic CF:Lh9/c6;

.field public final synthetic CG:Lcom/anthropic/claude/app/main/MainAppScreens;

.field public final synthetic CH:Lp90/b8;

.field public final synthetic CJ:Lh9/c6;


# direct methods
.method public constructor <init>(Lh9/c6;Lcom/anthropic/claude/app/main/MainAppScreens;Lp90/b8;Lh9/c6;Lp58/f;)V
    .locals 1

    iput-object p1, p0, Lcom/anthropic/claude/app/main/m;->CF:Lh9/c6;

    iput-object p2, p0, Lcom/anthropic/claude/app/main/m;->CG:Lcom/anthropic/claude/app/main/MainAppScreens;

    iput-object p3, p0, Lcom/anthropic/claude/app/main/m;->CH:Lp90/b8;

    iput-object p4, p0, Lcom/anthropic/claude/app/main/m;->CJ:Lh9/c6;

    const/4 v0, 0x2

    invoke-direct {p0, v0, p5}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lp58/f;)Lp58/f;
    .locals 6

    new-instance v0, Lcom/anthropic/claude/app/main/m;

    iget-object v3, p0, Lcom/anthropic/claude/app/main/m;->CH:Lp90/b8;

    iget-object v4, p0, Lcom/anthropic/claude/app/main/m;->CJ:Lh9/c6;

    iget-object v1, p0, Lcom/anthropic/claude/app/main/m;->CF:Lh9/c6;

    iget-object v2, p0, Lcom/anthropic/claude/app/main/m;->CG:Lcom/anthropic/claude/app/main/MainAppScreens;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lcom/anthropic/claude/app/main/m;-><init>(Lh9/c6;Lcom/anthropic/claude/app/main/MainAppScreens;Lp90/b8;Lh9/c6;Lp58/f;)V

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/app/main/m;->CJ:Lh9/c6;

    invoke-interface {v0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    sget-object v4, Lp51/b2;->B:Lp51/b2;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/app/main/m;->CF:Lh9/c6;

    invoke-interface {v0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/anthropic/claude/app/main/j;

    if-nez v3, :cond_1

    :cond_0
    return-object v4

    :cond_1
    const/4 v2, 0x0

    invoke-interface {v0, v2}, Lh9/c6;->setValue(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/app/main/m;->CG:Lcom/anthropic/claude/app/main/MainAppScreens;

    check-cast v0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    iget-object v1, v3, Lcom/anthropic/claude/app/main/j;->B:Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    invoke-static {v0, v1}, Lcom/anthropic/claude/app/main/r;->N(Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;)Z

    move-result v0

    if-eqz v0, :cond_2

    new-instance v0, Ld37/h4;

    const/16 v1, 0xc

    invoke-direct {v0, v3, v1}, Ld37/h4;-><init>(Ljava/lang/Object;B)V

    iget-object p0, p0, Lcom/anthropic/claude/app/main/m;->CH:Lp90/b8;

    const/4 v1, 0x4

    const/4 v3, 0x1

    invoke-static {p0, v2, v1, v0, v3}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    return-object v4

    :cond_2
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    new-array v0, v2, [Lg59/b2;

    const-string v1, "Log"

    const-string v2, "Add account: the window came back on another route, so the added account is kept without asking"

    invoke-static {v2, v0, v1}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    iget-object v0, v3, Lcom/anthropic/claude/app/main/j;->C:Ld47/bs;

    invoke-virtual {v0}, Ld47/bs;->invoke()Ljava/lang/Object;

    return-object v4
.end method

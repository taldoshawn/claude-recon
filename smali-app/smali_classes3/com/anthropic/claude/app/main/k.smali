.class public final Lcom/anthropic/claude/app/main/k;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CH:Z

.field public final synthetic CJ:Li36/b7;

.field public final synthetic CK:Lcom/anthropic/claude/app/main/MainAppScreens;


# direct methods
.method public constructor <init>(Li36/b7;Lcom/anthropic/claude/app/main/MainAppScreens;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/app/main/k;->CJ:Li36/b7;

    iput-object p2, p0, Lcom/anthropic/claude/app/main/k;->CK:Lcom/anthropic/claude/app/main/MainAppScreens;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/app/main/k;->CH:Z

    sget-object v3, Lp51/b2;->B:Lp51/b2;

    if-nez v0, :cond_1

    iget-object v0, p0, Lcom/anthropic/claude/app/main/k;->CK:Lcom/anthropic/claude/app/main/MainAppScreens;

    check-cast v0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    iget-object v0, v0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->B:Ljava/lang/String;

    const/4 v1, 0x1

    iput-boolean v1, p0, Lcom/anthropic/claude/app/main/k;->CH:Z

    iget-object v1, p0, Lcom/anthropic/claude/app/main/k;->CJ:Li36/b7;

    iget-object v2, v1, Li36/b7;->H:Lg12/j;

    invoke-interface {v2}, Lg12/j;->C()Lp90/b4;

    move-result-object v2

    new-instance v4, Li36/b5;

    const/4 v5, 0x0

    invoke-direct {v4, v1, v0, v5}, Li36/b5;-><init>(Li36/b7;Ljava/lang/String;B)V

    invoke-static {v2, v4, p0}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-eq v0, v1, :cond_0

    move-object v0, v3

    :cond_0
    if-ne v0, v1, :cond_1

    return-object v1

    :cond_1
    return-object v3
.end method

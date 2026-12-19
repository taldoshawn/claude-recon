.class public final Lcom/anthropic/claude/login/d;
.super Lg51/l;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public CF:Z

.field public final synthetic CG:Lh75/m3;

.field public final synthetic CH:Lcom/anthropic/claude/login/LoginScreens;

.field public final synthetic CJ:Lp69/g;


# direct methods
.method public constructor <init>(Lh75/m3;Lcom/anthropic/claude/login/LoginScreens;Lp69/g;Lp58/f;)V
    .locals 1

    iput-object p1, p0, Lcom/anthropic/claude/login/d;->CG:Lh75/m3;

    iput-object p2, p0, Lcom/anthropic/claude/login/d;->CH:Lcom/anthropic/claude/login/LoginScreens;

    iput-object p3, p0, Lcom/anthropic/claude/login/d;->CJ:Lp69/g;

    const/4 v0, 0x1

    invoke-direct {p0, v0, p4}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final create(Lp58/f;)Lp58/f;
    .locals 3

    new-instance v0, Lcom/anthropic/claude/login/d;

    iget-object v1, p0, Lcom/anthropic/claude/login/d;->CH:Lcom/anthropic/claude/login/LoginScreens;

    iget-object v2, p0, Lcom/anthropic/claude/login/d;->CJ:Lp69/g;

    iget-object p0, p0, Lcom/anthropic/claude/login/d;->CG:Lh75/m3;

    invoke-direct {v0, p0, v1, v2, p1}, Lcom/anthropic/claude/login/d;-><init>(Lh75/m3;Lcom/anthropic/claude/login/LoginScreens;Lp69/g;Lp58/f;)V

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/login/d;->CF:Z

    iget-object v3, p0, Lcom/anthropic/claude/login/d;->CH:Lcom/anthropic/claude/login/LoginScreens;

    if-nez v0, :cond_0

    move-object v0, v3

    check-cast v0, Lcom/anthropic/claude/login/LoginScreens$MagicLinkSent;

    iget-object v0, v0, Lcom/anthropic/claude/login/LoginScreens$MagicLinkSent;->B:Lh75/gv;

    iget-object v0, v0, Lh75/gv;->B:Ljava/lang/String;

    const/4 v1, 0x1

    iput-boolean v1, p0, Lcom/anthropic/claude/login/d;->CF:Z

    new-instance v1, Lh34/jl;

    iget-object v2, p0, Lcom/anthropic/claude/login/d;->CG:Lh75/m3;

    const/4 v4, 0x5

    invoke-direct {v1, v2, p0, v4}, Lh34/jl;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v2, v0, v1}, Lh75/m3;->PF(Ljava/lang/String;Lh34/jl;)Ljava/lang/Object;

    move-result-object p1

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne p1, v0, :cond_0

    return-object v0

    :cond_0
    check-cast p1, Ld27/g;

    if-eqz p1, :cond_2

    instance-of v0, p1, Ld27/f;

    if-eqz v0, :cond_1

    move-object v0, p1

    check-cast v0, Ld27/f;

    iget-object v0, v0, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v0, Ld06/b8;

    check-cast v3, Lcom/anthropic/claude/login/LoginScreens$MagicLinkSent;

    iget-object v4, v3, Lcom/anthropic/claude/login/LoginScreens$MagicLinkSent;->B:Lh75/gv;

    invoke-virtual {v0}, Ld06/b8;->B39()Ljava/lang/Integer;

    move-result-object v5

    iget-object v1, v4, Lh75/gv;->B:Ljava/lang/String;

    iget-object v2, v4, Lh75/gv;->C:Ljava/lang/Integer;

    iget-object v3, v4, Lh75/gv;->D:Ld06/j;

    iget-boolean v4, v4, Lh75/gv;->F:Z

    new-instance v0, Lh75/gv;

    invoke-direct/range {v0 .. v5}, Lh75/gv;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ld06/j;ZLjava/lang/Integer;)V

    iget-object p0, p0, Lcom/anthropic/claude/login/d;->CJ:Lp69/g;

    invoke-interface {p0, v0}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    return-object p1

    :cond_2
    invoke-static {}, Lo80/k;->X()V

    const/4 v0, 0x0

    return-object v0
.end method

.class public final Lcom/anthropic/claude/login/b;
.super Lg51/l;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CF:Z

.field public final synthetic CG:Lcom/anthropic/claude/login/g;

.field public final synthetic CH:Lh75/hc;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/login/g;Lh75/hc;Lp58/f;)V
    .locals 1

    iput-object p1, p0, Lcom/anthropic/claude/login/b;->CG:Lcom/anthropic/claude/login/g;

    iput-object p2, p0, Lcom/anthropic/claude/login/b;->CH:Lh75/hc;

    const/4 v0, 0x2

    invoke-direct {p0, v0, p3}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lp58/f;)Lp58/f;
    .locals 2

    new-instance v0, Lcom/anthropic/claude/login/b;

    iget-object v1, p0, Lcom/anthropic/claude/login/b;->CG:Lcom/anthropic/claude/login/g;

    iget-object p0, p0, Lcom/anthropic/claude/login/b;->CH:Lh75/hc;

    invoke-direct {v0, v1, p0, p2}, Lcom/anthropic/claude/login/b;-><init>(Lcom/anthropic/claude/login/g;Lh75/hc;Lp58/f;)V

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/login/b;->CF:Z

    sget-object v3, Lp51/b2;->B:Lp51/b2;

    if-nez v0, :cond_1

    new-instance v0, Lh75/df;

    iget-object v1, p0, Lcom/anthropic/claude/login/b;->CG:Lcom/anthropic/claude/login/g;

    const/16 v2, 0x8

    invoke-direct {v0, v1, v2}, Lh75/df;-><init>(Lcom/anthropic/claude/login/g;B)V

    invoke-static {v0}, Lh9/j;->BX(Lp69/b;)Lp93/cg;

    move-result-object v6

    new-instance v4, Ld48/w;

    const/16 v0, 0x13

    const/4 v1, 0x2

    const/4 v2, 0x0

    invoke-direct {v4, v0, v1, v2}, Ld48/w;-><init>(BILp58/f;)V

    new-instance v5, Lg4/j;

    iget-object v0, p0, Lcom/anthropic/claude/login/b;->CH:Lh75/hc;

    const/16 v1, 0xb

    invoke-direct {v5, v0, v1}, Lg4/j;-><init>(Ljava/lang/Object;B)V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/anthropic/claude/login/b;->CF:Z

    new-instance v0, Lp70/b2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, Lc69/j;

    const/16 v2, 0x11

    invoke-direct {v1, v0, v5, v4, v2}, Lc69/j;-><init>(Ljava/lang/Object;Lp93/q;Ljava/lang/Object;B)V

    invoke-virtual {v6, v1, p0}, Lp93/cg;->B(Lp93/q;Lp58/f;)Ljava/lang/Object;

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

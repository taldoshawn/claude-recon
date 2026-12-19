.class public final Lcom/anthropic/claude/app/b2;
.super Lg51/l;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CF:Z

.field public final synthetic CG:Lp93/p;

.field public final synthetic CH:Lh9/c6;

.field public final synthetic CJ:Lj29/c;

.field public final synthetic CK:Lh9/c6;

.field public final synthetic CL:Lp69/j;

.field public final synthetic CM:Lh9/c6;


# direct methods
.method public constructor <init>(Lp93/p;Lh9/c6;Lj29/c;Lh9/c6;Lp69/j;Lh9/c6;Lp58/f;)V
    .locals 1

    iput-object p1, p0, Lcom/anthropic/claude/app/b2;->CG:Lp93/p;

    iput-object p2, p0, Lcom/anthropic/claude/app/b2;->CH:Lh9/c6;

    iput-object p3, p0, Lcom/anthropic/claude/app/b2;->CJ:Lj29/c;

    iput-object p4, p0, Lcom/anthropic/claude/app/b2;->CK:Lh9/c6;

    iput-object p5, p0, Lcom/anthropic/claude/app/b2;->CL:Lp69/j;

    iput-object p6, p0, Lcom/anthropic/claude/app/b2;->CM:Lh9/c6;

    const/4 v0, 0x2

    invoke-direct {p0, v0, p7}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lp58/f;)Lp58/f;
    .locals 8

    new-instance v0, Lcom/anthropic/claude/app/b2;

    iget-object v5, p0, Lcom/anthropic/claude/app/b2;->CL:Lp69/j;

    iget-object v6, p0, Lcom/anthropic/claude/app/b2;->CM:Lh9/c6;

    iget-object v1, p0, Lcom/anthropic/claude/app/b2;->CG:Lp93/p;

    iget-object v2, p0, Lcom/anthropic/claude/app/b2;->CH:Lh9/c6;

    iget-object v3, p0, Lcom/anthropic/claude/app/b2;->CJ:Lj29/c;

    iget-object v4, p0, Lcom/anthropic/claude/app/b2;->CK:Lh9/c6;

    move-object v7, p2

    invoke-direct/range {v0 .. v7}, Lcom/anthropic/claude/app/b2;-><init>(Lp93/p;Lh9/c6;Lj29/c;Lh9/c6;Lp69/j;Lh9/c6;Lp58/f;)V

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/app/b2;->CF:Z

    if-nez v0, :cond_0

    new-instance v0, Lcom/anthropic/claude/app/b1;

    iget-object v4, p0, Lcom/anthropic/claude/app/b2;->CL:Lp69/j;

    iget-object v5, p0, Lcom/anthropic/claude/app/b2;->CM:Lh9/c6;

    iget-object v1, p0, Lcom/anthropic/claude/app/b2;->CH:Lh9/c6;

    iget-object v2, p0, Lcom/anthropic/claude/app/b2;->CJ:Lj29/c;

    iget-object v3, p0, Lcom/anthropic/claude/app/b2;->CK:Lh9/c6;

    invoke-direct/range {v0 .. v5}, Lcom/anthropic/claude/app/b1;-><init>(Lh9/c6;Lj29/c;Lh9/c6;Lp69/j;Lh9/c6;)V

    const/4 v1, 0x1

    iput-boolean v1, p0, Lcom/anthropic/claude/app/b2;->CF:Z

    iget-object v1, p0, Lcom/anthropic/claude/app/b2;->CG:Lp93/p;

    invoke-interface {v1, v0, p0}, Lp93/p;->B(Lp93/q;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_0

    return-object v1

    :cond_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

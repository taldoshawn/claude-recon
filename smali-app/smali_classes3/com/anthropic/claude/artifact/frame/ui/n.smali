.class public final Lcom/anthropic/claude/artifact/frame/ui/n;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CH:Z

.field public final synthetic CJ:Lh14/h3;

.field public final synthetic CK:Lcom/anthropic/claude/artifact/frame/ui/q;

.field public final synthetic CL:Ld64/df;

.field public final synthetic CM:Ld69/fq;


# direct methods
.method public constructor <init>(Lh14/h3;Lcom/anthropic/claude/artifact/frame/ui/q;Ld64/df;Ld69/fq;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/artifact/frame/ui/n;->CJ:Lh14/h3;

    iput-object p2, p0, Lcom/anthropic/claude/artifact/frame/ui/n;->CK:Lcom/anthropic/claude/artifact/frame/ui/q;

    iput-object p3, p0, Lcom/anthropic/claude/artifact/frame/ui/n;->CL:Ld64/df;

    iput-object p4, p0, Lcom/anthropic/claude/artifact/frame/ui/n;->CM:Ld69/fq;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/artifact/frame/ui/n;->CH:Z

    iget-object v4, p0, Lcom/anthropic/claude/artifact/frame/ui/n;->CL:Ld64/df;

    if-nez v0, :cond_3

    iget-object v5, p0, Lcom/anthropic/claude/artifact/frame/ui/n;->CJ:Lh14/h3;

    invoke-virtual {v5}, Lh14/h3;->Q()Z

    move-result v0

    iget-object v3, p0, Lcom/anthropic/claude/artifact/frame/ui/n;->CK:Lcom/anthropic/claude/artifact/frame/ui/q;

    const/4 v6, 0x1

    if-eqz v0, :cond_2

    sget-object v0, Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$ArtifactComments;->CH:Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$ArtifactComments;

    invoke-virtual {v5, v0}, Lh14/h3;->X(Ljava/lang/Object;)V

    iget-object v0, v3, Lcom/anthropic/claude/artifact/frame/ui/q;->CG:Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination;

    iget-object v1, v3, Lcom/anthropic/claude/artifact/frame/ui/q;->CF:Ld64/df;

    if-eq v1, v4, :cond_0

    const/4 v0, 0x0

    :cond_0
    if-eqz v0, :cond_1

    invoke-virtual {v5, v0}, Lh14/h3;->X(Ljava/lang/Object;)V

    :cond_1
    iget-object v0, v3, Lcom/anthropic/claude/artifact/frame/ui/q;->CF:Ld64/df;

    if-ne v0, v4, :cond_2

    iput-boolean v6, v3, Lcom/anthropic/claude/artifact/frame/ui/q;->CH:Z

    :cond_2
    new-instance v0, Lcom/anthropic/claude/artifact/frame/ui/k;

    invoke-direct {v0, v5}, Lcom/anthropic/claude/artifact/frame/ui/k;-><init>(Lh14/h3;)V

    invoke-static {v0}, Lh9/j;->BX(Lp69/b;)Lp93/cg;

    move-result-object v0

    new-instance v1, Lcom/anthropic/claude/artifact/frame/ui/l;

    const/4 v2, 0x0

    const/4 v5, 0x2

    invoke-direct {v1, v5, v2}, Lp60/l;-><init>(ILp58/f;)V

    new-instance v2, Lp93/b5;

    invoke-direct {v2, v0, v1, v5}, Lp93/b5;-><init>(Lp93/p;Lp69/j;B)V

    new-instance v0, Lcom/anthropic/claude/artifact/frame/ui/m;

    invoke-direct {v0, v3, v4}, Lcom/anthropic/claude/artifact/frame/ui/m;-><init>(Lcom/anthropic/claude/artifact/frame/ui/q;Ld64/df;)V

    iput-boolean v6, p0, Lcom/anthropic/claude/artifact/frame/ui/n;->CH:Z

    invoke-virtual {v2, v0, p0}, Lp93/b5;->B(Lp93/q;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_3

    return-object v1

    :cond_3
    iget-object p0, p0, Lcom/anthropic/claude/artifact/frame/ui/n;->CM:Ld69/fq;

    invoke-virtual {p0, v4}, Ld69/fq;->P(Ld64/dg;)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

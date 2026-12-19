.class public final synthetic Lcom/anthropic/claude/artifact/frame/ui/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/k;


# instance fields
.field public final synthetic CF:Ld69/fq;

.field public final synthetic CG:Ld64/df;

.field public final synthetic CH:Lp69/b;

.field public final synthetic CJ:Lp69/b;

.field public final synthetic CK:Lh9/c6;

.field public final synthetic CL:Lh9/c6;


# direct methods
.method public synthetic constructor <init>(Ld69/fq;Ld64/df;Lp69/b;Lp69/b;Lh9/c6;Lh9/c6;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/artifact/frame/ui/d;->CF:Ld69/fq;

    iput-object p2, p0, Lcom/anthropic/claude/artifact/frame/ui/d;->CG:Ld64/df;

    iput-object p3, p0, Lcom/anthropic/claude/artifact/frame/ui/d;->CH:Lp69/b;

    iput-object p4, p0, Lcom/anthropic/claude/artifact/frame/ui/d;->CJ:Lp69/b;

    iput-object p5, p0, Lcom/anthropic/claude/artifact/frame/ui/d;->CK:Lh9/c6;

    iput-object p6, p0, Lcom/anthropic/claude/artifact/frame/ui/d;->CL:Lh9/c6;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    check-cast p1, Lh14/fw;

    check-cast p2, Lh9/m;

    check-cast p3, Ljava/lang/Integer;

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-static {p2, p1, v0, v0}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v6

    invoke-static {p2, v6}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p2}, Lf89/t;->BD(Lh9/m;)Z

    move-result v7

    check-cast p2, Lh9/bf;

    iget-object v1, p0, Lcom/anthropic/claude/artifact/frame/ui/d;->CF:Ld69/fq;

    invoke-virtual {p2, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    iget-object v2, p0, Lcom/anthropic/claude/artifact/frame/ui/d;->CG:Ld64/df;

    invoke-virtual {p2, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v0, v3

    iget-object v3, p0, Lcom/anthropic/claude/artifact/frame/ui/d;->CH:Lp69/b;

    invoke-virtual {p2, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v0, v4

    iget-object v4, p0, Lcom/anthropic/claude/artifact/frame/ui/d;->CJ:Lp69/b;

    invoke-virtual {p2, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v5

    or-int v8, v0, v5

    new-instance v0, Lc18/t;

    const/16 v5, 0x14

    invoke-direct/range {v0 .. v5}, Lc18/t;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {p2, v8, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    const/4 v2, 0x0

    invoke-static {v0, v7, p2, v2, v2}, Lf93/h;->B(Lp69/b;ZLh9/m;II)V

    iget-object v0, p0, Lcom/anthropic/claude/artifact/frame/ui/d;->CK:Lh9/c6;

    invoke-interface {v0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination;

    const v1, -0x706d8ac7

    invoke-virtual {p2, v1, v0}, Lh9/bf;->C8(ILjava/lang/Object;)V

    iget-object p0, p0, Lcom/anthropic/claude/artifact/frame/ui/d;->CL:Lh9/c6;

    invoke-interface {p0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh14/d9;

    iget-object v0, v0, Lh14/d9;->K6:Lp69/k;

    and-int/lit8 v1, v6, 0xe

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v0, p1, p2, v1}, Lp69/k;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p2, v2}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_0
    check-cast p2, Lh9/bf;

    invoke-virtual {p2}, Lh9/bf;->C4()V

    :goto_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

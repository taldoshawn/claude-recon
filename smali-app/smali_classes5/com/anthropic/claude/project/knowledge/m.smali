.class public final Lcom/anthropic/claude/project/knowledge/m;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CH:Z

.field public final synthetic CJ:Lh35/d5;

.field public final synthetic CK:Lh0/jh;


# direct methods
.method public constructor <init>(Lh35/d5;Lh0/jh;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/project/knowledge/m;->CJ:Lh35/d5;

    iput-object p2, p0, Lcom/anthropic/claude/project/knowledge/m;->CK:Lh0/jh;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/project/knowledge/m;->CH:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/project/knowledge/m;->CJ:Lh35/d5;

    iget-object v0, v0, Lh35/d5;->CH:Lh35/cx;

    iget-object v0, v0, Lh35/cx;->D:Lp93/b5;

    new-instance v1, Le00/cd;

    iget-object v2, p0, Lcom/anthropic/claude/project/knowledge/m;->CK:Lh0/jh;

    const/16 v3, 0x9

    invoke-direct {v1, v2, v3}, Le00/cd;-><init>(Lh0/jh;B)V

    const/4 v2, 0x1

    iput-boolean v2, p0, Lcom/anthropic/claude/project/knowledge/m;->CH:Z

    invoke-virtual {v0, v1, p0}, Lp93/b5;->B(Lp93/q;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_0

    return-object v1

    :cond_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.class public final Lcom/anthropic/claude/project/knowledge/j;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public CH:Z

.field public final synthetic CJ:Li79/b7;

.field public final synthetic CK:Lg36/r;


# direct methods
.method public constructor <init>(Li79/b7;Lg36/r;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/project/knowledge/j;->CJ:Li79/b7;

    iput-object p2, p0, Lcom/anthropic/claude/project/knowledge/j;->CK:Lg36/r;

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/project/knowledge/j;->CH:Z

    sget-object v8, Lp51/b2;->B:Lp51/b2;

    if-nez v0, :cond_2

    const/4 v3, 0x1

    iput-boolean v3, p0, Lcom/anthropic/claude/project/knowledge/j;->CH:Z

    iget-object v2, p0, Lcom/anthropic/claude/project/knowledge/j;->CJ:Li79/b7;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v9, p0, Lcom/anthropic/claude/project/knowledge/j;->CK:Lg36/r;

    invoke-static {v9}, Lg36/s;->G(Lg36/r;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, v2, Li79/b7;->CK:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Li79/bh;

    instance-of v1, v1, Li79/b8;

    if-eqz v1, :cond_0

    sget-object v1, Li79/bb;->CH:Li79/bb;

    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    iget-object v0, v2, Lg06/t;->CF:Lp90/b8;

    new-instance v1, Lf36/g9;

    const/16 v4, 0x12

    invoke-direct {v1, v2, v3, v4}, Lf36/g9;-><init>(Lg06/t;ZB)V

    const/4 v3, 0x0

    const/4 v4, 0x3

    invoke-static {v0, v3, v3, v1, v4}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v0

    iput-object v0, v2, Li79/b7;->CM:Lp90/cx;

    :cond_0
    new-instance v10, Lc26/b5;

    const/16 v0, 0xd

    invoke-direct {v10, v0}, Lc26/b5;-><init>(B)V

    new-instance v11, Lf84/cm;

    const/16 v0, 0x1d

    invoke-direct {v11, v2, v0}, Lf84/cm;-><init>(Ljava/lang/Object;B)V

    new-instance v0, Li75/cf;

    const-string v4, ""

    const-string v5, "bd93b868d299"

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x7

    invoke-direct/range {v0 .. v7}, Li75/cf;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-static {v9, v10, v11, v0, p0}, Lg36/s;->J(Lg36/r;Lp69/b;Lp69/g;Lp69/b;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-eq v0, v1, :cond_1

    move-object v0, v8

    :cond_1
    if-ne v0, v1, :cond_2

    return-object v1

    :cond_2
    return-object v8
.end method

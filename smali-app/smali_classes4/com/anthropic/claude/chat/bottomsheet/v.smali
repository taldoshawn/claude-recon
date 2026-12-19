.class public final Lcom/anthropic/claude/chat/bottomsheet/v;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CH:Z

.field public final synthetic CJ:Ld77/m;

.field public final synthetic CK:Ld98/bg6;


# direct methods
.method public constructor <init>(Ld77/m;Ld98/bg6;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/v;->CJ:Ld77/m;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/v;->CK:Ld98/bg6;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/chat/bottomsheet/v;->CH:Z

    sget-object v5, Lp51/b2;->B:Lp51/b2;

    if-eqz v0, :cond_0

    return-object v5

    :cond_0
    iget-object v2, p0, Lcom/anthropic/claude/chat/bottomsheet/v;->CJ:Ld77/m;

    instance-of v0, v2, Ld77/m$b;

    if-eqz v0, :cond_1

    check-cast v2, Ld77/m$b;

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    :goto_0
    if-eqz v2, :cond_7

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/v;->CK:Ld98/bg6;

    iget-object v6, v0, Ld98/bg6;->D:Le64/w;

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/anthropic/claude/chat/bottomsheet/v;->CH:Z

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v3, v2, Ld77/m$b;->B:Ld73/h;

    instance-of v0, v3, Ld73/b5;

    const/4 v4, 0x0

    if-eqz v0, :cond_2

    move-object v4, v3

    check-cast v4, Ld73/b5;

    :cond_2
    if-eqz v4, :cond_3

    iget-object v0, v2, Ld77/m$b;->D:Ld77/dw;

    sget-object v1, Ld77/dw;->CG:Ld77/dw;

    if-ne v0, v1, :cond_4

    :cond_3
    const/4 v4, 0x0

    :cond_4
    iget-object v0, v6, Le64/w;->LB:Le92/l;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3}, Ld98/n;->B(Ld73/h;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_5

    iget-object v0, v0, Le92/l;->P:Ljava/lang/Object;

    check-cast v0, Lh9/cj;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    :cond_5
    new-instance v0, Le64/l;

    invoke-direct {v0, v4, v6, v3}, Le64/l;-><init>(Ld73/b5;Le64/w;Ld73/h;)V

    invoke-static {v0, p0}, Lp90/b9;->T(Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-eq v0, v1, :cond_6

    move-object v0, v5

    :cond_6
    if-ne v0, v1, :cond_7

    return-object v1

    :cond_7
    return-object v5
.end method

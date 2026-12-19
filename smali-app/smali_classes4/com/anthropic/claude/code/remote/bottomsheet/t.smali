.class public final Lcom/anthropic/claude/code/remote/bottomsheet/t;
.super Lg51/g;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CJ:Z

.field public final synthetic CK:Lf33/v6;

.field public final synthetic CL:Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination;

.field public final synthetic CM:Lh14/h3;

.field public final synthetic CN:Lg3/w;

.field public final synthetic CP:Le6/b8;

.field public final synthetic JX:Lh9/c6;

.field public final synthetic JZ:Lf34/p;


# direct methods
.method public constructor <init>(Lf33/v6;Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination;Lh14/h3;Lg3/w;Le6/b8;Lh9/c6;Lf34/p;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/bottomsheet/t;->CK:Lf33/v6;

    iput-object p2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/t;->CL:Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination;

    iput-object p3, p0, Lcom/anthropic/claude/code/remote/bottomsheet/t;->CM:Lh14/h3;

    iput-object p4, p0, Lcom/anthropic/claude/code/remote/bottomsheet/t;->CN:Lg3/w;

    iput-object p5, p0, Lcom/anthropic/claude/code/remote/bottomsheet/t;->CP:Le6/b8;

    iput-object p6, p0, Lcom/anthropic/claude/code/remote/bottomsheet/t;->JX:Lh9/c6;

    iput-object p7, p0, Lcom/anthropic/claude/code/remote/bottomsheet/t;->JZ:Lf34/p;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    iget-object v10, p0, Lg51/g;->CH:Ljava/lang/Object;

    check-cast v10, Lp90/b8;

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/t;->CJ:Z

    sget-object v7, Lp51/b2;->B:Lp51/b2;

    if-eqz v0, :cond_0

    return-object v7

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/t;->CK:Lf33/v6;

    iget-object v8, v0, Lf33/v6;->B0:Lf33/ts;

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/t;->CL:Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination;

    check-cast v0, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$BranchSelection;

    iget-object v6, v0, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$BranchSelection;->B:Ljava/lang/String;

    invoke-virtual {v8, v6}, Lf33/ts;->F(Ljava/lang/String;)Lj18/bp2;

    move-result-object v9

    if-nez v9, :cond_1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/t;->CM:Lh14/h3;

    invoke-virtual {p0}, Lh14/h3;->V()V

    return-object v7

    :cond_1
    iget-object v0, v9, Lj18/bp2;->D:Ljava/lang/Long;

    const/4 v13, 0x0

    if-eqz v0, :cond_6

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v11

    iget-object v0, v8, Lf33/ts;->B:Lf33/bt4;

    iget-object p1, v0, Lf33/bt4;->F:Lj4/x;

    invoke-virtual {p1}, Lj4/x;->listIterator()Ljava/util/ListIterator;

    move-result-object v4

    const/4 v3, 0x0

    :goto_0
    move-object v0, v4

    check-cast v0, Lj4/b6;

    invoke-virtual {v0}, Lj4/b6;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-virtual {v0}, Lj4/b6;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf16/d12;

    iget-object v0, v0, Lf16/d12;->B:Lj18/w5;

    invoke-static {v0}, Lf16/c56;->C4(Lj18/w5;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_2
    const/4 v3, -0x1

    :cond_3
    if-ltz v3, :cond_6

    invoke-virtual {p1, v3}, Lj4/x;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lf16/d12;

    iget-object v0, v4, Lf16/d12;->B:Lj18/w5;

    iget-object v1, v0, Lj18/w5;->H:Ljava/lang/Long;

    if-nez v1, :cond_6

    invoke-static {v0}, Lj18/w5;->B38(Lj18/w5;)Lj18/w5;

    move-result-object v5

    iget-object v0, v4, Lf16/d12;->B:Lj18/w5;

    iget-object v0, v0, Lj18/w5;->G:Ljava/lang/String;

    iput-object v0, v5, Lj18/w5;->G:Ljava/lang/String;

    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, v5, Lj18/w5;->H:Ljava/lang/Long;

    iget-object v0, v4, Lf16/d12;->B:Lj18/w5;

    iget-object v0, v0, Lj18/w5;->J:Ljava/lang/Long;

    iput-object v0, v5, Lj18/w5;->J:Ljava/lang/Long;

    invoke-static {v5}, Lf16/c56;->C4(Lj18/w5;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-static {}, Lj4/s;->K()Lj4/l;

    move-result-object v0

    instance-of v1, v0, Lj4/f;

    if-eqz v1, :cond_4

    check-cast v0, Lj4/f;

    goto :goto_1

    :cond_4
    const/4 v0, 0x0

    :goto_1
    if-eqz v0, :cond_5

    invoke-virtual {v0, v13, v13}, Lj4/f;->B9(Lp69/g;Lp69/g;)Lj4/f;

    move-result-object v6

    if-eqz v6, :cond_5

    :try_start_0
    invoke-virtual {v6}, Lj4/l;->N()Lj4/l;

    move-result-object v11
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-virtual {p1, v3}, Lj4/x;->remove(I)Ljava/lang/Object;

    const/4 v0, 0x6

    invoke-static {v4, v5, v13, v13, v0}, Lf16/d12;->B38(Lf16/d12;Lj18/w5;Ljava/lang/String;ZI)Lf16/d12;

    move-result-object v0

    invoke-virtual {p1, v3, v0}, Lj4/x;->add(ILjava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-static {v11}, Lj4/l;->W(Lj4/l;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-static {v6}, Ld98/fq;->Z(Lj4/f;)V

    goto :goto_3

    :catchall_0
    move-exception v0

    goto :goto_2

    :catchall_1
    move-exception v0

    :try_start_3
    invoke-static {v11}, Lj4/l;->W(Lj4/l;)V

    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_2
    :try_start_4
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :catchall_2
    move-exception v0

    invoke-virtual {v6}, Lj4/f;->D()V

    throw v0

    :cond_5
    const-string v0, "Cannot create a mutable snapshot of a read-only snapshot"

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    return-object v13

    :cond_6
    :goto_3
    iget-object v0, v8, Lf33/ts;->F:Lf34/p;

    invoke-virtual {v0, v9}, Lf34/p;->P(Lj18/bp2;)V

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/t;->JX:Lh9/c6;

    invoke-interface {v0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_7

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/t;->CN:Lg3/w;

    invoke-virtual {v0}, Lg3/w;->G()Lg3/m;

    move-result-object v0

    iget-object v0, v0, Lg3/m;->CH:Ljava/lang/CharSequence;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_8

    :cond_7
    const/4 v0, 0x0

    :cond_8
    new-instance v1, Lf19/h;

    iget-object v2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/t;->JZ:Lf34/p;

    const/4 v3, 0x2

    invoke-direct {v1, v2, v0, v3}, Lf19/h;-><init>(Lf34/p;Ljava/lang/String;B)V

    const/4 v0, 0x1

    const/4 v2, 0x4

    invoke-static {v10, v13, v2, v1, v0}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    iput-object v13, p0, Lg51/g;->CH:Ljava/lang/Object;

    iput-boolean v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/t;->CJ:Z

    sget-object v0, Le6/b8;->B5:Lj3/n;

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/t;->CP:Le6/b8;

    invoke-virtual {v0, v13, v13, p0}, Le6/b8;->B1(IILp58/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_9

    return-object v1

    :cond_9
    return-object v7
.end method

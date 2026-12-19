.class public final Lcom/anthropic/claude/code/remote/bottomsheet/g;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public final synthetic CH:Lf16/p6;

.field public final synthetic CJ:Lg32/j;


# direct methods
.method public constructor <init>(Lf16/p6;Lg32/j;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/bottomsheet/g;->CH:Lf16/p6;

    iput-object p2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/g;->CJ:Lg32/j;

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/g;->CJ:Lg32/j;

    check-cast v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ModelSelection;

    iget-object v6, v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ModelSelection;->JX:Lc70/j5;

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/g;->CH:Lf16/p6;

    iget-object v8, p0, Lf16/p6;->L0:Lc68/b1;

    iget-object v7, p0, Lf16/p6;->Z7:Lf33/tf;

    iget-object v0, p0, Lf16/p6;->B07:Lb01/c;

    invoke-virtual {v0}, Lb01/c;->B1()V

    invoke-virtual {p0}, Lf16/p6;->B88()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {p0}, Lf16/p6;->B33()Z

    move-result v9

    new-instance v0, Lc70/fl;

    invoke-virtual {p0}, Lf16/p6;->S6()Lc70/kb;

    move-result-object v1

    invoke-virtual {p0}, Lf16/p6;->S5()Lc70/k7;

    move-result-object v3

    invoke-virtual {p0}, Lf16/p6;->X4()Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_0

    const/4 v4, 0x0

    :cond_0
    const/4 v5, 0x0

    if-eqz v9, :cond_2

    invoke-virtual {v7}, Lf33/tf;->B3()Lf33/dj5;

    move-result-object v2

    const/4 v5, 0x1

    if-nez v2, :cond_1

    const/4 v5, 0x0

    :cond_1
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    :cond_2
    const/4 v2, 0x1

    invoke-direct/range {v0 .. v6}, Lc70/fl;-><init>(Lc70/kb;ZLc70/k7;Ljava/lang/String;Ljava/lang/Boolean;Lc70/j5;)V

    invoke-static {v8, v0}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    if-eqz v9, :cond_6

    invoke-virtual {v7}, Lf33/tf;->B9()V

    goto :goto_0

    :cond_3
    new-instance v0, Lc70/fl;

    invoke-virtual {p0}, Lf16/p6;->RH()Lc70/kb;

    move-result-object v1

    invoke-virtual {p0}, Lf16/p6;->BM8()Lf33/z5;

    move-result-object v2

    instance-of v2, v2, Lf33/z2;

    xor-int/lit8 v2, v2, 0x1

    invoke-virtual {p0}, Lf16/p6;->S5()Lc70/k7;

    move-result-object v3

    invoke-virtual {p0}, Lf16/p6;->X4()Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_4

    const/4 v4, 0x0

    :cond_4
    invoke-virtual {v7}, Lf33/tf;->B3()Lf33/dj5;

    move-result-object v5

    const/4 v9, 0x1

    if-nez v5, :cond_5

    const/4 v9, 0x0

    :cond_5
    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    invoke-direct/range {v0 .. v6}, Lc70/fl;-><init>(Lc70/kb;ZLc70/k7;Ljava/lang/String;Ljava/lang/Boolean;Lc70/j5;)V

    invoke-static {v8, v0}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    invoke-virtual {v7}, Lf33/tf;->B9()V

    :cond_6
    :goto_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

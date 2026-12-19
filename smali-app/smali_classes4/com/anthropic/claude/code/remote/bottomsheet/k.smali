.class public final Lcom/anthropic/claude/code/remote/bottomsheet/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg82/p;


# instance fields
.field public final synthetic CF:Lf16/p6;

.field public final synthetic CG:Lh14/h3;

.field public final synthetic CH:Ljava/lang/String;

.field public final synthetic CJ:Lf33/lp;


# direct methods
.method public constructor <init>(Lf16/p6;Lh14/h3;Ljava/lang/String;Lf33/lp;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/bottomsheet/k;->CF:Lf16/p6;

    iput-object p2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/k;->CG:Lh14/h3;

    iput-object p3, p0, Lcom/anthropic/claude/code/remote/bottomsheet/k;->CH:Ljava/lang/String;

    iput-object p4, p0, Lcom/anthropic/claude/code/remote/bottomsheet/k;->CJ:Lf33/lp;

    return-void
.end method


# virtual methods
.method public final WP(Lh9/m;I)V
    .locals 10

    .line 1
    check-cast p1, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x339c4331

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p1, p0, p2, p2}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p1, v0}, Lg51/d;->J9(Ljava/lang/Object;I)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_4

    .line 18
    .line 19
    iget-object v2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/k;->CF:Lf16/p6;

    .line 20
    .line 21
    iget-object v0, v2, Lf16/p6;->B54:Lf33/nq;

    .line 22
    .line 23
    invoke-virtual {v0}, Lf33/nq;->S()Lf33/nw;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    const/4 v1, 0x0

    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    iget-object v1, v0, Lf33/nw;->B:Lj18/bp2;

    .line 31
    .line 32
    :cond_0
    invoke-virtual {v2}, Lf16/p6;->ZM()Lj18/d59;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    invoke-static {v1, v0}, Lf33/lm;->B(Lj18/bp2;Lj18/d59;)Lj18/bp2;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    const/4 v8, 0x0

    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    new-instance v8, Lf16/rf;

    .line 44
    .line 45
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/k;->CG:Lh14/h3;

    .line 46
    .line 47
    const/4 v1, 0x6

    .line 48
    invoke-direct {v8, v2, v0, v1}, Lf16/rf;-><init>(Lf16/p6;Lh14/h3;B)V

    .line 49
    .line 50
    .line 51
    :cond_1
    invoke-virtual {p1, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v9

    .line 55
    new-instance v0, Lf19/c9;

    .line 56
    .line 57
    const-string v4, ""

    .line 58
    .line 59
    const-string v5, "9af92b4b9d02"

    .line 60
    .line 61
    const/4 v1, 0x0

    .line 62
    const/4 v3, 0x0

    .line 63
    const/4 v6, 0x0

    .line 64
    const/4 v7, 0x4

    .line 65
    invoke-direct/range {v0 .. v7}, Lf19/c9;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    .line 66
    .line 67
    .line 68
    invoke-static {p1, v9, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v3

    .line 72
    check-cast v3, Lp70/m;

    .line 73
    .line 74
    check-cast v3, Lp69/b;

    .line 75
    .line 76
    const/4 v4, 0x0

    .line 77
    if-eqz v8, :cond_2

    .line 78
    .line 79
    sget-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffBaseSelection;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffBaseSelection;

    .line 80
    .line 81
    invoke-virtual {v8, v0}, Lf16/rf;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    .line 83
    .line 84
    move-result-object v4

    .line 85
    check-cast v4, Lp69/b;

    .line 86
    .line 87
    :cond_2
    const/4 v5, 0x0

    .line 88
    if-eqz v8, :cond_3

    .line 89
    .line 90
    sget-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffCommitSelection;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$DiffCommitSelection;

    .line 91
    .line 92
    invoke-virtual {v8, v0}, Lf16/rf;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object v5

    .line 96
    check-cast v5, Lp69/b;

    .line 97
    .line 98
    :cond_3
    new-instance v0, Lf16/ks;

    .line 99
    .line 100
    const/16 v1, 0x18

    .line 101
    .line 102
    invoke-direct {v0, v2, v1}, Lf16/ks;-><init>(Lf16/p6;B)V

    .line 103
    .line 104
    .line 105
    const v1, 0x7fc4cad5

    .line 106
    .line 107
    .line 108
    invoke-static {v1, v0, p1}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 109
    .line 110
    .line 111
    move-result-object v7

    .line 112
    iget-object v1, p0, Lcom/anthropic/claude/code/remote/bottomsheet/k;->CH:Ljava/lang/String;

    .line 113
    .line 114
    iget-object v2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/k;->CJ:Lf33/lp;

    .line 115
    .line 116
    move-object v8, p1

    .line 117
    const/high16 v9, 0x180000

    .line 118
    .line 119
    invoke-static/range {v1 .. v9}, Lf36/jx;->B1(Ljava/lang/String;Lf33/lp;Lp69/b;Lp69/b;Lp69/b;Lj6/w;Lp69/j;Lh9/m;I)V

    .line 120
    .line 121
    .line 122
    goto :goto_0

    .line 123
    :cond_4
    invoke-virtual {p1}, Lh9/bf;->C4()V

    .line 124
    .line 125
    .line 126
    :goto_0
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    if-eqz v0, :cond_5

    .line 131
    .line 132
    new-instance v1, Le90/br;

    .line 133
    .line 134
    const/16 v2, 0x1c

    .line 135
    .line 136
    invoke-direct {v1, p0, p2, v2}, Le90/br;-><init>(Ljava/lang/Object;IB)V

    .line 137
    .line 138
    .line 139
    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    .line 140
    .line 141
    :cond_5
    return-void
.end method

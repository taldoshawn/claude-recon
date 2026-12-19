.class public final Lcom/anthropic/claude/chat/bottomsheet/bc_;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CH:B

.field public final synthetic CJ:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination;

.field public final synthetic CK:Z

.field public final synthetic CL:Ld98/bg6;

.field public final synthetic CM:Lb09/t;

.field public final synthetic CN:Lcom/anthropic/claude/chat/bottomsheet/dr;

.field public final synthetic CP:Lp69/b;

.field public final synthetic JX:Lm4/dt;

.field public final synthetic JZ:Lh35/c3;

.field public final synthetic K0:Lp69/b;

.field public final synthetic K1:Lk51/bk;

.field public final synthetic K2:Lh9/c6;

.field public final synthetic K3:Lh9/c6;

.field public final synthetic K4:Lh9/c6;

.field public final synthetic K5:Lh9/c6;

.field public final synthetic K6:Le81/jh;

.field public final synthetic K7:Ld98/bb2;

.field public final synthetic K8:Lp69/g;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination;ZLd98/bg6;Lb09/t;Lcom/anthropic/claude/chat/bottomsheet/dr;Lp69/b;Lm4/dt;Lh35/c3;Lp69/b;Lk51/bk;Lh9/c6;Lh9/c6;Lh9/c6;Lh9/c6;Le81/jh;Ld98/bb2;Lp69/g;)V
    .locals 0

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/bc_;->CJ:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination;

    iput-boolean p2, p0, Lcom/anthropic/claude/chat/bottomsheet/bc_;->CK:Z

    iput-object p3, p0, Lcom/anthropic/claude/chat/bottomsheet/bc_;->CL:Ld98/bg6;

    iput-object p4, p0, Lcom/anthropic/claude/chat/bottomsheet/bc_;->CM:Lb09/t;

    iput-object p5, p0, Lcom/anthropic/claude/chat/bottomsheet/bc_;->CN:Lcom/anthropic/claude/chat/bottomsheet/dr;

    iput-object p6, p0, Lcom/anthropic/claude/chat/bottomsheet/bc_;->CP:Lp69/b;

    iput-object p7, p0, Lcom/anthropic/claude/chat/bottomsheet/bc_;->JX:Lm4/dt;

    iput-object p8, p0, Lcom/anthropic/claude/chat/bottomsheet/bc_;->JZ:Lh35/c3;

    iput-object p9, p0, Lcom/anthropic/claude/chat/bottomsheet/bc_;->K0:Lp69/b;

    iput-object p10, p0, Lcom/anthropic/claude/chat/bottomsheet/bc_;->K1:Lk51/bk;

    iput-object p11, p0, Lcom/anthropic/claude/chat/bottomsheet/bc_;->K2:Lh9/c6;

    iput-object p12, p0, Lcom/anthropic/claude/chat/bottomsheet/bc_;->K3:Lh9/c6;

    iput-object p13, p0, Lcom/anthropic/claude/chat/bottomsheet/bc_;->K4:Lh9/c6;

    iput-object p14, p0, Lcom/anthropic/claude/chat/bottomsheet/bc_;->K5:Lh9/c6;

    iput-object p15, p0, Lcom/anthropic/claude/chat/bottomsheet/bc_;->K6:Le81/jh;

    move-object/from16 p1, p16

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/bc_;->K7:Ld98/bb2;

    move-object/from16 p1, p17

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/bc_;->K8:Lp69/g;

    const/4 p1, 0x2

    const/4 p2, 0x0

    invoke-direct {p0, p1, p2}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 25

    .line 1
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    move-object/from16 v6, p0

    .line 5
    .line 6
    iget-byte v0, v6, Lcom/anthropic/claude/chat/bottomsheet/bc_;->CH:B

    .line 7
    .line 8
    sget-object v24, Lp51/b2;->B:Lp51/b2;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    return-object v24

    .line 13
    :cond_0
    iget-object v0, v6, Lcom/anthropic/claude/chat/bottomsheet/bc_;->CJ:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination;

    .line 14
    .line 15
    move-object/from16 v22, v0

    .line 16
    .line 17
    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;

    .line 18
    .line 19
    iget-object v1, v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;->H:Ljava/lang/String;

    .line 20
    .line 21
    if-eqz v1, :cond_3

    .line 22
    .line 23
    new-instance v2, Lcom/anthropic/claude/chat/bottomsheet/bb;

    .line 24
    .line 25
    iget-object v0, v6, Lcom/anthropic/claude/chat/bottomsheet/bc_;->K7:Ld98/bb2;

    .line 26
    .line 27
    move-object/from16 v21, v0

    .line 28
    .line 29
    iget-object v0, v6, Lcom/anthropic/claude/chat/bottomsheet/bc_;->K8:Lp69/g;

    .line 30
    .line 31
    move-object/from16 v23, v0

    .line 32
    .line 33
    iget-object v9, v6, Lcom/anthropic/claude/chat/bottomsheet/bc_;->CN:Lcom/anthropic/claude/chat/bottomsheet/dr;

    .line 34
    .line 35
    iget-object v7, v6, Lcom/anthropic/claude/chat/bottomsheet/bc_;->CL:Ld98/bg6;

    .line 36
    .line 37
    iget-object v11, v6, Lcom/anthropic/claude/chat/bottomsheet/bc_;->CP:Lp69/b;

    .line 38
    .line 39
    iget-object v12, v6, Lcom/anthropic/claude/chat/bottomsheet/bc_;->JX:Lm4/dt;

    .line 40
    .line 41
    iget-object v13, v6, Lcom/anthropic/claude/chat/bottomsheet/bc_;->JZ:Lh35/c3;

    .line 42
    .line 43
    iget-object v0, v6, Lcom/anthropic/claude/chat/bottomsheet/bc_;->K0:Lp69/b;

    .line 44
    .line 45
    move-object v14, v0

    .line 46
    iget-object v0, v6, Lcom/anthropic/claude/chat/bottomsheet/bc_;->K1:Lk51/bk;

    .line 47
    .line 48
    move-object v15, v0

    .line 49
    iget-object v0, v6, Lcom/anthropic/claude/chat/bottomsheet/bc_;->K2:Lh9/c6;

    .line 50
    .line 51
    move-object/from16 v16, v0

    .line 52
    .line 53
    iget-object v0, v6, Lcom/anthropic/claude/chat/bottomsheet/bc_;->K3:Lh9/c6;

    .line 54
    .line 55
    move-object/from16 v17, v0

    .line 56
    .line 57
    iget-object v0, v6, Lcom/anthropic/claude/chat/bottomsheet/bc_;->K4:Lh9/c6;

    .line 58
    .line 59
    move-object/from16 v18, v0

    .line 60
    .line 61
    iget-object v0, v6, Lcom/anthropic/claude/chat/bottomsheet/bc_;->K5:Lh9/c6;

    .line 62
    .line 63
    move-object/from16 v19, v0

    .line 64
    .line 65
    iget-object v0, v6, Lcom/anthropic/claude/chat/bottomsheet/bc_;->K6:Le81/jh;

    .line 66
    .line 67
    move-object v8, v2

    .line 68
    move-object v10, v7

    .line 69
    move-object/from16 v20, v0

    .line 70
    .line 71
    invoke-direct/range {v8 .. v23}, Lcom/anthropic/claude/chat/bottomsheet/bb;-><init>(Lcom/anthropic/claude/chat/bottomsheet/dr;Ld98/bg6;Lp69/b;Lm4/dt;Lh35/c3;Lp69/b;Lk51/bk;Lh9/c6;Lh9/c6;Lh9/c6;Lh9/c6;Le81/jh;Ld98/bb2;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination;Lp69/g;)V

    .line 72
    .line 73
    .line 74
    iget-boolean v0, v6, Lcom/anthropic/claude/chat/bottomsheet/bc_;->CK:Z

    .line 75
    .line 76
    sget-object v8, Lp59/b;->CF:Lp59/b;

    .line 77
    .line 78
    if-nez v0, :cond_1

    .line 79
    .line 80
    iget-object v0, v7, Ld98/bg6;->D:Le64/w;

    .line 81
    .line 82
    const/4 v3, 0x1

    .line 83
    iput-byte v3, v6, Lcom/anthropic/claude/chat/bottomsheet/bc_;->CH:B

    .line 84
    .line 85
    iget-object v3, v6, Lcom/anthropic/claude/chat/bottomsheet/bc_;->CM:Lb09/t;

    .line 86
    .line 87
    invoke-virtual {v0, v1, v2, v3, v6}, Le64/w;->P(Ljava/lang/String;Le64/b3;Lb09/t;Lg51/f;)Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    move-result-object v0

    .line 91
    if-ne v0, v8, :cond_3

    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_1
    iget-object v0, v7, Ld98/bg6;->D:Le64/w;

    .line 95
    .line 96
    const/4 v3, 0x2

    .line 97
    iput-byte v3, v6, Lcom/anthropic/claude/chat/bottomsheet/bc_;->CH:B

    .line 98
    .line 99
    iget-object v0, v0, Le64/w;->LC:Lm06/d;

    .line 100
    .line 101
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 102
    .line 103
    .line 104
    new-instance v5, Ld38/gw;

    .line 105
    .line 106
    const/4 v3, 0x6

    .line 107
    invoke-direct {v5, v0, v6, v3}, Ld38/gw;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 108
    .line 109
    .line 110
    iget-object v3, v6, Lcom/anthropic/claude/chat/bottomsheet/bc_;->CM:Lb09/t;

    .line 111
    .line 112
    const/4 v4, 0x1

    .line 113
    invoke-virtual/range {v0 .. v5}, Lm06/d;->BL(Ljava/lang/String;Le64/b3;Lb09/t;ZLd38/gw;)Ljava/lang/Object;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    if-eq v0, v8, :cond_2

    .line 118
    .line 119
    move-object/from16 v0, v24

    .line 120
    .line 121
    :cond_2
    if-ne v0, v8, :cond_3

    .line 122
    .line 123
    :goto_0
    return-object v8

    .line 124
    :cond_3
    return-object v24
.end method

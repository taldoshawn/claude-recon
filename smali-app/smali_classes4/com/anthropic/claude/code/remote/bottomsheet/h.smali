.class public final Lcom/anthropic/claude/code/remote/bottomsheet/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lf36/n0;


# instance fields
.field public final synthetic B:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WorkspaceFile;

.field public final synthetic C:Lf16/p6;

.field public final synthetic D:Ljava/lang/String;

.field public final synthetic F:Lf16/b95;

.field public final synthetic G:Lf36/mp;

.field public final synthetic H:Lh9/c6;

.field public final synthetic J:Lh9/c6;

.field public final synthetic K:Lh95/b9;

.field public final synthetic L:Lg12/j;

.field public final synthetic M:Lp69/j;

.field public final synthetic N:Lg35/j;

.field public final synthetic P:Lp69/g;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WorkspaceFile;Lf16/p6;Ljava/lang/String;Lf16/b95;Lf36/mp;Lh9/c6;Lh9/c6;Lh95/b9;Lg12/j;Lp69/j;Lg35/j;Lp69/g;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/bottomsheet/h;->B:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WorkspaceFile;

    iput-object p2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/h;->C:Lf16/p6;

    iput-object p3, p0, Lcom/anthropic/claude/code/remote/bottomsheet/h;->D:Ljava/lang/String;

    iput-object p4, p0, Lcom/anthropic/claude/code/remote/bottomsheet/h;->F:Lf16/b95;

    iput-object p5, p0, Lcom/anthropic/claude/code/remote/bottomsheet/h;->G:Lf36/mp;

    iput-object p6, p0, Lcom/anthropic/claude/code/remote/bottomsheet/h;->H:Lh9/c6;

    iput-object p7, p0, Lcom/anthropic/claude/code/remote/bottomsheet/h;->J:Lh9/c6;

    iput-object p8, p0, Lcom/anthropic/claude/code/remote/bottomsheet/h;->K:Lh95/b9;

    iput-object p9, p0, Lcom/anthropic/claude/code/remote/bottomsheet/h;->L:Lg12/j;

    iput-object p10, p0, Lcom/anthropic/claude/code/remote/bottomsheet/h;->M:Lp69/j;

    iput-object p11, p0, Lcom/anthropic/claude/code/remote/bottomsheet/h;->N:Lg35/j;

    iput-object p12, p0, Lcom/anthropic/claude/code/remote/bottomsheet/h;->P:Lp69/g;

    return-void
.end method


# virtual methods
.method public final B(Lf29/g;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Ld62/s;

    const/4 v1, 0x3

    invoke-direct {v0, p0, p1, v1}, Ld62/s;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/code/remote/bottomsheet/h;->C(Ld62/s;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final C(Ld62/s;)Ljava/lang/Object;
    .locals 14

    .line 1
    iget-object v7, p1, Ld62/s;->CG:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-static {v7}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-byte v3, p1, Ld62/s;->CH:B

    .line 7
    .line 8
    iget-object v8, p0, Lcom/anthropic/claude/code/remote/bottomsheet/h;->F:Lf16/b95;

    .line 9
    .line 10
    iget-object v9, p0, Lcom/anthropic/claude/code/remote/bottomsheet/h;->J:Lh9/c6;

    .line 11
    .line 12
    iget-object v12, p0, Lcom/anthropic/claude/code/remote/bottomsheet/h;->H:Lh9/c6;

    .line 13
    .line 14
    iget-object v10, p0, Lcom/anthropic/claude/code/remote/bottomsheet/h;->B:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WorkspaceFile;

    .line 15
    .line 16
    sget-object v13, Lp59/b;->CF:Lp59/b;

    .line 17
    .line 18
    const/4 v5, 0x1

    .line 19
    if-eqz v3, :cond_0

    .line 20
    .line 21
    iget v11, p1, Ld62/s;->CJ:I

    .line 22
    .line 23
    if-eq v3, v5, :cond_5

    .line 24
    .line 25
    return-object v7

    .line 26
    :cond_0
    iget-boolean v0, v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WorkspaceFile;->K0:Z

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    invoke-interface {v12}, Lh9/dq;->getValue()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Ljava/lang/Boolean;

    .line 35
    .line 36
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    const/4 v11, 0x0

    .line 41
    if-eqz v0, :cond_2

    .line 42
    .line 43
    :cond_1
    const/4 v11, 0x1

    .line 44
    :cond_2
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/h;->C:Lf16/p6;

    .line 45
    .line 46
    const/4 v2, 0x0

    .line 47
    if-eqz v11, :cond_3

    .line 48
    .line 49
    invoke-virtual {v0}, Lf16/p6;->RP()Z

    .line 50
    .line 51
    .line 52
    move-result v1

    .line 53
    if-eqz v1, :cond_3

    .line 54
    .line 55
    const/4 v2, 0x1

    .line 56
    :cond_3
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    invoke-interface {v9, v1}, Lh9/c6;->setValue(Ljava/lang/Object;)V

    .line 61
    .line 62
    .line 63
    iget-object v4, v8, Lf16/b95;->C:Lj18/bl1;

    .line 64
    .line 65
    iput v11, p1, Ld62/s;->CJ:I

    .line 66
    .line 67
    iput-byte v5, p1, Ld62/s;->CH:B

    .line 68
    .line 69
    sget-object v1, Lj18/bl1;->JX:Lj18/bl1;

    .line 70
    .line 71
    invoke-static {v4, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v2

    .line 75
    iget-object v1, p0, Lcom/anthropic/claude/code/remote/bottomsheet/h;->D:Ljava/lang/String;

    .line 76
    .line 77
    const/4 v3, 0x0

    .line 78
    if-eqz v2, :cond_4

    .line 79
    .line 80
    new-instance v5, Lf16/nf;

    .line 81
    .line 82
    invoke-direct {v5, v0, p1, v3}, Lf16/nf;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 83
    .line 84
    .line 85
    move v4, v11

    .line 86
    const v2, 0x30d40

    .line 87
    .line 88
    .line 89
    invoke-virtual/range {v0 .. v5}, Lf16/p6;->BN3(Ljava/lang/String;IZZLf16/nf;)Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object v7

    .line 93
    goto :goto_0

    .line 94
    :cond_4
    iget-object v0, v0, Lf16/p6;->WL:Lf35/b;

    .line 95
    .line 96
    iget-object v0, v0, Lf35/b;->C:Lcom/anthropic/claude/sessions/store/f;

    .line 97
    .line 98
    iget-object v0, v0, Lcom/anthropic/claude/sessions/store/f;->B:Lj10/k3;

    .line 99
    .line 100
    check-cast v0, Lj10/l6;

    .line 101
    .line 102
    move v5, v11

    .line 103
    move-object v6, p1

    .line 104
    const/4 v2, 0x0

    .line 105
    invoke-virtual/range {v0 .. v6}, Lj10/l6;->B4(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lj18/bl1;ZLp58/f;)Ljava/lang/Object;

    .line 106
    .line 107
    .line 108
    move-result-object v7

    .line 109
    :goto_0
    if-eq v7, v13, :cond_6

    .line 110
    .line 111
    :cond_5
    check-cast v7, Lj18/bl7;

    .line 112
    .line 113
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 114
    .line 115
    invoke-interface {v9, v0}, Lh9/c6;->setValue(Ljava/lang/Object;)V

    .line 116
    .line 117
    .line 118
    const/4 v0, 0x1

    .line 119
    iput-boolean v0, v10, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WorkspaceFile;->K0:Z

    .line 120
    .line 121
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 122
    .line 123
    invoke-interface {v12, v0}, Lh9/c6;->setValue(Ljava/lang/Object;)V

    .line 124
    .line 125
    .line 126
    iget-object v8, v8, Lf16/b95;->C:Lj18/bl1;

    .line 127
    .line 128
    new-instance v10, Ld39/b2;

    .line 129
    .line 130
    iget-object v4, p0, Lcom/anthropic/claude/code/remote/bottomsheet/h;->M:Lp69/j;

    .line 131
    .line 132
    iget-object v9, p0, Lcom/anthropic/claude/code/remote/bottomsheet/h;->D:Ljava/lang/String;

    .line 133
    .line 134
    iget-object v2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/h;->K:Lh95/b9;

    .line 135
    .line 136
    iget-object v3, p0, Lcom/anthropic/claude/code/remote/bottomsheet/h;->L:Lg12/j;

    .line 137
    .line 138
    move-object v0, v10

    .line 139
    move-object v1, v9

    .line 140
    const/16 v5, 0xe

    .line 141
    .line 142
    invoke-direct/range {v0 .. v5}, Ld39/b2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 143
    .line 144
    .line 145
    new-instance v5, Lf19/ch;

    .line 146
    .line 147
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/h;->N:Lg35/j;

    .line 148
    .line 149
    iget-object v2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/h;->P:Lp69/g;

    .line 150
    .line 151
    const/4 v3, 0x0

    .line 152
    invoke-direct {v5, v0, v2, v3}, Lf19/ch;-><init>(Lg35/j;Lp69/g;B)V

    .line 153
    .line 154
    .line 155
    iput v11, p1, Ld62/s;->CJ:I

    .line 156
    .line 157
    const/4 v0, 0x2

    .line 158
    iput-byte v0, p1, Ld62/s;->CH:B

    .line 159
    .line 160
    iget-object v4, p0, Lcom/anthropic/claude/code/remote/bottomsheet/h;->G:Lf36/mp;

    .line 161
    .line 162
    move-object v2, v7

    .line 163
    move-object v3, v10

    .line 164
    move-object v6, v8

    .line 165
    move-object v7, p1

    .line 166
    invoke-static/range {v1 .. v7}, Lf16/b93;->F(Ljava/lang/String;Lj18/bl7;Lp69/j;Lf36/mp;Lp69/g;Lj18/bl1;Lp58/f;)Ljava/lang/Object;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    if-ne v0, v13, :cond_7

    .line 171
    .line 172
    :cond_6
    return-object v13

    .line 173
    :cond_7
    return-object v0
.end method

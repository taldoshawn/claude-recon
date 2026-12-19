.class public final Lcom/anthropic/claude/project/details/custominstructions/g;
.super Lg06/t;
.source "SourceFile"


# instance fields
.field public final CG:Lcom/anthropic/claude/project/details/custominstructions/CustomInstructionsDialogRoute$EditCustomInstructions;

.field public final CH:Li88/ck;

.field public final CJ:Lp92/k;

.field public final CK:Lh9/cj;

.field public final CL:Lg3/w;

.field public CM:Ljava/lang/String;

.field public CN:Z

.field public final CP:Lc68/b8;

.field public JX:I

.field public final JZ:Lh14/bc_;

.field public final K0:Lg90/d4;

.field public final K1:Lh9/cj;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/project/details/custominstructions/CustomInstructionsDialogRoute$EditCustomInstructions;Li88/ck;Lg12/j;ZLc68/b1;Ljava/lang/String;)V
    .locals 9

    .line 1
    invoke-direct {p0, p3}, Lg06/t;-><init>(Lg12/j;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/anthropic/claude/project/details/custominstructions/g;->CG:Lcom/anthropic/claude/project/details/custominstructions/CustomInstructionsDialogRoute$EditCustomInstructions;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/anthropic/claude/project/details/custominstructions/g;->CH:Li88/ck;

    .line 7
    .line 8
    invoke-static {}, Li3/b;->J()Lp92/k;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lcom/anthropic/claude/project/details/custominstructions/g;->CJ:Lp92/k;

    .line 13
    .line 14
    sget-object v0, Li76/b;->CF:Li76/b;

    .line 15
    .line 16
    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    .line 17
    .line 18
    .line 19
    move-result-object v0

    .line 20
    iput-object v0, p0, Lcom/anthropic/claude/project/details/custominstructions/g;->CK:Lh9/cj;

    .line 21
    .line 22
    iget-object v0, p1, Lcom/anthropic/claude/project/details/custominstructions/CustomInstructionsDialogRoute$EditCustomInstructions;->B:Ljava/lang/String;

    .line 23
    .line 24
    iget-object p2, p2, Li88/ck;->K:Li88/bh;

    .line 25
    .line 26
    invoke-interface {p2, v0}, Li88/bh;->C(Ljava/lang/String;)Ld21/h;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    const/4 v3, 0x0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    iget-object v3, v0, Ld21/h;->S:Ljava/lang/String;

    .line 34
    .line 35
    :cond_0
    if-nez v3, :cond_1

    .line 36
    .line 37
    const-string v3, ""

    .line 38
    .line 39
    :cond_1
    new-instance v0, Lg3/w;

    .line 40
    .line 41
    move-object v1, v3

    .line 42
    if-eqz p6, :cond_2

    .line 43
    .line 44
    move-object v1, p6

    .line 45
    :cond_2
    const/4 v2, 0x2

    .line 46
    invoke-direct {v0, v1, v2}, Lg3/w;-><init>(Ljava/lang/String;I)V

    .line 47
    .line 48
    .line 49
    iput-object v0, p0, Lcom/anthropic/claude/project/details/custominstructions/g;->CL:Lg3/w;

    .line 50
    .line 51
    invoke-static {v3}, Lp79/x;->FG(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iput-object v0, p0, Lcom/anthropic/claude/project/details/custominstructions/g;->CM:Ljava/lang/String;

    .line 60
    .line 61
    const/4 v0, 0x1

    .line 62
    if-nez p6, :cond_3

    .line 63
    .line 64
    const/4 v0, 0x0

    .line 65
    :cond_3
    iput-boolean v0, p0, Lcom/anthropic/claude/project/details/custominstructions/g;->CN:Z

    .line 66
    .line 67
    new-instance v8, Lc68/b8;

    .line 68
    .line 69
    iget-object p1, p1, Lcom/anthropic/claude/project/details/custominstructions/CustomInstructionsDialogRoute$EditCustomInstructions;->B:Ljava/lang/String;

    .line 70
    .line 71
    invoke-direct {v8, v2, p5, p1}, Lc68/b8;-><init>(ILc68/b1;Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    iput-object v8, p0, Lcom/anthropic/claude/project/details/custominstructions/g;->CP:Lc68/b8;

    .line 75
    .line 76
    const/4 p2, 0x1

    .line 77
    iput p2, p0, Lcom/anthropic/claude/project/details/custominstructions/g;->JX:I

    .line 78
    .line 79
    new-instance p1, Lh14/bc_;

    .line 80
    .line 81
    new-instance v0, Lcom/anthropic/claude/project/details/custominstructions/c;

    .line 82
    .line 83
    const-string v4, "getHoldsUnsavedInput()Z"

    .line 84
    .line 85
    const-class v2, Lcom/anthropic/claude/project/details/custominstructions/g;

    .line 86
    .line 87
    const-string v3, "holdsUnsavedInput"

    .line 88
    .line 89
    move-object v1, p0

    .line 90
    const/4 v5, 0x0

    .line 91
    invoke-direct/range {v0 .. v5}, Lp70/b1;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 92
    .line 93
    .line 94
    new-instance v1, Li50/cv;

    .line 95
    .line 96
    const/16 v2, 0xa

    .line 97
    .line 98
    invoke-direct {v1, p0, v2}, Li50/cv;-><init>(Ljava/lang/Object;B)V

    .line 99
    .line 100
    .line 101
    new-instance v2, Lcom/anthropic/claude/project/details/custominstructions/d;

    .line 102
    .line 103
    const-string v7, "52a49c439167"

    .line 104
    .line 105
    const-string v6, ""

    .line 106
    .line 107
    move-object v4, v8

    .line 108
    const/4 v3, 0x0

    .line 109
    const/4 v8, 0x0

    .line 110
    invoke-direct/range {v2 .. v8}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 111
    .line 112
    .line 113
    invoke-direct {p1, v0, v1, v2}, Lh14/bc_;-><init>(Lp69/b;Lp69/b;Lp69/b;)V

    .line 114
    .line 115
    .line 116
    iput-object p1, p0, Lcom/anthropic/claude/project/details/custominstructions/g;->JZ:Lh14/bc_;

    .line 117
    .line 118
    const/4 v0, 0x0

    .line 119
    if-eqz p4, :cond_4

    .line 120
    .line 121
    new-instance v0, Lg90/d4;

    .line 122
    .line 123
    sget-object v1, Lcom/anthropic/claude/project/details/custominstructions/j;->C:Lp76/n;

    .line 124
    .line 125
    new-instance v2, Lc68/c5;

    .line 126
    .line 127
    const/4 v4, 0x5

    .line 128
    invoke-direct {v2, p5, v4, v5}, Lc68/c5;-><init>(Lc68/b1;IB)V

    .line 129
    .line 130
    .line 131
    const/4 v4, 0x4

    .line 132
    invoke-direct {v0, v1, p2, v2, v4}, Lg90/d4;-><init>(Lp76/n;ZLp69/g;I)V

    .line 133
    .line 134
    .line 135
    :cond_4
    iput-object v0, p0, Lcom/anthropic/claude/project/details/custominstructions/g;->K0:Lg90/d4;

    .line 136
    .line 137
    invoke-static {v5}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    .line 138
    .line 139
    .line 140
    move-result-object v0

    .line 141
    iput-object v0, p0, Lcom/anthropic/claude/project/details/custominstructions/g;->K1:Lh9/cj;

    .line 142
    .line 143
    iget-object v0, p0, Lg06/t;->CF:Lp90/b8;

    .line 144
    .line 145
    new-instance v1, Lcom/anthropic/claude/project/details/custominstructions/b;

    .line 146
    .line 147
    invoke-direct {v1, p0, p6}, Lcom/anthropic/claude/project/details/custominstructions/b;-><init>(Lcom/anthropic/claude/project/details/custominstructions/g;Ljava/lang/String;)V

    .line 148
    .line 149
    .line 150
    const/4 v2, 0x3

    .line 151
    invoke-static {v0, v5, v5, v1, v2}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    .line 152
    .line 153
    .line 154
    return-void
.end method


# virtual methods
.method public final NZ()Li76/b;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/project/details/custominstructions/g;->CK:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li76/b;

    return-object v0
.end method

.method public final P0()Z
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/project/details/custominstructions/g;->CL:Lg3/w;

    invoke-virtual {v0}, Lg3/w;->G()Lg3/m;

    move-result-object v0

    iget-object v0, v0, Lg3/m;->CH:Ljava/lang/CharSequence;

    invoke-static {v0}, Ld55/fc;->L(Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v0

    iget-object p0, p0, Lcom/anthropic/claude/project/details/custominstructions/g;->CM:Ljava/lang/String;

    invoke-static {v0, p0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method public final P1(ZLd37/hj;)Ljava/lang/Object;
    .locals 9

    iget-object v3, p2, Ld37/hj;->CH:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v5, p2, Ld37/hj;->CJ:B

    sget-object v6, Lp51/b2;->B:Lp51/b2;

    iget-object v7, p0, Lcom/anthropic/claude/project/details/custominstructions/g;->CJ:Lp92/k;

    sget-object v4, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x1

    const/4 v2, 0x3

    const/4 v8, 0x2

    if-eqz v5, :cond_2

    if-eq v5, v1, :cond_1

    if-eq v5, v8, :cond_0

    if-ne v5, v2, :cond_6

    return-object v6

    :cond_0
    iget-boolean p1, p2, Ld37/hj;->CG:Z

    goto :goto_1

    :cond_1
    iget-boolean p1, p2, Ld37/hj;->CG:Z

    goto :goto_0

    :cond_2
    iget-object v0, p0, Lcom/anthropic/claude/project/details/custominstructions/g;->CG:Lcom/anthropic/claude/project/details/custominstructions/CustomInstructionsDialogRoute$EditCustomInstructions;

    iget-object v3, v0, Lcom/anthropic/claude/project/details/custominstructions/CustomInstructionsDialogRoute$EditCustomInstructions;->B:Ljava/lang/String;

    iput-boolean p1, p2, Ld37/hj;->CG:Z

    iput-byte v1, p2, Ld37/hj;->CJ:B

    iget-object v0, p0, Lcom/anthropic/claude/project/details/custominstructions/g;->CH:Li88/ck;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lh91/f3;

    const/16 v5, 0x15

    invoke-direct {v1, v0, p2, v5}, Lh91/f3;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v0, v3, v1}, Li88/ck;->BS(Ljava/lang/String;Lh91/f3;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v4, :cond_5

    :goto_0
    check-cast v3, Ljava/lang/String;

    if-eqz p1, :cond_3

    if-eqz v3, :cond_6

    invoke-static {v3}, Lp79/x;->FG(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/project/details/custominstructions/g;->CM:Ljava/lang/String;

    goto :goto_2

    :cond_3
    if-nez v3, :cond_4

    iput-boolean p1, p2, Ld37/hj;->CG:Z

    iput-byte v8, p2, Ld37/hj;->CJ:B

    sget-object v0, Li76/d;->CH:Li76/d;

    invoke-interface {v7, v0, p2}, Lp92/b2;->N(Ljava/lang/Object;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v4, :cond_5

    :goto_1
    iput-boolean p1, p2, Ld37/hj;->CG:Z

    iput-byte v2, p2, Ld37/hj;->CJ:B

    sget-object v0, Li76/c;->CH:Li76/c;

    invoke-interface {v7, v0, p2}, Lp92/b2;->N(Ljava/lang/Object;Lp58/f;)Ljava/lang/Object;

    move-result-object p2

    if-eq p2, v4, :cond_5

    return-object v6

    :cond_4
    invoke-static {v3}, Lp79/x;->FG(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/anthropic/claude/project/details/custominstructions/g;->CM:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    invoke-static {v3}, Lp79/x;->FG(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/project/details/custominstructions/g;->CM:Ljava/lang/String;

    iget-object v0, p0, Lcom/anthropic/claude/project/details/custominstructions/g;->CL:Lg3/w;

    invoke-static {v0, v3}, Lk67/fx;->C(Lg3/w;Ljava/lang/String;)V

    new-instance v0, Li76/f;

    invoke-direct {v0, v3}, Li76/f;-><init>(Ljava/lang/String;)V

    iput-boolean p1, p2, Ld37/hj;->CG:Z

    const/4 v1, 0x4

    iput-byte v1, p2, Ld37/hj;->CJ:B

    invoke-interface {v7, v0, p2}, Lp92/b2;->N(Ljava/lang/Object;Lp58/f;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v4, :cond_6

    :cond_5
    return-object v4

    :cond_6
    :goto_2
    sget-object v0, Li76/b;->CG:Li76/b;

    iget-object p0, p0, Lcom/anthropic/claude/project/details/custominstructions/g;->CK:Lh9/cj;

    invoke-virtual {p0, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    return-object v6
.end method

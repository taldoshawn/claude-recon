.class public final Lcom/anthropic/claude/project/details/custominstructions/f;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CH:B

.field public final synthetic CJ:Lcom/anthropic/claude/project/details/custominstructions/g;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/project/details/custominstructions/g;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/project/details/custominstructions/f;->CJ:Lcom/anthropic/claude/project/details/custominstructions/g;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .line 1
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-byte v0, p0, Lcom/anthropic/claude/project/details/custominstructions/f;->CH:B

    .line 5
    .line 6
    sget-object v11, Lp51/b2;->B:Lp51/b2;

    .line 7
    .line 8
    iget-object v9, p0, Lcom/anthropic/claude/project/details/custominstructions/f;->CJ:Lcom/anthropic/claude/project/details/custominstructions/g;

    .line 9
    .line 10
    sget-object v10, Lp59/b;->CF:Lp59/b;

    .line 11
    .line 12
    const/4 v13, 0x1

    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    if-eq v0, v13, :cond_2

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {v9}, Lcom/anthropic/claude/project/details/custominstructions/g;->P0()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-nez v0, :cond_1

    .line 23
    .line 24
    iget-boolean v0, v9, Lcom/anthropic/claude/project/details/custominstructions/g;->CN:Z

    .line 25
    .line 26
    if-eqz v0, :cond_3

    .line 27
    .line 28
    :cond_1
    iget-object v3, v9, Lcom/anthropic/claude/project/details/custominstructions/g;->CH:Li88/ck;

    .line 29
    .line 30
    iget-object v0, v9, Lcom/anthropic/claude/project/details/custominstructions/g;->CG:Lcom/anthropic/claude/project/details/custominstructions/CustomInstructionsDialogRoute$EditCustomInstructions;

    .line 31
    .line 32
    iget-object v1, v0, Lcom/anthropic/claude/project/details/custominstructions/CustomInstructionsDialogRoute$EditCustomInstructions;->B:Ljava/lang/String;

    .line 33
    .line 34
    iget-object v0, v9, Lcom/anthropic/claude/project/details/custominstructions/g;->CL:Lg3/w;

    .line 35
    .line 36
    invoke-virtual {v0}, Lg3/w;->G()Lg3/m;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iget-object v0, v0, Lg3/m;->CH:Ljava/lang/CharSequence;

    .line 41
    .line 42
    invoke-static {v0}, Ld55/fc;->L(Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    iput-byte v13, p0, Lcom/anthropic/claude/project/details/custominstructions/f;->CH:B

    .line 47
    .line 48
    invoke-virtual {v3}, Li88/ck;->B3()Li88/c0;

    .line 49
    .line 50
    .line 51
    move-result-object v12

    .line 52
    new-instance v0, Lf33/c49;

    .line 53
    .line 54
    new-instance v4, Li79/c8;

    .line 55
    .line 56
    invoke-direct {v4, v3, v1, v2, v13}, Li79/c8;-><init>(Li88/ck;Ljava/lang/String;Ljava/lang/String;B)V

    .line 57
    .line 58
    .line 59
    new-instance v5, Li88/cg;

    .line 60
    .line 61
    invoke-direct {v5, v3, v13}, Li88/cg;-><init>(Li88/ck;B)V

    .line 62
    .line 63
    .line 64
    new-instance v7, Ld89/hh;

    .line 65
    .line 66
    const/16 v2, 0x15

    .line 67
    .line 68
    invoke-direct {v7, v1, v2}, Ld89/hh;-><init>(Ljava/lang/String;B)V

    .line 69
    .line 70
    .line 71
    sget-object v2, Li88/bm;->CK:Li88/bm;

    .line 72
    .line 73
    const/4 v3, 0x0

    .line 74
    const/4 v6, 0x0

    .line 75
    const/16 v8, 0xa0

    .line 76
    .line 77
    invoke-direct/range {v0 .. v8}, Lf33/c49;-><init>(Ljava/lang/String;Li88/bm;Lf80/m;Lp69/g;Lp69/j;Lp69/k;Lp69/j;I)V

    .line 78
    .line 79
    .line 80
    invoke-interface {v12, v0, p0}, Li88/c0;->R(Lf33/c49;Lp58/f;)Ljava/lang/Object;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    if-eq p1, v10, :cond_4

    .line 85
    .line 86
    :cond_2
    check-cast p1, Ld27/g;

    .line 87
    .line 88
    if-eqz p1, :cond_8

    .line 89
    .line 90
    instance-of v0, p1, Ld27/f;

    .line 91
    .line 92
    if-eqz v0, :cond_6

    .line 93
    .line 94
    :cond_3
    sget-object v0, Li76/b;->CJ:Li76/b;

    .line 95
    .line 96
    iget-object v1, v9, Lcom/anthropic/claude/project/details/custominstructions/g;->CK:Lh9/cj;

    .line 97
    .line 98
    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    .line 99
    .line 100
    .line 101
    iget-object v0, v9, Lcom/anthropic/claude/project/details/custominstructions/g;->CJ:Lp92/k;

    .line 102
    .line 103
    const/4 v1, 0x2

    .line 104
    iput-byte v1, p0, Lcom/anthropic/claude/project/details/custominstructions/f;->CH:B

    .line 105
    .line 106
    sget-object v1, Li76/c;->CH:Li76/c;

    .line 107
    .line 108
    invoke-interface {v0, v1, p0}, Lp92/b2;->N(Ljava/lang/Object;Lp58/f;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    if-ne p0, v10, :cond_5

    .line 113
    .line 114
    :cond_4
    return-object v10

    .line 115
    :cond_5
    :goto_0
    return-object v11

    .line 116
    :cond_6
    check-cast p1, Ld27/d;

    .line 117
    .line 118
    invoke-static {p1}, Lh04/h;->BQ(Ld27/d;)Z

    .line 119
    .line 120
    .line 121
    move-result v0

    .line 122
    if-eqz v0, :cond_7

    .line 123
    .line 124
    iput-boolean v13, v9, Lcom/anthropic/claude/project/details/custominstructions/g;->CN:Z

    .line 125
    .line 126
    :cond_7
    iget-object v0, v9, Lcom/anthropic/claude/project/details/custominstructions/g;->K1:Lh9/cj;

    .line 127
    .line 128
    invoke-virtual {v0, p1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    sget-object v0, Li76/b;->CG:Li76/b;

    .line 132
    .line 133
    iget-object v1, v9, Lcom/anthropic/claude/project/details/custominstructions/g;->CK:Lh9/cj;

    .line 134
    .line 135
    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    .line 136
    .line 137
    .line 138
    return-object v11

    .line 139
    :cond_8
    invoke-static {}, Lo80/k;->X()V

    .line 140
    .line 141
    .line 142
    const/4 v0, 0x0

    .line 143
    return-object v0
.end method

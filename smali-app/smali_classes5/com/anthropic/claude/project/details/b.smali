.class public final Lcom/anthropic/claude/project/details/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg82/p;


# instance fields
.field public final synthetic CF:Li75/t;

.field public final synthetic CG:Lp69/b;

.field public final synthetic CH:Z

.field public final synthetic CJ:Z

.field public final synthetic CK:Lp69/g;

.field public final synthetic CL:Lp69/g;

.field public final synthetic CM:Z

.field public final synthetic CN:Z

.field public final synthetic CP:Lp69/j;

.field public final synthetic JX:Ljava/lang/String;

.field public final synthetic JZ:Lp69/b;


# direct methods
.method public constructor <init>(Li75/t;Lp69/b;ZZLp69/g;Lp69/g;ZZLp69/j;Ljava/lang/String;Lp69/b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/project/details/b;->CF:Li75/t;

    iput-object p2, p0, Lcom/anthropic/claude/project/details/b;->CG:Lp69/b;

    iput-boolean p3, p0, Lcom/anthropic/claude/project/details/b;->CH:Z

    iput-boolean p4, p0, Lcom/anthropic/claude/project/details/b;->CJ:Z

    iput-object p5, p0, Lcom/anthropic/claude/project/details/b;->CK:Lp69/g;

    iput-object p6, p0, Lcom/anthropic/claude/project/details/b;->CL:Lp69/g;

    iput-boolean p7, p0, Lcom/anthropic/claude/project/details/b;->CM:Z

    iput-boolean p8, p0, Lcom/anthropic/claude/project/details/b;->CN:Z

    iput-object p9, p0, Lcom/anthropic/claude/project/details/b;->CP:Lp69/j;

    iput-object p10, p0, Lcom/anthropic/claude/project/details/b;->JX:Ljava/lang/String;

    iput-object p11, p0, Lcom/anthropic/claude/project/details/b;->JZ:Lp69/b;

    return-void
.end method

.method public static final B(Lp53/d;Li84/j;Lp69/b;Lh9/bf;I)V
    .locals 0

    invoke-static {p1, p2, p3}, Lh02/r;->BR(Li84/j;Lp69/b;Lh9/bf;)Ljava/util/List;

    move-result-object p1

    invoke-virtual {p0, p1}, Lp53/d;->addAll(Ljava/util/Collection;)Z

    return-void
.end method


# virtual methods
.method public final WP(Lh9/m;I)V
    .locals 12

    .line 1
    check-cast p1, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x5e662305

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
    if-eqz v0, :cond_2

    .line 18
    .line 19
    sget-object v4, Lcom/anthropic/claude/project/details/ProjectDetailsDialogDestination$Dismissed;->INSTANCE:Lcom/anthropic/claude/project/details/ProjectDetailsDialogDestination$Dismissed;

    .line 20
    .line 21
    const-class v0, Lcom/anthropic/claude/project/details/ProjectDetailsDialogDestination;

    .line 22
    .line 23
    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    sget-object v3, Lh9/l;->B:Lh9/bs;

    .line 36
    .line 37
    if-ne v2, v3, :cond_0

    .line 38
    .line 39
    sget-object v2, Li75/f;->CL:Li75/f;

    .line 40
    .line 41
    invoke-virtual {p1, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    :cond_0
    check-cast v2, Lp69/b;

    .line 45
    .line 46
    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v5

    .line 50
    if-ne v5, v3, :cond_1

    .line 51
    .line 52
    new-instance v5, Ld98/bf4;

    .line 53
    .line 54
    const/16 v1, 0x18

    .line 55
    .line 56
    invoke-direct {v5, v4, v1}, Ld98/bf4;-><init>(Ljava/lang/Object;B)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p1, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    :cond_1
    check-cast v5, Lp69/b;

    .line 63
    .line 64
    move-object v6, p1

    .line 65
    const/4 v1, 0x1

    .line 66
    const/4 v3, 0x0

    .line 67
    invoke-static/range {v0 .. v6}, Lk28/b;->BK(Ljava/lang/Object;ZLp69/b;Lp69/b;Ljava/lang/Object;Lp69/b;Lh9/m;)Ll08/j;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    new-instance v0, Ld56/l;

    .line 72
    .line 73
    iget-object v1, p0, Lcom/anthropic/claude/project/details/b;->CF:Li75/t;

    .line 74
    .line 75
    iget-object v2, p0, Lcom/anthropic/claude/project/details/b;->CG:Lp69/b;

    .line 76
    .line 77
    iget-boolean v4, p0, Lcom/anthropic/claude/project/details/b;->CH:Z

    .line 78
    .line 79
    iget-boolean v5, p0, Lcom/anthropic/claude/project/details/b;->CJ:Z

    .line 80
    .line 81
    iget-object v6, p0, Lcom/anthropic/claude/project/details/b;->CK:Lp69/g;

    .line 82
    .line 83
    iget-object v7, p0, Lcom/anthropic/claude/project/details/b;->CL:Lp69/g;

    .line 84
    .line 85
    invoke-direct/range {v0 .. v7}, Ld56/l;-><init>(Li75/t;Lp69/b;Ll08/j;ZZLp69/g;Lp69/g;)V

    .line 86
    .line 87
    .line 88
    new-instance v2, Ld71/ln;

    .line 89
    .line 90
    iget-boolean v4, p0, Lcom/anthropic/claude/project/details/b;->CM:Z

    .line 91
    .line 92
    const/16 v5, 0x16

    .line 93
    .line 94
    invoke-direct {v2, v1, v4, v5}, Ld71/ln;-><init>(Ljava/lang/Object;ZB)V

    .line 95
    .line 96
    .line 97
    const v1, 0x5e500de0

    .line 98
    .line 99
    .line 100
    invoke-static {v1, v2, p1}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 101
    .line 102
    .line 103
    move-result-object v8

    .line 104
    move-object v4, v0

    .line 105
    move-object v9, p1

    .line 106
    const/4 v5, 0x0

    .line 107
    const/4 v6, 0x0

    .line 108
    const/4 v7, 0x1

    .line 109
    const/16 v10, 0x6c00

    .line 110
    .line 111
    const/4 v11, 0x6

    .line 112
    invoke-static/range {v4 .. v11}, Ld74/bm;->T(Lp69/j;Lj6/w;ZZLp69/k;Lh9/m;II)V

    .line 113
    .line 114
    .line 115
    new-instance v1, Ld99/b7;

    .line 116
    .line 117
    iget-object v2, p0, Lcom/anthropic/claude/project/details/b;->CF:Li75/t;

    .line 118
    .line 119
    iget-boolean v4, p0, Lcom/anthropic/claude/project/details/b;->CN:Z

    .line 120
    .line 121
    iget-object v5, p0, Lcom/anthropic/claude/project/details/b;->CP:Lp69/j;

    .line 122
    .line 123
    iget-object v6, p0, Lcom/anthropic/claude/project/details/b;->CL:Lp69/g;

    .line 124
    .line 125
    iget-object v7, p0, Lcom/anthropic/claude/project/details/b;->JX:Ljava/lang/String;

    .line 126
    .line 127
    iget-object v8, p0, Lcom/anthropic/claude/project/details/b;->JZ:Lp69/b;

    .line 128
    .line 129
    invoke-direct/range {v1 .. v8}, Ld99/b7;-><init>(Li75/t;Ll08/j;ZLp69/j;Lp69/g;Ljava/lang/String;Lp69/b;)V

    .line 130
    .line 131
    .line 132
    const v0, 0x61b72093

    .line 133
    .line 134
    .line 135
    invoke-static {v0, v1, p1}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 136
    .line 137
    .line 138
    move-result-object v8

    .line 139
    move-object v5, v3

    .line 140
    const/4 v6, 0x0

    .line 141
    const/4 v7, 0x0

    .line 142
    const/16 v10, 0xc00

    .line 143
    .line 144
    invoke-static/range {v5 .. v11}, Lk26/b4;->F(Ll08/j;Lj6/w;Ll43/b0;Li9/d;Lh9/m;II)V

    .line 145
    .line 146
    .line 147
    goto :goto_0

    .line 148
    :cond_2
    invoke-virtual {p1}, Lh9/bf;->C4()V

    .line 149
    .line 150
    .line 151
    :goto_0
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    if-eqz v0, :cond_3

    .line 156
    .line 157
    new-instance v1, Lh14/fc;

    .line 158
    .line 159
    const/16 v2, 0x1b

    .line 160
    .line 161
    invoke-direct {v1, p0, p2, v2}, Lh14/fc;-><init>(Ljava/lang/Object;IB)V

    .line 162
    .line 163
    .line 164
    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    .line 165
    .line 166
    :cond_3
    return-void
.end method

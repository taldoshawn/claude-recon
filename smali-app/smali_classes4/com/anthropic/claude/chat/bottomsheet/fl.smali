.class public abstract Lcom/anthropic/claude/chat/bottomsheet/fl;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final B:Lq09/d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-class v0, Lc84/cr;

    invoke-static {v0}, Lg51/p;->B(Ljava/lang/Class;)Lg51/n;

    move-result-object v0

    invoke-static {v0}, Lq10/b;->C(Lq09/d;)Lq09/d;

    move-result-object v0

    sput-object v0, Lcom/anthropic/claude/chat/bottomsheet/fl;->B:Lq09/d;

    return-void
.end method

.method public static final B(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewAttachment;Ld98/mm;Le32/k0;Lp69/b;Lh9/bf;)V
    .locals 8

    invoke-virtual {p2}, Le32/k0;->TG()Ljava/util/List;

    move-result-object p2

    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Le32/bn;

    iget-object v0, v0, Le32/bn;->B:Le38/bq;

    invoke-interface {v0}, Le38/bq;->B17()Lp82/c;

    move-result-object v0

    invoke-virtual {v0}, Lp82/c;->D()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewAttachment;->B:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    :cond_1
    check-cast v3, Le32/bn;

    const/4 v0, 0x0

    if-eqz v3, :cond_3

    iget-object v1, v3, Le32/bn;->B:Le38/bq;

    instance-of v2, v1, Le38/b7;

    if-eqz v2, :cond_2

    check-cast v1, Le38/b7;

    goto :goto_0

    :cond_2
    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_3

    iget-object v0, v1, Le38/b7;->JZ:Lc84/g6;

    :cond_3
    invoke-virtual {p4, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {p4, p3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    new-instance v2, Lcom/anthropic/claude/chat/bottomsheet/fd;

    invoke-direct {v2, v0, p3}, Lcom/anthropic/claude/chat/bottomsheet/fd;-><init>(Lc84/g6;Lp69/b;)V

    invoke-static {p4, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/j;

    invoke-static {p4, v0, v1}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    const/4 v4, 0x0

    if-eqz v0, :cond_4

    const v1, -0x31650cbd

    invoke-virtual {p4, v1}, Lh9/bf;->CD(I)V

    iget-object v1, v0, Lc84/g6;->C:Ljava/lang/String;

    iget-object p1, p1, Ld98/mm;->WM:Ld98/bg6;

    invoke-virtual {p1, v4, v4}, Ld98/bg6;->F(ZLjava/lang/String;)Le81/h3;

    move-result-object v2

    move-object v3, p3

    move-object v5, p4

    const/4 v6, 0x0

    const/16 v7, 0x10

    invoke-static/range {v0 .. v7}, Lh36/b;->K(Lc84/g6;Ljava/lang/String;Le81/h3;Lp69/b;Lh36/d;Lh9/m;II)V

    invoke-virtual {p4, v4}, Lh9/bf;->Z(Z)V

    return-void

    :cond_4
    const v0, -0x31617c8a

    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p4, v4}, Lh9/bf;->Z(Z)V

    return-void
.end method

.method public static final C(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewImage;Ld98/mm;Ll08/j;ZLe32/k0;Lp69/b;Lp69/b;Lh9/bf;)V
    .locals 8

    .line 1
    const-class v0, Lh34/g9;

    .line 2
    .line 3
    invoke-static {v0, p7}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    check-cast v3, Lh34/g9;

    .line 8
    .line 9
    invoke-virtual {p7, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 10
    .line 11
    .line 12
    move-result v1

    .line 13
    invoke-virtual {p7}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    if-nez v1, :cond_0

    .line 18
    .line 19
    sget-object v1, Lh9/l;->B:Lh9/bs;

    .line 20
    .line 21
    if-ne v0, v1, :cond_1

    .line 22
    .line 23
    :cond_0
    invoke-virtual {p0}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewImage;->B38()Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {p7, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    :cond_1
    check-cast v0, Ljava/util/List;

    .line 35
    .line 36
    iget-boolean v2, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewImage;->F:Z

    .line 37
    .line 38
    invoke-virtual {p4}, Le32/k0;->RX()Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    const/4 v5, 0x0

    .line 43
    if-eqz v1, :cond_2

    .line 44
    .line 45
    iget-object v1, p1, Ld98/mm;->W6:Le92/l4;

    .line 46
    .line 47
    invoke-virtual {v1}, Le92/l4;->F()Le32/p2;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-static {v1}, Le32/k7;->V(Le32/p2;)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    if-nez v1, :cond_2

    .line 56
    .line 57
    const v1, 0x36028c14

    .line 58
    .line 59
    .line 60
    invoke-virtual {p7, v1}, Lh9/bf;->CD(I)V

    .line 61
    .line 62
    .line 63
    invoke-virtual {p7, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    invoke-virtual {p7, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 68
    .line 69
    .line 70
    move-result v4

    .line 71
    or-int/2addr v1, v4

    .line 72
    invoke-virtual {p7, p4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v4

    .line 76
    or-int/2addr v1, v4

    .line 77
    new-instance v4, Le0/cv;

    .line 78
    .line 79
    const/16 v6, 0x10

    .line 80
    .line 81
    invoke-direct {v4, p2, p0, p4, v6}, Le0/cv;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 82
    .line 83
    .line 84
    invoke-static {p7, v1, v4}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v4

    .line 88
    check-cast v4, Lp69/g;

    .line 89
    .line 90
    invoke-virtual {p7, v5}, Lh9/bf;->Z(Z)V

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :cond_2
    const v1, 0x360606f6

    .line 95
    .line 96
    .line 97
    invoke-virtual {p7, v1}, Lh9/bf;->CD(I)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p7, v5}, Lh9/bf;->Z(Z)V

    .line 101
    .line 102
    .line 103
    const/4 v4, 0x0

    .line 104
    :goto_0
    iget-object v5, p1, Ld98/mm;->WM:Ld98/bg6;

    .line 105
    .line 106
    move-object v6, p5

    .line 107
    move-object v7, p6

    .line 108
    move-object p0, v3

    .line 109
    move v3, p3

    .line 110
    move-object p1, p7

    .line 111
    const/4 v1, 0x0

    .line 112
    const/16 p2, 0x30

    .line 113
    .line 114
    invoke-static/range {v0 .. v10}, Lcom/anthropic/claude/chat/bottomsheet/q;->F(Ljava/util/List;IZZLp69/g;Ld98/bg6;Lp69/b;Lp69/b;Lh34/g9;Lh9/m;I)V

    .line 115
    .line 116
    .line 117
    return-void
.end method

.method public static final D(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewImages;Ld98/mm;Ll08/j;ZLe32/k0;Lp69/b;Lp69/b;Lh9/bf;)V
    .locals 8

    .line 1
    const-class v0, Lh34/g9;

    .line 2
    .line 3
    invoke-static {v0, p7}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v3

    .line 7
    check-cast v3, Lh34/g9;

    .line 8
    .line 9
    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewImages;->B:Ljava/util/List;

    .line 10
    .line 11
    iget v1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewImages;->C:I

    .line 12
    .line 13
    invoke-virtual {p4}, Le32/k0;->RX()Z

    .line 14
    .line 15
    .line 16
    move-result v2

    .line 17
    const/4 v5, 0x0

    .line 18
    if-eqz v2, :cond_2

    .line 19
    .line 20
    iget-object v2, p1, Ld98/mm;->W6:Le92/l4;

    .line 21
    .line 22
    invoke-virtual {v2}, Le92/l4;->F()Le32/p2;

    .line 23
    .line 24
    .line 25
    move-result-object v2

    .line 26
    invoke-static {v2}, Le32/k7;->V(Le32/p2;)Z

    .line 27
    .line 28
    .line 29
    move-result v2

    .line 30
    if-nez v2, :cond_2

    .line 31
    .line 32
    const v2, -0x784563e0

    .line 33
    .line 34
    .line 35
    invoke-virtual {p7, v2}, Lh9/bf;->CD(I)V

    .line 36
    .line 37
    .line 38
    invoke-virtual {p7, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v2

    .line 42
    invoke-virtual {p7, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 43
    .line 44
    .line 45
    move-result v4

    .line 46
    or-int/2addr v2, v4

    .line 47
    invoke-virtual {p7, p4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v4

    .line 51
    or-int/2addr v2, v4

    .line 52
    invoke-virtual {p7}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    if-nez v2, :cond_0

    .line 57
    .line 58
    sget-object v2, Lh9/l;->B:Lh9/bs;

    .line 59
    .line 60
    if-ne v4, v2, :cond_1

    .line 61
    .line 62
    :cond_0
    new-instance v4, Le0/cv;

    .line 63
    .line 64
    const/16 v2, 0xf

    .line 65
    .line 66
    invoke-direct {v4, p2, p0, p4, v2}, Le0/cv;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 67
    .line 68
    .line 69
    invoke-virtual {p7, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    :cond_1
    check-cast v4, Lp69/g;

    .line 73
    .line 74
    invoke-virtual {p7, v5}, Lh9/bf;->Z(Z)V

    .line 75
    .line 76
    .line 77
    goto :goto_0

    .line 78
    :cond_2
    const v2, -0x7841bbf2

    .line 79
    .line 80
    .line 81
    invoke-virtual {p7, v2}, Lh9/bf;->CD(I)V

    .line 82
    .line 83
    .line 84
    invoke-virtual {p7, v5}, Lh9/bf;->Z(Z)V

    .line 85
    .line 86
    .line 87
    const/4 v4, 0x0

    .line 88
    :goto_0
    iget-object v5, p1, Ld98/mm;->WM:Ld98/bg6;

    .line 89
    .line 90
    move-object v6, p5

    .line 91
    move-object v7, p6

    .line 92
    move-object p0, v3

    .line 93
    move v3, p3

    .line 94
    move-object p1, p7

    .line 95
    const/4 v2, 0x0

    .line 96
    const/16 p2, 0x180

    .line 97
    .line 98
    invoke-static/range {v0 .. v10}, Lcom/anthropic/claude/chat/bottomsheet/q;->F(Ljava/util/List;IZZLp69/g;Ld98/bg6;Lp69/b;Lp69/b;Lh34/g9;Lh9/m;I)V

    .line 99
    .line 100
    .line 101
    return-void
.end method

.method public static final F(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLink;Ld98/mm;Ll08/j;Lp90/b8;Lp69/b;Lh9/m;I)V
    .locals 9

    .line 1
    sget-object v0, Lm4/cm;->F:Lh9/b0;

    .line 2
    .line 3
    check-cast p5, Lh9/bf;

    .line 4
    .line 5
    invoke-virtual {p5, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v7

    .line 9
    check-cast v7, Lm4/cg;

    .line 10
    .line 11
    shr-int/lit8 v0, p6, 0x6

    .line 12
    .line 13
    and-int/lit8 v4, v0, 0xe

    .line 14
    .line 15
    and-int/lit8 v6, p6, 0x70

    .line 16
    .line 17
    or-int/2addr v4, v6

    .line 18
    move-object v0, p2

    .line 19
    move-object v1, p1

    .line 20
    move-object v3, p5

    .line 21
    const/4 v2, 0x0

    .line 22
    const/4 v5, 0x4

    .line 23
    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/chat/bottomsheet/bq;->F(Ll08/j;Ld98/mm;Lp69/b;Lh9/m;II)Lp69/g;

    .line 24
    .line 25
    .line 26
    move-result-object p2

    .line 27
    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLink;->B:Lk09/lq;

    .line 28
    .line 29
    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLink;->C:Ljava/lang/String;

    .line 30
    .line 31
    if-nez v1, :cond_0

    .line 32
    .line 33
    iget-object v1, v0, Lk09/lq;->B:Ljava/lang/String;

    .line 34
    .line 35
    :cond_0
    const/4 v3, 0x0

    .line 36
    const/4 v4, 0x0

    .line 37
    const/16 v5, 0xfe

    .line 38
    .line 39
    invoke-static/range {v0 .. v5}, Lk09/lq;->B(Lk09/lq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Lk09/lq;

    .line 40
    .line 41
    .line 42
    move-result-object v8

    .line 43
    invoke-virtual {p5, v7}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 44
    .line 45
    .line 46
    move-result v3

    .line 47
    invoke-virtual {p5, v8}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 48
    .line 49
    .line 50
    move-result v0

    .line 51
    or-int/2addr v3, v0

    .line 52
    and-int/lit16 v0, p6, 0x1c00

    .line 53
    .line 54
    xor-int/lit16 v0, v0, 0xc00

    .line 55
    .line 56
    const/4 v1, 0x1

    .line 57
    const/16 v2, 0x800

    .line 58
    .line 59
    if-le v0, v2, :cond_1

    .line 60
    .line 61
    invoke-virtual {p5, p3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-nez v0, :cond_2

    .line 66
    .line 67
    :cond_1
    and-int/lit16 v0, p6, 0xc00

    .line 68
    .line 69
    if-eq v0, v2, :cond_2

    .line 70
    .line 71
    const/4 v1, 0x0

    .line 72
    :cond_2
    or-int/2addr v3, v1

    .line 73
    xor-int/lit8 p0, v6, 0x30

    .line 74
    .line 75
    const/16 v4, 0x20

    .line 76
    .line 77
    const/4 v6, 0x1

    .line 78
    if-le p0, v4, :cond_3

    .line 79
    .line 80
    invoke-virtual {p5, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-nez v0, :cond_4

    .line 85
    .line 86
    :cond_3
    and-int/lit8 v0, p6, 0x30

    .line 87
    .line 88
    if-eq v0, v4, :cond_4

    .line 89
    .line 90
    const/4 v6, 0x0

    .line 91
    :cond_4
    or-int/2addr v6, v3

    .line 92
    new-instance v0, Le00/l3;

    .line 93
    .line 94
    move-object v1, v7

    .line 95
    move-object v2, v8

    .line 96
    move-object v3, p3

    .line 97
    move-object v4, p1

    .line 98
    const/4 v5, 0x1

    .line 99
    invoke-direct/range {v0 .. v5}, Le00/l3;-><init>(Lm4/cg;Lk09/lq;Lp90/b8;Ld98/mm;B)V

    .line 100
    .line 101
    .line 102
    invoke-static {p5, v6, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 103
    .line 104
    .line 105
    move-result-object v1

    .line 106
    check-cast v1, Lp69/b;

    .line 107
    .line 108
    const/4 v2, 0x1

    .line 109
    const/16 v4, 0x20

    .line 110
    .line 111
    if-le p0, v4, :cond_5

    .line 112
    .line 113
    invoke-virtual {p5, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 114
    .line 115
    .line 116
    move-result v0

    .line 117
    if-nez v0, :cond_6

    .line 118
    .line 119
    :cond_5
    and-int/lit8 v0, p6, 0x30

    .line 120
    .line 121
    if-eq v0, v4, :cond_6

    .line 122
    .line 123
    const/4 v2, 0x0

    .line 124
    :cond_6
    invoke-virtual {p5, v8}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    or-int/2addr v0, v2

    .line 129
    new-instance v2, Le00/l4;

    .line 130
    .line 131
    invoke-direct {v2, p1, v8, v5}, Le00/l4;-><init>(Ld98/mm;Lk09/lq;B)V

    .line 132
    .line 133
    .line 134
    invoke-static {p5, v0, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 135
    .line 136
    .line 137
    move-result-object v2

    .line 138
    check-cast v2, Lp69/b;

    .line 139
    .line 140
    invoke-virtual {p5, p2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    invoke-virtual {p5, v8}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    move-result v3

    .line 148
    or-int/2addr v0, v3

    .line 149
    new-instance v3, Le00/l5;

    .line 150
    .line 151
    invoke-direct {v3, p2, v8, v5}, Le00/l5;-><init>(Lp69/g;Lk09/lq;B)V

    .line 152
    .line 153
    .line 154
    invoke-static {p5, v0, v3}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 155
    .line 156
    .line 157
    move-result-object v3

    .line 158
    check-cast v3, Lp69/b;

    .line 159
    .line 160
    const v6, 0xe000

    .line 161
    .line 162
    .line 163
    and-int/2addr v6, p6

    .line 164
    move-object v0, v8

    .line 165
    move-object v4, p4

    .line 166
    move-object v5, p5

    .line 167
    invoke-static/range {v0 .. v6}, Ld73/l;->B1(Lk09/lq;Lp69/b;Lp69/b;Lp69/b;Lp69/b;Lh9/m;I)V

    .line 168
    .line 169
    .line 170
    return-void
.end method

.method public static final G(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLocalImage;Ld98/mm;Ll08/j;ZLe32/k0;Lp69/b;Lp69/b;Lh9/bf;)V
    .locals 18

    move-object/from16 v10, p0

    iget v0, v10, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLocalImage;->C:I

    move-object/from16 v8, p7

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    new-instance v2, Le00/g6;

    const/4 v3, 0x4

    invoke-direct {v2, v10, v3}, Le00/g6;-><init>(Ljava/lang/Object;B)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/b;

    const/4 v2, 0x2

    const/4 v15, 0x0

    invoke-static {v0, v1, v8, v15, v2}, Lf0/bd;->D(ILp69/b;Lh9/m;II)Lf0/d;

    move-result-object v11

    const v0, 0x5b501ba9

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v10, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLocalImage;->B:Ljava/util/List;

    new-instance v14, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {v0, v1}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v14, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    const/4 v3, 0x0

    :goto_0
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    move-object/from16 v13, p4

    if-eqz v0, :cond_c

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    add-int/lit8 v17, v3, 0x1

    if-ltz v3, :cond_b

    check-cast v9, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLocalImage$b;

    iget-object v0, v9, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLocalImage$b;->C:Ljava/lang/String;

    const v1, 0x57e1093f

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C8(ILjava/lang/Object;)V

    iget-object v4, v9, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLocalImage$b;->F:Lc84/cs;

    if-nez v4, :cond_0

    const v0, 0x57e11bb5

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v9, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLocalImage$b;->D:Ljava/lang/String;

    invoke-static {v13, v0, v8}, Lcom/anthropic/claude/chat/bottomsheet/fl;->Q(Le32/k0;Ljava/lang/String;Lh9/m;)Lc84/cs;

    move-result-object v4

    :goto_1
    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_0
    const v0, 0x57e118ae

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_1

    :goto_2
    invoke-virtual {v8, v3}, Lh9/bf;->J(I)Z

    move-result v0

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Ld93/bh;

    invoke-direct {v1, v3, v11}, Ld93/bh;-><init>(ILf0/d;)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/b;

    const v0, 0x75f9dea2

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v3, v9, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLocalImage$b;->D:Ljava/lang/String;

    if-nez v3, :cond_1

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    const/4 v12, 0x0

    goto :goto_3

    :cond_1
    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v13}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    or-int v6, v0, v2

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/fk;

    move-object v2, v13

    move-object v5, v9

    invoke-direct/range {v0 .. v5}, Lcom/anthropic/claude/chat/bottomsheet/fk;-><init>(Lp69/b;Le32/k0;Ljava/lang/String;Lc84/cs;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLocalImage$b;)V

    invoke-static {v8, v6, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lp69/j;

    move-object v6, v8

    const/4 v2, 0x0

    const/4 v7, 0x6

    invoke-static/range {v2 .. v7}, Lh9/j;->BM(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lp69/j;Lh9/m;I)Lh9/c6;

    move-result-object v0

    invoke-interface {v0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lcom/anthropic/claude/chat/bottomsheet/d3;

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    :goto_3
    iget-object v2, v9, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLocalImage$b;->B:Ljava/lang/String;

    if-nez v2, :cond_2

    const v0, -0x5bba2787

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    const/4 v2, 0x0

    goto :goto_4

    :cond_2
    const v0, -0x5bba2786

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v9, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLocalImage$b;->D:Ljava/lang/String;

    const/16 v1, 0x8

    invoke-static {v13, v0, v2, v8, v1}, Lcom/anthropic/claude/chat/bottomsheet/fl;->R(Le32/k0;Ljava/lang/String;Ljava/lang/String;Lh9/m;I)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    move-object v2, v0

    :cond_3
    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    :goto_4
    iget-object v3, v9, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLocalImage$b;->C:Ljava/lang/String;

    const/4 v1, 0x1

    if-eqz v12, :cond_4

    iget-boolean v0, v12, Lcom/anthropic/claude/chat/bottomsheet/d3;->C:Z

    if-eq v0, v1, :cond_5

    :cond_4
    iget-object v0, v9, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLocalImage$b;->F:Lc84/cs;

    const/4 v5, 0x0

    if-eqz v0, :cond_6

    iget-boolean v0, v9, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLocalImage$b;->G:Z

    if-nez v0, :cond_6

    :cond_5
    const/4 v5, 0x1

    :cond_6
    iget-object v0, v9, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLocalImage$b;->B:Ljava/lang/String;

    if-eqz v0, :cond_8

    if-eqz v12, :cond_7

    iget-boolean v0, v12, Lcom/anthropic/claude/chat/bottomsheet/d3;->D:Z

    if-eq v0, v1, :cond_8

    :cond_7
    iget-object v0, v9, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLocalImage$b;->F:Lc84/cs;

    const/4 v6, 0x0

    if-eqz v0, :cond_9

    iget-boolean v0, v9, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLocalImage$b;->G:Z

    if-nez v0, :cond_9

    :cond_8
    const/4 v6, 0x1

    :cond_9
    new-instance v1, Le00/jd;

    invoke-direct/range {v1 .. v6}, Le00/jd;-><init>(Ljava/lang/String;Ljava/lang/String;Lc84/cs;ZZ)V

    const/4 v0, 0x0

    if-eqz v12, :cond_a

    iget-object v0, v12, Lcom/anthropic/claude/chat/bottomsheet/d3;->B:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$MarkupImage;

    :cond_a
    new-instance v2, Lp51/k;

    invoke-direct {v2, v1, v0}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    invoke-virtual {v14, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move/from16 v3, v17

    goto/16 :goto_0

    :cond_b
    invoke-static {}, Lp52/v;->B3()V

    throw v15

    :cond_c
    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    invoke-static {v14}, Lp52/b3;->B7(Ljava/lang/Iterable;)Lp51/k;

    move-result-object v0

    iget-object v3, v0, Lp51/k;->CF:Ljava/lang/Object;

    check-cast v3, Ljava/util/List;

    iget-object v0, v0, Lp51/k;->CG:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    iget-object v1, v11, Lf0/b8;->G:Lb16/b9;

    iget-object v1, v1, Lb16/b9;->CH:Ljava/lang/Object;

    check-cast v1, Lh9/cf;

    invoke-virtual {v1}, Lh9/cf;->N()I

    move-result v1

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$MarkupImage;

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual/range {p7 .. p7}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    if-nez v0, :cond_d

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v7, v0, :cond_e

    :cond_d
    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    move-object v7, v3

    :cond_e
    check-cast v7, Ljava/util/List;

    if-nez v4, :cond_f

    const v0, 0xec616b8

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    const/4 v2, 0x0

    goto :goto_5

    :cond_f
    const v0, 0xec616b9

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v0, p2

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v13}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int v6, v1, v0

    new-instance v0, Le00/gd;

    move-object/from16 v1, p2

    move-object v2, v10

    move-object v3, v13

    const/4 v5, 0x4

    invoke-direct/range {v0 .. v5}, Le00/gd;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v6, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lp69/b;

    invoke-virtual {v8, v15}, Lh9/bf;->Z(Z)V

    :goto_5
    invoke-virtual/range {p4 .. p4}, Le32/k0;->S0()Le32/h0;

    move-result-object v0

    iget-object v3, v0, Le32/h0;->C:Ljava/lang/String;

    move-object/from16 v6, p1

    iget-object v4, v6, Ld98/mm;->WM:Ld98/bg6;

    const-class v0, Lh34/g9;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lh34/g9;

    iget-boolean v0, v10, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLocalImage;->D:Z

    if-nez v0, :cond_10

    iget-object v0, v6, Ld98/mm;->WM:Ld98/bg6;

    move/from16 v1, p3

    invoke-virtual {v0, v1}, Ld98/bg6;->C(Z)Z

    move-result v0

    const/4 v6, 0x0

    if-eqz v0, :cond_11

    :cond_10
    const/4 v6, 0x1

    :cond_11
    iget-boolean v0, v10, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewLocalImage;->D:Z

    if-nez v0, :cond_12

    move-object/from16 p6, p5

    :cond_12
    move-object v0, v7

    move-object v1, v11

    move-object/from16 v7, p6

    move-object v9, v8

    const/4 v8, 0x0

    const/4 v10, 0x0

    invoke-static/range {v0 .. v10}, Ld73/p;->T(Ljava/util/List;Lf0/d;Lp69/b;Ljava/lang/String;Ld98/bg6;Lh34/g9;ZLp69/b;Lj6/w;Lh9/m;I)V

    return-void
.end method

.method public static final H(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewProjectDocument;Ld98/mm;Lp69/b;Lh9/m;I)V
    .locals 11

    new-instance v0, Le00/fw;

    const/4 v1, 0x6

    invoke-direct {v0, v1}, Le00/fw;-><init>(B)V

    const/4 v7, 0x0

    invoke-static {p3, v7, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v0, p3}, Ll01/b;->P(Lp69/b;Lh9/m;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lh9/c6;

    invoke-interface {v3}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lh36/bn;

    move-object v4, p3

    check-cast v4, Lh9/bf;

    invoke-virtual {v4, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v6

    and-int/lit8 v0, p4, 0x70

    xor-int/lit8 v0, v0, 0x30

    const/4 v1, 0x1

    const/16 v2, 0x20

    if-le v0, v2, :cond_0

    invoke-virtual {v4, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    and-int/lit8 v0, p4, 0x30

    if-eq v0, v2, :cond_1

    const/4 v1, 0x0

    :cond_1
    or-int/2addr v6, v1

    and-int/lit8 v0, p4, 0xe

    xor-int/lit8 v0, v0, 0x6

    const/4 v1, 0x1

    const/4 v2, 0x4

    if-le v0, v2, :cond_2

    invoke-virtual {v4, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    :cond_2
    and-int/lit8 v0, p4, 0x6

    if-eq v0, v2, :cond_3

    const/4 v1, 0x0

    :cond_3
    or-int/2addr v1, v6

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/ff;

    invoke-direct {v0, p1, p0, v3}, Lcom/anthropic/claude/chat/bottomsheet/ff;-><init>(Ld98/mm;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewProjectDocument;Lh9/c6;)V

    invoke-static {p3, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {p3, v5, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v4, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld98/ds6;

    const/16 v2, 0x12

    invoke-direct {v1, v3, v2}, Ld98/ds6;-><init>(Lh9/c6;B)V

    invoke-static {p3, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lp69/b;

    invoke-virtual {v4, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld98/ds6;

    const/16 v2, 0x13

    invoke-direct {v1, v3, v2}, Ld98/ds6;-><init>(Lh9/c6;B)V

    invoke-static {p3, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lp69/b;

    invoke-virtual {v4, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld98/ds6;

    const/16 v2, 0x14

    invoke-direct {v1, v3, v2}, Ld98/ds6;-><init>(Lh9/c6;B)V

    invoke-static {p3, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v5, v6, v0, p3, v7}, Lj78/bj;->W(Lp69/b;Lp69/b;Lp69/b;Lh9/m;I)V

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewProjectDocument;->D:Ljava/lang/String;

    invoke-interface {v3}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lh36/bn;

    iget-object p1, p1, Ld98/mm;->WM:Ld98/bg6;

    invoke-virtual {p1, v7, v7}, Ld98/bg6;->F(ZLjava/lang/String;)Le81/h3;

    move-result-object v2

    shl-int/lit8 v3, p4, 0x3

    and-int/lit16 v9, v3, 0x1c00

    move-object v3, p2

    move-object v8, p3

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/16 v10, 0xf0

    invoke-static/range {v0 .. v10}, Lh36/b;->S(Ljava/lang/String;Lh36/bn;Le81/h5;Lp69/b;Lh35/bp;Lh35/c2;Lh35/c1;Lg92/t;Lh9/m;II)V

    return-void
.end method

.method public static final J(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewReplyFiles;Ld98/mm;Ll08/j;Ld98/bb2;Le32/k0;Lp69/b;Lh9/bf;)V
    .locals 10

    move-object v3, p5

    const-class v0, Lh34/g9;

    move-object/from16 v8, p6

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lh34/g9;

    invoke-virtual {v8, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, p3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Le00/lx;

    const/4 v2, 0x0

    invoke-direct {v1, p1, p2, p3, v2}, Le00/lx;-><init>(Ld98/mm;Ll08/j;Ld98/bb2;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lp69/g;

    invoke-virtual {p4}, Le32/k0;->RX()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p1, Ld98/mm;->W6:Le92/l4;

    invoke-virtual {v0}, Le92/l4;->F()Le32/p2;

    move-result-object v0

    invoke-static {v0}, Le32/k7;->V(Le32/p2;)Z

    move-result v0

    if-nez v0, :cond_0

    const v0, -0x145dfc32

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, p4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Le0/cv;

    const/16 v5, 0x12

    invoke-direct {v1, p2, p0, p4, v5}, Le0/cv;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object p5

    check-cast p5, Lp69/g;

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_0
    const v0, -0x145a6709

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v2}, Lh9/bf;->Z(Z)V

    const/4 p5, 0x0

    :goto_0
    iget-object p4, p1, Ld98/mm;->WM:Ld98/bg6;

    invoke-virtual {v8, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int p3, v0, v1

    new-instance v0, Ld48/c;

    move-object v1, p2

    move-object v2, p0

    move-object v5, p1

    const/4 v6, 0x0

    const/16 v7, 0x17

    invoke-direct/range {v0 .. v7}, Ld48/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZB)V

    invoke-static {v8, p3, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lp69/j;

    move-object v1, p0

    move-object v2, p5

    move-object v6, v4

    move-object v4, v3

    move-object v3, p4

    move-object v7, v9

    const/16 v9, 0x8

    invoke-static/range {v1 .. v9}, Lcom/anthropic/claude/chat/bottomsheet/q;->L(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewReplyFiles;Lp69/g;Ld98/bg6;Lp69/b;Lp69/j;Lp69/g;Lh34/g9;Lh9/m;I)V

    return-void
.end method

.method public static final K(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewSentAttachment;Ld98/mm;Ll08/j;Lp69/b;Lh9/m;I)V
    .locals 10

    .line 1
    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewSentAttachment;->B:Ljava/lang/String;

    .line 2
    .line 3
    shr-int/lit8 v9, p5, 0x3

    .line 4
    .line 5
    and-int/lit8 v1, v9, 0xe

    .line 6
    .line 7
    invoke-static {p1, v0, p4, v1}, Ld72/nh;->BZ(Ld98/mm;Ljava/lang/String;Lh9/m;I)Ld98/d07;

    .line 8
    .line 9
    .line 10
    move-result-object v7

    .line 11
    instance-of v0, v7, Ld98/d05;

    .line 12
    .line 13
    if-eqz v0, :cond_0

    .line 14
    .line 15
    check-cast v7, Ld98/d05;

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v7, 0x0

    .line 19
    :goto_0
    const/4 v0, 0x0

    .line 20
    if-eqz v7, :cond_1

    .line 21
    .line 22
    iget-object v1, v7, Ld98/d05;->P:Ljava/util/List;

    .line 23
    .line 24
    if-eqz v1, :cond_1

    .line 25
    .line 26
    iget v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewSentAttachment;->C:I

    .line 27
    .line 28
    invoke-static {v1, v0}, Lp52/b2;->C4(Ljava/util/List;I)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    check-cast v0, Lc84/g6;

    .line 33
    .line 34
    :cond_1
    const/4 v1, 0x0

    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    iget-object v1, v0, Lc84/g6;->G:Ljava/lang/String;

    .line 38
    .line 39
    :cond_2
    const/4 v2, 0x0

    .line 40
    invoke-static {v1, p4, v2}, Lh36/b;->BH(Ljava/lang/String;Lh9/m;I)Lh36/d;

    .line 41
    .line 42
    .line 43
    move-result-object v8

    .line 44
    if-nez v0, :cond_5

    .line 45
    .line 46
    new-instance v0, Lc84/g6;

    .line 47
    .line 48
    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewSentAttachment;->D:Ljava/lang/String;

    .line 49
    .line 50
    if-nez v1, :cond_3

    .line 51
    .line 52
    const-string v1, ""

    .line 53
    .line 54
    :cond_3
    const-string v3, ""

    .line 55
    .line 56
    const/4 v4, 0x0

    .line 57
    const/4 v5, 0x0

    .line 58
    const/16 v6, 0x71

    .line 59
    .line 60
    invoke-direct/range {v0 .. v6}, Lc84/g6;-><init>(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    .line 61
    .line 62
    .line 63
    if-eqz v7, :cond_4

    .line 64
    .line 65
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    .line 67
    .line 68
    iget-object v1, v8, Lh36/d;->CH:Ljava/lang/String;

    .line 69
    .line 70
    if-eqz v1, :cond_4

    .line 71
    .line 72
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 73
    .line 74
    .line 75
    move-result v1

    .line 76
    if-nez v1, :cond_5

    .line 77
    .line 78
    :cond_4
    const/4 v0, 0x0

    .line 79
    :cond_5
    and-int/lit16 v1, v9, 0x38e

    .line 80
    .line 81
    invoke-static {p1, v0, p3, p4, v1}, Ld72/nh;->J(Ld98/mm;Ljava/lang/Object;Lp69/b;Lh9/m;I)V

    .line 82
    .line 83
    .line 84
    const v1, 0x7f140c17

    .line 85
    .line 86
    .line 87
    invoke-static {v1, p4}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    .line 88
    .line 89
    .line 90
    move-result-object v3

    .line 91
    if-eqz v0, :cond_a

    .line 92
    .line 93
    iget-object v1, v0, Lc84/g6;->G:Ljava/lang/String;

    .line 94
    .line 95
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 96
    .line 97
    .line 98
    const/4 v4, 0x0

    .line 99
    if-eqz v1, :cond_6

    .line 100
    .line 101
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    if-nez v1, :cond_8

    .line 106
    .line 107
    :cond_6
    iget-object v1, v8, Lh36/d;->CH:Ljava/lang/String;

    .line 108
    .line 109
    if-eqz v1, :cond_7

    .line 110
    .line 111
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 112
    .line 113
    .line 114
    move-result v1

    .line 115
    if-nez v1, :cond_8

    .line 116
    .line 117
    :cond_7
    move-object v4, v0

    .line 118
    :cond_8
    if-eqz v4, :cond_a

    .line 119
    .line 120
    iget-object v5, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewSentAttachment;->B:Ljava/lang/String;

    .line 121
    .line 122
    iget v6, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewSentAttachment;->C:I

    .line 123
    .line 124
    invoke-virtual {p1}, Ld98/mm;->F3()Z

    .line 125
    .line 126
    .line 127
    move-result v1

    .line 128
    invoke-static {v4}, Lb96/b;->B1(Lc84/g6;)Lc84/cl;

    .line 129
    .line 130
    .line 131
    move-result-object v2

    .line 132
    if-eqz v2, :cond_9

    .line 133
    .line 134
    invoke-static {v2, v3, v1}, Lcom/anthropic/claude/chat/bottomsheet/bp;->B(Lc84/cl;Ljava/lang/String;Z)Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewBlob;

    .line 135
    .line 136
    .line 137
    move-result-object v3

    .line 138
    if-nez v3, :cond_b

    .line 139
    .line 140
    :cond_9
    new-instance v3, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewSentAttachment;

    .line 141
    .line 142
    iget-object v1, v4, Lc84/g6;->C:Ljava/lang/String;

    .line 143
    .line 144
    invoke-direct {v3, v5, v6, v1}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewSentAttachment;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    .line 145
    .line 146
    .line 147
    invoke-static {v4}, Ld74/bm;->BX(Lc84/g6;)Z

    .line 148
    .line 149
    .line 150
    move-result v1

    .line 151
    if-nez v1, :cond_b

    .line 152
    .line 153
    :cond_a
    const/4 v3, 0x0

    .line 154
    :cond_b
    const/4 v7, 0x0

    .line 155
    if-eqz v3, :cond_10

    .line 156
    .line 157
    check-cast p4, Lh9/bf;

    .line 158
    .line 159
    const v0, 0x35384948

    .line 160
    .line 161
    .line 162
    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    .line 163
    .line 164
    .line 165
    sget-object v0, Ll01/n;->C:Lh9/b7;

    .line 166
    .line 167
    invoke-virtual {p4, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    .line 168
    .line 169
    .line 170
    move-result-object v4

    .line 171
    check-cast v4, Ljava/lang/Boolean;

    .line 172
    .line 173
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 174
    .line 175
    .line 176
    move-result v5

    .line 177
    invoke-virtual {p4, v5}, Lh9/bf;->M(Z)Z

    .line 178
    .line 179
    .line 180
    move-result v6

    .line 181
    and-int/lit16 v0, p5, 0x380

    .line 182
    .line 183
    xor-int/lit16 v0, v0, 0x180

    .line 184
    .line 185
    const/4 v1, 0x1

    .line 186
    const/16 v2, 0x100

    .line 187
    .line 188
    if-le v0, v2, :cond_c

    .line 189
    .line 190
    invoke-virtual {p4, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 191
    .line 192
    .line 193
    move-result v0

    .line 194
    if-nez v0, :cond_d

    .line 195
    .line 196
    :cond_c
    and-int/lit16 v0, p5, 0x180

    .line 197
    .line 198
    if-eq v0, v2, :cond_d

    .line 199
    .line 200
    const/4 v1, 0x0

    .line 201
    :cond_d
    or-int/2addr v6, v1

    .line 202
    and-int/lit8 v0, p5, 0xe

    .line 203
    .line 204
    xor-int/lit8 v0, v0, 0x6

    .line 205
    .line 206
    const/4 v1, 0x1

    .line 207
    const/4 v2, 0x4

    .line 208
    if-le v0, v2, :cond_e

    .line 209
    .line 210
    invoke-virtual {p4, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    if-nez v0, :cond_f

    .line 215
    .line 216
    :cond_e
    and-int/lit8 v0, p5, 0x6

    .line 217
    .line 218
    if-eq v0, v2, :cond_f

    .line 219
    .line 220
    const/4 v1, 0x0

    .line 221
    :cond_f
    or-int/2addr v1, v6

    .line 222
    invoke-virtual {p4, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 223
    .line 224
    .line 225
    move-result v0

    .line 226
    or-int/2addr v0, v1

    .line 227
    new-instance v1, Lcom/anthropic/claude/chat/bottomsheet/fg;

    .line 228
    .line 229
    invoke-direct {v1, v5, p2, p0, v3}, Lcom/anthropic/claude/chat/bottomsheet/fg;-><init>(ZLl08/j;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewSentAttachment;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;)V

    .line 230
    .line 231
    .line 232
    invoke-static {p4, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    check-cast v0, Lp69/j;

    .line 237
    .line 238
    invoke-static {v3, v4, v0, p4}, Lh9/j;->P(Ljava/lang/Object;Ljava/lang/Object;Lp69/j;Lh9/m;)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {p4, v7}, Lh9/bf;->Z(Z)V

    .line 242
    .line 243
    .line 244
    return-void

    .line 245
    :cond_10
    check-cast p4, Lh9/bf;

    .line 246
    .line 247
    const v1, 0x353db5be

    .line 248
    .line 249
    .line 250
    invoke-virtual {p4, v1}, Lh9/bf;->CD(I)V

    .line 251
    .line 252
    .line 253
    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewSentAttachment;->D:Ljava/lang/String;

    .line 254
    .line 255
    iget-object p1, p1, Ld98/mm;->WM:Ld98/bg6;

    .line 256
    .line 257
    invoke-virtual {p1, v7, v7}, Ld98/bg6;->F(ZLjava/lang/String;)Le81/h3;

    .line 258
    .line 259
    .line 260
    move-result-object v2

    .line 261
    and-int/lit16 v6, p5, 0x1c00

    .line 262
    .line 263
    const v3, 0x8000

    .line 264
    .line 265
    .line 266
    or-int/2addr v6, v3

    .line 267
    move-object v3, p3

    .line 268
    move-object v4, v8

    .line 269
    move-object v5, p4

    .line 270
    invoke-static/range {v0 .. v7}, Lh36/b;->K(Lc84/g6;Ljava/lang/String;Le81/h3;Lp69/b;Lh36/d;Lh9/m;II)V

    .line 271
    .line 272
    .line 273
    invoke-virtual {p4, v7}, Lh9/bf;->Z(Z)V

    .line 274
    .line 275
    .line 276
    return-void
.end method

.method public static final L(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SelectText;Ld98/mm;Ll08/j;Lh9/bf;)V
    .locals 12

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SelectText;->B:Ljava/lang/String;

    const/4 v1, 0x0

    invoke-static {p1, p0, p3, v1}, Ld72/nh;->BZ(Ld98/mm;Ljava/lang/String;Lh9/m;I)Ld98/d07;

    move-result-object v7

    invoke-virtual {p3, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v8

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/fh;

    const-string v5, "c1bebb4ca5f4"

    const-string v4, ""

    move-object v2, p2

    const/4 v3, 0x0

    const/4 v6, 0x1

    invoke-direct/range {v0 .. v6}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    invoke-static {p3, v8, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp70/m;

    check-cast v0, Lp69/b;

    invoke-static {p1, v7, v0, p3, v1}, Ld72/nh;->J(Ld98/mm;Ljava/lang/Object;Lp69/b;Lh9/m;I)V

    iget-object v0, p1, Ld98/mm;->Q2:Le92/dl;

    invoke-virtual {v0}, Le92/dl;->K()Z

    move-result v0

    xor-int/lit8 v8, v0, 0x1

    invoke-virtual {p1}, Ld98/mm;->F3()Z

    move-result v9

    invoke-virtual {p3, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld45/cr;

    const/16 v2, 0x1c

    invoke-direct {v1, p2, v2}, Ld45/cr;-><init>(Ll08/j;B)V

    invoke-static {p3, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lp69/b;

    invoke-virtual {p3, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Ld45/cr;

    const/16 v2, 0x1d

    invoke-direct {v1, p2, v2}, Ld45/cr;-><init>(Ll08/j;B)V

    invoke-static {p3, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lp69/b;

    move-object p0, p3

    const/4 p1, 0x0

    invoke-static/range {v7 .. v13}, Ld75/j;->T(Ld98/d07;ZZLp69/b;Lp69/b;Lh9/m;I)V

    return-void
.end method

.method public static final M(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCode;Ld98/mm;Lp69/b;Lh9/m;I)V
    .locals 8

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCode;->B:Ljava/lang/String;

    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCode;->C:Ljava/lang/String;

    invoke-virtual {p1}, Ld98/mm;->F3()Z

    move-result v2

    iget-object p1, p1, Ld98/mm;->ZQ:Ld45/bx;

    const/4 v5, 0x0

    if-nez p1, :cond_0

    move-object v3, p3

    check-cast v3, Lh9/bf;

    const v4, 0x2b74e8b3

    invoke-virtual {v3, v4}, Lh9/bf;->CD(I)V

    invoke-virtual {v3, v5}, Lh9/bf;->Z(Z)V

    const/4 v4, 0x0

    goto :goto_0

    :cond_0
    move-object v3, p3

    check-cast v3, Lh9/bf;

    const v4, -0x512dc6f2

    invoke-virtual {v3, v4}, Lh9/bf;->CD(I)V

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {p1, v3, v4}, Ld45/bx;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Le89/qs;

    invoke-virtual {v3, v5}, Lh9/bf;->Z(Z)V

    :goto_0
    if-eqz v4, :cond_1

    iget-boolean v3, v4, Le89/qs;->K5:Z

    const/4 v4, 0x1

    if-ne v3, v4, :cond_1

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCode;->C:Ljava/lang/String;

    invoke-static {p0}, Lh96/f;->H(Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_2

    :cond_1
    const/4 v4, 0x0

    :cond_2
    shl-int/lit8 v3, p4, 0x3

    and-int/lit16 v6, v3, 0x1c00

    move-object v3, p2

    move-object v5, p3

    const/4 v7, 0x0

    invoke-static/range {v0 .. v7}, Ld72/nt;->B4(Ljava/lang/String;Ljava/lang/String;ZLp69/b;ZLh9/m;II)V

    return-void
.end method

.method public static final N(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$MarkupImage;Le32/k0;Ld98/mm;Lg37/j;Lp69/b;Lh9/m;I)V
    .locals 34

    move-object/from16 v8, p5

    check-cast v8, Lh9/bf;

    const v0, -0x5d272896

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v1, p6

    move-object/from16 v9, p0

    invoke-static {v8, v9, v1, v1}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v11, p1

    invoke-static {v8, v11, v1, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v15, p2

    invoke-static {v8, v15, v1, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p3

    invoke-static {v8, v2, v1, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v3, p4

    invoke-static {v8, v3, v1, v0}, Lg51/d;->GJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v6

    invoke-static {v8, v6}, Lg51/d;->J8(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_d

    iget-object v0, v9, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$MarkupImage;->D:Ljava/lang/String;

    shr-int/lit8 v7, v6, 0x3

    and-int/lit8 v1, v7, 0xe

    or-int/lit8 v4, v1, 0x8

    invoke-static {v11, v0, v8}, Lcom/anthropic/claude/chat/bottomsheet/fl;->Q(Le32/k0;Ljava/lang/String;Lh9/m;)Lc84/cs;

    move-result-object v12

    iget-object v3, v9, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$MarkupImage;->B:Le00/dm;

    instance-of v0, v3, Le00/dj;

    const/4 v13, 0x0

    if-eqz v0, :cond_3

    const v0, -0x4fe52770

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v9, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$MarkupImage;->D:Ljava/lang/String;

    check-cast v3, Le00/dj;

    iget-object v1, v3, Le00/dj;->B:Ljava/lang/String;

    invoke-static {v11, v0, v1, v8, v4}, Lcom/anthropic/claude/chat/bottomsheet/fl;->R(Le32/k0;Ljava/lang/String;Ljava/lang/String;Lh9/m;I)Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x0

    if-eqz v12, :cond_1

    const/4 v0, 0x0

    if-nez v4, :cond_0

    move-object v0, v12

    :cond_0
    if-eqz v0, :cond_1

    new-instance v5, Le00/dg;

    invoke-static {v0}, Ld98/zv;->BX(Lc84/cs;)Ld98/br7;

    move-result-object v0

    invoke-virtual/range {p1 .. p1}, Le32/k0;->S0()Le32/h0;

    move-result-object v1

    iget-object v1, v1, Le32/h0;->C:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ld98/br7;->B51(Ljava/lang/String;)Ld73/h;

    move-result-object v0

    invoke-direct {v5, v0}, Le00/dg;-><init>(Ld73/h;)V

    :cond_1
    if-nez v4, :cond_2

    iget-object v4, v3, Le00/dj;->B:Ljava/lang/String;

    :cond_2
    new-instance v0, Le00/dj;

    invoke-direct {v0, v4}, Le00/dj;-><init>(Ljava/lang/String;)V

    new-instance v4, Lp51/k;

    invoke-direct {v4, v0, v5}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_3
    instance-of v0, v3, Le00/dg;

    if-nez v0, :cond_4

    instance-of v0, v3, Le00/dk;

    if-nez v0, :cond_4

    sget-object v0, Le00/dh;->INSTANCE:Le00/dh;

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    instance-of v0, v3, Le00/dl;

    if-nez v0, :cond_4

    const v0, 0x5000d0f7

    invoke-static {v0, v13, v8}, Ld37/b5;->W(IZLh9/bf;)Lkotlin/NoWhenBranchMatchedException;

    move-result-object v0

    throw v0

    :cond_4
    const v0, 0x50016377

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v13}, Lh9/bf;->Z(Z)V

    new-instance v4, Lp51/k;

    invoke-direct {v4, v3, v13}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_0
    iget-object v10, v4, Lp51/k;->CF:Ljava/lang/Object;

    check-cast v10, Le00/dm;

    iget-object v3, v4, Lp51/k;->CG:Ljava/lang/Object;

    check-cast v3, Le00/dg;

    invoke-static {v8}, Lg35/k;->B(Lh9/m;)Lg35/j;

    move-result-object v14

    invoke-static {v10, v2, v15}, Lcom/anthropic/claude/chat/bottomsheet/fl;->P(Le00/dm;Lg37/j;Ld98/mm;)Lh51/q;

    move-result-object v16

    invoke-interface {v10}, Le00/dm;->getFileName()Ljava/lang/String;

    move-result-object v0

    const-string v4, "image/"

    const-string v5, "application/octet-stream"

    if-eqz v0, :cond_5

    invoke-static {v0, v5}, Lg25/bg;->D(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v22

    move-object/from16 v0, v22

    invoke-static {v0, v4, v13}, Lp79/b5;->C5(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_6

    :cond_5
    const/16 v22, 0x0

    :cond_6
    const/16 v23, 0x0

    if-eqz v3, :cond_7

    invoke-static {v3, v2, v15}, Lcom/anthropic/claude/chat/bottomsheet/fl;->P(Le00/dm;Lg37/j;Ld98/mm;)Lh51/q;

    move-result-object v23

    :cond_7
    const/16 v24, 0x0

    if-eqz v3, :cond_8

    invoke-virtual {v3}, Le00/dg;->getFileName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v5}, Lg25/bg;->D(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v24

    move-object/from16 v0, v24

    invoke-static {v0, v4, v13}, Lp79/b5;->C5(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_8

    const/16 v24, 0x0

    :cond_8
    iget-object v0, v9, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$MarkupImage;->H:Ljava/lang/String;

    move-object/from16 v25, v0

    const v0, 0x7f140b9f

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v17

    sget-object v0, Lh51/v;->B:Ljava/util/List;

    const-class v0, Lh51/t;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    new-instance v1, Lh48/d1;

    const/16 v2, 0x16

    invoke-direct {v1, v2}, Lh48/d1;-><init>(B)V

    invoke-static {v8, v13, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp69/g;

    move-object v4, v8

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v5, 0x6

    invoke-static/range {v0 .. v5}, Ll01/b;->Q(Lp77/c;Ljava/lang/Object;Ll01/bd;Lp69/g;Lh9/m;I)Ll55/c;

    move-result-object v3

    check-cast v3, Lh51/t;

    sget-object v0, Ll01/bf;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll01/bd;

    iget-object v0, v0, Ll01/bd;->B:Ll39/f;

    invoke-interface {v0}, Ll39/f;->D()Ll58/n;

    move-result-object v0

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v1, v2

    new-instance v2, Lh50/c7;

    const/4 v4, 0x2

    invoke-direct {v2, v3, v0, v4}, Lh50/c7;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v0, v8}, Lh9/j;->R(Lp69/b;Lh9/m;)V

    and-int/lit8 v0, v6, 0x70

    const/16 v1, 0x20

    if-eq v0, v1, :cond_9

    and-int/lit8 v0, v6, 0x40

    const/4 v4, 0x0

    if-eqz v0, :cond_a

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    :cond_9
    const/4 v4, 0x1

    :cond_a
    and-int/lit8 v0, v6, 0xe

    const/4 v1, 0x1

    const/4 v2, 0x4

    if-eq v0, v2, :cond_c

    and-int/lit8 v0, v6, 0x8

    if-eqz v0, :cond_b

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_c

    :cond_b
    const/4 v1, 0x0

    :cond_c
    or-int/2addr v1, v4

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v14}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v9, Lcom/anthropic/claude/chat/bottomsheet/fj;

    move-object/from16 v11, p0

    move-object v13, v10

    move-object/from16 v10, p1

    const/4 v15, 0x0

    invoke-direct/range {v9 .. v15}, Lcom/anthropic/claude/chat/bottomsheet/fj;-><init>(Le32/k0;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$MarkupImage;Lc84/cs;Le00/dm;Lg35/j;Lp58/f;)V

    invoke-static {v8, v0, v9}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v18

    check-cast v18, Lp69/k;

    and-int/lit16 v0, v7, 0x1c00

    move-object/from16 v19, p4

    move-object/from16 v20, v3

    move-object/from16 v28, v8

    move/from16 v29, v0

    const/16 v21, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v30, 0x0

    const/16 v31, 0xc20

    invoke-static/range {v16 .. v31}, Lh02/g;->Q(Lh51/q;Ljava/lang/String;Lp69/k;Lp69/b;Lh51/t;Lj6/w;Ljava/lang/String;Lh51/q;Ljava/lang/String;Ljava/lang/String;Lg12/j;Lc26/v;Lh9/m;III)V

    goto :goto_1

    :cond_d
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_e

    new-instance v32, Ld48/d;

    move/from16 v33, p6

    const/16 p5, 0x1a

    invoke-direct/range {v32 .. v39}, Ld48/d;-><init>(ILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v1, v32

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_e
    return-void
.end method

.method public static final P(Le00/dm;Lg37/j;Ld98/mm;)Lh51/q;
    .locals 5

    instance-of v0, p0, Le00/dj;

    if-eqz v0, :cond_0

    new-instance v0, Lh51/n;

    check-cast p0, Le00/dj;

    iget-object v1, p0, Le00/dj;->B:Ljava/lang/String;

    invoke-direct {v0, v1}, Lh51/n;-><init>(Ljava/lang/String;)V

    return-object v0

    :cond_0
    instance-of v0, p0, Le00/dg;

    if-eqz v0, :cond_1

    new-instance v3, Lh51/p;

    check-cast p0, Le00/dg;

    iget-object v0, p0, Le00/dg;->B:Ld73/h;

    iget-object p2, p2, Ld98/mm;->CK:Lg66/bg;

    iget-object v1, p2, Lg66/bg;->F:Ljava/lang/String;

    invoke-interface {v0, v1}, Ld73/h;->HP(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lf89/t;->BP(Lg37/j;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v3, p1}, Lh51/p;-><init>(Ljava/lang/String;)V

    return-object v3

    :cond_1
    instance-of v0, p0, Le00/dk;

    const/4 v3, 0x0

    if-eqz v0, :cond_2

    new-instance v0, Lh51/m;

    move-object v1, p0

    check-cast v1, Le00/dk;

    iget-object v1, v1, Le00/dk;->B:Lf88/mz;

    new-instance v2, Ld98/lf;

    const/16 v4, 0xc

    invoke-direct {v2, p2, p0, v3, v4}, Ld98/lf;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZB)V

    invoke-direct {v0, v1, v2}, Lh51/m;-><init>(Ljava/lang/Object;Lp69/g;)V

    return-object v0

    :cond_2
    sget-object v0, Le00/dh;->INSTANCE:Le00/dh;

    invoke-static {p0, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    new-instance v3, Lh51/m;

    invoke-virtual {p2}, Ld98/mm;->RZ()Le32/k0;

    move-result-object v0

    iget-object v0, v0, Le32/k0;->S1:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v1

    :cond_3
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v1, Ld98/m9;

    const/4 v2, 0x6

    invoke-direct {v1, p2, v2}, Ld98/m9;-><init>(Ld98/mm;B)V

    invoke-direct {v3, v0, v1}, Lh51/m;-><init>(Ljava/lang/Object;Lp69/g;)V

    return-object v3

    :cond_4
    instance-of v0, p0, Le00/dl;

    if-eqz v0, :cond_5

    new-instance v0, Lh51/k;

    check-cast p0, Le00/dl;

    iget-object v1, p0, Le00/dl;->B:Lc84/cc;

    invoke-direct {v0, v1}, Lh51/k;-><init>(Lc84/cc;)V

    return-object v0

    :cond_5
    invoke-static {}, Lo80/k;->X()V

    return-object v3
.end method

.method public static final Q(Le32/k0;Ljava/lang/String;Lh9/m;)Lc84/cs;
    .locals 5

    const/4 v2, 0x0

    new-array v0, v2, [Ljava/lang/Object;

    new-instance v1, Le00/fw;

    const/4 v3, 0x5

    invoke-direct {v1, v3}, Le00/fw;-><init>(B)V

    invoke-static {p2, v2, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp69/b;

    sget-object v2, Lcom/anthropic/claude/chat/bottomsheet/fl;->B:Lq09/d;

    invoke-static {v0, v2, v1, p2}, Li93/bm;->BG([Ljava/lang/Object;Lq09/d;Lp69/b;Lh9/m;)Lh9/c6;

    move-result-object v4

    invoke-static {p0, p1}, Lcom/anthropic/claude/chat/bottomsheet/fl;->S(Le32/k0;Ljava/lang/String;)Le32/bn;

    move-result-object p0

    const/4 v0, 0x0

    if-eqz p0, :cond_0

    iget-object v0, p0, Le32/bn;->B:Le38/bq;

    :cond_0
    instance-of v1, v0, Le38/bg;

    nop

    if-eqz v1, :cond_1

    check-cast v0, Le38/bg;

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    const/4 v3, 0x0

    if-eqz v0, :cond_2

    iget-object v3, v0, Le38/bg;->C:Lc84/cs;

    :cond_2
    move-object v0, p2

    check-cast v0, Lh9/bf;

    invoke-virtual {v0, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v0, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    new-instance v1, Le00/fm;

    const/16 v2, 0xa

    invoke-direct {v1, v3, v4, v2}, Le00/fm;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {p2, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v0, p2}, Lh9/j;->R(Lp69/b;Lh9/m;)V

    if-nez v3, :cond_3

    invoke-interface {v4}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc84/cs;

    return-object v0

    :cond_3
    return-object v3
.end method

.method public static final R(Le32/k0;Ljava/lang/String;Ljava/lang/String;Lh9/m;I)Ljava/lang/String;
    .locals 5

    and-int/lit8 v0, p4, 0x70

    xor-int/lit8 v0, v0, 0x30

    const/16 v1, 0x20

    if-le v0, v1, :cond_0

    move-object v0, p3

    check-cast v0, Lh9/bf;

    invoke-virtual {v0, p1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    and-int/lit8 v0, p4, 0x30

    const/4 v3, 0x0

    if-ne v0, v1, :cond_2

    :cond_1
    const/4 v3, 0x1

    :cond_2
    and-int/lit16 v0, p4, 0x380

    xor-int/lit16 v0, v0, 0x180

    const/16 v2, 0x100

    if-le v0, v2, :cond_3

    move-object v0, p3

    check-cast v0, Lh9/bf;

    invoke-virtual {v0, p2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_4

    :cond_3
    and-int/lit16 v0, p4, 0x180

    const/4 v1, 0x0

    if-ne v0, v2, :cond_5

    :cond_4
    const/4 v1, 0x1

    :cond_5
    or-int/2addr v1, v3

    check-cast p3, Lh9/bf;

    invoke-virtual {p3}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_6

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v3, v0, :cond_7

    :cond_6
    const/4 v0, 0x1

    new-array v3, v0, [Ljava/lang/String;

    invoke-virtual {p3, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7
    check-cast v3, [Ljava/lang/String;

    const/4 v2, 0x0

    aget-object v4, v3, v2

    if-nez v4, :cond_b

    invoke-static {p0, p1}, Lcom/anthropic/claude/chat/bottomsheet/fl;->S(Le32/k0;Ljava/lang/String;)Le32/bn;

    move-result-object p0

    const/4 v0, 0x0

    if-eqz p0, :cond_8

    iget-object v0, p0, Le32/bn;->B:Le38/bq;

    :cond_8
    instance-of v1, v0, Le38/bh;

    nop

    if-eqz v1, :cond_9

    check-cast v0, Le38/bh;

    goto :goto_0

    :cond_9
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_a

    invoke-interface {v0}, Le38/bh;->D6()Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_b

    :cond_a
    const/4 v4, 0x0

    :cond_b
    invoke-virtual {p3, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p3, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Le00/lw;

    invoke-direct {v1, v3, v4, v2}, Le00/lw;-><init>([Ljava/lang/String;Ljava/lang/String;B)V

    invoke-static {p3, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-static {v0, p3}, Lh9/j;->R(Lp69/b;Lh9/m;)V

    return-object v4
.end method

.method public static final S(Le32/k0;Ljava/lang/String;)Le32/bn;
    .locals 2

    const/4 v1, 0x0

    if-eqz p1, :cond_2

    invoke-virtual {p0}, Le32/k0;->TG()Ljava/util/List;

    move-result-object p0

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v0, v1

    check-cast v0, Le32/bn;

    iget-object v0, v0, Le32/bn;->B:Le38/bq;

    invoke-interface {v0}, Le38/bq;->B17()Lp82/c;

    move-result-object v0

    invoke-virtual {v0}, Lp82/c;->D()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    :cond_1
    check-cast v1, Le32/bn;

    :cond_2
    return-object v1
.end method

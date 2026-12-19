.class public abstract Lcom/anthropic/claude/chat/share/h;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Ll08/j;Le86/d8;Lp69/j;Lh9/m;I)V
    .locals 10

    .line 1
    check-cast p3, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x45a8cb75

    .line 4
    .line 5
    .line 6
    invoke-virtual {p3, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p3, p0, p4, p4}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p3, p1, p4, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {p3, p2, p4, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 18
    .line 19
    .line 20
    move-result v6

    .line 21
    invoke-static {p3, v6}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_1

    .line 26
    .line 27
    sget-object v0, Lm4/cm;->F:Lh9/b0;

    .line 28
    .line 29
    invoke-virtual {p3, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v4

    .line 33
    check-cast v4, Lm4/cg;

    .line 34
    .line 35
    invoke-virtual {p3}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v3

    .line 39
    sget-object v0, Lh9/l;->B:Lh9/bs;

    .line 40
    .line 41
    if-ne v3, v0, :cond_0

    .line 42
    .line 43
    invoke-static {p3}, Lh9/j;->B0(Lh9/m;)Lp90/b8;

    .line 44
    .line 45
    .line 46
    move-result-object v3

    .line 47
    invoke-virtual {p3, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 48
    .line 49
    .line 50
    :cond_0
    check-cast v3, Lp90/b8;

    .line 51
    .line 52
    invoke-virtual {p3, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    invoke-virtual {p3, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 57
    .line 58
    .line 59
    move-result v1

    .line 60
    or-int/2addr v0, v1

    .line 61
    const/16 v1, 0x20

    .line 62
    .line 63
    invoke-static {v6, v1}, Lg51/r;->D(II)Z

    .line 64
    .line 65
    .line 66
    move-result v1

    .line 67
    or-int/2addr v0, v1

    .line 68
    new-instance v1, Le80/g;

    .line 69
    .line 70
    const/16 v2, 0xc

    .line 71
    .line 72
    invoke-direct {v1, v3, v4, p1, v2}, Le80/g;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 73
    .line 74
    .line 75
    invoke-static {p3, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    check-cast v3, Lp69/g;

    .line 80
    .line 81
    new-instance v0, Ld89/bt;

    .line 82
    .line 83
    move-object v1, p1

    .line 84
    move-object v2, p0

    .line 85
    move-object v4, p2

    .line 86
    const/16 v5, 0xa

    .line 87
    .line 88
    invoke-direct/range {v0 .. v5}, Ld89/bt;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 89
    .line 90
    .line 91
    const v1, -0x7f786600

    .line 92
    .line 93
    .line 94
    invoke-static {v1, v0, p3}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 95
    .line 96
    .line 97
    move-result-object v5

    .line 98
    and-int/lit8 v0, v6, 0xe

    .line 99
    .line 100
    or-int/lit16 v7, v0, 0xc00

    .line 101
    .line 102
    move-object v6, p3

    .line 103
    const/4 v3, 0x0

    .line 104
    const/4 v4, 0x0

    .line 105
    const/4 v8, 0x6

    .line 106
    invoke-static/range {v2 .. v8}, Lk26/b4;->F(Ll08/j;Lj6/w;Ll43/b0;Li9/d;Lh9/m;II)V

    .line 107
    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_1
    invoke-virtual {p3}, Lh9/bf;->C4()V

    .line 111
    .line 112
    .line 113
    :goto_0
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    .line 114
    .line 115
    .line 116
    move-result-object v0

    .line 117
    if-eqz v0, :cond_2

    .line 118
    .line 119
    new-instance v9, Le52/cn;

    .line 120
    .line 121
    move p3, p4

    .line 122
    const/16 p4, 0x1b

    .line 123
    .line 124
    invoke-direct/range {v9 .. v14}, Le52/cn;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    .line 125
    .line 126
    .line 127
    iput-object v9, v0, Lh9/ct;->F:Lp69/j;

    .line 128
    .line 129
    :cond_2
    return-void
.end method

.method public static final C(Ll08/j;)V
    .locals 3

    const/4 v0, 0x1

    new-array v0, v0, [Lcom/anthropic/claude/chat/share/SharedChatModalBottomSheetDestination;

    sget-object v1, Lcom/anthropic/claude/chat/share/SharedChatModalBottomSheetDestination$Closed;->INSTANCE:Lcom/anthropic/claude/chat/share/SharedChatModalBottomSheetDestination$Closed;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    new-instance v1, Le19/cd;

    const/16 v2, 0xa

    invoke-direct {v1, v0, v2}, Le19/cd;-><init>([Ljava/lang/Object;B)V

    new-instance v0, Le86/ct;

    const/16 v2, 0x13

    invoke-direct {v0, v2}, Le86/ct;-><init>(B)V

    invoke-virtual {p0, v0, v1}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    return-void
.end method

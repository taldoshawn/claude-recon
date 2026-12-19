.class public final Lcom/anthropic/claude/settings/internal/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final B:Lcom/anthropic/claude/settings/internal/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/anthropic/claude/settings/internal/b;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/anthropic/claude/settings/internal/b;->B:Lcom/anthropic/claude/settings/internal/b;

    return-void
.end method


# virtual methods
.method public final B(Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen$PlatformPage;Lp69/b;Lh9/m;I)V
    .locals 10

    .line 1
    check-cast p3, Lh9/bf;

    .line 2
    .line 3
    const v0, 0xc30ab1c

    .line 4
    .line 5
    .line 6
    invoke-virtual {p3, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p3, p1, p4, p4}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p3, p2, p4, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {p3, p0, p4, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 18
    .line 19
    .line 20
    move-result v3

    .line 21
    invoke-static {p3, v3}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_3

    .line 26
    .line 27
    instance-of v0, p1, Lcom/anthropic/claude/settings/internal/InternalSettingsAppScreen$EndpointSelectionScreen;

    .line 28
    .line 29
    const/4 v6, 0x0

    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    const v0, -0x3d4d94f9

    .line 33
    .line 34
    .line 35
    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    .line 36
    .line 37
    .line 38
    const-class v0, Lg37/j;

    .line 39
    .line 40
    invoke-static {v0, p3}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    check-cast v0, Lg37/j;

    .line 45
    .line 46
    sget-object v1, Lg37/b;->H:Lg37/b;

    .line 47
    .line 48
    const v1, -0x692d2be5

    .line 49
    .line 50
    .line 51
    invoke-virtual {p3, v1}, Lh9/bf;->CD(I)V

    .line 52
    .line 53
    .line 54
    sget-object v1, Lm4/bf;->C:Lh9/b0;

    .line 55
    .line 56
    invoke-virtual {p3, v1}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v1

    .line 60
    check-cast v1, Landroid/content/Context;

    .line 61
    .line 62
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 63
    .line 64
    .line 65
    move-result-object v5

    .line 66
    const-class v1, Lg56/b9;

    .line 67
    .line 68
    invoke-static {v1, p3}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object v4

    .line 72
    check-cast v4, Lg56/b9;

    .line 73
    .line 74
    invoke-virtual {p3, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 75
    .line 76
    .line 77
    move-result v1

    .line 78
    invoke-virtual {p3, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 79
    .line 80
    .line 81
    move-result v2

    .line 82
    or-int/2addr v1, v2

    .line 83
    invoke-virtual {p3}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v2

    .line 87
    if-nez v1, :cond_0

    .line 88
    .line 89
    sget-object v1, Lh9/l;->B:Lh9/bs;

    .line 90
    .line 91
    if-ne v2, v1, :cond_1

    .line 92
    .line 93
    :cond_0
    new-instance v2, Lj24/cm;

    .line 94
    .line 95
    const/16 v1, 0x17

    .line 96
    .line 97
    invoke-direct {v2, v5, v4, v1}, Lj24/cm;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 98
    .line 99
    .line 100
    invoke-virtual {p3, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 101
    .line 102
    .line 103
    :cond_1
    check-cast v2, Lp69/b;

    .line 104
    .line 105
    invoke-virtual {p3, v6}, Lh9/bf;->Z(Z)V

    .line 106
    .line 107
    .line 108
    shl-int/lit8 v1, v3, 0x3

    .line 109
    .line 110
    and-int/lit16 v1, v1, 0x380

    .line 111
    .line 112
    or-int/lit8 v8, v1, 0x30

    .line 113
    .line 114
    move-object v1, p2

    .line 115
    move-object v7, p3

    .line 116
    const/4 v3, 0x0

    .line 117
    const/4 v4, 0x0

    .line 118
    const/4 v5, 0x0

    .line 119
    invoke-static/range {v0 .. v8}, Li94/ch;->N(Lg37/j;Lp69/b;Lp69/b;Lj6/w;Li59/d;Lc68/b1;Lk64/n;Lh9/m;I)V

    .line 120
    .line 121
    .line 122
    invoke-virtual {p3, v6}, Lh9/bf;->Z(Z)V

    .line 123
    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_2
    const v0, -0x3d4d7057

    .line 127
    .line 128
    .line 129
    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    .line 130
    .line 131
    .line 132
    shr-int/lit8 v0, v3, 0x3

    .line 133
    .line 134
    and-int/lit8 v0, v0, 0xe

    .line 135
    .line 136
    invoke-static {p2, v6, v6, p3, v0}, Li93/cc;->K(Lp69/b;Lj6/w;Lj37/f;Lh9/m;I)V

    .line 137
    .line 138
    .line 139
    invoke-virtual {p3, v6}, Lh9/bf;->Z(Z)V

    .line 140
    .line 141
    .line 142
    goto :goto_0

    .line 143
    :cond_3
    invoke-virtual {p3}, Lh9/bf;->C4()V

    .line 144
    .line 145
    .line 146
    :goto_0
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    if-eqz v0, :cond_4

    .line 151
    .line 152
    new-instance v9, Lj24/c8;

    .line 153
    .line 154
    move p3, p4

    .line 155
    const/16 p4, 0x9

    .line 156
    .line 157
    invoke-direct/range {v9 .. v14}, Lj24/c8;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    .line 158
    .line 159
    .line 160
    iput-object v9, v0, Lh9/ct;->F:Lp69/j;

    .line 161
    .line 162
    :cond_4
    return-void
.end method

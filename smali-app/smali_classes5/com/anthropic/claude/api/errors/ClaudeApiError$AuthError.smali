.class public final Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;
.super Lcom/anthropic/claude/api/errors/b;
.source "SourceFile"


# instance fields
.field public final D:Lc98/b;

.field public final F:Ljava/lang/String;

.field public final G:Ljava/lang/String;

.field public final H:Ljava/lang/String;

.field public final J:Ljava/lang/Integer;

.field public final K:Ljava/lang/String;

.field public final L:Ljava/lang/String;

.field public final M:Ljava/lang/String;

.field public final N:Ljava/lang/Boolean;

.field public final P:Ljava/lang/String;

.field public final Q:Ljava/lang/String;

.field public final R:Ljava/util/List;

.field public final S:Ljava/lang/String;

.field public final T:Lc98/b1;

.field public final V:Ljava/lang/String;

.field public final W:Ljava/lang/String;

.field public final X:Ljava/lang/String;

.field public final Z:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public synthetic constructor <init>(Lc98/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lc98/b1;Ljava/lang/String;I)V
    .locals 2

    and-int/lit8 v0, p16, 0x2

    if-eqz v0, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 v0, p16, 0x4

    if-eqz v0, :cond_1

    const/4 p3, 0x0

    :cond_1
    and-int/lit8 v0, p16, 0x8

    if-eqz v0, :cond_2

    const/4 p4, 0x0

    :cond_2
    and-int/lit8 v0, p16, 0x10

    if-eqz v0, :cond_3

    const/4 p5, 0x0

    :cond_3
    and-int/lit8 v0, p16, 0x20

    if-eqz v0, :cond_4

    const/4 p6, 0x0

    :cond_4
    and-int/lit8 v0, p16, 0x40

    if-eqz v0, :cond_5

    const/4 p7, 0x0

    :cond_5
    move/from16 v1, p16

    and-int/lit16 v0, v1, 0x80

    if-eqz v0, :cond_6

    const/4 p8, 0x0

    :cond_6
    and-int/lit16 v0, v1, 0x100

    if-eqz v0, :cond_7

    const/4 p9, 0x0

    :cond_7
    and-int/lit16 v0, v1, 0x200

    if-eqz v0, :cond_8

    const/4 p10, 0x0

    :cond_8
    and-int/lit16 v0, v1, 0x400

    if-eqz v0, :cond_9

    const/4 p11, 0x0

    :cond_9
    and-int/lit16 v0, v1, 0x800

    if-eqz v0, :cond_a

    const/4 p12, 0x0

    :cond_a
    and-int/lit16 v0, v1, 0x1000

    if-eqz v0, :cond_b

    const/4 p13, 0x0

    :cond_b
    and-int/lit16 v0, v1, 0x2000

    if-eqz v0, :cond_c

    const/16 p14, 0x0

    :cond_c
    and-int/lit16 v0, v1, 0x4000

    if-eqz v0, :cond_d

    const/16 p15, 0x0

    :cond_d
    move-object v0, p0

    move-object v1, p1

    move-object p0, p2

    move-object p1, p3

    move-object p2, p4

    move-object p3, p5

    move-object p4, p6

    move-object p5, p7

    move-object p6, p8

    move-object p7, p9

    move-object p8, p10

    move-object p9, p11

    move-object p10, p12

    move-object p11, p13

    move-object/from16 p12, p14

    move-object/from16 p13, p15

    const/16 p14, 0x0

    const/16 p15, 0x0

    const/16 p16, 0x0

    invoke-direct/range {v0 .. v18}, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;-><init>(Lc98/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lc98/b1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lc98/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lc98/b1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 104
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 105
    iput-object p1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->D:Lc98/b;

    .line 106
    iput-object p2, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->F:Ljava/lang/String;

    .line 107
    iput-object p3, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->G:Ljava/lang/String;

    .line 108
    iput-object p4, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->H:Ljava/lang/String;

    .line 109
    iput-object p5, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->J:Ljava/lang/Integer;

    .line 110
    iput-object p6, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->K:Ljava/lang/String;

    .line 111
    iput-object p7, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->L:Ljava/lang/String;

    .line 112
    iput-object p8, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->M:Ljava/lang/String;

    .line 113
    iput-object p9, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->N:Ljava/lang/Boolean;

    .line 114
    iput-object p10, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->P:Ljava/lang/String;

    .line 115
    iput-object p11, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->Q:Ljava/lang/String;

    .line 116
    iput-object p12, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->R:Ljava/util/List;

    .line 117
    iput-object p13, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->S:Ljava/lang/String;

    .line 118
    iput-object p14, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->T:Lc98/b1;

    .line 119
    iput-object p15, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->V:Ljava/lang/String;

    move-object/from16 p1, p16

    .line 120
    iput-object p1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->W:Ljava/lang/String;

    move-object/from16 p1, p17

    .line 121
    iput-object p1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->X:Ljava/lang/String;

    move-object/from16 p1, p18

    .line 122
    iput-object p1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->Z:Ljava/lang/String;

    return-void
.end method

.method public static BF(Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;
    .locals 12

    .line 1
    iget-object v2, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->D:Lc98/b;

    .line 2
    .line 3
    and-int/lit8 v0, p8, 0x2

    .line 4
    .line 5
    const/4 v3, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v3, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->F:Ljava/lang/String;

    .line 9
    .line 10
    :cond_0
    iget-object v4, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->G:Ljava/lang/String;

    .line 11
    .line 12
    and-int/lit8 v0, p8, 0x8

    .line 13
    .line 14
    if-eqz v0, :cond_1

    .line 15
    .line 16
    iget-object p1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->H:Ljava/lang/String;

    .line 17
    .line 18
    :cond_1
    iget-object v6, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->J:Ljava/lang/Integer;

    .line 19
    .line 20
    and-int/lit8 v0, p8, 0x20

    .line 21
    .line 22
    if-eqz v0, :cond_2

    .line 23
    .line 24
    iget-object p2, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->K:Ljava/lang/String;

    .line 25
    .line 26
    :cond_2
    iget-object v8, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->L:Ljava/lang/String;

    .line 27
    .line 28
    iget-object v9, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->M:Ljava/lang/String;

    .line 29
    .line 30
    move/from16 v1, p8

    .line 31
    .line 32
    and-int/lit16 v0, v1, 0x100

    .line 33
    .line 34
    if-eqz v0, :cond_3

    .line 35
    .line 36
    iget-object p3, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->N:Ljava/lang/Boolean;

    .line 37
    .line 38
    :cond_3
    iget-object v11, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->P:Ljava/lang/String;

    .line 39
    .line 40
    iget-object v5, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->Q:Ljava/lang/String;

    .line 41
    .line 42
    iget-object v7, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->R:Ljava/util/List;

    .line 43
    .line 44
    iget-object v10, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->S:Ljava/lang/String;

    .line 45
    .line 46
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->T:Lc98/b1;

    .line 47
    .line 48
    and-int/lit16 v1, v1, 0x4000

    .line 49
    .line 50
    if-eqz v1, :cond_4

    .line 51
    .line 52
    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->V:Ljava/lang/String;

    .line 53
    .line 54
    move-object/from16 p4, v1

    .line 55
    .line 56
    :cond_4
    const v1, 0x8000

    .line 57
    .line 58
    .line 59
    and-int v1, p8, v1

    .line 60
    .line 61
    if-eqz v1, :cond_5

    .line 62
    .line 63
    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->W:Ljava/lang/String;

    .line 64
    .line 65
    move-object/from16 p5, v1

    .line 66
    .line 67
    :cond_5
    const/high16 v1, 0x10000

    .line 68
    .line 69
    and-int v1, p8, v1

    .line 70
    .line 71
    if-eqz v1, :cond_6

    .line 72
    .line 73
    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->X:Ljava/lang/String;

    .line 74
    .line 75
    move-object/from16 p6, v1

    .line 76
    .line 77
    :cond_6
    const/high16 v1, 0x20000

    .line 78
    .line 79
    and-int v1, p8, v1

    .line 80
    .line 81
    if-eqz v1, :cond_7

    .line 82
    .line 83
    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->Z:Ljava/lang/String;

    .line 84
    .line 85
    move-object/from16 p7, v1

    .line 86
    .line 87
    :cond_7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 88
    .line 89
    .line 90
    new-instance v1, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;

    .line 91
    .line 92
    move-object p0, v5

    .line 93
    move-object v5, p1

    .line 94
    move-object p1, v7

    .line 95
    move-object v7, p2

    .line 96
    move-object p2, v10

    .line 97
    move-object v10, p3

    .line 98
    move-object p3, v0

    .line 99
    invoke-direct/range {v1 .. v19}, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;-><init>(Lc98/b;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lc98/b1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 100
    .line 101
    .line 102
    return-object v1
.end method


# virtual methods
.method public final B0()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->M:Ljava/lang/String;

    return-object v0
.end method

.method public final B1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->G:Ljava/lang/String;

    return-object v0
.end method

.method public final B3()Ljava/lang/String;
    .locals 3

    iget-object p0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->F:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz p0, :cond_1

    invoke-static {p0}, Lp79/x;->FG(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v0

    if-gtz v0, :cond_0

    const/4 v2, 0x0

    :cond_0
    if-eqz v2, :cond_1

    const-string v0, " "

    invoke-static {v2, v0, v1}, Lp79/x;->CF(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "{"

    invoke-static {v2, v0, v1}, Lp79/b5;->C5(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, "["

    invoke-static {v2, v0, v1}, Lp79/b5;->C5(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, "<"

    invoke-static {v2, v0, v1}, Lp79/b5;->C5(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_1

    return-object v2

    :cond_1
    return-object v1
.end method

.method public final B6()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->W:Ljava/lang/String;

    return-object v0
.end method

.method public final B7()Ljava/lang/String;
    .locals 3

    sget-object v0, Lc98/b;->CM:Lc98/b;

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->D:Lc98/b;

    if-eq v1, v0, :cond_1

    sget-object v0, Lc98/b;->CL:Lc98/b;

    iget-object v2, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->H:Ljava/lang/String;

    if-ne v1, v0, :cond_0

    const-string v0, "Invalid authorization"

    invoke-static {v2, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    iget-object p0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->P:Ljava/lang/String;

    invoke-static {v2, p0}, Lo88/f;->S(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_1
    const/4 v0, 0x0

    return-object v0
.end method

.method public final B8()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->X:Ljava/lang/String;

    return-object v0
.end method

.method public final BD(Ljava/lang/StringBuilder;)V
    .locals 2

    const-string v0, "type"

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->D:Lc98/b;

    invoke-static {p1, v0, v1}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->F:Ljava/lang/String;

    invoke-static {v0}, Lc98/n;->P(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "message"

    invoke-static {p1, v1, v0}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->W:Ljava/lang/String;

    invoke-static {p0}, Lc98/n;->P(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "upgradeLabel"

    invoke-static {p1, v1, v0}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public final BG()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->Z:Ljava/lang/String;

    return-object v0
.end method

.method public final BH()Lc98/b;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->D:Lc98/b;

    return-object v0
.end method

.method public final C()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->J:Ljava/lang/Integer;

    return-object v0
.end method

.method public final D()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->K:Ljava/lang/String;

    return-object v0
.end method

.method public final F()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->P:Ljava/lang/String;

    return-object v0
.end method

.method public final H()Ljava/lang/Boolean;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->N:Ljava/lang/Boolean;

    return-object v0
.end method

.method public final M()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->H:Ljava/lang/String;

    return-object v0
.end method

.method public final N()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->S:Ljava/lang/String;

    return-object v0
.end method

.method public final R()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->Q:Ljava/lang/String;

    return-object v0
.end method

.method public final S()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->V:Ljava/lang/String;

    return-object v0
.end method

.method public final V()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->R:Ljava/util/List;

    return-object v0
.end method

.method public final W()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->L:Ljava/lang/String;

    return-object v0
.end method

.method public final Z()Lc98/b1;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->T:Lc98/b1;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v3, 0x1

    if-ne p0, p1, :cond_0

    return v3

    :cond_0
    instance-of v0, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;

    const/4 v2, 0x0

    if-nez v0, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->D:Lc98/b;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->D:Lc98/b;

    if-eq v0, v1, :cond_2

    return v2

    :cond_2
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->F:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->F:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    return v2

    :cond_3
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->G:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->G:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    return v2

    :cond_4
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->H:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->H:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    return v2

    :cond_5
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->J:Ljava/lang/Integer;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->J:Ljava/lang/Integer;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    return v2

    :cond_6
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->K:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->K:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    return v2

    :cond_7
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->L:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->L:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    return v2

    :cond_8
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->M:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->M:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9

    return v2

    :cond_9
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->N:Ljava/lang/Boolean;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->N:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_a

    return v2

    :cond_a
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->P:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->P:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_b

    return v2

    :cond_b
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->Q:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->Q:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_c

    return v2

    :cond_c
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->R:Ljava/util/List;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->R:Ljava/util/List;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_d

    return v2

    :cond_d
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->S:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->S:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_e

    return v2

    :cond_e
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->T:Lc98/b1;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->T:Lc98/b1;

    if-eq v0, v1, :cond_f

    return v2

    :cond_f
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->V:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->V:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_10

    return v2

    :cond_10
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->W:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->W:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_11

    return v2

    :cond_11
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->X:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->X:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_12

    return v2

    :cond_12
    iget-object v0, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->Z:Ljava/lang/String;

    iget-object p0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->Z:Ljava/lang/String;

    if-nez p0, :cond_14

    const/4 v1, 0x1

    if-eqz v0, :cond_15

    :cond_13
    const/4 v1, 0x0

    goto :goto_0

    :cond_14
    if-eqz v0, :cond_13

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    :cond_15
    :goto_0
    if-nez v1, :cond_16

    return v2

    :cond_16
    return v3
.end method

.method public final hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->D:Lc98/b;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->F:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    :cond_0
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->G:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    :cond_1
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->H:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    :cond_2
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->J:Ljava/lang/Integer;

    const/4 v2, 0x0

    if-eqz v1, :cond_3

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :cond_3
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->K:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_4

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    :cond_4
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->L:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_5

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    :cond_5
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->M:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_6

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    :cond_6
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->N:Ljava/lang/Boolean;

    const/4 v2, 0x0

    if-eqz v1, :cond_7

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :cond_7
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->P:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_8

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    :cond_8
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->Q:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_9

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    :cond_9
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->R:Ljava/util/List;

    const/4 v2, 0x0

    if-eqz v1, :cond_a

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :cond_a
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->S:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_b

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    :cond_b
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->T:Lc98/b1;

    const/4 v2, 0x0

    if-eqz v1, :cond_c

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :cond_c
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->V:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_d

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    :cond_d
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->W:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_e

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    :cond_e
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->X:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_f

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    :cond_f
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object p0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$AuthError;->Z:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz p0, :cond_10

    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v1

    :cond_10
    add-int/2addr v0, v1

    return v0
.end method

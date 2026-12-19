.class public final Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;
.super Lcom/anthropic/claude/api/errors/b;
.source "SourceFile"


# instance fields
.field public final B0:Z

.field public final B1:Ljava/lang/Integer;

.field public final D:Lc98/d;

.field public final F:Ljava/lang/String;

.field public final G:Ljava/lang/String;

.field public final H:Ljava/lang/String;

.field public final J:Ljava/lang/Integer;

.field public final K:Ljava/lang/String;

.field public final L:Ljava/lang/Boolean;

.field public final M:Ljava/lang/String;

.field public final N:Ljava/lang/Long;

.field public final P:Ljava/lang/String;

.field public final Q:Ljava/lang/String;

.field public final R:Ljava/lang/String;

.field public final S:Ljava/lang/String;

.field public final T:Ljava/lang/Boolean;

.field public final V:Lc98/f;

.field public final W:Z

.field public final X:Lc98/h;

.field public final Z:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lc98/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;I)V
    .locals 5

    and-int/lit8 v0, p15, 0x2

    if-eqz v0, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 v0, p15, 0x4

    if-eqz v0, :cond_1

    const/4 p3, 0x0

    :cond_1
    and-int/lit8 v0, p15, 0x8

    if-eqz v0, :cond_2

    const/4 p4, 0x0

    :cond_2
    and-int/lit8 v0, p15, 0x20

    if-eqz v0, :cond_3

    const/4 p6, 0x0

    :cond_3
    and-int/lit8 v0, p15, 0x40

    if-eqz v0, :cond_4

    const/4 p7, 0x0

    :cond_4
    move/from16 v3, p15

    and-int/lit16 v0, v3, 0x80

    if-eqz v0, :cond_5

    const/4 p8, 0x0

    :cond_5
    and-int/lit16 v0, v3, 0x100

    if-eqz v0, :cond_6

    const/4 p9, 0x0

    :cond_6
    and-int/lit16 v0, v3, 0x200

    if-eqz v0, :cond_7

    const/4 p10, 0x0

    :cond_7
    and-int/lit16 v0, v3, 0x400

    if-eqz v0, :cond_8

    const/16 p11, 0x0

    :cond_8
    and-int/lit16 v0, v3, 0x800

    if-eqz v0, :cond_9

    const/16 p12, 0x0

    :cond_9
    and-int/lit16 v0, v3, 0x1000

    if-eqz v0, :cond_a

    const/16 p13, 0x0

    :cond_a
    and-int/lit16 v0, v3, 0x2000

    if-eqz v0, :cond_b

    const/16 p14, 0x0

    :cond_b
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object p0, p5

    move-object p1, p6

    move-object p2, p7

    move-object p3, p8

    move-object p4, p9

    move-object p5, p10

    move-object/from16 p6, p11

    move-object/from16 p7, p12

    move-object/from16 p8, p13

    move-object/from16 p9, p14

    const/4 p10, 0x0

    const/16 p11, 0x0

    const/16 p12, 0x0

    const/16 p13, 0x0

    const/16 p14, 0x0

    const/16 p15, 0x0

    invoke-direct/range {v0 .. v20}, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;-><init>(Lc98/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lc98/f;ZLc98/h;Ljava/lang/String;ZLjava/lang/Integer;)V

    return-void
.end method

.method public constructor <init>(Lc98/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lc98/f;ZLc98/h;Ljava/lang/String;ZLjava/lang/Integer;)V
    .locals 0

    .line 104
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 105
    iput-object p1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->D:Lc98/d;

    .line 106
    iput-object p2, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->F:Ljava/lang/String;

    .line 107
    iput-object p3, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->G:Ljava/lang/String;

    .line 108
    iput-object p4, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->H:Ljava/lang/String;

    .line 109
    iput-object p5, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->J:Ljava/lang/Integer;

    .line 110
    iput-object p6, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->K:Ljava/lang/String;

    .line 111
    iput-object p7, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->L:Ljava/lang/Boolean;

    .line 112
    iput-object p8, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->M:Ljava/lang/String;

    .line 113
    iput-object p9, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->N:Ljava/lang/Long;

    .line 114
    iput-object p10, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->P:Ljava/lang/String;

    .line 115
    iput-object p11, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->Q:Ljava/lang/String;

    .line 116
    iput-object p12, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->R:Ljava/lang/String;

    .line 117
    iput-object p13, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->S:Ljava/lang/String;

    .line 118
    iput-object p14, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->T:Ljava/lang/Boolean;

    .line 119
    iput-object p15, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->V:Lc98/f;

    move/from16 p1, p16

    .line 120
    iput-boolean p1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->W:Z

    move-object/from16 p1, p17

    .line 121
    iput-object p1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->X:Lc98/h;

    move-object/from16 p1, p18

    .line 122
    iput-object p1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->Z:Ljava/lang/String;

    move/from16 p1, p19

    .line 123
    iput-boolean p1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->B0:Z

    move-object/from16 p1, p20

    .line 124
    iput-object p1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->B1:Ljava/lang/Integer;

    return-void
.end method

.method public static BF(Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Lc98/f;ZLc98/h;Ljava/lang/String;ZLjava/lang/Integer;I)Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;
    .locals 12

    .line 1
    sget-object v3, Lc98/d;->JX:Lc98/d;

    .line 2
    .line 3
    and-int/lit8 v0, p11, 0x1

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    iget-object v3, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->D:Lc98/d;

    .line 8
    .line 9
    :cond_0
    iget-object v4, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->F:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v5, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->G:Ljava/lang/String;

    .line 12
    .line 13
    and-int/lit8 v0, p11, 0x8

    .line 14
    .line 15
    if-eqz v0, :cond_1

    .line 16
    .line 17
    iget-object p1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->H:Ljava/lang/String;

    .line 18
    .line 19
    :cond_1
    iget-object v7, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->J:Ljava/lang/Integer;

    .line 20
    .line 21
    and-int/lit8 v0, p11, 0x20

    .line 22
    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    iget-object p2, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->K:Ljava/lang/String;

    .line 26
    .line 27
    :cond_2
    and-int/lit8 v0, p11, 0x40

    .line 28
    .line 29
    if-eqz v0, :cond_3

    .line 30
    .line 31
    iget-object p3, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->L:Ljava/lang/Boolean;

    .line 32
    .line 33
    :cond_3
    move/from16 v2, p11

    .line 34
    .line 35
    and-int/lit16 v0, v2, 0x80

    .line 36
    .line 37
    const/4 v10, 0x0

    .line 38
    if-eqz v0, :cond_4

    .line 39
    .line 40
    iget-object v10, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->M:Ljava/lang/String;

    .line 41
    .line 42
    :cond_4
    iget-object v11, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->N:Ljava/lang/Long;

    .line 43
    .line 44
    iget-object v6, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->P:Ljava/lang/String;

    .line 45
    .line 46
    and-int/lit16 v0, v2, 0x400

    .line 47
    .line 48
    if-eqz v0, :cond_5

    .line 49
    .line 50
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->Q:Ljava/lang/String;

    .line 51
    .line 52
    move-object/from16 p4, v0

    .line 53
    .line 54
    :cond_5
    iget-object v8, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->R:Ljava/lang/String;

    .line 55
    .line 56
    iget-object v9, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->S:Ljava/lang/String;

    .line 57
    .line 58
    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->T:Ljava/lang/Boolean;

    .line 59
    .line 60
    and-int/lit16 v0, v2, 0x4000

    .line 61
    .line 62
    if-eqz v0, :cond_6

    .line 63
    .line 64
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->V:Lc98/f;

    .line 65
    .line 66
    move-object/from16 p5, v0

    .line 67
    .line 68
    :cond_6
    const v0, 0x8000

    .line 69
    .line 70
    .line 71
    and-int/2addr v0, v2

    .line 72
    if-eqz v0, :cond_7

    .line 73
    .line 74
    iget-boolean v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->W:Z

    .line 75
    .line 76
    move/from16 p6, v0

    .line 77
    .line 78
    :cond_7
    const/high16 v0, 0x10000

    .line 79
    .line 80
    and-int/2addr v0, v2

    .line 81
    if-eqz v0, :cond_8

    .line 82
    .line 83
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->X:Lc98/h;

    .line 84
    .line 85
    move-object/from16 p7, v0

    .line 86
    .line 87
    :cond_8
    const/high16 v0, 0x20000

    .line 88
    .line 89
    and-int/2addr v0, v2

    .line 90
    if-eqz v0, :cond_9

    .line 91
    .line 92
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->Z:Ljava/lang/String;

    .line 93
    .line 94
    move-object/from16 p8, v0

    .line 95
    .line 96
    :cond_9
    const/high16 v0, 0x40000

    .line 97
    .line 98
    and-int/2addr v0, v2

    .line 99
    if-eqz v0, :cond_a

    .line 100
    .line 101
    iget-boolean v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->B0:Z

    .line 102
    .line 103
    move/from16 p9, v0

    .line 104
    .line 105
    :cond_a
    const/high16 v0, 0x80000

    .line 106
    .line 107
    and-int/2addr v0, v2

    .line 108
    if-eqz v0, :cond_b

    .line 109
    .line 110
    iget-object p0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->B1:Ljava/lang/Integer;

    .line 111
    .line 112
    move-object/from16 p10, p0

    .line 113
    .line 114
    :cond_b
    new-instance v2, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;

    .line 115
    .line 116
    move-object p0, v6

    .line 117
    move-object v6, p1

    .line 118
    move-object/from16 p1, p4

    .line 119
    .line 120
    move-object/from16 p4, v1

    .line 121
    .line 122
    move-object v0, v8

    .line 123
    move-object v8, p2

    .line 124
    move-object p2, v0

    .line 125
    move-object v0, v9

    .line 126
    move-object v9, p3

    .line 127
    move-object p3, v0

    .line 128
    invoke-direct/range {v2 .. v22}, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;-><init>(Lc98/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lc98/f;ZLc98/h;Ljava/lang/String;ZLjava/lang/Integer;)V

    .line 129
    .line 130
    .line 131
    return-object v2
.end method


# virtual methods
.method public final B1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->G:Ljava/lang/String;

    return-object v0
.end method

.method public final B3()Ljava/lang/String;
    .locals 3

    iget-object p0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->F:Ljava/lang/String;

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

.method public final B4()Lc98/h;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->X:Lc98/h;

    return-object v0
.end method

.method public final B5()Z
    .locals 1

    iget-boolean v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->B0:Z

    return v0
.end method

.method public final BD(Ljava/lang/StringBuilder;)V
    .locals 2

    const-string v0, "type"

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->D:Lc98/d;

    invoke-static {p1, v0, v1}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->F:Ljava/lang/String;

    invoke-static {v0}, Lc98/n;->P(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "message"

    invoke-static {p1, v1, v0}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->W:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    if-nez v0, :cond_0

    const/4 v1, 0x0

    :cond_0
    const-string v0, "isMissingRequiredHeader"

    invoke-static {p1, v0, v1}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->B0:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    if-nez v0, :cond_1

    const/4 v1, 0x0

    :cond_1
    const-string v0, "takesOnlyANewMessage"

    invoke-static {p1, v0, v1}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "originalMaxChars"

    iget-object p0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->B1:Ljava/lang/Integer;

    invoke-static {p1, v0, p0}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public final BG()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->B1:Ljava/lang/Integer;

    return-object v0
.end method

.method public final BH()Lc98/d;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->D:Lc98/d;

    return-object v0
.end method

.method public final BJ()Z
    .locals 1

    iget-boolean v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->W:Z

    return v0
.end method

.method public final C()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->J:Ljava/lang/Integer;

    return-object v0
.end method

.method public final D()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->K:Ljava/lang/String;

    return-object v0
.end method

.method public final F()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->M:Ljava/lang/String;

    return-object v0
.end method

.method public final G()Ljava/lang/Boolean;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->T:Ljava/lang/Boolean;

    return-object v0
.end method

.method public final H()Ljava/lang/Boolean;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->L:Ljava/lang/Boolean;

    return-object v0
.end method

.method public final K()Lc98/f;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->V:Lc98/f;

    return-object v0
.end method

.method public final L()Ljava/lang/Long;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->N:Ljava/lang/Long;

    return-object v0
.end method

.method public final M()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->H:Ljava/lang/String;

    return-object v0
.end method

.method public final N()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->R:Ljava/lang/String;

    return-object v0
.end method

.method public final P()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->Z:Ljava/lang/String;

    return-object v0
.end method

.method public final Q()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->S:Ljava/lang/String;

    return-object v0
.end method

.method public final R()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->P:Ljava/lang/String;

    return-object v0
.end method

.method public final S()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->Q:Ljava/lang/String;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v3, 0x1

    if-ne p0, p1, :cond_0

    return v3

    :cond_0
    instance-of v0, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;

    const/4 v2, 0x0

    if-nez v0, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->D:Lc98/d;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->D:Lc98/d;

    if-eq v0, v1, :cond_2

    return v2

    :cond_2
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->F:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->F:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    return v2

    :cond_3
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->G:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->G:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    return v2

    :cond_4
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->H:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->H:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    return v2

    :cond_5
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->J:Ljava/lang/Integer;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->J:Ljava/lang/Integer;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    return v2

    :cond_6
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->K:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->K:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    return v2

    :cond_7
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->L:Ljava/lang/Boolean;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->L:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    return v2

    :cond_8
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->M:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->M:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9

    return v2

    :cond_9
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->N:Ljava/lang/Long;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->N:Ljava/lang/Long;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_a

    return v2

    :cond_a
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->P:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->P:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_b

    return v2

    :cond_b
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->Q:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->Q:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_c

    return v2

    :cond_c
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->R:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->R:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_d

    return v2

    :cond_d
    iget-object v0, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->S:Ljava/lang/String;

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->S:Ljava/lang/String;

    if-nez v1, :cond_f

    const/4 v1, 0x1

    if-eqz v0, :cond_10

    :cond_e
    const/4 v1, 0x0

    goto :goto_0

    :cond_f
    if-eqz v0, :cond_e

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    :cond_10
    :goto_0
    if-nez v1, :cond_11

    return v2

    :cond_11
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->T:Ljava/lang/Boolean;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->T:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_12

    return v2

    :cond_12
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->V:Lc98/f;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->V:Lc98/f;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_13

    return v2

    :cond_13
    iget-boolean v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->W:Z

    iget-boolean v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->W:Z

    if-eq v0, v1, :cond_14

    return v2

    :cond_14
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->X:Lc98/h;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->X:Lc98/h;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_15

    return v2

    :cond_15
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->Z:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->Z:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_16

    return v2

    :cond_16
    iget-boolean v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->B0:Z

    iget-boolean v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->B0:Z

    if-eq v0, v1, :cond_17

    return v2

    :cond_17
    iget-object p0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->B1:Ljava/lang/Integer;

    iget-object v0, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->B1:Ljava/lang/Integer;

    invoke-static {p0, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_18

    return v2

    :cond_18
    return v3
.end method

.method public final hashCode()I
    .locals 4

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->D:Lc98/d;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->F:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    :cond_0
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->G:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    :cond_1
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->H:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    :cond_2
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->J:Ljava/lang/Integer;

    const/4 v2, 0x0

    if-eqz v1, :cond_3

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :cond_3
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->K:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_4

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    :cond_4
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->L:Ljava/lang/Boolean;

    const/4 v2, 0x0

    if-eqz v1, :cond_5

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :cond_5
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->M:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_6

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    :cond_6
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->N:Ljava/lang/Long;

    const/4 v2, 0x0

    if-eqz v1, :cond_7

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :cond_7
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->P:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_8

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    :cond_8
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->Q:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_9

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    :cond_9
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->R:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_a

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    :cond_a
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->S:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_b

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    :cond_b
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->T:Ljava/lang/Boolean;

    const/4 v2, 0x0

    if-eqz v1, :cond_c

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :cond_c
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->V:Lc98/f;

    const/4 v2, 0x0

    if-eqz v1, :cond_d

    invoke-virtual {v1}, Lg51/c;->hashCode()I

    move-result v2

    :cond_d
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-boolean v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->W:Z

    const/16 v3, 0x1f

    invoke-static {v0, v3, v1}, Ld2/fn;->J(IIZ)I

    move-result v0

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->X:Lc98/h;

    const/4 v2, 0x0

    if-eqz v1, :cond_e

    invoke-virtual {v1}, Lg51/c;->hashCode()I

    move-result v2

    :cond_e
    add-int/2addr v0, v2

    mul-int/2addr v0, v3

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->Z:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_f

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    :cond_f
    add-int/2addr v0, v2

    mul-int/2addr v0, v3

    iget-boolean v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->B0:Z

    invoke-static {v0, v3, v1}, Ld2/fn;->J(IIZ)I

    move-result v0

    iget-object p0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->B1:Ljava/lang/Integer;

    const/4 v1, 0x0

    if-eqz p0, :cond_10

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result v1

    :cond_10
    add-int/2addr v0, v1

    return v0
.end method

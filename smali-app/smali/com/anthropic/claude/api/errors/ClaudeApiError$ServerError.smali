.class public final Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;
.super Lcom/anthropic/claude/api/errors/b;
.source "SourceFile"


# instance fields
.field public final D:Ljava/lang/String;

.field public final F:Ljava/lang/String;

.field public final G:Ljava/lang/Integer;

.field public final H:Ljava/lang/String;

.field public final J:Ljava/lang/String;

.field public final K:Z

.field public final L:Ljava/lang/Boolean;

.field public final M:Ljava/lang/String;

.field public final N:Z

.field public final P:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;Ljava/lang/String;ZLjava/lang/String;I)V
    .locals 1

    and-int/lit8 v0, p11, 0x8

    if-eqz v0, :cond_0

    const/4 p4, 0x0

    :cond_0
    and-int/lit8 v0, p11, 0x10

    if-eqz v0, :cond_1

    const/4 p5, 0x0

    :cond_1
    and-int/lit8 v0, p11, 0x20

    if-eqz v0, :cond_2

    const/4 p6, 0x0

    :cond_2
    and-int/lit8 v0, p11, 0x40

    if-eqz v0, :cond_3

    const/4 p7, 0x0

    :cond_3
    and-int/lit16 v0, p11, 0x80

    if-eqz v0, :cond_4

    const/4 p8, 0x0

    :cond_4
    and-int/lit16 v0, p11, 0x100

    if-eqz v0, :cond_5

    const/4 p9, 0x0

    :cond_5
    and-int/lit16 v0, p11, 0x200

    if-eqz v0, :cond_6

    const/4 p10, 0x0

    :cond_6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->D:Ljava/lang/String;

    iput-object p2, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->F:Ljava/lang/String;

    iput-object p3, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->G:Ljava/lang/Integer;

    iput-object p4, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->H:Ljava/lang/String;

    iput-object p5, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->J:Ljava/lang/String;

    iput-boolean p6, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->K:Z

    iput-object p7, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->L:Ljava/lang/Boolean;

    iput-object p8, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->M:Ljava/lang/String;

    iput-boolean p9, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->N:Z

    iput-object p10, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->P:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final B1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->H:Ljava/lang/String;

    return-object v0
.end method

.method public final B3()Ljava/lang/String;
    .locals 3

    iget-object p0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->F:Ljava/lang/String;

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

.method public final BD(Ljava/lang/StringBuilder;)V
    .locals 2

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->F:Ljava/lang/String;

    invoke-static {v0}, Lc98/n;->P(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "message"

    invoke-static {p1, v1, v0}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    iget-boolean p0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->N:Z

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    if-nez p0, :cond_0

    const/4 v0, 0x0

    :cond_0
    const-string v1, "isServiceUnavailable"

    invoke-static {p1, v1, v0}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public final C()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->G:Ljava/lang/Integer;

    return-object v0
.end method

.method public final D()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->D:Ljava/lang/String;

    return-object v0
.end method

.method public final F()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->M:Ljava/lang/String;

    return-object v0
.end method

.method public final H()Ljava/lang/Boolean;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->L:Ljava/lang/Boolean;

    return-object v0
.end method

.method public final J()Z
    .locals 1

    iget-boolean v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->K:Z

    return v0
.end method

.method public final M()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->J:Ljava/lang/String;

    return-object v0
.end method

.method public final N()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->P:Ljava/lang/String;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v3, 0x1

    if-ne p0, p1, :cond_0

    return v3

    :cond_0
    instance-of v0, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;

    const/4 v2, 0x0

    if-nez v0, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->D:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->D:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    return v2

    :cond_2
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->F:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->F:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    return v2

    :cond_3
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->G:Ljava/lang/Integer;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->G:Ljava/lang/Integer;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    return v2

    :cond_4
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->H:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->H:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    return v2

    :cond_5
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->J:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->J:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    return v2

    :cond_6
    iget-boolean v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->K:Z

    iget-boolean v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->K:Z

    if-eq v0, v1, :cond_7

    return v2

    :cond_7
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->L:Ljava/lang/Boolean;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->L:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    return v2

    :cond_8
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->M:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->M:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9

    return v2

    :cond_9
    iget-boolean v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->N:Z

    iget-boolean v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->N:Z

    if-eq v0, v1, :cond_a

    return v2

    :cond_a
    iget-object p0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->P:Ljava/lang/String;

    iget-object v0, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->P:Ljava/lang/String;

    invoke-static {p0, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_b

    return v2

    :cond_b
    return v3
.end method

.method public final hashCode()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->D:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 5
    .line 6
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 7
    .line 8
    .line 9
    move-result v1

    .line 10
    :cond_0
    mul-int/lit8 v0, v1, 0x1f

    .line 11
    .line 12
    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->F:Ljava/lang/String;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 18
    .line 19
    .line 20
    move-result v2

    .line 21
    :cond_1
    add-int/2addr v0, v2

    .line 22
    mul-int/lit8 v0, v0, 0x1f

    .line 23
    .line 24
    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->G:Ljava/lang/Integer;

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 30
    .line 31
    .line 32
    move-result v2

    .line 33
    :cond_2
    add-int/2addr v0, v2

    .line 34
    mul-int/lit8 v0, v0, 0x1f

    .line 35
    .line 36
    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->H:Ljava/lang/String;

    .line 37
    .line 38
    const/4 v2, 0x0

    .line 39
    if-eqz v1, :cond_3

    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 42
    .line 43
    .line 44
    move-result v2

    .line 45
    :cond_3
    add-int/2addr v0, v2

    .line 46
    mul-int/lit8 v0, v0, 0x1f

    .line 47
    .line 48
    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->J:Ljava/lang/String;

    .line 49
    .line 50
    const/4 v2, 0x0

    .line 51
    if-eqz v1, :cond_4

    .line 52
    .line 53
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 54
    .line 55
    .line 56
    move-result v2

    .line 57
    :cond_4
    add-int/2addr v0, v2

    .line 58
    mul-int/lit8 v0, v0, 0x1f

    .line 59
    .line 60
    iget-boolean v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->K:Z

    .line 61
    .line 62
    const/16 v3, 0x1f

    .line 63
    .line 64
    invoke-static {v0, v3, v1}, Ld2/fn;->J(IIZ)I

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->L:Ljava/lang/Boolean;

    .line 69
    .line 70
    const/4 v2, 0x0

    .line 71
    if-eqz v1, :cond_5

    .line 72
    .line 73
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    :cond_5
    add-int/2addr v0, v2

    .line 78
    mul-int/2addr v0, v3

    .line 79
    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->M:Ljava/lang/String;

    .line 80
    .line 81
    const/4 v2, 0x0

    .line 82
    if-eqz v1, :cond_6

    .line 83
    .line 84
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 85
    .line 86
    .line 87
    move-result v2

    .line 88
    :cond_6
    add-int/2addr v0, v2

    .line 89
    mul-int/2addr v0, v3

    .line 90
    iget-boolean v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->N:Z

    .line 91
    .line 92
    invoke-static {v0, v3, v1}, Ld2/fn;->J(IIZ)I

    .line 93
    .line 94
    .line 95
    move-result v0

    .line 96
    iget-object p0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;->P:Ljava/lang/String;

    .line 97
    .line 98
    const/4 v1, 0x0

    .line 99
    if-eqz p0, :cond_7

    .line 100
    .line 101
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 102
    .line 103
    .line 104
    move-result v1

    .line 105
    :cond_7
    add-int/2addr v0, v1

    .line 106
    return v0
.end method

.class public final Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;
.super Lcom/anthropic/claude/api/errors/b;
.source "SourceFile"


# instance fields
.field public final D:Ljava/lang/String;

.field public final F:Ljava/lang/String;

.field public final G:Ljava/lang/Integer;

.field public final H:Ljava/lang/String;

.field public final J:Z

.field public final K:Ljava/lang/Boolean;

.field public final L:Ljava/lang/String;

.field public final M:Ljava/lang/String;

.field public final N:Ljava/lang/Boolean;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 1

    .line 64
    and-int/lit8 v0, p9, 0x4

    if-eqz v0, :cond_0

    const/4 p3, 0x0

    :cond_0
    and-int/lit8 v0, p9, 0x10

    if-eqz v0, :cond_1

    const/4 p5, 0x0

    :cond_1
    and-int/lit16 v0, p9, 0x80

    if-eqz v0, :cond_2

    const/4 p8, 0x0

    :cond_2
    const/4 p9, 0x0

    .line 65
    invoke-direct/range {p0 .. p9}, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->D:Ljava/lang/String;

    iput-object p2, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->F:Ljava/lang/String;

    iput-object p3, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->G:Ljava/lang/Integer;

    iput-object p4, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->H:Ljava/lang/String;

    iput-boolean p5, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->J:Z

    iput-object p6, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->K:Ljava/lang/Boolean;

    iput-object p7, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->L:Ljava/lang/String;

    iput-object p8, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->M:Ljava/lang/String;

    iput-object p9, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->N:Ljava/lang/Boolean;

    return-void
.end method

.method public static BF(Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;Ljava/lang/Boolean;)Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;
    .locals 8

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->D:Ljava/lang/String;

    iget-object v2, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->F:Ljava/lang/String;

    iget-object v3, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->G:Ljava/lang/Integer;

    iget-object v4, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->H:Ljava/lang/String;

    iget-boolean v5, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->J:Z

    iget-object v6, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->K:Ljava/lang/Boolean;

    iget-object v7, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->L:Ljava/lang/String;

    iget-object p0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->M:Ljava/lang/String;

    new-instance v0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;

    invoke-direct/range {v0 .. v9}, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZLjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V

    return-object v0
.end method


# virtual methods
.method public final B1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->D:Ljava/lang/String;

    return-object v0
.end method

.method public final B2()Ljava/lang/Boolean;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->N:Ljava/lang/Boolean;

    return-object v0
.end method

.method public final B3()Ljava/lang/String;
    .locals 3

    iget-object p0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->F:Ljava/lang/String;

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

.method public final C()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->G:Ljava/lang/Integer;

    return-object v0
.end method

.method public final D()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->H:Ljava/lang/String;

    return-object v0
.end method

.method public final F()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->L:Ljava/lang/String;

    return-object v0
.end method

.method public final H()Ljava/lang/Boolean;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->K:Ljava/lang/Boolean;

    return-object v0
.end method

.method public final J()Z
    .locals 1

    iget-boolean v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->J:Z

    return v0
.end method

.method public final M()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->F:Ljava/lang/String;

    return-object v0
.end method

.method public final N()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->M:Ljava/lang/String;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v3, 0x1

    if-ne p0, p1, :cond_0

    return v3

    :cond_0
    instance-of v0, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;

    const/4 v2, 0x0

    if-nez v0, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->D:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->D:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    return v2

    :cond_2
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->F:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->F:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    return v2

    :cond_3
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->G:Ljava/lang/Integer;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->G:Ljava/lang/Integer;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    return v2

    :cond_4
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->H:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->H:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    return v2

    :cond_5
    iget-boolean v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->J:Z

    iget-boolean v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->J:Z

    if-eq v0, v1, :cond_6

    return v2

    :cond_6
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->K:Ljava/lang/Boolean;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->K:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    return v2

    :cond_7
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->L:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->L:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    return v2

    :cond_8
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->M:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->M:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9

    return v2

    :cond_9
    iget-object p0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->N:Ljava/lang/Boolean;

    iget-object v0, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->N:Ljava/lang/Boolean;

    invoke-static {p0, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_a

    return v2

    :cond_a
    return v3
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->D:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->F:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->G:Ljava/lang/Integer;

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
    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->H:Ljava/lang/String;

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
    iget-boolean v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->J:Z

    .line 49
    .line 50
    const/16 v2, 0x1f

    .line 51
    .line 52
    invoke-static {v0, v2, v1}, Ld2/fn;->J(IIZ)I

    .line 53
    .line 54
    .line 55
    move-result v0

    .line 56
    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->K:Ljava/lang/Boolean;

    .line 57
    .line 58
    const/4 v2, 0x0

    .line 59
    if-eqz v1, :cond_4

    .line 60
    .line 61
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 62
    .line 63
    .line 64
    move-result v2

    .line 65
    :cond_4
    add-int/2addr v0, v2

    .line 66
    mul-int/lit8 v0, v0, 0x1f

    .line 67
    .line 68
    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->L:Ljava/lang/String;

    .line 69
    .line 70
    const/4 v2, 0x0

    .line 71
    if-eqz v1, :cond_5

    .line 72
    .line 73
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 74
    .line 75
    .line 76
    move-result v2

    .line 77
    :cond_5
    add-int/2addr v0, v2

    .line 78
    mul-int/lit8 v0, v0, 0x1f

    .line 79
    .line 80
    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->M:Ljava/lang/String;

    .line 81
    .line 82
    const/4 v2, 0x0

    .line 83
    if-eqz v1, :cond_6

    .line 84
    .line 85
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 86
    .line 87
    .line 88
    move-result v2

    .line 89
    :cond_6
    add-int/2addr v0, v2

    .line 90
    mul-int/lit8 v0, v0, 0x1f

    .line 91
    .line 92
    iget-object p0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;->N:Ljava/lang/Boolean;

    .line 93
    .line 94
    const/4 v1, 0x0

    .line 95
    if-eqz p0, :cond_7

    .line 96
    .line 97
    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    .line 98
    .line 99
    .line 100
    move-result v1

    .line 101
    :cond_7
    add-int/2addr v0, v1

    .line 102
    return v0
.end method

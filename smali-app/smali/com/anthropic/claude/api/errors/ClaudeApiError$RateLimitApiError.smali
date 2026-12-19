.class public final Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;
.super Lcom/anthropic/claude/api/errors/b;
.source "SourceFile"


# instance fields
.field public final D:Ljava/lang/String;

.field public final F:Lc92/b9;

.field public final G:Lc98/g;

.field public final H:Ljava/lang/Integer;

.field public final J:Lp80/n;

.field public final K:Ljava/lang/Boolean;

.field public final L:Ljava/lang/String;

.field public final M:Ljava/lang/String;

.field public final N:Ljava/lang/Integer;

.field public final P:Ljava/lang/String;

.field public final Q:Ljava/lang/Boolean;

.field public final R:Ljava/lang/String;

.field public final S:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lc92/b9;Lc98/g;Ljava/lang/Integer;Lp80/n;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 64
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 65
    iput-object p1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->D:Ljava/lang/String;

    .line 66
    iput-object p2, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->F:Lc92/b9;

    .line 67
    iput-object p3, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->G:Lc98/g;

    .line 68
    iput-object p4, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->H:Ljava/lang/Integer;

    .line 69
    iput-object p5, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->J:Lp80/n;

    .line 70
    iput-object p6, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->K:Ljava/lang/Boolean;

    .line 71
    iput-object p7, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->L:Ljava/lang/String;

    .line 72
    iput-object p8, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->M:Ljava/lang/String;

    .line 73
    iput-object p9, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->N:Ljava/lang/Integer;

    .line 74
    iput-object p10, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->P:Ljava/lang/String;

    .line 75
    iput-object p11, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->Q:Ljava/lang/Boolean;

    .line 76
    iput-object p12, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->R:Ljava/lang/String;

    .line 77
    iput-object p13, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->S:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Lc92/b9;Lc98/g;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 4

    and-int/lit8 v0, p11, 0x4

    if-eqz v0, :cond_0

    const/4 p3, 0x0

    :cond_0
    and-int/lit16 v0, p11, 0x100

    if-eqz v0, :cond_1

    const/4 p6, 0x0

    :cond_1
    and-int/lit16 v0, p11, 0x400

    if-eqz v0, :cond_2

    const/4 p8, 0x0

    :cond_2
    and-int/lit16 v0, p11, 0x1000

    if-eqz v0, :cond_3

    const/4 p10, 0x0

    :cond_3
    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object p0, p3

    const/4 p1, 0x0

    const/4 p2, 0x0

    const/4 p3, 0x0

    invoke-direct/range {v1 .. v14}, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;-><init>(Ljava/lang/String;Lc92/b9;Lc98/g;Ljava/lang/Integer;Lp80/n;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static BF(Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;Lc98/g;Ljava/lang/Integer;Lp80/n;Ljava/lang/Boolean;I)Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;
    .locals 10

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->D:Ljava/lang/String;

    iget-object v2, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->F:Lc92/b9;

    and-int/lit8 v0, p5, 0x8

    if-eqz v0, :cond_0

    iget-object p2, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->H:Ljava/lang/Integer;

    :cond_0
    and-int/lit8 v0, p5, 0x10

    if-eqz v0, :cond_1

    iget-object p3, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->J:Lp80/n;

    :cond_1
    and-int/lit8 v0, p5, 0x20

    if-eqz v0, :cond_2

    iget-object p4, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->K:Ljava/lang/Boolean;

    :cond_2
    iget-object v7, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->L:Ljava/lang/String;

    iget-object v8, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->M:Ljava/lang/String;

    iget-object v9, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->N:Ljava/lang/Integer;

    iget-object v3, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->P:Ljava/lang/String;

    iget-object v4, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->Q:Ljava/lang/Boolean;

    iget-object v5, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->R:Ljava/lang/String;

    iget-object p0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->S:Ljava/lang/String;

    new-instance v0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;

    move-object v6, p4

    move-object p5, v3

    move-object v3, p1

    move-object p1, v4

    move-object v4, p2

    move-object p2, v5

    move-object v5, p3

    move-object p3, p0

    move-object p0, p5

    invoke-direct/range {v0 .. v13}, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;-><init>(Ljava/lang/String;Lc92/b9;Lc98/g;Ljava/lang/Integer;Lp80/n;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V

    return-object v0
.end method


# virtual methods
.method public final B1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->L:Ljava/lang/String;

    return-object v0
.end method

.method public final B2()Ljava/lang/Boolean;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->K:Ljava/lang/Boolean;

    return-object v0
.end method

.method public final B3()Ljava/lang/String;
    .locals 3

    iget-object p0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->D:Ljava/lang/String;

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

.method public final B7()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->D:Ljava/lang/String;

    iget-object p0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->R:Ljava/lang/String;

    invoke-static {v0, p0}, Lo88/f;->S(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final BD(Ljava/lang/StringBuilder;)V
    .locals 3

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->D:Ljava/lang/String;

    invoke-static {v0}, Lc98/n;->P(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "message"

    invoke-static {p1, v1, v0}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->F:Lc92/b9;

    const-string v2, "(withheld)"

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move-object v1, v2

    :cond_0
    const-string v0, "rateLimit"

    invoke-static {p1, v0, v1}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->G:Lc98/g;

    if-nez v0, :cond_1

    const/4 v2, 0x0

    :cond_1
    const-string v0, "creditsRequired"

    invoke-static {p1, v0, v2}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "originalRetryAfterSeconds"

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->H:Ljava/lang/Integer;

    invoke-static {p1, v0, v1}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "originalFreshAfter"

    iget-object p0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->J:Lp80/n;

    invoke-static {p1, v0, p0}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public final C()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->N:Ljava/lang/Integer;

    return-object v0
.end method

.method public final D()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->P:Ljava/lang/String;

    return-object v0
.end method

.method public final F()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->R:Ljava/lang/String;

    return-object v0
.end method

.method public final H()Ljava/lang/Boolean;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->Q:Ljava/lang/Boolean;

    return-object v0
.end method

.method public final M()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->M:Ljava/lang/String;

    return-object v0
.end method

.method public final N()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->S:Ljava/lang/String;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v3, 0x1

    if-ne p0, p1, :cond_0

    return v3

    :cond_0
    instance-of v0, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;

    const/4 v2, 0x0

    if-nez v0, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->D:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->D:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    return v2

    :cond_2
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->F:Lc92/b9;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->F:Lc92/b9;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    return v2

    :cond_3
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->G:Lc98/g;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->G:Lc98/g;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    return v2

    :cond_4
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->H:Ljava/lang/Integer;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->H:Ljava/lang/Integer;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    return v2

    :cond_5
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->J:Lp80/n;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->J:Lp80/n;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    return v2

    :cond_6
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->K:Ljava/lang/Boolean;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->K:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    return v2

    :cond_7
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->L:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->L:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    return v2

    :cond_8
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->M:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->M:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9

    return v2

    :cond_9
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->N:Ljava/lang/Integer;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->N:Ljava/lang/Integer;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_a

    return v2

    :cond_a
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->P:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->P:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_b

    return v2

    :cond_b
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->Q:Ljava/lang/Boolean;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->Q:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_c

    return v2

    :cond_c
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->R:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->R:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_d

    return v2

    :cond_d
    iget-object p0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->S:Ljava/lang/String;

    iget-object v0, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->S:Ljava/lang/String;

    invoke-static {p0, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_e

    return v2

    :cond_e
    return v3
.end method

.method public final hashCode()I
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->D:Ljava/lang/String;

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
    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->F:Lc92/b9;

    .line 13
    .line 14
    const/4 v2, 0x0

    .line 15
    if-eqz v1, :cond_1

    .line 16
    .line 17
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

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
    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->G:Lc98/g;

    .line 25
    .line 26
    const/4 v2, 0x0

    .line 27
    if-eqz v1, :cond_2

    .line 28
    .line 29
    invoke-virtual {v1}, Lg51/c;->hashCode()I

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
    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->H:Ljava/lang/Integer;

    .line 37
    .line 38
    const/4 v2, 0x0

    .line 39
    if-eqz v1, :cond_3

    .line 40
    .line 41
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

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
    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->J:Lp80/n;

    .line 49
    .line 50
    const/4 v2, 0x0

    .line 51
    if-eqz v1, :cond_4

    .line 52
    .line 53
    invoke-virtual {v1}, Lp80/n;->hashCode()I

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
    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->K:Ljava/lang/Boolean;

    .line 61
    .line 62
    const/4 v2, 0x0

    .line 63
    if-eqz v1, :cond_5

    .line 64
    .line 65
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 66
    .line 67
    .line 68
    move-result v2

    .line 69
    :cond_5
    add-int/2addr v0, v2

    .line 70
    mul-int/lit8 v0, v0, 0x1f

    .line 71
    .line 72
    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->L:Ljava/lang/String;

    .line 73
    .line 74
    const/4 v2, 0x0

    .line 75
    if-eqz v1, :cond_6

    .line 76
    .line 77
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 78
    .line 79
    .line 80
    move-result v2

    .line 81
    :cond_6
    add-int/2addr v0, v2

    .line 82
    mul-int/lit8 v0, v0, 0x1f

    .line 83
    .line 84
    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->M:Ljava/lang/String;

    .line 85
    .line 86
    const/4 v2, 0x0

    .line 87
    if-eqz v1, :cond_7

    .line 88
    .line 89
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 90
    .line 91
    .line 92
    move-result v2

    .line 93
    :cond_7
    add-int/2addr v0, v2

    .line 94
    mul-int/lit8 v0, v0, 0x1f

    .line 95
    .line 96
    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->N:Ljava/lang/Integer;

    .line 97
    .line 98
    const/4 v2, 0x0

    .line 99
    if-eqz v1, :cond_8

    .line 100
    .line 101
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 102
    .line 103
    .line 104
    move-result v2

    .line 105
    :cond_8
    add-int/2addr v0, v2

    .line 106
    mul-int/lit8 v0, v0, 0x1f

    .line 107
    .line 108
    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->P:Ljava/lang/String;

    .line 109
    .line 110
    const/4 v2, 0x0

    .line 111
    if-eqz v1, :cond_9

    .line 112
    .line 113
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 114
    .line 115
    .line 116
    move-result v2

    .line 117
    :cond_9
    add-int/2addr v0, v2

    .line 118
    mul-int/lit8 v0, v0, 0x1f

    .line 119
    .line 120
    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->Q:Ljava/lang/Boolean;

    .line 121
    .line 122
    const/4 v2, 0x0

    .line 123
    if-eqz v1, :cond_a

    .line 124
    .line 125
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 126
    .line 127
    .line 128
    move-result v2

    .line 129
    :cond_a
    add-int/2addr v0, v2

    .line 130
    mul-int/lit8 v0, v0, 0x1f

    .line 131
    .line 132
    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->R:Ljava/lang/String;

    .line 133
    .line 134
    const/4 v2, 0x0

    .line 135
    if-eqz v1, :cond_b

    .line 136
    .line 137
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 138
    .line 139
    .line 140
    move-result v2

    .line 141
    :cond_b
    add-int/2addr v0, v2

    .line 142
    mul-int/lit8 v0, v0, 0x1f

    .line 143
    .line 144
    iget-object p0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->S:Ljava/lang/String;

    .line 145
    .line 146
    const/4 v1, 0x0

    .line 147
    if-eqz p0, :cond_c

    .line 148
    .line 149
    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    .line 150
    .line 151
    .line 152
    move-result v1

    .line 153
    :cond_c
    add-int/2addr v0, v1

    .line 154
    return v0
.end method

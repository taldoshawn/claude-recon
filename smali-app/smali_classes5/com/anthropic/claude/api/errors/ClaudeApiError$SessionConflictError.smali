.class public final Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;
.super Lcom/anthropic/claude/api/errors/b;
.source "SourceFile"


# instance fields
.field public final D:Lc98/j;

.field public final F:Ljava/lang/String;

.field public final G:Ljava/lang/String;

.field public final H:Ljava/lang/Integer;

.field public final J:Ljava/lang/String;

.field public final K:Ljava/lang/Boolean;

.field public final L:Ljava/lang/String;

.field public final M:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lc98/j;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->D:Lc98/j;

    iput-object p2, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->F:Ljava/lang/String;

    iput-object p3, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->G:Ljava/lang/String;

    iput-object p4, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->H:Ljava/lang/Integer;

    iput-object p5, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->J:Ljava/lang/String;

    iput-object p6, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->K:Ljava/lang/Boolean;

    iput-object p7, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->L:Ljava/lang/String;

    iput-object p8, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->M:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final B1()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->F:Ljava/lang/String;

    return-object v0
.end method

.method public final B3()Ljava/lang/String;
    .locals 3

    iget-object p0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->G:Ljava/lang/String;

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
    .locals 1

    const-string v0, "type"

    iget-object p0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->D:Lc98/j;

    invoke-static {p1, v0, p0}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public final C()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->H:Ljava/lang/Integer;

    return-object v0
.end method

.method public final D()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->J:Ljava/lang/String;

    return-object v0
.end method

.method public final F()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->L:Ljava/lang/String;

    return-object v0
.end method

.method public final H()Ljava/lang/Boolean;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->K:Ljava/lang/Boolean;

    return-object v0
.end method

.method public final M()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->G:Ljava/lang/String;

    return-object v0
.end method

.method public final N()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->M:Ljava/lang/String;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    if-eq p0, p1, :cond_1

    instance-of v0, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;

    if-eqz v0, :cond_0

    check-cast p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->D:Lc98/j;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->D:Lc98/j;

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->F:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->F:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->G:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->G:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->H:Ljava/lang/Integer;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->H:Ljava/lang/Integer;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->J:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->J:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->K:Ljava/lang/Boolean;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->K:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->L:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->L:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->M:Ljava/lang/String;

    iget-object v0, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->M:Ljava/lang/String;

    invoke-static {p0, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    const/4 v0, 0x1

    return v0
.end method

.method public final hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->D:Lc98/j;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->F:Ljava/lang/String;

    const/16 v2, 0x1f

    invoke-static {v0, v2, v1}, Le8/l;->F(IILjava/lang/String;)I

    move-result v0

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->G:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    :cond_0
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->H:Ljava/lang/Integer;

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :cond_1
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->J:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    :cond_2
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->K:Ljava/lang/Boolean;

    const/4 v2, 0x0

    if-eqz v1, :cond_3

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :cond_3
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->L:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_4

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    :cond_4
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object p0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$SessionConflictError;->M:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz p0, :cond_5

    invoke-virtual {p0}, Ljava/lang/String;->hashCode()I

    move-result v1

    :cond_5
    add-int/2addr v0, v1

    return v0
.end method

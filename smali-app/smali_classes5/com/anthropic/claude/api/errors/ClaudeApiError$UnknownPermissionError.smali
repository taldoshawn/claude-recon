.class public final Lcom/anthropic/claude/api/errors/ClaudeApiError$UnknownPermissionError;
.super Lcom/anthropic/claude/api/errors/b;
.source "SourceFile"


# instance fields
.field public final D:Ljava/lang/String;

.field public final F:I


# direct methods
.method public constructor <init>(Ljava/lang/String;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$UnknownPermissionError;->D:Ljava/lang/String;

    iput p2, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$UnknownPermissionError;->F:I

    return-void
.end method


# virtual methods
.method public final B1()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final B3()Ljava/lang/String;
    .locals 3

    iget-object p0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$UnknownPermissionError;->D:Ljava/lang/String;

    invoke-static {p0}, Lp79/x;->FG(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v1, 0x0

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

    iget p0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$UnknownPermissionError;->F:I

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public final M()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$UnknownPermissionError;->D:Ljava/lang/String;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    if-eq p0, p1, :cond_1

    instance-of v0, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$UnknownPermissionError;

    if-eqz v0, :cond_0

    check-cast p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$UnknownPermissionError;

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$UnknownPermissionError;->D:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$UnknownPermissionError;->D:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$UnknownPermissionError;->F:I

    iget v1, p1, Lcom/anthropic/claude/api/errors/ClaudeApiError$UnknownPermissionError;->F:I

    if-eq v0, v1, :cond_1

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    const/4 v0, 0x1

    return v0
.end method

.method public final hashCode()I
    .locals 2

    iget-object v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$UnknownPermissionError;->D:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget p0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$UnknownPermissionError;->F:I

    invoke-static {p0, v0, v1}, Lc68/p;->B1(III)I

    move-result p0

    return p0
.end method

.class final Lcom/anthropic/claude/chat/bottomsheet/d6;
.super Lm3/bt;
.source "SourceFile"


# instance fields
.field public final CF:Lm3/cf;


# direct methods
.method public constructor <init>(Lm3/cf;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/d6;->CF:Lm3/cf;

    return-void
.end method


# virtual methods
.method public final create()Lj6/v;
    .locals 1

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/d5;

    invoke-direct {v0, p0}, Lcom/anthropic/claude/chat/bottomsheet/d5;-><init>(Lcom/anthropic/claude/chat/bottomsheet/d6;)V

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v1, 0x1

    if-ne p0, p1, :cond_0

    return v1

    :cond_0
    instance-of v0, p1, Lcom/anthropic/claude/chat/bottomsheet/d6;

    const/4 v2, 0x0

    if-nez v0, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/anthropic/claude/chat/bottomsheet/d6;

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/d6;->CF:Lm3/cf;

    iget-object v0, p1, Lcom/anthropic/claude/chat/bottomsheet/d6;->CF:Lm3/cf;

    invoke-static {p0, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    return v2

    :cond_2
    return v1
.end method

.method public final hashCode()I
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/d6;->CF:Lm3/cf;

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

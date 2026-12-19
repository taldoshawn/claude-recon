.class public final synthetic Lcom/anthropic/claude/api/mcp/institutions/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public final synthetic CF:B


# direct methods
.method public synthetic constructor <init>(B)V
    .locals 0

    iput-byte p1, p0, Lcom/anthropic/claude/api/mcp/institutions/b;->CF:B

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    iget-byte p0, p0, Lcom/anthropic/claude/api/mcp/institutions/b;->CF:B

    check-cast p1, Ljava/lang/String;

    packed-switch p0, :pswitch_data_0

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-eqz v0, :cond_0

    return-object p1

    :cond_0
    new-instance v0, Lcom/anthropic/claude/api/mcp/institutions/NoText;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :pswitch_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-eqz v0, :cond_6

    invoke-static {p1}, Lk33/b1;->L(Ljava/lang/CharSequence;)I

    move-result v0

    const/16 v1, 0xc8

    const/4 v3, 0x0

    const/4 v4, 0x0

    if-gt v0, v1, :cond_5

    :goto_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    const/16 v2, 0xa

    if-ge v4, v0, :cond_2

    invoke-virtual {p1, v4}, Ljava/lang/String;->charAt(I)C

    move-result v0

    if-ne v0, v2, :cond_1

    add-int/lit8 v3, v3, 0x1

    :cond_1
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_2
    const/4 v0, 0x4

    const/4 v4, 0x0

    if-ge v3, v0, :cond_5

    :cond_3
    :goto_1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v3, 0x0

    if-ge v4, v0, :cond_4

    invoke-static {p1, v4}, Lk33/b1;->J(Ljava/lang/CharSequence;I)I

    move-result v3

    invoke-static {v3}, Lk33/b1;->F(I)I

    move-result v0

    add-int/2addr v4, v0

    if-eq v3, v2, :cond_3

    sget-object v0, Ld09/d5;->F:Ljava/util/Set;

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    invoke-static {v3}, Ld09/d5;->B(I)Z

    move-result v0

    if-nez v0, :cond_5

    goto :goto_1

    :cond_4
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-ge v3, v0, :cond_5

    invoke-static {p1, v3}, Lk33/b1;->J(Ljava/lang/CharSequence;I)I

    move-result v4

    invoke-static {v4}, Lk33/b1;->F(I)I

    move-result v0

    add-int/2addr v3, v0

    sget-object v0, Ld09/d5;->F:Ljava/util/Set;

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    invoke-static {v4}, Ljava/lang/Character;->isWhitespace(I)Z

    move-result v0

    if-nez v0, :cond_4

    invoke-static {v4}, Ljava/lang/Character;->isSpaceChar(I)Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_2

    :cond_5
    const-string v0, "Failed requirement."

    invoke-static {v0}, Lp99/d;->B3(Ljava/lang/String;)V

    const/4 p1, 0x0

    :goto_2
    return-object p1

    :cond_6
    new-instance v0, Lcom/anthropic/claude/api/mcp/institutions/NoText;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :pswitch_1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-eqz v0, :cond_8

    invoke-static {p1}, Lq02/bb;->B(Ljava/lang/CharSequence;)Lq02/b9;

    move-result-object v0

    if-nez v0, :cond_7

    const-string v0, "not an ISO month"

    invoke-static {v0}, Lf62/bs;->H(Ljava/lang/String;)V

    const/4 v0, 0x0

    :cond_7
    return-object v0

    :cond_8
    new-instance v0, Lcom/anthropic/claude/api/mcp/institutions/NoText;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

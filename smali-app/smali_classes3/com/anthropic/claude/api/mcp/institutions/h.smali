.class public abstract Lcom/anthropic/claude/api/mcp/institutions/h;
.super Ld09/b;
.source "SourceFile"


# instance fields
.field public final H:Ljava/lang/String;

.field public final J:Lp69/g;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lp69/g;)V
    .locals 1

    sget-object v0, Ld09/xc;->B:Ld09/xc;

    invoke-direct {p0, p1, v0}, Ld09/b;-><init>(Ljava/lang/String;Lq09/d;)V

    iput-object p1, p0, Lcom/anthropic/claude/api/mcp/institutions/h;->H:Ljava/lang/String;

    iput-object p2, p0, Lcom/anthropic/claude/api/mcp/institutions/h;->J:Lp69/g;

    return-void
.end method


# virtual methods
.method public final C(Ljava/lang/Exception;Ljava/lang/String;)V
    .locals 4

    sget-object v0, Lc92/k;->B:Lc92/h;

    sget-object v3, Lc92/j;->CJ:Lc92/j;

    iget-object p0, p0, Lcom/anthropic/claude/api/mcp/institutions/h;->H:Ljava/lang/String;

    instance-of v0, p1, Lcom/anthropic/claude/api/mcp/institutions/UnreadableTextEntry;

    if-eqz v0, :cond_0

    check-cast p1, Lcom/anthropic/claude/api/mcp/institutions/UnreadableTextEntry;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_1

    iget-object v0, p1, Lcom/anthropic/claude/api/mcp/institutions/UnreadableTextEntry;->CF:Ljava/lang/String;

    goto :goto_1

    :cond_1
    const-string v0, "json_type"

    :goto_1
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "UnreadableTextEntry("

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v3, p0, v0}, Lc92/k;->B(Lc92/j;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final deserialize(Lq12/f;)Ljava/lang/Object;
    .locals 7

    iget-object v6, p0, Lcom/anthropic/claude/api/mcp/institutions/h;->H:Ljava/lang/String;

    :try_start_0
    invoke-super {p0, p1}, Lc92/n;->deserialize(Lq12/f;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;
    :try_end_0
    .catch Ljava/lang/StackOverflowError; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    new-instance v0, Lcom/anthropic/claude/api/mcp/institutions/UnreadableTextEntry;

    const-string v1, "depth"

    invoke-direct {v0, v1}, Lcom/anthropic/claude/api/mcp/institutions/UnreadableTextEntry;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0, v6}, Lcom/anthropic/claude/api/mcp/institutions/h;->C(Ljava/lang/Exception;Ljava/lang/String;)V

    const/4 v0, 0x0

    :goto_0
    const/4 v3, 0x0

    if-eqz v0, :cond_3

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v0, 0x0

    :cond_0
    if-eqz v0, :cond_3

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    const/16 v2, 0x3e8

    if-le v1, v2, :cond_1

    new-instance v0, Lcom/anthropic/claude/api/mcp/institutions/UnreadableTextEntry;

    const-string v1, "entries"

    invoke-direct {v0, v1}, Lcom/anthropic/claude/api/mcp/institutions/UnreadableTextEntry;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0, v6}, Lcom/anthropic/claude/api/mcp/institutions/h;->C(Ljava/lang/Exception;Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    new-instance v4, Lc86/v;

    const/16 v1, 0x1a

    invoke-direct {v4, v1}, Lc86/v;-><init>(B)V

    const-string v1, ""

    const/4 v2, 0x0

    const/16 v5, 0x1e

    invoke-static/range {v0 .. v5}, Lp52/b2;->C9(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lp69/g;I)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lcom/anthropic/claude/api/mcp/institutions/h;->J:Lp69/g;

    invoke-interface {v2, v1}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_2

    move-object v3, v0

    goto :goto_1

    :cond_2
    new-instance v0, Lcom/anthropic/claude/api/mcp/institutions/UnreadableTextEntry;

    const-string v1, "words"

    invoke-direct {v0, v1}, Lcom/anthropic/claude/api/mcp/institutions/UnreadableTextEntry;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0, v6}, Lcom/anthropic/claude/api/mcp/institutions/h;->C(Ljava/lang/Exception;Ljava/lang/String;)V

    :cond_3
    :goto_1
    return-object v3
.end method

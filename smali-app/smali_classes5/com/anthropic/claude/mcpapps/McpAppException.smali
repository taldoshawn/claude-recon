.class public final Lcom/anthropic/claude/mcpapps/McpAppException;
.super Ljava/lang/RuntimeException;
.source "SourceFile"


# instance fields
.field public final CF:Ljava/lang/String;

.field public final CG:Ljava/lang/Integer;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Integer;Ljava/lang/String;)V
    .locals 1

    .line 64
    const/4 v0, 0x0

    .line 65
    invoke-direct {p0, p1, p2, v0}, Lcom/anthropic/claude/mcpapps/McpAppException;-><init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 3

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result v0

    const-string v1, " ("

    const-string v2, ")"

    invoke-static {v0, v1, v2}, Le8/l;->P(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    const-string v0, ""

    :goto_0
    invoke-virtual {p2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0, p3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    iput-object p2, p0, Lcom/anthropic/claude/mcpapps/McpAppException;->CF:Ljava/lang/String;

    iput-object p1, p0, Lcom/anthropic/claude/mcpapps/McpAppException;->CG:Ljava/lang/Integer;

    return-void
.end method


# virtual methods
.method public final B()Lp53/d;
    .locals 2

    invoke-static {}, Lp52/v;->P()Lp53/d;

    move-result-object v1

    const-string v0, "{{ default }}"

    invoke-virtual {v1, v0}, Lp53/d;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lcom/anthropic/claude/mcpapps/McpAppException;->CF:Ljava/lang/String;

    invoke-virtual {v1, v0}, Lp53/d;->add(Ljava/lang/Object;)Z

    iget-object p0, p0, Lcom/anthropic/claude/mcpapps/McpAppException;->CG:Ljava/lang/Integer;

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Ljava/lang/Number;->intValue()I

    move-result v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Lp53/d;->add(Ljava/lang/Object;)Z

    :cond_0
    invoke-static {v1}, Lp52/v;->J(Ljava/util/List;)Lp53/d;

    move-result-object v0

    return-object v0
.end method

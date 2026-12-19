.class public final Lcom/anthropic/claude/mcpapps/McpAppApi$McpAppBootstrapMissException;
.super Ljava/io/IOException;
.source "SourceFile"


# instance fields
.field public final CF:Ljava/lang/String;

.field public final CG:Ljava/lang/Integer;


# direct methods
.method public constructor <init>(Ljava/lang/Integer;Ljava/lang/String;)V
    .locals 1

    const-string v0, "Bootstrap entry unusable: "

    invoke-virtual {v0, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    iput-object p2, p0, Lcom/anthropic/claude/mcpapps/McpAppApi$McpAppBootstrapMissException;->CF:Ljava/lang/String;

    iput-object p1, p0, Lcom/anthropic/claude/mcpapps/McpAppApi$McpAppBootstrapMissException;->CG:Ljava/lang/Integer;

    return-void
.end method

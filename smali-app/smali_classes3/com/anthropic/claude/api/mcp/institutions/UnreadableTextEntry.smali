.class final Lcom/anthropic/claude/api/mcp/institutions/UnreadableTextEntry;
.super Lkotlinx/serialization/SerializationException;
.source "SourceFile"


# instance fields
.field public final CF:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    const-string v0, "A list of text entries breaks the rule on "

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Lcom/anthropic/claude/api/mcp/institutions/UnreadableTextEntry;->CF:Ljava/lang/String;

    return-void
.end method

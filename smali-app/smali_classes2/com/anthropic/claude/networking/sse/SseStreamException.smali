.class public final Lcom/anthropic/claude/networking/sse/SseStreamException;
.super Ljava/lang/Exception;
.source "SourceFile"


# instance fields
.field public final CF:Ld27/d;


# direct methods
.method public constructor <init>(Ld27/d;)V
    .locals 2

    invoke-static {p1}, Ld27/n;->B(Ld27/d;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "SSE stream failed: "

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Lcom/anthropic/claude/networking/sse/SseStreamException;->CF:Ld27/d;

    return-void
.end method

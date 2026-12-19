.class public final Lcom/anthropic/claude/conversation/sse/AttachmentTextUnavailableException;
.super Ljava/lang/Exception;
.source "SourceFile"


# direct methods
.method public constructor <init>(Ljava/io/IOException;Ljava/lang/String;)V
    .locals 1

    const-string v0, "attachment text not read back: "

    invoke-virtual {v0, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p0, p2, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 64
    const/4 v0, 0x0

    .line 65
    invoke-direct {p0, v0, p1}, Lcom/anthropic/claude/conversation/sse/AttachmentTextUnavailableException;-><init>(Ljava/io/IOException;Ljava/lang/String;)V

    return-void
.end method

.class public final Lcom/anthropic/claude/conversation/bardhub/NotSentFromASavedCopy;
.super Ljava/io/IOException;
.source "SourceFile"

# interfaces
.implements Ld85/x;


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "not sent: the server has not answered the open"

    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    return-void
.end method

.class public final Lcom/anthropic/claude/conversation/bardhub/FileNotReached;
.super Ljava/io/IOException;
.source "SourceFile"

# interfaces
.implements Ld85/x;


# direct methods
.method public constructor <init>(Ljava/io/IOException;)V
    .locals 1

    const-string v0, "The session was not reached for a file"

    invoke-direct {p0, v0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

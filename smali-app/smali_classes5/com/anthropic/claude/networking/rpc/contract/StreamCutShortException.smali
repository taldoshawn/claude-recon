.class public final Lcom/anthropic/claude/networking/rpc/contract/StreamCutShortException;
.super Ljava/io/EOFException;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "the stream ended without its end-of-stream message"

    invoke-direct {p0, v0}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    return-void
.end method

.class public Lcom/anthropic/voice/internal/readaloud/ReadAloudPieceFailure;
.super Ljava/net/SocketException;
.source "SourceFile"


# instance fields
.field public final CF:Ll35/bw;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ll35/bw;)V
    .locals 0

    invoke-direct {p0, p1}, Ljava/net/SocketException;-><init>(Ljava/lang/String;)V

    iput-object p2, p0, Lcom/anthropic/voice/internal/readaloud/ReadAloudPieceFailure;->CF:Ll35/bw;

    return-void
.end method

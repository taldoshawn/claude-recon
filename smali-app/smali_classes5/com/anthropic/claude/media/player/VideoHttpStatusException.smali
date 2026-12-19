.class public final Lcom/anthropic/claude/media/player/VideoHttpStatusException;
.super Ljava/io/IOException;
.source "SourceFile"


# instance fields
.field public final CF:I


# direct methods
.method public constructor <init>(I)V
    .locals 1

    const-string v0, "video download answered HTTP "

    invoke-static {v0, p1}, Lz7/d;->R(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    iput p1, p0, Lcom/anthropic/claude/media/player/VideoHttpStatusException;->CF:I

    return-void
.end method

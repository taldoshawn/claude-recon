.class public final Lcom/anthropic/claude/conversation/cache/record/CachedMessageCodec$StaleRow;
.super Lkotlinx/serialization/SerializationException;
.source "SourceFile"


# direct methods
.method public constructor <init>(I)V
    .locals 2

    const-string v0, "a row build "

    const-string v1, " wrote does not decode"

    invoke-static {p1, v0, v1}, Le8/l;->P(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    return-void
.end method

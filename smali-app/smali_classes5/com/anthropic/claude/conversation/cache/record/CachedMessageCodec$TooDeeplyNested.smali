.class public final Lcom/anthropic/claude/conversation/cache/record/CachedMessageCodec$TooDeeplyNested;
.super Lkotlinx/serialization/SerializationException;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "content nested too deeply to store"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    return-void
.end method

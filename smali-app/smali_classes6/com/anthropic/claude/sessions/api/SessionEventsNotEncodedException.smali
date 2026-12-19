.class public final Lcom/anthropic/claude/sessions/api/SessionEventsNotEncodedException;
.super Lkotlinx/serialization/SerializationException;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "Session events were not sent: one could not be encoded as JSON, or nests too deep"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    return-void
.end method

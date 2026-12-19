.class public final Lcom/anthropic/voice/internal/wire/RefusedUpgrade;
.super Ljava/net/ProtocolException;
.source "SourceFile"


# instance fields
.field public final transient CF:Ll33/b3;


# direct methods
.method public constructor <init>(Ll33/b3;Ljava/lang/Throwable;)V
    .locals 1

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/net/ProtocolException;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Lcom/anthropic/voice/internal/wire/RefusedUpgrade;->CF:Ll33/b3;

    invoke-virtual {p2}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    move-result-object p2

    invoke-virtual {p0, p2}, Ljava/lang/Throwable;->setStackTrace([Ljava/lang/StackTraceElement;)V

    return-void
.end method

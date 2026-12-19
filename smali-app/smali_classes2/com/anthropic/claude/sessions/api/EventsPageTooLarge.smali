.class public final Lcom/anthropic/claude/sessions/api/EventsPageTooLarge;
.super Ljava/io/IOException;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "a page of a session\'s events is too large for this device"

    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    return-void
.end method

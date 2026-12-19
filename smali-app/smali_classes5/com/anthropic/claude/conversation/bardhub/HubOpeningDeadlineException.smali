.class public final Lcom/anthropic/claude/conversation/bardhub/HubOpeningDeadlineException;
.super Ljava/io/IOException;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 1

    const-string v0, "the hub timeline could not be kept up within the opening deadline"

    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    return-void
.end method

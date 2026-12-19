.class public final Lcom/anthropic/claude/conversation/bardhub/FileRefused;
.super Ljava/lang/Exception;
.source "SourceFile"

# interfaces
.implements Ld85/x;
.implements Ld85/w;


# direct methods
.method public constructor <init>(Ljava/lang/Throwable;)V
    .locals 1

    const-string v0, "The session did not take up a file"

    invoke-direct {p0, v0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

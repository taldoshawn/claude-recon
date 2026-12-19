.class final Lcom/anthropic/claude/code/remote/stores/LoadTimeoutException;
.super Ljava/lang/Exception;
.source "SourceFile"


# direct methods
.method public constructor <init>(J)V
    .locals 2

    invoke-static {p1, p2}, Lp80/j;->B7(J)Ljava/lang/String;

    move-result-object v0

    const-string v1, "environment load did not settle within "

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    return-void
.end method

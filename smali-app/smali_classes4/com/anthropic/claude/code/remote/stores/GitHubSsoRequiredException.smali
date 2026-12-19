.class public final Lcom/anthropic/claude/code/remote/stores/GitHubSsoRequiredException;
.super Ljava/lang/Exception;
.source "SourceFile"


# instance fields
.field public final CF:Ljava/util/List;


# direct methods
.method public constructor <init>(Ljava/util/List;)V
    .locals 1

    const-string v0, "GitHub SSO authorization required"

    invoke-direct {p0, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/stores/GitHubSsoRequiredException;->CF:Ljava/util/List;

    return-void
.end method

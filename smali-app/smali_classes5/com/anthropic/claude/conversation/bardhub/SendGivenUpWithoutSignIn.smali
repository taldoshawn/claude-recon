.class public final Lcom/anthropic/claude/conversation/bardhub/SendGivenUpWithoutSignIn;
.super Ljava/lang/IllegalStateException;
.source "SourceFile"


# instance fields
.field public final CF:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Z)V
    .locals 1

    const-string v0, "send refused until a sign-in that did not come "

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    iput-boolean p2, p0, Lcom/anthropic/claude/conversation/bardhub/SendGivenUpWithoutSignIn;->CF:Z

    return-void
.end method


# virtual methods
.method public final B()Z
    .locals 1

    iget-boolean v0, p0, Lcom/anthropic/claude/conversation/bardhub/SendGivenUpWithoutSignIn;->CF:Z

    return v0
.end method

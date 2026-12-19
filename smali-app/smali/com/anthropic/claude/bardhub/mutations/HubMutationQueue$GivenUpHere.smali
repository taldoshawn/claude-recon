.class final Lcom/anthropic/claude/bardhub/mutations/HubMutationQueue$GivenUpHere;
.super Ljava/util/concurrent/CancellationException;
.source "SourceFile"


# instance fields
.field public final CF:Lcom/anthropic/claude/bardhub/BardError$Terminal;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/bardhub/BardError$Terminal;)V
    .locals 1

    const-string v0, "the request was given up"

    invoke-direct {p0, v0}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Lcom/anthropic/claude/bardhub/mutations/HubMutationQueue$GivenUpHere;->CF:Lcom/anthropic/claude/bardhub/BardError$Terminal;

    return-void
.end method

.class final Lcom/anthropic/claude/bardhub/mutations/HubMutationQueue$HungAttemptCancelled;
.super Ljava/util/concurrent/CancellationException;
.source "SourceFile"


# instance fields
.field public final CF:Ld87/b5;

.field public final CG:J


# direct methods
.method public constructor <init>(Ld87/b5;J)V
    .locals 2

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v0, "hung attempt cancelled: "

    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " returned "

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, "ms into it"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Lcom/anthropic/claude/bardhub/mutations/HubMutationQueue$HungAttemptCancelled;->CF:Ld87/b5;

    iput-wide p2, p0, Lcom/anthropic/claude/bardhub/mutations/HubMutationQueue$HungAttemptCancelled;->CG:J

    return-void
.end method

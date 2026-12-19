.class final Lcom/anthropic/claude/sunnypuddle/link/NotSent;
.super Ljava/lang/RuntimeException;
.source "SourceFile"


# instance fields
.field public final CF:I

.field public final CG:Ljava/lang/Throwable;


# direct methods
.method public constructor <init>(ILjava/lang/Throwable;)V
    .locals 1

    invoke-static {p1}, Lj18/bf5;->D(I)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    iput p1, p0, Lcom/anthropic/claude/sunnypuddle/link/NotSent;->CF:I

    iput-object p2, p0, Lcom/anthropic/claude/sunnypuddle/link/NotSent;->CG:Ljava/lang/Throwable;

    return-void
.end method

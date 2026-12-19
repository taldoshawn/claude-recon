.class public final Lcom/anthropic/claude/pro/PurchaseCancellation;
.super Ljava/util/concurrent/CancellationException;
.source "SourceFile"


# instance fields
.field public final CF:Z

.field public final CG:Ljava/util/concurrent/CancellationException;


# direct methods
.method public constructor <init>(ZLjava/util/concurrent/CancellationException;)V
    .locals 1

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    iput-boolean p1, p0, Lcom/anthropic/claude/pro/PurchaseCancellation;->CF:Z

    iput-object p2, p0, Lcom/anthropic/claude/pro/PurchaseCancellation;->CG:Ljava/util/concurrent/CancellationException;

    return-void
.end method


# virtual methods
.method public final getCause()Ljava/lang/Throwable;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/pro/PurchaseCancellation;->CG:Ljava/util/concurrent/CancellationException;

    return-object v0
.end method

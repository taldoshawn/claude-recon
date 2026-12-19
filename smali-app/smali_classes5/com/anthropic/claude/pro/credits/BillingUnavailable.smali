.class public final Lcom/anthropic/claude/pro/credits/BillingUnavailable;
.super Ljava/lang/Exception;
.source "SourceFile"


# instance fields
.field public final CF:Li63/dg;


# direct methods
.method public constructor <init>(Li63/dg;)V
    .locals 3

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    iget v0, p1, Li63/dg;->JX:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Play Billing rc="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Lcom/anthropic/claude/pro/credits/BillingUnavailable;->CF:Li63/dg;

    return-void
.end method

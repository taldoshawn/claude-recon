.class public final Lcom/anthropic/claude/bardhub/DeviceSigningGaveUp;
.super Ljava/lang/IllegalStateException;
.source "SourceFile"

# interfaces
.implements Ld85/x;


# instance fields
.field public final CF:Ld85/q;


# direct methods
.method public constructor <init>(Ld85/q;)V
    .locals 2

    invoke-interface {p1}, Ld85/q;->getDescription()Ljava/lang/String;

    move-result-object v0

    const-string v1, "action given up: "

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Lcom/anthropic/claude/bardhub/DeviceSigningGaveUp;->CF:Ld85/q;

    return-void
.end method

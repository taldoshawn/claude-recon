.class public final synthetic Lcom/anthropic/voice/internal/conversation/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Ljava/lang/String;

    new-instance v0, Lcom/anthropic/voice/internal/conversation/WireTap$Chosen;

    invoke-direct {v0, p1}, Lcom/anthropic/voice/internal/conversation/WireTap$Chosen;-><init>(Ljava/lang/String;)V

    throw v0
.end method

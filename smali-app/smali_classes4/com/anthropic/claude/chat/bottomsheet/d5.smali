.class public final Lcom/anthropic/claude/chat/bottomsheet/d5;
.super Lj6/v;
.source "SourceFile"

# interfaces
.implements Lm3/j;


# instance fields
.field public K3:Lk61/d6;

.field public final synthetic K4:Lcom/anthropic/claude/chat/bottomsheet/d6;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/chat/bottomsheet/d6;)V
    .locals 0

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/d5;->K4:Lcom/anthropic/claude/chat/bottomsheet/d6;

    invoke-direct {p0}, Lj6/v;-><init>()V

    return-void
.end method


# virtual methods
.method public final FB()V
    .locals 4

    invoke-static {p0}, Lk61/d8;->B(Lm3/j;)Lk61/d7;

    move-result-object v0

    sget-object v1, Lk61/c4;->CF:Lk61/c4;

    invoke-static {v1}, Lp52/v;->B1(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v1

    new-instance v2, Lcom/anthropic/claude/chat/bottomsheet/d4;

    iget-object v3, p0, Lcom/anthropic/claude/chat/bottomsheet/d5;->K4:Lcom/anthropic/claude/chat/bottomsheet/d6;

    invoke-direct {v2, v3}, Lcom/anthropic/claude/chat/bottomsheet/d4;-><init>(Lcom/anthropic/claude/chat/bottomsheet/d6;)V

    invoke-interface {v0, v1, v2}, Lk61/d7;->B(Ljava/util/Set;Lp69/g;)Lk61/d6;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/d5;->K3:Lk61/d6;

    return-void
.end method

.method public final FC()V
    .locals 0

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/d5;->K3:Lk61/d6;

    if-eqz p0, :cond_0

    invoke-interface {p0}, Lk61/d6;->stop()V

    :cond_0
    return-void
.end method

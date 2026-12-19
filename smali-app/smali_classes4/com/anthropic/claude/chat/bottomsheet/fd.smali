.class public final Lcom/anthropic/claude/chat/bottomsheet/fd;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public final synthetic CH:Lc84/g6;

.field public final synthetic CJ:Lp69/b;


# direct methods
.method public constructor <init>(Lc84/g6;Lp69/b;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/fd;->CH:Lc84/g6;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/fd;->CJ:Lp69/b;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/fd;->CH:Lc84/g6;

    if-nez v0, :cond_0

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/fd;->CJ:Lp69/b;

    invoke-interface {p0}, Lp69/b;->invoke()Ljava/lang/Object;

    :cond_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

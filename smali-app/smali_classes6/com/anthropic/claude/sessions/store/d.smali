.class public final Lcom/anthropic/claude/sessions/store/d;
.super Lg51/g;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CJ:Lp90/cx;

.field public CK:Z

.field public final synthetic CL:Lcom/anthropic/claude/sessions/store/f;

.field public final synthetic CM:Ljava/lang/String;

.field public final synthetic CN:Ljava/util/List;

.field public final synthetic CP:Lp69/b;

.field public final synthetic JX:Lp70/b5;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/sessions/store/f;Ljava/lang/String;Ljava/util/List;Lp69/b;Lp70/b5;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/sessions/store/d;->CL:Lcom/anthropic/claude/sessions/store/f;

    iput-object p2, p0, Lcom/anthropic/claude/sessions/store/d;->CM:Ljava/lang/String;

    iput-object p3, p0, Lcom/anthropic/claude/sessions/store/d;->CN:Ljava/util/List;

    iput-object p4, p0, Lcom/anthropic/claude/sessions/store/d;->CP:Lp69/b;

    iput-object p5, p0, Lcom/anthropic/claude/sessions/store/d;->JX:Lp70/b5;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget-object v6, p0, Lg51/g;->CH:Ljava/lang/Object;

    check-cast v6, Lp90/b8;

    iget-boolean v0, p0, Lcom/anthropic/claude/sessions/store/d;->CK:Z

    const/4 v7, 0x0

    if-eqz v0, :cond_0

    iget-object v3, p0, Lcom/anthropic/claude/sessions/store/d;->CJ:Lp90/cx;

    :try_start_0
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/anthropic/claude/sessions/store/SessionEventStore$StreamCouldNotBeRevived; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    new-instance v0, Li97/w7;

    iget-object v4, p0, Lcom/anthropic/claude/sessions/store/d;->CP:Lp69/b;

    iget-object v1, p0, Lcom/anthropic/claude/sessions/store/d;->CL:Lcom/anthropic/claude/sessions/store/f;

    iget-object v2, p0, Lcom/anthropic/claude/sessions/store/d;->CM:Ljava/lang/String;

    iget-object v3, p0, Lcom/anthropic/claude/sessions/store/d;->CN:Ljava/util/List;

    const/16 v5, 0xd

    invoke-direct/range {v0 .. v5}, Li97/w7;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v3, 0x3

    invoke-static {v6, v7, v7, v0, v3}, Lp90/b9;->M(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/bf;

    move-result-object v4

    new-instance v0, Li97/l3;

    iget-object v2, p0, Lcom/anthropic/claude/sessions/store/d;->JX:Lp70/b5;

    const/16 v5, 0x16

    invoke-direct {v0, v1, v4, v2, v5}, Li97/l3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v6, v7, v7, v0, v3}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v3

    :try_start_1
    iput-object v7, p0, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v3, p0, Lcom/anthropic/claude/sessions/store/d;->CJ:Lp90/cx;

    const/4 v1, 0x1

    iput-boolean v1, p0, Lcom/anthropic/claude/sessions/store/d;->CK:Z

    invoke-virtual {v4, p0}, Lp90/cm;->V(Lp58/f;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Lcom/anthropic/claude/sessions/store/SessionEventStore$StreamCouldNotBeRevived; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne p1, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    :try_start_2
    check-cast p1, Lj18/dj7;
    :try_end_2
    .catch Lcom/anthropic/claude/sessions/store/SessionEventStore$StreamCouldNotBeRevived; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-interface {v3, v7}, Lp90/c7;->J(Ljava/util/concurrent/CancellationException;)V

    return-object p1

    :catchall_1
    move-exception v1

    goto :goto_1

    :catch_0
    :try_start_3
    sget-object v1, Lj18/dj5;->CH:Lj18/dj5;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    invoke-interface {v3, v7}, Lp90/c7;->J(Ljava/util/concurrent/CancellationException;)V

    return-object v1

    :goto_1
    invoke-interface {v3, v7}, Lp90/c7;->J(Ljava/util/concurrent/CancellationException;)V

    throw v1
.end method

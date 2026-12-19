.class public final Lcom/anthropic/claude/chat/input/images/d;
.super Lp60/l;
.source "SourceFile"

# interfaces
.implements Lp69/k;


# instance fields
.field public CF:Le39/r;

.field public CG:B

.field public synthetic CH:Le38/f9;

.field public final synthetic CJ:Lcom/anthropic/claude/chat/input/images/f;

.field public final synthetic CK:Le38/d7;

.field public final synthetic CL:Le39/bf;

.field public final synthetic CM:Le39/b3;

.field public final synthetic CN:Lp69/g;

.field public final synthetic CP:Z


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/chat/input/images/f;Le38/d7;Le39/bf;Le39/b3;Lp69/g;ZLp58/f;)V
    .locals 1

    iput-object p1, p0, Lcom/anthropic/claude/chat/input/images/d;->CJ:Lcom/anthropic/claude/chat/input/images/f;

    iput-object p2, p0, Lcom/anthropic/claude/chat/input/images/d;->CK:Le38/d7;

    iput-object p3, p0, Lcom/anthropic/claude/chat/input/images/d;->CL:Le39/bf;

    iput-object p4, p0, Lcom/anthropic/claude/chat/input/images/d;->CM:Le39/b3;

    iput-object p5, p0, Lcom/anthropic/claude/chat/input/images/d;->CN:Lp69/g;

    iput-boolean p6, p0, Lcom/anthropic/claude/chat/input/images/d;->CP:Z

    const/4 v0, 0x3

    invoke-direct {p0, v0, p7}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    check-cast p1, Lp90/b8;

    check-cast p2, Le38/f9;

    check-cast p3, Lp58/f;

    new-instance v0, Lcom/anthropic/claude/chat/input/images/d;

    iget-object v5, p0, Lcom/anthropic/claude/chat/input/images/d;->CN:Lp69/g;

    iget-boolean v6, p0, Lcom/anthropic/claude/chat/input/images/d;->CP:Z

    iget-object v1, p0, Lcom/anthropic/claude/chat/input/images/d;->CJ:Lcom/anthropic/claude/chat/input/images/f;

    iget-object v2, p0, Lcom/anthropic/claude/chat/input/images/d;->CK:Le38/d7;

    iget-object v3, p0, Lcom/anthropic/claude/chat/input/images/d;->CL:Le39/bf;

    iget-object v4, p0, Lcom/anthropic/claude/chat/input/images/d;->CM:Le39/b3;

    move-object v7, p3

    invoke-direct/range {v0 .. v7}, Lcom/anthropic/claude/chat/input/images/d;-><init>(Lcom/anthropic/claude/chat/input/images/f;Le38/d7;Le39/bf;Le39/b3;Lp69/g;ZLp58/f;)V

    iput-object p2, v0, Lcom/anthropic/claude/chat/input/images/d;->CH:Le38/f9;

    sget-object v1, Lp51/b2;->B:Lp51/b2;

    invoke-virtual {v0, v1}, Lcom/anthropic/claude/chat/input/images/d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    iget-object v4, p0, Lcom/anthropic/claude/chat/input/images/d;->CH:Le38/f9;

    iget-byte v1, p0, Lcom/anthropic/claude/chat/input/images/d;->CG:B

    iget-object v0, p0, Lcom/anthropic/claude/chat/input/images/d;->CJ:Lcom/anthropic/claude/chat/input/images/f;

    sget-object v7, Lp59/b;->CF:Lp59/b;

    const/4 v6, 0x1

    const/4 v8, 0x0

    const/16 v9, 0xc

    const/4 v10, 0x2

    if-eqz v1, :cond_2

    if-eq v1, v6, :cond_1

    iget-object v3, p0, Lcom/anthropic/claude/chat/input/images/d;->CF:Le39/r;

    if-eq v1, v10, :cond_0

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_5

    :cond_0
    check-cast v3, Lcom/anthropic/claude/chat/input/images/WebPImageCompressor$StagedWriteFailed;

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    :try_start_0
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/anthropic/claude/chat/input/images/WebPImageCompressor$StagedWriteFailed; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    goto :goto_1

    :cond_2
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v1, p0, Lcom/anthropic/claude/chat/input/images/d;->CP:Z

    if-nez v1, :cond_3

    const/4 v4, 0x0

    :cond_3
    :try_start_1
    iget-object v1, p0, Lcom/anthropic/claude/chat/input/images/d;->CK:Le38/d7;

    iget-object v2, p0, Lcom/anthropic/claude/chat/input/images/d;->CL:Le39/bf;

    iget-object v3, p0, Lcom/anthropic/claude/chat/input/images/d;->CM:Le39/b3;

    iget-object v5, p0, Lcom/anthropic/claude/chat/input/images/d;->CN:Lp69/g;

    iput-object v8, p0, Lcom/anthropic/claude/chat/input/images/d;->CH:Le38/f9;

    iput-byte v6, p0, Lcom/anthropic/claude/chat/input/images/d;->CG:B

    new-instance v6, Ld51/bb;

    invoke-direct {v6, v0, p0, v9}, Ld51/bb;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual/range {v0 .. v6}, Lcom/anthropic/claude/chat/input/images/f;->B(Le38/d7;Le39/bf;Le39/b3;Le38/f9;Lp69/g;Ld51/bb;)Ljava/lang/Object;

    move-result-object p1

    if-eq p1, v7, :cond_6

    :goto_0
    move-object v3, p1

    check-cast v3, Le39/r;
    :try_end_1
    .catch Lcom/anthropic/claude/chat/input/images/WebPImageCompressor$StagedWriteFailed; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_3

    :goto_1
    new-instance v3, Lcom/anthropic/claude/core/telemetry/SilentException;

    invoke-virtual {v1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_4

    invoke-static {v1}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v2

    :cond_4
    const-string v1, "Staged encode write failed ("

    const-string v4, "); re-encoding into memory"

    invoke-static {v1, v2, v4}, Ld54/ss;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v3, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    sget-object v1, Lg59/z;->CG:Lg59/z;

    const/4 v2, 0x6

    invoke-static {v3, v1, v8, v2}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V

    iput-object v8, p0, Lcom/anthropic/claude/chat/input/images/d;->CH:Le38/f9;

    iput-object v8, p0, Lcom/anthropic/claude/chat/input/images/d;->CF:Le39/r;

    iput-byte v10, p0, Lcom/anthropic/claude/chat/input/images/d;->CG:B

    new-instance v6, Ld51/bb;

    invoke-direct {v6, v0, p0, v9}, Ld51/bb;-><init>(Ljava/lang/Object;Lp58/f;B)V

    iget-object v1, p0, Lcom/anthropic/claude/chat/input/images/d;->CK:Le38/d7;

    iget-object v2, p0, Lcom/anthropic/claude/chat/input/images/d;->CL:Le39/bf;

    iget-object v3, p0, Lcom/anthropic/claude/chat/input/images/d;->CM:Le39/b3;

    iget-object v5, p0, Lcom/anthropic/claude/chat/input/images/d;->CN:Lp69/g;

    const/4 v4, 0x0

    invoke-virtual/range {v0 .. v6}, Lcom/anthropic/claude/chat/input/images/f;->B(Le38/d7;Le39/bf;Le39/b3;Le38/f9;Lp69/g;Ld51/bb;)Ljava/lang/Object;

    move-result-object p1

    if-eq p1, v7, :cond_6

    :goto_2
    move-object v3, p1

    check-cast v3, Le39/r;

    :goto_3
    if-eqz v3, :cond_8

    iget-object v4, v0, Lcom/anthropic/claude/chat/input/images/f;->C:Le38/fk;

    iput-object v8, p0, Lcom/anthropic/claude/chat/input/images/d;->CH:Le38/f9;

    iput-object v3, p0, Lcom/anthropic/claude/chat/input/images/d;->CF:Le39/r;

    const/4 v0, 0x3

    iput-byte v0, p0, Lcom/anthropic/claude/chat/input/images/d;->CG:B

    iget-object v0, p0, Lcom/anthropic/claude/chat/input/images/d;->CK:Le38/d7;

    invoke-virtual {v0}, Le38/d7;->B41()Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_5

    iget-object v1, v4, Le38/fk;->G:Lg12/j;

    invoke-interface {v1}, Lg12/j;->C()Lp90/b4;

    move-result-object v1

    new-instance v2, Le32/c8;

    const/16 v5, 0xa

    invoke-direct {v2, v4, v0, v5}, Le32/c8;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v1, v2, p0}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object p1

    goto :goto_4

    :cond_5
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    :goto_4
    if-ne p1, v7, :cond_7

    :cond_6
    return-object v7

    :cond_7
    :goto_5
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_9

    :cond_8
    const/4 v3, 0x0

    :cond_9
    return-object v3
.end method

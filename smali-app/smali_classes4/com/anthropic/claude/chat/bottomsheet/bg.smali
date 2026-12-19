.class public final Lcom/anthropic/claude/chat/bottomsheet/bg;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CH:B

.field public final synthetic CJ:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination;

.field public final synthetic CK:Z

.field public final synthetic CL:Ld98/bg6;

.field public final synthetic CM:Lb09/t;

.field public final synthetic CN:Lcom/anthropic/claude/chat/bottomsheet/ds;

.field public final synthetic CP:Lh35/c3;

.field public final synthetic JX:Lp69/b;

.field public final synthetic JZ:Lk51/bk;

.field public final synthetic K0:Lh9/c6;

.field public final synthetic K1:Le81/jh;

.field public final synthetic K2:Ld98/bb2;

.field public final synthetic K3:Lp69/g;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination;ZLd98/bg6;Lb09/t;Lcom/anthropic/claude/chat/bottomsheet/ds;Lh35/c3;Lp69/b;Lk51/bk;Lh9/c6;Le81/jh;Ld98/bb2;Lp69/g;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/bg;->CJ:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination;

    iput-boolean p2, p0, Lcom/anthropic/claude/chat/bottomsheet/bg;->CK:Z

    iput-object p3, p0, Lcom/anthropic/claude/chat/bottomsheet/bg;->CL:Ld98/bg6;

    iput-object p4, p0, Lcom/anthropic/claude/chat/bottomsheet/bg;->CM:Lb09/t;

    iput-object p5, p0, Lcom/anthropic/claude/chat/bottomsheet/bg;->CN:Lcom/anthropic/claude/chat/bottomsheet/ds;

    iput-object p6, p0, Lcom/anthropic/claude/chat/bottomsheet/bg;->CP:Lh35/c3;

    iput-object p7, p0, Lcom/anthropic/claude/chat/bottomsheet/bg;->JX:Lp69/b;

    iput-object p8, p0, Lcom/anthropic/claude/chat/bottomsheet/bg;->JZ:Lk51/bk;

    iput-object p9, p0, Lcom/anthropic/claude/chat/bottomsheet/bg;->K0:Lh9/c6;

    iput-object p10, p0, Lcom/anthropic/claude/chat/bottomsheet/bg;->K1:Le81/jh;

    iput-object p11, p0, Lcom/anthropic/claude/chat/bottomsheet/bg;->K2:Ld98/bb2;

    iput-object p12, p0, Lcom/anthropic/claude/chat/bottomsheet/bg;->K3:Lp69/g;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p0, Lcom/anthropic/claude/chat/bottomsheet/bg;->CH:B

    sget-object v12, Lp51/b2;->B:Lp51/b2;

    if-eqz v0, :cond_0

    return-object v12

    :cond_0
    iget-object v9, p0, Lcom/anthropic/claude/chat/bottomsheet/bg;->CJ:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination;

    move-object v0, v9

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;

    iget-object v13, v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;->G:Ljava/lang/String;

    if-eqz v13, :cond_3

    new-instance v11, Lcom/anthropic/claude/chat/bottomsheet/bf;

    iget-object v8, p0, Lcom/anthropic/claude/chat/bottomsheet/bg;->K2:Ld98/bb2;

    iget-object v10, p0, Lcom/anthropic/claude/chat/bottomsheet/bg;->K3:Lp69/g;

    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/bg;->CN:Lcom/anthropic/claude/chat/bottomsheet/ds;

    iget-object v2, p0, Lcom/anthropic/claude/chat/bottomsheet/bg;->CL:Ld98/bg6;

    iget-object v3, p0, Lcom/anthropic/claude/chat/bottomsheet/bg;->CP:Lh35/c3;

    iget-object v4, p0, Lcom/anthropic/claude/chat/bottomsheet/bg;->JX:Lp69/b;

    iget-object v5, p0, Lcom/anthropic/claude/chat/bottomsheet/bg;->JZ:Lk51/bk;

    iget-object v6, p0, Lcom/anthropic/claude/chat/bottomsheet/bg;->K0:Lh9/c6;

    iget-object v7, p0, Lcom/anthropic/claude/chat/bottomsheet/bg;->K1:Le81/jh;

    move-object v0, v11

    invoke-direct/range {v0 .. v10}, Lcom/anthropic/claude/chat/bottomsheet/bf;-><init>(Lcom/anthropic/claude/chat/bottomsheet/ds;Ld98/bg6;Lh35/c3;Lp69/b;Lk51/bk;Lh9/c6;Le81/jh;Ld98/bb2;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination;Lp69/g;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/chat/bottomsheet/bg;->CK:Z

    sget-object v9, Lp59/b;->CF:Lp59/b;

    if-nez v0, :cond_1

    iget-object v0, v2, Ld98/bg6;->D:Le64/w;

    const/4 v1, 0x1

    iput-byte v1, p0, Lcom/anthropic/claude/chat/bottomsheet/bg;->CH:B

    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/bg;->CM:Lb09/t;

    invoke-virtual {v0, v13, v11, v1, p0}, Le64/w;->P(Ljava/lang/String;Le64/b3;Lb09/t;Lg51/f;)Ljava/lang/Object;

    move-result-object p0

    if-ne p0, v9, :cond_3

    goto :goto_0

    :cond_1
    iget-object v0, v2, Ld98/bg6;->D:Le64/w;

    const/4 v1, 0x2

    iput-byte v1, p0, Lcom/anthropic/claude/chat/bottomsheet/bg;->CH:B

    iget-object v0, v0, Le64/w;->LC:Lm06/d;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v5, Ld38/gw;

    const/4 v1, 0x6

    invoke-direct {v5, v0, p0, v1}, Ld38/gw;-><init>(Ljava/lang/Object;Lp58/f;B)V

    iget-object v3, p0, Lcom/anthropic/claude/chat/bottomsheet/bg;->CM:Lb09/t;

    move-object v1, v13

    move-object v2, v11

    const/4 v4, 0x1

    invoke-virtual/range {v0 .. v5}, Lm06/d;->BL(Ljava/lang/String;Le64/b3;Lb09/t;ZLd38/gw;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v9, :cond_2

    move-object v0, v12

    :cond_2
    if-ne v0, v9, :cond_3

    :goto_0
    return-object v9

    :cond_3
    return-object v12
.end method

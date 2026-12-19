.class public final Lcom/anthropic/claude/chat/navigation/b;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CH:I

.field public CJ:B

.field public final synthetic CK:Le58/f;

.field public final synthetic CL:Z

.field public final synthetic CM:Ld98/b50;

.field public final synthetic CN:Ld98/mm;

.field public final synthetic CP:Le59/h;

.field public final synthetic JX:Le58/b6;

.field public final synthetic JZ:Lk47/df;

.field public final synthetic K0:Lp93/p;

.field public final synthetic K1:I

.field public final synthetic K2:Le58/j;

.field public final synthetic K3:Lg16/b2;

.field public final synthetic K4:Lh9/c6;

.field public final synthetic K5:Lh9/c6;

.field public final synthetic K6:Lh9/c6;


# direct methods
.method public constructor <init>(Le58/f;ZLd98/b50;Ld98/mm;Le59/h;Le58/b6;Lk47/df;Lp93/p;ILe58/j;Lg16/b2;Lh9/c6;Lh9/c6;Lh9/c6;)V
    .locals 1

    iput-object p1, p0, Lcom/anthropic/claude/chat/navigation/b;->CK:Le58/f;

    iput-boolean p2, p0, Lcom/anthropic/claude/chat/navigation/b;->CL:Z

    iput-object p3, p0, Lcom/anthropic/claude/chat/navigation/b;->CM:Ld98/b50;

    iput-object p4, p0, Lcom/anthropic/claude/chat/navigation/b;->CN:Ld98/mm;

    iput-object p5, p0, Lcom/anthropic/claude/chat/navigation/b;->CP:Le59/h;

    iput-object p6, p0, Lcom/anthropic/claude/chat/navigation/b;->JX:Le58/b6;

    iput-object p7, p0, Lcom/anthropic/claude/chat/navigation/b;->JZ:Lk47/df;

    iput-object p8, p0, Lcom/anthropic/claude/chat/navigation/b;->K0:Lp93/p;

    iput p9, p0, Lcom/anthropic/claude/chat/navigation/b;->K1:I

    iput-object p10, p0, Lcom/anthropic/claude/chat/navigation/b;->K2:Le58/j;

    iput-object p11, p0, Lcom/anthropic/claude/chat/navigation/b;->K3:Lg16/b2;

    iput-object p12, p0, Lcom/anthropic/claude/chat/navigation/b;->K4:Lh9/c6;

    iput-object p13, p0, Lcom/anthropic/claude/chat/navigation/b;->K5:Lh9/c6;

    iput-object p14, p0, Lcom/anthropic/claude/chat/navigation/b;->K6:Lh9/c6;

    const/4 v0, 0x2

    const/4 p1, 0x0

    invoke-direct {p0, v0, p1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v4, p0, Lcom/anthropic/claude/chat/navigation/b;->CJ:B

    iget-object v10, p0, Lcom/anthropic/claude/chat/navigation/b;->K0:Lp93/p;

    sget-object v11, Lp51/b2;->B:Lp51/b2;

    iget-object v5, p0, Lcom/anthropic/claude/chat/navigation/b;->JZ:Lk47/df;

    iget-object v8, p0, Lcom/anthropic/claude/chat/navigation/b;->JX:Le58/b6;

    iget-object v6, p0, Lcom/anthropic/claude/chat/navigation/b;->CN:Ld98/mm;

    iget-object v3, p0, Lcom/anthropic/claude/chat/navigation/b;->CM:Ld98/b50;

    sget-object v9, Lp59/b;->CF:Lp59/b;

    const/4 v12, 0x2

    const/4 v13, 0x0

    const/4 p1, 0x1

    if-eqz v4, :cond_1

    if-eq v4, p1, :cond_0

    if-ne v4, v12, :cond_11

    :cond_0
    iget v4, p0, Lcom/anthropic/claude/chat/navigation/b;->CH:I

    goto :goto_1

    :cond_1
    iget-object v0, p0, Lcom/anthropic/claude/chat/navigation/b;->CK:Le58/f;

    instance-of v1, v0, Le58/c;

    if-eqz v1, :cond_2

    check-cast v0, Le58/c;

    goto :goto_0

    :cond_2
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_12

    iget-object v7, v0, Le58/c;->B:Lp69/j;

    iget-boolean v0, p0, Lcom/anthropic/claude/chat/navigation/b;->CL:Z

    if-eqz v0, :cond_3

    iget-boolean v0, v3, Ld98/b50;->D:Z

    if-eqz v0, :cond_3

    sget-object v0, Ld98/pd;->B:Lp51/p;

    iget-object v0, v6, Ld98/mm;->PW:Le92/br;

    invoke-virtual {v0}, Le92/br;->J()Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, Lcom/anthropic/claude/chat/navigation/b;->CP:Le59/h;

    invoke-virtual {v3}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Le59/h;->T(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {v3}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v8, v0}, Le58/b6;->G(Ljava/lang/String;)Z

    return-object v11

    :cond_3
    const/4 v4, 0x0

    if-eqz v5, :cond_4

    iget-boolean v0, v3, Ld98/b50;->D:Z

    if-nez v0, :cond_4

    const/4 v4, 0x1

    :cond_4
    if-eqz v4, :cond_5

    new-instance v0, Le51/d;

    const/16 v1, 0xb

    invoke-direct {v0, v1, v12, v13}, Le51/d;-><init>(BILp58/f;)V

    iput v4, p0, Lcom/anthropic/claude/chat/navigation/b;->CH:I

    iput-byte p1, p0, Lcom/anthropic/claude/chat/navigation/b;->CJ:B

    invoke-static {v10, v0, p0}, Lp93/v;->B7(Lp93/p;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_6

    goto/16 :goto_3

    :cond_5
    iput v4, p0, Lcom/anthropic/claude/chat/navigation/b;->CH:I

    iput-byte v12, p0, Lcom/anthropic/claude/chat/navigation/b;->CJ:B

    invoke-interface {v7, v6, p0}, Lp69/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v9, :cond_10

    :cond_6
    :goto_1
    iget v7, p0, Lcom/anthropic/claude/chat/navigation/b;->K1:I

    if-eqz v5, :cond_7

    iget-object v0, v8, Le58/b6;->P:Lh9/cf;

    invoke-virtual {v0}, Lh9/cf;->N()I

    move-result v0

    const/4 v1, 0x0

    if-ne v7, v0, :cond_8

    const/4 v1, 0x1

    goto :goto_2

    :cond_7
    invoke-virtual {v3}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v8, v0}, Le58/b6;->G(Ljava/lang/String;)Z

    move-result v1

    :cond_8
    :goto_2
    if-eqz v1, :cond_12

    iget-object v0, p0, Lcom/anthropic/claude/chat/navigation/b;->K2:Le58/j;

    invoke-virtual {v0, v7}, Le58/j;->F(I)Le58/g;

    move-result-object v7

    if-eqz v7, :cond_12

    iget-boolean v0, v7, Le58/g;->CH:Z

    if-nez v0, :cond_9

    iget-boolean v0, v7, Le58/g;->CJ:Z

    if-eqz v0, :cond_a

    :cond_9
    const/4 v7, 0x0

    :cond_a
    if-eqz v7, :cond_12

    iput-boolean p1, v7, Le58/g;->CH:Z

    iget-object v0, p0, Lcom/anthropic/claude/chat/navigation/b;->K3:Lg16/b2;

    const-class v1, Le58/b9;

    invoke-virtual {v0, v1, v13}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Le58/b9;

    invoke-virtual {v3}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, v6, v13}, Le58/b9;->B(Ljava/lang/String;Ll55/c;Le58/cv;)V

    const/4 v7, 0x0

    if-nez v4, :cond_b

    iget-object v0, v6, Ld98/mm;->X3:Ld98/bh9;

    invoke-virtual {v0}, Ld98/bh9;->M()Z

    move-result v0

    if-nez v0, :cond_b

    const/4 v7, 0x1

    :cond_b
    if-eqz v5, :cond_c

    iput-boolean p1, v8, Le58/b6;->Q:Z

    :cond_c
    if-eqz v5, :cond_d

    iget-object v0, v6, Ld98/mm;->X3:Ld98/bh9;

    invoke-virtual {v0}, Ld98/bh9;->M()Z

    move-result v0

    if-eqz v0, :cond_d

    iget-object v0, v6, Ld98/mm;->B85:Ld98/cc9;

    if-eqz v0, :cond_d

    iget v1, v5, Lk47/df;->M:I

    iput v1, v0, Ld98/cc9;->C:I

    :cond_d
    iget-object v0, p0, Lcom/anthropic/claude/chat/navigation/b;->K4:Lh9/c6;

    invoke-interface {v0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lp69/k;

    if-eqz v6, :cond_f

    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v7

    iget-object v0, p0, Lcom/anthropic/claude/chat/navigation/b;->K5:Lh9/c6;

    invoke-interface {v0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_e

    new-instance v1, Lcom/anthropic/claude/chat/navigation/ChatOpenedForTyping$BoxHandOff;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    :cond_e
    invoke-interface {v6, v3, v7, v1}, Lp69/k;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_f
    if-eqz v5, :cond_12

    new-instance v0, Le51/d;

    const/16 v1, 0xc

    invoke-direct {v0, v1, v12, v13}, Le51/d;-><init>(BILp58/f;)V

    new-instance v1, Lp93/b5;

    invoke-direct {v1, v10, v0, p1}, Lp93/b5;-><init>(Lp93/p;Lp69/j;B)V

    new-instance v0, Le51/d;

    const/16 v2, 0xd

    invoke-direct {v0, v2, v12, v13}, Le51/d;-><init>(BILp58/f;)V

    iput v4, p0, Lcom/anthropic/claude/chat/navigation/b;->CH:I

    const/4 v2, 0x3

    iput-byte v2, p0, Lcom/anthropic/claude/chat/navigation/b;->CJ:B

    invoke-static {v1, v0, p0}, Lp93/v;->B7(Lp93/p;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_11

    :cond_10
    :goto_3
    return-object v9

    :cond_11
    iget-object p0, p0, Lcom/anthropic/claude/chat/navigation/b;->K6:Lh9/c6;

    invoke-interface {p0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-virtual {v8, v0}, Le58/b6;->H(Lp69/j;)V

    :cond_12
    return-object v11
.end method

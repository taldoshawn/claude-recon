.class public final Lcom/anthropic/claude/conversation/cache/b;
.super Lg51/g;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CJ:Ljava/io/Serializable;

.field public CK:B

.field public final synthetic CL:Lp51/p;


# direct methods
.method public constructor <init>(Lp51/p;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/conversation/cache/b;->CL:Lp51/p;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget-object v3, p0, Lg51/g;->CH:Ljava/lang/Object;

    check-cast v3, Lb76/bq;

    iget-byte v0, p0, Lcom/anthropic/claude/conversation/cache/b;->CK:B

    sget-object v4, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x2

    const/4 v2, 0x0

    const/4 v7, 0x1

    if-eqz v0, :cond_1

    iget-object v3, p0, Lcom/anthropic/claude/conversation/cache/b;->CJ:Ljava/io/Serializable;

    if-eq v0, v7, :cond_0

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    goto :goto_3

    :cond_0
    check-cast v3, Lf81/p;

    :try_start_0
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_1
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    :try_start_1
    const-string v6, "VACUUM"

    new-instance v5, Le99/q;

    const/16 v0, 0x17

    invoke-direct {v5, v0, v1, v2}, Le99/q;-><init>(BILp58/f;)V

    iput-object v2, p0, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v2, p0, Lcom/anthropic/claude/conversation/cache/b;->CJ:Ljava/io/Serializable;

    iput-byte v7, p0, Lcom/anthropic/claude/conversation/cache/b;->CK:B

    invoke-interface {v3, v6, v5, p0}, Lb76/b8;->D(Ljava/lang/String;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object p1

    if-eq p1, v4, :cond_2

    :goto_0
    move-object v3, p1

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_2

    :goto_1
    new-instance v3, Lp51/l;

    invoke-direct {v3, v0}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    :goto_2
    iget-object v0, p0, Lcom/anthropic/claude/conversation/cache/b;->CL:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lb76/bf;

    iput-object v2, p0, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v3, p0, Lcom/anthropic/claude/conversation/cache/b;->CJ:Ljava/io/Serializable;

    iput-byte v1, p0, Lcom/anthropic/claude/conversation/cache/b;->CK:B

    new-instance v0, Lg80/bc_;

    invoke-direct {v0, v2, v1, v2}, Lg80/bc_;-><init>(BILp58/f;)V

    invoke-static {v5, v0, p0}, Lq33/k;->C2(Lb76/bf;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v4, :cond_3

    :cond_2
    return-object v4

    :cond_3
    :goto_3
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    if-eqz v0, :cond_4

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0

    :cond_4
    new-instance v0, Lcom/anthropic/claude/conversation/cache/WriteAheadLogNotEmptied;

    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    throw v0
.end method

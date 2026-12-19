.class public final Lcom/anthropic/claude/logout/b;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public CH:Z

.field public final synthetic CJ:Lcom/anthropic/claude/logout/c;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/logout/c;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/logout/b;->CJ:Lcom/anthropic/claude/logout/c;

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget-boolean v0, p0, Lcom/anthropic/claude/logout/b;->CH:Z

    if-eqz v0, :cond_0

    :try_start_0
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    :cond_0
    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    :try_start_1
    iget-object v0, p0, Lcom/anthropic/claude/logout/b;->CJ:Lcom/anthropic/claude/logout/c;

    iget-object v2, v0, Lcom/anthropic/claude/logout/c;->V:Lh80/cf;

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/anthropic/claude/logout/b;->CH:Z

    check-cast v2, Lh80/b5;

    new-instance v0, Lh80/b4;

    const/4 v1, 0x0

    invoke-direct {v0, v2, p0, v1}, Lh80/b4;-><init>(Lh80/b5;Lg51/f;B)V

    invoke-virtual {v2, v0}, Lh80/b5;->C(Lh80/b4;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_1

    return-object v1

    :cond_1
    :goto_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0

    :goto_1
    iget-object p0, p0, Lg51/f;->CG:Lp58/k;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p0}, Lp90/b9;->X(Lp58/k;)V

    new-instance v1, Lcom/anthropic/claude/logout/RestoreKeyClearFailed;

    invoke-static {v0}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v1
.end method

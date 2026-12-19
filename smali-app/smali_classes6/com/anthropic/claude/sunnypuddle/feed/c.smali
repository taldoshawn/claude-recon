.class public final Lcom/anthropic/claude/sunnypuddle/feed/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public final synthetic CF:Lj81/ll;


# direct methods
.method public constructor <init>(Lj81/ll;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/sunnypuddle/feed/c;->CF:Lj81/ll;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    check-cast p1, Lq14/n;

    check-cast p2, Ljava/util/Map;

    iget-object p0, p0, Lcom/anthropic/claude/sunnypuddle/feed/c;->CF:Lj81/ll;

    iget-object v5, p0, Lj81/ll;->C:Lq14/c;

    const-class v0, Lj81/b9;

    invoke-static {v0}, Lg51/p;->B(Ljava/lang/Class;)Lg51/n;

    move-result-object v0

    const/4 v8, 0x0

    invoke-static {v5, p1, v0, v8}, Lq15/b1;->B0(Lq14/c;Lq14/n;Lq09/c;Lq15/bh;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lj81/b9;

    const-class v0, Lj81/b7;

    invoke-static {v0}, Lg51/p;->B(Ljava/lang/Class;)Lg51/n;

    move-result-object v0

    :try_start_0
    invoke-static {v5, p1, v0, v8}, Lq15/b1;->B0(Lq14/c;Lq14/n;Lq09/c;Lq15/bh;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lj81/b7;

    sget-object v0, Ld08/cw;->CG:Ld08/cw;

    invoke-interface {p2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    instance-of v0, v4, Lq14/b4;

    if-eqz v0, :cond_0

    check-cast v4, Lq14/b4;

    goto :goto_0

    :cond_0
    const/4 v4, 0x0

    :goto_0
    const/4 v3, 0x0

    if-eqz v4, :cond_1

    const-string v0, "alerts"

    invoke-virtual {v4, v0}, Lq14/b4;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lq14/n;

    :cond_1
    instance-of v0, v3, Lq14/b9;

    nop

    if-eqz v0, :cond_2

    check-cast v3, Lq14/b9;

    goto :goto_1

    :cond_2
    const/4 v3, 0x0

    :goto_1
    const/4 v4, 0x0

    if-eqz v3, :cond_3

    invoke-virtual {v3}, Lq14/b9;->B()Ljava/lang/String;

    move-result-object v4

    :cond_3
    const-string v0, "internal"

    invoke-static {v4, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    const-string v0, "rolling_out"

    invoke-static {v4, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    :cond_4
    invoke-static {v7}, Lcom/anthropic/claude/sunnypuddle/feed/b;->G(Lj81/b7;)Lj81/b1;

    move-result-object v3
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    const/4 v3, 0x0

    :goto_2
    if-nez v3, :cond_5

    const-class v0, Lj81/bb;

    invoke-static {v0}, Lg51/p;->B(Ljava/lang/Class;)Lg51/n;

    move-result-object v0

    :try_start_1
    invoke-static {v5, p1, v0, v8}, Lq15/b1;->B0(Lq14/c;Lq14/n;Lq09/c;Lq15/bh;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj81/bb;

    invoke-static {v0}, Lcom/anthropic/claude/sunnypuddle/feed/b;->D(Lj81/bb;)Lj81/b1;

    move-result-object v3
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_3

    :catch_1
    const/4 v3, 0x0

    :goto_3
    if-nez v3, :cond_5

    iget-boolean v0, v6, Lj81/b9;->B:Z

    const/4 v3, 0x0

    if-eqz v0, :cond_5

    new-instance v0, Lcom/anthropic/claude/sunnypuddle/feed/Undrawable;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :cond_5
    iget-object v0, v6, Lj81/b9;->C:Lq14/n;

    const/4 v2, 0x0

    if-eqz v0, :cond_6

    const-class v1, Lj81/v;

    invoke-static {v1}, Lg51/p;->B(Ljava/lang/Class;)Lg51/n;

    move-result-object v1

    :try_start_2
    invoke-static {v5, v0, v1, v8}, Lq15/b1;->B0(Lq14/c;Lq14/n;Lq09/c;Lq15/bh;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj81/v;

    invoke-static {v0}, Lcom/anthropic/claude/sunnypuddle/feed/b;->F(Lj81/v;)Ld08/q;

    move-result-object v2
    :try_end_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_2

    :catch_2
    :cond_6
    new-instance v0, Lj81/b3;

    invoke-direct {v0, v3, v2}, Lj81/b3;-><init>(Lj81/b1;Ld08/q;)V

    return-object v0
.end method

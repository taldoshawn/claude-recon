.class public final Lcom/anthropic/claude/chat/bottomsheet/options/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg82/p;


# instance fields
.field public final synthetic CF:Le04/d;

.field public final synthetic CG:Lh14/h3;

.field public final synthetic CH:Lp69/b;


# direct methods
.method public constructor <init>(Le04/d;Lh14/h3;Lp69/b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/options/c;->CF:Le04/d;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/options/c;->CG:Lh14/h3;

    iput-object p3, p0, Lcom/anthropic/claude/chat/bottomsheet/options/c;->CH:Lp69/b;

    return-void
.end method


# virtual methods
.method public final WP(Lh9/m;I)V
    .locals 7

    check-cast p1, Lh9/bf;

    const v0, -0x4e2ea902

    invoke-virtual {p1, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p1, p0, p2, p2}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p1, v0}, Lg51/d;->J9(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v4, p0, Lcom/anthropic/claude/chat/bottomsheet/options/c;->CF:Le04/d;

    iget-object v0, v4, Le04/d;->K0:Lg66/bg;

    invoke-virtual {v0}, Lg66/bg;->B()Z

    move-result v6

    iget-object v3, p0, Lcom/anthropic/claude/chat/bottomsheet/options/c;->CG:Lh14/h3;

    invoke-virtual {p1, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Le00/g1;

    const/4 v2, 0x4

    invoke-direct {v1, v3, v2}, Le00/g1;-><init>(Lh14/h3;B)V

    invoke-static {p1, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lp69/b;

    invoke-virtual {p1, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/options/c;->CH:Lp69/b;

    invoke-virtual {p1, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    invoke-virtual {p1, v3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v2

    or-int/2addr v0, v2

    new-instance v2, Le04/q;

    invoke-direct {v2, v4, v3, v1}, Le04/q;-><init>(Le04/d;Lh14/h3;Lp69/b;)V

    invoke-static {p1, v0, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    const/4 v1, 0x0

    invoke-static {v5, v0, v6, p1, v1}, Lcom/anthropic/claude/chat/bottomsheet/options/d;->C(Lp69/b;Lp69/b;ZLh9/m;I)V

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_1

    new-instance v1, Le00/fs;

    const/4 v2, 0x6

    invoke-direct {v1, p0, p2, v2}, Le00/fs;-><init>(Ljava/lang/Object;IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_1
    return-void
.end method

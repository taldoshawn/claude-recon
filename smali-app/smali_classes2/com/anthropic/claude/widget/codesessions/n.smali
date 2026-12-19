.class public final Lcom/anthropic/claude/widget/codesessions/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le81/gm;


# instance fields
.field public final B:Lk89/bd;

.field public final C:Lk89/w;

.field public final D:Lk92/v;

.field public final F:Lk89/v;


# direct methods
.method public constructor <init>(Lk89/bd;Lk89/w;Lk92/v;Lk89/v;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/widget/codesessions/n;->B:Lk89/bd;

    iput-object p2, p0, Lcom/anthropic/claude/widget/codesessions/n;->C:Lk89/w;

    iput-object p3, p0, Lcom/anthropic/claude/widget/codesessions/n;->D:Lk92/v;

    iput-object p4, p0, Lcom/anthropic/claude/widget/codesessions/n;->F:Lk89/v;

    return-void
.end method


# virtual methods
.method public final C(Ljava/lang/String;Lp58/f;)Ljava/lang/Object;
    .locals 1

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public final D(Ljava/lang/String;Lp58/f;)Ljava/lang/Object;
    .locals 1

    new-instance v0, Lj83/qb;

    invoke-direct {v0, p0, p2}, Lj83/qb;-><init>(Lcom/anthropic/claude/widget/codesessions/n;Lp58/f;)V

    invoke-virtual {p0, p1, v0}, Lcom/anthropic/claude/widget/codesessions/n;->G(Ljava/lang/String;Lj83/qb;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final G(Ljava/lang/String;Lj83/qb;)Ljava/lang/Object;
    .locals 11

    iget-object v3, p2, Lj83/qb;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p2, Lj83/qb;->CH:B

    iget-object v6, p0, Lcom/anthropic/claude/widget/codesessions/n;->B:Lk89/bd;

    sget-object v7, Lp51/b2;->B:Lp51/b2;

    sget-object v4, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/4 v10, 0x2

    if-eqz v0, :cond_1

    if-eq v0, v1, :cond_0

    if-eq v0, v10, :cond_4

    return-object v7

    :cond_0
    iget-object p1, p2, Lj83/qb;->CK:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_1
    iput-object p1, p2, Lj83/qb;->CK:Ljava/lang/Object;

    iput-byte v1, p2, Lj83/qb;->CH:B

    iget-object v0, v6, Lk88/kk;->J:Lp93/p;

    invoke-static {v0, p2}, Lp93/v;->B6(Lp93/p;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v4, :cond_5

    :goto_0
    check-cast v3, Lcom/anthropic/claude/widget/codesessions/q;

    if-eqz v3, :cond_6

    iget-object v0, v3, Lcom/anthropic/claude/widget/codesessions/q;->D:Ljava/util/List;

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_2
    :goto_1
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    move-object v0, v9

    check-cast v0, Lcom/anthropic/claude/widget/codesessions/q$b;

    invoke-virtual {v0}, Lcom/anthropic/claude/widget/codesessions/q$b;->B39()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lj77/z;->C0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1}, Lj77/z;->C0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v0

    iget-object v1, v3, Lcom/anthropic/claude/widget/codesessions/q;->D:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-eq v0, v1, :cond_6

    iget-object v0, v3, Lcom/anthropic/claude/widget/codesessions/q;->B:Lk92/b6;

    iget-object v1, v3, Lcom/anthropic/claude/widget/codesessions/q;->C:Lp80/n;

    new-instance v8, Lcom/anthropic/claude/widget/codesessions/q;

    invoke-direct {v8, v0, v1, v5}, Lcom/anthropic/claude/widget/codesessions/q;-><init>(Lk92/b6;Lp80/n;Ljava/util/List;)V

    new-instance v0, Lk87/cg;

    const/16 v1, 0x8

    invoke-direct {v0, p0, v3, v1}, Lk87/cg;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object v2, p2, Lj83/qb;->CK:Ljava/lang/Object;

    iput-byte v10, p2, Lj83/qb;->CH:B

    new-instance v1, Lk88/kj;

    const/4 v3, 0x5

    invoke-direct {v1, v6, p2, v3}, Lk88/kj;-><init>(Lk88/kk;Lp58/f;B)V

    invoke-virtual {v6, v8, v0, v1}, Lk88/kk;->N(Ljava/lang/Object;Lp69/b;Lk88/kj;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v4, :cond_5

    :cond_4
    iput-object v2, p2, Lj83/qb;->CK:Ljava/lang/Object;

    const/4 v0, 0x3

    iput-byte v0, p2, Lj83/qb;->CH:B

    iget-object v0, p0, Lcom/anthropic/claude/widget/codesessions/n;->C:Lk89/w;

    check-cast v0, Lk89/bk;

    invoke-virtual {v0, p2}, Lk89/bk;->D(Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_6

    :cond_5
    return-object v4

    :cond_6
    return-object v7
.end method

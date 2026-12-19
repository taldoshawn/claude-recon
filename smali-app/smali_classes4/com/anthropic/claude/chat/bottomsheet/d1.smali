.class public final Lcom/anthropic/claude/chat/bottomsheet/d1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/l;


# instance fields
.field public final synthetic CF:Lp70/b7;

.field public final synthetic CG:Ld98/mm;

.field public final synthetic CH:Lcom/anthropic/claude/chat/bottomsheet/fc;


# direct methods
.method public constructor <init>(Lp70/b7;Ld98/mm;Lcom/anthropic/claude/chat/bottomsheet/fc;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/d1;->CF:Lp70/b7;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/d1;->CG:Ld98/mm;

    iput-object p3, p0, Lcom/anthropic/claude/chat/bottomsheet/d1;->CH:Lcom/anthropic/claude/chat/bottomsheet/fc;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    check-cast p1, Lk32/fm;

    iget-object v2, p1, Lk32/fm;->B:Ljava/lang/String;

    check-cast p2, Lj6/w;

    check-cast p3, Lh9/m;

    check-cast p4, Ljava/lang/Number;

    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    move-result v0

    invoke-static {p3, v2, v0, v0}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v1

    invoke-static {p3, p2, v0, v1}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v7

    invoke-static {p3, v7}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    move-result v0

    sget-object v6, Lp51/b2;->B:Lp51/b2;

    if-eqz v0, :cond_4

    invoke-static {p3}, Lk26/h;->BJ(Lh9/m;)Lk61/h;

    move-result-object v3

    check-cast p3, Lh9/bf;

    invoke-virtual {p3}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    sget-object v8, Lh9/l;->B:Lh9/bs;

    if-ne v4, v8, :cond_0

    invoke-static {p3}, Ld54/ss;->R(Lh9/bf;)Lk61/cp;

    move-result-object v4

    :cond_0
    check-cast v4, Lk61/cp;

    new-instance v0, Ld98/b26;

    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/d1;->CF:Lp70/b7;

    const/16 v5, 0x8

    invoke-direct/range {v0 .. v5}, Ld98/b26;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {p3, v6, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    const/4 v0, 0x4

    invoke-static {v7, v0}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {p3}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_1

    if-ne v3, v8, :cond_2

    :cond_1
    new-instance v0, Le0/cv;

    iget-object v3, p0, Lcom/anthropic/claude/chat/bottomsheet/d1;->CH:Lcom/anthropic/claude/chat/bottomsheet/fc;

    const/16 v5, 0xc

    invoke-direct {v0, v3, v1, v2, v5}, Le0/cv;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    new-instance v1, Le00/g6;

    const/4 v8, 0x1

    invoke-direct {v1, v0, v8}, Le00/g6;-><init>(Ljava/lang/Object;B)V

    new-instance v3, Ld98/dq8;

    invoke-direct {v3, v0, v5}, Ld98/dq8;-><init>(Ljava/lang/Object;B)V

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/d1;->CG:Ld98/mm;

    invoke-virtual {p0, v1, v3, v8}, Ld98/mm;->B47(Lp69/b;Lp69/g;Z)Li9/d;

    move-result-object v3

    invoke-virtual {p3, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2
    check-cast v3, Lp69/l;

    const/4 v5, 0x0

    if-nez v3, :cond_3

    const v0, -0x23561b17

    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p3, v5}, Lh9/bf;->Z(Z)V

    return-object v6

    :cond_3
    const v0, -0x2a6e21e8

    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    new-instance v0, Lk32/fm;

    invoke-direct {v0, v2}, Lk32/fm;-><init>(Ljava/lang/String;)V

    invoke-static {p2, v4}, Lk61/cn;->B(Lj6/w;Lk61/cp;)Lj6/w;

    move-result-object v1

    and-int/lit8 v2, v7, 0xe

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v3, v0, v1, p3, v2}, Lp69/l;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p3, v5}, Lh9/bf;->Z(Z)V

    return-object v6

    :cond_4
    check-cast p3, Lh9/bf;

    invoke-virtual {p3}, Lh9/bf;->C4()V

    return-object v6
.end method

.class public final Lcom/anthropic/claude/chat/bottomsheet/f8;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public final synthetic CH:Ld98/mm;

.field public final synthetic CJ:Ljava/util/List;


# direct methods
.method public constructor <init>(Ld98/mm;Ljava/util/List;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/f8;->CH:Ld98/mm;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/f8;->CJ:Ljava/util/List;

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/f8;->CH:Ld98/mm;

    iget-object v0, v0, Ld98/mm;->BB3:Le92/jx;

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/f8;->CJ:Ljava/util/List;

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v1

    iget-object v0, v0, Le92/jx;->C:Lc68/b1;

    new-instance v2, Lc70/sb;

    const/4 v3, 0x3

    invoke-direct {v2, v1, v3}, Lc70/sb;-><init>(IB)V

    invoke-static {v0, v2}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

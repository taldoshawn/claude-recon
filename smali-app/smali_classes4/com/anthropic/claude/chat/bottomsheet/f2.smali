.class public final Lcom/anthropic/claude/chat/bottomsheet/f2;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public final synthetic CH:Ld98/mm;

.field public final synthetic CJ:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCombinedSources;


# direct methods
.method public constructor <init>(Ld98/mm;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCombinedSources;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/f2;->CH:Ld98/mm;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/f2;->CJ:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCombinedSources;

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/f2;->CH:Ld98/mm;

    iget-object v0, v0, Ld98/mm;->BB3:Le92/jx;

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/f2;->CJ:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCombinedSources;

    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCombinedSources;->B:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    iget-object v2, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ViewCombinedSources;->C:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    iget-object v0, v0, Le92/jx;->C:Lc68/b1;

    new-instance v3, Lc70/bx;

    const/16 v4, 0x1b

    invoke-direct {v3, v1, v2, v4}, Lc70/bx;-><init>(IIB)V

    invoke-static {v0, v3}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

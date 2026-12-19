.class public final Lcom/anthropic/claude/chat/bottomsheet/options/b;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public final synthetic CH:Le04/d;

.field public final synthetic CJ:Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination;

.field public final synthetic CK:Lp69/b;


# direct methods
.method public constructor <init>(Le04/d;Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination;Lp69/b;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/options/b;->CH:Le04/d;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/options/b;->CJ:Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination;

    iput-object p3, p0, Lcom/anthropic/claude/chat/bottomsheet/options/b;->CK:Lp69/b;

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/options/b;->CJ:Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination;

    check-cast v0, Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination$SkillDetail;

    iget-object v3, v0, Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination$SkillDetail;->B:Ljava/lang/String;

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/options/b;->CK:Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/options/b;->CH:Le04/d;

    iget-object v1, p0, Le04/d;->CK:Lc68/b1;

    new-instance v2, Lc70/g4;

    invoke-direct {v2, v3, v0}, Lc70/g4;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    invoke-static {v1, v2}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

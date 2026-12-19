.class public final Lcom/anthropic/claude/chat/bottomsheet/fg;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public final synthetic CH:Z

.field public final synthetic CJ:Ll08/j;

.field public final synthetic CK:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewSentAttachment;

.field public final synthetic CL:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;


# direct methods
.method public constructor <init>(ZLl08/j;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewSentAttachment;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;)V
    .locals 2

    iput-boolean p1, p0, Lcom/anthropic/claude/chat/bottomsheet/fg;->CH:Z

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/fg;->CJ:Ll08/j;

    iput-object p3, p0, Lcom/anthropic/claude/chat/bottomsheet/fg;->CK:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewSentAttachment;

    iput-object p4, p0, Lcom/anthropic/claude/chat/bottomsheet/fg;->CL:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/chat/bottomsheet/fg;->CH:Z

    if-nez v0, :cond_0

    iget-object v3, p0, Lcom/anthropic/claude/chat/bottomsheet/fg;->CJ:Ll08/j;

    invoke-static {v3}, Ll01/b;->K(Ll08/j;)Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/fg;->CK:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewSentAttachment;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Lk84/b5;

    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/fg;->CL:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;

    check-cast v1, Lg51/c;

    const/16 v2, 0x17

    invoke-direct {v0, v1, v2}, Lk84/b5;-><init>(Ljava/lang/Object;B)V

    new-instance v1, Le00/h1;

    const/16 v2, 0x16

    invoke-direct {v1, v2}, Le00/h1;-><init>(B)V

    invoke-virtual {v3, v1, v0}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    :cond_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

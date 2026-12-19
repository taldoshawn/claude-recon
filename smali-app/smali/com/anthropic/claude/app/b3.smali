.class public final Lcom/anthropic/claude/app/b3;
.super Lg51/l;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public CF:Z

.field public final synthetic CG:Lp69/j;

.field public final synthetic CH:Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;


# direct methods
.method public constructor <init>(Lp69/j;Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;Lp58/f;)V
    .locals 1

    iput-object p1, p0, Lcom/anthropic/claude/app/b3;->CG:Lp69/j;

    iput-object p2, p0, Lcom/anthropic/claude/app/b3;->CH:Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;

    const/4 v0, 0x1

    invoke-direct {p0, v0, p3}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final create(Lp58/f;)Lp58/f;
    .locals 2

    new-instance v0, Lcom/anthropic/claude/app/b3;

    iget-object v1, p0, Lcom/anthropic/claude/app/b3;->CG:Lp69/j;

    iget-object p0, p0, Lcom/anthropic/claude/app/b3;->CH:Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;

    invoke-direct {v0, v1, p0, p1}, Lcom/anthropic/claude/app/b3;-><init>(Lp69/j;Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;Lp58/f;)V

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/app/b3;->CF:Z

    if-eqz v0, :cond_0

    return-object p1

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/app/b3;->CH:Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;

    iget-object v0, v0, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;->G:Ljava/util/List;

    const/4 v1, 0x1

    iput-boolean v1, p0, Lcom/anthropic/claude/app/b3;->CF:Z

    iget-object v1, p0, Lcom/anthropic/claude/app/b3;->CG:Lp69/j;

    invoke-interface {v1, v0, p0}, Lp69/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_1

    return-object v1

    :cond_1
    return-object v0
.end method

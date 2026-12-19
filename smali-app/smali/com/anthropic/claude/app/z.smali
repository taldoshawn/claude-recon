.class public final Lcom/anthropic/claude/app/z;
.super Lg51/g;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public final synthetic CJ:Lh9/c6;


# direct methods
.method public constructor <init>(Lh9/c6;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/app/z;->CJ:Lh9/c6;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    iget-object v3, p0, Lg51/g;->CH:Ljava/lang/Object;

    check-cast v3, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object p0, p0, Lcom/anthropic/claude/app/z;->CJ:Lh9/c6;

    invoke-interface {p0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lp69/g;

    sget-object v0, Lg59/bd;->K:Lg59/bd;

    iget-boolean v0, v0, Lg59/bd;->G:Z

    if-nez v0, :cond_0

    invoke-static {}, Lk56/q;->B9()Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    iget-object v0, v3, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;->F:Ljava/lang/String;

    iget-object v1, v3, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;->B:Ljava/lang/String;

    iget-object v2, v3, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;->G:Ljava/util/List;

    const/4 v3, 0x0

    invoke-static {v0, v1, v3, v3, v2}, Lcom/anthropic/claude/app/q;->C(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;

    move-result-object v3

    :cond_1
    invoke-interface {v4, v3}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

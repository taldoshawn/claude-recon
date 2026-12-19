.class public final Lcom/anthropic/claude/app/b1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp93/q;


# instance fields
.field public final synthetic CF:Lh9/c6;

.field public final synthetic CG:Lj29/c;

.field public final synthetic CH:Lh9/c6;

.field public final synthetic CJ:Lp69/j;

.field public final synthetic CK:Lh9/c6;


# direct methods
.method public constructor <init>(Lh9/c6;Lj29/c;Lh9/c6;Lp69/j;Lh9/c6;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/b1;->CF:Lh9/c6;

    iput-object p2, p0, Lcom/anthropic/claude/app/b1;->CG:Lj29/c;

    iput-object p3, p0, Lcom/anthropic/claude/app/b1;->CH:Lh9/c6;

    iput-object p4, p0, Lcom/anthropic/claude/app/b1;->CJ:Lp69/j;

    iput-object p5, p0, Lcom/anthropic/claude/app/b1;->CK:Lh9/c6;

    return-void
.end method


# virtual methods
.method public final B(Ljava/lang/String;Lc69/h;)Ljava/lang/Object;
    .locals 9

    iget-object v3, p2, Lc69/h;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v6, p2, Lc69/h;->CH:B

    iget-object v7, p0, Lcom/anthropic/claude/app/b1;->CG:Lj29/c;

    iget-object v8, p0, Lcom/anthropic/claude/app/b1;->CF:Lh9/c6;

    sget-object v4, Lp51/b2;->B:Lp51/b2;

    sget-object v5, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x1

    if-eqz v6, :cond_0

    iget-object p1, p2, Lc69/h;->CJ:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    if-eq v6, v1, :cond_1

    return-object v4

    :cond_0
    invoke-interface {v8}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_5

    iput-object p1, p2, Lc69/h;->CJ:Ljava/lang/Object;

    iput-byte v1, p2, Lc69/h;->CH:B

    new-instance v0, Lc67/bg;

    invoke-direct {v0, p2, v1}, Lc67/bg;-><init>(Lp58/f;B)V

    iget-object v1, p0, Lcom/anthropic/claude/app/b1;->CH:Lh9/c6;

    iget-object v2, p0, Lcom/anthropic/claude/app/b1;->CJ:Lp69/j;

    invoke-static {v7, v1, v2, v0}, Lcom/anthropic/claude/app/b4;->C(Lj29/c;Lh9/c6;Lp69/j;Lc67/bg;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v5, :cond_4

    :cond_1
    check-cast v3, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;

    const/16 v0, 0x7f

    const/4 v1, 0x0

    invoke-static {v3, v1, v1, p1, v0}, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;->B38(Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;Ljava/lang/String;ZLjava/lang/String;I)Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;

    move-result-object v3

    invoke-interface {v8}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_6

    iput-object v1, p2, Lc69/h;->CJ:Ljava/lang/Object;

    const/4 v0, 0x2

    iput-byte v0, p2, Lc69/h;->CH:B

    iget-object v0, v3, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;->B:Ljava/lang/String;

    if-eqz v0, :cond_2

    invoke-virtual {v7, v0, p2}, Lj29/c;->B(Ljava/lang/String;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v5, :cond_3

    :cond_2
    move-object v0, v4

    :cond_3
    if-ne v0, v5, :cond_5

    :cond_4
    return-object v5

    :cond_5
    return-object v4

    :cond_6
    iget-object p0, p0, Lcom/anthropic/claude/app/b1;->CK:Lh9/c6;

    invoke-interface {p0}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-interface {v0, v3}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v4
.end method

.method public final emit(Ljava/lang/Object;Lp58/f;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Lk32/f;

    iget-object v0, p1, Lk32/f;->B:Ljava/lang/String;

    new-instance v1, Lc69/h;

    const/4 v2, 0x1

    invoke-direct {v1, p0, p2, v2}, Lc69/h;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v0, v1}, Lcom/anthropic/claude/app/b1;->B(Ljava/lang/String;Lc69/h;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

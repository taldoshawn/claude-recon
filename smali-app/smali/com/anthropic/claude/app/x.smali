.class public final Lcom/anthropic/claude/app/x;
.super Lg51/g;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CJ:Z

.field public final synthetic CK:Lj29/c;

.field public final synthetic CL:Lh9/c6;

.field public final synthetic CM:Lp69/j;


# direct methods
.method public constructor <init>(Lj29/c;Lh9/c6;Lp69/j;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/app/x;->CK:Lj29/c;

    iput-object p2, p0, Lcom/anthropic/claude/app/x;->CL:Lh9/c6;

    iput-object p3, p0, Lcom/anthropic/claude/app/x;->CM:Lp69/j;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    iget-object v3, p0, Lg51/g;->CH:Ljava/lang/Object;

    check-cast v3, Lj29/b5;

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/app/x;->CJ:Z

    if-nez v0, :cond_0

    iput-object v3, p0, Lg51/g;->CH:Ljava/lang/Object;

    const/4 v1, 0x1

    iput-boolean v1, p0, Lcom/anthropic/claude/app/x;->CJ:Z

    new-instance v0, Lc67/bg;

    invoke-direct {v0, p0, v1}, Lc67/bg;-><init>(Lp58/f;B)V

    iget-object v1, p0, Lcom/anthropic/claude/app/x;->CK:Lj29/c;

    iget-object v2, p0, Lcom/anthropic/claude/app/x;->CL:Lh9/c6;

    iget-object p0, p0, Lcom/anthropic/claude/app/x;->CM:Lp69/j;

    invoke-static {v1, v2, p0, v0}, Lcom/anthropic/claude/app/b4;->C(Lj29/c;Lh9/c6;Lp69/j;Lc67/bg;)Ljava/lang/Object;

    move-result-object p1

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne p1, v0, :cond_0

    return-object v0

    :cond_0
    check-cast p1, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;

    sget-object v0, Lj29/b5;->CG:Lj29/b5;

    const/4 v1, 0x0

    if-ne v3, v0, :cond_1

    const/4 v1, 0x1

    :cond_1
    const/4 v0, 0x0

    const/16 v2, 0xdf

    invoke-static {p1, v0, v1, v0, v2}, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;->B38(Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;Ljava/lang/String;ZLjava/lang/String;I)Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;

    move-result-object v0

    return-object v0
.end method

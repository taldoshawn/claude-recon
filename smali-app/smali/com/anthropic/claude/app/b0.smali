.class public final Lcom/anthropic/claude/app/b0;
.super Lg51/l;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CF:Z

.field public synthetic CG:Ljava/lang/Object;

.field public final synthetic CH:Lj29/c;


# direct methods
.method public constructor <init>(Lj29/c;Lp58/f;)V
    .locals 1

    iput-object p1, p0, Lcom/anthropic/claude/app/b0;->CH:Lj29/c;

    const/4 v0, 0x2

    invoke-direct {p0, v0, p2}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lp58/f;)Lp58/f;
    .locals 1

    new-instance v0, Lcom/anthropic/claude/app/b0;

    iget-object p0, p0, Lcom/anthropic/claude/app/b0;->CH:Lj29/c;

    invoke-direct {v0, p0, p2}, Lcom/anthropic/claude/app/b0;-><init>(Lj29/c;Lp58/f;)V

    iput-object p1, v0, Lcom/anthropic/claude/app/b0;->CG:Ljava/lang/Object;

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    iget-object v2, p0, Lcom/anthropic/claude/app/b0;->CG:Ljava/lang/Object;

    check-cast v2, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/app/b0;->CF:Z

    sget-object v3, Lp51/b2;->B:Lp51/b2;

    if-nez v0, :cond_2

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/anthropic/claude/app/b0;->CG:Ljava/lang/Object;

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/anthropic/claude/app/b0;->CF:Z

    iget-object v0, v2, Lcom/anthropic/claude/app/ClaudeAppOverlay$FeedbackSheet;->B:Ljava/lang/String;

    sget-object v2, Lp59/b;->CF:Lp59/b;

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/anthropic/claude/app/b0;->CH:Lj29/c;

    invoke-virtual {v1, v0, p0}, Lj29/c;->B(Ljava/lang/String;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v2, :cond_1

    :cond_0
    move-object v0, v3

    :cond_1
    if-ne v0, v2, :cond_2

    return-object v2

    :cond_2
    return-object v3
.end method

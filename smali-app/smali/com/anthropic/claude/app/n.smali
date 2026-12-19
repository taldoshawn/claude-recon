.class public final Lcom/anthropic/claude/app/n;
.super Lg51/g;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CJ:Z

.field public final synthetic CK:Lp69/j;


# direct methods
.method public constructor <init>(Lp69/j;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/app/n;->CK:Lp69/j;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    iget-object v3, p0, Lg51/g;->CH:Ljava/lang/Object;

    check-cast v3, Ld00/d1;

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/app/n;->CJ:Z

    if-eqz v0, :cond_0

    return-object p1

    :cond_0
    new-instance v4, Lcom/anthropic/claude/app/ClaudeAppOverlay$AuthenticatedWeb;

    iget-object v0, v3, Ld00/d1;->B:Ljava/lang/String;

    iget-object v1, v3, Ld00/d1;->C:Ljava/lang/String;

    iget-object v2, v3, Ld00/d1;->D:Ljava/lang/String;

    iget-boolean v3, v3, Ld00/d1;->JX:Z

    invoke-direct {v4, v0, v1, v2, v3}, Lcom/anthropic/claude/app/ClaudeAppOverlay$AuthenticatedWeb;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    const/4 v0, 0x0

    iput-object v0, p0, Lg51/g;->CH:Ljava/lang/Object;

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/anthropic/claude/app/n;->CJ:Z

    iget-object v0, p0, Lcom/anthropic/claude/app/n;->CK:Lp69/j;

    invoke-interface {v0, v4, p0}, Lp69/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_1

    return-object v1

    :cond_1
    return-object v0
.end method

.class public final Lcom/anthropic/claude/app/onboarding/k;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CH:Z

.field public final synthetic CJ:Lcom/anthropic/claude/app/onboarding/f;

.field public final synthetic CK:Ll08/j;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/app/onboarding/f;Ll08/j;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/app/onboarding/k;->CJ:Lcom/anthropic/claude/app/onboarding/f;

    iput-object p2, p0, Lcom/anthropic/claude/app/onboarding/k;->CK:Ll08/j;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/app/onboarding/k;->CH:Z

    sget-object v3, Lp51/b2;->B:Lp51/b2;

    if-nez v0, :cond_1

    new-instance v0, Ld50/bq;

    iget-object v1, p0, Lcom/anthropic/claude/app/onboarding/k;->CJ:Lcom/anthropic/claude/app/onboarding/f;

    iget-object v2, p0, Lcom/anthropic/claude/app/onboarding/k;->CK:Ll08/j;

    const/4 v4, 0x7

    invoke-direct {v0, v1, v2, v4}, Ld50/bq;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v0}, Lh9/j;->BX(Lp69/b;)Lp93/cg;

    move-result-object v0

    new-instance v2, Ld40/r;

    const/4 v4, 0x1

    invoke-direct {v2, v1, v4}, Ld40/r;-><init>(Ljava/lang/Object;B)V

    iput-boolean v4, p0, Lcom/anthropic/claude/app/onboarding/k;->CH:Z

    new-instance v1, Lj25/bg;

    const/16 v4, 0x15

    invoke-direct {v1, v2, v4}, Lj25/bg;-><init>(Lp93/q;B)V

    invoke-virtual {v0, v1, p0}, Lp93/cg;->B(Lp93/q;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-eq v0, v1, :cond_0

    move-object v0, v3

    :cond_0
    if-ne v0, v1, :cond_1

    return-object v1

    :cond_1
    return-object v3
.end method

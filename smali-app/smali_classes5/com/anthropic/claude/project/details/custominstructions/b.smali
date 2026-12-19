.class public final Lcom/anthropic/claude/project/details/custominstructions/b;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CH:Z

.field public final synthetic CJ:Lcom/anthropic/claude/project/details/custominstructions/g;

.field public final synthetic CK:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/project/details/custominstructions/g;Ljava/lang/String;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/project/details/custominstructions/b;->CJ:Lcom/anthropic/claude/project/details/custominstructions/g;

    iput-object p2, p0, Lcom/anthropic/claude/project/details/custominstructions/b;->CK:Ljava/lang/String;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/project/details/custominstructions/b;->CH:Z

    if-nez v0, :cond_1

    iget-object v0, p0, Lcom/anthropic/claude/project/details/custominstructions/b;->CK:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/anthropic/claude/project/details/custominstructions/b;->CH:Z

    new-instance v0, Ld37/hj;

    iget-object v2, p0, Lcom/anthropic/claude/project/details/custominstructions/b;->CJ:Lcom/anthropic/claude/project/details/custominstructions/g;

    const/16 v3, 0xe

    invoke-direct {v0, v2, p0, v3}, Ld37/hj;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v2, v1, v0}, Lcom/anthropic/claude/project/details/custominstructions/g;->P1(ZLd37/hj;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_1

    return-object v1

    :cond_1
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

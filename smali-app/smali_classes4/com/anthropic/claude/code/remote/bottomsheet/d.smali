.class public final Lcom/anthropic/claude/code/remote/bottomsheet/d;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CH:Z

.field public final synthetic CJ:Lh14/h3;

.field public final synthetic CK:Lf16/p6;

.field public final synthetic CL:Li63/b;


# direct methods
.method public constructor <init>(Lh14/h3;Lf16/p6;Li63/b;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/bottomsheet/d;->CJ:Lh14/h3;

    iput-object p2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/d;->CK:Lf16/p6;

    iput-object p3, p0, Lcom/anthropic/claude/code/remote/bottomsheet/d;->CL:Li63/b;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/d;->CH:Z

    if-nez v0, :cond_0

    new-instance v0, Lf16/df4;

    iget-object v3, p0, Lcom/anthropic/claude/code/remote/bottomsheet/d;->CJ:Lh14/h3;

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/bottomsheet/d;->CK:Lf16/p6;

    iget-object v2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/d;->CL:Li63/b;

    const/16 v4, 0xe

    invoke-direct {v0, v3, v1, v2, v4}, Lf16/df4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v0}, Lh9/j;->BX(Lp69/b;)Lp93/cg;

    move-result-object v0

    new-instance v1, Ld37/ff;

    const/16 v2, 0x14

    invoke-direct {v1, v0, v2}, Ld37/ff;-><init>(Lp93/cg;B)V

    new-instance v0, Lf16/bh5;

    const/4 v2, 0x5

    invoke-direct {v0, v3, v2}, Lf16/bh5;-><init>(Ljava/lang/Object;B)V

    const/4 v2, 0x1

    iput-boolean v2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/d;->CH:Z

    invoke-virtual {v1, v0, p0}, Ld37/ff;->B(Lp93/q;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_0

    return-object v1

    :cond_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.class public final Lcom/anthropic/claude/code/remote/bottomsheet/b0;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CH:Z

.field public final synthetic CJ:Lf33/cs8;

.field public final synthetic CK:Lf16/p6;


# direct methods
.method public constructor <init>(Lf33/cs8;Lf16/p6;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/bottomsheet/b0;->CJ:Lf33/cs8;

    iput-object p2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/b0;->CK:Lf16/p6;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/b0;->CH:Z

    if-nez v0, :cond_0

    new-instance v0, Lf16/tx;

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/bottomsheet/b0;->CK:Lf16/p6;

    const/16 v2, 0x1a

    invoke-direct {v0, v1, v2}, Lf16/tx;-><init>(Lf16/p6;B)V

    invoke-static {v0}, Lh9/j;->BX(Lp69/b;)Lp93/cg;

    move-result-object v0

    new-instance v1, Le99/q;

    const/4 v2, 0x5

    const/4 v3, 0x2

    const/4 v4, 0x0

    invoke-direct {v1, v2, v3, v4}, Le99/q;-><init>(BILp58/f;)V

    new-instance v2, Lp93/b5;

    const/4 v5, 0x1

    invoke-direct {v2, v0, v1, v5}, Lp93/b5;-><init>(Lp93/p;Lp69/j;B)V

    new-instance v0, Le99/q;

    const/4 v1, 0x6

    invoke-direct {v0, v1, v3, v4}, Le99/q;-><init>(BILp58/f;)V

    iput-boolean v5, p0, Lcom/anthropic/claude/code/remote/bottomsheet/b0;->CH:Z

    invoke-static {v2, v0, p0}, Lp93/v;->B7(Lp93/p;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_0

    return-object v1

    :cond_0
    sget-object v0, Lp52/b9;->CF:Lp52/b9;

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/b0;->CJ:Lf33/cs8;

    iget-object v1, p0, Lf33/cs8;->B:Lh9/cj;

    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

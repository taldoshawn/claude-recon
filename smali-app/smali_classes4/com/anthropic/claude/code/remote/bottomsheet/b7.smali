.class public final Lcom/anthropic/claude/code/remote/bottomsheet/b7;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CH:Z

.field public final synthetic CJ:Lf33/ct2;

.field public final synthetic CK:Ljava/util/List;


# direct methods
.method public constructor <init>(Lf33/ct2;Ljava/util/List;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/bottomsheet/b7;->CJ:Lf33/ct2;

    iput-object p2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/b7;->CK:Ljava/util/List;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/b7;->CH:Z

    if-nez v0, :cond_0

    iget-object v2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/b7;->CJ:Lf33/ct2;

    iget-object v0, v2, Lf33/ct2;->G:Lj4/b1;

    iget-object v3, p0, Lcom/anthropic/claude/code/remote/bottomsheet/b7;->CK:Ljava/util/List;

    invoke-virtual {v0, v3}, Lj4/b1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf33/ct5;

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/b7;->CH:Z

    new-instance v0, Lf33/cb2;

    const/4 v1, 0x2

    invoke-direct {v0, v2, p0, v1}, Lf33/cb2;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v2, v3, v0}, Lf33/ct2;->B(Ljava/util/List;Lf33/cb2;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_0

    return-object v1

    :cond_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

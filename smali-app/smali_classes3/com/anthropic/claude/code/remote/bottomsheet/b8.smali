.class public final Lcom/anthropic/claude/code/remote/bottomsheet/b8;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CH:Z

.field public final synthetic CJ:Lg67/bv;

.field public final synthetic CK:Lf33/ct2;

.field public final synthetic CL:Ljava/util/List;

.field public final synthetic CM:Lg36/h;


# direct methods
.method public constructor <init>(Lg67/bv;Lf33/ct2;Ljava/util/List;Lg36/h;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/bottomsheet/b8;->CJ:Lg67/bv;

    iput-object p2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/b8;->CK:Lf33/ct2;

    iput-object p3, p0, Lcom/anthropic/claude/code/remote/bottomsheet/b8;->CL:Ljava/util/List;

    iput-object p4, p0, Lcom/anthropic/claude/code/remote/bottomsheet/b8;->CM:Lg36/h;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/b8;->CH:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/b8;->CJ:Lg67/bv;

    iget-object v4, v0, Lg67/bv;->J:Lp93/cd;

    new-instance v3, Lf15/ns;

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/b8;->CM:Lg36/h;

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/bottomsheet/b8;->CK:Lf33/ct2;

    iget-object v2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/b8;->CL:Ljava/util/List;

    const/16 v5, 0xa

    invoke-direct {v3, v1, v2, v0, v5}, Lf15/ns;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/b8;->CH:Z

    iget-object v0, v4, Lp93/cd;->CF:Lp93/ch;

    invoke-interface {v0, v3, p0}, Lp93/p;->B(Lp93/q;Lp58/f;)Ljava/lang/Object;

    move-result-object p0

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne p0, v0, :cond_0

    return-object v0

    :cond_0
    invoke-static {}, Lo80/k;->N()V

    const/4 v0, 0x0

    return-object v0
.end method

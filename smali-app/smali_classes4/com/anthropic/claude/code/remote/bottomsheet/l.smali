.class public final Lcom/anthropic/claude/code/remote/bottomsheet/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg82/p;


# instance fields
.field public final synthetic CF:Lj10/b;

.field public final synthetic CG:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lj10/b;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/bottomsheet/l;->CF:Lj10/b;

    iput-object p2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/l;->CG:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final WP(Lh9/m;I)V
    .locals 3

    check-cast p1, Lh9/bf;

    const v0, -0x41b3afdb

    invoke-virtual {p1, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p1, p0, p2, p2}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p1, v0}, Lg51/d;->J9(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/l;->CF:Lj10/b;

    invoke-virtual {v0}, Lj10/b;->getFileName()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/bottomsheet/l;->CG:Ljava/lang/String;

    const/4 v2, 0x0

    invoke-static {v2, v0, v1, p1, v2}, Lf36/rh;->J(Lj6/w;Ljava/lang/String;Ljava/lang/String;Lh9/m;I)V

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_1

    new-instance v1, Le90/br;

    const/16 v2, 0x1d

    invoke-direct {v1, p0, p2, v2}, Le90/br;-><init>(Ljava/lang/Object;IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_1
    return-void
.end method

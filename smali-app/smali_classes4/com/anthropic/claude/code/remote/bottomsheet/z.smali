.class public final Lcom/anthropic/claude/code/remote/bottomsheet/z;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public final synthetic CH:Lf33/cs8;


# direct methods
.method public constructor <init>(Lf33/cs8;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/bottomsheet/z;->CH:Lf33/cs8;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    sget-object v0, Lp52/b9;->CF:Lp52/b9;

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/z;->CH:Lf33/cs8;

    iget-object v1, p0, Lf33/cs8;->B:Lh9/cj;

    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.class public final Lcom/anthropic/claude/chat/bottomsheet/bv;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public final synthetic CH:Ld98/bh9;

.field public final synthetic CJ:Lf04/fk;


# direct methods
.method public constructor <init>(Ld98/bh9;Lf04/fk;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/bv;->CH:Ld98/bh9;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/bv;->CJ:Lf04/fk;

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/bv;->CJ:Lf04/fk;

    iget-object v0, v0, Lf04/fk;->B:Lp82/c;

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/bv;->CH:Ld98/bh9;

    iget-object v3, p0, Ld98/bh9;->CV:Lf04/fw;

    invoke-virtual {v3}, Lf04/fw;->F()Lf04/fk;

    move-result-object v2

    if-eqz v2, :cond_2

    iget-object v1, v2, Lf04/fk;->B:Lp82/c;

    invoke-static {v1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, v2, Lf04/fk;->J:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    const/4 v2, 0x0

    :cond_1
    if-eqz v2, :cond_2

    iget-object v0, v2, Lf04/fk;->J:Lh9/cj;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    const/4 v0, 0x2

    invoke-virtual {v3, v2, v0}, Lf04/fw;->B(Lf04/fk;I)V

    :cond_2
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.class public final Lcom/anthropic/claude/chat/bottomsheet/dt;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public final synthetic CH:Ld98/mm;

.field public final synthetic CJ:Ll08/j;


# direct methods
.method public constructor <init>(Ld98/mm;Ll08/j;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/dt;->CH:Ld98/mm;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/dt;->CJ:Ll08/j;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/dt;->CH:Ld98/mm;

    invoke-virtual {v0}, Ld98/mm;->R7()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/dt;->CJ:Ll08/j;

    invoke-static {p0}, Lcom/anthropic/claude/chat/bottomsheet/bp;->C(Ll08/j;)V

    :cond_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

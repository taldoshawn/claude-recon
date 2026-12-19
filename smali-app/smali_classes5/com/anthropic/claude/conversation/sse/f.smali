.class public final Lcom/anthropic/claude/conversation/sse/f;
.super Lg51/l;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CF:Z

.field public final synthetic CG:Lf94/bc_;

.field public final synthetic CH:Lf60/hf;


# direct methods
.method public constructor <init>(Lf94/bc_;Lf60/hf;Lp58/f;)V
    .locals 1

    iput-object p1, p0, Lcom/anthropic/claude/conversation/sse/f;->CG:Lf94/bc_;

    iput-object p2, p0, Lcom/anthropic/claude/conversation/sse/f;->CH:Lf60/hf;

    const/4 v0, 0x2

    invoke-direct {p0, v0, p3}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lp58/f;)Lp58/f;
    .locals 2

    new-instance v0, Lcom/anthropic/claude/conversation/sse/f;

    iget-object v1, p0, Lcom/anthropic/claude/conversation/sse/f;->CG:Lf94/bc_;

    iget-object p0, p0, Lcom/anthropic/claude/conversation/sse/f;->CH:Lf60/hf;

    invoke-direct {v0, v1, p0, p2}, Lcom/anthropic/claude/conversation/sse/f;-><init>(Lf94/bc_;Lf60/hf;Lp58/f;)V

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/conversation/sse/f;->CF:Z

    iget-object v4, p0, Lcom/anthropic/claude/conversation/sse/f;->CH:Lf60/hf;

    iget-object v3, p0, Lcom/anthropic/claude/conversation/sse/f;->CG:Lf94/bc_;

    if-nez v0, :cond_0

    iget-object v0, v3, Lf94/bc_;->KN:Lg04/b2;

    new-instance v1, Lf92/fc;

    const/4 v2, 0x6

    invoke-direct {v1, v3, v4, v2}, Lf92/fc;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v2, 0x1

    iput-boolean v2, p0, Lcom/anthropic/claude/conversation/sse/f;->CF:Z

    invoke-virtual {v0, v1, p0}, Lg04/b2;->G(Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object p1

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne p1, v0, :cond_0

    return-object v0

    :cond_0
    check-cast p1, Lg04/bd;

    if-eqz p1, :cond_1

    sget-object v0, Lg04/bd;->CJ:Lg04/bd;

    if-eq p1, v0, :cond_1

    new-instance v5, Ld27/c;

    new-instance v6, Lcom/anthropic/claude/conversation/sse/SendRefusedException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "send refused: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v6, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    invoke-direct {v5, v6}, Ld27/c;-><init>(Ljava/lang/Throwable;)V

    invoke-virtual {v3, v5}, Lf94/bc_;->S(Ld27/d;)V

    iget-object v0, v3, Lf94/bc_;->KK:Lp93/cl;

    new-instance v1, Lf60/f1;

    invoke-interface {v4}, Lf60/hf;->FJ()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Lf60/f1;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lp93/cl;->C(Ljava/lang/Object;)Z

    :cond_1
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

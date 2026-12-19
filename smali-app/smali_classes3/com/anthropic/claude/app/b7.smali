.class public final Lcom/anthropic/claude/app/b7;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public final synthetic CF:Ljava/lang/String;

.field public final synthetic CG:Lp69/b;

.field public final synthetic CH:Ljava/lang/String;

.field public final synthetic CJ:Lh9/c6;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lp69/b;Ljava/lang/String;Lh9/c6;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/b7;->CF:Ljava/lang/String;

    iput-object p2, p0, Lcom/anthropic/claude/app/b7;->CG:Lp69/b;

    iput-object p3, p0, Lcom/anthropic/claude/app/b7;->CH:Ljava/lang/String;

    iput-object p4, p0, Lcom/anthropic/claude/app/b7;->CJ:Lh9/c6;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    check-cast p1, Lg65/m;

    iget-object v2, p1, Lg65/m;->B:Ljava/lang/String;

    invoke-static {v2}, Lg65/m;->M(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "/exit/close"

    iget-object v5, p0, Lcom/anthropic/claude/app/b7;->CF:Ljava/lang/String;

    invoke-virtual {v5, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/app/b7;->CG:Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    :cond_0
    invoke-static {v2}, Lg65/m;->M(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "/exit/actions"

    invoke-virtual {v5, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const-string v4, ""

    if-eqz v0, :cond_5

    const-string v0, "state"

    invoke-static {v2, v0}, Lg65/m;->B5(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1

    move-object v0, v4

    :cond_1
    iget-object v1, p0, Lcom/anthropic/claude/app/b7;->CH:Ljava/lang/String;

    invoke-static {v1, v0}, Lj77/f6;->B8(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_5

    const-string v0, "items"

    invoke-static {v2, v0}, Lg65/m;->B5(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_2

    move-object v0, v4

    :cond_2
    invoke-static {v0}, Lcom/anthropic/claude/app/w;->G(Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_3
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_4

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Ld37/h2;

    iget-object v0, v0, Ld37/h2;->F:Ljava/lang/String;

    const-string v1, "back"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    :cond_4
    check-cast v3, Ld37/h2;

    iget-object p0, p0, Lcom/anthropic/claude/app/b7;->CJ:Lh9/c6;

    invoke-interface {p0, v3}, Lh9/c6;->setValue(Ljava/lang/Object;)V

    :cond_5
    invoke-static {v2}, Lg65/m;->M(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_6

    move-object v4, v0

    :cond_6
    const-string v0, "/exit/"

    invoke-virtual {v5, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v4, v0, v1}, Lp79/b5;->C5(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

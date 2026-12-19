.class public final Lcom/anthropic/claude/chat/bottomsheet/cs;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public final synthetic CF:Ld98/mm;


# direct methods
.method public constructor <init>(Ld98/mm;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/cs;->CF:Ld98/mm;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    check-cast p1, Lk32/fm;

    iget-object v6, p1, Lk32/fm;->B:Ljava/lang/String;

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/cs;->CF:Ld98/mm;

    iget-object p0, p0, Ld98/mm;->B76:Lb64/q;

    if-eqz p0, :cond_4

    iget-object v0, p0, Lb64/q;->CH:Ljava/lang/Object;

    check-cast v0, Ld98/hn;

    iget-object v0, v0, Ld98/hn;->CG:Ld98/mm;

    invoke-virtual {v0}, Ld98/mm;->SG()Lp83/f;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_2

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Lf88/jt;

    iget-object v0, v4, Lf88/jt;->K3:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-static {v0, v6}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    :cond_1
    if-eqz v1, :cond_0

    iget-boolean v0, v4, Lf88/jt;->K6:Z

    if-eqz v0, :cond_0

    iget-object v0, v4, Lf88/jt;->JZ:Lf88/jr;

    sget-object v1, Lf88/jr;->CF:Lf88/jr;

    if-eq v0, v1, :cond_2

    sget-object v1, Lf88/jr;->CL:Lf88/jr;

    if-ne v0, v1, :cond_0

    :cond_2
    check-cast v3, Lf88/jt;

    if-eqz v3, :cond_4

    new-instance v4, Le71/dq;

    iget-boolean v0, v3, Lf88/jt;->K7:Z

    const/4 v5, 0x1

    if-nez v0, :cond_3

    iget-object v0, p0, Lb64/q;->CK:Ljava/lang/Object;

    check-cast v0, Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Set;

    iget-object v1, v3, Lf88/jt;->JX:Ljava/lang/String;

    new-instance v2, Lf88/q;

    invoke-direct {v2, v1}, Lf88/q;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    const/4 v5, 0x0

    :cond_3
    new-instance v0, Le71/dh;

    const/16 v1, 0xb

    invoke-direct {v0, p0, v3, v1}, Le71/dh;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-direct {v4, v5, v0}, Le71/dq;-><init>(ZLe71/dh;)V

    return-object v4

    :cond_4
    const/4 v0, 0x0

    return-object v0
.end method

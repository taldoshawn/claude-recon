.class public final Lcom/anthropic/claude/code/sessionpicturesonchatscreen/ui/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc31/k;


# instance fields
.field public final synthetic B:Lf38/k;

.field public final synthetic C:Lf38/j;

.field public final synthetic D:Lc42/s;


# direct methods
.method public constructor <init>(Lf38/k;Lf38/j;Lc42/s;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/code/sessionpicturesonchatscreen/ui/c;->B:Lf38/k;

    iput-object p2, p0, Lcom/anthropic/claude/code/sessionpicturesonchatscreen/ui/c;->C:Lf38/j;

    iput-object p3, p0, Lcom/anthropic/claude/code/sessionpicturesonchatscreen/ui/c;->D:Lc42/s;

    return-void
.end method


# virtual methods
.method public final B(Lp58/f;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Lf36/lc;

    const/4 v1, 0x5

    invoke-direct {v0, p0, p1, v1}, Lf36/lc;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/code/sessionpicturesonchatscreen/ui/c;->C(Lf36/lc;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final C(Lf36/lc;)Ljava/lang/Object;
    .locals 5

    iget-object v3, p1, Lf36/lc;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p1, Lf36/lc;->CH:Z

    const/4 v4, 0x0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/code/sessionpicturesonchatscreen/ui/c;->C:Lf38/j;

    iget-object v0, v0, Lf38/j;->B:Lf88/mz;

    const/4 v1, 0x1

    iput-boolean v1, p1, Lf36/lc;->CH:Z

    new-instance v1, Lf33/cj0;

    iget-object v2, p0, Lcom/anthropic/claude/code/sessionpicturesonchatscreen/ui/c;->B:Lf38/k;

    const/16 v3, 0x16

    invoke-direct {v1, v2, p1, v3}, Lf33/cj0;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v2, v0, v4, v4, v1}, Lf38/k;->P1(Lf88/mz;ZZLf33/cj0;)Ljava/lang/Object;

    move-result-object v3

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_0

    return-object v0

    :cond_0
    check-cast v3, Lf60/hn;

    if-eqz v3, :cond_1

    new-instance v0, Lq41/l;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iget-object v1, v3, Lf60/hn;->CF:[B

    invoke-virtual {v0, v1}, Lq41/l;->write([B)V

    iget-object p0, p0, Lcom/anthropic/claude/code/sessionpicturesonchatscreen/ui/c;->D:Lc42/s;

    iget-object v1, p0, Lc42/s;->H:Lq41/w;

    invoke-static {v0, v1}, Lk92/b8;->H(Lq41/n;Lq41/w;)Lc29/z;

    move-result-object v0

    new-instance v1, Lc31/m;

    sget-object v2, Lc29/k;->CJ:Lc29/k;

    invoke-direct {v1, v0, v4, v2}, Lc31/m;-><init>(Lc29/w;Ljava/lang/String;Lc29/k;)V

    return-object v1

    :cond_1
    new-instance v0, Lcom/anthropic/claude/code/sessionpicturesonchatscreen/ui/CodeSessionImages$NotRead;

    const-string v1, "the session picture was not read"

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

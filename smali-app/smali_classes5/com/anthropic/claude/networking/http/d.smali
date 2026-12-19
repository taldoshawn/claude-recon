.class public final Lcom/anthropic/claude/networking/http/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq41/bq;


# instance fields
.field public final CF:I

.field public CG:I

.field public CH:I

.field public CJ:Lcom/anthropic/claude/networking/http/b;

.field public CK:J

.field public final CL:Lq41/l;

.field public final synthetic CM:Li22/bs;


# direct methods
.method public constructor <init>(Li22/bs;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/networking/http/d;->CM:Li22/bs;

    iget-object p1, p1, Li22/bs;->B:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    mul-int/lit8 v0, v0, 0x2

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/anthropic/claude/networking/http/d;->CF:I

    new-instance v0, Lq41/l;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/networking/http/d;->CL:Lq41/l;

    return-void
.end method


# virtual methods
.method public final CC(Lq41/l;J)J
    .locals 12

    const-wide/16 v10, 0x0

    cmp-long v0, p2, v10

    if-ltz v0, :cond_d

    if-nez v0, :cond_0

    return-wide v10

    :cond_0
    iget v3, p0, Lcom/anthropic/claude/networking/http/d;->CG:I

    iget v0, p0, Lcom/anthropic/claude/networking/http/d;->CF:I

    if-ge v3, v0, :cond_c

    rem-int/lit8 v0, v3, 0x2

    iget-object v4, p0, Lcom/anthropic/claude/networking/http/d;->CM:Li22/bs;

    const/4 v6, 0x0

    if-nez v0, :cond_2

    iget-object v0, v4, Li22/bs;->D:[Lq41/p;

    div-int/lit8 v1, v3, 0x2

    aget-object v3, v0, v1

    invoke-virtual {v3}, Lq41/p;->L()I

    move-result v0

    iget v1, p0, Lcom/anthropic/claude/networking/http/d;->CH:I

    sub-int/2addr v0, v1

    int-to-long v0, v0

    invoke-static {v0, v1, p2, p3}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v0

    long-to-int v4, v0

    iget v0, p0, Lcom/anthropic/claude/networking/http/d;->CH:I

    invoke-virtual {v3, p1, v0, v4}, Lq41/p;->B4(Lq41/l;II)V

    iget v0, p0, Lcom/anthropic/claude/networking/http/d;->CH:I

    add-int/2addr v0, v4

    iput v0, p0, Lcom/anthropic/claude/networking/http/d;->CH:I

    invoke-virtual {v3}, Lq41/p;->L()I

    move-result v1

    if-ne v0, v1, :cond_1

    iput v6, p0, Lcom/anthropic/claude/networking/http/d;->CH:I

    iget v0, p0, Lcom/anthropic/claude/networking/http/d;->CG:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/anthropic/claude/networking/http/d;->CG:I

    :cond_1
    int-to-long v0, v4

    return-wide v0

    :cond_2
    iget-object v0, v4, Li22/bs;->B:Ljava/util/List;

    div-int/lit8 v1, v3, 0x2

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Li22/cc;

    iget-object v0, v4, Li22/bs;->F:Ljava/lang/Long;

    const/4 v8, 0x0

    if-eqz v0, :cond_3

    iget-object v0, v9, Li22/cc;->D:Li22/cb;

    iget-object v8, v0, Li22/cb;->C:Ljava/lang/Long;

    :cond_3
    iget-object v3, p0, Lcom/anthropic/claude/networking/http/d;->CJ:Lcom/anthropic/claude/networking/http/b;

    if-nez v3, :cond_4

    new-instance v0, Li04/b;

    iget-object v2, v9, Li22/cc;->D:Li22/cb;

    const-string v4, ""

    const-string v5, "298244c1f2b3"

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/16 v7, 0x8

    invoke-direct/range {v0 .. v7}, Li04/b;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-static {v0}, Lcom/anthropic/claude/networking/http/c;->B(Lp69/b;)Lcom/anthropic/claude/networking/http/b;

    move-result-object v3

    iput-object v3, p0, Lcom/anthropic/claude/networking/http/d;->CJ:Lcom/anthropic/claude/networking/http/b;

    iput-wide v10, p0, Lcom/anthropic/claude/networking/http/d;->CK:J

    :cond_4
    if-eqz v8, :cond_7

    iget-wide v0, p0, Lcom/anthropic/claude/networking/http/d;->CK:J

    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    cmp-long v0, v0, v4

    if-nez v0, :cond_7

    iget-object v0, p0, Lcom/anthropic/claude/networking/http/d;->CL:Lq41/l;

    const-wide/16 v1, 0x1

    invoke-virtual {v3, v0, v1, v2}, Lcom/anthropic/claude/networking/http/b;->CC(Lq41/l;J)J

    move-result-wide v0

    cmp-long v2, v0, v10

    move-wide v3, v10

    if-eqz v2, :cond_b

    const-wide/16 v2, -0x1

    cmp-long v0, v0, v2

    if-nez v0, :cond_6

    iget-object v0, p0, Lcom/anthropic/claude/networking/http/d;->CJ:Lcom/anthropic/claude/networking/http/b;

    iput-object v6, p0, Lcom/anthropic/claude/networking/http/d;->CJ:Lcom/anthropic/claude/networking/http/b;

    iget v1, p0, Lcom/anthropic/claude/networking/http/d;->CG:I

    add-int/lit8 v1, v1, 0x1

    iput v1, p0, Lcom/anthropic/claude/networking/http/d;->CG:I

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Lcom/anthropic/claude/networking/http/b;->close()V

    :cond_5
    :goto_0
    const-wide/16 v3, -0x2

    goto :goto_1

    :cond_6
    new-instance v0, Lcom/anthropic/claude/networking/http/LocalSourceUnavailableException;

    sget-object v1, Li22/bp;->CN:Li22/bp;

    const/4 v2, 0x2

    invoke-direct {v0, v2, v1, v6}, Lcom/anthropic/claude/networking/http/LocalSourceUnavailableException;-><init>(ILi22/bp;Ljava/lang/String;)V

    throw v0

    :cond_7
    move-wide v0, p2

    if-eqz v8, :cond_8

    invoke-virtual {v8}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    iget-wide v4, p0, Lcom/anthropic/claude/networking/http/d;->CK:J

    sub-long/2addr v0, v4

    invoke-static {p2, p3, v0, v1}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v0

    :cond_8
    invoke-virtual {v3, p1, v0, v1}, Lcom/anthropic/claude/networking/http/b;->CC(Lq41/l;J)J

    move-result-wide v3

    const-wide/16 v0, -0x1

    cmp-long v0, v3, v0

    if-nez v0, :cond_a

    if-nez v8, :cond_9

    iget-object v0, p0, Lcom/anthropic/claude/networking/http/d;->CJ:Lcom/anthropic/claude/networking/http/b;

    iput-object v6, p0, Lcom/anthropic/claude/networking/http/d;->CJ:Lcom/anthropic/claude/networking/http/b;

    iget v1, p0, Lcom/anthropic/claude/networking/http/d;->CG:I

    add-int/lit8 v1, v1, 0x1

    iput v1, p0, Lcom/anthropic/claude/networking/http/d;->CG:I

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Lcom/anthropic/claude/networking/http/b;->close()V

    goto :goto_0

    :cond_9
    new-instance v4, Ljava/io/EOFException;

    iget-object v0, v9, Li22/cc;->B:Ljava/lang/String;

    iget-wide p0, p0, Lcom/anthropic/claude/networking/http/d;->CK:J

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v1, "Multipart part \""

    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\" ended after "

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p0, p1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, " of the "

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " bytes it stated"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v4, v0}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    throw v4

    :cond_a
    iget-wide v0, p0, Lcom/anthropic/claude/networking/http/d;->CK:J

    add-long/2addr v0, v3

    iput-wide v0, p0, Lcom/anthropic/claude/networking/http/d;->CK:J

    :cond_b
    :goto_1
    const-wide/16 v0, -0x2

    cmp-long v0, v3, v0

    if-eqz v0, :cond_0

    return-wide v3

    :cond_c
    const-wide/16 v0, -0x1

    return-wide v0

    :cond_d
    const-string v0, "byteCount < 0: "

    invoke-static {p2, p3, v0}, Le8/l;->R(JLjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp99/d;->B5(Ljava/lang/Object;)V

    return-wide v10
.end method

.method public final T()Lq41/bs;
    .locals 1

    sget-object v0, Lq41/bs;->G:Lq41/br;

    return-object v0
.end method

.method public final close()V
    .locals 2

    iget v0, p0, Lcom/anthropic/claude/networking/http/d;->CF:I

    iput v0, p0, Lcom/anthropic/claude/networking/http/d;->CG:I

    iget-object v0, p0, Lcom/anthropic/claude/networking/http/d;->CJ:Lcom/anthropic/claude/networking/http/b;

    if-nez v0, :cond_0

    return-void

    :cond_0
    const/4 v1, 0x0

    iput-object v1, p0, Lcom/anthropic/claude/networking/http/d;->CJ:Lcom/anthropic/claude/networking/http/b;

    invoke-virtual {v0}, Lcom/anthropic/claude/networking/http/b;->close()V

    return-void
.end method

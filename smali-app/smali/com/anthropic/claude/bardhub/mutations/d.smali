.class public final Lcom/anthropic/claude/bardhub/mutations/d;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final B:Ld87/b;

.field public B0:Ld87/bc_;

.field public final C:Le4/f7;

.field public final D:Lf62/c5;

.field public final F:Lf62/cd;

.field public final G:Lf62/cd;

.field public final H:Lf62/d5;

.field public final J:Lf62/c5;

.field public final K:Lf62/c5;

.field public final L:Lf62/cb;

.field public final M:Lf62/c5;

.field public final N:Lf62/c5;

.field public final P:Lg62/d;

.field public final Q:Lf62/d4;

.field public final R:Lp92/k;

.field public final S:Lp93/d1;

.field public T:I

.field public final V:Lp92/k;

.field public final W:Lp93/d1;

.field public final X:Ljava/util/ArrayList;

.field public final Z:Lp90/cx;


# direct methods
.method public constructor <init>(Lp96/f;Ld87/b;Le4/f7;Lf62/c5;Lf62/cd;Lf62/cd;Lf62/d5;Lf62/c5;Lf62/c5;Lf62/cb;Lf62/c5;Lf62/c5;Lg62/d;Lf62/d4;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/anthropic/claude/bardhub/mutations/d;->B:Ld87/b;

    iput-object p3, p0, Lcom/anthropic/claude/bardhub/mutations/d;->C:Le4/f7;

    iput-object p4, p0, Lcom/anthropic/claude/bardhub/mutations/d;->D:Lf62/c5;

    iput-object p5, p0, Lcom/anthropic/claude/bardhub/mutations/d;->F:Lf62/cd;

    iput-object p6, p0, Lcom/anthropic/claude/bardhub/mutations/d;->G:Lf62/cd;

    iput-object p7, p0, Lcom/anthropic/claude/bardhub/mutations/d;->H:Lf62/d5;

    iput-object p8, p0, Lcom/anthropic/claude/bardhub/mutations/d;->J:Lf62/c5;

    iput-object p9, p0, Lcom/anthropic/claude/bardhub/mutations/d;->K:Lf62/c5;

    iput-object p10, p0, Lcom/anthropic/claude/bardhub/mutations/d;->L:Lf62/cb;

    iput-object p11, p0, Lcom/anthropic/claude/bardhub/mutations/d;->M:Lf62/c5;

    iput-object p12, p0, Lcom/anthropic/claude/bardhub/mutations/d;->N:Lf62/c5;

    iput-object p13, p0, Lcom/anthropic/claude/bardhub/mutations/d;->P:Lg62/d;

    iput-object p14, p0, Lcom/anthropic/claude/bardhub/mutations/d;->Q:Lf62/d4;

    const v0, 0x7fffffff

    const/4 p2, 0x0

    const/4 p3, 0x6

    invoke-static {v0, p2, p2, p3}, Lm90/jm;->B(IILp69/g;I)Lp92/k;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/bardhub/mutations/d;->R:Lp92/k;

    invoke-static {p2}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/bardhub/mutations/d;->S:Lp93/d1;

    const/4 v0, -0x1

    invoke-static {v0, p2, p2, p3}, Lm90/jm;->B(IILp69/g;I)Lp92/k;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/bardhub/mutations/d;->V:Lp92/k;

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v0}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/bardhub/mutations/d;->W:Lp93/d1;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/bardhub/mutations/d;->X:Ljava/util/ArrayList;

    new-instance v0, Ld38/p;

    const/4 p3, 0x3

    invoke-direct {v0, p0, p2, p3}, Ld38/p;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-static {p1, p2, p2, v0, p3}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object p1

    iput-object p1, p0, Lcom/anthropic/claude/bardhub/mutations/d;->Z:Lp90/cx;

    new-instance v0, Ld54/n7;

    const/16 p2, 0x15

    invoke-direct {v0, p0, p2}, Ld54/n7;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {p1, v0}, Lp90/cm;->BM(Lp69/g;)Lp90/bp;

    return-void
.end method

.method public static B(Ljava/lang/Throwable;)Z
    .locals 3

    invoke-static {p0}, Lcom/anthropic/claude/bardhub/mutations/d;->L(Ljava/lang/Throwable;)Lcom/anthropic/claude/networking/rpc/contract/ConnectException;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    instance-of v0, p0, Ld85/w;

    return v0

    :cond_0
    invoke-virtual {v0}, Lcom/anthropic/claude/networking/rpc/contract/ConnectException;->B()Li28/b;

    move-result-object v1

    sget-object v2, Li28/b;->CH:Li28/b;

    if-ne v1, v2, :cond_2

    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    new-instance v1, Ld74/b7;

    const/16 v2, 0x1c

    invoke-direct {v1, v2}, Ld74/b7;-><init>(B)V

    invoke-static {v0, v1}, Lp78/t;->BZ(Ljava/lang/Object;Lp69/g;)Lp78/r;

    move-result-object v0

    const/16 v1, 0x64

    invoke-static {v0, v1}, Lp78/t;->C8(Lp78/r;I)Lp78/r;

    move-result-object v0

    invoke-interface {v0}, Lp78/r;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Throwable;

    instance-of v0, v0, Ljava/io/IOException;

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_2
    invoke-static {}, Ld87/bl;->B()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    :goto_0
    const/4 v0, 0x0

    return v0

    :cond_3
    const/4 v0, 0x1

    return v0
.end method

.method public static L(Ljava/lang/Throwable;)Lcom/anthropic/claude/networking/rpc/contract/ConnectException;
    .locals 2

    new-instance v0, Ld74/b7;

    const/16 v1, 0x1d

    invoke-direct {v0, v1}, Ld74/b7;-><init>(B)V

    invoke-static {p0, v0}, Lp78/t;->BZ(Ljava/lang/Object;Lp69/g;)Lp78/r;

    move-result-object p0

    const/16 v0, 0x64

    invoke-static {p0, v0}, Lp78/t;->C8(Lp78/r;I)Lp78/r;

    move-result-object v0

    invoke-interface {v0}, Lp78/r;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Throwable;

    invoke-static {v0}, Ld72/pf;->BF(Ljava/lang/Throwable;)Lcom/anthropic/claude/networking/rpc/contract/ConnectException;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_1
    const/4 v0, 0x0

    return-object v0
.end method


# virtual methods
.method public final C(Lc61/ch6;ILd87/bd;)Ljava/lang/Object;
    .locals 3

    iget-object v2, p3, Ld87/bd;->CG:Ljava/lang/Object;

    iget-boolean v0, p3, Ld87/bd;->CJ:Z

    invoke-static {v2}, Lp51/j;->F(Ljava/lang/Object;)V

    if-nez v0, :cond_0

    new-instance v0, Ld87/bf;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, p2, v1}, Ld87/bf;-><init>(Lcom/anthropic/claude/bardhub/mutations/d;Lc61/ch6;ILp58/f;)V

    const/4 v1, 0x1

    iput-boolean v1, p3, Ld87/bd;->CJ:Z

    invoke-static {v0, p3}, Lp90/b9;->T(Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v2

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v2, v0, :cond_0

    return-object v0

    :cond_0
    check-cast v2, Lp51/m;

    iget-object v0, v2, Lp51/m;->CF:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public final D(ILd87/bd;)Ljava/lang/Enum;
    .locals 4

    iget-object v3, p2, Ld87/bd;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p2, Ld87/bd;->CJ:Z

    if-nez v0, :cond_0

    new-instance v0, Li33/b5;

    iget-object p0, p0, Lcom/anthropic/claude/bardhub/mutations/d;->S:Lp93/d1;

    const/16 v1, 0x11

    invoke-direct {v0, p0, v1}, Li33/b5;-><init>(Lp93/p;B)V

    new-instance v1, Ld55/p;

    const/4 v2, 0x1

    invoke-direct {v1, p1, v2}, Ld55/p;-><init>(IB)V

    iput-boolean v2, p2, Ld87/bd;->CJ:Z

    invoke-static {v0, v1, p2}, Lp93/v;->B7(Lp93/p;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_0

    return-object v0

    :cond_0
    check-cast v3, Ld87/b6;

    invoke-virtual {v3}, Ld87/b6;->B38()Ld87/b5;

    move-result-object v0

    return-object v0
.end method

.method public final F(JILd87/bd;)Ljava/lang/Object;
    .locals 2

    iget-object v0, p4, Ld87/bd;->CG:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p4, Ld87/bd;->CJ:Z

    if-nez v0, :cond_0

    new-instance v0, Ld87/bg;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p3, v1}, Ld87/bg;-><init>(Lcom/anthropic/claude/bardhub/mutations/d;IB)V

    iput-boolean v1, p4, Ld87/bd;->CJ:Z

    invoke-static {p1, p2, v0, p4}, Lp90/b9;->C1(JLp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_0

    return-object v1

    :cond_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public final G(Ld87/b5;)V
    .locals 5

    :cond_0
    iget-object v2, p0, Lcom/anthropic/claude/bardhub/mutations/d;->S:Lp93/d1;

    invoke-virtual {v2}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Ld87/b6;

    new-instance v4, Ld87/b6;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ld87/b6;->getCount()I

    move-result v1

    :cond_1
    add-int/lit8 v0, v1, 0x1

    invoke-direct {v4, v0, p1}, Ld87/b6;-><init>(ILd87/b5;)V

    invoke-virtual {v2, v3, v4}, Lp93/d1;->P(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void
.end method

.method public final H(Lc61/ch6;Ld87/bc_;Ld72/jf;)Ljava/lang/Object;
    .locals 13

    move-object v8, p2

    move-object v10, p1

    move-object/from16 p1, p3

    iget-object v0, p1, Ld72/jf;->CH:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p1, Ld72/jf;->CJ:Z

    if-eqz v0, :cond_0

    iget-wide v0, p1, Ld72/jf;->CG:J

    move-wide p2, v0

    iget-object v6, p1, Ld72/jf;->CM:Ljava/lang/Object;

    check-cast v6, Lp70/b7;

    iget-object v2, p1, Ld72/jf;->CL:Ljava/lang/Object;

    check-cast v2, Lp70/b7;

    iget-object v1, p1, Ld72/jf;->CK:Ljava/lang/Object;

    check-cast v1, Lp70/b2;

    goto :goto_2

    :cond_0
    new-instance v1, Lp70/b2;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    new-instance v2, Lp70/b7;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    new-instance v6, Lp70/b7;

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    new-instance v9, Lp70/b2;

    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    iget-object v0, p0, Lcom/anthropic/claude/bardhub/mutations/d;->J:Lf62/c5;

    invoke-virtual {v0, v10}, Lf62/c5;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    iget-object v4, p0, Lcom/anthropic/claude/bardhub/mutations/d;->B:Ld87/b;

    iget-object v3, v4, Ld87/b;->G:Ljava/lang/Long;

    if-eqz v3, :cond_1

    iget-object v0, v10, Lc61/ch6;->CL:Lc61/d46;

    if-nez v0, :cond_2

    if-nez v5, :cond_2

    :cond_1
    const/4 v3, 0x0

    :cond_2
    if-eqz v3, :cond_3

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide p2

    goto :goto_0

    :cond_3
    iget-wide v11, v4, Ld87/b;->F:J

    move-wide p2, v11

    :goto_0
    if-eqz v3, :cond_4

    iget-wide v11, v4, Ld87/b;->H:J

    goto :goto_1

    :cond_4
    iget-wide v11, v4, Ld87/b;->C:J

    :goto_1
    iget-object v0, p0, Lcom/anthropic/claude/bardhub/mutations/d;->P:Lg62/d;

    invoke-virtual {v0}, Lp80/c;->B()Lp80/g;

    move-result-object v4

    new-instance v0, Lcom/anthropic/claude/bardhub/mutations/c;

    move-object v7, p0

    const/4 p0, 0x0

    invoke-direct/range {v0 .. v13}, Lcom/anthropic/claude/bardhub/mutations/c;-><init>(Lp70/b2;Lp70/b7;Ljava/lang/Long;Lp80/g;ZLp70/b7;Lcom/anthropic/claude/bardhub/mutations/d;Ld87/bc_;Lp70/b2;Lc61/ch6;JLp58/f;)V

    iput-object v1, p1, Ld72/jf;->CK:Ljava/lang/Object;

    iput-object v2, p1, Ld72/jf;->CL:Ljava/lang/Object;

    iput-object v6, p1, Ld72/jf;->CM:Ljava/lang/Object;

    move-wide v4, p2

    iput-wide p2, p1, Ld72/jf;->CG:J

    const/4 v7, 0x1

    iput-boolean v7, p1, Ld72/jf;->CJ:Z

    invoke-static {v4, v5, v0, p1}, Lp90/b9;->C1(JLp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object v3, Lp59/b;->CF:Lp59/b;

    if-ne v0, v3, :cond_5

    return-object v3

    :cond_5
    :goto_2
    iget-object v3, v2, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Throwable;

    iget-boolean v0, v1, Lp70/b2;->CF:Z

    if-eqz v0, :cond_6

    sget-object v0, Ld87/b7;->CH:Ld87/b7;

    return-object v0

    :cond_6
    instance-of v0, v3, Lcom/anthropic/claude/bardhub/BardError$Terminal;

    if-eqz v0, :cond_7

    invoke-static {v3}, Lcom/anthropic/claude/bardhub/mutations/d;->B(Ljava/lang/Throwable;)Z

    move-result v0

    if-eqz v0, :cond_7

    new-instance v0, Ld87/b9;

    check-cast v3, Lcom/anthropic/claude/bardhub/BardError$Terminal;

    invoke-direct {v0, v3}, Ld87/b9;-><init>(Lcom/anthropic/claude/bardhub/BardError$Terminal;)V

    return-object v0

    :cond_7
    if-nez v3, :cond_9

    iget-object v3, v6, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Throwable;

    move-wide v5, p2

    if-eqz v3, :cond_8

    new-instance v4, Ljava/lang/IllegalStateException;

    const-string v0, "send deadline ("

    const-string v1, "ms) exceeded"

    invoke-static {v5, v6, v0, v1}, Ld98/fq;->K(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v4, v0, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_3

    :cond_8
    new-instance v4, Lcom/anthropic/claude/bardhub/HubSendDeadlineException;

    invoke-direct {v4, v5, v6}, Lcom/anthropic/claude/bardhub/HubSendDeadlineException;-><init>(J)V

    :goto_3
    new-instance v3, Lcom/anthropic/claude/bardhub/BardError$Terminal;

    invoke-direct {v3, v4}, Lcom/anthropic/claude/bardhub/BardError$Terminal;-><init>(Ljava/lang/Throwable;)V

    :cond_9
    new-instance v0, Ld87/b8;

    invoke-direct {v0, v3}, Ld87/b8;-><init>(Ljava/lang/Throwable;)V

    return-object v0
.end method

.method public final J(Lc61/ch6;Ld87/bc_;Ld87/bd;)Ljava/lang/Object;
    .locals 6

    iget-object v3, p3, Ld87/bd;->CG:Ljava/lang/Object;

    iget-boolean v0, p3, Ld87/bd;->CJ:Z

    if-eqz v0, :cond_0

    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/anthropic/claude/bardhub/mutations/HubMutationQueue$Landed; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lcom/anthropic/claude/bardhub/mutations/HubMutationQueue$GivenUpHere; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :cond_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    :try_start_1
    new-instance v0, Ld87/bj;

    move-object v1, p2

    move-object v2, p0

    move-object v3, p1

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v0 .. v5}, Ld87/bj;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lp58/f;B)V

    const/4 v1, 0x1

    iput-boolean v1, p3, Ld87/bd;->CJ:Z

    invoke-static {v0, p3}, Lp90/b9;->T(Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v3
    :try_end_1
    .catch Lcom/anthropic/claude/bardhub/mutations/HubMutationQueue$Landed; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lcom/anthropic/claude/bardhub/mutations/HubMutationQueue$GivenUpHere; {:try_start_1 .. :try_end_1} :catch_0

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    :try_start_2
    check-cast v3, Ld87/bb;
    :try_end_2
    .catch Lcom/anthropic/claude/bardhub/mutations/HubMutationQueue$Landed; {:try_start_2 .. :try_end_2} :catch_1
    .catch Lcom/anthropic/claude/bardhub/mutations/HubMutationQueue$GivenUpHere; {:try_start_2 .. :try_end_2} :catch_0

    return-object v3

    :catch_0
    move-exception v0

    new-instance v1, Ld87/b8;

    iget-object v0, v0, Lcom/anthropic/claude/bardhub/mutations/HubMutationQueue$GivenUpHere;->CF:Lcom/anthropic/claude/bardhub/BardError$Terminal;

    invoke-direct {v1, v0}, Ld87/b8;-><init>(Ljava/lang/Throwable;)V

    goto :goto_1

    :catch_1
    sget-object v1, Ld87/b7;->CH:Ld87/b7;

    :goto_1
    return-object v1
.end method

.method public final K(Lc61/ch6;)V
    .locals 2

    iget-object v0, p0, Lcom/anthropic/claude/bardhub/mutations/d;->Z:Lp90/cx;

    invoke-virtual {v0}, Lp90/cm;->F()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/bardhub/mutations/d;->R:Lp92/k;

    invoke-interface {v0, p1}, Lp92/b2;->G(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v0, v0, Lp92/s;

    if-nez v0, :cond_0

    iget v0, p0, Lcom/anthropic/claude/bardhub/mutations/d;->T:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/anthropic/claude/bardhub/mutations/d;->T:I

    iget-object v0, p0, Lcom/anthropic/claude/bardhub/mutations/d;->V:Lp92/k;

    sget-object v1, Lp51/b2;->B:Lp51/b2;

    invoke-interface {v0, v1}, Lp92/b2;->G(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p0}, Lcom/anthropic/claude/bardhub/mutations/d;->Q()V

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "mutation queue is closed"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    iget-object p0, p0, Lcom/anthropic/claude/bardhub/mutations/d;->C:Le4/f7;

    invoke-virtual {p0, p1, v0}, Le4/f7;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final M(JLcom/anthropic/claude/bardhub/BardError$Terminal;)V
    .locals 5

    iget-object v2, p0, Lcom/anthropic/claude/bardhub/mutations/d;->B0:Ld87/bc_;

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Ld87/bc_;->D()Ljava/lang/Long;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    cmp-long v0, v0, p1

    if-eqz v0, :cond_1

    :cond_0
    const/4 v2, 0x0

    :cond_1
    if-eqz v2, :cond_2

    invoke-virtual {v2}, Ld87/bc_;->B()Lp90/c7;

    move-result-object v0

    if-eqz v0, :cond_3

    new-instance v1, Lcom/anthropic/claude/bardhub/mutations/HubMutationQueue$GivenUpHere;

    invoke-direct {v1, p3}, Lcom/anthropic/claude/bardhub/mutations/HubMutationQueue$GivenUpHere;-><init>(Lcom/anthropic/claude/bardhub/BardError$Terminal;)V

    invoke-interface {v0, v1}, Lp90/c7;->J(Ljava/util/concurrent/CancellationException;)V

    return-void

    :cond_2
    new-instance v0, Lc17/bc_;

    const/4 v1, 0x5

    invoke-direct {v0, p1, p2, v1}, Lc17/bc_;-><init>(JB)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/bardhub/mutations/d;->S(Lp69/g;)Ljava/util/List;

    move-result-object v3

    check-cast v3, Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v4

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v4, :cond_3

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v2, v2, 0x1

    check-cast v0, Lc61/ch6;

    iget-object v1, p0, Lcom/anthropic/claude/bardhub/mutations/d;->C:Le4/f7;

    invoke-virtual {v1, v0, p3}, Le4/f7;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_3
    return-void
.end method

.method public final N(JLcom/anthropic/claude/bardhub/BardError$Terminal;)V
    .locals 5

    iget-object p0, p0, Lcom/anthropic/claude/bardhub/mutations/d;->X:Ljava/util/ArrayList;

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v4

    const/4 v2, 0x0

    :cond_0
    const/4 v3, 0x0

    if-ge v2, v4, :cond_1

    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    add-int/lit8 v2, v2, 0x1

    move-object v0, v3

    check-cast v0, Ld87/bc_;

    invoke-virtual {v0}, Ld87/bc_;->D()Ljava/lang/Long;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    cmp-long v0, v0, p1

    if-nez v0, :cond_0

    :cond_1
    check-cast v3, Ld87/bc_;

    if-eqz v3, :cond_2

    invoke-virtual {v3}, Ld87/bc_;->B()Lp90/c7;

    move-result-object v0

    if-eqz v0, :cond_2

    new-instance v1, Lcom/anthropic/claude/bardhub/mutations/HubMutationQueue$GivenUpHere;

    invoke-direct {v1, p3}, Lcom/anthropic/claude/bardhub/mutations/HubMutationQueue$GivenUpHere;-><init>(Lcom/anthropic/claude/bardhub/BardError$Terminal;)V

    invoke-interface {v0, v1}, Lp90/c7;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_2
    return-void
.end method

.method public final P(J)V
    .locals 6

    iget-object v0, p0, Lcom/anthropic/claude/bardhub/mutations/d;->B0:Ld87/bc_;

    invoke-static {v0}, Lp52/v;->V(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    iget-object p0, p0, Lcom/anthropic/claude/bardhub/mutations/d;->X:Ljava/util/ArrayList;

    invoke-static {p0, v0}, Lp52/b2;->CZ(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object p0

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v5

    const/4 v3, 0x0

    :cond_0
    const/4 v4, 0x0

    if-ge v3, v5, :cond_1

    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    add-int/lit8 v3, v3, 0x1

    move-object v0, v4

    check-cast v0, Ld87/bc_;

    invoke-virtual {v0}, Ld87/bc_;->D()Ljava/lang/Long;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    cmp-long v0, v0, p1

    if-nez v0, :cond_0

    :cond_1
    check-cast v4, Ld87/bc_;

    if-eqz v4, :cond_2

    invoke-virtual {v4}, Ld87/bc_;->B()Lp90/c7;

    move-result-object v0

    if-eqz v0, :cond_2

    new-instance v1, Lcom/anthropic/claude/bardhub/mutations/HubMutationQueue$Landed;

    const-string v2, "the request has landed"

    invoke-direct {v1, v2}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v1}, Lp90/c7;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_2
    return-void
.end method

.method public final Q()V
    .locals 4

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/bardhub/mutations/d;->W:Lp93/d1;

    invoke-virtual {v0}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Ljava/lang/Number;

    const/4 v3, 0x1

    invoke-static {v2, v3, v0, v1}, Ld37/b5;->B4(Ljava/lang/Number;ILp93/d1;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void
.end method

.method public final R(Lc61/ch6;Lcom/anthropic/claude/bardhub/BardError$Terminal;Ljava/util/List;Ld87/bk;)Ljava/lang/Object;
    .locals 2

    iget-object v1, p4, Ld87/bk;->CG:Ljava/lang/Object;

    iget-boolean v0, p4, Ld87/bk;->CJ:Z

    if-eqz v0, :cond_0

    iget-object p2, p4, Ld87/bk;->CF:Lcom/anthropic/claude/bardhub/BardError$Terminal;

    :try_start_0
    invoke-static {v1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    invoke-static {v1}, Lp51/j;->F(Ljava/lang/Object;)V

    :try_start_1
    iget-object p0, p0, Lcom/anthropic/claude/bardhub/mutations/d;->H:Lf62/d5;

    iput-object p2, p4, Ld87/bk;->CF:Lcom/anthropic/claude/bardhub/BardError$Terminal;

    const/4 v0, 0x1

    iput-boolean v0, p4, Ld87/bk;->CJ:Z

    invoke-virtual {p0, p1, p2, p3, p4}, Lf62/d5;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v1, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    :try_start_2
    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_2

    :goto_1
    instance-of v0, v1, Ljava/util/concurrent/CancellationException;

    if-eqz v0, :cond_2

    invoke-interface {p4}, Lp58/f;->getContext()Lp58/k;

    move-result-object p4

    invoke-static {p4}, Lp90/b9;->X(Lp58/k;)V

    :cond_2
    invoke-static {p2, v1}, Ll58/b;->C(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    const/4 v0, 0x0

    :goto_2
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public final S(Lp69/g;)Ljava/util/List;
    .locals 5

    new-instance v0, Ld64/dx;

    const/16 v1, 0x17

    invoke-direct {v0, p0, v1}, Ld64/dx;-><init>(Ljava/lang/Object;B)V

    invoke-static {v0}, Lp78/t;->C0(Lp69/b;)Lp78/r;

    move-result-object v0

    invoke-static {v0}, Lp78/t;->CB(Lp78/r;)Ljava/util/List;

    move-result-object v0

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p1, v0}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result p1

    const/4 v4, 0x0

    :goto_1
    if-ge v4, p1, :cond_2

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v4, v4, 0x1

    check-cast v0, Lc61/ch6;

    iget-object v1, p0, Lcom/anthropic/claude/bardhub/mutations/d;->R:Lp92/k;

    invoke-interface {v1, v0}, Lp92/b2;->G(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_2
    iget v0, p0, Lcom/anthropic/claude/bardhub/mutations/d;->T:I

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v1

    sub-int/2addr v0, v1

    iput v0, p0, Lcom/anthropic/claude/bardhub/mutations/d;->T:I

    invoke-virtual {p0}, Lcom/anthropic/claude/bardhub/mutations/d;->Q()V

    return-object v2
.end method

.method public final T(Lp90/b8;Lc61/ch6;Ld87/bc_;Lc78/f1;)Ljava/lang/Object;
    .locals 5

    iget-object v0, p4, Lc78/f1;->CK:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p4, Lc78/f1;->CL:Z

    if-eqz v0, :cond_0

    iget-object v3, p4, Lc78/f1;->CJ:Ljava/lang/Object;

    check-cast v3, Lp90/cx;

    iget-object p3, p4, Lc78/f1;->CH:Ljava/lang/Object;

    check-cast p3, Ld87/bc_;

    iget-object p2, p4, Lc78/f1;->CG:Ljava/lang/Object;

    check-cast p2, Lc61/ch6;

    goto :goto_0

    :cond_0
    new-instance v0, Ld67/v;

    const/16 v1, 0x1d

    invoke-direct {v0, p0, p2, p3, v1}, Ld67/v;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/4 v3, 0x4

    invoke-static {p1, v2, v3, v0, v1}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v3

    new-instance v0, Ld71/ml;

    const/16 v2, 0x10

    invoke-direct {v0, p0, v2}, Ld71/ml;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v3, v0}, Lp90/cm;->BM(Lp69/g;)Lp90/bp;

    new-instance v4, Lc76/f;

    const/16 v0, 0xf

    invoke-direct {v4, v3, p3, p0, v0}, Lc76/f;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object p2, p4, Lc78/f1;->CG:Ljava/lang/Object;

    iput-object p3, p4, Lc78/f1;->CH:Ljava/lang/Object;

    iput-object v3, p4, Lc78/f1;->CJ:Ljava/lang/Object;

    iput-boolean v1, p4, Lc78/f1;->CL:Z

    iget-object v0, p0, Lcom/anthropic/claude/bardhub/mutations/d;->W:Lp93/d1;

    invoke-static {v0, v4, p4}, Lp93/v;->B7(Lp93/p;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object p4

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne p4, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    invoke-interface {v3}, Lp90/c7;->F()Z

    move-result v0

    sget-object v4, Lp51/b2;->B:Lp51/b2;

    if-nez v0, :cond_2

    return-object v4

    :cond_2
    invoke-virtual {p3}, Ld87/bc_;->G()V

    invoke-virtual {p3, v3}, Ld87/bc_;->H(Lp90/c7;)V

    iget-object v0, p0, Lcom/anthropic/claude/bardhub/mutations/d;->X:Ljava/util/ArrayList;

    invoke-virtual {v0, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object p0, p0, Lcom/anthropic/claude/bardhub/mutations/d;->N:Lf62/c5;

    invoke-virtual {p0, p2}, Lf62/c5;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v4
.end method

.method public final V(Lc61/ch6;Ld87/bc_;Ld70/v;)Ljava/lang/Object;
    .locals 11

    iget-object v4, p3, Ld70/v;->CG:Ljava/lang/Object;

    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v7, p3, Ld70/v;->CH:B

    sget-object v6, Lp59/b;->CF:Lp59/b;

    const/4 v0, 0x1

    const/4 v8, 0x0

    const/4 v9, 0x2

    const/4 v10, 0x3

    if-eqz v7, :cond_2

    if-eq v7, v0, :cond_1

    iget-object v5, p3, Ld70/v;->CM:Ljava/lang/Object;

    check-cast v5, Ljava/util/List;

    iget-object v3, p3, Ld70/v;->CL:Ljava/lang/Object;

    check-cast v3, Ld87/b9;

    if-eq v7, v9, :cond_0

    iget-object p2, p3, Ld70/v;->CK:Ljava/lang/Object;

    check-cast p2, Ld87/bc_;

    iget-object p1, p3, Ld70/v;->CJ:Ljava/lang/Object;

    check-cast p1, Lc61/ch6;

    goto/16 :goto_3

    :cond_0
    iget-object p2, p3, Ld70/v;->CK:Ljava/lang/Object;

    check-cast p2, Ld87/bc_;

    iget-object p1, p3, Ld70/v;->CJ:Ljava/lang/Object;

    check-cast p1, Lc61/ch6;

    goto :goto_2

    :cond_1
    iget-object p2, p3, Ld70/v;->CK:Ljava/lang/Object;

    check-cast p2, Ld87/bc_;

    iget-object p1, p3, Ld70/v;->CJ:Ljava/lang/Object;

    check-cast p1, Lc61/ch6;

    goto :goto_0

    :cond_2
    iput-object p1, p3, Ld70/v;->CJ:Ljava/lang/Object;

    iput-object p2, p3, Ld70/v;->CK:Ljava/lang/Object;

    iput-byte v0, p3, Ld70/v;->CH:B

    new-instance v0, Ld87/bd;

    invoke-direct {v0, p0, p3, v10}, Ld87/bd;-><init>(Lcom/anthropic/claude/bardhub/mutations/d;Lp58/f;B)V

    invoke-virtual {p0, p1, p2, v0}, Lcom/anthropic/claude/bardhub/mutations/d;->J(Lc61/ch6;Ld87/bc_;Ld87/bd;)Ljava/lang/Object;

    move-result-object v4

    if-eq v4, v6, :cond_4

    :goto_0
    move-object v3, v4

    check-cast v3, Ld87/bb;

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    :goto_1
    instance-of v0, v3, Ld87/b9;

    if-eqz v0, :cond_6

    move-object v0, v3

    check-cast v0, Ld87/b9;

    invoke-virtual {v0}, Ld87/b9;->B()Lcom/anthropic/claude/bardhub/BardError$Terminal;

    move-result-object v4

    iput-object p1, p3, Ld70/v;->CJ:Ljava/lang/Object;

    iput-object p2, p3, Ld70/v;->CK:Ljava/lang/Object;

    iput-object v0, p3, Ld70/v;->CL:Ljava/lang/Object;

    iput-object v5, p3, Ld70/v;->CM:Ljava/lang/Object;

    iput-byte v9, p3, Ld70/v;->CH:B

    new-instance v0, Ld87/bk;

    invoke-direct {v0, p0, p3}, Ld87/bk;-><init>(Lcom/anthropic/claude/bardhub/mutations/d;Lp58/f;)V

    invoke-virtual {p0, p1, v4, v5, v0}, Lcom/anthropic/claude/bardhub/mutations/d;->R(Lc61/ch6;Lcom/anthropic/claude/bardhub/BardError$Terminal;Ljava/util/List;Ld87/bk;)Ljava/lang/Object;

    move-result-object v4

    if-eq v4, v6, :cond_4

    :goto_2
    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_6

    iget-object v0, p0, Lcom/anthropic/claude/bardhub/mutations/d;->J:Lf62/c5;

    invoke-virtual {v0, p1}, Lf62/c5;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p0, Lcom/anthropic/claude/bardhub/mutations/d;->L:Lf62/cb;

    invoke-virtual {v0}, Lf62/cb;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_3

    new-instance v3, Ld87/b8;

    new-instance v0, Lcom/anthropic/claude/bardhub/BardError$Terminal;

    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "an approval yielded to a Stop"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-direct {v0, v1}, Lcom/anthropic/claude/bardhub/BardError$Terminal;-><init>(Ljava/lang/Throwable;)V

    invoke-direct {v3, v0}, Ld87/b8;-><init>(Ljava/lang/Throwable;)V

    goto :goto_4

    :cond_3
    check-cast v3, Ld87/b9;

    invoke-virtual {v3}, Ld87/b9;->B()Lcom/anthropic/claude/bardhub/BardError$Terminal;

    move-result-object v0

    invoke-interface {v5, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    iput-object p1, p3, Ld70/v;->CJ:Ljava/lang/Object;

    iput-object p2, p3, Ld70/v;->CK:Ljava/lang/Object;

    iput-object v8, p3, Ld70/v;->CL:Ljava/lang/Object;

    iput-object v5, p3, Ld70/v;->CM:Ljava/lang/Object;

    iput-byte v10, p3, Ld70/v;->CH:B

    new-instance v0, Ld87/bd;

    invoke-direct {v0, p0, p3, v10}, Ld87/bd;-><init>(Lcom/anthropic/claude/bardhub/mutations/d;Lp58/f;B)V

    invoke-virtual {p0, p1, p2, v0}, Lcom/anthropic/claude/bardhub/mutations/d;->J(Lc61/ch6;Ld87/bc_;Ld87/bd;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v6, :cond_5

    :cond_4
    return-object v6

    :cond_5
    :goto_3
    move-object v3, v4

    check-cast v3, Ld87/bb;

    goto :goto_1

    :cond_6
    :goto_4
    invoke-interface {p3}, Lp58/f;->getContext()Lp58/k;

    move-result-object p3

    invoke-static {p3}, Lp90/b9;->X(Lp58/k;)V

    :try_start_0
    sget-object v0, Ld87/b7;->CH:Ld87/b7;

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    iget-object p0, p0, Lcom/anthropic/claude/bardhub/mutations/d;->D:Lf62/c5;

    invoke-virtual {p0, p1}, Lf62/c5;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_5

    :catchall_0
    move-exception v0

    goto :goto_6

    :cond_7
    instance-of v0, v3, Ld87/b9;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object p0, p0, Lcom/anthropic/claude/bardhub/mutations/d;->C:Le4/f7;

    if-eqz v0, :cond_8

    :try_start_1
    check-cast v3, Ld87/b9;

    invoke-virtual {v3}, Ld87/b9;->B()Lcom/anthropic/claude/bardhub/BardError$Terminal;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, Le4/f7;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_5

    :cond_8
    instance-of v0, v3, Ld87/b8;

    if-eqz v0, :cond_9

    check-cast v3, Ld87/b8;

    invoke-virtual {v3}, Ld87/b8;->B()Ljava/lang/Throwable;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, Le4/f7;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_5
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0

    :cond_9
    :try_start_2
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_6
    const-string v1, "mutation queue owner failed to conclude a request"

    invoke-static {v1, v0}, Lio/sentry/hl;->J(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v8
.end method

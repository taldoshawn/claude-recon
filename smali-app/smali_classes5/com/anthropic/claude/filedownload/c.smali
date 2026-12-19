.class public abstract Lcom/anthropic/claude/filedownload/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final B:J

.field public static final C:Lp79/v;

.field public static final D:J


# direct methods
.method static constructor <clinit>()V
    .locals 3

    sget-object v0, Lp80/j;->CG:Lp80/h;

    sget-object v2, Lp80/m;->CL:Lp80/m;

    const/16 v0, 0xa

    invoke-static {v0, v2}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/filedownload/c;->B:J

    new-instance v0, Lp79/v;

    const-string v1, "bytes (\\d+)-(\\d+)/(\\d+)"

    invoke-direct {v0, v1}, Lp79/v;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/filedownload/c;->C:Lp79/v;

    const/4 v0, 0x1

    invoke-static {v0, v2}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/filedownload/c;->D:J

    return-void
.end method

.method public static B(Li22/k;Lh34/cr;Lh34/cp;Lh34/fc;Lh34/dh;Lp69/j;Lh24/ch;Lf67/x;)Ljava/lang/Object;
    .locals 9

    move-object v1, p0

    move-object v4, p2

    move-object v6, p1

    move-object v8, p4

    move-object p0, p6

    move-object p1, p5

    move-object/from16 p2, p7

    iget-object v3, p2, Lf67/x;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p2, Lf67/x;->CH:Z

    sget-object p7, Lh34/bn;->K0:Lh34/bn;

    const/4 p4, 0x0

    const/16 p6, 0xe

    if-eqz v0, :cond_0

    iget-object p3, p2, Lf67/x;->CM:Ljava/lang/Object;

    check-cast p3, Lp70/b7;

    iget-object v7, p2, Lf67/x;->CL:Ljava/lang/Object;

    check-cast v7, Lg29/j;

    iget-object v0, p2, Lf67/x;->CK:Ljava/lang/Object;

    move-object p1, v0

    check-cast p1, Lp70/n;

    check-cast p1, Lp69/j;

    iget-object v4, p2, Lf67/x;->CJ:Ljava/lang/Object;

    check-cast v4, Lh34/cp;

    goto :goto_0

    :cond_0
    iget-object v0, v6, Lh34/cr;->B:Ljava/lang/String;

    invoke-static {v0}, Ld03/b7;->F(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_1

    const-string v2, "issued/artifact-download"

    :cond_1
    iget-object v0, v6, Lh34/cr;->B:Ljava/lang/String;

    invoke-static {v2, v0}, Lcom/anthropic/claude/filedownload/c;->J(Ljava/lang/String;Ljava/lang/String;)Li22/n;

    move-result-object v0

    if-nez v0, :cond_2

    new-instance v0, Lh34/dp;

    move-object/from16 v1, p7

    invoke-direct {v0, v1, p4, p6}, Lh34/dp;-><init>(Lh34/bn;Lc72/bv;I)V

    return-object v0

    :cond_2
    iget-object p3, p3, Lh34/fc;->B:Lh34/f7;

    iget-object v0, p3, Lh34/f7;->B:Lg21/k;

    sget-object v3, Lh34/g1;->C:Lh34/g1;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lh34/g1;->K()Lg21/n;

    move-result-object v3

    invoke-static {v0, v3}, Lg21/p;->P(Lg21/r;Lg21/b1;)Lg21/m;

    move-result-object v0

    const/4 v5, 0x1

    if-eqz v0, :cond_3

    iget-object v0, v0, Lg21/m;->C:Lc78/cv;

    invoke-virtual {v0}, Lc78/cv;->C()Z

    move-result v5

    :cond_3
    iget-object v0, v8, Lh34/dh;->B:Lf62/c2;

    invoke-virtual {v0}, Lf62/c2;->invoke()Ljava/lang/Object;

    move-result-object v7

    move-object v0, v7

    check-cast v0, Lg29/j;

    invoke-interface {v0}, Lg29/j;->J4()Z

    move-result v0

    if-eqz v0, :cond_4

    const/4 v7, 0x0

    :cond_4
    check-cast v7, Lg29/j;

    new-instance p3, Lp70/b7;

    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/anthropic/claude/filedownload/b;

    move-object v3, v6

    move-object v6, p3

    invoke-direct/range {v0 .. v10}, Lcom/anthropic/claude/filedownload/b;-><init>(Li22/k;Ljava/lang/String;Lh34/cr;Lh34/cp;ZLp70/b7;Lg29/j;Lh34/dh;Lh24/ch;Lp69/j;)V

    iput-object v4, p2, Lf67/x;->CJ:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Lp70/n;

    iput-object v1, p2, Lf67/x;->CK:Ljava/lang/Object;

    iput-object v7, p2, Lf67/x;->CL:Ljava/lang/Object;

    iput-object p3, p2, Lf67/x;->CM:Ljava/lang/Object;

    const/4 v1, 0x1

    iput-boolean v1, p2, Lf67/x;->CH:Z

    invoke-static {v0, p2}, Lp90/b9;->T(Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_5

    return-object v0

    :cond_5
    :goto_0
    check-cast v3, Ld27/g;

    iget-object v6, p3, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v6, Lc72/bv;

    const/4 v2, 0x1

    if-eqz v7, :cond_6

    invoke-interface {v7}, Lg29/j;->J4()Z

    move-result v0

    const/4 v7, 0x1

    if-eq v0, v2, :cond_7

    :cond_6
    const/4 v7, 0x0

    :cond_7
    if-eqz v3, :cond_1e

    instance-of v0, v3, Ld27/f;

    if-eqz v0, :cond_e

    check-cast v3, Ld27/f;

    iget-object v3, v3, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v3, Lh34/dn;

    sget-object v0, Lh34/dm;->CH:Lh34/dm;

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    new-instance v0, Lh34/dp;

    sget-object v1, Lh34/bn;->CP:Lh34/bn;

    invoke-direct {v0, v1, p4, p6}, Lh34/dp;-><init>(Lh34/bn;Lc72/bv;I)V

    return-object v0

    :cond_8
    sget-object v0, Lh34/dl;->CH:Lh34/dl;

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_d

    sget-object v0, Lh34/dk;->CH:Lh34/dk;

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_d

    instance-of v0, v3, Lh34/dj;

    if-eqz v0, :cond_c

    move-object v0, v3

    check-cast v0, Lh34/dj;

    iget-object v0, v0, Lh34/dj;->B:Li22/t;

    if-eqz v0, :cond_b

    instance-of v1, v0, Li22/r;

    if-eqz v1, :cond_9

    check-cast v0, Li22/r;

    iget-object v0, v0, Li22/r;->JX:Ljava/io/IOException;

    const-string v1, "writing the file to app storage failed"

    invoke-interface {p1, v1, v0}, Lp69/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, Lh34/dp;

    invoke-static {v0}, Lh34/j1;->B9(Ljava/lang/Throwable;)Lh34/bn;

    move-result-object v0

    invoke-direct {v1, v0, p4, p6}, Lh34/dp;-><init>(Lh34/bn;Lc72/bv;I)V

    return-object v1

    :cond_9
    :try_start_0
    check-cast v3, Lh34/dj;

    iget-object v0, v3, Lh34/dj;->C:Ljava/lang/String;

    if-eqz v0, :cond_a

    invoke-virtual {v4, v0}, Lh34/cp;->T(Ljava/lang/String;)Lh34/cp;

    move-result-object v4
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    goto :goto_2

    :cond_a
    :goto_1
    :try_start_1
    new-instance v0, Lh34/dq;

    invoke-direct {v0, v4}, Lh34/dq;-><init>(Lh34/cp;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    return-object v0

    :goto_2
    const-string v1, "naming the file in app storage failed"

    invoke-interface {p1, v1, v0}, Lp69/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, Lh34/dp;

    invoke-static {v0}, Lh34/j1;->B9(Ljava/lang/Throwable;)Lh34/bn;

    move-result-object v0

    invoke-direct {v1, v0, p4, p6}, Lh34/dp;-><init>(Lh34/bn;Lc72/bv;I)V

    return-object v1

    :cond_b
    invoke-static {}, Lo80/k;->X()V

    return-object p4

    :cond_c
    invoke-static {}, Lo80/k;->X()V

    return-object p4

    :cond_d
    new-instance v0, Lh34/dp;

    sget-object v1, Lh34/bn;->CH:Lh34/bn;

    invoke-direct {v0, v1, p4, p6}, Lh34/dp;-><init>(Lh34/bn;Lc72/bv;I)V

    return-object v0

    :cond_e
    instance-of v0, v3, Ld27/b;

    if-eqz v0, :cond_12

    new-instance v5, Lh34/dp;

    check-cast v3, Ld27/b;

    iget v3, v3, Ld27/b;->CF:I

    invoke-static {v3}, Lh34/j1;->G(I)Lh34/bn;

    move-result-object v6

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    sget-object v0, Lh34/f9;->B:Lp76/n;

    iget v1, v0, Lp76/l;->CF:I

    iget v0, v0, Lp76/l;->CG:I

    if-gt v3, v0, :cond_f

    if-le v1, v3, :cond_10

    :cond_f
    const/4 v4, 0x0

    :cond_10
    const/4 v0, 0x0

    if-eqz v4, :cond_11

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v0

    invoke-static {v0}, Lh34/f9;->G(I)Lc72/bv;

    move-result-object v0

    :cond_11
    const/16 v1, 0xc

    invoke-direct {v5, v6, v0, v1}, Lh34/dp;-><init>(Lh34/bn;Lc72/bv;I)V

    return-object v5

    :cond_12
    move-object v4, v3

    check-cast v4, Ld27/c;

    iget-object v5, v4, Ld27/c;->B:Ljava/lang/Throwable;

    instance-of v0, v5, Lcom/anthropic/claude/filedownload/NoAnswerException;

    if-eqz v0, :cond_13

    sget-object p7, Lh34/bn;->CL:Lh34/bn;

    goto :goto_3

    :cond_13
    invoke-static {v5}, Lg59/q;->J(Ljava/lang/Throwable;)Z

    move-result v0

    if-nez v0, :cond_14

    const-string v0, "fetch failed"

    iget-object v1, v4, Ld27/c;->B:Ljava/lang/Throwable;

    invoke-interface {p1, v0, v1}, Lp69/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_14
    iget-object v5, v4, Ld27/c;->B:Ljava/lang/Throwable;

    instance-of v0, v5, Ljava/io/IOException;

    if-eqz v0, :cond_15

    sget-object p7, Lh34/bn;->CK:Lh34/bn;

    :cond_15
    :goto_3
    sget-object v0, Lh34/f9;->B:Lp76/n;

    sget-object v0, Lg59/q;->B:Lp51/p;

    instance-of v0, v5, Lcom/anthropic/claude/core/telemetry/ClaudeRegionUnavailableException;

    const/4 v1, 0x0

    if-eqz v0, :cond_16

    new-instance v1, Lc72/bv;

    invoke-direct {v1, v5}, Lc72/bv;-><init>(Ljava/lang/Throwable;)V

    :cond_16
    if-nez v1, :cond_17

    iget-object v0, v4, Ld27/c;->B:Ljava/lang/Throwable;

    instance-of v0, v0, Lcom/anthropic/claude/filedownload/NoAnswerException;

    if-eqz v0, :cond_18

    const/4 v6, 0x0

    goto :goto_4

    :cond_17
    move-object v6, v1

    :cond_18
    :goto_4
    invoke-static {v4}, Ld27/n;->Q(Ld27/d;)Z

    move-result v0

    if-eqz v0, :cond_19

    sget-object v5, Lk42/n;->CH:Lk42/n;

    goto :goto_5

    :cond_19
    invoke-static {v4}, Ld27/n;->J(Ld27/d;)Z

    move-result v0

    const/4 v5, 0x0

    if-eqz v0, :cond_1a

    if-nez v7, :cond_1b

    sget-object v5, Lk42/k;->CH:Lk42/k;

    goto :goto_5

    :cond_1a
    iget-object v0, v4, Ld27/c;->B:Ljava/lang/Throwable;

    invoke-static {v0}, Lg59/q;->G(Ljava/lang/Throwable;)Z

    move-result v0

    if-eqz v0, :cond_1b

    new-instance v5, Lk42/r;

    invoke-direct {v5, v2, p4, v2}, Lk42/r;-><init>(IZZ)V

    :cond_1b
    :goto_5
    if-eqz v7, :cond_1c

    instance-of v0, v3, Ld27/c;

    if-eqz v0, :cond_1c

    check-cast v3, Ld27/c;

    iget-object v0, v3, Ld27/c;->B:Ljava/lang/Throwable;

    invoke-static {v0}, Lg59/r;->G(Ljava/lang/Throwable;)Z

    move-result v0

    if-eqz v0, :cond_1c

    iget-object v0, v3, Ld27/c;->B:Ljava/lang/Throwable;

    invoke-static {v0}, Lg59/q;->G(Ljava/lang/Throwable;)Z

    move-result v0

    if-nez v0, :cond_1c

    iget-object v0, v4, Ld27/c;->B:Ljava/lang/Throwable;

    instance-of v0, v0, Lcom/anthropic/claude/filedownload/NoAnswerException;

    const/4 v1, 0x1

    if-eqz v0, :cond_1d

    :cond_1c
    const/4 v1, 0x0

    :cond_1d
    new-instance v0, Lh34/dp;

    move-object/from16 v2, p7

    invoke-direct {v0, v2, v6, v5, v1}, Lh34/dp;-><init>(Lh34/bn;Lc72/bv;Lk42/t;Z)V

    return-object v0

    :cond_1e
    invoke-static {}, Lo80/k;->X()V

    return-object p4
.end method

.method public static final C(Li22/k;Lh34/cr;Lh34/cp;Lh34/fc;Lh34/dh;Lp69/j;Lh24/ch;Lp58/f;)Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, Lf67/x;

    .line 2
    .line 3
    const/4 v1, 0x7

    .line 4
    invoke-direct {v0, p7, v1}, Lf67/x;-><init>(Lp58/f;B)V

    .line 5
    .line 6
    .line 7
    move-object p7, v0

    .line 8
    invoke-static/range {p0 .. p7}, Lcom/anthropic/claude/filedownload/c;->B(Li22/k;Lh34/cr;Lh34/cp;Lh34/fc;Lh34/dh;Lp69/j;Lh24/ch;Lf67/x;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public static synthetic D(Li22/k;Lh34/cr;Lh34/cp;Lh34/fc;Lh34/dh;Lf34/tv;Lp58/f;)Ljava/lang/Object;
    .locals 2

    move-object v1, p0

    move-object p0, p1

    move-object p1, p2

    move-object p2, p3

    move-object p3, p4

    move-object p4, p5

    const/4 p5, 0x0

    invoke-static/range {v1 .. v8}, Lcom/anthropic/claude/filedownload/c;->C(Li22/k;Lh34/cr;Lh34/cp;Lh34/fc;Lh34/dh;Lp69/j;Lh24/ch;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public static F(Li22/k;Ljava/lang/String;Ljava/lang/String;Lh34/gf;Ljava/lang/String;Lh34/jm;Lg78/d;Lg06/b;)Ljava/lang/Object;
    .locals 9

    move-object v4, p2

    move-object v5, p3

    move-object v7, p4

    move-object/from16 p3, p7

    iget-object v3, p3, Lg06/b;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v1, p3, Lg06/b;->CH:B

    sget-object p2, Lp59/b;->CF:Lp59/b;

    const/4 p4, 0x1

    if-eqz v1, :cond_1

    iget-object v0, p3, Lg06/b;->CK:Ljava/lang/Object;

    check-cast v0, Lh34/fl;

    if-eq v1, p4, :cond_0

    iget-object p5, p3, Lg06/b;->CJ:Ljava/lang/Object;

    check-cast p5, Lh34/jm;

    goto :goto_0

    :cond_0
    iget-object p5, p3, Lg06/b;->CJ:Ljava/lang/Object;

    check-cast p5, Lh34/jm;

    goto :goto_1

    :cond_1
    new-instance v0, Lh34/fl;

    invoke-interface/range {p7 .. p7}, Lp58/f;->getContext()Lp58/k;

    move-result-object v1

    invoke-static {v1}, Lp90/b9;->B5(Lp58/k;)Lp90/c7;

    move-result-object v6

    move-object v1, p0

    move-object v2, p1

    move-object v3, v4

    move-object v4, v5

    move-object v5, v7

    move-object p0, p6

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/16 p1, 0xc0

    invoke-direct/range {v0 .. v10}, Lh34/fl;-><init>(Li22/k;Ljava/lang/String;Ljava/lang/String;Lh34/j2;Ljava/lang/String;Lp90/c7;ZLd54/j7;Lp69/j;I)V

    :cond_2
    :goto_0
    iput-object p5, p3, Lg06/b;->CJ:Ljava/lang/Object;

    iput-object v0, p3, Lg06/b;->CK:Ljava/lang/Object;

    iput-byte p4, p3, Lg06/b;->CH:B

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lh16/bc_;

    const/16 v2, 0x9

    invoke-direct {v1, v0, p3, v2}, Lh16/bc_;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v0, v1}, Lh34/fl;->B(Lh16/bc_;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, p2, :cond_7

    :goto_1
    check-cast v3, Ld27/g;

    instance-of v1, v3, Ld27/d;

    if-eqz v1, :cond_8

    move-object v4, v3

    check-cast v4, Ld27/d;

    iget-object v5, p5, Lh34/jm;->C:Lh34/fb;

    new-instance v1, Lh30/n;

    const/16 v2, 0x8

    invoke-direct {v1, v0, p5, v2}, Lh30/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v4, v1}, Ld27/n;->R(Ld27/d;Lp69/g;)Z

    move-result v1

    if-nez v1, :cond_3

    invoke-static {v4}, Lcom/anthropic/claude/filedownload/c;->H(Ld27/g;)Z

    move-result v1

    if-eqz v1, :cond_8

    :cond_3
    iget-object v1, v0, Lh34/fl;->F:Lh34/j2;

    invoke-interface {v1}, Lh34/j2;->H()J

    move-result-wide v1

    iput-wide v1, p5, Lh34/jm;->J:J

    iget-wide v6, p5, Lh34/jm;->K:J

    cmp-long v6, v1, v6

    const/4 v7, 0x0

    if-lez v6, :cond_4

    iput-wide v1, p5, Lh34/jm;->K:J

    iput v7, p5, Lh34/jm;->H:I

    invoke-virtual {v5}, Lh34/fb;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v1

    iput-wide v1, p5, Lh34/jm;->L:J

    :cond_4
    iget-boolean v6, p5, Lh34/jm;->M:Z

    if-nez v6, :cond_5

    iget v1, p5, Lh34/jm;->H:I

    add-int/2addr v1, p4

    iput v1, p5, Lh34/jm;->H:I

    :cond_5
    iget v1, p5, Lh34/jm;->H:I

    const/4 v2, 0x3

    if-gt v1, v2, :cond_8

    if-eqz v6, :cond_6

    invoke-virtual {v5}, Lh34/fb;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v1

    iget-wide v5, p5, Lh34/jm;->L:J

    sub-long/2addr v1, v5

    sget-wide v5, Lcom/anthropic/claude/filedownload/c;->B:J

    invoke-static {v5, v6}, Lp80/j;->P(J)J

    move-result-wide v5

    cmp-long v1, v1, v5

    if-gez v1, :cond_8

    :cond_6
    iput-object p5, p3, Lg06/b;->CJ:Ljava/lang/Object;

    iput-object v0, p3, Lg06/b;->CK:Ljava/lang/Object;

    const/4 v1, 0x2

    iput-byte v1, p3, Lg06/b;->CH:B

    new-instance v1, Lh34/jl;

    invoke-direct {v1, p5, p3, v7}, Lh34/jl;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p5, v0, v4, v1}, Lh34/jm;->C(Lh34/fl;Ld27/d;Lh34/jl;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, p2, :cond_2

    :cond_7
    return-object p2

    :cond_8
    new-instance v1, Lh34/jk;

    iget v2, p5, Lh34/jm;->G:I

    iget-boolean v0, v0, Lh34/fl;->P:Z

    invoke-direct {v1, v3, v2, v0}, Lh34/jk;-><init>(Ld27/g;IZ)V

    return-object v1
.end method

.method public static final G(Li22/bl;)Z
    .locals 2

    const-string v0, "Content-Encoding"

    invoke-interface {p0, v0}, Li22/bm;->D(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-static {p0}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    :cond_0
    const/4 v1, 0x1

    :cond_1
    xor-int/lit8 v0, v1, 0x1

    return v0
.end method

.method public static final H(Ld27/g;)Z
    .locals 2

    instance-of v0, p0, Ld27/b;

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, Ld27/b;

    iget v0, v0, Ld27/b;->CF:I

    const/16 v1, 0x1a0

    if-eq v0, v1, :cond_1

    :cond_0
    instance-of v0, p0, Ld27/f;

    if-eqz v0, :cond_2

    check-cast p0, Ld27/f;

    iget-object v0, p0, Ld27/f;->CG:Ljava/lang/Object;

    sget-object v1, Lh34/dl;->CH:Lh34/dl;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    :cond_1
    const/4 v0, 0x1

    return v0

    :cond_2
    const/4 v0, 0x0

    return v0
.end method

.method public static final J(Ljava/lang/String;Ljava/lang/String;)Li22/n;
    .locals 3

    const/4 v1, 0x0

    :try_start_0
    sget-object v0, Li22/bh;->CF:Li22/bh;

    new-instance v2, Li22/m;

    invoke-direct {v2, v0, p0}, Li22/m;-><init>(Li22/bh;Ljava/lang/String;)V

    iput-object p1, v2, Li22/m;->D:Ljava/lang/String;

    iput-boolean v1, v2, Li22/m;->Q:Z

    invoke-virtual {v2}, Li22/m;->C()Li22/n;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    return-object v1
.end method

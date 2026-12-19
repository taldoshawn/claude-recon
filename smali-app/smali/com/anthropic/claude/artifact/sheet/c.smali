.class public final Lcom/anthropic/claude/artifact/sheet/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final G:Lq41/b7;

.field public static final H:J


# instance fields
.field public final B:Lg25/m;

.field public final C:Lg62/c;

.field public final D:Lg73/b;

.field public final F:Lg33/n;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, Lq41/w;->CF:Lq41/b7;

    sput-object v0, Lcom/anthropic/claude/artifact/sheet/c;->G:Lq41/b7;

    sget-object v0, Lp80/j;->CG:Lp80/h;

    sget-object v0, Lp80/m;->CM:Lp80/m;

    const/16 v1, 0x18

    invoke-static {v1, v0}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/artifact/sheet/c;->H:J

    return-void
.end method

.method public constructor <init>(Lg25/m;Lg62/c;Lg73/b;Lg33/n;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/artifact/sheet/c;->B:Lg25/m;

    iput-object p2, p0, Lcom/anthropic/claude/artifact/sheet/c;->C:Lg62/c;

    iput-object p3, p0, Lcom/anthropic/claude/artifact/sheet/c;->D:Lg73/b;

    iput-object p4, p0, Lcom/anthropic/claude/artifact/sheet/c;->F:Lg33/n;

    return-void
.end method

.method public static C(Lq41/bf;Lq41/bf;)Z
    .locals 10

    const/4 v7, 0x0

    :try_start_0
    sget-object v3, Lcom/anthropic/claude/artifact/sheet/c;->G:Lq41/b7;

    invoke-virtual {v3, p0}, Lq41/w;->BM(Lq41/bf;)Lq41/v;

    move-result-object v0

    const-wide/16 v4, 0x0

    if-eqz v0, :cond_0

    iget-object v0, v0, Lq41/v;->F:Ljava/lang/Long;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    :cond_0
    invoke-virtual {v3, p1}, Lq41/w;->BM(Lq41/bf;)Lq41/v;

    move-result-object v0

    const-wide/16 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v0, v0, Lq41/v;->F:Ljava/lang/Long;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    :cond_1
    cmp-long v0, v4, v1

    if-nez v0, :cond_7

    invoke-virtual {v3, p0}, Lq41/w;->BX(Lq41/bf;)Lq41/bq;

    move-result-object v0

    new-instance p0, Lq41/bj;

    invoke-direct {p0, v0}, Lq41/bj;-><init>(Lq41/bq;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    invoke-virtual {v3, p1}, Lq41/w;->BX(Lq41/bf;)Lq41/bq;

    move-result-object v0

    new-instance p1, Lq41/bj;

    invoke-direct {p1, v0}, Lq41/bj;-><init>(Lq41/bq;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    :try_start_2
    invoke-static {v4, v5}, Lp76/v;->Z(J)Lp76/r;

    move-result-object v0

    const-wide/32 v8, 0x10000

    invoke-static {v0, v8, v9}, Lp76/v;->W(Lp76/p;J)Lp76/p;

    move-result-object v3

    instance-of v0, v3, Ljava/util/Collection;

    const/4 v6, 0x1

    if-eqz v0, :cond_2

    move-object v0, v3

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_0

    :catchall_0
    move-exception v3

    goto :goto_1

    :cond_2
    invoke-virtual {v3}, Lp76/p;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_3
    move-object v0, v3

    check-cast v0, Lp76/q;

    invoke-virtual {v0}, Lp76/q;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    move-object v0, v3

    check-cast v0, Lp76/q;

    invoke-virtual {v0}, Lp76/q;->nextLong()J

    move-result-wide v0

    sub-long v0, v4, v0

    invoke-static {v0, v1, v8, v9}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Lq41/bj;->DM(J)Lq41/p;

    move-result-object v2

    invoke-virtual {p1, v0, v1}, Lq41/bj;->DM(J)Lq41/p;

    move-result-object v0

    invoke-virtual {v2, v0}, Lq41/p;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    const/4 v6, 0x0

    :cond_4
    :goto_0
    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    invoke-virtual {p1}, Lq41/bj;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    const/4 v3, 0x0

    goto :goto_3

    :catchall_1
    move-exception v3

    goto :goto_3

    :goto_1
    :try_start_4
    invoke-virtual {p1}, Lq41/bj;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    goto :goto_2

    :catchall_2
    move-exception v0

    :try_start_5
    invoke-static {v3, v0}, Ll58/b;->C(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :goto_2
    const/4 v4, 0x0

    :goto_3
    if-nez v3, :cond_5

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    :try_start_6
    invoke-virtual {p0}, Lq41/bj;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    const/4 v3, 0x0

    goto :goto_5

    :catchall_3
    move-exception v3

    goto :goto_5

    :catchall_4
    move-exception v3

    goto :goto_4

    :cond_5
    :try_start_7
    throw v3
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    :goto_4
    const/4 v4, 0x0

    :try_start_8
    invoke-virtual {p0}, Lq41/bj;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    goto :goto_5

    :catchall_5
    move-exception v0

    :try_start_9
    invoke-static {v3, v0}, Ll58/b;->C(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :goto_5
    if-nez v3, :cond_6

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_7

    const/4 v7, 0x1

    goto :goto_6

    :cond_6
    throw v3
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_0

    :catch_0
    :cond_7
    :goto_6
    return v7
.end method

.method public static F(Lcom/anthropic/claude/artifact/sheet/c;Ljava/lang/String;Lq41/n;JLd77/g;I)Lq41/bf;
    .locals 9

    and-int/lit8 v0, p6, 0x8

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    const/4 v2, 0x1

    :cond_0
    and-int/lit8 v0, p6, 0x10

    if-eqz v0, :cond_1

    new-instance p5, Ld72/px;

    const/16 v0, 0x10

    invoke-direct {p5, v0}, Ld72/px;-><init>(B)V

    :cond_1
    const-string p6, "Could not save a large HTML file: "

    iget-object v4, p0, Lcom/anthropic/claude/artifact/sheet/c;->F:Lg33/n;

    invoke-interface {v4}, Lg33/n;->D()Z

    move-result v0

    const-string v5, "This account\'s sign-out has begun"

    if-nez v0, :cond_c

    invoke-virtual {p0}, Lcom/anthropic/claude/artifact/sheet/c;->D()V

    iget-object v0, p0, Lcom/anthropic/claude/artifact/sheet/c;->B:Lg25/m;

    const-string v1, "large_html"

    invoke-virtual {v0, v1}, Lg25/m;->B(Ljava/lang/String;)Lq41/bf;

    move-result-object v0

    iget-object p0, p0, Lcom/anthropic/claude/artifact/sheet/c;->D:Lg73/b;

    invoke-virtual {p0}, Lg73/b;->B()Lp82/c;

    move-result-object v1

    invoke-virtual {v1}, Lp82/c;->D()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lq41/bf;->L(Ljava/lang/String;)Lq41/bf;

    move-result-object v6

    invoke-static {p1}, Lg25/b3;->M(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_4

    invoke-virtual {v6, v3}, Lq41/bf;->L(Ljava/lang/String;)Lq41/bf;

    move-result-object v0

    invoke-virtual {v0}, Lq41/bf;->J()Lq41/bf;

    move-result-object v0

    invoke-static {v0, v6}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {v6, v3}, Lq41/bf;->L(Ljava/lang/String;)Lq41/bf;

    move-result-object v0

    invoke-virtual {v0}, Lq41/bf;->D()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    :cond_2
    const/4 v3, 0x0

    :cond_3
    if-nez v3, :cond_5

    :cond_4
    const-string v3, "file.html"

    :cond_5
    const-string v0, ".part"

    invoke-virtual {v3, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v6, v0}, Lq41/bf;->L(Ljava/lang/String;)Lq41/bf;

    move-result-object v7

    invoke-virtual {v6, v3}, Lq41/bf;->L(Ljava/lang/String;)Lq41/bf;

    move-result-object v8

    :try_start_0
    new-instance v3, Ld38/x;

    const/16 v0, 0xf

    invoke-direct {v3, v6, v2, v7, v0}, Ld38/x;-><init>(Ljava/lang/Object;ZLjava/lang/Object;B)V

    new-instance v0, Ld55/lg;

    const/4 v1, 0x5

    invoke-direct {v0, p5, v1}, Ld55/lg;-><init>(Lp69/b;B)V

    invoke-static {p2, v3, p3, p4, v0}, Lh02/bn;->Z(Lq41/n;Lp69/b;JLp69/g;)Li22/t;

    move-result-object p2

    instance-of v0, p2, Li22/s;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_6

    :try_start_1
    sget-object v0, Lcom/anthropic/claude/artifact/sheet/c;->G:Lq41/b7;

    invoke-virtual {v0, v7, v8}, Lq41/w;->F(Lq41/bf;Lq41/bf;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const/4 v7, 0x1

    goto :goto_0

    :catch_0
    :cond_6
    const/4 v7, 0x0

    :goto_0
    :try_start_2
    invoke-interface {v4}, Lg33/n;->D()Z

    move-result v0

    if-nez v0, :cond_b

    instance-of v1, p2, Li22/r;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    sget-object v0, Lg59/z;->CG:Lg59/z;

    const/4 v2, 0x0

    if-eqz v1, :cond_7

    move-object v1, p2

    :try_start_3
    check-cast v1, Li22/r;

    invoke-virtual {v1}, Li22/r;->B38()Ljava/io/IOException;

    move-result-object v1

    instance-of v1, v1, Lcom/anthropic/claude/networking/http/BodyOverLimit;

    if-nez v1, :cond_7

    move-object v1, p2

    check-cast v1, Li22/r;

    invoke-virtual {v1}, Li22/r;->B38()Ljava/io/IOException;

    move-result-object v1

    instance-of v1, v1, Lcom/anthropic/claude/artifact/sheet/LargeHtmlFileStore$NotText;

    if-nez v1, :cond_7

    new-instance v3, Lcom/anthropic/claude/core/telemetry/SilentException;

    move-object v1, p2

    check-cast v1, Li22/r;

    invoke-virtual {v1}, Li22/r;->B38()Ljava/io/IOException;

    move-result-object v1

    invoke-static {v1}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p6, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v3, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    const/4 v1, 0x6

    invoke-static {v3, v0, v2, v1}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_7
    :goto_1
    instance-of v1, p2, Li22/s;

    if-eqz v1, :cond_8

    if-nez v7, :cond_8

    sget-object v1, Lg59/b1;->B:Lg59/b1;

    const-string v1, "Could not rename a saved large HTML file"

    new-array v2, v2, [Lg59/b2;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0x38

    invoke-static/range {v0 .. v5}, Lg59/b1;->K(Lg59/z;Ljava/lang/String;[Lg59/b2;Ljava/lang/Enum;Ljava/util/List;I)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :cond_8
    if-nez v7, :cond_9

    const/4 v8, 0x0

    :cond_9
    if-nez v7, :cond_a

    invoke-static {v6}, Lg25/b2;->M(Lq41/bf;)Z

    :cond_a
    return-object v8

    :cond_b
    :try_start_4
    new-instance v0, Ljava/util/concurrent/CancellationException;

    invoke-direct {v0, v5}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :goto_2
    invoke-static {v6}, Lg25/b2;->M(Lq41/bf;)Z

    throw v0

    :cond_c
    invoke-static {v5}, Lm00/d;->J(Ljava/lang/String;)V

    const/4 v0, 0x0

    return-object v0
.end method


# virtual methods
.method public final B(Lq41/bf;)V
    .locals 3

    invoke-virtual {p1}, Lq41/bf;->J()Lq41/bf;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Lq41/bf;->J()Lq41/bf;

    move-result-object v0

    const-string v1, "large_html"

    iget-object p0, p0, Lcom/anthropic/claude/artifact/sheet/c;->B:Lg25/m;

    invoke-virtual {p0, v1}, Lg25/m;->C(Ljava/lang/String;)Lq41/bf;

    move-result-object v1

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v2, 0x0

    :cond_0
    if-eqz v2, :cond_1

    invoke-static {v2}, Lg25/b2;->M(Lq41/bf;)Z

    :cond_1
    return-void
.end method

.method public final D()V
    .locals 11

    iget-object v0, p0, Lcom/anthropic/claude/artifact/sheet/c;->C:Lg62/c;

    invoke-interface {v0}, Lg62/c;->D()J

    move-result-wide v8

    sget-wide v0, Lcom/anthropic/claude/artifact/sheet/c;->H:J

    invoke-static {v0, v1}, Lp80/j;->P(J)J

    move-result-wide v0

    sub-long/2addr v8, v0

    const-string v0, "large_html"

    iget-object p0, p0, Lcom/anthropic/claude/artifact/sheet/c;->B:Lg25/m;

    invoke-virtual {p0, v0}, Lg25/m;->C(Ljava/lang/String;)Lq41/bf;

    move-result-object v5

    sget-object v6, Lcom/anthropic/claude/artifact/sheet/c;->G:Lq41/b7;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    invoke-static {v5, v0}, Lq41/b7;->C3(Lq41/bf;Z)Ljava/util/ArrayList;

    move-result-object v4

    if-eqz v4, :cond_3

    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v10

    const/4 v3, 0x0

    :cond_0
    :goto_0
    if-ge v3, v10, :cond_2

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    add-int/lit8 v3, v3, 0x1

    move-object v0, v7

    check-cast v0, Lq41/bf;

    invoke-virtual {v0}, Lq41/bf;->J()Lq41/bf;

    move-result-object v1

    invoke-static {v1, v5}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v6, v0}, Lq41/w;->BM(Lq41/bf;)Lq41/v;

    move-result-object v0

    const-wide/16 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v0, v0, Lq41/v;->H:Ljava/lang/Long;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    :cond_1
    cmp-long v0, v1, v8

    if-gez v0, :cond_0

    invoke-virtual {p0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v3

    const/4 v0, 0x0

    :goto_1
    if-ge v0, v3, :cond_3

    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    add-int/lit8 v0, v0, 0x1

    check-cast v1, Lq41/bf;

    invoke-static {v1}, Lg25/b2;->M(Lq41/bf;)Z

    goto :goto_1

    :cond_3
    return-void
.end method

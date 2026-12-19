.class public final Lcom/anthropic/claude/chat/input/images/f;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final B:Le39/b;

.field public final C:Le38/fk;

.field public final D:Lg12/j;

.field public final F:Le39/t;


# direct methods
.method public constructor <init>(Le39/b;Le38/fk;Lg12/j;Le39/t;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/input/images/f;->B:Le39/b;

    iput-object p2, p0, Lcom/anthropic/claude/chat/input/images/f;->C:Le38/fk;

    iput-object p3, p0, Lcom/anthropic/claude/chat/input/images/f;->D:Lg12/j;

    iput-object p4, p0, Lcom/anthropic/claude/chat/input/images/f;->F:Le39/t;

    return-void
.end method

.method public static C(Le38/d7;Le39/bf;)Z
    .locals 4

    invoke-virtual {p1}, Le39/bf;->BT()I

    move-result v0

    const/16 v1, 0x1f40

    if-gt v0, v1, :cond_1

    invoke-virtual {p1}, Le39/bf;->B4()I

    move-result p1

    if-gt p1, v1, :cond_1

    invoke-virtual {p0}, Le38/d7;->B44()Ljava/lang/Long;

    move-result-object p0

    const-wide v0, 0x7fffffffffffffffL

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    :cond_0
    const-wide/32 v2, 0xa00000

    cmp-long v0, v0, v2

    if-gtz v0, :cond_1

    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method


# virtual methods
.method public final B(Le38/d7;Le39/bf;Le39/b3;Le38/f9;Lp69/g;Ld51/bb;)Ljava/lang/Object;
    .locals 10

    move-object v2, p5

    move-object v8, p3

    move-object v9, p4

    move-object/from16 p3, p6

    iget-object v3, p3, Ld51/bb;->CG:Ljava/lang/Object;

    iget-byte v0, p3, Ld51/bb;->CH:B

    sget-object p6, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x1

    const/4 p4, 0x0

    if-eqz v0, :cond_1

    iget-object v2, p3, Ld51/bb;->CN:Ljava/lang/Object;

    check-cast v2, Lp69/g;

    if-eq v0, v1, :cond_0

    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Lcom/anthropic/claude/chat/input/images/WebPImageCompressor$StagedWriteFailed; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_0

    return-object v3

    :catch_0
    move-exception v1

    goto/16 :goto_1

    :catch_1
    move-exception v0

    goto/16 :goto_2

    :cond_0
    iget-object v9, p3, Ld51/bb;->CM:Ljava/lang/Object;

    check-cast v9, Le38/f9;

    iget-object v8, p3, Ld51/bb;->CL:Ljava/lang/Object;

    check-cast v8, Le39/b3;

    iget-object p2, p3, Ld51/bb;->CK:Ljava/lang/Object;

    check-cast p2, Le39/bf;

    iget-object p1, p3, Ld51/bb;->CJ:Ljava/lang/Object;

    check-cast p1, Le38/d7;

    :try_start_1
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Lcom/anthropic/claude/chat/input/images/WebPImageCompressor$StagedWriteFailed; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/OutOfMemoryError; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :cond_1
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    :try_start_2
    iget-object v0, p0, Lcom/anthropic/claude/chat/input/images/f;->D:Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v4

    new-instance v3, Le32/c8;

    const/16 v0, 0xe

    invoke-direct {v3, p0, p1, v0}, Le32/c8;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object p1, p3, Ld51/bb;->CJ:Ljava/lang/Object;

    iput-object p2, p3, Ld51/bb;->CK:Ljava/lang/Object;

    iput-object v8, p3, Ld51/bb;->CL:Ljava/lang/Object;

    iput-object v9, p3, Ld51/bb;->CM:Ljava/lang/Object;

    iput-object v2, p3, Ld51/bb;->CN:Ljava/lang/Object;

    iput-byte v1, p3, Ld51/bb;->CH:B

    invoke-static {v4, v3, p3}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v0, p6

    if-eq v3, v0, :cond_6

    :goto_0
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_2

    if-nez v3, :cond_2

    invoke-static {p1, p2}, Lcom/anthropic/claude/chat/input/images/f;->C(Le38/d7;Le39/bf;)Z

    move-result v0
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Lcom/anthropic/claude/chat/input/images/WebPImageCompressor$StagedWriteFailed; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/OutOfMemoryError; {:try_start_2 .. :try_end_2} :catch_0

    if-eqz v0, :cond_2

    return-object p4

    :cond_2
    :try_start_3
    invoke-virtual {p2}, Le39/bf;->BT()I

    move-result v0

    invoke-virtual {p2}, Le39/bf;->B4()I

    move-result v1

    invoke-static {v0, v1}, Le39/f;->F(II)I

    move-result v5

    invoke-virtual {p1}, Le38/d7;->B42()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lg25/bd;->C(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x1

    if-nez v3, :cond_3

    sget-object v0, Le39/v;->C:Ljava/util/Set;

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0, v6}, Lp52/b2;->BQ(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    const/4 v7, 0x0

    :cond_3
    const/4 v0, 0x0

    if-nez v7, :cond_4

    move-object v0, v8

    :cond_4
    const/4 v4, 0x0

    if-eqz v0, :cond_5

    invoke-static {v0, p2, v5}, Le39/f;->K(Le39/b3;Le39/bf;I)Lb19/bd;

    move-result-object v4

    :cond_5
    sget-object v0, Lc72/bm;->CK:Lc72/bm;

    invoke-interface {v2, v0}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p2, p0, Lcom/anthropic/claude/chat/input/images/f;->F:Le39/t;

    new-instance v0, Le39/bv;

    move-object v1, v2

    move-object v2, p0

    move p0, v3

    move-object v3, p1

    const/4 p1, 0x0

    invoke-direct/range {v0 .. v11}, Le39/bv;-><init>(Lp69/g;Lcom/anthropic/claude/chat/input/images/f;Le38/d7;Lb19/bd;ILjava/lang/String;ZLe39/b3;Le38/f9;ZLp58/f;)V

    iput-object p4, p3, Ld51/bb;->CJ:Ljava/lang/Object;

    iput-object p4, p3, Ld51/bb;->CK:Ljava/lang/Object;

    iput-object p4, p3, Ld51/bb;->CL:Ljava/lang/Object;

    iput-object p4, p3, Ld51/bb;->CM:Ljava/lang/Object;

    iput-object p4, p3, Ld51/bb;->CN:Ljava/lang/Object;

    const/4 v1, 0x2

    iput-byte v1, p3, Ld51/bb;->CH:B

    new-instance v1, Le32/jc;

    const/16 v2, 0xd

    invoke-direct {v1, p2, p3, v2}, Le32/jc;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p2, v0, v1}, Le39/t;->B(Lp69/j;Le32/jc;)Ljava/lang/Object;

    move-result-object v0
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_3
    .catch Lcom/anthropic/claude/chat/input/images/WebPImageCompressor$StagedWriteFailed; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/OutOfMemoryError; {:try_start_3 .. :try_end_3} :catch_0

    move-object/from16 v1, p6

    if-ne v0, v1, :cond_7

    :cond_6
    return-object p6

    :cond_7
    return-object v0

    :goto_1
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const-string v2, "Out of memory compressing image"

    sget-object v3, Lg59/z;->CG:Lg59/z;

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v6, 0x38

    invoke-static/range {v0 .. v6}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    return-object p4

    :goto_2
    sget-object v1, Lg59/b1;->B:Lg59/b1;

    const-string v1, "Failed to compress image"

    const/16 v2, 0xc

    invoke-static {v0, v1, p4, v2}, Lg59/b1;->L(Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;I)V

    return-object p4

    :catch_2
    move-exception v0

    throw v0

    :catch_3
    move-exception v0

    throw v0
.end method

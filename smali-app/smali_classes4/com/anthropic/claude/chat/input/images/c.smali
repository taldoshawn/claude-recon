.class public final Lcom/anthropic/claude/chat/input/images/c;
.super Lg51/g;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public final synthetic CJ:Z

.field public final synthetic CK:Ljava/lang/Integer;

.field public final synthetic CL:Le39/bs;

.field public final synthetic CM:Z

.field public final synthetic CN:Le39/g;

.field public final synthetic CP:I


# direct methods
.method public constructor <init>(ZLjava/lang/Integer;Le39/bs;ZLcom/anthropic/claude/chat/input/images/f;Le39/g;I)V
    .locals 2

    iput-boolean p1, p0, Lcom/anthropic/claude/chat/input/images/c;->CJ:Z

    iput-object p2, p0, Lcom/anthropic/claude/chat/input/images/c;->CK:Ljava/lang/Integer;

    iput-object p3, p0, Lcom/anthropic/claude/chat/input/images/c;->CL:Le39/bs;

    iput-boolean p4, p0, Lcom/anthropic/claude/chat/input/images/c;->CM:Z

    iput-object p6, p0, Lcom/anthropic/claude/chat/input/images/c;->CN:Le39/g;

    iput p7, p0, Lcom/anthropic/claude/chat/input/images/c;->CP:I

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    iget-object v8, p0, Lg51/g;->CH:Ljava/lang/Object;

    check-cast v8, Lp90/b8;

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object v5, p0, Lcom/anthropic/claude/chat/input/images/c;->CK:Ljava/lang/Integer;

    const/16 v3, 0x50

    if-eqz v5, :cond_0

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v3

    :cond_0
    iget-boolean v4, p0, Lcom/anthropic/claude/chat/input/images/c;->CJ:Z

    if-eqz v4, :cond_1

    const/16 v3, 0x64

    :cond_1
    iget-object p1, p0, Lcom/anthropic/claude/chat/input/images/c;->CL:Le39/bs;

    if-nez p1, :cond_2

    new-instance p1, Lc6/k;

    new-instance v0, Lq41/l;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/16 v1, 0xc

    invoke-direct {p1, v0, v1}, Lc6/k;-><init>(Ljava/lang/Object;B)V

    :cond_2
    :goto_0
    invoke-static {v8}, Lp90/b9;->Z(Lp90/b8;)V

    iget-boolean v9, p0, Lcom/anthropic/claude/chat/input/images/c;->CM:Z

    const/4 v7, 0x4

    if-nez v9, :cond_3

    const/4 v7, 0x1

    if-nez v5, :cond_3

    const/4 v7, 0x2

    if-eqz v4, :cond_3

    const/4 v7, 0x3

    :cond_3
    :try_start_0
    invoke-interface {p1}, Le39/bt;->Q()Lq41/m;

    move-result-object v6

    iget-object v4, p0, Lcom/anthropic/claude/chat/input/images/c;->CN:Le39/g;

    iget v0, p0, Lcom/anthropic/claude/chat/input/images/c;->CP:I
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v1, 0x3

    if-eq v7, v1, :cond_4

    move v0, v3

    :cond_4
    :try_start_1
    invoke-virtual {v4, v7, v0, v6}, Le39/g;->B(IILq41/m;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v7
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-interface {v6}, Ljava/io/Closeable;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    const/4 v4, 0x0

    goto :goto_2

    :catchall_0
    move-exception v4

    goto :goto_2

    :catchall_1
    move-exception v4

    :try_start_3
    invoke-interface {v6}, Ljava/io/Closeable;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_1

    :catchall_2
    move-exception v0

    :try_start_4
    invoke-static {v4, v0}, Ll58/b;->C(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :goto_1
    const/4 v7, 0x0

    :goto_2
    if-nez v4, :cond_a

    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    if-nez v0, :cond_6

    instance-of v0, p1, Le39/bs;

    if-nez v0, :cond_5

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const/4 v3, 0x0

    new-array v2, v3, [Lg59/b2;

    sget-object v0, Lg59/z;->CG:Lg59/z;

    const-string v1, "Encoder could not finish writing into memory; uploading without this encode"

    const/4 v4, 0x0

    const/16 v5, 0x38

    invoke-static/range {v0 .. v5}, Lg59/b1;->K(Lg59/z;Ljava/lang/String;[Lg59/b2;Ljava/lang/Enum;Ljava/util/List;I)V

    return-object v3

    :cond_5
    new-instance v0, Lcom/anthropic/claude/chat/input/images/WebPImageCompressor$StagedWriteFailed;

    new-instance v1, Ljava/io/IOException;

    const-string v2, "the encoder could not finish writing the staged file"

    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v0

    :cond_6
    invoke-interface {p1}, Le39/bt;->C()J

    move-result-wide v6

    const-wide/16 v0, 0x0

    cmp-long v0, v6, v0

    if-nez v0, :cond_7

    instance-of v0, p1, Le39/bs;

    if-eqz v0, :cond_7

    new-instance v0, Lcom/anthropic/claude/chat/input/images/WebPImageCompressor$StagedWriteFailed;

    new-instance v1, Ljava/io/IOException;

    const-string v2, "the staged file is empty after the pass"

    invoke-direct {v1, v2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v0

    :cond_7
    const-wide/32 v10, 0xa00000

    cmp-long v4, v6, v10

    const/4 v1, 0x7

    if-lez v4, :cond_8

    sub-long/2addr v6, v10

    const-wide/32 v10, 0x3d0900

    cmp-long v0, v6, v10

    if-lez v0, :cond_8

    const/16 v1, 0xf

    :cond_8
    sub-int v0, v3, v1

    if-nez v9, :cond_9

    if-lez v4, :cond_9

    const/16 v1, 0xa

    const/4 v4, 0x0

    if-le v0, v1, :cond_9

    move v3, v0

    goto/16 :goto_0

    :cond_9
    new-instance v0, Le39/br;

    invoke-direct {v0, p1, v3}, Le39/br;-><init>(Le39/bt;I)V

    return-object v0

    :catch_0
    move-exception v0

    goto :goto_3

    :cond_a
    :try_start_5
    throw v4
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_0

    :goto_3
    instance-of v1, p1, Le39/bs;

    if-eqz v1, :cond_b

    new-instance v1, Lcom/anthropic/claude/chat/input/images/WebPImageCompressor$StagedWriteFailed;

    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v1

    :cond_b
    throw v0
.end method

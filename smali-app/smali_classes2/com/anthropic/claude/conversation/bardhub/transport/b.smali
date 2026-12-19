.class public final Lcom/anthropic/claude/conversation/bardhub/transport/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq20/bh;


# static fields
.field public static final B:Lcom/anthropic/claude/conversation/bardhub/transport/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/anthropic/claude/conversation/bardhub/transport/b;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/anthropic/claude/conversation/bardhub/transport/b;->B:Lcom/anthropic/claude/conversation/bardhub/transport/b;

    return-void
.end method


# virtual methods
.method public final intercept(Lq20/bg;)Lq20/bx;
    .locals 7

    move-object v4, p1

    check-cast v4, Lq27/j;

    iget-object v0, v4, Lq27/j;->G:Lq20/br;

    const-class v1, Lf78/bh;

    invoke-virtual {v0, v1}, Lq20/br;->C(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lf78/bh;

    if-nez v1, :cond_0

    invoke-virtual {v4, v0}, Lq27/j;->C(Lq20/br;)Lq20/bx;

    move-result-object v0

    return-object v0

    :cond_0
    iget v6, v1, Lf78/bh;->B:I

    iget-object v0, v4, Lq27/j;->F:Ld54/r3;

    const/4 v3, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ld54/r3;->J()Lq24/r;

    move-result-object v3

    :cond_1
    const/4 v5, 0x0

    if-eqz v3, :cond_3

    iget-object v0, v3, Lq24/r;->J:Lq20/bp;

    sget-object v1, Lq20/bp;->CH:Lq20/bp;

    if-eq v0, v1, :cond_2

    const/4 v3, 0x0

    :cond_2
    if-eqz v3, :cond_3

    iget-object v5, v3, Lq24/r;->G:Ljava/net/Socket;

    :cond_3
    :try_start_0
    check-cast p1, Lq27/j;

    iget-object v0, p1, Lq27/j;->G:Lq20/br;

    invoke-virtual {v4, v0}, Lq27/j;->C(Lq20/br;)Lq20/bx;

    move-result-object v3
    :try_end_0
    .catch Ljava/net/SocketTimeoutException; {:try_start_0 .. :try_end_0} :catch_0

    iget-object v0, v3, Lq20/bx;->CM:Lq20/c0;

    invoke-virtual {v0}, Lq20/c0;->GR()Lq41/n;

    move-result-object v0

    invoke-interface {v0}, Lq41/bq;->T()Lq41/bs;

    move-result-object v0

    int-to-long v1, v6

    sget-object v4, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v0, v1, v2, v4}, Lq41/bs;->L(JLjava/util/concurrent/TimeUnit;)Lq41/bs;

    if-eqz v5, :cond_4

    invoke-virtual {v5, v6}, Ljava/net/Socket;->setSoTimeout(I)V

    :cond_4
    return-object v3

    :catch_0
    move-exception v0

    if-nez v5, :cond_5

    const-wide/16 v1, 0x4b0

    invoke-static {v1, v2}, Ljava/lang/Thread;->sleep(J)V

    :cond_5
    new-instance v1, Lcom/anthropic/claude/conversation/bardhub/transport/HeadersWaitTimeoutException;

    invoke-direct {v1}, Lcom/anthropic/claude/conversation/bardhub/transport/HeadersWaitTimeoutException;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    throw v1
.end method

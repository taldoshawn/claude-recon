.class public final Lcom/anthropic/claude/madewidget/scriptapi/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh91/dl;


# static fields
.field public static final F:Ljava/util/Set;


# instance fields
.field public final B:Lg12/j;

.field public final C:Lf41/gc;

.field public final D:Lp51/p;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    const/16 v0, 0x12d

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const/16 v1, 0x12e

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const/16 v2, 0x12f

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/16 v3, 0x133

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    const/16 v4, 0x134

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    filled-new-array {v0, v1, v2, v3, v4}, [Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v0}, Lp52/t;->D9([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, Lcom/anthropic/claude/madewidget/scriptapi/b;->F:Ljava/util/Set;

    return-void
.end method

.method public constructor <init>(Lp51/p;Lg12/j;Lf41/gc;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/anthropic/claude/madewidget/scriptapi/b;->B:Lg12/j;

    iput-object p3, p0, Lcom/anthropic/claude/madewidget/scriptapi/b;->C:Lf41/gc;

    new-instance v0, Lf41/gc;

    const/4 v1, 0x4

    invoke-direct {v0, p1, v1}, Lf41/gc;-><init>(Lp51/p;B)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/madewidget/scriptapi/b;->D:Lp51/p;

    return-void
.end method

.method public static F(Ljava/lang/String;Ljava/lang/String;)Lq20/bf;
    .locals 3

    .line 1
    :try_start_0
    new-instance v0, Lq20/bd;

    .line 2
    .line 3
    invoke-direct {v0}, Lq20/bd;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-virtual {v0, v1, p0}, Lq20/bd;->H(Lq20/bf;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Lq20/bd;->C()Lq20/bf;

    .line 11
    .line 12
    .line 13
    move-result-object v2
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    goto :goto_0

    .line 15
    :catch_0
    const/4 v2, 0x0

    .line 16
    :goto_0
    if-eqz v2, :cond_0

    .line 17
    .line 18
    invoke-virtual {v2}, Lq20/bf;->H()Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    iget-object v0, v2, Lq20/bf;->F:Ljava/lang/String;

    .line 25
    .line 26
    invoke-static {v0, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_0

    .line 31
    .line 32
    iget v0, v2, Lq20/bf;->G:I

    .line 33
    .line 34
    const/16 v1, 0x1bb

    .line 35
    .line 36
    if-ne v0, v1, :cond_0

    .line 37
    .line 38
    iget-object v0, v2, Lq20/bf;->C:Ljava/lang/String;

    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 41
    .line 42
    .line 43
    move-result v0

    .line 44
    if-nez v0, :cond_0

    .line 45
    .line 46
    iget-object v0, v2, Lq20/bf;->D:Ljava/lang/String;

    .line 47
    .line 48
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_1

    .line 53
    .line 54
    :cond_0
    const/4 v2, 0x0

    .line 55
    :cond_1
    return-object v2
.end method


# virtual methods
.method public final B()Z
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/madewidget/scriptapi/b;->C:Lf41/gc;

    invoke-virtual {p0}, Lf41/gc;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final C(Lh91/f1;Ljava/util/Set;Ljava/util/Set;ILp69/g;Lp58/f;)Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, Lcom/anthropic/claude/madewidget/scriptapi/b;->B:Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    new-instance v1, Lh91/c2;

    move-object v2, p1

    move-object v3, p2

    move p1, p4

    move-object p2, p5

    invoke-direct/range {v1 .. v7}, Lh91/c2;-><init>(Lh91/f1;Ljava/util/Set;Lcom/anthropic/claude/madewidget/scriptapi/b;ILp69/g;Ljava/util/Set;)V

    invoke-static {v0, v1, p6}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final D(Ljava/io/IOException;Ljava/lang/String;)Lcom/anthropic/claude/madewidget/contract/HostError;
    .locals 6

    invoke-virtual {p0}, Lcom/anthropic/claude/madewidget/scriptapi/b;->B()Z

    move-result p0

    const/4 v4, 0x0

    if-nez p0, :cond_0

    new-instance v0, Lcom/anthropic/claude/madewidget/contract/HostError$Unavailable;

    const-string v1, "network error: the phone is offline"

    invoke-direct {v0, v1, v4}, Lcom/anthropic/claude/madewidget/contract/HostError$Unavailable;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-object v0

    :cond_0
    instance-of v0, p1, Lcom/anthropic/claude/madewidget/scriptapi/UncheckedAddress;

    if-eqz v0, :cond_1

    new-instance v0, Lcom/anthropic/claude/madewidget/contract/HostError$Unavailable;

    const-string v1, "network error: the address could not be looked up"

    invoke-direct {v0, v1, v4}, Lcom/anthropic/claude/madewidget/contract/HostError$Unavailable;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-object v0

    :cond_1
    instance-of v0, p1, Ljava/net/UnknownHostException;

    const/4 v5, 0x4

    if-eqz v0, :cond_2

    new-instance v0, Lcom/anthropic/claude/madewidget/contract/HostError$Refused;

    const-string v1, "network error: no public server has this name"

    invoke-direct {v0, v5, v1, p2, v4}, Lcom/anthropic/claude/madewidget/contract/HostError$Refused;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object v0

    :cond_2
    instance-of v0, p1, Ljavax/net/ssl/SSLException;

    if-nez v0, :cond_4

    instance-of v0, p1, Ljava/net/ProtocolException;

    if-nez v0, :cond_4

    instance-of p1, p1, Ljava/io/InterruptedIOException;

    if-eqz p1, :cond_3

    new-instance v0, Lcom/anthropic/claude/madewidget/contract/HostError$Unavailable;

    const-string v1, "network error: the request timed out"

    invoke-direct {v0, v1, p2}, Lcom/anthropic/claude/madewidget/contract/HostError$Unavailable;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-object v0

    :cond_3
    new-instance v0, Lcom/anthropic/claude/madewidget/contract/HostError$Unavailable;

    const-string v1, "network error: the server did not answer"

    invoke-direct {v0, v1, p2}, Lcom/anthropic/claude/madewidget/contract/HostError$Unavailable;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-object v0

    :cond_4
    new-instance v3, Lcom/anthropic/claude/madewidget/contract/HostError$Refused;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-static {p1}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-virtual {v0}, Lp70/h;->D()Ljava/lang/String;

    move-result-object v0

    const-string v1, "network error: the request failed ("

    const-string v2, ")"

    invoke-static {v1, v0, v2}, Ld54/ss;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v3, v5, v0, p2, v4}, Lcom/anthropic/claude/madewidget/contract/HostError$Refused;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-object v3
.end method

.class public final Lcom/anthropic/voice/internal/conversation/f;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final N:Lq14/w;

.field public static final P:Lq09/f;


# instance fields
.field public final B:Lp90/b4;

.field public final C:Lp69/k;

.field public final D:Lp69/j;

.field public final F:Lp93/d1;

.field public final G:Lp93/d1;

.field public final H:Lp93/d1;

.field public final J:Lp93/d1;

.field public final K:Lp93/d1;

.field public final L:Lp93/d1;

.field public final M:Lp93/d1;


# direct methods
.method static constructor <clinit>()V
    .locals 10

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    new-instance v5, Ljava/util/HashMap;

    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    const-class v9, Ll19/bd6;

    invoke-static {v9}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v7

    new-instance v8, Lcom/anthropic/voice/internal/conversation/d;

    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v5, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lp69/g;

    if-eqz v6, :cond_0

    invoke-virtual {v6, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "Default deserializers provider for "

    const-string v1, " is already registered: "

    invoke-static {v0, v7, v1, v6}, Lf62/bs;->J(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    return-void

    :cond_0
    invoke-virtual {v5, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, Lb64/q;

    invoke-direct/range {v0 .. v5}, Lb64/q;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object v1, Ll34/b;->B:Lq14/w;

    new-instance v1, Ll19/rw;

    const/16 v2, 0x10

    invoke-direct {v1, v0, v2}, Ll19/rw;-><init>(Ljava/lang/Object;B)V

    sget-object v0, Lq14/c;->F:Lq14/b;

    invoke-static {v0, v1}, Lm90/kq;->B(Lq14/c;Lp69/g;)Lq14/w;

    move-result-object v0

    sput-object v0, Lcom/anthropic/voice/internal/conversation/f;->N:Lq14/w;

    new-instance v0, Lq09/f;

    invoke-static {v9}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-direct {v0, v1}, Lq09/f;-><init>(Lp77/c;)V

    sput-object v0, Lcom/anthropic/voice/internal/conversation/f;->P:Lq09/f;

    return-void
.end method

.method public constructor <init>(Lp90/b4;Lk58/dz;Lk56/f7;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/voice/internal/conversation/f;->B:Lp90/b4;

    iput-object p2, p0, Lcom/anthropic/voice/internal/conversation/f;->C:Lp69/k;

    iput-object p3, p0, Lcom/anthropic/voice/internal/conversation/f;->D:Lp69/j;

    sget-object v0, Lp52/b9;->CF:Lp52/b9;

    invoke-static {v0}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/voice/internal/conversation/f;->F:Lp93/d1;

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v2}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/voice/internal/conversation/f;->G:Lp93/d1;

    invoke-static {v2}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    invoke-static {v2}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/voice/internal/conversation/f;->H:Lp93/d1;

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v0}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/voice/internal/conversation/f;->J:Lp93/d1;

    sget-object v0, Lp52/bc_;->CF:Lp52/bc_;

    invoke-static {v0}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/voice/internal/conversation/f;->K:Lp93/d1;

    invoke-static {v2}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/voice/internal/conversation/f;->L:Lp93/d1;

    invoke-static {v2}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/voice/internal/conversation/f;->M:Lp93/d1;

    new-instance v0, Li62/bg;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, Li62/bg;-><init>(Ljava/lang/Object;B)V

    new-instance v1, Lp93/cg;

    invoke-direct {v1, v0}, Lp93/cg;-><init>(Lp69/j;)V

    return-void
.end method


# virtual methods
.method public final B(ILl19/px;)Ljava/lang/Object;
    .locals 2

    iget-object v0, p2, Ll19/px;->CG:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p2, Ll19/px;->CH:Z

    if-nez v0, :cond_0

    new-instance v0, Ld55/p;

    const/4 v1, 0x5

    invoke-direct {v0, p1, v1}, Ld55/p;-><init>(IB)V

    const/4 v1, 0x1

    iput-boolean v1, p2, Ll19/px;->CH:Z

    iget-object p0, p0, Lcom/anthropic/voice/internal/conversation/f;->K:Lp93/d1;

    invoke-static {p0, v0, p2}, Lp93/v;->B7(Lp93/p;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_0

    return-object v1

    :cond_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public final C(Ll20/dj;I)V
    .locals 10

    iget-object v8, p1, Ll20/dj;->B:Ljava/lang/String;

    iget-object v0, p0, Lcom/anthropic/voice/internal/conversation/f;->F:Lp93/d1;

    invoke-virtual {v0}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/util/List;

    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_9

    iget-object v0, p0, Lcom/anthropic/voice/internal/conversation/f;->L:Lp93/d1;

    invoke-virtual {v0}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_9

    iget-object v5, p1, Ll20/dj;->B:Ljava/lang/String;

    const/4 v2, 0x2

    const/4 v3, 0x0

    const/4 v4, 0x0

    :try_start_0
    const-string v6, ""
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    sget-object v0, Lcom/anthropic/voice/internal/conversation/f;->N:Lq14/w;

    sget-object v1, Lcom/anthropic/voice/internal/conversation/f;->P:Lq09/f;

    invoke-virtual {v0, v1, v5}, Lq14/c;->B(Lq09/c;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_2

    new-instance v0, Ljava/lang/ClassCastException;

    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    throw v0
    :try_end_1
    .catch Lkotlinx/serialization/json/JsonDecodingException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Lcom/anthropic/voice/internal/conversation/WireTap$Chosen; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catch_0
    move-exception v0

    goto :goto_0

    :catch_1
    move-exception v0

    :try_start_2
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v1

    if-eqz v1, :cond_0

    move-object v0, v1

    :cond_0
    throw v0
    :try_end_2
    .catch Lcom/anthropic/voice/internal/conversation/WireTap$Chosen; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_0
    :try_start_3
    iget-object v0, v0, Lcom/anthropic/voice/internal/conversation/WireTap$Chosen;->CF:Ljava/lang/String;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-eqz v0, :cond_2

    move-object v6, v0

    goto :goto_1

    :catchall_0
    move-exception v0

    instance-of v1, v0, Ljava/lang/IllegalArgumentException;

    if-nez v1, :cond_1

    instance-of v1, v0, Ljava/lang/StackOverflowError;

    if-nez v1, :cond_1

    iget-object v1, p0, Lcom/anthropic/voice/internal/conversation/f;->G:Lp93/d1;

    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v1, v5, v6}, Lp93/d1;->P(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const-string v1, "A message of the server could not be named on Wire.incoming"

    const/16 v5, 0x78

    invoke-static/range {v0 .. v5}, Lj77/f5;->C5(Ljava/lang/Throwable;Ljava/lang/String;ILjava/util/Map;Ljava/util/List;I)V

    :cond_1
    const/4 v6, 0x0

    :cond_2
    :goto_1
    if-eqz v6, :cond_3

    invoke-virtual {p1}, Ll20/dj;->B()Ljava/lang/Object;

    move-result-object v0

    instance-of v0, v0, Lp51/l;

    if-nez v0, :cond_3

    invoke-virtual {p1}, Ll20/dj;->C()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v6, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    :cond_3
    const/4 v6, 0x0

    :cond_4
    const/4 v9, 0x1

    if-eqz v6, :cond_5

    const-string v0, "sdk."

    invoke-static {v6, v0, v9}, Lp79/b5;->C5(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object p0, p0, Lcom/anthropic/voice/internal/conversation/f;->H:Lp93/d1;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p0, v0, v1}, Lp93/d1;->P(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    sget-object v0, Ll28/bc_;->B:Ll28/bf;

    new-instance v0, Lcom/anthropic/voice/internal/support/SilentException;

    const-string v1, "It begins with sdk., as the SDK\'s own types do"

    invoke-direct {v0, v1}, Lcom/anthropic/voice/internal/support/SilentException;-><init>(Ljava/lang/String;)V

    const-string v1, "A type of the server\'s is shown as sdk.unreadable on Wire.incoming"

    const/16 v5, 0x18

    invoke-static/range {v0 .. v5}, Ll28/bc_;->G(Lcom/anthropic/voice/internal/support/SilentException;Ljava/lang/String;ILjava/util/Map;Ljava/util/List;I)V

    :cond_5
    if-eqz v6, :cond_7

    const-string v0, "sdk."

    invoke-static {v6, v0, v9}, Lp79/b5;->C5(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_6

    const/4 v6, 0x0

    :cond_6
    if-nez v6, :cond_8

    :cond_7
    const-string v6, "sdk.unreadable"

    :cond_8
    new-instance p0, Ll19/sd;

    invoke-direct {p0, v6, v8, p2}, Ll19/sd;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_9

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ll19/bd8;

    monitor-enter v3

    :try_start_4
    iget-object v5, v3, Ll19/bd8;->CK:Lp92/k;

    new-instance v4, Ll19/bd7;

    iget-wide v0, v3, Ll19/bd8;->CJ:J

    const-wide/16 v6, 0x1

    add-long/2addr v0, v6

    iput-wide v0, v3, Ll19/bd8;->CJ:J

    invoke-direct {v4, v0, v1, p0}, Ll19/bd7;-><init>(JLl19/sd;)V

    invoke-interface {v5, v4}, Lp92/b2;->G(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    monitor-exit v3

    goto :goto_2

    :catchall_1
    move-exception v0

    monitor-exit v3

    throw v0

    :cond_9
    return-void
.end method

.method public final D(I)V
    .locals 4

    :cond_0
    iget-object v0, p0, Lcom/anthropic/voice/internal/conversation/f;->K:Lp93/d1;

    invoke-virtual {v0}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Ljava/util/Set;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v2, v3}, Lp52/bs;->B5(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lp93/d1;->P(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void
.end method

.class public final Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;
.super Lcom/google/firebase/messaging/FirebaseMessagingService;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# static fields
.field public static final KM:J

.field public static final KN:Ljava/util/concurrent/ConcurrentHashMap$KeySetView;


# instance fields
.field public final CN:Lp51/h;

.field public final CP:Lp51/h;

.field public final JX:Lp51/h;

.field public final JZ:Lp51/h;

.field public final K0:Lp51/h;

.field public final K1:Lp51/h;

.field public final K2:Lp51/h;

.field public final K3:Lp51/h;

.field public final K4:Lp51/h;

.field public final K5:Lp51/h;

.field public final K6:Lp51/h;

.field public final K7:Lp51/p;

.field public final K8:Lp51/p;

.field public final K9:Lp51/p;

.field public final KB:Lp51/p;

.field public final KC:Lp96/f;

.field public final KD:Lp51/p;

.field public final KF:Lp51/p;

.field public final KG:Lp51/p;

.field public final KH:Lp51/p;

.field public final KJ:Lp51/p;

.field public KK:Z

.field public KL:Lo96/r;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, Lp80/j;->CG:Lp80/h;

    sget-object v0, Lp80/m;->CK:Lp80/m;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KM:J

    invoke-static {}, Ljava/util/concurrent/ConcurrentHashMap;->newKeySet()Ljava/util/concurrent/ConcurrentHashMap$KeySetView;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sput-object v0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KN:Ljava/util/concurrent/ConcurrentHashMap$KeySetView;

    invoke-static {}, Ljava/util/concurrent/ConcurrentHashMap;->newKeySet()Ljava/util/concurrent/ConcurrentHashMap$KeySetView;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method

.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Lcom/google/firebase/messaging/FirebaseMessagingService;-><init>()V

    new-instance v0, Lf24/d;

    const/16 v1, 0x19

    invoke-direct {v0, p0, v1}, Lf24/d;-><init>(Ljava/lang/Object;B)V

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->CN:Lp51/h;

    new-instance v0, Lf24/d;

    const/16 v2, 0x1a

    invoke-direct {v0, p0, v2}, Lf24/d;-><init>(Ljava/lang/Object;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->CP:Lp51/h;

    new-instance v0, Lf24/d;

    const/16 v2, 0x1b

    invoke-direct {v0, p0, v2}, Lf24/d;-><init>(Ljava/lang/Object;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->JX:Lp51/h;

    new-instance v0, Lf24/d;

    const/16 v2, 0x1c

    invoke-direct {v0, p0, v2}, Lf24/d;-><init>(Ljava/lang/Object;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->JZ:Lp51/h;

    new-instance v0, Lf24/d;

    const/16 v2, 0x1d

    invoke-direct {v0, p0, v2}, Lf24/d;-><init>(Ljava/lang/Object;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K0:Lp51/h;

    new-instance v0, Lh45/h;

    const/4 v2, 0x0

    invoke-direct {v0, p0, v2}, Lh45/h;-><init>(Lg16/p;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K1:Lp51/h;

    new-instance v0, Lh45/h;

    invoke-direct {v0, p0, v1}, Lh45/h;-><init>(Lg16/p;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K2:Lp51/h;

    new-instance v0, Lh45/h;

    const/4 v2, 0x2

    invoke-direct {v0, p0, v2}, Lh45/h;-><init>(Lg16/p;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K3:Lp51/h;

    new-instance v0, Lh45/h;

    const/4 v2, 0x3

    invoke-direct {v0, p0, v2}, Lh45/h;-><init>(Lg16/p;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K4:Lp51/h;

    new-instance v0, Lf24/d;

    const/16 v2, 0x17

    invoke-direct {v0, p0, v2}, Lf24/d;-><init>(Ljava/lang/Object;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K5:Lp51/h;

    new-instance v0, Lf24/d;

    const/16 v2, 0x18

    invoke-direct {v0, p0, v2}, Lf24/d;-><init>(Ljava/lang/Object;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K6:Lp51/h;

    new-instance v0, Lh40/t;

    const/16 v2, 0x8

    invoke-direct {v0, p0, v2}, Lh40/t;-><init>(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;B)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K7:Lp51/p;

    new-instance v0, Lh40/t;

    const/16 v2, 0x9

    invoke-direct {v0, p0, v2}, Lh40/t;-><init>(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;B)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K8:Lp51/p;

    new-instance v0, Lh40/t;

    const/16 v2, 0xa

    invoke-direct {v0, p0, v2}, Lh40/t;-><init>(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;B)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K9:Lp51/p;

    new-instance v0, Lh40/t;

    const/16 v2, 0xb

    invoke-direct {v0, p0, v2}, Lh40/t;-><init>(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;B)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KB:Lp51/p;

    invoke-static {}, Lp90/b9;->J()Lp90/d0;

    move-result-object v0

    invoke-static {v0}, Lp90/b9;->D(Lp58/k;)Lp96/f;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KC:Lp96/f;

    new-instance v0, Lh40/t;

    const/16 v2, 0xc

    invoke-direct {v0, p0, v2}, Lh40/t;-><init>(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;B)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KD:Lp51/p;

    new-instance v0, Lh40/t;

    const/16 v2, 0xd

    invoke-direct {v0, p0, v2}, Lh40/t;-><init>(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;B)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KF:Lp51/p;

    new-instance v0, Lh40/t;

    const/16 v2, 0xe

    invoke-direct {v0, p0, v2}, Lh40/t;-><init>(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;B)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KG:Lp51/p;

    new-instance v0, Lh40/t;

    const/16 v2, 0xf

    invoke-direct {v0, p0, v2}, Lh40/t;-><init>(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;B)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KH:Lp51/p;

    new-instance v0, Lh40/t;

    const/16 v2, 0x10

    invoke-direct {v0, p0, v2}, Lh40/t;-><init>(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;B)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KJ:Lp51/p;

    iput-boolean v1, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KK:Z

    return-void
.end method

.method public static B3(Ljava/lang/String;Ljava/lang/SecurityException;)V
    .locals 8

    const-string v0, "push_post_refused"

    filled-new-array {v0, p0}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    const-string v1, "Android refused to post a "

    const-string v2, " notification"

    invoke-static {v1, p0, v2}, Ld54/ss;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    sget-object v1, Lg59/z;->CG:Lg59/z;

    move-object v3, p1

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/16 v7, 0xe8

    invoke-static/range {v0 .. v7}, Lf04/dp;->C8(Ljava/util/List;Lg59/z;Ljava/lang/String;Ljava/lang/Throwable;ZLjava/util/Map;Ljava/lang/Throwable;I)V

    return-void
.end method

.method public static B4(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;Lh45/x;Ljava/lang/String;Ljava/lang/String;Lg53/q;I)Z
    .locals 10

    and-int/lit8 v0, p5, 0x4

    if-eqz v0, :cond_0

    iget-object v0, p1, Lh45/x;->KG:Lg42/q;

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    :cond_0
    const/4 v2, 0x1

    :cond_1
    and-int/lit8 v0, p5, 0x8

    if-eqz v0, :cond_2

    const/4 p3, 0x0

    :cond_2
    and-int/lit8 v0, p5, 0x10

    if-eqz v0, :cond_3

    const/4 p4, 0x0

    :cond_3
    iget-object v0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->CN:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg29/d;

    invoke-virtual {v0}, Lg29/d;->F()Z

    move-result v0

    const/4 v5, 0x1

    if-eqz v0, :cond_1c

    iget-object v0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K9:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh45/j;

    if-eqz v0, :cond_4

    check-cast v0, Lc66/h;

    iget-boolean v0, v0, Lc66/h;->CK:Z

    if-eq v0, v5, :cond_1c

    :cond_4
    if-eqz p2, :cond_5

    invoke-virtual {p0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->N()Lg39/b7;

    move-result-object v0

    invoke-virtual {v0, p2}, Lg39/b7;->D(Ljava/lang/String;)Z

    move-result v0

    const/4 v3, 0x1

    if-nez v0, :cond_6

    :cond_5
    const/4 v3, 0x0

    :cond_6
    if-eqz p3, :cond_8

    invoke-virtual {p0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->L()Lg56/g;

    move-result-object v0

    check-cast v0, Lg56/b9;

    invoke-virtual {v0}, Lg56/b9;->R()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_7

    invoke-virtual {p3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    :cond_7
    const/4 v8, 0x0

    if-eqz v1, :cond_9

    :cond_8
    const/4 v8, 0x1

    :cond_9
    if-eqz p2, :cond_a

    invoke-virtual {p0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->N()Lg39/b7;

    move-result-object v0

    invoke-virtual {v0, p2}, Lg39/b7;->C(Ljava/lang/String;)Z

    move-result v0

    const/4 v9, 0x1

    if-nez v0, :cond_b

    :cond_a
    const/4 v9, 0x0

    :cond_b
    const/4 v4, 0x0

    if-eqz p2, :cond_d

    new-instance v6, Lk32/c7;

    invoke-direct {v6, p2}, Lk32/c7;-><init>(Ljava/lang/String;)V

    iget-object v0, p1, Lh45/x;->KV:Lg42/f;

    invoke-virtual {v0}, Lg42/f;->B39()Z

    move-result v0

    if-nez v0, :cond_c

    const/4 v6, 0x0

    :cond_c
    if-eqz v6, :cond_d

    iget-object v4, v6, Lk32/c7;->B:Ljava/lang/String;

    :cond_d
    if-eqz v4, :cond_f

    invoke-virtual {p0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->N()Lg39/b7;

    move-result-object v0

    iget-object v7, v0, Lg39/b7;->C:Lo88/f;

    monitor-enter v7

    :try_start_0
    iget-object v0, v0, Lg39/b7;->F:Ljava/util/LinkedHashMap;

    new-instance v1, Lk32/c7;

    invoke-direct {v1, v4}, Lk32/c7;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/List;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v7

    if-eqz v6, :cond_f

    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_f

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_e
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_f

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v7, 0x1

    if-eqz v0, :cond_e

    goto :goto_0

    :catchall_0
    move-exception v0

    monitor-exit v7

    throw v0

    :cond_f
    const/4 v7, 0x0

    :goto_0
    sget-object v0, Lg39/t;->B:Ljava/util/Set;

    iget-object p2, p1, Lh45/x;->KF:Lg39/s;

    iget-object p1, p1, Lh45/x;->KN:Lg39/r;

    if-eqz v4, :cond_12

    invoke-virtual {p0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->N()Lg39/b7;

    move-result-object v0

    iget-object v6, v0, Lg39/b7;->C:Lo88/f;

    monitor-enter v6

    :try_start_1
    iget-object v0, v0, Lg39/b7;->D:Ljava/util/LinkedHashMap;

    new-instance v1, Lk32/c7;

    invoke-direct {v1, v4}, Lk32/c7;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/List;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit v6

    if-eqz v4, :cond_12

    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_11

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_10
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_11

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/b;

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_10

    goto :goto_1

    :cond_11
    const/4 v6, 0x1

    goto :goto_2

    :catchall_1
    move-exception v0

    monitor-exit v6

    throw v0

    :cond_12
    :goto_1
    const/4 v6, 0x0

    :goto_2
    sget-object v4, Lg39/t;->B:Ljava/util/Set;

    sget-object v0, Lg39/r;->CJ:Lg39/r;

    if-ne p1, v0, :cond_13

    invoke-interface {v4, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1b

    :cond_13
    sget-object v0, Lg39/r;->CN:Lg39/r;

    if-ne p1, v0, :cond_16

    invoke-interface {v4, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_16

    if-eqz v3, :cond_14

    if-eqz v6, :cond_15

    :cond_14
    if-eqz v7, :cond_1b

    :cond_15
    const/4 v5, 0x0

    goto :goto_3

    :cond_16
    sget-object v0, Lg39/t;->D:Ljava/util/Set;

    invoke-interface {v0, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1a

    sget-object v0, Lg39/s;->CM:Lg39/s;

    if-ne p2, v0, :cond_17

    if-nez v2, :cond_1a

    sget-object v0, Lg39/r;->CL:Lg39/r;

    if-eq p1, v0, :cond_1a

    :cond_17
    sget-object v0, Lg39/s;->K0:Lg39/s;

    if-eq p2, v0, :cond_1b

    sget-object v0, Lg39/t;->C:Ljava/util/Set;

    invoke-interface {v0, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1b

    sget-object v0, Lg39/t;->F:Ljava/util/Set;

    invoke-interface {v0, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_19

    if-eqz v8, :cond_18

    if-eqz v9, :cond_19

    :cond_18
    if-nez v3, :cond_15

    goto :goto_3

    :cond_19
    sget-object v0, Lg39/t;->G:Ljava/util/LinkedHashSet;

    invoke-interface {v0, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_15

    if-nez v3, :cond_15

    if-eqz p4, :cond_15

    iget-object v0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K8:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh45/z;

    if-eqz v0, :cond_15

    invoke-virtual {v0, p4}, Lh45/z;->B(Lg53/q;)Z

    move-result v0

    if-ne v0, v5, :cond_15

    goto :goto_3

    :cond_1a
    if-nez v3, :cond_15

    :cond_1b
    :goto_3
    if-nez v5, :cond_1c

    const-string v6, "FCM in foreground: not shown"

    const-string v0, "chat_on_screen"

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    new-instance v3, Lg59/b2;

    invoke-direct {v3, v0, v1}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "active_account"

    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    new-instance v4, Lg59/b2;

    invoke-direct {v4, v0, v1}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "out_of_sight"

    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    new-instance v2, Lg59/b2;

    invoke-direct {v2, v0, v1}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "request_in_sight"

    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    new-instance v7, Lg59/b2;

    invoke-direct {v7, v0, v1}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v3, v4, v2, v7}, [Lg59/b2;

    move-result-object v0

    invoke-virtual {p0, v6, v0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B1(Ljava/lang/String;[Lg59/b2;)V

    :cond_1c
    return v5
.end method

.method public static B7(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;Lh45/x;Lp90/bf;Lp80/v;I)Lg39/v;
    .locals 8

    and-int/lit8 v0, p4, 0x2

    const/4 v5, 0x1

    if-eqz v0, :cond_0

    iget-object v0, p1, Lh45/x;->KG:Lg42/q;

    if-nez v0, :cond_0

    iget-object v0, p1, Lh45/x;->KH:Lg42/v;

    if-nez v0, :cond_0

    const/4 v5, 0x0

    :cond_0
    and-int/lit8 v0, p4, 0x4

    const-string v3, "the notification joins no stack, as with the flag off"

    const-string v4, "ChatCompletionMessagesPreferences.notificationStacks"

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    new-instance v0, Lh45/f;

    invoke-direct {v0, p0, v2}, Lh45/f;-><init>(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;B)V

    invoke-virtual {p0, v4, v3, v0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B8(Ljava/lang/String;Ljava/lang/String;Lp69/g;)Lp90/bf;

    move-result-object p2

    :cond_1
    and-int/lit8 v0, p4, 0x8

    if-eqz v0, :cond_2

    invoke-static {}, Lp80/s;->C()J

    move-result-wide v0

    sget-wide v6, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KM:J

    invoke-static {v0, v1, v6, v7}, Lp80/v;->L(JJ)J

    move-result-wide v0

    new-instance p3, Lp80/v;

    invoke-direct {p3, v0, v1}, Lp80/v;-><init>(J)V

    :cond_2
    const/4 v0, 0x0

    if-eqz p2, :cond_3

    invoke-static {p2, p3, v4, v3}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->G(Lp90/bd;Lp80/t;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    :cond_3
    if-nez v0, :cond_4

    return-object v2

    :cond_4
    iget-object v3, p1, Lh45/x;->KF:Lg39/s;

    sget-object v0, Lg39/s;->K1:Lg39/s;

    if-eq v3, v0, :cond_6

    sget-object v0, Lg39/t;->B:Ljava/util/Set;

    iget-object p1, p1, Lh45/x;->KN:Lg39/r;

    sget-object v0, Lg39/t;->D:Ljava/util/Set;

    invoke-interface {v0, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    sget-object v0, Lg39/s;->CM:Lg39/s;

    if-ne v3, v0, :cond_5

    if-nez v5, :cond_6

    sget-object v0, Lg39/r;->CL:Lg39/r;

    if-eq p1, v0, :cond_6

    :cond_5
    sget-object v0, Lg39/v;->CH:Lg39/v;

    return-object v0

    :cond_6
    sget-object v0, Lg39/v;->CG:Lg39/v;

    return-object v0
.end method

.method public static B9(Ljava/lang/String;Ljava/lang/String;)V
    .locals 5

    if-eqz p0, :cond_2

    invoke-static {p0}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_2

    if-eqz p1, :cond_2

    invoke-static {p1}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_2

    const/4 v4, 0x0

    :try_start_0
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v1, Lh45/b0;

    invoke-virtual {v0, v1, v4}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lh45/b0;

    const/4 v0, 0x0

    if-eqz v3, :cond_1

    check-cast v3, Li34/c;

    iget-object v0, v3, Li34/c;->B:Lg53/m;

    invoke-virtual {v0, p0, p1}, Lg53/m;->BB(Ljava/lang/String;Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object v0, v3, Li34/c;->C:Landroid/content/Context;

    invoke-static {v0, p0}, Lf89/t;->X(Landroid/content/Context;Ljava/lang/String;)V

    :cond_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    new-instance v0, Lp51/l;

    invoke-direct {v0, v1}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    :cond_1
    :goto_0
    invoke-static {v0}, Lp51/m;->B(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_2

    new-instance v1, Lcom/anthropic/claude/core/telemetry/SilentException;

    invoke-static {v0}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    const-string v2, "PostedPushListener could not be built or threw in the FCM service; the notification was posted: "

    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    sget-object v0, Lg59/z;->CG:Lg59/z;

    const/4 v2, 0x6

    invoke-static {v1, v0, v4, v2}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V

    :cond_2
    return-void
.end method

.method public static BB(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;Li91/c;Ljava/lang/String;Ljava/lang/String;Lg39/k;Ljava/lang/String;Lg39/s;Lg41/k;ZZZLjava/lang/String;Ljava/lang/String;Lg39/v;ZI)Lg41/h;
    .locals 12

    move-object v2, p2

    and-int/lit8 v0, p15, 0x20

    if-eqz v0, :cond_0

    const/16 p7, 0x0

    :cond_0
    and-int/lit8 v0, p15, 0x40

    if-eqz v0, :cond_1

    const/16 p8, 0x1

    :cond_1
    move/from16 v3, p15

    and-int/lit16 v0, v3, 0x100

    if-eqz v0, :cond_2

    const/16 p10, 0x0

    :cond_2
    and-int/lit16 v0, v3, 0x200

    if-eqz v0, :cond_3

    const/16 p11, 0x0

    :cond_3
    and-int/lit16 v0, v3, 0x400

    if-eqz v0, :cond_4

    const/16 p12, 0x0

    :cond_4
    new-instance v4, Lg41/h;

    iget-object v5, p1, Li91/c;->D:Ljava/lang/String;

    iget-object v6, p1, Li91/c;->B:Ljava/lang/String;

    iget-object v7, p1, Li91/c;->C:Ljava/lang/String;

    iget-object v0, p1, Li91/c;->H:Ljava/lang/Boolean;

    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    iget-object p1, p1, Li91/c;->H:Ljava/lang/Boolean;

    invoke-static {p1, v3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    const/4 v11, 0x1

    if-nez p9, :cond_6

    :cond_5
    const/4 v11, 0x0

    :cond_6
    const/4 v1, 0x0

    if-eqz p13, :cond_7

    sget-object v0, Lg39/v;->CG:Lg39/v;

    move-object/from16 v3, p13

    if-ne v3, v0, :cond_8

    const/4 v1, 0x1

    goto :goto_0

    :cond_7
    new-instance v0, Lh45/f;

    const/4 v8, 0x1

    invoke-direct {v0, p0, v8}, Lh45/f;-><init>(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;B)V

    const-string v8, "ChatCompletionMessagesPreferences.chatRowsStayAfterStackTap"

    const-string v9, "the chat\'s notification auto-cancels, as with the flag off"

    invoke-virtual {p0, v8, v9, v0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B8(Ljava/lang/String;Ljava/lang/String;Lp69/g;)Lp90/bf;

    move-result-object p0

    if-eqz p0, :cond_8

    invoke-static {}, Lp80/s;->C()J

    move-result-wide v0

    sget-wide p1, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KM:J

    invoke-static {v0, v1, p1, p2}, Lp80/v;->L(JJ)J

    move-result-wide v0

    new-instance p1, Lp80/v;

    invoke-direct {p1, v0, v1}, Lp80/v;-><init>(J)V

    invoke-static {p0, p1, v8, v9}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->G(Lp90/bd;Lp80/t;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0, v3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    :cond_8
    :goto_0
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v3, Lg41/j;

    const/4 v8, 0x0

    invoke-virtual {v0, v3, v8}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg41/j;

    move-object v8, v2

    move-object v9, p3

    move-object/from16 p0, p6

    move-object/from16 p1, p7

    move/from16 p2, p8

    move p3, v10

    move-object/from16 v10, p4

    move/from16 p4, v11

    move-object/from16 v11, p5

    move/from16 p5, p10

    move-object/from16 p6, p11

    move/from16 p7, v1

    move-object/from16 p8, p13

    move/from16 p9, p14

    move-object/from16 p11, v0

    const/16 p10, 0x0

    const/high16 p13, 0x20000

    invoke-direct/range {v4 .. v25}, Lg41/h;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lg39/k;Ljava/lang/String;Lg39/s;Lg41/k;ZZZZLjava/lang/String;ZLg39/v;ZLg41/k;Lg41/j;Ljava/lang/String;I)V

    return-object v4
.end method

.method public static BC(I)Lg59/m;
    .locals 2

    const/4 v0, 0x1

    if-eq p0, v0, :cond_1

    const/4 v0, 0x2

    if-eq p0, v0, :cond_0

    new-instance v0, Lg59/m;

    const-string v1, "unknown"

    invoke-direct {v0, v1}, Lg59/m;-><init>(Ljava/lang/String;)V

    return-object v0

    :cond_0
    new-instance v0, Lg59/m;

    const-string v1, "normal"

    invoke-direct {v0, v1}, Lg59/m;-><init>(Ljava/lang/String;)V

    return-object v0

    :cond_1
    new-instance v0, Lg59/m;

    const-string v1, "high"

    invoke-direct {v0, v1}, Lg59/m;-><init>(Ljava/lang/String;)V

    return-object v0
.end method

.method public static BD(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;Ljava/lang/String;Ljava/lang/String;Lg39/s;Lg39/k;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 18

    move-object/from16 v0, p0

    move/from16 v1, p9

    and-int/lit8 v2, v1, 0x10

    if-eqz v2, :cond_0

    const/4 v2, 0x0

    goto :goto_0

    :cond_0
    move-object/from16 v2, p5

    :goto_0
    and-int/lit8 v4, v1, 0x20

    if-eqz v4, :cond_1

    const/4 v4, 0x0

    goto :goto_1

    :cond_1
    move-object/from16 v4, p6

    :goto_1
    and-int/lit8 v5, v1, 0x40

    if-eqz v5, :cond_2

    const/4 v12, 0x0

    goto :goto_2

    :cond_2
    move-object/from16 v12, p7

    :goto_2
    and-int/lit16 v1, v1, 0x80

    if-eqz v1, :cond_3

    const/4 v13, 0x0

    :goto_3
    move-object/from16 v1, p4

    goto :goto_4

    :cond_3
    move-object/from16 v13, p8

    goto :goto_3

    :goto_4
    invoke-virtual {v0, v1}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B2(Lg39/k;)Landroid/app/NotificationChannel;

    move-result-object v5

    invoke-virtual {v0, v5}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->W(Landroid/app/NotificationChannel;)I

    move-result v14

    invoke-virtual {v0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K()Lc68/b1;

    move-result-object v6

    if-eqz v6, :cond_10

    if-eqz p2, :cond_4

    invoke-virtual/range {p2 .. p2}, Ljava/lang/String;->length()I

    move-result v7

    if-lez v7, :cond_4

    move-object/from16 v8, p2

    move-object/from16 v7, p3

    goto :goto_5

    :cond_4
    move-object/from16 v7, p3

    const/4 v8, 0x0

    :goto_5
    iget-object v9, v7, Lg39/s;->CF:Ljava/lang/String;

    if-eqz v2, :cond_5

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v7

    if-lez v7, :cond_5

    move-object v10, v2

    goto :goto_6

    :cond_5
    const/4 v10, 0x0

    :goto_6
    if-eqz v4, :cond_6

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_6

    move-object v11, v4

    goto :goto_7

    :cond_6
    const/4 v11, 0x0

    :goto_7
    if-eqz v5, :cond_e

    if-nez v14, :cond_7

    goto :goto_8

    :cond_7
    const/4 v5, 0x0

    :goto_8
    if-eqz v5, :cond_e

    invoke-virtual {v5}, Landroid/app/NotificationChannel;->getImportance()I

    move-result v2

    const/4 v4, 0x3

    if-lt v2, v4, :cond_d

    invoke-virtual {v5}, Landroid/app/NotificationChannel;->getSound()Landroid/net/Uri;

    move-result-object v2

    if-eqz v2, :cond_d

    invoke-virtual {v5}, Landroid/app/NotificationChannel;->getSound()Landroid/net/Uri;

    move-result-object v2

    sget-object v7, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    invoke-static {v2, v7}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_8

    goto :goto_a

    :cond_8
    invoke-virtual {v5}, Landroid/app/NotificationChannel;->getSound()Landroid/net/Uri;

    move-result-object v2

    sget-object v7, Landroid/provider/Settings$System;->DEFAULT_NOTIFICATION_URI:Landroid/net/Uri;

    invoke-static {v2, v7}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_9

    const/4 v4, 0x2

    goto :goto_b

    :cond_9
    invoke-virtual {v5}, Landroid/app/NotificationChannel;->getSound()Landroid/net/Uri;

    move-result-object v2

    sget-object v5, Lg39/k;->K7:Lp61/c;

    invoke-virtual {v5}, Lp52/b;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_a

    goto :goto_9

    :cond_a
    invoke-virtual {v5}, Lp52/h;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_b
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_c

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lg39/k;

    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v15

    iget-object v7, v7, Lg39/k;->CJ:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "android.resource://"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "/raw/"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v3, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    const/4 v4, 0x3

    if-eqz v3, :cond_b

    goto :goto_b

    :cond_c
    :goto_9
    const/4 v4, 0x4

    goto :goto_b

    :cond_d
    :goto_a
    const/4 v4, 0x5

    :goto_b
    move v15, v4

    goto :goto_c

    :cond_e
    const/4 v4, 0x0

    goto :goto_b

    :goto_c
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v1}, Lg39/k;->F()Z

    move-result v1

    if-eqz v1, :cond_f

    move-object/from16 v16, v0

    :goto_d
    move-object v0, v6

    goto :goto_e

    :cond_f
    const/16 v16, 0x0

    goto :goto_d

    :goto_e
    new-instance v6, Lc70/sv;

    const/16 v17, 0x300

    move-object/from16 v7, p1

    invoke-direct/range {v6 .. v17}, Lc70/sv;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/Boolean;I)V

    invoke-static {v0, v6}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    :cond_10
    return-void
.end method

.method public static G(Lp90/bd;Lp80/t;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;
    .locals 11

    sget-object v5, Lg59/z;->CG:Lg59/z;

    const-string v6, ": "

    const/4 v9, 0x0

    const/4 v10, 0x6

    :try_start_0
    invoke-interface {p1}, Lp80/t;->B()J

    move-result-wide v0

    invoke-static {v0, v1}, Lp80/j;->B9(J)J

    move-result-wide v0

    new-instance v2, Lf34/kj;

    const/4 v3, 0x1

    invoke-direct {v2, p0, v0, v1, v3}, Lf34/kj;-><init>(Ljava/lang/Object;JB)V

    sget-object v0, Lp58/l;->CF:Lp58/l;

    invoke-static {v0, v2}, Lp90/b9;->BM(Lp58/k;Lp69/j;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lp51/m;

    if-nez v4, :cond_0

    sget-object v0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KN:Ljava/util/concurrent/ConcurrentHashMap$KeySetView;

    invoke-virtual {v0, p2}, Ljava/util/concurrent/ConcurrentHashMap$KeySetView;->add(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v7, Lcom/anthropic/claude/core/telemetry/SilentException;

    sget-wide v0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KM:J

    invoke-static {v0, v1}, Lp80/j;->B7(J)Ljava/lang/String;

    move-result-object v8

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " did not answer within "

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " in the FCM service; "

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v7, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    sget-object v3, Lg59/z;->CF:Lg59/z;

    const-string v0, "fcm_lookup_slow"

    filled-new-array {v0, p2}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    const/4 v1, 0x2

    invoke-static {v7, v3, v0, v1}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V

    goto :goto_0

    :catchall_0
    move-exception v3

    goto :goto_1

    :cond_0
    :goto_0
    if-eqz v4, :cond_1

    iget-object v3, v4, Lp51/m;->CF:Ljava/lang/Object;

    invoke-static {v3}, Lp51/m;->B(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_2

    new-instance v4, Lcom/anthropic/claude/core/telemetry/SilentException;

    invoke-static {v0}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v7

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " threw in the FCM service; "

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v4, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    invoke-static {v4, v5, v9, v10}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    const/4 v3, 0x0

    :cond_2
    invoke-interface {p0, v9}, Lp90/c7;->J(Ljava/util/concurrent/CancellationException;)V

    return-object v3

    :goto_1
    :try_start_1
    instance-of v0, v3, Ljava/lang/InterruptedException;

    if-eqz v0, :cond_3

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    goto :goto_2

    :catchall_1
    move-exception v0

    goto :goto_3

    :cond_3
    :goto_2
    instance-of v0, v3, Ljava/util/concurrent/CancellationException;

    if-nez v0, :cond_4

    new-instance v4, Lcom/anthropic/claude/core/telemetry/SilentException;

    invoke-static {v3}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v7

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\'s answer could not be awaited in the FCM service; "

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v4, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    invoke-static {v4, v5, v9, v10}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :cond_4
    invoke-interface {p0, v9}, Lp90/c7;->J(Ljava/util/concurrent/CancellationException;)V

    return-object v9

    :goto_3
    invoke-interface {p0, v9}, Lp90/c7;->J(Ljava/util/concurrent/CancellationException;)V

    throw v0
.end method

.method public static M(Lh45/x;)Lg39/k;
    .locals 5

    iget-object v0, p0, Lh45/x;->K1:Ljava/lang/String;

    sget-object v1, Lg39/k;->K7:Lp61/c;

    new-instance v2, Lp52/d;

    const/4 v3, 0x0

    invoke-direct {v2, v1, v3}, Lp52/d;-><init>(Ljava/lang/Object;B)V

    :cond_0
    invoke-virtual {v2}, Lp52/d;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual {v2}, Lp52/d;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v3, v1

    check-cast v3, Lg39/k;

    iget-object v4, v3, Lg39/k;->CF:Ljava/lang/String;

    invoke-static {v0, v4}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2

    invoke-virtual {v3}, Lg39/k;->B()Ljava/lang/String;

    move-result-object v3

    invoke-static {v0, v3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :cond_2
    :goto_0
    check-cast v1, Lg39/k;

    if-nez v1, :cond_3

    iget-object p0, p0, Lh45/x;->KF:Lg39/s;

    invoke-static {p0}, Lg39/b5;->M(Lg39/s;)Lg39/k;

    move-result-object p0

    return-object p0

    :cond_3
    return-object v1
.end method

.method public static X(Ljava/lang/String;Ljava/lang/String;)Lg53/q;
    .locals 1

    invoke-static {p0}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p1}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v0, Lg53/q;

    invoke-direct {v0, p0, p1}, Lg53/q;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method


# virtual methods
.method public final B0()Z
    .locals 7

    new-instance v0, Ld37/kl;

    invoke-direct {v0, p0}, Ld37/kl;-><init>(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;)V

    const-string v3, "PlayServicesStatusProvider"

    const-string v4, "the artifact-sharing card\'s tap is treated as a link from outside the app"

    invoke-virtual {p0, v3, v4, v0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B8(Ljava/lang/String;Ljava/lang/String;Lp69/g;)Lp90/bf;

    move-result-object p0

    const/4 v0, 0x0

    if-eqz p0, :cond_0

    invoke-static {}, Lp80/s;->C()J

    move-result-wide v0

    sget-wide v5, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KM:J

    invoke-static {v0, v1, v5, v6}, Lp80/v;->L(JJ)J

    move-result-wide v0

    new-instance v2, Lp80/v;

    invoke-direct {v2, v0, v1}, Lp80/v;-><init>(J)V

    invoke-static {p0, v2, v3, v4}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->G(Lp90/bd;Lp80/t;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc70/bg;

    :cond_0
    sget-object v1, Lc70/bg;->CH:Lc70/bg;

    if-ne v0, v1, :cond_1

    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public final varargs B1(Ljava/lang/String;[Lg59/b2;)V
    .locals 2

    iget-boolean p0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KK:Z

    if-eqz p0, :cond_0

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    array-length v0, p2

    invoke-static {p2, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lg59/b2;

    const-string v1, "Log"

    invoke-static {p1, v0, v1}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public final B2(Lg39/k;)Landroid/app/NotificationChannel;
    .locals 2

    new-instance v0, Lp4/bp;

    invoke-direct {v0, p0}, Lp4/bp;-><init>(Landroid/content/Context;)V

    const-class v1, Landroid/app/NotificationManager;

    invoke-virtual {p0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/app/NotificationManager;

    if-eqz p0, :cond_1

    iget-boolean v1, p1, Lg39/k;->CH:Z

    if-eqz v1, :cond_0

    const/4 p0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Lg39/k;->B()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Landroid/app/NotificationManager;->getNotificationChannel(Ljava/lang/String;)Landroid/app/NotificationChannel;

    move-result-object p0

    :goto_0
    if-eqz p0, :cond_1

    invoke-virtual {p0}, Landroid/app/NotificationChannel;->getId()Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_2

    :cond_1
    iget-object p0, p1, Lg39/k;->CF:Ljava/lang/String;

    :cond_2
    iget-object p1, v0, Lp4/bp;->B:Landroid/app/NotificationManager;

    invoke-virtual {p1, p0}, Landroid/app/NotificationManager;->getNotificationChannel(Ljava/lang/String;)Landroid/app/NotificationChannel;

    move-result-object p0

    return-object p0
.end method

.method public final B5(Lh45/x;)V
    .locals 21

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    iget-object v2, v1, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KL:Lo96/r;

    if-eqz v2, :cond_17

    iget-object v3, v1, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K9:Lp51/p;

    invoke-virtual {v3}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lh45/j;

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    check-cast v3, Lc66/h;

    iget-boolean v3, v3, Lc66/h;->CK:Z

    const/4 v5, 0x1

    if-ne v3, v5, :cond_0

    iget-object v3, v0, Lh45/x;->K4:Ljava/lang/String;

    if-nez v3, :cond_0

    goto :goto_0

    :cond_0
    move-object v2, v4

    :goto_0
    if-nez v2, :cond_1

    goto/16 :goto_11

    :cond_1
    invoke-virtual {v2}, Lo96/r;->B4()Li98/b;

    move-result-object v3

    if-nez v3, :cond_2

    goto/16 :goto_11

    :cond_2
    iget-object v5, v0, Lh45/x;->K2:Li91/l;

    if-eqz v5, :cond_3

    invoke-static {v5}, Lh02/c;->BN(Li91/l;)Li91/c;

    move-result-object v5

    goto :goto_1

    :cond_3
    move-object v5, v4

    :goto_1
    iget-object v6, v0, Lh45/x;->K2:Li91/l;

    if-eqz v6, :cond_4

    invoke-static {v6}, Lh02/c;->B2(Li91/l;)Lh45/m;

    move-result-object v6

    if-eqz v6, :cond_4

    iget-object v6, v6, Lh45/m;->B:Li91/d;

    goto :goto_2

    :cond_4
    move-object v6, v4

    :goto_2
    if-eqz v5, :cond_5

    iget-object v7, v5, Li91/c;->B:Ljava/lang/String;

    goto :goto_3

    :cond_5
    move-object v7, v4

    :goto_3
    if-eqz v6, :cond_6

    iget-object v8, v6, Li91/d;->B:Ljava/lang/String;

    goto :goto_4

    :cond_6
    move-object v8, v4

    :goto_4
    iget-object v9, v0, Lh45/x;->KC:Ljava/lang/String;

    filled-new-array {v7, v8, v9}, [Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Lp52/t;->C0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v7

    check-cast v7, Ljava/util/ArrayList;

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v8

    const/4 v9, 0x0

    move v10, v9

    :cond_7
    if-ge v10, v8, :cond_8

    invoke-virtual {v7, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v11

    add-int/lit8 v10, v10, 0x1

    move-object v12, v11

    check-cast v12, Ljava/lang/String;

    invoke-virtual {v12}, Ljava/lang/String;->length()I

    move-result v12

    if-lez v12, :cond_7

    goto :goto_5

    :cond_8
    move-object v11, v4

    :goto_5
    check-cast v11, Ljava/lang/String;

    if-eqz v5, :cond_9

    iget-object v7, v5, Li91/c;->C:Ljava/lang/String;

    goto :goto_6

    :cond_9
    move-object v7, v4

    :goto_6
    if-eqz v6, :cond_a

    iget-object v6, v6, Li91/d;->C:Ljava/lang/String;

    goto :goto_7

    :cond_a
    move-object v6, v4

    :goto_7
    iget-object v8, v0, Lh45/x;->KD:Ljava/lang/String;

    filled-new-array {v7, v6, v8}, [Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Lp52/t;->C0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v6

    check-cast v6, Ljava/util/ArrayList;

    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v7

    :cond_b
    if-ge v9, v7, :cond_c

    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    add-int/lit8 v9, v9, 0x1

    move-object v10, v8

    check-cast v10, Ljava/lang/String;

    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v10

    if-lez v10, :cond_b

    goto :goto_8

    :cond_c
    move-object v8, v4

    :goto_8
    check-cast v8, Ljava/lang/String;

    invoke-virtual {v1, v11}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->T(Ljava/lang/String;)Z

    move-result v6

    if-nez v6, :cond_17

    invoke-virtual {v1, v11}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->V(Ljava/lang/String;)Z

    move-result v6

    if-nez v6, :cond_17

    if-eqz v5, :cond_f

    iget-object v5, v5, Li91/c;->D:Ljava/lang/String;

    sget-object v6, Lk32/cm;->B:Lk32/cm;

    invoke-static {v5}, Lk32/cm;->C(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_d

    goto :goto_9

    :cond_d
    move-object v5, v4

    :goto_9
    if-eqz v5, :cond_e

    goto :goto_a

    :cond_e
    move-object v5, v4

    :goto_a
    if-nez v5, :cond_f

    goto/16 :goto_11

    :cond_f
    iget-object v5, v2, Lo96/r;->CF:Landroid/os/Bundle;

    const-string v6, "google.message_id"

    invoke-virtual {v5, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    if-nez v7, :cond_10

    const-string v7, "message_id"

    invoke-virtual {v5, v7}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    :cond_10
    const-string v5, ""

    if-nez v7, :cond_11

    move-object v7, v5

    :cond_11
    if-eqz v11, :cond_12

    move-object v13, v11

    goto :goto_b

    :cond_12
    move-object v13, v4

    :goto_b
    if-eqz v8, :cond_13

    move-object v14, v8

    goto :goto_c

    :cond_13
    move-object v14, v4

    :goto_c
    iget-object v9, v3, Li98/b;->B:Ljava/lang/String;

    if-nez v9, :cond_14

    move-object v15, v5

    goto :goto_d

    :cond_14
    move-object v15, v9

    :goto_d
    iget-object v9, v3, Li98/b;->C:Ljava/lang/String;

    if-nez v9, :cond_15

    move-object/from16 v16, v5

    goto :goto_e

    :cond_15
    move-object/from16 v16, v9

    :goto_e
    invoke-static {v0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->M(Lh45/x;)Lg39/k;

    move-result-object v17

    iget-object v0, v3, Li98/b;->D:Ljava/lang/String;

    if-nez v0, :cond_16

    move-object/from16 v18, v7

    goto :goto_f

    :cond_16
    move-object/from16 v18, v0

    :goto_f
    invoke-virtual {v2}, Lo96/r;->S()Ljava/util/HashMap;

    move-result-object v0

    new-instance v2, Lp51/k;

    invoke-direct {v2, v6, v7}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v0, v2}, Lp52/bk;->BL(Ljava/util/Map;Lp51/k;)Ljava/util/Map;

    move-result-object v19

    new-instance v12, Ld54/v7;

    const/16 v20, 0xb

    invoke-direct/range {v12 .. v20}, Ld54/v7;-><init>(Ljava/lang/String;Ljava/io/Serializable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    :try_start_0
    invoke-virtual {v1, v11}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B6(Ljava/lang/String;)Lf44/kk;

    move-result-object v0

    invoke-static {v1, v12, v0}, Lf04/f0;->D5(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;Ld54/v7;Lf44/kk;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-static {v11, v8}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B9(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    move-object v4, v0

    goto :goto_10

    :catch_0
    move-exception v0

    const-string v2, "session"

    invoke-static {v2, v0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B3(Ljava/lang/String;Ljava/lang/SecurityException;)V

    :goto_10
    new-instance v0, Lg59/b2;

    const-string v2, "shown"

    invoke-direct {v0, v2, v4}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v0}, [Lg59/b2;

    move-result-object v0

    const-string v2, "FCM: a push Firebase passed to the app while it is covered"

    invoke-virtual {v1, v2, v0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B1(Ljava/lang/String;[Lg59/b2;)V

    :cond_17
    :goto_11
    return-void
.end method

.method public final B6(Ljava/lang/String;)Lf44/kk;
    .locals 9

    const-class v0, Lg33/m;

    const/4 v8, 0x0

    invoke-static {v0, v8}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lg33/m;

    invoke-virtual {p0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->L()Lg56/g;

    move-result-object v0

    check-cast v0, Lg56/b9;

    invoke-virtual {v0}, Lg56/b9;->W()Ljava/util/LinkedHashSet;

    move-result-object v0

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_0
    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v0, v6

    check-cast v0, Lk32/c;

    iget-object v4, v0, Lk32/c;->B:Ljava/lang/String;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {v4, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    :cond_1
    invoke-virtual {p0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->L()Lg56/g;

    move-result-object v0

    invoke-static {v0, v4}, Lf08/b;->C1(Lg56/g;Ljava/lang/String;)Lg33/h;

    move-result-object v0

    if-eqz v0, :cond_0

    :try_start_0
    iget-object v0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->JZ:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg53/m;

    invoke-virtual {v0, v4}, Lg53/m;->B7(Ljava/lang/String;)Lg16/b2;

    move-result-object v0

    const/4 v4, 0x0

    if-eqz v0, :cond_2

    const-class v1, Lg37/v;

    invoke-virtual {v0, v1, v8}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg37/v;

    check-cast v0, Li17/p;

    invoke-virtual {v0}, Li17/p;->R()Lg37/b0;

    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    new-instance v4, Lp51/l;

    invoke-direct {v4, v0}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    :cond_2
    :goto_1
    invoke-static {v4}, Lp51/m;->B(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_3

    new-instance v1, Lcom/anthropic/claude/core/telemetry/SilentException;

    invoke-static {v0}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    const-string v7, "FCM: could not read the saved session of an account whose sign-out was cut off, so its push may show: "

    invoke-virtual {v7, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    sget-object v0, Lg59/z;->CG:Lg59/z;

    const/4 v7, 0x6

    invoke-static {v1, v0, v8, v7}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V

    :cond_3
    instance-of v0, v4, Lp51/l;

    nop

    if-eqz v0, :cond_4

    const/4 v4, 0x0

    :cond_4
    check-cast v4, Lg37/b0;

    sget-object v0, Lg37/w;->CH:Lg37/w;

    invoke-static {v4, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_5
    new-instance v0, Lf44/kk;

    move-object v1, p0

    move-object v4, p1

    const/16 v5, 0x14

    invoke-direct/range {v0 .. v5}, Lf44/kk;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    return-object v0
.end method

.method public final B8(Ljava/lang/String;Ljava/lang/String;Lp69/g;)Lp90/bf;
    .locals 5

    const/4 v4, 0x0

    :try_start_0
    iget-object p0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KC:Lp96/f;

    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v1, Lg12/j;

    invoke-virtual {v0, v1, v4}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    new-instance v1, Le54/bf;

    const/4 v2, 0x3

    invoke-direct {v1, p3, v2}, Le54/bf;-><init>(Lp69/g;B)V

    const/4 v2, 0x2

    invoke-static {p0, v0, v4, v1, v2}, Lp90/b9;->M(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/bf;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v0

    :catchall_0
    move-exception v0

    new-instance v3, Lcom/anthropic/claude/core/telemetry/SilentException;

    invoke-static {v0}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    const-string v1, " could not be asked in the FCM service; "

    const-string v2, ": "

    invoke-static {p1, v1, p2, v2, v0}, Ld98/fq;->B5(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v3, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    sget-object v0, Lg59/z;->CG:Lg59/z;

    const/4 v1, 0x6

    invoke-static {v3, v0, v4, v1}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V

    return-object v4
.end method

.method public final C(Landroid/content/Intent;)V
    .locals 6

    const-string v0, "gcm.n.android_channel_id"

    invoke-static {p1, v0}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_0

    const-string v1, "gcm.notification.android_channel_id"

    invoke-static {p1, v1}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :cond_0
    sget-object v2, Lg39/k;->K7:Lp61/c;

    new-instance v3, Lp52/d;

    const/4 v4, 0x0

    invoke-direct {v3, v2, v4}, Lp52/d;-><init>(Ljava/lang/Object;B)V

    :cond_1
    invoke-virtual {v3}, Lp52/d;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-virtual {v3}, Lp52/d;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v4, v2

    check-cast v4, Lg39/k;

    iget-object v5, v4, Lg39/k;->CF:Ljava/lang/String;

    invoke-static {v1, v5}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3

    invoke-virtual {v4}, Lg39/k;->B()Ljava/lang/String;

    move-result-object v4

    invoke-static {v1, v4}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    goto :goto_0

    :cond_2
    const/4 v2, 0x0

    :cond_3
    :goto_0
    check-cast v2, Lg39/k;

    if-eqz v2, :cond_4

    const-string v1, "needs_you"

    invoke-static {p1, v1}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    move-result v1

    invoke-virtual {p0, v1, v2}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->H(ZLg39/k;)Lg39/k;

    move-result-object v1

    invoke-static {p0, v1}, Lg39/q;->Q(Landroid/content/Context;Lg39/k;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    :cond_4
    invoke-super {p0, p1}, Lcom/google/firebase/messaging/FirebaseMessagingService;->C(Landroid/content/Intent;)V

    return-void
.end method

.method public final D(Lo96/r;)V
    .locals 21

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    iput-object v2, v1, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KL:Lo96/r;

    invoke-virtual {v2}, Lo96/r;->S()Ljava/util/HashMap;

    move-result-object v0

    const-string v3, "notification_feature_category"

    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_0

    const-string v0, ""

    :cond_0
    sget-object v3, Lg39/s;->K5:Lp61/c;

    new-instance v4, Lp52/d;

    const/4 v5, 0x0

    invoke-direct {v4, v3, v5}, Lp52/d;-><init>(Ljava/lang/Object;B)V

    :cond_1
    invoke-virtual {v4}, Lp52/d;->hasNext()Z

    move-result v3

    const/4 v7, 0x0

    if-eqz v3, :cond_2

    invoke-virtual {v4}, Lp52/d;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v6, v3

    check-cast v6, Lg39/s;

    iget-object v6, v6, Lg39/s;->CF:Ljava/lang/String;

    invoke-virtual {v6, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    goto :goto_0

    :cond_2
    move-object v3, v7

    :goto_0
    check-cast v3, Lg39/s;

    iget-object v0, v1, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->CP:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object v4, v0

    check-cast v4, Lc68/b1;

    invoke-virtual {v2}, Lo96/r;->S()Ljava/util/HashMap;

    move-result-object v6

    const-string v8, "organization_uuid"

    :try_start_0
    sget-object v0, Lq14/b4;->Companion:Lq14/b3;

    invoke-virtual {v0}, Lq14/b3;->serializer()Lq09/d;

    move-result-object v0

    check-cast v0, Lq09/c;

    const-string v9, "payload"

    invoke-virtual {v6, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    if-nez v9, :cond_3

    const-string v9, ""

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_3
    :goto_1
    invoke-static {v0, v9}, Lc21/g;->B(Lq09/c;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    const-string v9, "request"

    invoke-static {v0, v9}, Lp52/bk;->B9(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq14/n;

    invoke-static {v0}, Lq14/p;->P(Lq14/n;)Lq14/b4;

    move-result-object v0

    invoke-static {v0, v8}, Lp52/bk;->B9(Ljava/util/Map;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq14/n;

    invoke-static {v0}, Lq14/p;->Q(Lq14/n;)Lq14/b9;

    move-result-object v0

    invoke-static {v0}, Lq14/p;->J(Lq14/b9;)Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_3

    :goto_2
    new-instance v9, Lp51/l;

    invoke-direct {v9, v0}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    move-object v0, v9

    :goto_3
    nop

    instance-of v9, v0, Lp51/l;

    if-eqz v9, :cond_4

    move-object v0, v7

    :cond_4
    check-cast v0, Ljava/lang/String;

    const/4 v9, 0x3

    new-array v9, v9, [Ljava/lang/String;

    invoke-virtual {v6, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    aput-object v8, v9, v5

    const-string v8, "ccr_organization_id"

    invoke-virtual {v6, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    const/4 v8, 0x1

    aput-object v6, v9, v8

    const/4 v6, 0x2

    aput-object v0, v9, v6

    invoke-static {v9}, Lp52/t;->C0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v9

    if-eqz v9, :cond_6

    :cond_5
    move v0, v8

    goto :goto_4

    :cond_6
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v9

    move v10, v5

    :cond_7
    if-ge v10, v9, :cond_5

    invoke-virtual {v0, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v11

    add-int/lit8 v10, v10, 0x1

    check-cast v11, Ljava/lang/String;

    invoke-static {v11}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v12

    if-nez v12, :cond_7

    invoke-interface {v4, v11}, Lc68/b1;->F(Ljava/lang/String;)Z

    move-result v11

    if-eqz v11, :cond_7

    move v0, v5

    :goto_4
    iput-boolean v0, v1, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KK:Z

    const-string v0, "FCM received"

    const-string v4, "priority"

    iget-object v9, v2, Lo96/r;->CF:Landroid/os/Bundle;

    const-string v10, "google.delivered_priority"

    invoke-virtual {v9, v10}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    if-nez v10, :cond_9

    const-string v10, "1"

    const-string v11, "google.priority_reduced"

    invoke-virtual {v9, v11}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v10, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_8

    :goto_5
    move v9, v6

    goto :goto_6

    :cond_8
    const-string v10, "google.priority"

    invoke-virtual {v9, v10}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    :cond_9
    const-string v9, "high"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_a

    move v9, v8

    goto :goto_6

    :cond_a
    const-string v9, "normal"

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_b

    goto :goto_5

    :cond_b
    move v9, v5

    :goto_6
    invoke-static {v9}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->BC(I)Lg59/m;

    move-result-object v9

    invoke-static {v4, v9}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v4

    const-string v9, "original_priority"

    iget-object v10, v2, Lo96/r;->CF:Landroid/os/Bundle;

    const-string v11, "google.original_priority"

    invoke-virtual {v10, v11}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    if-nez v11, :cond_c

    const-string v11, "google.priority"

    invoke-virtual {v10, v11}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    :cond_c
    const-string v10, "high"

    invoke-virtual {v10, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_d

    move v10, v8

    goto :goto_7

    :cond_d
    const-string v10, "normal"

    invoke-virtual {v10, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_e

    move v10, v6

    goto :goto_7

    :cond_e
    move v10, v5

    :goto_7
    invoke-static {v10}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->BC(I)Lg59/m;

    move-result-object v10

    invoke-static {v9, v10}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v9

    const-string v10, "feature_category"

    if-eqz v3, :cond_f

    iget-object v3, v3, Lg39/s;->CF:Ljava/lang/String;

    goto :goto_8

    :cond_f
    move-object v3, v7

    :goto_8
    if-eqz v3, :cond_10

    new-instance v11, Lg59/m;

    invoke-direct {v11, v3}, Lg59/m;-><init>(Ljava/lang/String;)V

    goto :goto_9

    :cond_10
    move-object v11, v7

    :goto_9
    if-nez v11, :cond_11

    const-string v3, "other"

    new-instance v11, Lg59/m;

    invoke-direct {v11, v3}, Lg59/m;-><init>(Ljava/lang/String;)V

    :cond_11
    invoke-static {v10, v11}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v3

    filled-new-array {v4, v9, v3}, [Lg59/b2;

    move-result-object v3

    invoke-virtual {v1, v0, v3}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B1(Ljava/lang/String;[Lg59/b2;)V

    invoke-virtual {v2}, Lo96/r;->S()Ljava/util/HashMap;

    move-result-object v0

    const-string v3, "the release token of an account that left may not be saved until its next push"

    const-string v4, "ReleaseTokens"

    const-string v9, "itbl"

    invoke-virtual {v0, v9}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v9

    const/16 v10, 0xa

    if-nez v9, :cond_18

    const-string v9, "notification_feature_category"

    invoke-virtual {v0, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    const-string v11, "marketing"

    invoke-static {v9, v11}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_12

    goto/16 :goto_c

    :cond_12
    const-string v9, "release_token"

    invoke-virtual {v0, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    if-eqz v9, :cond_18

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v11

    if-gt v8, v11, :cond_13

    const/16 v12, 0x81

    if-ge v11, v12, :cond_13

    move v11, v5

    :goto_a
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v12

    if-ge v11, v12, :cond_14

    invoke-virtual {v9, v11}, Ljava/lang/String;->charAt(I)C

    move-result v12

    const/16 v13, 0x21

    if-gt v13, v12, :cond_13

    const/16 v13, 0x7f

    if-ge v12, v13, :cond_13

    add-int/lit8 v11, v11, 0x1

    goto :goto_a

    :cond_13
    move-object v9, v7

    :cond_14
    if-nez v9, :cond_15

    goto :goto_c

    :cond_15
    const-string v11, "account_uuid"

    invoke-virtual {v0, v11}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_18

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v11

    if-lez v11, :cond_16

    goto :goto_b

    :cond_16
    move-object v0, v7

    :goto_b
    if-nez v0, :cond_17

    goto :goto_c

    :cond_17
    invoke-virtual {v1}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->L()Lg56/g;

    move-result-object v11

    check-cast v11, Lg56/b9;

    invoke-virtual {v11}, Lg56/b9;->P()Ljava/util/LinkedHashSet;

    move-result-object v11

    if-eqz v11, :cond_18

    invoke-static {v11, v0}, Lz7/d;->B6(Ljava/util/LinkedHashSet;Ljava/lang/String;)Z

    move-result v11

    if-nez v11, :cond_18

    new-instance v11, Lf65/l;

    invoke-direct {v11, v1, v0, v9, v10}, Lf65/l;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v1, v4, v3, v11}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B8(Ljava/lang/String;Ljava/lang/String;Lp69/g;)Lp90/bf;

    move-result-object v0

    if-eqz v0, :cond_18

    invoke-static {}, Lp80/s;->C()J

    move-result-wide v11

    sget-wide v13, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KM:J

    invoke-static {v11, v12, v13, v14}, Lp80/v;->L(JJ)J

    move-result-wide v11

    new-instance v9, Lp80/v;

    invoke-direct {v9, v11, v12}, Lp80/v;-><init>(J)V

    invoke-static {v0, v9, v4, v3}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->G(Lp90/bd;Lp80/t;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp51/b2;

    :cond_18
    :goto_c
    invoke-virtual {v2}, Lo96/r;->S()Ljava/util/HashMap;

    move-result-object v0

    const-string v3, "notif_clear"

    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    sget-object v4, Lg39/r;->CG:Ljava/util/Set;

    const-string v4, "other_session_asked"

    invoke-static {v3, v4}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    const-wide/16 v11, 0x0

    if-nez v3, :cond_1a

    :cond_19
    :goto_d
    move-object v9, v7

    goto/16 :goto_11

    :cond_1a
    const-string v3, "notification_feature_category"

    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    const-string v4, "bogosort"

    invoke-static {v3, v4}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_19

    const-string v3, "itbl"

    invoke-virtual {v0, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1b

    goto :goto_d

    :cond_1b
    const-string v3, "title"

    invoke-virtual {v0, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_19

    const-string v3, "body"

    invoke-virtual {v0, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1c

    goto :goto_d

    :cond_1c
    const-string v3, "account_uuid"

    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    if-eqz v3, :cond_19

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v4

    if-lez v4, :cond_1d

    goto :goto_e

    :cond_1d
    move-object v3, v7

    :goto_e
    if-nez v3, :cond_1e

    goto :goto_d

    :cond_1e
    const-string v4, "ccr_notif_group_id"

    invoke-virtual {v0, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    if-eqz v4, :cond_19

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v9

    if-lez v9, :cond_1f

    goto :goto_f

    :cond_1f
    move-object v4, v7

    :goto_f
    if-nez v4, :cond_20

    goto :goto_d

    :cond_20
    new-instance v9, Lg42/g;

    const-string v13, "needs_you_kind"

    invoke-virtual {v0, v13}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/String;

    const-string v13, "notif_created_ms"

    invoke-virtual {v0, v13}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_21

    invoke-static {v0, v10}, Lp79/b5;->C9(Ljava/lang/String;I)Ljava/lang/Long;

    move-result-object v0

    if-eqz v0, :cond_21

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v13

    cmp-long v13, v13, v11

    if-lez v13, :cond_21

    goto :goto_10

    :cond_21
    move-object v0, v7

    :goto_10
    if-eqz v0, :cond_19

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v13

    invoke-direct {v9, v3, v4, v13, v14}, Lg42/g;-><init>(Ljava/lang/String;Ljava/lang/String;J)V

    :goto_11
    if-eqz v9, :cond_29

    invoke-virtual {v2}, Lo96/r;->B5()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    cmp-long v2, v2, v11

    if-lez v2, :cond_22

    move-object v7, v0

    :cond_22
    iget-wide v2, v9, Lg42/g;->D:J

    if-eqz v7, :cond_24

    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    cmp-long v0, v6, v2

    if-lez v0, :cond_23

    goto :goto_12

    :cond_23
    move-wide v2, v6

    :cond_24
    :goto_12
    sget-object v0, Lg42/bj;->B:Ljava/util/HashMap;

    iget-object v0, v9, Lg42/g;->B:Ljava/lang/String;

    iget-object v4, v9, Lg42/g;->C:Ljava/lang/String;

    const-class v6, Landroid/app/NotificationManager;

    invoke-virtual {v1, v6}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroid/app/NotificationManager;

    if-nez v6, :cond_25

    goto :goto_15

    :cond_25
    const-string v7, ":other-session-asked"

    invoke-static {v0, v4, v7}, Lg42/bj;->L(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v4

    const-string v7, "other_session_asked_withdrawn_up_to"

    invoke-virtual {v1, v7, v5}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v7

    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v9

    invoke-interface {v7, v9, v11, v12}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v9

    cmp-long v9, v2, v9

    if-lez v9, :cond_26

    invoke-interface {v7}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v9

    invoke-interface {v7, v9, v2, v3}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    invoke-interface {v7}, Landroid/content/SharedPreferences$Editor;->commit()Z

    :cond_26
    sget-object v7, Lg42/bj;->B:Ljava/util/HashMap;

    monitor-enter v7

    :try_start_1
    invoke-static {v6, v4, v0}, Lg42/bj;->M(Landroid/app/NotificationManager;ILjava/lang/String;)Lg42/f;

    move-result-object v0

    if-eqz v0, :cond_28

    invoke-virtual {v0}, Lg42/f;->B39()Z

    move-result v9

    if-eqz v9, :cond_27

    iget-object v0, v0, Lg42/f;->C:Ljava/lang/Long;

    if-eqz v0, :cond_27

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v9

    cmp-long v0, v9, v2

    if-gtz v0, :cond_27

    move v0, v8

    goto :goto_13

    :cond_27
    move v0, v5

    :goto_13
    if-ne v0, v8, :cond_28

    invoke-virtual {v6, v4}, Landroid/app/NotificationManager;->cancel(I)V

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v7, v0}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    move v5, v8

    goto :goto_14

    :catchall_1
    move-exception v0

    goto :goto_16

    :cond_28
    :goto_14
    monitor-exit v7

    :goto_15
    const-string v0, "FCM: a withdrawal of other_session_asked"

    const-string v2, "removed"

    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    new-instance v4, Lg59/b2;

    invoke-direct {v4, v2, v3}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v4}, [Lg59/b2;

    move-result-object v2

    invoke-virtual {v1, v0, v2}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B1(Ljava/lang/String;[Lg59/b2;)V

    return-void

    :goto_16
    monitor-exit v7

    throw v0

    :cond_29
    invoke-virtual {v2}, Lo96/r;->S()Ljava/util/HashMap;

    move-result-object v0

    const-string v3, "notif_clear"

    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    const-string v4, "targets"

    invoke-static {v3, v4}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_31

    const-string v3, "notification_feature_category"

    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    const-string v4, "notification_clear"

    invoke-static {v3, v4}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_31

    const-string v3, "itbl"

    invoke-virtual {v0, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2a

    goto/16 :goto_1c

    :cond_2a
    const-string v3, "account_uuid"

    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    if-eqz v3, :cond_31

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v4

    if-lez v4, :cond_2b

    goto :goto_17

    :cond_2b
    move-object v3, v7

    :goto_17
    if-nez v3, :cond_2c

    goto :goto_1c

    :cond_2c
    const-string v4, "organization_uuid"

    invoke-virtual {v0, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    if-eqz v4, :cond_31

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v9

    if-lez v9, :cond_2d

    goto :goto_18

    :cond_2d
    move-object v4, v7

    :goto_18
    if-nez v4, :cond_2e

    goto :goto_1c

    :cond_2e
    :try_start_2
    sget-object v9, Lg42/bq;->B:Lq14/w;

    const-string v13, "notif_clear_targets"

    invoke-virtual {v0, v13}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_2f

    const-string v0, ""

    goto :goto_19

    :catchall_2
    move-exception v0

    goto :goto_1a

    :cond_2f
    :goto_19
    iget-object v13, v9, Lq14/c;->C:Lb64/q;

    new-instance v13, Lq13/g;

    sget-object v14, Lq13/c5;->B:Lq13/c5;

    invoke-direct {v13, v14, v8}, Lq13/g;-><init>(Lq09/d;B)V

    invoke-virtual {v9, v13, v0}, Lq14/c;->B(Lq09/c;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Set;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_1b

    :goto_1a
    new-instance v9, Lp51/l;

    invoke-direct {v9, v0}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    move-object v0, v9

    :goto_1b
    invoke-static {v0}, Lp51/m;->B(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v9

    if-nez v9, :cond_30

    check-cast v0, Ljava/util/Set;

    new-instance v9, Lf16/db4;

    invoke-direct {v9, v3, v4, v0}, Lf16/db4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_1d

    :cond_30
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    sget-object v13, Lg59/z;->CG:Lg59/z;

    const-string v14, "NotificationClear: could not read the list of notifications to remove, so none were removed"

    new-array v15, v5, [Lg59/b2;

    const/16 v17, 0x0

    const/16 v18, 0x38

    const/16 v16, 0x0

    invoke-static/range {v13 .. v18}, Lg59/b1;->K(Lg59/z;Ljava/lang/String;[Lg59/b2;Ljava/lang/Enum;Ljava/util/List;I)V

    :cond_31
    :goto_1c
    move-object v9, v7

    :goto_1d
    if-eqz v9, :cond_36

    iget-object v0, v9, Lf16/db4;->CF:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v1, v2}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->T(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_6c

    invoke-virtual {v1, v2}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->V(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_32

    goto/16 :goto_39

    :cond_32
    const-string v3, "project_summary"

    :try_start_3
    sget-object v0, Lg42/bj;->B:Ljava/util/HashMap;

    sget-object v0, Lg42/bd;->B:Ljava/lang/Object;

    new-instance v0, Lf92/gt;

    const/16 v4, 0x11

    invoke-direct {v0, v1, v9, v4}, Lf92/gt;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v0}, Lg42/bd;->B8(Lp69/b;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg42/z;
    :try_end_3
    .catch Ljava/lang/SecurityException; {:try_start_3 .. :try_end_3} :catch_0

    move-object v7, v0

    goto :goto_1e

    :catch_0
    move-exception v0

    invoke-static {v3, v0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B3(Ljava/lang/String;Ljava/lang/SecurityException;)V

    :goto_1e
    if-nez v7, :cond_33

    goto/16 :goto_39

    :cond_33
    invoke-virtual {v1}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K()Lc68/b1;

    move-result-object v0

    if-eqz v0, :cond_34

    new-instance v3, Lc70/st;

    iget-object v4, v9, Lf16/db4;->CG:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    iget-boolean v6, v7, Lg42/z;->B:Z

    invoke-direct {v3, v4, v2, v6, v5}, Lc70/st;-><init>(Ljava/lang/String;Ljava/lang/String;ZB)V

    invoke-static {v0, v3}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    :cond_34
    iget-object v0, v7, Lg42/z;->C:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v2

    :cond_35
    :goto_1f
    if-ge v5, v2, :cond_6c

    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    add-int/lit8 v5, v5, 0x1

    check-cast v3, Lg42/br;

    invoke-virtual {v1}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K()Lc68/b1;

    move-result-object v4

    if-eqz v4, :cond_35

    iget-object v6, v3, Lg42/br;->B:Ljava/lang/String;

    iget-object v3, v3, Lg42/br;->C:Ljava/lang/String;

    invoke-static {v4, v6, v3}, Lj82/g;->BW(Lc68/b1;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1f

    :cond_36
    invoke-virtual {v2}, Lo96/r;->S()Ljava/util/HashMap;

    move-result-object v0

    const-string v3, "notif_clear"

    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    const-string v4, "project_message_deleted"

    invoke-static {v3, v4}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3a

    invoke-static {v0}, Lf07/x;->FB(Ljava/util/HashMap;)Z

    move-result v3

    if-nez v3, :cond_37

    goto :goto_22

    :cond_37
    const-string v3, "ccr_notif_message_id"

    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_3a

    sget-object v3, Lk32/cm;->B:Lk32/cm;

    const-string v3, "cmsg"

    filled-new-array {v3}, [Ljava/lang/String;

    move-result-object v3

    invoke-static {v0, v3}, Lk32/cm;->F(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_38

    goto :goto_20

    :cond_38
    move-object v0, v7

    :goto_20
    if-eqz v0, :cond_39

    new-instance v3, Lk32/dc;

    invoke-direct {v3, v0}, Lk32/dc;-><init>(Ljava/lang/String;)V

    goto :goto_21

    :cond_39
    move-object v3, v7

    :goto_21
    if-eqz v3, :cond_3a

    iget-object v0, v3, Lk32/dc;->B:Ljava/lang/String;

    goto :goto_23

    :cond_3a
    :goto_22
    move-object v0, v7

    :goto_23
    if-eqz v0, :cond_3d

    invoke-virtual {v2}, Lo96/r;->S()Ljava/util/HashMap;

    move-result-object v2

    const-string v3, "account_uuid"

    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-eqz v2, :cond_6c

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_3b

    goto/16 :goto_39

    :cond_3b
    invoke-virtual {v1, v2}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->T(Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_6c

    invoke-virtual {v1, v2}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->V(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_3c

    goto/16 :goto_39

    :cond_3c
    const-string v2, "session"

    :try_start_4
    sget-object v3, Lg42/bd;->B:Ljava/lang/Object;

    invoke-static {v1, v0}, Lg42/bd;->B1(Landroid/content/Context;Ljava/lang/String;)Lg42/br;

    move-result-object v7
    :try_end_4
    .catch Ljava/lang/SecurityException; {:try_start_4 .. :try_end_4} :catch_1

    goto :goto_24

    :catch_1
    move-exception v0

    invoke-static {v2, v0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B3(Ljava/lang/String;Ljava/lang/SecurityException;)V

    :goto_24
    if-eqz v7, :cond_6c

    invoke-virtual {v1}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K()Lc68/b1;

    move-result-object v0

    if-eqz v0, :cond_6c

    iget-object v1, v7, Lg42/br;->B:Ljava/lang/String;

    iget-object v2, v7, Lg42/br;->C:Ljava/lang/String;

    invoke-static {v0, v1, v2}, Lj82/g;->BW(Lc68/b1;Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_39

    :cond_3d
    invoke-virtual {v2}, Lo96/r;->S()Ljava/util/HashMap;

    move-result-object v0

    const-string v3, "notif_clear"

    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    const-string v4, "project_deleted"

    invoke-static {v3, v4}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_41

    invoke-static {v0}, Lf07/x;->FB(Ljava/util/HashMap;)Z

    move-result v3

    if-nez v3, :cond_3e

    goto :goto_27

    :cond_3e
    const-string v3, "ccr_notif_project_id"

    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_41

    sget-object v3, Lk32/cm;->B:Lk32/cm;

    const-string v3, "chan"

    filled-new-array {v3}, [Ljava/lang/String;

    move-result-object v3

    invoke-static {v0, v3}, Lk32/cm;->F(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3f

    goto :goto_25

    :cond_3f
    move-object v0, v7

    :goto_25
    if-eqz v0, :cond_40

    new-instance v3, Lk32/f2;

    invoke-direct {v3, v0}, Lk32/f2;-><init>(Ljava/lang/String;)V

    goto :goto_26

    :cond_40
    move-object v3, v7

    :goto_26
    if-eqz v3, :cond_41

    iget-object v0, v3, Lk32/f2;->B:Ljava/lang/String;

    goto :goto_28

    :cond_41
    :goto_27
    move-object v0, v7

    :goto_28
    if-eqz v0, :cond_43

    invoke-virtual {v2}, Lo96/r;->S()Ljava/util/HashMap;

    move-result-object v2

    const-string v3, "account_uuid"

    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-nez v2, :cond_42

    goto/16 :goto_39

    :cond_42
    sget-object v3, Lg42/bj;->B:Ljava/util/HashMap;

    invoke-static {v1, v2, v0}, Lg42/bj;->D(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_43
    invoke-virtual {v2}, Lo96/r;->S()Ljava/util/HashMap;

    move-result-object v0

    const-string v3, "ccr_notif_unread_count"

    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    const-string v4, "0"

    invoke-static {v3, v4}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4a

    invoke-static {v0}, Lf07/x;->FB(Ljava/util/HashMap;)Z

    move-result v3

    if-nez v3, :cond_44

    goto :goto_2c

    :cond_44
    const-string v3, "account_uuid"

    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    if-eqz v3, :cond_4a

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v4

    if-lez v4, :cond_45

    goto :goto_29

    :cond_45
    move-object v3, v7

    :goto_29
    if-nez v3, :cond_46

    goto :goto_2c

    :cond_46
    const-string v4, "ccr_notif_unread_count_group_id"

    invoke-virtual {v0, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    if-eqz v4, :cond_4a

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v9

    if-lez v9, :cond_47

    goto :goto_2a

    :cond_47
    move-object v4, v7

    :goto_2a
    if-nez v4, :cond_48

    goto :goto_2c

    :cond_48
    const-string v9, "ccr_notif_unread_count_as_of"

    invoke-virtual {v0, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_4a

    invoke-static {v0, v10}, Lp79/b5;->C9(Ljava/lang/String;I)Ljava/lang/Long;

    move-result-object v0

    if-eqz v0, :cond_4a

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v9

    cmp-long v9, v9, v11

    if-lez v9, :cond_49

    goto :goto_2b

    :cond_49
    move-object v0, v7

    :goto_2b
    if-eqz v0, :cond_4a

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v9

    new-instance v0, Lg42/c1;

    invoke-direct {v0, v3, v4, v9, v10}, Lg42/c1;-><init>(Ljava/lang/String;Ljava/lang/String;J)V

    goto :goto_2d

    :cond_4a
    :goto_2c
    move-object v0, v7

    :goto_2d
    if-eqz v0, :cond_4e

    invoke-virtual {v2}, Lo96/r;->B5()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    cmp-long v2, v2, v11

    if-lez v2, :cond_4b

    move-object v7, v4

    :cond_4b
    iget-wide v2, v0, Lg42/c1;->D:J

    if-eqz v7, :cond_4d

    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    cmp-long v6, v4, v2

    if-lez v6, :cond_4c

    goto :goto_2e

    :cond_4c
    move-wide v2, v4

    :cond_4d
    :goto_2e
    move-wide v4, v2

    sget-object v2, Lg42/bj;->B:Ljava/util/HashMap;

    iget-object v2, v0, Lg42/c1;->B:Ljava/lang/String;

    iget-object v3, v0, Lg42/c1;->C:Ljava/lang/String;

    sget-object v0, Lg42/bd;->B:Ljava/lang/Object;

    new-instance v0, Ld38/d6;

    const/4 v6, 0x3

    invoke-direct/range {v0 .. v6}, Ld38/d6;-><init>(Ljava/lang/Object;Ljava/io/Serializable;Ljava/lang/Object;JB)V

    invoke-static {v0}, Lg42/bd;->B8(Lp69/b;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg42/br;

    if-eqz v0, :cond_6c

    invoke-virtual {v1}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K()Lc68/b1;

    move-result-object v1

    if-eqz v1, :cond_6c

    iget-object v2, v0, Lg42/br;->B:Ljava/lang/String;

    iget-object v0, v0, Lg42/br;->C:Ljava/lang/String;

    invoke-static {v1, v2, v0}, Lj82/g;->BW(Lc68/b1;Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_39

    :cond_4e
    invoke-virtual {v2}, Lo96/r;->S()Ljava/util/HashMap;

    move-result-object v0

    const-string v3, "notification_feature_category"

    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    const-string v4, "orbit_widget_refresh"

    invoke-static {v3, v4}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_50

    const-string v3, "itbl"

    invoke-virtual {v0, v3}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4f

    goto :goto_2f

    :cond_4f
    const-string v3, "account_uuid"

    invoke-virtual {v0, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    if-nez v3, :cond_51

    :cond_50
    :goto_2f
    move-object v10, v7

    goto :goto_31

    :cond_51
    const-string v4, "organization_uuid"

    invoke-virtual {v0, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    if-nez v4, :cond_52

    goto :goto_2f

    :cond_52
    const-string v9, "artifact_id"

    invoke-virtual {v0, v9}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    if-eqz v9, :cond_54

    sget-object v10, Lk32/cw;->B:Lp79/v;

    invoke-virtual {v10, v9}, Lp79/v;->H(Ljava/lang/CharSequence;)Z

    move-result v10

    if-eqz v10, :cond_53

    goto :goto_30

    :cond_53
    move-object v9, v7

    :goto_30
    if-nez v9, :cond_55

    goto :goto_2f

    :cond_54
    move-object v9, v7

    :cond_55
    const-string v10, "kind"

    invoke-virtual {v0, v10}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    const-string v10, "widget_data"

    invoke-static {v0, v10}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    new-instance v10, Lh45/bc_;

    invoke-direct {v10, v3, v4, v9, v0}, Lh45/bc_;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    :goto_31
    const/4 v3, 0x6

    if-eqz v10, :cond_58

    invoke-virtual {v1}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B0()Z

    move-result v0

    if-nez v0, :cond_56

    goto/16 :goto_39

    :cond_56
    :try_start_5
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v1, Lh45/bd;

    invoke-virtual {v0, v1, v7}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh45/bd;

    if-eqz v0, :cond_57

    check-cast v0, Lh82/fc;

    invoke-virtual {v0, v10}, Lh82/fc;->D(Lh45/bc_;)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    goto :goto_33

    :catchall_3
    move-exception v0

    goto :goto_32

    :cond_57
    move-object v0, v7

    goto :goto_33

    :goto_32
    new-instance v1, Lp51/l;

    invoke-direct {v1, v0}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    move-object v0, v1

    :goto_33
    invoke-static {v0}, Lp51/m;->B(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_6c

    new-instance v1, Lcom/anthropic/claude/core/telemetry/SilentException;

    invoke-static {v0}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    const-string v2, "WidgetPushListener could not be built or threw in the FCM service: "

    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    sget-object v0, Lg59/z;->CG:Lg59/z;

    invoke-static {v1, v0, v7, v3}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V

    goto/16 :goto_39

    :cond_58
    invoke-virtual {v2}, Lo96/r;->S()Ljava/util/HashMap;

    move-result-object v9

    new-instance v10, Lh45/c;

    invoke-direct {v10, v2, v6}, Lh45/c;-><init>(Lo96/r;B)V

    new-instance v11, Lh45/c;

    invoke-direct {v11, v2, v5}, Lh45/c;-><init>(Lo96/r;B)V

    new-instance v12, Lh45/c;

    invoke-direct {v12, v2, v8}, Lh45/c;-><init>(Lo96/r;B)V

    invoke-virtual {v2}, Lo96/r;->B5()J

    move-result-wide v13

    new-instance v15, Lh45/d;

    invoke-direct {v15, v1, v5}, Lh45/d;-><init>(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;B)V

    new-instance v0, Lh45/d;

    invoke-direct {v0, v1, v8}, Lh45/d;-><init>(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;B)V

    move-object/from16 v16, v0

    invoke-static/range {v9 .. v16}, Lh02/c;->BR(Ljava/util/HashMap;Lh45/c;Lh45/c;Lh45/c;JLh45/d;Lh45/d;)Lh45/x;

    move-result-object v4

    if-nez v4, :cond_59

    const-string v0, "FCM: push has an unknown category or lacks its title or body, dropping"

    new-array v2, v5, [Lg59/b2;

    invoke-virtual {v1, v0, v2}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B1(Ljava/lang/String;[Lg59/b2;)V

    return-void

    :cond_59
    iget-object v0, v1, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K7:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_6d

    iget-object v0, v4, Lh45/x;->K2:Li91/l;

    if-eqz v0, :cond_63

    iget-object v9, v0, Li91/l;->C:Ljava/lang/String;

    sget-object v10, Li91/b;->J:Lc21/b;

    iget-object v11, v10, Lc21/b;->C:Ljava/lang/String;

    invoke-static {v9, v11}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_5a

    const-class v6, Li91/k;

    invoke-static {v6}, Lg51/p;->B(Ljava/lang/Class;)Lg51/n;

    move-result-object v6

    invoke-static {v0, v10, v6}, Lh02/c;->B4(Li91/l;Lc21/b;Lg51/n;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li91/k;

    if-eqz v0, :cond_5b

    new-instance v6, Lh45/b4;

    iget-object v9, v0, Li91/k;->B:Ljava/lang/String;

    iget-object v10, v0, Li91/k;->C:Ljava/lang/String;

    iget-object v0, v0, Li91/k;->D:Ljava/lang/String;

    invoke-direct {v6, v8, v9, v10, v0}, Lh45/b4;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    move-object v9, v6

    goto :goto_34

    :cond_5a
    sget-object v10, Li91/b;->H:Lc21/b;

    iget-object v11, v10, Lc21/b;->C:Ljava/lang/String;

    invoke-static {v9, v11}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_5b

    const-class v9, Li91/j;

    invoke-static {v9}, Lg51/p;->B(Ljava/lang/Class;)Lg51/n;

    move-result-object v9

    invoke-static {v0, v10, v9}, Lh02/c;->B4(Li91/l;Lc21/b;Lg51/n;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li91/j;

    if-eqz v0, :cond_5b

    new-instance v9, Lh45/b4;

    iget-object v10, v0, Li91/j;->B:Ljava/lang/String;

    iget-object v11, v0, Li91/j;->C:Ljava/lang/String;

    iget-object v0, v0, Li91/j;->D:Ljava/lang/String;

    invoke-direct {v9, v6, v10, v11, v0}, Lh45/b4;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_34

    :cond_5b
    move-object v9, v7

    :goto_34
    if-eqz v9, :cond_63

    sget-object v0, Lg59/z;->CG:Lg59/z;

    iget-object v8, v9, Lh45/b4;->JZ:Ljava/lang/String;

    iget v2, v9, Lh45/b4;->JX:I

    iget-object v10, v9, Lh45/b4;->K0:Ljava/lang/String;

    invoke-virtual {v1, v8}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->T(Ljava/lang/String;)Z

    move-result v5

    invoke-virtual {v1}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K()Lc68/b1;

    move-result-object v6

    if-eqz v6, :cond_5c

    new-instance v11, Lc70/sn;

    iget-object v12, v9, Lh45/b4;->K0:Ljava/lang/String;

    iget-object v13, v9, Lh45/b4;->JZ:Ljava/lang/String;

    iget-object v14, v4, Lh45/x;->KF:Lg39/s;

    iget-object v15, v14, Lg39/s;->CF:Ljava/lang/String;

    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v16

    const/16 v17, 0x0

    const/4 v14, 0x0

    invoke-direct/range {v11 .. v17}, Lc70/sn;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;B)V

    invoke-static {v6, v11}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    :cond_5c
    if-nez v5, :cond_6c

    invoke-virtual {v1, v8}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->V(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_5d

    goto/16 :goto_39

    :cond_5d
    invoke-static {v10}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_5e

    new-instance v1, Lcom/anthropic/claude/core/telemetry/SilentException;

    invoke-static {v2}, Lf88/g6;->D(I)Ljava/lang/String;

    move-result-object v2

    const-string v4, " push carried no organization; not posted"

    invoke-virtual {v2, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    invoke-static {v1, v0, v7, v3}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V

    goto/16 :goto_39

    :cond_5e
    iget-object v5, v9, Lh45/b4;->K1:Ljava/lang/String;

    sget-object v6, Lk32/cm;->B:Lk32/cm;

    const-string v6, "trig"

    filled-new-array {v6}, [Ljava/lang/String;

    move-result-object v6

    invoke-static {v5, v6}, Lk32/cm;->F(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_5f

    move-object v13, v5

    goto :goto_35

    :cond_5f
    move-object v13, v7

    :goto_35
    if-nez v13, :cond_60

    new-instance v1, Lcom/anthropic/claude/core/telemetry/SilentException;

    invoke-static {v2}, Lf88/g6;->D(I)Ljava/lang/String;

    move-result-object v2

    const-string v4, " push carried no usable trigger id; not posted"

    invoke-virtual {v2, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    invoke-static {v1, v0, v7, v3}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V

    goto/16 :goto_39

    :cond_60
    const/4 v5, 0x0

    const/16 v6, 0x1c

    const/4 v3, 0x0

    move-object v2, v4

    const/4 v4, 0x0

    invoke-static/range {v1 .. v6}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B4(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;Lh45/x;Ljava/lang/String;Ljava/lang/String;Lg53/q;I)Z

    move-result v0

    move-object v3, v2

    if-nez v0, :cond_61

    goto/16 :goto_39

    :cond_61
    new-instance v11, Lg44/c;

    iget v12, v9, Lh45/b4;->JX:I

    iget-object v14, v9, Lh45/b4;->JZ:Ljava/lang/String;

    iget-object v15, v9, Lh45/b4;->K0:Ljava/lang/String;

    iget-object v0, v3, Lh45/x;->JX:Ljava/lang/String;

    iget-object v2, v3, Lh45/x;->K0:Ljava/lang/String;

    iget-object v4, v3, Lh45/x;->KF:Lg39/s;

    iget-object v5, v3, Lh45/x;->KW:Ljava/lang/String;

    const/16 v6, 0xe

    invoke-static {v1, v3, v7, v7, v6}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B7(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;Lh45/x;Lp90/bf;Lp80/v;I)Lg39/v;

    move-result-object v20

    move-object/from16 v16, v0

    move-object/from16 v17, v2

    move-object/from16 v18, v4

    move-object/from16 v19, v5

    invoke-direct/range {v11 .. v20}, Lg44/c;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lg39/s;Ljava/lang/String;Lg39/v;)V

    const-string v2, "scheduled_task"

    :try_start_6
    sget-object v0, Lg44/b;->B:Lg39/k;

    invoke-virtual {v1, v8}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B6(Ljava/lang/String;)Lf44/kk;

    move-result-object v0

    invoke-static {v1, v11, v0}, Lg44/b;->C(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;Lg44/c;Lf44/kk;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-static {v8, v10}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B9(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_6
    .catch Ljava/lang/SecurityException; {:try_start_6 .. :try_end_6} :catch_2

    move-object v7, v0

    goto :goto_36

    :catch_2
    move-exception v0

    invoke-static {v2, v0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B3(Ljava/lang/String;Ljava/lang/SecurityException;)V

    :goto_36
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v7, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_62

    goto/16 :goto_39

    :cond_62
    iget-object v2, v9, Lh45/b4;->K0:Ljava/lang/String;

    iget-object v0, v9, Lh45/b4;->JZ:Ljava/lang/String;

    iget-object v4, v3, Lh45/x;->KF:Lg39/s;

    sget-object v5, Lg44/b;->B:Lg39/k;

    iget-object v8, v3, Lh45/x;->KW:Ljava/lang/String;

    iget-object v9, v3, Lh45/x;->KP:Ljava/lang/String;

    const/16 v10, 0x30

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v3, v0

    invoke-static/range {v1 .. v10}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->BD(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;Ljava/lang/String;Ljava/lang/String;Lg39/s;Lg39/k;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    goto/16 :goto_39

    :cond_63
    move-object v3, v4

    iget-object v0, v3, Lh45/x;->KF:Lg39/s;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    packed-switch v0, :pswitch_data_0

    invoke-virtual {v1, v3, v8}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->P(Lh45/x;Z)V

    goto/16 :goto_39

    :pswitch_0
    invoke-virtual {v1}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K()Lc68/b1;

    move-result-object v0

    if-eqz v0, :cond_64

    new-instance v8, Lc70/sn;

    const-string v9, ""

    iget-object v2, v3, Lh45/x;->KF:Lg39/s;

    iget-object v12, v2, Lg39/s;->CF:Ljava/lang/String;

    const/4 v14, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v13, 0x0

    invoke-direct/range {v8 .. v14}, Lc70/sn;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;B)V

    invoke-static {v0, v8}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    :cond_64
    iget-object v0, v3, Lh45/x;->JX:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_65

    iget-object v0, v3, Lh45/x;->K0:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_65

    goto/16 :goto_39

    :cond_65
    const/4 v5, 0x0

    const/16 v6, 0x1c

    move-object v2, v3

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static/range {v1 .. v6}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B4(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;Lh45/x;Ljava/lang/String;Ljava/lang/String;Lg53/q;I)Z

    move-result v0

    move-object v11, v2

    if-nez v0, :cond_66

    goto/16 :goto_39

    :cond_66
    new-instance v12, Lg43/b;

    iget-object v4, v11, Lh45/x;->JX:Ljava/lang/String;

    iget-object v14, v11, Lh45/x;->K0:Ljava/lang/String;

    iget-object v15, v11, Lh45/x;->K3:Ljava/lang/String;

    iget-object v0, v11, Lh45/x;->K4:Ljava/lang/String;

    iget-object v2, v11, Lh45/x;->KF:Lg39/s;

    invoke-static {v2}, Lg39/b5;->M(Lg39/s;)Lg39/k;

    move-result-object v17

    move-object/from16 v16, v0

    move-object v13, v4

    invoke-direct/range {v12 .. v17}, Lg43/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lg39/k;)V

    if-eqz v15, :cond_68

    invoke-static {v15}, Lg28/n;->D(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_67

    move-object v0, v15

    goto :goto_37

    :cond_67
    move-object v0, v7

    :goto_37
    if-eqz v0, :cond_68

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v7

    :cond_68
    const-class v0, Landroid/app/NotificationManager;

    invoke-virtual {v1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/NotificationManager;

    if-nez v0, :cond_69

    goto :goto_38

    :cond_69
    if-nez v15, :cond_6a

    move-object v15, v4

    :cond_6a
    invoke-virtual {v15}, Ljava/lang/String;->hashCode()I

    move-result v2

    new-instance v3, Lf92/fc;

    const/16 v5, 0x17

    invoke-direct {v3, v7, v12, v5}, Lf92/fc;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    sget-object v8, Lg39/s;->K0:Lg39/s;

    const/4 v9, 0x0

    const/16 v10, 0x100

    const/4 v6, 0x0

    move-object v7, v3

    move-object v5, v14

    move-object/from16 v3, v17

    invoke-static/range {v1 .. v10}, Lg39/b5;->V(Landroid/content/Context;ILg39/k;Ljava/lang/String;Ljava/lang/String;ILp69/g;Lg39/s;Lp69/j;I)Landroid/app/Notification;

    move-result-object v4

    invoke-virtual {v0, v2, v4}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V

    :goto_38
    const-string v2, ""

    iget-object v4, v11, Lh45/x;->KF:Lg39/s;

    const/4 v9, 0x0

    const/16 v10, 0xf0

    const/4 v3, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object/from16 v1, p0

    move-object/from16 v5, v17

    invoke-static/range {v1 .. v10}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->BD(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;Ljava/lang/String;Ljava/lang/String;Lg39/s;Lg39/k;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    goto :goto_39

    :pswitch_1
    const-string v0, "FCM: push names the app\'s own category permission_needed, dropping"

    new-array v2, v5, [Lg59/b2;

    invoke-virtual {v1, v0, v2}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B1(Ljava/lang/String;[Lg59/b2;)V

    goto :goto_39

    :pswitch_2
    const-string v0, "FCM: push names the app\'s own category ccr_permission_send_failure, dropping"

    new-array v2, v5, [Lg59/b2;

    invoke-virtual {v1, v0, v2}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B1(Ljava/lang/String;[Lg59/b2;)V

    goto :goto_39

    :pswitch_3
    const-string v0, "FCM: push names the app\'s own category tool_approval_send_failure, dropping"

    new-array v2, v5, [Lg59/b2;

    invoke-virtual {v1, v0, v2}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B1(Ljava/lang/String;[Lg59/b2;)V

    goto :goto_39

    :pswitch_4
    move-object v11, v3

    invoke-virtual {v2}, Lo96/r;->S()Ljava/util/HashMap;

    move-result-object v0

    const-string v2, "payload"

    invoke-virtual {v0, v2}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6b

    iget-object v0, v11, Lh45/x;->KC:Ljava/lang/String;

    if-eqz v0, :cond_6b

    invoke-virtual {v1, v11, v5}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->P(Lh45/x;Z)V

    goto :goto_39

    :cond_6b
    invoke-virtual {v1, v11}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->R(Lh45/x;)V

    goto :goto_39

    :pswitch_5
    move-object v11, v3

    invoke-virtual {v1, v11}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->S(Lh45/x;)V

    goto :goto_39

    :pswitch_6
    move-object v11, v3

    invoke-virtual {v1, v11}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->Q(Lh45/x;)V

    :cond_6c
    :goto_39
    return-void

    :cond_6d
    invoke-static {}, Lo80/k;->T()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_6
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final F()V
    .locals 3

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const/4 v0, 0x0

    new-array v0, v0, [Lg59/b2;

    const-string v1, "Log"

    const-string v2, "FCM onNewToken"

    invoke-static {v2, v0, v1}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    iget-object p0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K0:Lp51/h;

    invoke-interface {p0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li92/d;

    check-cast v0, Lh44/t;

    invoke-virtual {v0}, Lh44/t;->G()V

    return-void
.end method

.method public final H(ZLg39/k;)Lg39/k;
    .locals 3

    if-eqz p1, :cond_2

    invoke-virtual {p2}, Lg39/k;->D()Lg39/k;

    move-result-object v2

    if-eqz v2, :cond_2

    const-class v0, Landroid/app/NotificationManager;

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/NotificationManager;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-static {v0, v2}, Lg39/q;->P(Landroid/app/NotificationManager;Lg39/k;)Landroid/app/NotificationChannel;

    move-result-object v1

    :cond_0
    if-nez v1, :cond_1

    const/4 v2, 0x0

    :cond_1
    if-eqz v2, :cond_2

    return-object v2

    :cond_2
    return-object p2
.end method

.method public final K()Lc68/b1;
    .locals 2

    iget-object v0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->CP:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc68/b1;

    iget-boolean v1, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KK:Z

    if-eqz v1, :cond_0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final L()Lg56/g;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K2:Lp51/h;

    invoke-interface {p0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg56/g;

    return-object v0
.end method

.method public final N()Lg39/b7;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K4:Lp51/h;

    invoke-interface {p0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg39/b7;

    return-object v0
.end method

.method public final P(Lh45/x;Z)V
    .locals 30

    move-object/from16 v8, p1

    iget-object v0, v8, Lh45/x;->KF:Lg39/s;

    move-object/from16 v19, v0

    iget-object v10, v0, Lg39/s;->CF:Ljava/lang/String;

    iget-object v15, v8, Lh45/x;->K0:Ljava/lang/String;

    iget-object v14, v8, Lh45/x;->JX:Ljava/lang/String;

    iget-object v11, v8, Lh45/x;->KC:Ljava/lang/String;

    iget-object v7, v8, Lh45/x;->KD:Ljava/lang/String;

    move-object/from16 v9, p0

    invoke-virtual {v9, v11}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->T(Ljava/lang/String;)Z

    move-result v16

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K()Lc68/b1;

    move-result-object v12

    const-string v29, ""

    const/4 v3, 0x0

    const/4 v6, 0x0

    if-eqz v12, :cond_1

    new-instance v0, Lc70/sn;

    move-object/from16 v1, v29

    if-eqz v7, :cond_0

    move-object v1, v7

    :cond_0
    invoke-static/range {v16 .. v16}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    move-object v2, v11

    move-object v4, v10

    invoke-direct/range {v0 .. v6}, Lc70/sn;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;B)V

    invoke-static {v12, v0}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    :cond_1
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->L()Lg56/g;

    move-result-object v0

    check-cast v0, Lg56/b9;

    invoke-virtual {v0}, Lg56/b9;->W()Ljava/util/LinkedHashSet;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->isEmpty()Z

    move-result v0

    const-string v12, "feature_category"

    if-eqz v0, :cond_2

    new-instance v0, Lg59/b2;

    invoke-direct {v0, v12, v10}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v0}, [Lg59/b2;

    move-result-object v0

    const-string v1, "FCM: artifact-sharing push with nobody signed in, not shown"

    invoke-virtual {v9, v1, v0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B1(Ljava/lang/String;[Lg59/b2;)V

    return-void

    :cond_2
    if-nez v16, :cond_12

    invoke-virtual {v9, v11}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->V(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_12

    invoke-static {v14}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-static {v15}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_3

    new-instance v0, Lg59/b2;

    invoke-direct {v0, v12, v10}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v0}, [Lg59/b2;

    move-result-object v0

    const-string v1, "FCM: artifact-sharing push has no words, not shown"

    invoke-virtual {v9, v1, v0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B1(Ljava/lang/String;[Lg59/b2;)V

    return-void

    :cond_3
    move-object v0, v9

    move-object v1, v8

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/16 v5, 0x1c

    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B4(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;Lh45/x;Ljava/lang/String;Ljava/lang/String;Lg53/q;I)Z

    move-result v1

    if-eqz v1, :cond_12

    if-eqz p2, :cond_9

    iget-object v1, v9, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K5:Lp51/h;

    invoke-interface {v1}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Lg37/j;

    iget-object v1, v8, Lh45/x;->K5:Ljava/lang/String;

    sget-object v5, Lh45/k;->B:Ljava/lang/String;

    if-eqz v1, :cond_6

    const-string v2, "/artifacts"

    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_6

    const-string v2, "/"

    invoke-static {v1, v2, v3}, Lp79/b5;->C5(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    if-eqz v2, :cond_5

    const-string v2, "//"

    invoke-static {v1, v2, v3}, Lp79/b5;->C5(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    if-nez v2, :cond_5

    :goto_0
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v2

    if-ge v3, v2, :cond_4

    invoke-virtual {v1, v3}, Ljava/lang/String;->charAt(I)C

    move-result v2

    const/16 v4, 0x5c

    if-eq v2, v4, :cond_5

    invoke-static {v2}, Ljava/lang/Character;->isISOControl(C)Z

    move-result v2

    if-nez v2, :cond_5

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_4
    invoke-static {v1}, Lk26/b8;->B(Ljava/lang/String;)V

    goto :goto_1

    :cond_5
    const/4 v1, 0x0

    :goto_1
    if-nez v1, :cond_7

    goto :goto_2

    :cond_6
    move-object v1, v5

    :cond_7
    invoke-static/range {v16 .. v16}, Lf89/t;->B5(Lg37/j;)Lg37/j;

    move-result-object v2

    invoke-static {v2, v1}, Lf89/t;->BP(Lg37/j;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lg28/n;->D(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_9

    new-instance v3, Lg65/m;

    invoke-direct {v3, v4}, Lg65/m;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    invoke-static {v4}, Lh55/c;->B(Ljava/lang/String;)Lh55/k;

    move-result-object v1

    instance-of v1, v1, Lh55/f;

    if-nez v1, :cond_8

    const/4 v3, 0x0

    :cond_8
    if-eqz v3, :cond_9

    iget-object v3, v3, Lg65/m;->B:Ljava/lang/String;

    goto :goto_3

    :cond_9
    :goto_2
    const/4 v3, 0x0

    :goto_3
    if-eqz p2, :cond_a

    if-nez v3, :cond_a

    new-instance v1, Lg59/b2;

    invoke-direct {v1, v12, v10}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v1}, [Lg59/b2;

    move-result-object v1

    const-string v2, "FCM: artifact-sharing push\'s tap opens the app only: web_path is not a page the app opens on this site"

    invoke-virtual {v9, v2, v1}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B1(Ljava/lang/String;[Lg59/b2;)V

    :cond_a
    invoke-static {v14}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_b

    move-object/from16 v14, v29

    :cond_b
    invoke-static {v15}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_c

    move-object/from16 v15, v29

    :cond_c
    const/16 v16, 0x0

    if-eqz v3, :cond_d

    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v16

    :cond_d
    iget-object v1, v8, Lh45/x;->KW:Ljava/lang/String;

    move-object/from16 v20, v1

    iget-object v1, v8, Lh45/x;->K4:Ljava/lang/String;

    if-nez v1, :cond_e

    if-eqz v11, :cond_e

    invoke-static {v11}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_e

    if-eqz v7, :cond_e

    invoke-static {v7}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_e

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B0()Z

    move-result v1

    const/16 v21, 0x1

    if-nez v1, :cond_f

    :cond_e
    const/16 v21, 0x0

    :cond_f
    iget-boolean v1, v8, Lh45/x;->K6:Z

    move/from16 v22, v1

    iget-object v1, v8, Lh45/x;->K7:Ljava/lang/String;

    move-object/from16 v23, v1

    iget-object v1, v8, Lh45/x;->K8:Ljava/lang/String;

    move-object/from16 v24, v1

    iget-object v1, v8, Lh45/x;->K9:Ljava/lang/String;

    move-object/from16 v25, v1

    iget-object v1, v8, Lh45/x;->KB:Ljava/lang/String;

    move-object/from16 v26, v1

    const/16 v1, 0xe

    invoke-static {v9, v8, v6, v6, v1}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B7(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;Lh45/x;Lp90/bf;Lp80/v;I)Lg39/v;

    move-result-object v27

    iget-boolean v1, v8, Lh45/x;->L2:Z

    invoke-static/range {v19 .. v19}, Lg39/b5;->M(Lg39/s;)Lg39/k;

    move-result-object v2

    invoke-virtual {v9, v1, v2}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->H(ZLg39/k;)Lg39/k;

    move-result-object v28

    new-instance v13, Lg40/d;

    move-object/from16 v17, v11

    move-object/from16 v18, v7

    invoke-direct/range {v13 .. v28}, Lg40/d;-><init>(Ljava/lang/String;Ljava/lang/String;Landroid/net/Uri;Ljava/lang/String;Ljava/lang/String;Lg39/s;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lg39/v;Lg39/k;)V

    :try_start_0
    sget-object v1, Lg40/c;->B:Ljava/util/HashMap;
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_1

    :try_start_1
    invoke-virtual {v9, v11}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B6(Ljava/lang/String;)Lf44/kk;

    move-result-object v1

    invoke-static {v9, v13, v1}, Lg40/c;->C(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;Lg40/d;Lf44/kk;)Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-static {v11, v7}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B9(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_5

    :catch_0
    move-exception v1

    goto :goto_4

    :catch_1
    move-exception v1

    :goto_4
    const-string v2, "artifact_sharing"

    invoke-static {v2, v1}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B3(Ljava/lang/String;Ljava/lang/SecurityException;)V

    const/4 v1, 0x0

    :goto_5
    if-eqz v1, :cond_12

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_10

    new-instance v0, Lg59/b2;

    invoke-direct {v0, v12, v10}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v0}, [Lg59/b2;

    move-result-object v0

    const-string v1, "FCM: artifact-sharing push not shown: its account is signing out or has signed out, or nobody is signed in"

    invoke-virtual {v9, v1, v0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B1(Ljava/lang/String;[Lg59/b2;)V

    return-void

    :cond_10
    if-eqz v7, :cond_11

    move-object/from16 v29, v7

    :cond_11
    iget-object v7, v8, Lh45/x;->KW:Ljava/lang/String;

    iget-object v4, v13, Lg40/d;->S:Lg39/k;

    move-object/from16 v1, v29

    move-object v2, v11

    move-object/from16 v3, v19

    const/4 v5, 0x0

    const/4 v8, 0x0

    const/16 v9, 0xb0

    invoke-static/range {v0 .. v9}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->BD(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;Ljava/lang/String;Ljava/lang/String;Lg39/s;Lg39/k;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    :cond_12
    return-void
.end method

.method public final Q(Lh45/x;)V
    .locals 19

    move-object/from16 v2, p1

    iget-object v8, v2, Lh45/x;->KF:Lg39/s;

    invoke-virtual/range {p0 .. p1}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->Z(Lh45/x;)Li91/c;

    move-result-object v7

    if-nez v7, :cond_0

    goto/16 :goto_a

    :cond_0
    iget-object v0, v7, Li91/c;->B:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v9, 0x0

    if-lez v1, :cond_1

    goto :goto_0

    :cond_1
    move-object v0, v9

    :goto_0
    if-eqz v0, :cond_2

    move-object v4, v0

    goto :goto_1

    :cond_2
    move-object v4, v9

    :goto_1
    iget-object v3, v7, Li91/c;->D:Ljava/lang/String;

    iget-object v0, v7, Li91/c;->B:Ljava/lang/String;

    iget-object v1, v7, Li91/c;->C:Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->X(Ljava/lang/String;Ljava/lang/String;)Lg53/q;

    move-result-object v5

    const/4 v6, 0x4

    move-object/from16 v1, p0

    invoke-static/range {v1 .. v6}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B4(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;Lh45/x;Ljava/lang/String;Ljava/lang/String;Lg53/q;I)Z

    move-result v0

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-nez v0, :cond_4

    invoke-virtual {v1}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->N()Lg39/b7;

    move-result-object v0

    invoke-virtual {v0, v3}, Lg39/b7;->D(Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_3

    iget-object v0, v0, Lg39/b7;->B:Lg74/n;

    iget-object v0, v0, Lg74/n;->Q:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_3

    :try_start_0
    new-instance v0, Lh45/g;

    invoke-direct {v0, v1, v5}, Lh45/g;-><init>(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;B)V

    invoke-static {v0}, Lp90/b9;->BN(Lp69/j;)Ljava/lang/Object;

    iget-object v0, v1, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->CN:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg29/d;

    invoke-virtual {v0}, Lg29/d;->F()Z

    move-result v0
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    xor-int/2addr v0, v5

    goto :goto_2

    :catch_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    move v0, v4

    :goto_2
    if-nez v0, :cond_4

    goto/16 :goto_a

    :cond_3
    return-void

    :cond_4
    iget-object v0, v7, Li91/c;->G:Ljava/lang/String;

    if-eqz v0, :cond_5

    move-object v13, v0

    goto :goto_3

    :cond_5
    move-object v13, v9

    :goto_3
    if-eqz v13, :cond_7

    new-instance v0, Lh34/j0;

    const/4 v3, 0x7

    invoke-direct {v0, v1, v13, v3}, Lh34/j0;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const-string v3, "ChatCompletionMessagesPreferences"

    const-string v6, "the reply\'s notification is shown, even if the user already saw the reply in the app"

    invoke-virtual {v1, v3, v6, v0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B8(Ljava/lang/String;Ljava/lang/String;Lp69/g;)Lp90/bf;

    move-result-object v0

    if-eqz v0, :cond_6

    invoke-static {}, Lp80/s;->C()J

    move-result-wide v10

    sget-wide v14, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KM:J

    invoke-static {v10, v11, v14, v15}, Lp80/v;->L(JJ)J

    move-result-wide v10

    new-instance v4, Lp80/v;

    invoke-direct {v4, v10, v11}, Lp80/v;-><init>(J)V

    invoke-static {v0, v4, v3, v6}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->G(Lp90/bd;Lp80/t;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    :cond_6
    if-eqz v4, :cond_7

    goto/16 :goto_a

    :cond_7
    if-eqz v13, :cond_8

    iget-boolean v0, v2, Lh45/x;->L5:Z

    if-nez v0, :cond_8

    const v0, 0x7f140b15

    invoke-static {v1, v0}, Lg35/f;->F(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v0

    :goto_4
    move-object v4, v0

    move v0, v5

    goto :goto_5

    :cond_8
    iget-object v0, v2, Lh45/x;->JX:Ljava/lang/String;

    goto :goto_4

    :goto_5
    iget-object v5, v2, Lh45/x;->K0:Ljava/lang/String;

    sget-object v3, Lg39/s;->CJ:Lg39/s;

    if-ne v8, v3, :cond_9

    invoke-static {v2}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->M(Lh45/x;)Lg39/k;

    move-result-object v3

    :goto_6
    move-object v6, v3

    goto :goto_7

    :cond_9
    iget-boolean v3, v2, Lh45/x;->L3:Z

    if-eqz v3, :cond_a

    sget-object v3, Lg39/k;->JX:Lg39/k;

    goto :goto_6

    :cond_a
    invoke-static {v8}, Lg39/b5;->M(Lg39/s;)Lg39/k;

    move-result-object v3

    goto :goto_6

    :goto_7
    sget-object v3, Lg39/s;->CH:Lg39/s;

    if-ne v8, v3, :cond_b

    const-string v3, "ResearchPush"

    goto :goto_8

    :cond_b
    const-string v3, "Notification"

    :goto_8
    iget-object v10, v7, Li91/c;->H:Ljava/lang/Boolean;

    sget-object v11, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v10, v11}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    xor-int/2addr v10, v0

    iget-boolean v11, v2, Lh45/x;->L4:Z

    iget-boolean v12, v2, Lh45/x;->L1:Z

    iget-object v14, v2, Lh45/x;->KB:Ljava/lang/String;

    const/16 v0, 0xe

    invoke-static {v1, v2, v9, v9, v0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B7(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;Lh45/x;Lp90/bf;Lp80/v;I)Lg39/v;

    move-result-object v15

    const/16 v16, 0x1

    const/16 v17, 0x20

    move-object v2, v9

    const/4 v9, 0x0

    move-object/from16 v18, v2

    move-object v2, v1

    move-object/from16 v1, v18

    move-object/from16 v18, v7

    move-object v7, v3

    move-object/from16 v3, v18

    invoke-static/range {v2 .. v17}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->BB(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;Li91/c;Ljava/lang/String;Ljava/lang/String;Lg39/k;Ljava/lang/String;Lg39/s;Lg41/k;ZZZLjava/lang/String;Ljava/lang/String;Lg39/v;ZI)Lg41/h;

    move-result-object v4

    iget-object v0, v3, Li91/c;->B:Ljava/lang/String;

    iget-object v5, v3, Li91/c;->C:Ljava/lang/String;

    :try_start_1
    invoke-virtual {v2}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->L()Lg56/g;

    move-result-object v6

    iget-object v7, v2, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K3:Lp51/h;

    invoke-interface {v7}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lg56/d;

    iget-object v9, v3, Li91/c;->B:Ljava/lang/String;

    invoke-virtual {v2, v9}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B6(Ljava/lang/String;)Lf44/kk;

    move-result-object v9

    invoke-static {v2, v4, v6, v7, v9}, Lg41/f;->G(Landroid/content/Context;Lg41/h;Lg56/g;Lg56/d;Lp69/b;)Z

    move-result v6

    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v9

    invoke-static {v0, v5}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B9(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_9

    :catch_1
    move-exception v0

    const-string v5, "chat"

    invoke-static {v5, v0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B3(Ljava/lang/String;Ljava/lang/SecurityException;)V

    move-object v9, v1

    :goto_9
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v9, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_c

    :goto_a
    return-void

    :cond_c
    iget-object v2, v3, Li91/c;->C:Ljava/lang/String;

    iget-object v0, v3, Li91/c;->B:Ljava/lang/String;

    iget-object v5, v4, Lg41/h;->K3:Lg39/k;

    iget-object v7, v3, Li91/c;->D:Ljava/lang/String;

    const/4 v9, 0x0

    const/16 v10, 0xd0

    const/4 v6, 0x0

    move-object v4, v8

    const/4 v8, 0x0

    move-object/from16 v1, p0

    move-object v3, v0

    invoke-static/range {v1 .. v10}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->BD(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;Ljava/lang/String;Ljava/lang/String;Lg39/s;Lg39/k;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method

.method public final R(Lh45/x;)V
    .locals 15

    move-object v0, p0

    move-object/from16 v1, p1

    iget-object v6, v1, Lh45/x;->KF:Lg39/s;

    invoke-virtual/range {p0 .. p1}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->Z(Lh45/x;)Li91/c;

    move-result-object p1

    if-nez p1, :cond_0

    invoke-virtual {v0, v1}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B5(Lh45/x;)V

    return-void

    :cond_0
    move-object/from16 v12, p1

    iget-object v2, v12, Li91/c;->D:Ljava/lang/String;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0x18

    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B4(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;Lh45/x;Ljava/lang/String;Ljava/lang/String;Lg53/q;I)Z

    move-result v2

    if-eqz v2, :cond_2

    iget-object v2, v1, Lh45/x;->JX:Ljava/lang/String;

    iget-object v3, v1, Lh45/x;->K0:Ljava/lang/String;

    iget-boolean v4, v1, Lh45/x;->L2:Z

    sget-object v5, Lg39/k;->CM:Lg39/k;

    invoke-virtual {v0, v4, v5}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->H(ZLg39/k;)Lg39/k;

    move-result-object v4

    iget-object v7, v1, Lh45/x;->KX:Lg41/k;

    iget-boolean v8, v1, Lh45/x;->L4:Z

    const/4 v5, 0x0

    const/16 v10, 0xc

    invoke-static {v0, v1, v5, v5, v10}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B7(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;Lh45/x;Lp90/bf;Lp80/v;I)Lg39/v;

    move-result-object v13

    invoke-virtual {v0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->L()Lg56/g;

    move-result-object v1

    iget-object v5, v12, Li91/c;->B:Ljava/lang/String;

    check-cast v1, Lg56/b9;

    invoke-virtual {v1, v5}, Lg56/b9;->H(Ljava/lang/String;)Lg56/b;

    move-result-object v1

    const/4 v14, 0x1

    if-eqz v1, :cond_1

    const/4 v14, 0x0

    :cond_1
    const-string v5, "ChatPausedPush"

    move-object v1, v12

    move v9, v8

    const/4 v8, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/16 p0, 0x740

    invoke-static/range {v0 .. v15}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->BB(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;Li91/c;Ljava/lang/String;Ljava/lang/String;Lg39/k;Ljava/lang/String;Lg39/s;Lg41/k;ZZZLjava/lang/String;Ljava/lang/String;Lg39/v;ZI)Lg41/h;

    move-result-object v3

    move-object v12, v1

    iget-object v5, v1, Li91/c;->B:Ljava/lang/String;

    iget-object v7, v1, Li91/c;->C:Ljava/lang/String;

    :try_start_0
    invoke-virtual {v0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->L()Lg56/g;

    move-result-object v9

    iget-object v1, v0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K3:Lp51/h;

    invoke-interface {v1}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lg56/d;

    iget-object v1, v12, Li91/c;->B:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B6(Ljava/lang/String;)Lf44/kk;

    move-result-object v1

    invoke-static {v0, v3, v9, v4, v1}, Lg41/f;->G(Landroid/content/Context;Lg41/h;Lg56/g;Lg56/d;Lp69/b;)Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-static {v5, v7}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B9(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    const-string v2, "chat"

    invoke-static {v2, v1}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B3(Ljava/lang/String;Ljava/lang/SecurityException;)V

    const/4 v1, 0x0

    :goto_0
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v1, v2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    :cond_2
    return-void

    :cond_3
    iget-object v4, v12, Li91/c;->C:Ljava/lang/String;

    iget-object v5, v12, Li91/c;->B:Ljava/lang/String;

    iget-object v7, v3, Lg41/h;->K3:Lg39/k;

    iget-object v9, v12, Li91/c;->D:Ljava/lang/String;

    move-object v3, v0

    const/16 v12, 0xd0

    invoke-static/range {v3 .. v12}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->BD(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;Ljava/lang/String;Ljava/lang/String;Lg39/s;Lg39/k;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method

.method public final S(Lh45/x;)V
    .locals 50

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    sget-object v0, Lg39/t;->B:Ljava/util/Set;

    iget-object v0, v2, Lh45/x;->KF:Lg39/s;

    sget-object v3, Lg39/t;->H:Ljava/util/Set;

    invoke-interface {v3, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    const/4 v11, 0x0

    if-eqz v0, :cond_1

    iget-object v0, v2, Lh45/x;->K2:Li91/l;

    if-eqz v0, :cond_0

    invoke-static {v0}, Lh02/c;->BN(Li91/l;)Li91/c;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v11

    :goto_0
    if-eqz v0, :cond_1

    invoke-virtual/range {p0 .. p1}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->R(Lh45/x;)V

    return-void

    :cond_1
    iget-object v0, v2, Lh45/x;->KF:Lg39/s;

    sget-object v3, Lg39/s;->CJ:Lg39/s;

    if-eq v0, v3, :cond_2

    goto :goto_2

    :cond_2
    iget-object v0, v1, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K8:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh45/z;

    if-nez v0, :cond_3

    goto :goto_2

    :cond_3
    iget-object v3, v2, Lh45/x;->K2:Li91/l;

    if-eqz v3, :cond_7

    invoke-static {v3}, Lh02/c;->BN(Li91/l;)Li91/c;

    move-result-object v3

    if-eqz v3, :cond_7

    iget-object v4, v3, Li91/c;->B:Ljava/lang/String;

    invoke-virtual {v1, v4}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->T(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_4

    goto :goto_1

    :cond_4
    move-object v3, v11

    :goto_1
    if-nez v3, :cond_5

    goto :goto_2

    :cond_5
    iget-object v4, v3, Li91/c;->B:Ljava/lang/String;

    iget-object v5, v3, Li91/c;->C:Ljava/lang/String;

    invoke-static {v4, v5}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->X(Ljava/lang/String;Ljava/lang/String;)Lg53/q;

    move-result-object v4

    if-nez v4, :cond_6

    goto :goto_2

    :cond_6
    invoke-virtual {v1}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->N()Lg39/b7;

    move-result-object v5

    iget-object v3, v3, Li91/c;->D:Ljava/lang/String;

    invoke-virtual {v5, v3}, Lg39/b7;->D(Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_7

    invoke-virtual {v0, v4}, Lh45/z;->B(Lg53/q;)Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-virtual/range {p0 .. p1}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->Q(Lh45/x;)V

    return-void

    :cond_7
    :goto_2
    iget-object v0, v2, Lh45/x;->K2:Li91/l;

    if-eqz v0, :cond_8

    invoke-static {v0}, Lh02/c;->B2(Li91/l;)Lh45/m;

    move-result-object v0

    move-object v7, v0

    goto :goto_3

    :cond_8
    move-object v7, v11

    :goto_3
    if-eqz v7, :cond_9

    iget-object v0, v7, Lh45/m;->B:Li91/d;

    move-object v12, v0

    goto :goto_4

    :cond_9
    move-object v12, v11

    :goto_4
    if-eqz v12, :cond_a

    iget-object v0, v12, Li91/d;->B:Ljava/lang/String;

    goto :goto_5

    :cond_a
    move-object v0, v11

    :goto_5
    invoke-virtual {v1, v0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->T(Ljava/lang/String;)Z

    move-result v0

    invoke-virtual {v1}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K()Lc68/b1;

    move-result-object v3

    if-eqz v3, :cond_e

    new-instance v13, Lc70/sn;

    if-eqz v12, :cond_c

    iget-object v4, v12, Li91/d;->C:Ljava/lang/String;

    if-nez v4, :cond_b

    goto :goto_7

    :cond_b
    :goto_6
    move-object v14, v4

    goto :goto_8

    :cond_c
    :goto_7
    const-string v4, ""

    goto :goto_6

    :goto_8
    if-eqz v12, :cond_d

    iget-object v4, v12, Li91/d;->B:Ljava/lang/String;

    move-object v15, v4

    goto :goto_9

    :cond_d
    move-object v15, v11

    :goto_9
    iget-object v4, v2, Lh45/x;->KF:Lg39/s;

    iget-object v4, v4, Lg39/s;->CF:Ljava/lang/String;

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v18

    const/16 v19, 0x0

    const/16 v16, 0x0

    move-object/from16 v17, v4

    invoke-direct/range {v13 .. v19}, Lc70/sn;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;B)V

    invoke-static {v3, v13}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    :cond_e
    if-nez v12, :cond_10

    iget-object v0, v1, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KF:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_f

    invoke-virtual/range {p0 .. p1}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B5(Lh45/x;)V

    return-void

    :cond_f
    invoke-static {}, Lo80/k;->T()V

    return-void

    :cond_10
    if-nez v0, :cond_4f

    iget-object v0, v12, Li91/d;->B:Ljava/lang/String;

    invoke-virtual {v1, v0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->V(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_11

    goto/16 :goto_36

    :cond_11
    iget-object v0, v2, Lh45/x;->KF:Lg39/s;

    iget-object v3, v12, Li91/d;->B:Ljava/lang/String;

    invoke-static {v3}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_12

    goto :goto_a

    :cond_12
    move-object v3, v11

    :goto_a
    if-eqz v3, :cond_13

    goto :goto_b

    :cond_13
    move-object v3, v11

    :goto_b
    iget-object v4, v12, Li91/d;->C:Ljava/lang/String;

    invoke-static {v4}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    iget-object v4, v12, Li91/d;->D:Ljava/lang/String;

    invoke-static {v4}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    iget-object v4, v2, Lh45/x;->KL:Lg42/bt;

    if-eqz v4, :cond_14

    iget-object v5, v4, Lg42/bt;->N:Ljava/lang/String;

    goto :goto_c

    :cond_14
    move-object v5, v11

    :goto_c
    if-eqz v4, :cond_15

    iget-object v4, v4, Lg42/bt;->P:Ljava/lang/String;

    goto :goto_d

    :cond_15
    move-object v4, v11

    :goto_d
    new-instance v8, Lf80/d;

    invoke-direct {v8, v0, v3, v5, v4}, Lf80/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    iget-object v0, v1, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KJ:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_16
    :goto_e
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_17

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh45/b;

    :try_start_0
    check-cast v0, Lk89/x;

    invoke-virtual {v0, v8}, Lk89/x;->B(Lf80/d;)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_f

    :catchall_0
    move-exception v0

    new-instance v4, Lp51/l;

    invoke-direct {v4, v0}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    move-object v0, v4

    :goto_f
    invoke-static {v0}, Lp51/m;->B(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_16

    sget-object v4, Lg59/b1;->B:Lg59/b1;

    const-string v4, "AcceptedSessionPushListener threw in the FCM service; the push was handled anyway"

    sget-object v5, Lg59/z;->CG:Lg59/z;

    const/16 v6, 0x8

    invoke-static {v0, v4, v5, v6}, Lg59/b1;->L(Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;I)V

    goto :goto_e

    :cond_17
    iget-object v0, v12, Li91/d;->C:Ljava/lang/String;

    invoke-static {v0}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v0

    const/4 v9, 0x6

    if-eqz v0, :cond_19

    iget-boolean v0, v7, Lh45/m;->C:Z

    if-eqz v0, :cond_18

    const-string v0, "cowork"

    goto :goto_10

    :cond_18
    const-string v0, "code"

    :goto_10
    new-instance v1, Lcom/anthropic/claude/core/telemetry/SilentException;

    const-string v2, "-session push carried no organization; not posted"

    invoke-virtual {v0, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    sget-object v0, Lg59/z;->CG:Lg59/z;

    invoke-static {v1, v0, v11, v9}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V

    return-void

    :cond_19
    sget-object v0, Lg42/bd;->B:Ljava/lang/Object;

    iget-object v0, v2, Lh45/x;->KL:Lg42/bt;

    sget-object v3, Lg42/bd;->B:Ljava/lang/Object;

    monitor-enter v3

    :try_start_1
    invoke-static {v0}, Lg42/bd;->X(Lg42/bt;)Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    instance-of v4, v0, Ljava/util/Collection;

    const/4 v13, 0x1

    const/4 v10, 0x0

    if-eqz v4, :cond_1b

    move-object v4, v0

    check-cast v4, Ljava/util/Collection;

    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_1b

    :cond_1a
    move v0, v10

    goto :goto_11

    :catchall_1
    move-exception v0

    goto/16 :goto_35

    :cond_1b
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1c
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1a

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    sget-object v5, Lg42/bd;->C:Ljava/util/LinkedHashSet;

    invoke-interface {v5, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-eqz v4, :cond_1c

    move v0, v13

    :goto_11
    monitor-exit v3

    if-eqz v0, :cond_1d

    goto/16 :goto_36

    :cond_1d
    iget-object v0, v12, Li91/d;->D:Ljava/lang/String;

    invoke-static {v0}, Lj77/z;->C1(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iget-object v0, v12, Li91/d;->B:Ljava/lang/String;

    iget-object v4, v12, Li91/d;->C:Ljava/lang/String;

    invoke-static {v0, v4}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->X(Ljava/lang/String;Ljava/lang/String;)Lg53/q;

    move-result-object v5

    const/16 v6, 0xc

    const/4 v4, 0x0

    invoke-static/range {v1 .. v6}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B4(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;Lh45/x;Ljava/lang/String;Ljava/lang/String;Lg53/q;I)Z

    move-result v0

    move-object v14, v2

    if-eqz v0, :cond_4f

    sget-object v0, Lg39/t;->B:Ljava/util/Set;

    iget-object v0, v14, Lh45/x;->KF:Lg39/s;

    iget-object v2, v14, Lh45/x;->KN:Lg39/r;

    iget-object v3, v14, Lh45/x;->KG:Lg42/q;

    if-eqz v3, :cond_1e

    move v3, v13

    goto :goto_12

    :cond_1e
    move v3, v10

    :goto_12
    const/4 v15, 0x5

    if-nez v3, :cond_20

    if-eqz v2, :cond_1f

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    if-eq v2, v13, :cond_20

    if-eq v2, v15, :cond_20

    :cond_1f
    sget-object v2, Lg39/s;->CL:Lg39/s;

    if-eq v0, v2, :cond_20

    move v0, v13

    goto :goto_13

    :cond_20
    move v0, v10

    :goto_13
    iget-object v2, v14, Lh45/x;->JZ:Ljava/lang/String;

    if-eqz v2, :cond_23

    if-eqz v0, :cond_21

    goto :goto_14

    :cond_21
    move-object v2, v11

    :goto_14
    if-nez v2, :cond_22

    goto :goto_16

    :cond_22
    :goto_15
    move-object/from16 v20, v2

    goto :goto_17

    :cond_23
    :goto_16
    iget-object v2, v14, Lh45/x;->JX:Ljava/lang/String;

    goto :goto_15

    :goto_17
    if-eqz v0, :cond_25

    iget-object v0, v1, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KD:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_24

    goto :goto_18

    :cond_24
    invoke-static {}, Lo80/k;->T()V

    return-void

    :cond_25
    :goto_18
    iget-object v0, v1, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KG:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh45/b6;

    if-eqz v0, :cond_26

    const-string v2, "SessionPushAppearanceLookup"

    const-string v3, "the notification keeps the icon, colour and avatar it had, else shows the app\'s own"

    new-instance v4, Lh34/j0;

    invoke-direct {v4, v0, v8, v9}, Lh34/j0;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v1, v2, v3, v4}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B8(Ljava/lang/String;Ljava/lang/String;Lp69/g;)Lp90/bf;

    move-result-object v0

    goto :goto_19

    :cond_26
    move-object v0, v11

    :goto_19
    iget-object v2, v14, Lh45/x;->KN:Lg39/r;

    sget-object v3, Lg39/r;->CM:Lg39/r;

    if-ne v2, v3, :cond_27

    move v2, v13

    goto :goto_1a

    :cond_27
    move v2, v10

    :goto_1a
    iget-object v3, v14, Lh45/x;->KJ:Lg42/x;

    if-eqz v3, :cond_2c

    sget-object v4, Lg42/bj;->B:Ljava/util/HashMap;

    iget-object v4, v14, Lh45/x;->KG:Lg42/q;

    if-eqz v4, :cond_28

    move v4, v13

    goto :goto_1b

    :cond_28
    move v4, v10

    :goto_1b
    iget-object v5, v14, Lh45/x;->KH:Lg42/v;

    if-eqz v5, :cond_29

    move v5, v13

    goto :goto_1c

    :cond_29
    move v5, v10

    :goto_1c
    if-nez v4, :cond_2a

    if-nez v5, :cond_2a

    if-nez v2, :cond_2a

    iget-object v2, v3, Lg42/x;->F:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    const/4 v4, 0x3

    if-gt v2, v4, :cond_2a

    goto :goto_1d

    :cond_2a
    move-object v3, v11

    :goto_1d
    if-eqz v3, :cond_2c

    iget-object v2, v1, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KH:Lp51/p;

    invoke-virtual {v2}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_2b

    goto :goto_1e

    :cond_2b
    invoke-static {}, Lo80/k;->T()V

    return-void

    :cond_2c
    :goto_1e
    const-string v2, "ChatCompletionMessagesPreferences.notificationStacks"

    const-string v3, "the notification joins no stack, as with the flag off"

    new-instance v4, Lh45/f;

    invoke-direct {v4, v1, v10}, Lh45/f;-><init>(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;B)V

    invoke-virtual {v1, v2, v3, v4}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B8(Ljava/lang/String;Ljava/lang/String;Lp69/g;)Lp90/bf;

    move-result-object v2

    invoke-static {}, Lp80/s;->C()J

    move-result-wide v3

    sget-wide v5, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KM:J

    invoke-static {v3, v4, v5, v6}, Lp80/v;->L(JJ)J

    move-result-wide v3

    if-eqz v0, :cond_2d

    new-instance v5, Lp80/v;

    invoke-direct {v5, v3, v4}, Lp80/v;-><init>(J)V

    const-string v6, "SessionPushAppearanceLookup"

    const-string v8, "the notification keeps the icon, colour and avatar it had, else shows the app\'s own"

    invoke-static {v0, v5, v6, v8}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->G(Lp90/bd;Lp80/t;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh45/b5;

    goto :goto_1f

    :cond_2d
    move-object v0, v11

    :goto_1f
    iget-object v5, v14, Lh45/x;->K0:Ljava/lang/String;

    iget-object v6, v14, Lh45/x;->KF:Lg39/s;

    iget-boolean v8, v14, Lh45/x;->L2:Z

    invoke-static {v6}, Lg39/b5;->M(Lg39/s;)Lg39/k;

    move-result-object v9

    invoke-virtual {v1, v8, v9}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->H(ZLg39/k;)Lg39/k;

    move-result-object v23

    iget-object v8, v14, Lh45/x;->KG:Lg42/q;

    iget-object v9, v14, Lh45/x;->KH:Lg42/v;

    iget-object v15, v14, Lh45/x;->KZ:Lg42/bx;

    iget-object v13, v14, Lh45/x;->L0:Ljava/lang/Long;

    iget-boolean v7, v7, Lh45/m;->C:Z

    iget-object v10, v14, Lh45/x;->KF:Lg39/s;

    sget-object v11, Lg39/s;->CL:Lg39/s;

    if-ne v10, v11, :cond_2e

    const/16 v30, 0x1

    goto :goto_20

    :cond_2e
    const/16 v30, 0x0

    :goto_20
    iget-object v10, v14, Lh45/x;->KK:Lh45/l;

    if-eqz v10, :cond_2f

    iget-object v11, v10, Lh45/l;->C:Ljava/lang/String;

    move-object/from16 v31, v11

    goto :goto_21

    :cond_2f
    const/16 v31, 0x0

    :goto_21
    if-eqz v10, :cond_30

    iget-object v10, v10, Lh45/l;->B:Ljava/lang/String;

    move-object/from16 v32, v10

    goto :goto_22

    :cond_30
    const/16 v32, 0x0

    :goto_22
    iget-object v10, v14, Lh45/x;->KL:Lg42/bt;

    iget-object v11, v14, Lh45/x;->KN:Lg39/r;

    move-object/from16 v21, v5

    iget-object v5, v14, Lh45/x;->KP:Ljava/lang/String;

    move-object/from16 v36, v5

    iget-boolean v5, v14, Lh45/x;->KQ:Z

    move/from16 v37, v5

    iget-boolean v5, v14, Lh45/x;->KR:Z

    move/from16 v38, v5

    iget-boolean v5, v14, Lh45/x;->KS:Z

    move/from16 v39, v5

    iget-object v5, v14, Lh45/x;->KT:Lg42/b7;

    move-object/from16 v40, v5

    iget-object v5, v14, Lh45/x;->KV:Lg42/f;

    move-object/from16 v41, v5

    iget-object v5, v14, Lh45/x;->KW:Ljava/lang/String;

    if-eqz v0, :cond_31

    iget-object v0, v0, Lh45/b5;->B:Landroidx/core/graphics/drawable/IconCompat;

    move-object/from16 v43, v0

    goto :goto_23

    :cond_31
    const/16 v43, 0x0

    :goto_23
    iget-object v0, v1, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KG:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh45/b6;

    if-eqz v0, :cond_32

    const/16 v44, 0x1

    goto :goto_24

    :cond_32
    const/16 v44, 0x0

    :goto_24
    iget-boolean v0, v14, Lh45/x;->L6:Z

    move/from16 v46, v0

    iget-boolean v0, v14, Lh45/x;->L7:Z

    move/from16 v47, v0

    new-instance v0, Lp80/v;

    invoke-direct {v0, v3, v4}, Lp80/v;-><init>(J)V

    const/4 v3, 0x2

    invoke-static {v1, v14, v2, v0, v3}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B7(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;Lh45/x;Lp90/bf;Lp80/v;I)Lg39/v;

    move-result-object v48

    iget-object v0, v12, Li91/d;->D:Ljava/lang/String;

    invoke-static {v0}, Lj77/z;->C0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v17

    iget-object v0, v12, Li91/d;->B:Ljava/lang/String;

    iget-object v2, v12, Li91/d;->C:Ljava/lang/String;

    iget-object v3, v1, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->JZ:Lp51/h;

    invoke-interface {v3}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg53/m;

    sget-object v4, Lg16/b;->H:Lg16/b;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v19, v2

    const-string v2, "AccountScope:"

    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    move-object/from16 v42, v5

    iget-object v5, v3, Lg53/m;->V:Lo88/f;

    monitor-enter v5

    :try_start_2
    iget-object v3, v3, Lg53/m;->B:Lg16/m;

    invoke-virtual {v3, v4, v2}, Lg16/m;->N(Lg16/b5;Ljava/lang/Object;)Lg16/b4;

    move-result-object v2

    if-eqz v2, :cond_33

    goto :goto_25

    :cond_33
    const/4 v2, 0x0

    :goto_25
    if-eqz v2, :cond_34

    new-instance v3, Lg53/f;

    invoke-direct {v3, v2}, Lg53/f;-><init>(Lg16/b2;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_26

    :cond_34
    const/4 v3, 0x0

    :goto_26
    monitor-exit v5

    if-eqz v3, :cond_35

    iget-object v2, v3, Lg53/f;->B:Lg16/b2;

    goto :goto_27

    :cond_35
    const/4 v2, 0x0

    :goto_27
    if-eqz v2, :cond_3a

    const-class v3, Lg67/h;

    const/4 v4, 0x0

    invoke-virtual {v2, v3, v4}, Lg16/b2;->L(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lg67/h;

    if-eqz v2, :cond_3b

    invoke-virtual {v2}, Lg67/h;->Q()Z

    move-result v3

    if-eqz v3, :cond_36

    goto :goto_28

    :cond_36
    move-object v2, v4

    :goto_28
    if-eqz v2, :cond_3b

    invoke-virtual {v2}, Lg67/h;->G()Lc78/j;

    move-result-object v2

    iget-object v3, v2, Lc78/j;->F:Ljava/lang/String;

    iget-object v5, v2, Lc78/j;->D:Ljava/lang/String;

    iget-object v2, v2, Lc78/j;->C:Ljava/lang/String;

    filled-new-array {v3, v5, v2}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_37
    :goto_29
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_38

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v5, v3

    check-cast v5, Ljava/lang/String;

    if-eqz v5, :cond_37

    invoke-static {v5}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_39

    goto :goto_29

    :cond_38
    move-object v3, v4

    :cond_39
    check-cast v3, Ljava/lang/String;

    move-object/from16 v24, v3

    goto :goto_2a

    :cond_3a
    const/4 v4, 0x0

    :cond_3b
    move-object/from16 v24, v4

    :goto_2a
    iget-object v2, v1, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KB:Lp51/p;

    invoke-virtual {v2}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v45

    new-instance v16, Lg42/bl;

    const/16 v34, 0x0

    move-object/from16 v18, v0

    move-object/from16 v22, v6

    move/from16 v29, v7

    move-object/from16 v25, v8

    move-object/from16 v26, v9

    move-object/from16 v33, v10

    move-object/from16 v35, v11

    move-object/from16 v28, v13

    move-object/from16 v27, v15

    invoke-direct/range {v16 .. v48}, Lg42/bl;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lg39/s;Lg39/k;Ljava/lang/String;Lg42/q;Lg42/v;Lg42/bx;Ljava/lang/Long;ZZLjava/lang/String;Ljava/lang/String;Lg42/bt;ZLg39/r;Ljava/lang/String;ZZZLg42/b7;Lg42/f;Ljava/lang/String;Landroidx/core/graphics/drawable/IconCompat;ZZZZLg39/v;)V

    move-object/from16 v11, v16

    move-object/from16 v5, v18

    move-object/from16 v0, v33

    move-object/from16 v2, v35

    move-object/from16 v3, v41

    sget-object v6, Lg42/bj;->B:Ljava/util/HashMap;

    sget-object v6, Lg39/r;->CN:Lg39/r;

    if-eq v2, v6, :cond_3c

    goto :goto_2b

    :cond_3c
    if-eqz v0, :cond_3d

    iget-object v0, v0, Lg42/bt;->B:Ljava/lang/String;

    if-nez v0, :cond_3e

    :cond_3d
    move-object/from16 v0, v17

    :cond_3e
    const-string v2, ":other-session-asked"

    invoke-static {v5, v0, v2}, Lg42/bj;->L(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v0

    const-string v2, "other_session_asked_withdrawn_up_to"

    const/4 v5, 0x0

    invoke-virtual {v1, v2, v5}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v2

    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v0

    const-wide/16 v5, 0x0

    invoke-interface {v2, v0, v5, v6}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v5

    invoke-virtual {v3}, Lg42/f;->B39()Z

    move-result v0

    if-eqz v0, :cond_3f

    iget-object v0, v3, Lg42/f;->C:Ljava/lang/Long;

    if-eqz v0, :cond_3f

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    cmp-long v0, v2, v5

    if-gtz v0, :cond_3f

    const-string v0, "FCM: dropping an other_session_asked push created before a withdrawal already received"

    const/4 v5, 0x0

    new-array v2, v5, [Lg59/b2;

    invoke-virtual {v1, v0, v2}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B1(Ljava/lang/String;[Lg59/b2;)V

    return-void

    :cond_3f
    :goto_2b
    const-string v2, "session"

    iget-object v0, v12, Li91/d;->B:Ljava/lang/String;

    iget-object v3, v12, Li91/d;->C:Ljava/lang/String;

    :try_start_3
    invoke-virtual {v1, v0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B6(Ljava/lang/String;)Lf44/kk;

    move-result-object v5

    invoke-static {v1, v11, v5}, Lg42/bj;->K(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;Lg42/bl;Lf44/kk;)Lg42/bs;

    move-result-object v5

    invoke-static {v0, v3}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B9(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/lang/SecurityException; {:try_start_3 .. :try_end_3} :catch_0

    goto :goto_2c

    :catch_0
    move-exception v0

    invoke-static {v2, v0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B3(Ljava/lang/String;Ljava/lang/SecurityException;)V

    move-object v5, v4

    :goto_2c
    if-nez v5, :cond_40

    goto/16 :goto_36

    :cond_40
    iget-object v0, v5, Lg42/bs;->CG:Ljava/util/List;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2d
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_41

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/SecurityException;

    const-string v3, "project_summary"

    invoke-static {v3, v2}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B3(Ljava/lang/String;Ljava/lang/SecurityException;)V

    goto :goto_2d

    :cond_41
    sget-object v0, Lg39/k;->CP:Lg39/k;

    invoke-static {v1, v0}, Lg39/q;->C(Landroid/content/Context;Lg39/k;)Z

    move-result v2

    if-eqz v2, :cond_42

    move-object v2, v0

    goto :goto_2e

    :cond_42
    move-object v2, v4

    :goto_2e
    if-nez v2, :cond_47

    invoke-virtual {v0}, Lg39/k;->D()Lg39/k;

    move-result-object v2

    if-eqz v2, :cond_46

    const-class v3, Landroid/app/NotificationManager;

    invoke-virtual {v1, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/app/NotificationManager;

    if-eqz v3, :cond_43

    invoke-static {v3, v2}, Lg39/q;->P(Landroid/app/NotificationManager;Lg39/k;)Landroid/app/NotificationChannel;

    move-result-object v3

    goto :goto_2f

    :cond_43
    move-object v3, v4

    :goto_2f
    if-eqz v3, :cond_44

    goto :goto_30

    :cond_44
    move-object v2, v4

    :goto_30
    if-nez v2, :cond_45

    goto :goto_31

    :cond_45
    move-object v0, v2

    :cond_46
    :goto_31
    move-object v2, v0

    :cond_47
    invoke-virtual {v1, v2}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B2(Lg39/k;)Landroid/app/NotificationChannel;

    move-result-object v0

    invoke-virtual {v1, v0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->W(Landroid/app/NotificationChannel;)I

    move-result v0

    if-nez v0, :cond_49

    iget-object v0, v5, Lg42/bs;->CF:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_48
    :goto_32
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_49

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lg42/br;

    invoke-virtual {v1}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K()Lc68/b1;

    move-result-object v3

    if-eqz v3, :cond_48

    iget-object v5, v2, Lg42/br;->B:Ljava/lang/String;

    iget-object v2, v2, Lg42/br;->C:Ljava/lang/String;

    invoke-static {v3, v5, v2}, Lj82/g;->BW(Lc68/b1;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_32

    :cond_49
    iget-object v2, v12, Li91/d;->C:Ljava/lang/String;

    iget-object v3, v12, Li91/d;->B:Ljava/lang/String;

    move-object/from16 v49, v4

    iget-object v4, v14, Lh45/x;->KF:Lg39/s;

    iget-object v5, v11, Lg42/bl;->K4:Lg39/k;

    iget-object v6, v11, Lg42/bl;->JX:Ljava/lang/String;

    iget-object v8, v14, Lh45/x;->KW:Ljava/lang/String;

    iget-object v9, v14, Lh45/x;->KP:Ljava/lang/String;

    const/16 v10, 0x20

    const/4 v7, 0x0

    invoke-static/range {v1 .. v10}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->BD(Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;Ljava/lang/String;Ljava/lang/String;Lg39/s;Lg39/k;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    iget-object v0, v14, Lh45/x;->KN:Lg39/r;

    if-eqz v0, :cond_4a

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_4f

    const/4 v1, 0x5

    if-eq v0, v1, :cond_4f

    :cond_4a
    iget-object v0, v14, Lh45/x;->KG:Lg42/q;

    iget-object v1, v14, Lh45/x;->KH:Lg42/v;

    iget-object v3, v12, Li91/d;->C:Ljava/lang/String;

    iget-object v4, v12, Li91/d;->B:Ljava/lang/String;

    iget-object v5, v11, Lg42/bl;->JX:Ljava/lang/String;

    iget-object v7, v14, Lh45/x;->KW:Ljava/lang/String;

    if-nez v0, :cond_4b

    if-nez v1, :cond_4b

    goto :goto_36

    :cond_4b
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K()Lc68/b1;

    move-result-object v9

    if-eqz v9, :cond_4f

    new-instance v2, Lc70/p8;

    if-eqz v0, :cond_4d

    iget-object v0, v0, Lg42/q;->H:Ljava/lang/String;

    if-nez v0, :cond_4c

    goto :goto_33

    :cond_4c
    move-object v6, v0

    goto :goto_34

    :cond_4d
    :goto_33
    if-eqz v1, :cond_4e

    const-string v11, "AskUserQuestion"

    move-object v6, v11

    goto :goto_34

    :cond_4e
    move-object/from16 v6, v49

    :goto_34
    const/4 v8, 0x1

    invoke-direct/range {v2 .. v8}, Lc70/p8;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;B)V

    invoke-static {v9, v2}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    goto :goto_36

    :catchall_2
    move-exception v0

    monitor-exit v5

    throw v0

    :goto_35
    monitor-exit v3

    throw v0

    :cond_4f
    :goto_36
    return-void
.end method

.method public final T(Ljava/lang/String;)Z
    .locals 1

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->L()Lg56/g;

    move-result-object v0

    check-cast v0, Lg56/b9;

    invoke-virtual {v0}, Lg56/b9;->W()Ljava/util/LinkedHashSet;

    move-result-object v0

    invoke-static {v0, p1}, Lz7/d;->B6(Ljava/util/LinkedHashSet;Ljava/lang/String;)Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final V(Ljava/lang/String;)Z
    .locals 4

    const-string v0, "PushAccountVeto could not be built or threw in the FCM service; the push was refused"

    invoke-static {p0, v0}, Lh01/bz;->BM(Lg16/p;Ljava/lang/String;)Lh45/b1;

    move-result-object v3

    const/4 v2, 0x0

    if-nez v3, :cond_0

    return v2

    :cond_0
    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    if-lez p1, :cond_1

    :cond_1
    invoke-virtual {v3}, Lh45/b1;->B()Z

    move-result v0

    if-eqz v0, :cond_2

    const-string v1, "FCM: push refused by this app\'s account veto"

    new-array v2, v2, [Lg59/b2;

    invoke-virtual {p0, v1, v2}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->B1(Ljava/lang/String;[Lg59/b2;)V

    :cond_2
    return v0
.end method

.method public final W(Landroid/app/NotificationChannel;)I
    .locals 1

    new-instance v0, Lp4/bp;

    invoke-direct {v0, p0}, Lp4/bp;-><init>(Landroid/content/Context;)V

    iget-object p0, v0, Lp4/bp;->B:Landroid/app/NotificationManager;

    invoke-virtual {p0}, Landroid/app/NotificationManager;->areNotificationsEnabled()Z

    move-result p0

    if-nez p0, :cond_0

    const/4 p0, 0x2

    return p0

    :cond_0
    if-nez p1, :cond_1

    const/4 p0, 0x4

    return p0

    :cond_1
    invoke-virtual {p1}, Landroid/app/NotificationChannel;->getImportance()I

    move-result p0

    if-nez p0, :cond_2

    const/4 p0, 0x3

    return p0

    :cond_2
    const/4 p0, 0x0

    return p0
.end method

.method public final Z(Lh45/x;)Li91/c;
    .locals 10

    iget-object v0, p1, Lh45/x;->K2:Li91/l;

    const/4 v7, 0x0

    if-eqz v0, :cond_0

    invoke-static {v0}, Lh02/c;->BN(Li91/l;)Li91/c;

    move-result-object v7

    :cond_0
    const/4 v0, 0x0

    if-eqz v7, :cond_1

    iget-object v0, v7, Li91/c;->H:Ljava/lang/Boolean;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    :cond_1
    if-eqz v0, :cond_2

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    iget-object v0, v7, Li91/c;->D:Ljava/lang/String;

    sget-object v1, Lg59/b1;->D:Le37/c8;

    invoke-virtual {v1, v0}, Le37/c8;->B(Ljava/lang/String;)V

    :cond_2
    const/4 v0, 0x0

    if-eqz v7, :cond_3

    iget-object v0, v7, Li91/c;->B:Ljava/lang/String;

    :cond_3
    invoke-virtual {p0, v0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->T(Ljava/lang/String;)Z

    move-result v8

    invoke-virtual {p0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->K()Lc68/b1;

    move-result-object v9

    if-eqz v9, :cond_8

    new-instance v0, Lc70/sn;

    if-eqz v7, :cond_4

    iget-object v1, v7, Li91/c;->C:Ljava/lang/String;

    if-nez v1, :cond_5

    :cond_4
    const-string v1, ""

    :cond_5
    const/4 v2, 0x0

    if-eqz v7, :cond_6

    iget-object v2, v7, Li91/c;->B:Ljava/lang/String;

    :cond_6
    const/4 v3, 0x0

    if-eqz v7, :cond_7

    iget-object v3, v7, Li91/c;->D:Ljava/lang/String;

    :cond_7
    iget-object p1, p1, Lh45/x;->KF:Lg39/s;

    iget-object v4, p1, Lg39/s;->CF:Ljava/lang/String;

    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    const/4 v6, 0x0

    invoke-direct/range {v0 .. v6}, Lc70/sn;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;B)V

    invoke-static {v9, v0}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    :cond_8
    const/4 v3, 0x0

    if-eqz v7, :cond_b

    iget-object v0, v7, Li91/c;->D:Ljava/lang/String;

    sget-object v1, Lk32/cm;->B:Lk32/cm;

    invoke-static {v0}, Lk32/cm;->C(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_9

    const/4 v0, 0x0

    :cond_9
    if-nez v0, :cond_a

    const/4 v0, 0x0

    :cond_a
    if-nez v0, :cond_b

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    sget-object v0, Lg59/z;->CG:Lg59/z;

    new-array v2, v3, [Lg59/b2;

    const-string v1, "chat push carried no usable chat id; not shown"

    const/4 v4, 0x0

    const/16 v5, 0x38

    invoke-static/range {v0 .. v5}, Lg59/b1;->K(Lg59/z;Ljava/lang/String;[Lg59/b2;Ljava/lang/Enum;Ljava/util/List;I)V

    return-object v3

    :cond_b
    if-nez v8, :cond_d

    const/4 v0, 0x0

    if-eqz v7, :cond_c

    iget-object v0, v7, Li91/c;->B:Ljava/lang/String;

    :cond_c
    invoke-virtual {p0, v0}, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->V(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_d

    return-object v7

    :cond_d
    return-object v3
.end method

.method public final attachBaseContext(Landroid/content/Context;)V
    .locals 3

    sget-object v2, Lg30/g;->F:Landroid/content/res/Configuration;

    if-eqz v2, :cond_0

    invoke-static {}, Landroid/os/LocaleList;->getDefault()Landroid/os/LocaleList;

    move-result-object v0

    sget-object v1, Lg30/g;->D:Landroid/os/LocaleList;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    const/4 v2, 0x0

    :cond_1
    if-eqz v2, :cond_2

    invoke-virtual {p1, v2}, Landroid/content/Context;->createConfigurationContext(Landroid/content/res/Configuration;)Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_2

    move-object p1, v0

    :cond_2
    invoke-super {p0, p1}, Landroid/content/ContextWrapper;->attachBaseContext(Landroid/content/Context;)V

    return-void
.end method

.method public final onCreate()V
    .locals 4

    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    const/4 v3, 0x0

    :try_start_0
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v1, Lo76/h;

    invoke-virtual {v0, v1, v3}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lo76/h;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    new-instance v0, Lp51/l;

    invoke-direct {v0, v1}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    :goto_0
    invoke-static {v0}, Lp51/m;->B(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v1, Lcom/anthropic/claude/core/telemetry/SilentException;

    const-string v2, "FirebaseApp unavailable in the FCM service"

    invoke-direct {v1, v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 v0, 0x7

    invoke-static {v1, v3, v3, v0}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V

    :cond_0
    return-void
.end method

.method public final onDestroy()V
    .locals 2

    iget-object v0, p0, Lcom/anthropic/claude/firebase/fcm/AnthropicFirebaseMessagingService;->KC:Lp96/f;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lp90/b9;->Q(Lp90/b8;Ljava/util/concurrent/CancellationException;)V

    invoke-super {p0}, Lcom/google/firebase/messaging/FirebaseMessagingService;->onDestroy()V

    return-void
.end method

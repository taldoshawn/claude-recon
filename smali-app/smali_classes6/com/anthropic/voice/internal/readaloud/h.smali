.class public final Lcom/anthropic/voice/internal/readaloud/h;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final C4:Lg65/f;

.field public static final synthetic C5:[Lp77/h;

.field public static final C6:J

.field public static final C7:J

.field public static final C8:J

.field public static final C9:J

.field public static final CB:J

.field public static final CC:J

.field public static final CD:J

.field public static final CF:J


# instance fields
.field public final B:Lj84/b52;

.field public final B0:Ll28/m;

.field public volatile B1:Z

.field public final B2:Lp93/d1;

.field public B3:Ll26/l;

.field public final B4:Lq00/d;

.field public final B5:Lq00/d;

.field public B6:Ll17/d;

.field public B7:I

.field public B8:I

.field public B9:Ljava/lang/String;

.field public BB:Ljava/lang/Integer;

.field public volatile BC:Ll25/dk;

.field public final BD:Lp93/d1;

.field public final BF:Lp93/d1;

.field public BG:Z

.field public BH:Z

.field public BJ:Z

.field public volatile BK:I

.field public final BL:Ll25/df;

.field public final BM:Ll25/dg;

.field public final BN:Le38/hl;

.field public final BP:Le38/hl;

.field public final BQ:Lp93/d1;

.field public final BR:Le38/hl;

.field public final BS:Lp93/d1;

.field public final BT:Lp93/d1;

.field public final BV:Ll28/m;

.field public final BW:Lp93/d1;

.field public final BX:Lp93/d1;

.field public final BZ:Le38/hl;

.field public final C:Ll25/bv;

.field public final C0:Lp93/cl;

.field public final C1:Lp93/cl;

.field public final C2:Le38/hl;

.field public final C3:Le38/hl;

.field public final D:Lp90/b8;

.field public final F:Ll28/n;

.field public final G:Ll25/b2;

.field public final H:Lk07/fk;

.field public final J:Ll18/b;

.field public final K:Ll19/b15;

.field public final L:Lb09/b;

.field public final M:Li98/b2;

.field public final N:Lk07/fk;

.field public final P:Lk07/fk;

.field public final Q:Le89/rf;

.field public final R:Lp93/b3;

.field public final S:Lp90/b8;

.field public final T:Ll07/c;

.field public final V:Lp90/b4;

.field public final W:Li06/j;

.field public final X:Lp93/d1;

.field public final Z:Lp93/d1;


# direct methods
.method static constructor <clinit>()V
    .locals 9

    new-instance v4, Lp70/t;

    const-class v3, Lcom/anthropic/voice/internal/readaloud/h;

    const-string v0, "currentMessageId"

    const-string v1, "getCurrentMessageId()Ljava/lang/String;"

    const/4 v2, 0x0

    invoke-direct {v4, v3, v0, v1, v2}, Lp70/t;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    new-instance v5, Lp70/t;

    const-string v0, "waitsForPlay"

    const-string v1, "getWaitsForPlay()Z"

    invoke-direct {v5, v3, v0, v1, v2}, Lp70/t;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    new-instance v6, Lp70/t;

    const-string v0, "sessionMessageId"

    const-string v1, "getSessionMessageId()Ljava/lang/String;"

    invoke-direct {v6, v3, v0, v1, v2}, Lp70/t;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    new-instance v7, Lp70/t;

    const-string v0, "audioStartedState"

    const-string v1, "getAudioStartedState()Z"

    invoke-direct {v7, v3, v0, v1, v2}, Lp70/t;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    const/4 v0, 0x4

    new-array v0, v0, [Lp77/h;

    aput-object v4, v0, v2

    const/4 v8, 0x1

    aput-object v5, v0, v8

    const/4 v4, 0x2

    aput-object v6, v0, v4

    const/4 v1, 0x3

    aput-object v7, v0, v1

    sput-object v0, Lcom/anthropic/voice/internal/readaloud/h;->C5:[Lp77/h;

    new-instance v0, Lg65/f;

    const/16 v1, 0x12

    invoke-direct {v0, v1}, Lg65/f;-><init>(B)V

    sput-object v0, Lcom/anthropic/voice/internal/readaloud/h;->C4:Lg65/f;

    sget-object v0, Lp80/j;->CG:Lp80/h;

    sget-object v3, Lp80/m;->CK:Lp80/m;

    invoke-static {v8, v3}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/voice/internal/readaloud/h;->C6:J

    const/16 v0, 0x3c

    invoke-static {v0, v3}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/voice/internal/readaloud/h;->C7:J

    sget-object v0, Lp80/m;->CL:Lp80/m;

    const/16 v5, 0x1e

    invoke-static {v5, v0}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v1

    sput-wide v1, Lcom/anthropic/voice/internal/readaloud/h;->C8:J

    const/16 v1, 0xa

    invoke-static {v1, v0}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/voice/internal/readaloud/h;->C9:J

    invoke-static {v5, v3}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/voice/internal/readaloud/h;->CB:J

    invoke-static {v4, v3}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/voice/internal/readaloud/h;->CC:J

    invoke-static {v8, v3}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/voice/internal/readaloud/h;->CD:J

    invoke-static {v4, v3}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/voice/internal/readaloud/h;->CF:J

    return-void
.end method

.method public constructor <init>(Lj84/b52;Ll25/bv;Lp90/b8;Ll28/n;Lh29/c8;Ll25/b2;Lk07/fk;Ll18/b;Ll19/b15;Lb09/b;Li98/b2;Lk07/fk;Lk07/fk;Le89/rf;Lp93/b3;Lp90/b8;Ll07/c;Lp90/b4;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/voice/internal/readaloud/h;->B:Lj84/b52;

    iput-object p2, p0, Lcom/anthropic/voice/internal/readaloud/h;->C:Ll25/bv;

    iput-object p3, p0, Lcom/anthropic/voice/internal/readaloud/h;->D:Lp90/b8;

    iput-object p4, p0, Lcom/anthropic/voice/internal/readaloud/h;->F:Ll28/n;

    iput-object p6, p0, Lcom/anthropic/voice/internal/readaloud/h;->G:Ll25/b2;

    iput-object p7, p0, Lcom/anthropic/voice/internal/readaloud/h;->H:Lk07/fk;

    iput-object p8, p0, Lcom/anthropic/voice/internal/readaloud/h;->J:Ll18/b;

    iput-object p9, p0, Lcom/anthropic/voice/internal/readaloud/h;->K:Ll19/b15;

    iput-object p10, p0, Lcom/anthropic/voice/internal/readaloud/h;->L:Lb09/b;

    iput-object p11, p0, Lcom/anthropic/voice/internal/readaloud/h;->M:Li98/b2;

    iput-object p12, p0, Lcom/anthropic/voice/internal/readaloud/h;->N:Lk07/fk;

    iput-object p13, p0, Lcom/anthropic/voice/internal/readaloud/h;->P:Lk07/fk;

    iput-object p14, p0, Lcom/anthropic/voice/internal/readaloud/h;->Q:Le89/rf;

    iput-object p15, p0, Lcom/anthropic/voice/internal/readaloud/h;->R:Lp93/b3;

    move-object/from16 p1, p16

    iput-object p1, p0, Lcom/anthropic/voice/internal/readaloud/h;->S:Lp90/b8;

    move-object/from16 p1, p17

    iput-object p1, p0, Lcom/anthropic/voice/internal/readaloud/h;->T:Ll07/c;

    move-object/from16 p1, p18

    iput-object p1, p0, Lcom/anthropic/voice/internal/readaloud/h;->V:Lp90/b4;

    new-instance p1, Li06/j;

    const/16 p2, 0x10

    invoke-direct {p1, p0, p5, p2}, Li06/j;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object p1, p0, Lcom/anthropic/voice/internal/readaloud/h;->W:Li06/j;

    new-instance p1, Ll09/d9;

    const/4 p3, 0x0

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p16

    invoke-direct {p1, p3, p3}, Ll09/d9;-><init>(Ljava/lang/String;Z)V

    invoke-static {p1}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    move-result-object p1

    iput-object p1, p0, Lcom/anthropic/voice/internal/readaloud/h;->X:Lp93/d1;

    const-wide/16 p1, 0x0

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    invoke-static {p1}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    move-result-object p1

    iput-object p1, p0, Lcom/anthropic/voice/internal/readaloud/h;->Z:Lp93/d1;

    new-instance p1, Ll28/m;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/voice/internal/readaloud/h;->B0:Ll28/m;

    invoke-static {p3}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    move-result-object p1

    iput-object p1, p0, Lcom/anthropic/voice/internal/readaloud/h;->B2:Lp93/d1;

    new-instance p1, Lq00/d;

    invoke-direct {p1}, Lq00/d;-><init>()V

    iput-object p1, p0, Lcom/anthropic/voice/internal/readaloud/h;->B4:Lq00/d;

    new-instance p1, Lq00/d;

    invoke-direct {p1}, Lq00/d;-><init>()V

    iput-object p1, p0, Lcom/anthropic/voice/internal/readaloud/h;->B5:Lq00/d;

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p1}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    move-result-object p2

    iput-object p2, p0, Lcom/anthropic/voice/internal/readaloud/h;->BD:Lp93/d1;

    invoke-static/range {p16 .. p16}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    move-result-object p2

    iput-object p2, p0, Lcom/anthropic/voice/internal/readaloud/h;->BF:Lp93/d1;

    new-instance p2, Ll25/df;

    invoke-direct {p2, p0, p3}, Ll25/df;-><init>(Lcom/anthropic/voice/internal/readaloud/h;B)V

    iput-object p2, p0, Lcom/anthropic/voice/internal/readaloud/h;->BL:Ll25/df;

    new-instance p2, Ll25/dg;

    invoke-direct {p2, p0, p3}, Ll25/dg;-><init>(Lcom/anthropic/voice/internal/readaloud/h;B)V

    iput-object p2, p0, Lcom/anthropic/voice/internal/readaloud/h;->BM:Ll25/dg;

    invoke-virtual {p0, p3}, Lcom/anthropic/voice/internal/readaloud/h;->BL(Ljava/lang/Object;)Le38/hl;

    move-result-object p2

    iput-object p2, p0, Lcom/anthropic/voice/internal/readaloud/h;->BN:Le38/hl;

    invoke-virtual {p0, p1}, Lcom/anthropic/voice/internal/readaloud/h;->BL(Ljava/lang/Object;)Le38/hl;

    move-result-object p2

    iput-object p2, p0, Lcom/anthropic/voice/internal/readaloud/h;->BP:Le38/hl;

    invoke-static {p1}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    move-result-object p2

    iput-object p2, p0, Lcom/anthropic/voice/internal/readaloud/h;->BQ:Lp93/d1;

    invoke-virtual {p0, p1}, Lcom/anthropic/voice/internal/readaloud/h;->BL(Ljava/lang/Object;)Le38/hl;

    move-result-object p2

    iput-object p2, p0, Lcom/anthropic/voice/internal/readaloud/h;->BR:Le38/hl;

    invoke-static {p1}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    move-result-object p2

    iput-object p2, p0, Lcom/anthropic/voice/internal/readaloud/h;->BS:Lp93/d1;

    new-instance p2, Ll25/c8;

    invoke-direct {p2, p3, p3}, Ll25/c8;-><init>(ZI)V

    invoke-static {p2}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    move-result-object p2

    iput-object p2, p0, Lcom/anthropic/voice/internal/readaloud/h;->BT:Lp93/d1;

    new-instance p2, Ll28/m;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/anthropic/voice/internal/readaloud/h;->BV:Ll28/m;

    invoke-static {p3}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    move-result-object p2

    iput-object p2, p0, Lcom/anthropic/voice/internal/readaloud/h;->BW:Lp93/d1;

    invoke-static/range {p16 .. p16}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    move-result-object p2

    iput-object p2, p0, Lcom/anthropic/voice/internal/readaloud/h;->BX:Lp93/d1;

    invoke-virtual {p0, p1}, Lcom/anthropic/voice/internal/readaloud/h;->BL(Ljava/lang/Object;)Le38/hl;

    move-result-object p2

    iput-object p2, p0, Lcom/anthropic/voice/internal/readaloud/h;->BZ:Le38/hl;

    const/4 p4, 0x1

    const/4 p5, 0x5

    invoke-static {p3, p4, p3, p5}, Lp93/v;->C(IIII)Lp93/cl;

    move-result-object p2

    iput-object p2, p0, Lcom/anthropic/voice/internal/readaloud/h;->C0:Lp93/cl;

    invoke-static {p3, p4, p3, p5}, Lp93/v;->C(IIII)Lp93/cl;

    move-result-object p2

    iput-object p2, p0, Lcom/anthropic/voice/internal/readaloud/h;->C1:Lp93/cl;

    invoke-virtual {p0, p3}, Lcom/anthropic/voice/internal/readaloud/h;->BL(Ljava/lang/Object;)Le38/hl;

    move-result-object p2

    iput-object p2, p0, Lcom/anthropic/voice/internal/readaloud/h;->C2:Le38/hl;

    invoke-virtual {p0, p1}, Lcom/anthropic/voice/internal/readaloud/h;->BL(Ljava/lang/Object;)Le38/hl;

    move-result-object p1

    iput-object p1, p0, Lcom/anthropic/voice/internal/readaloud/h;->C3:Le38/hl;

    iput-boolean p4, p0, Lcom/anthropic/voice/internal/readaloud/h;->B1:Z

    return-void
.end method

.method public static B4(Ll26/l;Ljava/util/List;)V
    .locals 2

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_0

    const/4 v1, 0x0

    invoke-interface {p0, v0, v1}, Ll26/l;->B6(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    invoke-interface {p0}, Ll26/l;->F()V

    return-void
.end method

.method public static BF(Lcom/anthropic/voice/internal/readaloud/h;Ll35/c1;Lp58/f;I)Ljava/lang/Object;
    .locals 4

    and-int/lit8 v0, p3, 0x1

    if-eqz v0, :cond_0

    sget-object p1, Ll35/c1;->CF:Ll35/c1;

    :cond_0
    and-int/lit8 v0, p3, 0x2

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    const/4 v1, 0x0

    :cond_1
    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/h;->C:Ll25/bv;

    iget-object v0, v0, Ll25/bv;->B:Lp90/b4;

    new-instance v2, Lj78/fb;

    const/16 v3, 0xd

    invoke-direct {v2, p0, v1, p1, v3}, Lj78/fb;-><init>(Ljava/lang/Object;ZLjava/lang/Object;B)V

    invoke-static {v0, v2, p2}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_2

    return-object v0

    :cond_2
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public static BG(Ll25/dk;Ll17/d;)Ljava/lang/Long;
    .locals 5

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    :try_start_0
    iget-object p1, p1, Ll17/d;->B:Landroid/media/AudioTrack;

    invoke-virtual {p1}, Landroid/media/AudioTrack;->getPlaybackHeadPosition()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    new-instance v3, Lp51/l;

    invoke-direct {v3, v0}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    :goto_0
    instance-of v0, v3, Lp51/l;

    if-eqz v0, :cond_0

    const/4 v3, 0x0

    :cond_0
    check-cast v3, Ljava/lang/Integer;

    if-eqz v3, :cond_2

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v0

    :cond_1
    iget-wide v1, p0, Ll25/dk;->K9:J

    iget-wide p0, p0, Ll25/dk;->KB:J

    add-long/2addr v1, p0

    int-to-long v3, v0

    add-long/2addr v1, v3

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    return-object v0

    :cond_2
    const/4 v0, 0x0

    return-object v0
.end method

.method public static BJ(ILjava/lang/Throwable;Ll25/dk;)I
    .locals 4

    const/4 v0, 0x4

    const/4 v2, 0x1

    if-ne p0, v0, :cond_2

    invoke-virtual {p2}, Ll25/dk;->H8()Ll26/l;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ll26/l;->N()Z

    move-result v0

    if-eq v0, v2, :cond_1

    :cond_0
    iget-object v0, p2, Ll25/dk;->K1:Ll25/cw;

    if-eqz v0, :cond_2

    iget v1, v0, Ll25/cw;->CK:I

    if-lez v1, :cond_2

    iget v1, v0, Ll25/cw;->JX:I

    iget v0, v0, Ll25/cw;->CK:I

    if-ne v1, v0, :cond_2

    :cond_1
    const/4 v0, 0x5

    return v0

    :cond_2
    invoke-static {p1}, Lj78/bj;->BR(Ljava/lang/Throwable;)Z

    move-result p1

    if-eqz p1, :cond_4

    invoke-virtual {p2}, Ll25/dk;->H9()Z

    move-result v0

    if-eqz v0, :cond_4

    iget-object p2, p2, Ll25/dk;->K1:Ll25/cw;

    if-eqz p2, :cond_3

    iget-object v3, p2, Ll25/cw;->KN:Lf92/g1;

    if-eqz v3, :cond_3

    iget-boolean v0, v3, Lf92/g1;->D:Z

    if-eqz v0, :cond_3

    iget v0, v3, Lf92/g1;->B:I

    if-ne v0, v2, :cond_3

    sget-object v0, Ll35/bw;->CM:Ll35/bw;

    sget-object v1, Ll35/bw;->CN:Ll35/bw;

    sget-object v2, Ll35/bw;->CP:Ll35/bw;

    filled-new-array {v0, v1, v2}, [Ll35/bw;

    move-result-object v0

    invoke-static {v0}, Lp52/t;->D9([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    iget-object v1, v3, Lf92/g1;->F:Ljava/lang/Object;

    check-cast v1, Ll35/bw;

    invoke-static {v0, v1}, Lp52/b2;->BQ(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    :cond_3
    const/16 p0, 0x8

    :cond_4
    return p0
.end method


# virtual methods
.method public final B()V
    .locals 6

    iget-boolean v0, p0, Lcom/anthropic/voice/internal/readaloud/h;->BG:Z

    if-eqz v0, :cond_1

    iget-boolean v0, p0, Lcom/anthropic/voice/internal/readaloud/h;->BH:Z

    if-nez v0, :cond_1

    const/4 v5, 0x0

    :try_start_0
    iget-object v3, p0, Lcom/anthropic/voice/internal/readaloud/h;->J:Ll18/b;

    iget-object v0, v3, Ll18/b;->D:Landroid/media/AudioFocusRequest;

    if-eqz v0, :cond_0

    iget-object v1, v3, Ll18/b;->C:Landroid/media/AudioManager;

    invoke-virtual {v1, v0}, Landroid/media/AudioManager;->abandonAudioFocusRequest(Landroid/media/AudioFocusRequest;)I

    iput-object v5, v3, Ll18/b;->D:Landroid/media/AudioFocusRequest;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v4

    new-instance v3, Lp51/k;

    const-string v0, "category"

    const-string v1, "tts"

    invoke-direct {v3, v0, v1}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, Lp51/k;

    const-string v1, "during"

    const-string v2, "abandon_focus"

    invoke-direct {v0, v1, v2}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v3, v0}, [Lp51/k;

    move-result-object v0

    invoke-static {v0}, Lp52/bk;->BC([Lp51/k;)Ljava/util/Map;

    move-result-object v0

    iget-object v1, p0, Lcom/anthropic/voice/internal/readaloud/h;->H:Lk07/fk;

    const/4 v2, 0x2

    invoke-static {v1, v4, v2, v0, v2}, Lk07/fk;->B5(Lk07/fk;Ljava/lang/Throwable;ILjava/util/Map;I)V

    :cond_0
    :goto_0
    iput-boolean v5, p0, Lcom/anthropic/voice/internal/readaloud/h;->BG:Z

    :cond_1
    return-void
.end method

.method public final B0(Ll14/d;Ll25/dk;)V
    .locals 4

    instance-of p1, p1, Ll25/r;

    sget-object v0, Ll28/bc_;->B:Ll28/bf;

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    new-instance v3, Ll28/bd;

    const-string v1, "decode_ahead"

    invoke-direct {v3, v1, v0}, Ll28/bd;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p2, Ll25/dk;->K7:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    new-instance v1, Ll28/w;

    invoke-direct {v1, v0}, Ll28/w;-><init>(Ljava/lang/String;)V

    :cond_0
    const-string v0, "backend"

    invoke-static {v0, v1}, Lj77/f6;->C9(Ljava/lang/String;Ll28/w;)Ll28/bd;

    move-result-object v0

    filled-new-array {v3, v0}, [Ll28/bd;

    move-result-object v0

    const-string v1, "tts_decoder_close_timed_out"

    invoke-static {v1, v0}, Ll28/bc_;->C(Ljava/lang/String;[Ll28/bd;)V

    iget-object p0, p0, Lcom/anthropic/voice/internal/readaloud/h;->H:Lk07/fk;

    sget-wide v0, Lcom/anthropic/voice/internal/readaloud/h;->CC:J

    invoke-static {v0, v1}, Lp80/j;->B7(J)Ljava/lang/String;

    move-result-object v0

    iget-object p2, p2, Ll25/dk;->K7:Ljava/lang/String;

    const-string v1, ", so the read ended without waiting for it; the codec may never be released (opus_backend "

    const-string v2, ", decode_ahead "

    const-string v3, "read-aloud: the Opus decoder had not closed after "

    invoke-static {v3, v0, v1, p2, v2}, Ld2/fn;->P(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "read_aloud_decoder_close_timed_out"

    invoke-virtual {p0, v1, v0}, Lk07/fk;->BS(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final B1(Ld20/k;)Ljava/lang/Object;
    .locals 7

    iget-object v3, p1, Ld20/k;->CH:Ljava/lang/Object;

    iget-boolean v0, p1, Ld20/k;->CJ:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-boolean v4, p1, Ld20/k;->CG:Z

    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v4, p0, Lcom/anthropic/voice/internal/readaloud/h;->BG:Z

    const/4 v2, 0x1

    iput-boolean v2, p0, Lcom/anthropic/voice/internal/readaloud/h;->BG:Z

    iput-boolean v2, p0, Lcom/anthropic/voice/internal/readaloud/h;->BH:Z

    :try_start_1
    iget-object v5, p0, Lcom/anthropic/voice/internal/readaloud/h;->J:Ll18/b;

    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/h;->G:Ll25/b2;

    iget v6, v0, Ll25/b2;->N:I

    new-instance v3, Ll25/df;

    invoke-direct {v3, p0, v2}, Ll25/df;-><init>(Lcom/anthropic/voice/internal/readaloud/h;B)V

    iput-boolean v4, p1, Ld20/k;->CG:Z

    iput-boolean v2, p1, Ld20/k;->CJ:Z

    invoke-virtual {v5, v6, v3, p1}, Ll18/b;->B(ILp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    move-object v0, v3

    :try_start_2
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface {p1}, Lp58/f;->getContext()Lp58/k;

    move-result-object p1

    invoke-static {p1}, Lp90/b9;->X(Lp58/k;)V

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    iput-boolean v1, p0, Lcom/anthropic/voice/internal/readaloud/h;->BH:Z

    if-nez v0, :cond_2

    iput-boolean v4, p0, Lcom/anthropic/voice/internal/readaloud/h;->BG:Z

    :cond_2
    return-object v3

    :goto_1
    iput-boolean v1, p0, Lcom/anthropic/voice/internal/readaloud/h;->BH:Z

    invoke-virtual {p0}, Lcom/anthropic/voice/internal/readaloud/h;->B()V

    throw v0
.end method

.method public final B2(ZLd37/hj;)Ljava/lang/Object;
    .locals 8

    iget-object v3, p2, Ld37/hj;->CH:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p2, Ld37/hj;->CJ:B

    iget-object v5, p0, Lcom/anthropic/voice/internal/readaloud/h;->C:Ll25/bv;

    sget-object v4, Lp59/b;->CF:Lp59/b;

    const/4 v2, 0x0

    const/4 v6, 0x2

    const/4 v7, 0x1

    if-eqz v0, :cond_1

    if-eq v0, v7, :cond_0

    if-ne v0, v6, :cond_6

    return-object v3

    :cond_0
    iget-boolean p1, p2, Ld37/hj;->CG:Z

    goto :goto_0

    :cond_1
    iget-object v0, v5, Ll25/bv;->B:Lp90/b4;

    new-instance v1, Lj78/fb;

    invoke-direct {v1, p0, p1}, Lj78/fb;-><init>(Lcom/anthropic/voice/internal/readaloud/h;Z)V

    iput-boolean p1, p2, Ld37/hj;->CG:Z

    iput-byte v7, p2, Ld37/hj;->CJ:B

    invoke-static {v0, v1, p2}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v4, :cond_5

    :goto_0
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_3

    :cond_2
    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/h;->BX:Lp93/d1;

    invoke-virtual {v0}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    add-int/2addr v2, v7

    invoke-static {v2, v0, v1}, Lz7/d;->B4(ILp93/d1;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    new-instance v3, Ljava/lang/IllegalStateException;

    const-string v0, "Audio focus request denied on resume"

    invoke-direct {v3, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    iput-boolean p1, p2, Ld37/hj;->CG:Z

    iput-byte v6, p2, Ld37/hj;->CJ:B

    sget-object v0, Lp90/cr;->CG:Lp90/cr;

    iget-object v1, v5, Ll25/bv;->C:Lp90/b4;

    invoke-static {v0, v1}, Lm90/jk;->C9(Lp58/k;Lp58/k;)Lp58/k;

    move-result-object v0

    new-instance v1, Lk87/bl;

    const/16 v2, 0x13

    invoke-direct {v1, p0, v3, v2}, Lk87/bl;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v0, v1, p2}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object p2

    if-eq p2, v4, :cond_5

    return-object p2

    :cond_3
    iput-boolean p1, p2, Ld37/hj;->CG:Z

    const/4 v0, 0x3

    iput-byte v0, p2, Ld37/hj;->CJ:B

    iget-object v0, v5, Ll25/bv;->B:Lp90/b4;

    new-instance v1, Lj25/dk;

    invoke-direct {v1, p0, v2}, Lj25/dk;-><init>(Lcom/anthropic/voice/internal/readaloud/h;Ljava/lang/Integer;)V

    invoke-static {v0, v1, p2}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v4, :cond_4

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    :cond_4
    if-ne v0, v4, :cond_6

    :cond_5
    return-object v4

    :cond_6
    return-object v2
.end method

.method public final B3(Ll25/dk;Ll25/dz;)Ljava/lang/Object;
    .locals 5

    iget-object v3, p2, Ll25/dz;->CG:Ljava/lang/Object;

    sget-object v4, Lp59/b;->CF:Lp59/b;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p2, Ll25/dz;->CH:Z

    if-eqz v0, :cond_0

    iget-object p1, p2, Ll25/dz;->CJ:Ljava/lang/Object;

    check-cast p1, Ll25/dk;

    goto :goto_0

    :cond_0
    sget-object v0, Lp90/cr;->CG:Lp90/cr;

    new-instance v1, Ll25/dx;

    const/4 v2, 0x1

    invoke-direct {v1, p0, p1, v2}, Ll25/dx;-><init>(Lcom/anthropic/voice/internal/readaloud/h;Ll25/dk;B)V

    iput-object p1, p2, Ll25/dz;->CJ:Ljava/lang/Object;

    iput-boolean v2, p2, Ll25/dz;->CH:Z

    invoke-static {v0, v1, p2}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v4, :cond_1

    return-object v4

    :cond_1
    :goto_0
    check-cast v3, Ljava/lang/Long;

    if-eqz v3, :cond_2

    iget-object v0, p1, Ll25/dk;->KM:Ll25/m;

    invoke-virtual {v3}, Ljava/lang/Number;->longValue()J

    move-result-wide v1

    iget-object v3, v0, Ll25/m;->D:Ll28/m;

    monitor-enter v3

    :try_start_0
    invoke-virtual {v0, v1, v2}, Ll25/m;->B(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v3

    goto :goto_1

    :catchall_0
    move-exception v0

    monitor-exit v3

    throw v0

    :cond_2
    :goto_1
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public final B5(Z)V
    .locals 2

    sget-object v0, Lcom/anthropic/voice/internal/readaloud/h;->C5:[Lp77/h;

    const/4 v1, 0x3

    aget-object v0, v0, v1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iget-object p0, p0, Lcom/anthropic/voice/internal/readaloud/h;->C3:Le38/hl;

    invoke-virtual {p0, v0}, Le38/hl;->H(Ljava/lang/Object;)V

    return-void
.end method

.method public final B6(Z)V
    .locals 2

    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/h;->BR:Le38/hl;

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v0, v1}, Le38/hl;->H(Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/anthropic/voice/internal/readaloud/h;->B8()V

    return-void
.end method

.method public final B7(Z)V
    .locals 3

    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/h;->BP:Le38/hl;

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v0, v1}, Le38/hl;->H(Ljava/lang/Object;)V

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iget-object v1, p0, Lcom/anthropic/voice/internal/readaloud/h;->BQ:Lp93/d1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v2, 0x0

    invoke-virtual {v1, v2, v0}, Lp93/d1;->R(Ljava/lang/Object;Ljava/lang/Object;)Z

    invoke-virtual {p0}, Lcom/anthropic/voice/internal/readaloud/h;->B8()V

    return-void
.end method

.method public final B8()V
    .locals 7

    iget-object v2, p0, Lcom/anthropic/voice/internal/readaloud/h;->BV:Ll28/m;

    monitor-enter v2

    :try_start_0
    invoke-virtual {p0}, Lcom/anthropic/voice/internal/readaloud/h;->L()Z

    move-result v3

    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/h;->BT:Lp93/d1;

    invoke-virtual {v0}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ll25/c8;

    iget-boolean v0, v4, Ll25/c8;->B:Z

    if-eq v0, v3, :cond_0

    iget-object v5, p0, Lcom/anthropic/voice/internal/readaloud/h;->BT:Lp93/d1;

    new-instance v6, Ll25/c8;

    iget v0, v4, Ll25/c8;->C:I

    add-int/lit8 v0, v0, 0x1

    invoke-direct {v6, v3, v0}, Ll25/c8;-><init>(ZI)V

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x0

    invoke-virtual {v5, v1, v6}, Lp93/d1;->R(Ljava/lang/Object;Ljava/lang/Object;)Z

    iget-object p0, p0, Lcom/anthropic/voice/internal/readaloud/h;->BS:Lp93/d1;

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0, v1, v0}, Lp93/d1;->R(Ljava/lang/Object;Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v2

    return-void

    :goto_1
    monitor-exit v2

    throw v0
.end method

.method public final B9(Ll25/dj;Ljava/util/List;Ljava/util/List;ZLp69/b;Lp69/b;Lp69/b;Le37/c4;)Ljava/lang/Object;
    .locals 20

    move-object/from16 v9, p1

    move-object/from16 v11, p3

    move-object/from16 v12, p7

    move-object/from16 v13, p6

    move-object/from16 v14, p5

    move/from16 v15, p4

    move-object/from16 v8, p8

    iget-object v3, v8, Le37/c4;->K0:Ljava/lang/Object;

    sget-object v19, Lp59/b;->CF:Lp59/b;

    iget-byte v4, v8, Le37/c4;->CJ:B

    const-string v16, "tts"

    const-string v17, "category"

    move-object/from16 v10, p0

    const/4 v7, 0x0

    if-eqz v4, :cond_4

    iget-boolean v15, v8, Le37/c4;->CH:Z

    const/4 v0, 0x1

    if-eq v4, v0, :cond_3

    const/4 v0, 0x2

    if-eq v4, v0, :cond_2

    const/4 v0, 0x3

    if-eq v4, v0, :cond_1

    iget-object v11, v8, Le37/c4;->CG:Ljava/lang/Object;

    check-cast v11, Ljava/util/List;

    const/4 v0, 0x4

    if-eq v4, v0, :cond_0

    iget-object v12, v8, Le37/c4;->JZ:Ljava/lang/Object;

    check-cast v12, Lp69/b;

    iget-object v9, v8, Le37/c4;->CK:Ljava/lang/Object;

    check-cast v9, Ll25/dj;

    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Lcom/anthropic/voice/internal/readaloud/AudioDecoderException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_a

    :catchall_0
    move-exception v3

    goto/16 :goto_c

    :catch_0
    move-exception v3

    goto/16 :goto_d

    :catch_1
    move-exception v3

    goto/16 :goto_e

    :catch_2
    move-exception v3

    goto/16 :goto_f

    :catch_3
    move-exception v16

    goto/16 :goto_11

    :cond_0
    iget-object v12, v8, Le37/c4;->JZ:Ljava/lang/Object;

    check-cast v12, Lp69/b;

    iget-object v13, v8, Le37/c4;->JX:Ljava/lang/Object;

    check-cast v13, Lp69/b;

    iget-object v14, v8, Le37/c4;->CN:Ljava/lang/Object;

    check-cast v14, Lp69/b;

    iget-object v6, v8, Le37/c4;->CK:Ljava/lang/Object;

    check-cast v6, Ll25/dj;

    move-object v9, v6

    :try_start_1
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_7
    .catch Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException; {:try_start_1 .. :try_end_1} :catch_6
    .catch Lcom/anthropic/voice/internal/readaloud/AudioDecoderException; {:try_start_1 .. :try_end_1} :catch_5
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_4
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto/16 :goto_8

    :catchall_1
    move-exception v3

    goto/16 :goto_c

    :catch_4
    move-exception v3

    goto/16 :goto_d

    :catch_5
    move-exception v3

    goto/16 :goto_e

    :catch_6
    move-exception v3

    goto/16 :goto_f

    :catch_7
    move-exception v16

    goto/16 :goto_11

    :cond_1
    iget-object v11, v8, Le37/c4;->CG:Ljava/lang/Object;

    check-cast v11, Ljava/util/List;

    iget-object v12, v8, Le37/c4;->JZ:Ljava/lang/Object;

    check-cast v12, Lp69/b;

    iget-object v13, v8, Le37/c4;->JX:Ljava/lang/Object;

    check-cast v13, Lp69/b;

    iget-object v14, v8, Le37/c4;->CN:Ljava/lang/Object;

    check-cast v14, Lp69/b;

    iget-object v9, v8, Le37/c4;->CK:Ljava/lang/Object;

    check-cast v9, Ll25/dj;

    :try_start_2
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_b
    .catch Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException; {:try_start_2 .. :try_end_2} :catch_a
    .catch Lcom/anthropic/voice/internal/readaloud/AudioDecoderException; {:try_start_2 .. :try_end_2} :catch_9
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_8
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto/16 :goto_7

    :catchall_2
    move-exception v3

    goto/16 :goto_c

    :catch_8
    move-exception v3

    goto/16 :goto_d

    :catch_9
    move-exception v3

    goto/16 :goto_e

    :catch_a
    move-exception v3

    goto/16 :goto_f

    :catch_b
    move-exception v16

    goto/16 :goto_11

    :cond_2
    iget-object v5, v8, Le37/c4;->CG:Ljava/lang/Object;

    check-cast v5, Lq00/b;

    iget-object v4, v8, Le37/c4;->CM:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    iget-object v12, v8, Le37/c4;->JZ:Ljava/lang/Object;

    check-cast v12, Lp69/b;

    iget-object v13, v8, Le37/c4;->JX:Ljava/lang/Object;

    check-cast v13, Lp69/b;

    iget-object v14, v8, Le37/c4;->CN:Ljava/lang/Object;

    check-cast v14, Lp69/b;

    iget-object v11, v8, Le37/c4;->CP:Ljava/lang/Object;

    check-cast v11, Ljava/util/List;

    iget-object v0, v8, Le37/c4;->CL:Ljava/lang/Object;

    move-object/from16 p2, v0

    check-cast p2, Ljava/util/List;

    iget-object v6, v8, Le37/c4;->CK:Ljava/lang/Object;

    check-cast v6, Ll25/dj;

    move-object v9, v6

    :try_start_3
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_f
    .catch Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException; {:try_start_3 .. :try_end_3} :catch_e
    .catch Lcom/anthropic/voice/internal/readaloud/AudioDecoderException; {:try_start_3 .. :try_end_3} :catch_d
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_c
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    goto/16 :goto_3

    :catchall_3
    move-exception v3

    goto/16 :goto_c

    :catch_c
    move-exception v3

    goto/16 :goto_d

    :catch_d
    move-exception v3

    goto/16 :goto_e

    :catch_e
    move-exception v3

    goto/16 :goto_f

    :catch_f
    move-exception v16

    goto/16 :goto_11

    :cond_3
    iget-object v12, v8, Le37/c4;->JZ:Ljava/lang/Object;

    check-cast v12, Lp69/b;

    iget-object v13, v8, Le37/c4;->JX:Ljava/lang/Object;

    check-cast v13, Lp69/b;

    iget-object v14, v8, Le37/c4;->CN:Ljava/lang/Object;

    check-cast v14, Lp69/b;

    iget-object v11, v8, Le37/c4;->CP:Ljava/lang/Object;

    check-cast v11, Ljava/util/List;

    iget-object v0, v8, Le37/c4;->CL:Ljava/lang/Object;

    move-object/from16 p2, v0

    check-cast p2, Ljava/util/List;

    iget-object v6, v8, Le37/c4;->CK:Ljava/lang/Object;

    check-cast v6, Ll25/dj;

    move-object v9, v6

    :try_start_4
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4 .. :try_end_4} :catch_7
    .catch Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException; {:try_start_4 .. :try_end_4} :catch_10
    .catch Lcom/anthropic/voice/internal/readaloud/AudioDecoderException; {:try_start_4 .. :try_end_4} :catch_5
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    goto :goto_1

    :catch_10
    move-exception v3

    goto/16 :goto_f

    :cond_4
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    move-object v6, v9

    :try_start_5
    const-string v1, " "

    move-object v0, v11

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0x3e

    invoke-static/range {v0 .. v5}, Lp52/b2;->C9(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lp69/g;I)Ljava/lang/String;

    move-result-object v0

    const/16 v1, 0x1f4

    invoke-static {v0, v1}, Lp79/x;->F8(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v1
    :try_end_5
    .catch Ljava/util/concurrent/CancellationException; {:try_start_5 .. :try_end_5} :catch_1e
    .catch Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException; {:try_start_5 .. :try_end_5} :catch_26
    .catch Lcom/anthropic/voice/internal/readaloud/AudioDecoderException; {:try_start_5 .. :try_end_5} :catch_1c
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1b
    .catchall {:try_start_5 .. :try_end_5} :catchall_6

    if-nez v1, :cond_7

    if-nez p4, :cond_6

    :try_start_6
    invoke-interface/range {p3 .. p3}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_7

    invoke-interface/range {p3 .. p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v18

    :cond_5
    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_7

    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, Lb09/b;->V(Ljava/lang/String;)Z

    move-result v1
    :try_end_6
    .catch Ljava/util/concurrent/CancellationException; {:try_start_6 .. :try_end_6} :catch_14
    .catch Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException; {:try_start_6 .. :try_end_6} :catch_13
    .catch Lcom/anthropic/voice/internal/readaloud/AudioDecoderException; {:try_start_6 .. :try_end_6} :catch_12
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_11
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    if-eqz v1, :cond_5

    goto :goto_0

    :catchall_4
    move-exception v3

    goto/16 :goto_c

    :catch_11
    move-exception v3

    goto/16 :goto_d

    :catch_12
    move-exception v3

    goto/16 :goto_e

    :catch_13
    move-exception v3

    goto/16 :goto_f

    :catch_14
    move-exception v16

    goto/16 :goto_11

    :cond_6
    :goto_0
    :try_start_7
    iget-object v3, v10, Lcom/anthropic/voice/internal/readaloud/h;->N:Lk07/fk;
    :try_end_7
    .catch Ljava/util/concurrent/CancellationException; {:try_start_7 .. :try_end_7} :catch_1e
    .catch Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException; {:try_start_7 .. :try_end_7} :catch_1d
    .catch Lcom/anthropic/voice/internal/readaloud/AudioDecoderException; {:try_start_7 .. :try_end_7} :catch_1c
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_1b
    .catchall {:try_start_7 .. :try_end_7} :catchall_6

    :try_start_8
    iput-object v9, v8, Le37/c4;->CK:Ljava/lang/Object;

    move-object/from16 v1, p2

    iput-object v1, v8, Le37/c4;->CL:Ljava/lang/Object;

    iput-object v11, v8, Le37/c4;->CP:Ljava/lang/Object;

    iput-object v14, v8, Le37/c4;->CN:Ljava/lang/Object;

    iput-object v13, v8, Le37/c4;->JX:Ljava/lang/Object;
    :try_end_8
    .catch Ljava/util/concurrent/CancellationException; {:try_start_8 .. :try_end_8} :catch_1a
    .catch Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException; {:try_start_8 .. :try_end_8} :catch_18
    .catch Lcom/anthropic/voice/internal/readaloud/AudioDecoderException; {:try_start_8 .. :try_end_8} :catch_17
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_16
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    :try_start_9
    iput-object v12, v8, Le37/c4;->JZ:Ljava/lang/Object;

    iput-boolean v15, v8, Le37/c4;->CH:Z

    const/4 v1, 0x1

    iput-byte v1, v8, Le37/c4;->CJ:B

    invoke-virtual {v3, v0, v8}, Lk07/fk;->B3(Ljava/lang/String;Lp58/f;)Ljava/lang/Object;

    move-result-object v3
    :try_end_9
    .catch Ljava/util/concurrent/CancellationException; {:try_start_9 .. :try_end_9} :catch_19
    .catch Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException; {:try_start_9 .. :try_end_9} :catch_18
    .catch Lcom/anthropic/voice/internal/readaloud/AudioDecoderException; {:try_start_9 .. :try_end_9} :catch_17
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_16
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    move-object/from16 v0, v19

    if-eq v3, v0, :cond_14

    :goto_1
    move-object v4, v3

    :try_start_a
    check-cast v4, Ljava/lang/String;
    :try_end_a
    .catch Ljava/util/concurrent/CancellationException; {:try_start_a .. :try_end_a} :catch_15
    .catch Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException; {:try_start_a .. :try_end_a} :catch_10
    .catch Lcom/anthropic/voice/internal/readaloud/AudioDecoderException; {:try_start_a .. :try_end_a} :catch_5
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_4
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    goto :goto_2

    :catch_15
    move-exception v16

    goto/16 :goto_11

    :catchall_5
    move-exception v3

    goto/16 :goto_c

    :catch_16
    move-exception v3

    goto/16 :goto_d

    :catch_17
    move-exception v3

    goto/16 :goto_e

    :catch_18
    move-exception v3

    goto/16 :goto_f

    :catch_19
    move-exception v16

    goto/16 :goto_11

    :catch_1a
    move-exception v16

    goto/16 :goto_11

    :catchall_6
    move-exception v3

    goto/16 :goto_c

    :catch_1b
    move-exception v3

    goto/16 :goto_d

    :catch_1c
    move-exception v3

    goto/16 :goto_e

    :catch_1d
    move-exception v3

    goto/16 :goto_f

    :catch_1e
    move-exception v16

    goto/16 :goto_11

    :cond_7
    :goto_2
    :try_start_b
    iget-object v5, v10, Lcom/anthropic/voice/internal/readaloud/h;->B4:Lq00/d;

    iput-object v6, v8, Le37/c4;->CK:Ljava/lang/Object;

    move-object/from16 v2, p2

    iput-object v2, v8, Le37/c4;->CL:Ljava/lang/Object;

    iput-object v11, v8, Le37/c4;->CP:Ljava/lang/Object;

    iput-object v14, v8, Le37/c4;->CN:Ljava/lang/Object;

    iput-object v13, v8, Le37/c4;->JX:Ljava/lang/Object;

    iput-object v12, v8, Le37/c4;->JZ:Ljava/lang/Object;

    iput-object v4, v8, Le37/c4;->CM:Ljava/lang/Object;

    iput-object v5, v8, Le37/c4;->CG:Ljava/lang/Object;

    iput-boolean v15, v8, Le37/c4;->CH:Z

    const/4 v2, 0x2

    iput-byte v2, v8, Le37/c4;->CJ:B

    invoke-virtual {v5, v7, v8}, Lq00/d;->B(Ljava/lang/Object;Lp58/f;)Ljava/lang/Object;

    move-result-object v0
    :try_end_b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_b .. :try_end_b} :catch_15
    .catch Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException; {:try_start_b .. :try_end_b} :catch_25
    .catch Lcom/anthropic/voice/internal/readaloud/AudioDecoderException; {:try_start_b .. :try_end_b} :catch_5
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_4
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    move-object/from16 v1, v19

    if-eq v0, v1, :cond_14

    :goto_3
    :try_start_c
    iget v0, v10, Lcom/anthropic/voice/internal/readaloud/h;->B7:I

    iget v1, v6, Ll25/dj;->C:I

    if-eq v0, v1, :cond_8

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_7

    :try_start_d
    invoke-interface {v5, v7}, Lq00/b;->S(Ljava/lang/Object;)V
    :try_end_d
    .catch Ljava/util/concurrent/CancellationException; {:try_start_d .. :try_end_d} :catch_f
    .catch Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException; {:try_start_d .. :try_end_d} :catch_e
    .catch Lcom/anthropic/voice/internal/readaloud/AudioDecoderException; {:try_start_d .. :try_end_d} :catch_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_c
    .catchall {:try_start_d .. :try_end_d} :catchall_3

    return-object v0

    :catchall_7
    move-exception v0

    goto/16 :goto_b

    :cond_8
    :try_start_e
    iput v1, v10, Lcom/anthropic/voice/internal/readaloud/h;->B8:I

    iget-object v0, v6, Ll25/dj;->B:Ljava/lang/String;

    iput-object v0, v10, Lcom/anthropic/voice/internal/readaloud/h;->B9:Ljava/lang/String;
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    :try_start_f
    invoke-interface {v5, v7}, Lq00/b;->S(Ljava/lang/Object;)V

    if-nez v4, :cond_9

    if-eqz v15, :cond_d

    :cond_9
    const/4 v0, 0x0

    if-eqz v4, :cond_a

    invoke-static {v4}, Lb09/b;->Q(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v0

    :cond_a
    if-nez v0, :cond_b

    sget-object v0, Lp52/b9;->CF:Lp52/b9;

    :cond_b
    const/4 v3, 0x0

    if-eqz v15, :cond_c

    iget-object v1, v10, Lcom/anthropic/voice/internal/readaloud/h;->L:Lb09/b;

    invoke-virtual {v1, v4}, Lb09/b;->J(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    :cond_c
    new-instance v11, Ljava/util/ArrayList;

    move-object/from16 v1, p2

    const/16 v2, 0xa

    invoke-static {v1, v2}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v11, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface/range {p2 .. p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v18

    :goto_4
    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_d

    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1, v0, v3}, Ll25/ff;->B(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Ll25/fd;

    move-result-object v1

    iget-object v1, v1, Ll25/fd;->B:Ljava/lang/String;

    invoke-virtual {v11, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_d
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v11}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v18

    :cond_e
    :goto_5
    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_f

    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v0, v4

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_e

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_f
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v4, 0x0

    const/4 v5, 0x0

    :goto_6
    if-ge v4, v2, :cond_10

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v4, v4, 0x1

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Lj77/fg;->B7(Ljava/lang/String;)I

    move-result v0

    add-int/2addr v5, v0

    goto :goto_6

    :cond_10
    invoke-static {v5}, Lm90/l2;->B(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, v6, Ll25/dj;->L:Ljava/lang/Integer;

    iget-object v0, v10, Lcom/anthropic/voice/internal/readaloud/h;->BC:Ll25/dk;

    if-eqz v0, :cond_11

    sget-object v1, Ll35/c1;->CL:Ll35/c1;

    iput-object v1, v0, Ll25/dk;->KP:Ll35/c1;

    :cond_11
    iput-object v6, v8, Le37/c4;->CK:Ljava/lang/Object;

    iput-object v7, v8, Le37/c4;->CL:Ljava/lang/Object;

    iput-object v7, v8, Le37/c4;->CP:Ljava/lang/Object;

    iput-object v14, v8, Le37/c4;->CN:Ljava/lang/Object;

    iput-object v13, v8, Le37/c4;->JX:Ljava/lang/Object;

    iput-object v12, v8, Le37/c4;->JZ:Ljava/lang/Object;

    iput-object v7, v8, Le37/c4;->CM:Ljava/lang/Object;

    iput-object v11, v8, Le37/c4;->CG:Ljava/lang/Object;

    iput-boolean v15, v8, Le37/c4;->CH:Z
    :try_end_f
    .catch Ljava/util/concurrent/CancellationException; {:try_start_f .. :try_end_f} :catch_f
    .catch Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException; {:try_start_f .. :try_end_f} :catch_e
    .catch Lcom/anthropic/voice/internal/readaloud/AudioDecoderException; {:try_start_f .. :try_end_f} :catch_d
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_c
    .catchall {:try_start_f .. :try_end_f} :catchall_3

    const/4 v0, 0x3

    :try_start_10
    iput-byte v0, v8, Le37/c4;->CJ:B

    const/4 v0, 0x1

    invoke-static {v10, v7, v8, v0}, Lcom/anthropic/voice/internal/readaloud/h;->BF(Lcom/anthropic/voice/internal/readaloud/h;Ll35/c1;Lp58/f;I)Ljava/lang/Object;

    move-result-object v0
    :try_end_10
    .catch Ljava/util/concurrent/CancellationException; {:try_start_10 .. :try_end_10} :catch_f
    .catch Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException; {:try_start_10 .. :try_end_10} :catch_1f
    .catch Lcom/anthropic/voice/internal/readaloud/AudioDecoderException; {:try_start_10 .. :try_end_10} :catch_d
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_c
    .catchall {:try_start_10 .. :try_end_10} :catchall_3

    move-object/from16 v1, v19

    if-eq v0, v1, :cond_14

    :goto_7
    :try_start_11
    iget-object v0, v10, Lcom/anthropic/voice/internal/readaloud/h;->B2:Lp93/d1;

    invoke-virtual {v0}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp90/c7;

    if-eqz v3, :cond_12

    iput-object v9, v8, Le37/c4;->CK:Ljava/lang/Object;

    iput-object v7, v8, Le37/c4;->CL:Ljava/lang/Object;

    iput-object v7, v8, Le37/c4;->CP:Ljava/lang/Object;

    iput-object v14, v8, Le37/c4;->CN:Ljava/lang/Object;

    iput-object v13, v8, Le37/c4;->JX:Ljava/lang/Object;

    iput-object v12, v8, Le37/c4;->JZ:Ljava/lang/Object;

    iput-object v7, v8, Le37/c4;->CM:Ljava/lang/Object;

    iput-object v11, v8, Le37/c4;->CG:Ljava/lang/Object;

    iput-boolean v15, v8, Le37/c4;->CH:Z

    const/4 v0, 0x4

    iput-byte v0, v8, Le37/c4;->CJ:B

    invoke-static {v3, v8}, Lp90/b9;->R(Lp90/c7;Lp58/f;)Ljava/lang/Object;

    move-result-object v0
    :try_end_11
    .catch Ljava/util/concurrent/CancellationException; {:try_start_11 .. :try_end_11} :catch_20
    .catch Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException; {:try_start_11 .. :try_end_11} :catch_1f
    .catch Lcom/anthropic/voice/internal/readaloud/AudioDecoderException; {:try_start_11 .. :try_end_11} :catch_d
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_c
    .catchall {:try_start_11 .. :try_end_11} :catchall_3

    move-object/from16 v1, v19

    if-ne v0, v1, :cond_12

    goto :goto_9

    :catch_1f
    move-exception v3

    goto/16 :goto_f

    :catch_20
    move-exception v16

    goto/16 :goto_11

    :cond_12
    :goto_8
    :try_start_12
    iget v0, v10, Lcom/anthropic/voice/internal/readaloud/h;->B8:I

    iget v1, v9, Ll25/dj;->C:I

    if-eq v0, v1, :cond_13

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;
    :try_end_12
    .catch Ljava/util/concurrent/CancellationException; {:try_start_12 .. :try_end_12} :catch_20
    .catch Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException; {:try_start_12 .. :try_end_12} :catch_1f
    .catch Lcom/anthropic/voice/internal/readaloud/AudioDecoderException; {:try_start_12 .. :try_end_12} :catch_d
    .catch Ljava/lang/Exception; {:try_start_12 .. :try_end_12} :catch_c
    .catchall {:try_start_12 .. :try_end_12} :catchall_3

    return-object v0

    :cond_13
    :try_start_13
    new-instance v0, Ld52/br;
    :try_end_13
    .catch Ljava/util/concurrent/CancellationException; {:try_start_13 .. :try_end_13} :catch_20
    .catch Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException; {:try_start_13 .. :try_end_13} :catch_1f
    .catch Lcom/anthropic/voice/internal/readaloud/AudioDecoderException; {:try_start_13 .. :try_end_13} :catch_d
    .catch Ljava/lang/Exception; {:try_start_13 .. :try_end_13} :catch_c
    .catchall {:try_start_13 .. :try_end_13} :catchall_3

    move-object v1, v10

    move-object v2, v9

    move-object v3, v11

    move-object v4, v14

    move-object v5, v13

    :try_start_14
    invoke-direct/range {v0 .. v5}, Ld52/br;-><init>(Lcom/anthropic/voice/internal/readaloud/h;Ll25/dj;Ljava/util/List;Lp69/b;Lp69/b;)V
    :try_end_14
    .catch Ljava/util/concurrent/CancellationException; {:try_start_14 .. :try_end_14} :catch_24
    .catch Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException; {:try_start_14 .. :try_end_14} :catch_23
    .catch Lcom/anthropic/voice/internal/readaloud/AudioDecoderException; {:try_start_14 .. :try_end_14} :catch_22
    .catch Ljava/lang/Exception; {:try_start_14 .. :try_end_14} :catch_21
    .catchall {:try_start_14 .. :try_end_14} :catchall_8

    :try_start_15
    iput-object v9, v8, Le37/c4;->CK:Ljava/lang/Object;

    iput-object v7, v8, Le37/c4;->CL:Ljava/lang/Object;

    iput-object v7, v8, Le37/c4;->CP:Ljava/lang/Object;

    iput-object v7, v8, Le37/c4;->CN:Ljava/lang/Object;

    iput-object v7, v8, Le37/c4;->JX:Ljava/lang/Object;

    iput-object v12, v8, Le37/c4;->JZ:Ljava/lang/Object;

    iput-object v7, v8, Le37/c4;->CM:Ljava/lang/Object;

    iput-object v7, v8, Le37/c4;->CG:Ljava/lang/Object;

    iput-boolean v15, v8, Le37/c4;->CH:Z

    const/4 v1, 0x5

    iput-byte v1, v8, Le37/c4;->CJ:B

    invoke-static {v0, v8}, Lp90/b9;->T(Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0
    :try_end_15
    .catch Ljava/util/concurrent/CancellationException; {:try_start_15 .. :try_end_15} :catch_20
    .catch Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException; {:try_start_15 .. :try_end_15} :catch_1f
    .catch Lcom/anthropic/voice/internal/readaloud/AudioDecoderException; {:try_start_15 .. :try_end_15} :catch_d
    .catch Ljava/lang/Exception; {:try_start_15 .. :try_end_15} :catch_c
    .catchall {:try_start_15 .. :try_end_15} :catchall_3

    move-object/from16 v1, v19

    if-ne v0, v1, :cond_15

    :cond_14
    :goto_9
    return-object v19

    :cond_15
    :goto_a
    :try_start_16
    iget v0, v9, Ll25/dj;->G:I

    if-nez v0, :cond_1e

    invoke-static {v9}, Ll25/dj;->C(Ll25/dj;)Ll25/bk;

    move-result-object v0

    invoke-static {v0}, Ll25/c7;->C(Ll25/bk;)I

    move-result v4

    iput v4, v9, Ll25/dj;->G:I

    iget-object v3, v0, Ll25/bk;->K3:Ljava/lang/Exception;

    if-eqz v3, :cond_1e

    const/16 v1, 0x8

    if-eq v4, v1, :cond_16

    invoke-static {v3}, Lj78/bj;->BR(Ljava/lang/Throwable;)Z

    move-result v0

    if-nez v0, :cond_16

    const/4 v3, 0x0

    :cond_16
    if-eqz v3, :cond_1e

    iput-object v3, v9, Ll25/dj;->H:Ljava/lang/Throwable;

    iget v0, v9, Ll25/dj;->G:I

    if-ne v0, v1, :cond_1e

    iget-object v0, v10, Lcom/anthropic/voice/internal/readaloud/h;->H:Lk07/fk;

    const/16 v1, 0xe

    invoke-static {v0, v3, v7, v7, v1}, Lk07/fk;->B5(Lk07/fk;Ljava/lang/Throwable;ILjava/util/Map;I)V
    :try_end_16
    .catch Ljava/util/concurrent/CancellationException; {:try_start_16 .. :try_end_16} :catch_20
    .catch Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException; {:try_start_16 .. :try_end_16} :catch_1f
    .catch Lcom/anthropic/voice/internal/readaloud/AudioDecoderException; {:try_start_16 .. :try_end_16} :catch_d
    .catch Ljava/lang/Exception; {:try_start_16 .. :try_end_16} :catch_c
    .catchall {:try_start_16 .. :try_end_16} :catchall_3

    goto/16 :goto_10

    :catchall_8
    move-exception v3

    goto :goto_c

    :catch_21
    move-exception v3

    goto :goto_d

    :catch_22
    move-exception v3

    goto :goto_e

    :catch_23
    move-exception v3

    goto :goto_f

    :catch_24
    move-exception v16

    goto/16 :goto_11

    :goto_b
    :try_start_17
    invoke-interface {v5, v7}, Lq00/b;->S(Ljava/lang/Object;)V

    throw v0
    :try_end_17
    .catch Ljava/util/concurrent/CancellationException; {:try_start_17 .. :try_end_17} :catch_f
    .catch Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException; {:try_start_17 .. :try_end_17} :catch_1f
    .catch Lcom/anthropic/voice/internal/readaloud/AudioDecoderException; {:try_start_17 .. :try_end_17} :catch_d
    .catch Ljava/lang/Exception; {:try_start_17 .. :try_end_17} :catch_c
    .catchall {:try_start_17 .. :try_end_17} :catchall_3

    :catch_25
    move-exception v3

    goto :goto_f

    :catch_26
    move-exception v3

    goto :goto_f

    :goto_c
    iget-object v0, v9, Ll25/dj;->D:Ll25/dk;

    invoke-virtual {v0}, Ll25/dk;->H8()Ll26/l;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_17

    invoke-interface {v0}, Ll26/l;->D()Ljava/lang/Integer;

    move-result-object v1

    :cond_17
    const/4 v2, 0x0

    if-eqz v0, :cond_18

    invoke-interface {v0}, Ll26/l;->L()Ljava/lang/String;

    move-result-object v2

    :cond_18
    invoke-static {v1, v2}, Ll25/c7;->F(Ljava/lang/Integer;Ljava/lang/String;)I

    move-result v0

    if-nez v0, :cond_19

    const/16 v0, 0x8

    :cond_19
    iput v0, v9, Ll25/dj;->G:I

    const/16 v1, 0x8

    if-ne v0, v1, :cond_1a

    iput-object v3, v9, Ll25/dj;->H:Ljava/lang/Throwable;

    :cond_1a
    :try_start_18
    iget-object v0, v10, Lcom/anthropic/voice/internal/readaloud/h;->H:Lk07/fk;

    move-object/from16 v1, v16

    move-object/from16 v2, v17

    invoke-static {v2, v1}, Lp51/j;->G(Ljava/lang/Object;Ljava/lang/Object;)Lp51/k;

    move-result-object v1

    invoke-static {v1}, Lp52/bl;->B8(Lp51/k;)Ljava/util/Map;

    move-result-object v1

    const/4 v2, 0x4

    invoke-static {v0, v3, v7, v1, v2}, Lk07/fk;->B5(Lk07/fk;Ljava/lang/Throwable;ILjava/util/Map;I)V
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_9

    :catchall_9
    throw v3

    :goto_d
    invoke-virtual {v9, v3}, Ll25/dj;->B(Ljava/lang/Exception;)Ll25/bk;

    move-result-object v0

    invoke-static {v0}, Ll25/c7;->D(Ll25/bk;)I

    move-result v0

    iput v0, v9, Ll25/dj;->G:I

    const/16 v1, 0x8

    if-ne v0, v1, :cond_1b

    iput-object v3, v9, Ll25/dj;->H:Ljava/lang/Throwable;

    iget-object v0, v10, Lcom/anthropic/voice/internal/readaloud/h;->H:Lk07/fk;

    const/16 v1, 0xe

    invoke-static {v0, v3, v7, v7, v1}, Lk07/fk;->B5(Lk07/fk;Ljava/lang/Throwable;ILjava/util/Map;I)V

    goto :goto_10

    :cond_1b
    invoke-static {v3}, Lj78/bj;->BR(Ljava/lang/Throwable;)Z

    move-result v0

    if-eqz v0, :cond_1e

    iput-object v3, v9, Ll25/dj;->H:Ljava/lang/Throwable;

    goto :goto_10

    :goto_e
    const/16 v0, 0xa

    iput v0, v9, Ll25/dj;->G:I

    iget-object v0, v10, Lcom/anthropic/voice/internal/readaloud/h;->H:Lk07/fk;

    move-object/from16 v1, v16

    move-object/from16 v2, v17

    invoke-static {v2, v1}, Lp51/j;->G(Ljava/lang/Object;Ljava/lang/Object;)Lp51/k;

    move-result-object v1

    invoke-static {v1}, Lp52/bl;->B8(Lp51/k;)Ljava/util/Map;

    move-result-object v1

    const/4 v2, 0x2

    invoke-static {v0, v3, v2, v1, v2}, Lk07/fk;->B5(Lk07/fk;Ljava/lang/Throwable;ILjava/util/Map;I)V

    goto :goto_10

    :goto_f
    const/16 v0, 0x9

    iput v0, v9, Ll25/dj;->G:I

    iget-object v4, v10, Lcom/anthropic/voice/internal/readaloud/h;->H:Lk07/fk;

    iget-object v0, v3, Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException;->CF:Ljava/lang/Integer;

    if-eqz v0, :cond_1c

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v1, -0x6

    const/4 v5, 0x2

    if-eq v0, v1, :cond_1d

    :cond_1c
    const/4 v5, 0x3

    :cond_1d
    move-object/from16 v0, v16

    move-object/from16 v1, v17

    invoke-static {v1, v0}, Lp51/j;->G(Ljava/lang/Object;Ljava/lang/Object;)Lp51/k;

    move-result-object v6

    const-string v0, "write_error"

    invoke-virtual {v3}, Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException;->C()Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v0, v1}, Lp51/j;->G(Ljava/lang/Object;Ljava/lang/Object;)Lp51/k;

    move-result-object v0

    const-string v1, "track_play_state"

    invoke-virtual {v3}, Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException;->B()Ljava/lang/Integer;

    move-result-object v2

    invoke-static {v1, v2}, Lp51/j;->G(Ljava/lang/Object;Ljava/lang/Object;)Lp51/k;

    move-result-object v1

    filled-new-array {v6, v0, v1}, [Lp51/k;

    move-result-object v0

    invoke-static {v0}, Lp52/bk;->BC([Lp51/k;)Ljava/util/Map;

    move-result-object v0

    const/4 v1, 0x2

    invoke-static {v4, v3, v5, v0, v1}, Lk07/fk;->B5(Lk07/fk;Ljava/lang/Throwable;ILjava/util/Map;I)V

    :cond_1e
    :goto_10
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :goto_11
    iget-object v0, v9, Ll25/dj;->D:Ll25/dk;

    iget-object v0, v0, Ll25/dk;->KP:Ll35/c1;

    if-nez v0, :cond_1f

    iget-object v0, v9, Ll25/dj;->D:Ll25/dk;

    invoke-interface {v12}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ll35/c1;

    iput-object v1, v0, Ll25/dk;->KP:Ll35/c1;

    :cond_1f
    iget-object v0, v9, Ll25/dj;->D:Ll25/dk;

    invoke-virtual {v0}, Ll25/dk;->H7()Ljava/lang/Exception;

    move-result-object v3

    if-eqz v3, :cond_20

    invoke-static {v3}, Lj78/bj;->B9(Ljava/lang/Exception;)I

    move-result v0

    iput v0, v9, Ll25/dj;->G:I

    iput-object v3, v9, Ll25/dj;->H:Ljava/lang/Throwable;

    const/16 v1, 0x8

    if-ne v0, v1, :cond_21

    iget-object v0, v10, Lcom/anthropic/voice/internal/readaloud/h;->H:Lk07/fk;

    const/16 v1, 0xe

    invoke-static {v0, v3, v7, v7, v1}, Lk07/fk;->B5(Lk07/fk;Ljava/lang/Throwable;ILjava/util/Map;I)V

    goto :goto_12

    :cond_20
    const/4 v0, 0x2

    iput v0, v9, Ll25/dj;->G:I

    :cond_21
    :goto_12
    throw v16
.end method

.method public final BB(Ljava/lang/String;Lc13/p;Lp69/b;Lp69/b;ZLjava/lang/String;Ll20/bn;Ll25/f2;)Ljava/lang/Object;
    .locals 14

    move-object/from16 v0, p8

    move-object/from16 v8, p6

    move/from16 v13, p5

    move-object/from16 p6, p1

    iget-object v4, v0, Ll25/f2;->K5:Ljava/lang/Object;

    sget-object v3, Lp59/b;->CF:Lp59/b;

    iget-byte v1, v0, Ll25/f2;->K7:B

    const/4 v2, 0x1

    const/4 v5, 0x2

    const/4 v7, 0x0

    if-eqz v1, :cond_4

    if-eq v1, v2, :cond_3

    if-eq v1, v5, :cond_2

    const/4 v2, 0x3

    if-eq v1, v2, :cond_1

    const/4 v2, 0x4

    if-eq v1, v2, :cond_0

    iget v9, v0, Ll25/f2;->K4:I

    iget-object v10, v0, Ll25/f2;->JZ:Ljava/lang/Throwable;

    iget-object v8, v0, Ll25/f2;->JX:Ll25/dj;

    iget-object v0, v0, Ll25/f2;->CN:Lq00/d;

    check-cast v0, Ll33/b;

    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_9

    :cond_0
    iget-boolean v1, v0, Ll25/f2;->K1:Z

    move p1, v1

    iget v9, v0, Ll25/f2;->K4:I

    iget-object v8, v0, Ll25/f2;->JX:Ll25/dj;

    iget-object v10, v0, Ll25/f2;->CP:Ll25/dk;

    iget-object v0, v0, Ll25/f2;->CN:Lq00/d;

    check-cast v0, Ll33/b;

    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_7

    :cond_1
    iget v9, v0, Ll25/f2;->K4:I

    iget v6, v0, Ll25/f2;->K3:I

    iget-wide v11, v0, Ll25/f2;->K2:J

    iget-boolean v13, v0, Ll25/f2;->K0:Z

    iget-object v8, v0, Ll25/f2;->JX:Ll25/dj;

    iget-object v10, v0, Ll25/f2;->CP:Ll25/dk;

    iget-object v1, v0, Ll25/f2;->CN:Lq00/d;

    check-cast v1, Ll33/b;

    :try_start_0
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_6

    :catchall_0
    move-exception v10

    goto/16 :goto_8

    :cond_2
    iget v6, v0, Ll25/f2;->K3:I

    iget-wide v11, v0, Ll25/f2;->K2:J

    iget-boolean v13, v0, Ll25/f2;->K0:Z

    iget-object v10, v0, Ll25/f2;->CN:Lq00/d;

    iget-object v2, v0, Ll25/f2;->CM:Ljava/util/ArrayList;

    iget-object v1, v0, Ll25/f2;->CL:Ljava/util/List;

    move-object/from16 p2, v1

    iget-object v1, v0, Ll25/f2;->CK:Lp69/b;

    move-object/from16 p7, v1

    iget-object v8, v0, Ll25/f2;->CJ:Ljava/lang/String;

    iget-object v1, v0, Ll25/f2;->CH:Lp69/b;

    move-object/from16 p4, v1

    iget-object v1, v0, Ll25/f2;->CG:Lp69/b;

    move-object/from16 p3, v1

    iget-object v1, v0, Ll25/f2;->CF:Ljava/lang/String;

    move-object/from16 p6, v1

    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_3
    iget-wide v11, v0, Ll25/f2;->K2:J

    iget-boolean v13, v0, Ll25/f2;->K0:Z

    iget-object v1, v0, Ll25/f2;->CK:Lp69/b;

    move-object/from16 p7, v1

    iget-object v8, v0, Ll25/f2;->CJ:Ljava/lang/String;

    iget-object v1, v0, Ll25/f2;->CH:Lp69/b;

    move-object/from16 p4, v1

    iget-object v1, v0, Ll25/f2;->CG:Lp69/b;

    move-object/from16 p3, v1

    iget-object v1, v0, Ll25/f2;->CF:Ljava/lang/String;

    move-object/from16 p6, v1

    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    goto :goto_0

    :cond_4
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object v1, p0, Lcom/anthropic/voice/internal/readaloud/h;->F:Ll28/n;

    invoke-interface {v1}, Ll28/n;->B()J

    move-result-wide v11

    move-object v1, p1

    iput-object v1, v0, Ll25/f2;->CF:Ljava/lang/String;

    move-object/from16 v1, p3

    iput-object v1, v0, Ll25/f2;->CG:Lp69/b;

    move-object/from16 v1, p4

    iput-object v1, v0, Ll25/f2;->CH:Lp69/b;

    iput-object v8, v0, Ll25/f2;->CJ:Ljava/lang/String;

    move-object/from16 v1, p7

    iput-object v1, v0, Ll25/f2;->CK:Lp69/b;

    iput-boolean v13, v0, Ll25/f2;->K0:Z

    iput-wide v11, v0, Ll25/f2;->K2:J

    iput-byte v2, v0, Ll25/f2;->K7:B

    move-object/from16 v1, p2

    invoke-static {v1, v0}, Ll36/b;->BB(Lp93/p;Lp58/f;)Ljava/lang/Object;

    move-result-object v4

    if-eq v4, v3, :cond_17

    :goto_0
    move-object/from16 p2, v4

    check-cast p2, Ljava/util/List;

    new-instance v4, Ljava/util/ArrayList;

    move-object/from16 v1, p2

    const/16 v2, 0xa

    invoke-static {v1, v2}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v4, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface/range {p2 .. p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    sget-object v2, Ll25/ff;->B:Lp79/v;

    sget-object v2, Lp52/b9;->CF:Lp52/b9;

    invoke-static {v1, v2, v7}, Ll25/ff;->B(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Ll25/fd;

    move-result-object v1

    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_5
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    const/4 v6, 0x0

    if-nez v1, :cond_7

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v10

    const/4 v9, 0x0

    :cond_6
    if-ge v9, v10, :cond_7

    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    add-int/lit8 v9, v9, 0x1

    check-cast v1, Ll25/fd;

    iget-boolean v1, v1, Ll25/fd;->C:Z

    if-eqz v1, :cond_6

    const/4 v6, 0x1

    :cond_7
    new-instance v2, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {v4, v1}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v2, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v10

    const/4 v9, 0x0

    :goto_2
    if-ge v9, v10, :cond_8

    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    add-int/lit8 v9, v9, 0x1

    check-cast v1, Ll25/fd;

    iget-object v1, v1, Ll25/fd;->B:Ljava/lang/String;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_8
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_a

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v9

    const/4 v4, 0x0

    :cond_9
    if-ge v4, v9, :cond_a

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    add-int/lit8 v4, v4, 0x1

    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_9

    goto :goto_3

    :cond_a
    if-eqz v6, :cond_14

    :goto_3
    iget-object v10, p0, Lcom/anthropic/voice/internal/readaloud/h;->B4:Lq00/d;

    move-object/from16 v1, p6

    iput-object v1, v0, Ll25/f2;->CF:Ljava/lang/String;

    move-object/from16 v1, p3

    iput-object v1, v0, Ll25/f2;->CG:Lp69/b;

    move-object/from16 v1, p4

    iput-object v1, v0, Ll25/f2;->CH:Lp69/b;

    iput-object v8, v0, Ll25/f2;->CJ:Ljava/lang/String;

    move-object/from16 v1, p7

    iput-object v1, v0, Ll25/f2;->CK:Lp69/b;

    move-object/from16 v1, p2

    iput-object v1, v0, Ll25/f2;->CL:Ljava/util/List;

    iput-object v2, v0, Ll25/f2;->CM:Ljava/util/ArrayList;

    iput-object v10, v0, Ll25/f2;->CN:Lq00/d;

    iput-boolean v13, v0, Ll25/f2;->K0:Z

    iput-wide v11, v0, Ll25/f2;->K2:J

    iput v6, v0, Ll25/f2;->K3:I

    iput-byte v5, v0, Ll25/f2;->K7:B

    invoke-virtual {v10, v7, v0}, Lq00/d;->B(Ljava/lang/Object;Lp58/f;)Ljava/lang/Object;

    move-result-object v1

    if-eq v1, v3, :cond_17

    :goto_4
    :try_start_1
    invoke-virtual {p0}, Lcom/anthropic/voice/internal/readaloud/h;->H()Ljava/lang/String;

    move-result-object v1

    move-object/from16 v5, p6

    invoke-static {v1, v5}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    if-eqz v1, :cond_b

    if-nez v13, :cond_b

    invoke-interface {v10, v7}, Lq00/b;->S(Ljava/lang/Object;)V

    return-object v7

    :cond_b
    :try_start_2
    iget-object v1, p0, Lcom/anthropic/voice/internal/readaloud/h;->BN:Le38/hl;

    sget-object v4, Lcom/anthropic/voice/internal/readaloud/h;->C5:[Lp77/h;

    aget-object v4, v4, v7

    invoke-virtual {v1, v5}, Le38/hl;->H(Ljava/lang/Object;)V

    iget v1, p0, Lcom/anthropic/voice/internal/readaloud/h;->B7:I

    add-int/lit8 v9, v1, 0x1

    iput v9, p0, Lcom/anthropic/voice/internal/readaloud/h;->B7:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    invoke-interface {v10, v7}, Lq00/b;->S(Ljava/lang/Object;)V

    iget-object v1, p0, Lcom/anthropic/voice/internal/readaloud/h;->M:Li98/b2;

    iget-object v1, v1, Li98/b2;->B:Lp69/b;

    invoke-interface {v1}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_c

    sget-object p1, Ll33/b;->CJ:Ll33/b;

    goto :goto_5

    :cond_c
    sget-object p1, Ll33/b;->CH:Ll33/b;

    :goto_5
    if-nez v8, :cond_d

    invoke-static/range {p6 .. p6}, Lm90/jk;->C7(Ljava/lang/String;)Lp82/c;

    move-result-object v1

    move-object v8, v5

    if-nez v1, :cond_d

    const-string v8, "synthetic"

    :cond_d
    new-instance v10, Ll25/dk;

    iget-object v4, p0, Lcom/anthropic/voice/internal/readaloud/h;->G:Ll25/b2;

    iget-object v1, v4, Ll25/b2;->J:Lp80/j;

    move-object/from16 p5, v1

    iget-object v4, v4, Ll25/b2;->D:Lb13/bv;

    iget-object v4, v4, Lb13/bv;->D:Ljava/lang/Object;

    check-cast v4, Ld92/bw;

    invoke-static {v4, v7}, Lj77/fc;->BQ(Ll09/f;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp80/j;

    if-nez v1, :cond_e

    const/4 v1, 0x0

    :cond_e
    if-eqz v1, :cond_f

    iget-wide v4, v1, Lp80/j;->CF:J

    invoke-static {v4, v5}, Lp80/j;->B0(J)Z

    move-result v4

    if-nez v4, :cond_10

    :cond_f
    const/4 v1, 0x0

    :cond_10
    move-object v4, p1

    move-object/from16 v5, p5

    invoke-direct {v10, v8, v4, v5, v1}, Ll25/dk;-><init>(Ljava/lang/String;Ll33/b;Lp80/j;Lp80/j;)V

    new-instance v8, Ll25/dj;

    new-instance v1, Lb58/dv;

    invoke-direct {v1, p0, v10, v11, v12}, Lb58/dv;-><init>(Lcom/anthropic/voice/internal/readaloud/h;Ll25/dk;J)V

    move-object/from16 v4, p6

    invoke-direct {v8, v4, v9, v10, v1}, Ll25/dj;-><init>(Ljava/lang/String;ILl25/dk;Lb58/dv;)V

    const/4 v4, 0x0

    if-eqz v6, :cond_11

    const/4 v4, 0x1

    :cond_11
    if-eqz v13, :cond_12

    const/16 p3, 0x0

    :cond_12
    :try_start_3
    iput-object v7, v0, Ll25/f2;->CF:Ljava/lang/String;

    iput-object v7, v0, Ll25/f2;->CG:Lp69/b;

    iput-object v7, v0, Ll25/f2;->CH:Lp69/b;

    iput-object v7, v0, Ll25/f2;->CJ:Ljava/lang/String;

    iput-object v7, v0, Ll25/f2;->CK:Lp69/b;

    iput-object v7, v0, Ll25/f2;->CL:Ljava/util/List;

    iput-object v7, v0, Ll25/f2;->CM:Ljava/util/ArrayList;

    iput-object v7, v0, Ll25/f2;->CN:Lq00/d;

    iput-object v10, v0, Ll25/f2;->CP:Ll25/dk;

    iput-object v8, v0, Ll25/f2;->JX:Ll25/dj;

    iput-boolean v13, v0, Ll25/f2;->K0:Z

    iput-wide v11, v0, Ll25/f2;->K2:J

    iput v6, v0, Ll25/f2;->K3:I

    iput v9, v0, Ll25/f2;->K4:I

    const/4 v1, 0x3

    iput-byte v1, v0, Ll25/f2;->K7:B

    new-instance v1, Le37/c4;

    const/4 v5, 0x5

    invoke-direct {v1, p0, v0, v5}, Le37/c4;-><init>(Ljava/lang/Object;Lp58/f;B)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    move-object p1, v8

    move-object/from16 p5, p3

    move-object/from16 p3, v2

    move-object/from16 p6, p4

    move/from16 p4, v4

    move-object/from16 p8, v1

    :try_start_4
    invoke-virtual/range {p0 .. p8}, Lcom/anthropic/voice/internal/readaloud/h;->B9(Ll25/dj;Ljava/util/List;Ljava/util/List;ZLp69/b;Lp69/b;Lp69/b;Le37/c4;)Ljava/lang/Object;

    move-result-object v4
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    if-eq v4, v3, :cond_17

    :goto_6
    :try_start_5
    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    sget-object v5, Lp90/cr;->CG:Lp90/cr;

    new-instance v4, Lj49/h6;

    invoke-direct {v4, p0, v9, v8}, Lj49/h6;-><init>(Lcom/anthropic/voice/internal/readaloud/h;ILl25/dj;)V

    iput-object v7, v0, Ll25/f2;->CF:Ljava/lang/String;

    iput-object v7, v0, Ll25/f2;->CG:Lp69/b;

    iput-object v7, v0, Ll25/f2;->CH:Lp69/b;

    iput-object v7, v0, Ll25/f2;->CJ:Ljava/lang/String;

    iput-object v7, v0, Ll25/f2;->CK:Lp69/b;

    iput-object v7, v0, Ll25/f2;->CL:Ljava/util/List;

    iput-object v7, v0, Ll25/f2;->CM:Ljava/util/ArrayList;

    iput-object v7, v0, Ll25/f2;->CN:Lq00/d;

    iput-object v10, v0, Ll25/f2;->CP:Ll25/dk;

    iput-object v8, v0, Ll25/f2;->JX:Ll25/dj;

    iput-boolean v13, v0, Ll25/f2;->K0:Z

    iput-wide v11, v0, Ll25/f2;->K2:J

    iput v6, v0, Ll25/f2;->K3:I

    iput v9, v0, Ll25/f2;->K4:I

    move v1, p1

    iput-boolean v1, v0, Ll25/f2;->K1:Z

    const/4 v1, 0x4

    iput-byte v1, v0, Ll25/f2;->K7:B

    invoke-static {v5, v4, v0}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v3, :cond_17

    :goto_7
    iget v0, p0, Lcom/anthropic/voice/internal/readaloud/h;->B8:I

    if-ne v0, v9, :cond_13

    invoke-virtual {p0}, Lcom/anthropic/voice/internal/readaloud/h;->B()V

    invoke-virtual {p0}, Lcom/anthropic/voice/internal/readaloud/h;->BC()V

    :cond_13
    iget-object v0, v8, Ll25/dj;->F:Lb58/dv;

    iget v1, v8, Ll25/dj;->G:I

    iget-object v2, v8, Ll25/dj;->H:Ljava/lang/Throwable;

    iget-object v3, v8, Ll25/dj;->J:Ll35/bb;

    iget-wide v4, v8, Ll25/dj;->K:J

    iget-object v6, v8, Ll25/dj;->L:Ljava/lang/Integer;

    invoke-virtual/range {v0 .. v6}, Lb58/dv;->N(ILjava/lang/Throwable;Ll35/bb;JLjava/lang/Integer;)V

    if-nez p1, :cond_15

    :cond_14
    return-object v7

    :cond_15
    new-instance v3, Ll25/bj;

    iget v0, v8, Ll25/dj;->G:I

    if-eqz v0, :cond_16

    iget-object v1, v8, Ll25/dj;->H:Ljava/lang/Throwable;

    invoke-static {v0, v1, v10}, Lcom/anthropic/voice/internal/readaloud/h;->BJ(ILjava/lang/Throwable;Ll25/dk;)I

    move-result v0

    iget-boolean v1, v8, Ll25/dj;->M:Z

    iget-object v2, v10, Ll25/dk;->KP:Ll35/c1;

    invoke-direct {v3, v0, v1, v2}, Ll25/bj;-><init>(IZLl35/c1;)V

    return-object v3

    :cond_16
    const-string v0, "Required value was null."

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    return-object v7

    :catchall_1
    move-exception v10

    goto :goto_8

    :catchall_2
    move-exception v10

    goto :goto_8

    :catchall_3
    move-exception v10

    :goto_8
    sget-object v5, Lp90/cr;->CG:Lp90/cr;

    new-instance v4, Lj49/h6;

    invoke-direct {v4, p0, v9, v8}, Lj49/h6;-><init>(Lcom/anthropic/voice/internal/readaloud/h;ILl25/dj;)V

    iput-object v7, v0, Ll25/f2;->CF:Ljava/lang/String;

    iput-object v7, v0, Ll25/f2;->CG:Lp69/b;

    iput-object v7, v0, Ll25/f2;->CH:Lp69/b;

    iput-object v7, v0, Ll25/f2;->CJ:Ljava/lang/String;

    iput-object v7, v0, Ll25/f2;->CK:Lp69/b;

    iput-object v7, v0, Ll25/f2;->CL:Ljava/util/List;

    iput-object v7, v0, Ll25/f2;->CM:Ljava/util/ArrayList;

    iput-object v7, v0, Ll25/f2;->CN:Lq00/d;

    iput-object v7, v0, Ll25/f2;->CP:Ll25/dk;

    iput-object v8, v0, Ll25/f2;->JX:Ll25/dj;

    iput-object v10, v0, Ll25/f2;->JZ:Ljava/lang/Throwable;

    iput-boolean v13, v0, Ll25/f2;->K0:Z

    iput-wide v11, v0, Ll25/f2;->K2:J

    iput v6, v0, Ll25/f2;->K3:I

    iput v9, v0, Ll25/f2;->K4:I

    const/4 v1, 0x5

    iput-byte v1, v0, Ll25/f2;->K7:B

    invoke-static {v5, v4, v0}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_18

    :cond_17
    return-object v3

    :cond_18
    :goto_9
    iget v0, p0, Lcom/anthropic/voice/internal/readaloud/h;->B8:I

    if-ne v0, v9, :cond_19

    invoke-virtual {p0}, Lcom/anthropic/voice/internal/readaloud/h;->B()V

    invoke-virtual {p0}, Lcom/anthropic/voice/internal/readaloud/h;->BC()V

    :cond_19
    iget-object v0, v8, Ll25/dj;->F:Lb58/dv;

    iget v1, v8, Ll25/dj;->G:I

    iget-object v2, v8, Ll25/dj;->H:Ljava/lang/Throwable;

    iget-object v3, v8, Ll25/dj;->J:Ll35/bb;

    iget-wide v4, v8, Ll25/dj;->K:J

    iget-object v6, v8, Ll25/dj;->L:Ljava/lang/Integer;

    invoke-virtual/range {v0 .. v6}, Lb58/dv;->N(ILjava/lang/Throwable;Ll35/bb;JLjava/lang/Integer;)V

    throw v10

    :catchall_4
    move-exception v0

    invoke-interface {v10, v7}, Lq00/b;->S(Ljava/lang/Object;)V

    throw v0
.end method

.method public final BC()V
    .locals 5

    const-string v4, "none"

    :try_start_0
    iget-object p0, p0, Lcom/anthropic/voice/internal/readaloud/h;->K:Ll19/b15;

    const/4 v0, 0x0

    iput-object v0, p0, Ll19/b15;->D:Ljava/lang/Object;

    iget-object v3, p0, Ll19/b15;->B:Ljava/lang/Object;

    check-cast v3, Lb01/c;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v3, :cond_1

    :try_start_1
    sget-object v0, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->CM:Ld94/c5;

    iget-object v1, v3, Lb01/c;->CF:Ljava/lang/Object;

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0, v1, v3}, Ld94/c5;->C(Landroid/content/Context;Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-static {}, Ld94/c5;->B()Ld94/d;

    move-result-object v0

    if-nez v0, :cond_1

    sget-object v0, Ld94/b7;->B:Ljava/lang/String;

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    sget-object v0, Ld94/b7;->B:Ljava/lang/String;

    invoke-static {v0, v4}, Lg59/b1;->S(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :catchall_0
    move-exception v3

    sget-object v0, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->CM:Ld94/c5;

    invoke-static {}, Ld94/c5;->B()Ld94/d;

    move-result-object v0

    if-nez v0, :cond_0

    sget-object v0, Ld94/b7;->B:Ljava/lang/String;

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    sget-object v0, Ld94/b7;->B:Ljava/lang/String;

    invoke-static {v0, v4}, Lg59/b1;->S(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    throw v3
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    :cond_1
    return-void

    :catch_0
    move-exception v0

    const-string v1, "category"

    const-string v2, "tts"

    invoke-static {v1, v2}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "Failed to stop TTS foreground service"

    const/4 v3, 0x2

    invoke-static {v3, v2, v0, v1}, Lk07/fk;->B4(ILjava/lang/String;Ljava/lang/Throwable;Ljava/util/Map;)V

    return-void
.end method

.method public final BD(ZLl19/h0;)Ljava/lang/Object;
    .locals 13

    .line 1
    iget-object v0, p2, Ll19/h0;->CG:Ljava/lang/Object;

    .line 2
    .line 3
    sget-object v11, Lp59/b;->CF:Lp59/b;

    .line 4
    .line 5
    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    iget-byte v0, p2, Ll19/h0;->CJ:B

    .line 9
    .line 10
    const/4 v12, 0x1

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    if-eq v0, v12, :cond_1c

    .line 14
    .line 15
    const/4 v1, 0x2

    .line 16
    if-eq v0, v1, :cond_1c

    .line 17
    .line 18
    iget-object v3, p2, Ll19/h0;->CK:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v3, Ljava/lang/Throwable;

    .line 21
    .line 22
    goto/16 :goto_e

    .line 23
    .line 24
    :cond_0
    iget-object v8, p0, Lcom/anthropic/voice/internal/readaloud/h;->BC:Ll25/dk;

    .line 25
    .line 26
    if-eqz v8, :cond_18

    .line 27
    .line 28
    iget-object v3, v8, Ll25/dk;->K2:Ll25/b8;

    .line 29
    .line 30
    instance-of v0, v3, Ll25/d9;

    .line 31
    .line 32
    if-eqz v0, :cond_1

    .line 33
    .line 34
    check-cast v3, Ll25/d9;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v3, 0x0

    .line 38
    :goto_0
    if-eqz v3, :cond_8

    .line 39
    .line 40
    iget-object v0, v8, Ll25/dk;->KP:Ll35/c1;

    .line 41
    .line 42
    const/4 v5, 0x0

    .line 43
    if-nez v0, :cond_2

    .line 44
    .line 45
    const/4 v5, 0x1

    .line 46
    :cond_2
    iget-object v0, v3, Ll25/d9;->BC:Lp51/k;

    .line 47
    .line 48
    if-nez v0, :cond_5

    .line 49
    .line 50
    iget-object v4, v3, Ll25/d9;->P:Ll35/bw;

    .line 51
    .line 52
    const/4 v0, 0x0

    .line 53
    if-eqz v4, :cond_4

    .line 54
    .line 55
    iget-boolean v0, v3, Ll25/d9;->Q:Z

    .line 56
    .line 57
    if-nez v0, :cond_3

    .line 58
    .line 59
    const/4 v0, 0x2

    .line 60
    if-eqz v5, :cond_4

    .line 61
    .line 62
    :cond_3
    const/4 v0, 0x1

    .line 63
    :cond_4
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    new-instance v1, Lp51/k;

    .line 68
    .line 69
    invoke-direct {v1, v0, v4}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 70
    .line 71
    .line 72
    iput-object v1, v3, Ll25/d9;->BC:Lp51/k;

    .line 73
    .line 74
    :cond_5
    iget-object v4, v3, Ll25/d9;->P:Ll35/bw;

    .line 75
    .line 76
    iget-boolean v0, v3, Ll25/d9;->Q:Z

    .line 77
    .line 78
    if-nez v0, :cond_6

    .line 79
    .line 80
    const/4 v4, 0x0

    .line 81
    :cond_6
    if-eqz v4, :cond_8

    .line 82
    .line 83
    iget-object v0, v8, Ll25/dk;->L1:Lc42/w;

    .line 84
    .line 85
    iget-object v0, v0, Lc42/w;->CF:Ljava/lang/Object;

    .line 86
    .line 87
    check-cast v0, Ll25/dd;

    .line 88
    .line 89
    if-eqz v0, :cond_7

    .line 90
    .line 91
    const/4 v4, 0x0

    .line 92
    :cond_7
    if-eqz v4, :cond_8

    .line 93
    .line 94
    iget-object v0, v8, Ll25/dk;->L1:Lc42/w;

    .line 95
    .line 96
    invoke-static {v4}, Lj78/bj;->CJ(Ll35/bw;)Lcom/anthropic/voice/internal/readaloud/ReadAloudPieceFailure;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    new-instance v2, Ll25/dc;

    .line 101
    .line 102
    invoke-direct {v2, v1}, Ll25/dc;-><init>(Ljava/lang/Exception;)V

    .line 103
    .line 104
    .line 105
    iput-object v2, v0, Lc42/w;->CF:Ljava/lang/Object;

    .line 106
    .line 107
    :cond_8
    iget-object v7, v8, Ll25/dk;->K1:Ll25/cw;

    .line 108
    .line 109
    if-eqz v7, :cond_18

    .line 110
    .line 111
    iget v0, v7, Ll25/cw;->CK:I

    .line 112
    .line 113
    if-gtz v0, :cond_9

    .line 114
    .line 115
    const/4 v7, 0x0

    .line 116
    :cond_9
    if-eqz v7, :cond_18

    .line 117
    .line 118
    iget-object v0, v8, Ll25/dk;->K4:Ll25/b1;

    .line 119
    .line 120
    if-eqz v0, :cond_a

    .line 121
    .line 122
    invoke-virtual {v0}, Ll25/b1;->B()J

    .line 123
    .line 124
    .line 125
    move-result-wide v4

    .line 126
    goto :goto_1

    .line 127
    :cond_a
    sget-object v0, Lp80/j;->CG:Lp80/h;

    .line 128
    .line 129
    const-wide/16 v4, 0x0

    .line 130
    .line 131
    :goto_1
    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/h;->BT:Lp93/d1;

    .line 132
    .line 133
    invoke-virtual {v0}, Lp93/d1;->getValue()Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    check-cast v0, Ll25/c8;

    .line 138
    .line 139
    iget v6, v0, Ll25/c8;->C:I

    .line 140
    .line 141
    iget-object v3, v8, Ll25/dk;->KK:Ll26/l;

    .line 142
    .line 143
    monitor-enter v7

    .line 144
    :try_start_0
    iget-object v0, v7, Ll25/cw;->KN:Lf92/g1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 145
    .line 146
    if-eqz v0, :cond_b

    .line 147
    .line 148
    :goto_2
    monitor-exit v7

    .line 149
    goto :goto_6

    .line 150
    :cond_b
    :try_start_1
    iget-object v0, v7, Ll25/cw;->KM:Ljava/lang/Boolean;

    .line 151
    .line 152
    if-eqz v0, :cond_c

    .line 153
    .line 154
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 155
    .line 156
    .line 157
    move-result v0

    .line 158
    goto :goto_3

    .line 159
    :cond_c
    iget-boolean v0, v7, Ll25/cw;->KL:Z

    .line 160
    .line 161
    :goto_3
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 162
    .line 163
    .line 164
    move-result-object v0

    .line 165
    iput-object v0, v7, Ll25/cw;->KM:Ljava/lang/Boolean;

    .line 166
    .line 167
    invoke-virtual {v7}, Ll25/cw;->H2()Ll25/cl;

    .line 168
    .line 169
    .line 170
    move-result-object v10

    .line 171
    iget-object v2, v7, Ll25/cw;->KG:Ll35/bw;

    .line 172
    .line 173
    iget-object v9, v7, Ll25/cw;->K9:Ll25/cl;

    .line 174
    .line 175
    if-eqz v9, :cond_d

    .line 176
    .line 177
    iget-object v0, v7, Ll25/cw;->KC:Ljava/lang/Integer;

    .line 178
    .line 179
    if-eqz v0, :cond_d

    .line 180
    .line 181
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 182
    .line 183
    .line 184
    move-result v0

    .line 185
    const/4 v1, 0x1

    .line 186
    if-ne v0, v6, :cond_d

    .line 187
    .line 188
    goto :goto_4

    .line 189
    :catchall_0
    move-exception v0

    .line 190
    goto/16 :goto_7

    .line 191
    .line 192
    :cond_d
    const/4 v1, 0x0

    .line 193
    :goto_4
    if-eqz v9, :cond_10

    .line 194
    .line 195
    iget-boolean v0, v7, Ll25/cw;->KD:Z

    .line 196
    .line 197
    if-nez v0, :cond_e

    .line 198
    .line 199
    if-nez v1, :cond_10

    .line 200
    .line 201
    :cond_e
    new-instance v0, Lf92/g1;

    .line 202
    .line 203
    iget-boolean v2, v7, Ll25/cw;->KD:Z

    .line 204
    .line 205
    const/4 v1, 0x2

    .line 206
    if-eqz v2, :cond_f

    .line 207
    .line 208
    const/4 v1, 0x1

    .line 209
    :cond_f
    iget-object v2, v9, Ll25/cl;->B:Ll35/bw;

    .line 210
    .line 211
    iget-object v3, v9, Ll25/cl;->C:Ll26/l;

    .line 212
    .line 213
    const/4 v6, 0x1

    .line 214
    invoke-direct/range {v0 .. v6}, Lf92/g1;-><init>(ILl35/bw;Ll26/l;JZ)V

    .line 215
    .line 216
    .line 217
    goto :goto_5

    .line 218
    :cond_10
    const/4 v6, 0x0

    .line 219
    if-eqz v2, :cond_12

    .line 220
    .line 221
    new-instance v0, Lf92/g1;

    .line 222
    .line 223
    if-eqz v10, :cond_11

    .line 224
    .line 225
    iget-object v3, v10, Ll25/cl;->C:Ll26/l;

    .line 226
    .line 227
    :cond_11
    const/4 v1, 0x1

    .line 228
    invoke-direct/range {v0 .. v6}, Lf92/g1;-><init>(ILl35/bw;Ll26/l;JZ)V

    .line 229
    .line 230
    .line 231
    goto :goto_5

    .line 232
    :cond_12
    const/4 v1, 0x2

    .line 233
    if-eqz v9, :cond_13

    .line 234
    .line 235
    new-instance v0, Lf92/g1;

    .line 236
    .line 237
    iget-object v2, v9, Ll25/cl;->B:Ll35/bw;

    .line 238
    .line 239
    iget-object v3, v9, Ll25/cl;->C:Ll26/l;

    .line 240
    .line 241
    invoke-direct/range {v0 .. v6}, Lf92/g1;-><init>(ILl35/bw;Ll26/l;JZ)V

    .line 242
    .line 243
    .line 244
    goto :goto_5

    .line 245
    :cond_13
    if-eqz v10, :cond_14

    .line 246
    .line 247
    new-instance v0, Lf92/g1;

    .line 248
    .line 249
    iget-object v2, v10, Ll25/cl;->B:Ll35/bw;

    .line 250
    .line 251
    iget-object v3, v10, Ll25/cl;->C:Ll26/l;

    .line 252
    .line 253
    invoke-direct/range {v0 .. v6}, Lf92/g1;-><init>(ILl35/bw;Ll26/l;JZ)V

    .line 254
    .line 255
    .line 256
    goto :goto_5

    .line 257
    :cond_14
    new-instance v0, Lf92/g1;

    .line 258
    .line 259
    const/4 v1, 0x0

    .line 260
    const/4 v2, 0x0

    .line 261
    const/4 v3, 0x0

    .line 262
    invoke-direct/range {v0 .. v6}, Lf92/g1;-><init>(ILl35/bw;Ll26/l;JZ)V

    .line 263
    .line 264
    .line 265
    :goto_5
    iput-object v0, v7, Ll25/cw;->KN:Lf92/g1;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 266
    .line 267
    goto :goto_2

    .line 268
    :goto_6
    iget-object v4, v7, Ll25/cw;->KN:Lf92/g1;

    .line 269
    .line 270
    const/4 v3, 0x0

    .line 271
    if-eqz v4, :cond_15

    .line 272
    .line 273
    iget-object v3, v4, Lf92/g1;->F:Ljava/lang/Object;

    .line 274
    .line 275
    check-cast v3, Ll35/bw;

    .line 276
    .line 277
    :cond_15
    if-eqz v3, :cond_18

    .line 278
    .line 279
    iget-object v0, v8, Ll25/dk;->L1:Lc42/w;

    .line 280
    .line 281
    iget-object v0, v0, Lc42/w;->CF:Ljava/lang/Object;

    .line 282
    .line 283
    check-cast v0, Ll25/dd;

    .line 284
    .line 285
    if-nez v0, :cond_18

    .line 286
    .line 287
    iget-boolean v0, v4, Lf92/g1;->D:Z

    .line 288
    .line 289
    if-eqz v0, :cond_17

    .line 290
    .line 291
    iget-object v4, v8, Ll25/dk;->L1:Lc42/w;

    .line 292
    .line 293
    iget-object v0, v7, Ll25/cw;->KB:Ljava/lang/Exception;

    .line 294
    .line 295
    if-nez v0, :cond_16

    .line 296
    .line 297
    new-instance v0, Lcom/anthropic/voice/internal/readaloud/ReadAloudPieceUnavailable;

    .line 298
    .line 299
    invoke-direct {v0, v3}, Lcom/anthropic/voice/internal/readaloud/ReadAloudPieceUnavailable;-><init>(Ll35/bw;)V

    .line 300
    .line 301
    .line 302
    :cond_16
    new-instance v1, Ll25/dc;

    .line 303
    .line 304
    invoke-direct {v1, v0}, Ll25/dc;-><init>(Ljava/lang/Exception;)V

    .line 305
    .line 306
    .line 307
    iput-object v1, v4, Lc42/w;->CF:Ljava/lang/Object;

    .line 308
    .line 309
    goto :goto_8

    .line 310
    :cond_17
    iget v0, v4, Lf92/g1;->B:I

    .line 311
    .line 312
    if-ne v0, v12, :cond_18

    .line 313
    .line 314
    iget-object v0, v8, Ll25/dk;->L1:Lc42/w;

    .line 315
    .line 316
    invoke-static {v3}, Lj78/bj;->CJ(Ll35/bw;)Lcom/anthropic/voice/internal/readaloud/ReadAloudPieceFailure;

    .line 317
    .line 318
    .line 319
    move-result-object v1

    .line 320
    new-instance v2, Ll25/dc;

    .line 321
    .line 322
    invoke-direct {v2, v1}, Ll25/dc;-><init>(Ljava/lang/Exception;)V

    .line 323
    .line 324
    .line 325
    iput-object v2, v0, Lc42/w;->CF:Ljava/lang/Object;

    .line 326
    .line 327
    goto :goto_8

    .line 328
    :goto_7
    monitor-exit v7

    .line 329
    throw v0

    .line 330
    :cond_18
    :goto_8
    iget-object v3, p0, Lcom/anthropic/voice/internal/readaloud/h;->BC:Ll25/dk;

    .line 331
    .line 332
    const/4 v5, 0x0

    .line 333
    if-eqz v3, :cond_19

    .line 334
    .line 335
    monitor-enter v3

    .line 336
    :try_start_2
    iget-object v0, v3, Ll25/dk;->KJ:Lp90/c8;

    .line 337
    .line 338
    invoke-virtual {v0}, Lp90/c8;->CP()Z

    .line 339
    .line 340
    .line 341
    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/h;->BW:Lp93/d1;

    .line 342
    .line 343
    invoke-virtual {v0, v5}, Lp93/d1;->Q(Ljava/lang/Object;)V

    .line 344
    .line 345
    .line 346
    iget-object v4, p0, Lcom/anthropic/voice/internal/readaloud/h;->BZ:Le38/hl;

    .line 347
    .line 348
    sget-object v0, Lcom/anthropic/voice/internal/readaloud/h;->C5:[Lp77/h;

    .line 349
    .line 350
    aget-object v0, v0, v12

    .line 351
    .line 352
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    invoke-virtual {v4, v0}, Le38/hl;->H(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 357
    .line 358
    .line 359
    monitor-exit v3

    .line 360
    goto :goto_9

    .line 361
    :catchall_1
    move-exception v0

    .line 362
    monitor-exit v3

    .line 363
    throw v0

    .line 364
    :cond_19
    :goto_9
    invoke-virtual {p0, v5}, Lcom/anthropic/voice/internal/readaloud/h;->B7(Z)V

    .line 365
    .line 366
    .line 367
    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/h;->BD:Lp93/d1;

    .line 368
    .line 369
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 370
    .line 371
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 372
    .line 373
    .line 374
    invoke-virtual {v0, v5, v1}, Lp93/d1;->R(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 375
    .line 376
    .line 377
    invoke-virtual {p0, v5}, Lcom/anthropic/voice/internal/readaloud/h;->B6(Z)V

    .line 378
    .line 379
    .line 380
    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/h;->C2:Le38/hl;

    .line 381
    .line 382
    sget-object v1, Lcom/anthropic/voice/internal/readaloud/h;->C5:[Lp77/h;

    .line 383
    .line 384
    const/4 v2, 0x2

    .line 385
    aget-object v1, v1, v2

    .line 386
    .line 387
    invoke-virtual {v0, v5}, Le38/hl;->H(Ljava/lang/Object;)V

    .line 388
    .line 389
    .line 390
    if-nez p1, :cond_1a

    .line 391
    .line 392
    invoke-virtual {p0}, Lcom/anthropic/voice/internal/readaloud/h;->B()V

    .line 393
    .line 394
    .line 395
    :cond_1a
    invoke-virtual {p0}, Lcom/anthropic/voice/internal/readaloud/h;->BK()V

    .line 396
    .line 397
    .line 398
    const/16 v4, 0xa

    .line 399
    .line 400
    :try_start_3
    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/h;->B3:Ll26/l;

    .line 401
    .line 402
    if-eqz v0, :cond_1b

    .line 403
    .line 404
    invoke-interface {v0}, Ll26/l;->K()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 405
    .line 406
    .line 407
    goto :goto_a

    .line 408
    :catchall_2
    move-exception v3

    .line 409
    goto :goto_c

    .line 410
    :catch_0
    move-exception v0

    .line 411
    goto :goto_b

    .line 412
    :cond_1b
    :goto_a
    iput-object v5, p0, Lcom/anthropic/voice/internal/readaloud/h;->B3:Ll26/l;

    .line 413
    .line 414
    sget-object v0, Lp90/cr;->CG:Lp90/cr;

    .line 415
    .line 416
    new-instance v1, Ll19/dh;

    .line 417
    .line 418
    invoke-direct {v1, p0, v4}, Ll19/dh;-><init>(Ljava/lang/Object;B)V

    .line 419
    .line 420
    .line 421
    iput-byte v12, p2, Ll19/h0;->CJ:B

    .line 422
    .line 423
    invoke-static {v0, v1, p2}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    .line 424
    .line 425
    .line 426
    move-result-object p2

    .line 427
    if-ne p2, v11, :cond_1c

    .line 428
    .line 429
    goto :goto_d

    .line 430
    :goto_b
    :try_start_4
    iget-object v1, p0, Lcom/anthropic/voice/internal/readaloud/h;->H:Lk07/fk;

    .line 431
    .line 432
    const/16 v3, 0xe

    .line 433
    .line 434
    invoke-static {v1, v0, v5, v5, v3}, Lk07/fk;->B5(Lk07/fk;Ljava/lang/Throwable;ILjava/util/Map;I)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 435
    .line 436
    .line 437
    iput-object v5, p0, Lcom/anthropic/voice/internal/readaloud/h;->B3:Ll26/l;

    .line 438
    .line 439
    sget-object v0, Lp90/cr;->CG:Lp90/cr;

    .line 440
    .line 441
    new-instance v1, Ll19/dh;

    .line 442
    .line 443
    invoke-direct {v1, p0, v4}, Ll19/dh;-><init>(Ljava/lang/Object;B)V

    .line 444
    .line 445
    .line 446
    iput-byte v2, p2, Ll19/h0;->CJ:B

    .line 447
    .line 448
    invoke-static {v0, v1, p2}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    .line 449
    .line 450
    .line 451
    move-result-object p2

    .line 452
    if-eq p2, v11, :cond_1d

    .line 453
    .line 454
    :cond_1c
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    .line 455
    .line 456
    return-object v0

    .line 457
    :goto_c
    iput-object v5, p0, Lcom/anthropic/voice/internal/readaloud/h;->B3:Ll26/l;

    .line 458
    .line 459
    sget-object v0, Lp90/cr;->CG:Lp90/cr;

    .line 460
    .line 461
    new-instance v1, Ll19/dh;

    .line 462
    .line 463
    invoke-direct {v1, p0, v4}, Ll19/dh;-><init>(Ljava/lang/Object;B)V

    .line 464
    .line 465
    .line 466
    iput-object v3, p2, Ll19/h0;->CK:Ljava/lang/Object;

    .line 467
    .line 468
    const/4 v2, 0x3

    .line 469
    iput-byte v2, p2, Ll19/h0;->CJ:B

    .line 470
    .line 471
    invoke-static {v0, v1, p2}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    .line 472
    .line 473
    .line 474
    move-result-object v0

    .line 475
    if-ne v0, v11, :cond_1e

    .line 476
    .line 477
    :cond_1d
    :goto_d
    return-object v11

    .line 478
    :cond_1e
    :goto_e
    throw v3
.end method

.method public final BH(Ll25/dk;Ll35/cc;)V
    .locals 8

    new-instance v0, Ll25/d0;

    iget-object v1, p1, Ll25/dk;->CJ:Ljava/lang/String;

    iget-object p1, p1, Ll25/dk;->CK:Ll33/b;

    iget-object v2, p1, Ll33/b;->CF:Ljava/lang/String;

    move-object v3, p2

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/16 v7, 0x7f8

    invoke-direct/range {v0 .. v7}, Ll25/d0;-><init>(Ljava/lang/String;Ljava/lang/String;Ll35/cc;Lcom/anthropic/voice/VoiceError;Ljava/lang/Throwable;Ljava/lang/Long;I)V

    iget-object p0, p0, Lcom/anthropic/voice/internal/readaloud/h;->W:Li06/j;

    invoke-virtual {p0, v0}, Li06/j;->V(Ll25/d0;)V

    return-void
.end method

.method public final BK()V
    .locals 6

    iget-boolean v0, p0, Lcom/anthropic/voice/internal/readaloud/h;->BJ:Z

    if-eqz v0, :cond_1

    const/4 v5, 0x0

    :try_start_0
    iget-object v3, p0, Lcom/anthropic/voice/internal/readaloud/h;->J:Ll18/b;

    iget-boolean v0, v3, Ll18/b;->G:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    if-eqz v0, :cond_0

    :try_start_1
    iget-object v0, v3, Ll18/b;->B:Landroid/content/Context;

    iget-object v1, v3, Ll18/b;->F:Lb08/b8;

    invoke-virtual {v0, v1}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    :catch_0
    :try_start_2
    iput-object v5, v3, Ll18/b;->F:Lb08/b8;

    iput-boolean v5, v3, Ll18/b;->G:Z
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_0

    :catch_1
    move-exception v4

    new-instance v3, Lp51/k;

    const-string v0, "category"

    const-string v1, "tts"

    invoke-direct {v3, v0, v1}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, Lp51/k;

    const-string v1, "during"

    const-string v2, "unwatch_becoming_noisy"

    invoke-direct {v0, v1, v2}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v3, v0}, [Lp51/k;

    move-result-object v0

    invoke-static {v0}, Lp52/bk;->BC([Lp51/k;)Ljava/util/Map;

    move-result-object v0

    iget-object v1, p0, Lcom/anthropic/voice/internal/readaloud/h;->H:Lk07/fk;

    const/4 v2, 0x2

    invoke-static {v1, v4, v2, v0, v2}, Lk07/fk;->B5(Lk07/fk;Ljava/lang/Throwable;ILjava/util/Map;I)V

    :cond_0
    :goto_0
    iput-boolean v5, p0, Lcom/anthropic/voice/internal/readaloud/h;->BJ:Z

    :cond_1
    return-void
.end method

.method public final BL(Ljava/lang/Object;)Le38/hl;
    .locals 9

    new-instance v8, Le38/hl;

    new-instance v0, Ll19/vw;

    const-string v4, ""

    const-string v5, "8db461908985"

    move-object v2, p0

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x6

    invoke-direct/range {v0 .. v7}, Ll19/vw;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    invoke-direct {v8, p1, v0}, Le38/hl;-><init>(Ljava/lang/Object;Lp69/b;)V

    return-object v8
.end method

.method public final C(Lp90/c7;Ll25/dk;Lp69/b;Ll25/dl;)Ljava/lang/Object;
    .locals 15

    move-object/from16 v3, p2

    move-object/from16 v4, p1

    move-object/from16 v11, p3

    sget-object p1, Lp51/b2;->B:Lp51/b2;

    move-object/from16 v2, p4

    iget-object v12, v2, Ll25/dl;->CN:Ljava/lang/Object;

    sget-object v14, Lp59/b;->CF:Lp59/b;

    invoke-static {v12}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, v2, Ll25/dl;->JX:B

    const/4 v5, 0x1

    if-eqz v0, :cond_5

    if-eq v0, v5, :cond_4

    const/4 v1, 0x2

    if-eq v0, v1, :cond_3

    const/4 v1, 0x3

    if-eq v0, v1, :cond_2

    const/4 v1, 0x4

    if-eq v0, v1, :cond_1

    const/4 v1, 0x5

    if-eq v0, v1, :cond_0

    return-object p1

    :cond_0
    iget-object v4, v2, Ll25/dl;->CF:Lp90/c7;

    goto/16 :goto_7

    :cond_1
    iget-wide v7, v2, Ll25/dl;->CM:J

    iget-wide v9, v2, Ll25/dl;->CL:J

    iget-wide v5, v2, Ll25/dl;->CK:J

    iget-object v13, v2, Ll25/dl;->CJ:Ljava/lang/Integer;

    iget-object v11, v2, Ll25/dl;->CH:Lp69/b;

    iget-object v3, v2, Ll25/dl;->CG:Ll25/dk;

    iget-object v4, v2, Ll25/dl;->CF:Lp90/c7;

    goto/16 :goto_4

    :cond_2
    iget-wide v7, v2, Ll25/dl;->CM:J

    iget-wide v9, v2, Ll25/dl;->CL:J

    iget-wide v5, v2, Ll25/dl;->CK:J

    iget-object v13, v2, Ll25/dl;->CJ:Ljava/lang/Integer;

    iget-object v11, v2, Ll25/dl;->CH:Lp69/b;

    iget-object v3, v2, Ll25/dl;->CG:Ll25/dk;

    iget-object v4, v2, Ll25/dl;->CF:Lp90/c7;

    goto/16 :goto_3

    :cond_3
    iget-wide v7, v2, Ll25/dl;->CM:J

    iget-wide v9, v2, Ll25/dl;->CL:J

    iget-wide v5, v2, Ll25/dl;->CK:J

    iget-object v13, v2, Ll25/dl;->CJ:Ljava/lang/Integer;

    iget-object v11, v2, Ll25/dl;->CH:Lp69/b;

    iget-object v3, v2, Ll25/dl;->CG:Ll25/dk;

    iget-object v4, v2, Ll25/dl;->CF:Lp90/c7;

    goto :goto_1

    :cond_4
    iget-wide v7, v2, Ll25/dl;->CM:J

    iget-wide v9, v2, Ll25/dl;->CL:J

    iget-wide v5, v2, Ll25/dl;->CK:J

    iget-object v11, v2, Ll25/dl;->CH:Lp69/b;

    iget-object v3, v2, Ll25/dl;->CG:Ll25/dk;

    iget-object v4, v2, Ll25/dl;->CF:Lp90/c7;

    goto :goto_0

    :cond_5
    sget-object v0, Lp80/j;->CG:Lp80/h;

    iput-object v4, v2, Ll25/dl;->CF:Lp90/c7;

    iput-object v3, v2, Ll25/dl;->CG:Ll25/dk;

    iput-object v11, v2, Ll25/dl;->CH:Lp69/b;

    const-wide/16 v0, 0x0

    iput-wide v0, v2, Ll25/dl;->CK:J

    iput-wide v0, v2, Ll25/dl;->CL:J

    iput-wide v0, v2, Ll25/dl;->CM:J

    iput-byte v5, v2, Ll25/dl;->JX:B

    new-instance v0, Ll25/dt;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v2, v1}, Ll25/dt;-><init>(Lcom/anthropic/voice/internal/readaloud/h;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/voice/internal/readaloud/h;->S(Ll25/dt;)Ljava/lang/Object;

    move-result-object v12

    const-wide/16 v5, 0x0

    move-wide v7, v5

    move-wide v9, v5

    if-eq v12, v14, :cond_f

    :goto_0
    move-object v13, v12

    check-cast v13, Ljava/lang/Integer;

    :cond_6
    sget-wide p2, Lcom/anthropic/voice/internal/readaloud/h;->C6:J

    new-instance v12, Ld58/z;

    const/16 v0, 0x11

    invoke-direct {v12, v4, v0}, Ld58/z;-><init>(Lp90/c7;B)V

    iput-object v4, v2, Ll25/dl;->CF:Lp90/c7;

    iput-object v3, v2, Ll25/dl;->CG:Ll25/dk;

    iput-object v11, v2, Ll25/dl;->CH:Lp69/b;

    iput-object v13, v2, Ll25/dl;->CJ:Ljava/lang/Integer;

    iput-wide v5, v2, Ll25/dl;->CK:J

    iput-wide v9, v2, Ll25/dl;->CL:J

    iput-wide v7, v2, Ll25/dl;->CM:J

    const/4 v0, 0x2

    iput-byte v0, v2, Ll25/dl;->JX:B

    move-wide/from16 v0, p2

    invoke-static {v0, v1, v12, v2}, Lp90/b9;->C2(JLp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v12

    if-eq v12, v14, :cond_f

    :goto_1
    if-nez v12, :cond_d

    invoke-interface {v11}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-virtual {p0}, Lcom/anthropic/voice/internal/readaloud/h;->K()Z

    move-result v0

    if-eqz v0, :cond_7

    sget-wide v0, Lcom/anthropic/voice/internal/readaloud/h;->C6:J

    invoke-static {v5, v6, v0, v1}, Lp80/j;->B2(JJ)J

    move-result-wide v5

    :goto_2
    const-wide/16 v7, 0x0

    goto :goto_6

    :cond_7
    invoke-virtual {p0}, Lcom/anthropic/voice/internal/readaloud/h;->K()Z

    move-result v0

    if-eqz v0, :cond_8

    sget-wide v0, Lcom/anthropic/voice/internal/readaloud/h;->C6:J

    invoke-static {v9, v10, v0, v1}, Lp80/j;->B2(JJ)J

    move-result-wide v9

    goto :goto_2

    :cond_8
    sget-object v0, Lp80/j;->CG:Lp80/h;

    iget-object v0, v3, Ll25/dk;->L1:Lc42/w;

    iget-object v0, v0, Lc42/w;->CF:Ljava/lang/Object;

    check-cast v0, Ll25/dd;

    instance-of v0, v0, Ll25/db;

    const-wide/16 v9, 0x0

    if-eqz v0, :cond_a

    iput-object v4, v2, Ll25/dl;->CF:Lp90/c7;

    iput-object v3, v2, Ll25/dl;->CG:Ll25/dk;

    iput-object v11, v2, Ll25/dl;->CH:Lp69/b;

    iput-object v13, v2, Ll25/dl;->CJ:Ljava/lang/Integer;

    iput-wide v5, v2, Ll25/dl;->CK:J

    iput-wide v9, v2, Ll25/dl;->CL:J

    iput-wide v7, v2, Ll25/dl;->CM:J

    const/4 v0, 0x3

    iput-byte v0, v2, Ll25/dl;->JX:B

    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/h;->C:Ll25/bv;

    iget-object v0, v0, Ll25/bv;->B:Lp90/b4;

    new-instance v1, Ll25/dx;

    const/4 v12, 0x0

    invoke-direct {v1, p0, v3, v12}, Ll25/dx;-><init>(Lcom/anthropic/voice/internal/readaloud/h;Ll25/dk;B)V

    invoke-static {v0, v1, v2}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v14, :cond_9

    move-object/from16 v0, p1

    :cond_9
    if-eq v0, v14, :cond_f

    :cond_a
    :goto_3
    iput-object v4, v2, Ll25/dl;->CF:Lp90/c7;

    iput-object v3, v2, Ll25/dl;->CG:Ll25/dk;

    iput-object v11, v2, Ll25/dl;->CH:Lp69/b;

    iput-object v13, v2, Ll25/dl;->CJ:Ljava/lang/Integer;

    iput-wide v5, v2, Ll25/dl;->CK:J

    iput-wide v9, v2, Ll25/dl;->CL:J

    iput-wide v7, v2, Ll25/dl;->CM:J

    const/4 v0, 0x4

    iput-byte v0, v2, Ll25/dl;->JX:B

    new-instance v0, Ll25/dt;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v2, v1}, Ll25/dt;-><init>(Lcom/anthropic/voice/internal/readaloud/h;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/voice/internal/readaloud/h;->S(Ll25/dt;)Ljava/lang/Object;

    move-result-object v12

    if-eq v12, v14, :cond_f

    :goto_4
    check-cast v12, Ljava/lang/Integer;

    invoke-static {v12, v13}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_b

    sget-object v0, Lp80/j;->CG:Lp80/h;

    const-wide/16 v7, 0x0

    goto :goto_5

    :cond_b
    sget-wide v0, Lcom/anthropic/voice/internal/readaloud/h;->C6:J

    invoke-static {v7, v8, v0, v1}, Lp80/j;->B2(JJ)J

    move-result-wide v7

    :goto_5
    move-object v13, v12

    :goto_6
    iget-wide v0, v3, Ll25/dk;->L2:J

    invoke-static {v5, v6, v0, v1}, Lp80/j;->J(JJ)I

    move-result v0

    if-gez v0, :cond_c

    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/h;->G:Ll25/b2;

    iget-wide v0, v0, Ll25/b2;->M:J

    invoke-static {v7, v8, v0, v1}, Lp80/j;->J(JJ)I

    move-result v0

    if-gez v0, :cond_c

    sget-wide v0, Lcom/anthropic/voice/internal/readaloud/h;->C7:J

    invoke-static {v9, v10, v0, v1}, Lp80/j;->J(JJ)I

    move-result v0

    if-ltz v0, :cond_6

    :cond_c
    iput-object v4, v2, Ll25/dl;->CF:Lp90/c7;

    const/4 v1, 0x0

    iput-object v1, v2, Ll25/dl;->CG:Ll25/dk;

    iput-object v1, v2, Ll25/dl;->CH:Lp69/b;

    iput-object v1, v2, Ll25/dl;->CJ:Ljava/lang/Integer;

    iput-wide v5, v2, Ll25/dl;->CK:J

    iput-wide v9, v2, Ll25/dl;->CL:J

    iput-wide v7, v2, Ll25/dl;->CM:J

    const/4 v0, 0x5

    iput-byte v0, v2, Ll25/dl;->JX:B

    new-instance v0, Ll19/h0;

    const/16 v3, 0xc

    invoke-direct {v0, p0, v2, v3}, Ll19/h0;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v1, v0}, Lcom/anthropic/voice/internal/readaloud/h;->BD(ZLl19/h0;)Ljava/lang/Object;

    move-result-object p0

    if-eq p0, v14, :cond_f

    :goto_7
    const/4 v0, 0x0

    invoke-interface {v4, v0}, Lp90/c7;->J(Ljava/util/concurrent/CancellationException;)V

    return-object p1

    :cond_d
    iget-object v0, v3, Ll25/dk;->L1:Lc42/w;

    iget-object v0, v0, Lc42/w;->CF:Ljava/lang/Object;

    check-cast v0, Ll25/dd;

    instance-of v0, v0, Ll25/db;

    if-eqz v0, :cond_10

    const/4 v4, 0x0

    iput-object v4, v2, Ll25/dl;->CF:Lp90/c7;

    iput-object v4, v2, Ll25/dl;->CG:Ll25/dk;

    iput-object v4, v2, Ll25/dl;->CH:Lp69/b;

    iput-object v4, v2, Ll25/dl;->CJ:Ljava/lang/Integer;

    iput-wide v5, v2, Ll25/dl;->CK:J

    iput-wide v9, v2, Ll25/dl;->CL:J

    iput-wide v7, v2, Ll25/dl;->CM:J

    const/4 v0, 0x6

    iput-byte v0, v2, Ll25/dl;->JX:B

    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/h;->C:Ll25/bv;

    iget-object v0, v0, Ll25/bv;->B:Lp90/b4;

    new-instance v1, Ll25/dx;

    invoke-direct {v1, p0, v3, v4}, Ll25/dx;-><init>(Lcom/anthropic/voice/internal/readaloud/h;Ll25/dk;B)V

    invoke-static {v0, v1, v2}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v14, :cond_e

    move-object/from16 v0, p1

    :cond_e
    if-ne v0, v14, :cond_10

    :cond_f
    return-object v14

    :cond_10
    return-object p1
.end method

.method public final D(Ll25/dk;J)V
    .locals 2

    monitor-enter p1

    :try_start_0
    iget-boolean v0, p1, Ll25/dk;->L0:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p1, Ll25/dk;->L0:Z

    new-instance v0, Ll35/c3;

    const/4 v1, 0x0

    invoke-direct {v0, p2, p3, v1}, Ll35/c3;-><init>(JLjava/lang/Object;)V

    invoke-virtual {p0, p1, v0}, Lcom/anthropic/voice/internal/readaloud/h;->BH(Ll25/dk;Ll35/cc;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit p1

    return-void

    :goto_1
    monitor-exit p1

    throw v0
.end method

.method public final F(Ll25/dk;Ljava/util/List;Lp69/j;Ll25/dm;)Ljava/lang/Object;
    .locals 21

    move-object/from16 v9, p1

    move-object/from16 v11, p2

    sget-object v18, Ll28/z;->CL:Ll28/z;

    sget-object v19, Lp51/b2;->B:Lp51/b2;

    move-object/from16 v8, p4

    iget-object v5, v8, Ll25/dm;->K0:Ljava/lang/Object;

    sget-object v17, Lp59/b;->CF:Lp59/b;

    iget-byte v0, v8, Ll25/dm;->K2:B

    const/4 v12, 0x0

    if-eqz v0, :cond_2

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    iget v10, v8, Ll25/dm;->CM:I

    iget-object v0, v8, Ll25/dm;->CH:Lp69/j;

    move-object/from16 p3, v0

    check-cast p3, Lp69/j;

    iget-object v11, v8, Ll25/dm;->CG:Ljava/util/List;

    iget-object v9, v8, Ll25/dm;->CF:Ll25/dk;

    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_0
    iget-wide v13, v8, Ll25/dm;->JZ:J

    iget-wide v15, v8, Ll25/dm;->JX:J

    iget v6, v8, Ll25/dm;->CP:I

    iget v7, v8, Ll25/dm;->CN:I

    iget v10, v8, Ll25/dm;->CM:I

    iget-object v4, v8, Ll25/dm;->CL:Lk57/b;

    iget-object v3, v8, Ll25/dm;->CJ:Ll26/l;

    iget-object v0, v8, Ll25/dm;->CH:Lp69/j;

    move-object/from16 p3, v0

    check-cast p3, Lp69/j;

    iget-object v11, v8, Ll25/dm;->CG:Ljava/util/List;

    iget-object v9, v8, Ll25/dm;->CF:Ll25/dk;

    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_1

    :cond_1
    iget v10, v8, Ll25/dm;->CM:I

    iget-object v4, v8, Ll25/dm;->CK:Lp70/b2;

    iget-object v3, v8, Ll25/dm;->CJ:Ll26/l;

    iget-object v0, v8, Ll25/dm;->CH:Lp69/j;

    move-object/from16 p3, v0

    check-cast p3, Lp69/j;

    iget-object v11, v8, Ll25/dm;->CG:Ljava/util/List;

    iget-object v9, v8, Ll25/dm;->CF:Ll25/dk;

    :try_start_0
    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v19

    :catch_0
    move-exception v5

    goto :goto_0

    :cond_2
    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V

    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/anthropic/voice/internal/readaloud/h;->G:Ll25/b2;

    iget v10, v0, Ll25/b2;->G:I

    iget-object v3, v9, Ll25/dk;->KK:Ll26/l;

    if-eqz v3, :cond_10

    :cond_3
    new-instance v4, Lp70/b2;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    :try_start_1
    invoke-interface {v3}, Ll26/l;->Q()Lp93/p;

    move-result-object v0

    invoke-static {v0}, Lp93/v;->K(Lp93/p;)Lp93/f;

    move-result-object v6

    new-instance v5, Lk73/fw;

    move-object/from16 v0, p3

    const/16 v1, 0x14

    invoke-direct {v5, v4, v0, v1}, Lk73/fw;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object v9, v8, Ll25/dm;->CF:Ll25/dk;

    iput-object v11, v8, Ll25/dm;->CG:Ljava/util/List;

    check-cast v0, Lp69/j;

    iput-object v0, v8, Ll25/dm;->CH:Lp69/j;

    iput-object v3, v8, Ll25/dm;->CJ:Ll26/l;

    iput-object v4, v8, Ll25/dm;->CK:Lp70/b2;

    iput-object v12, v8, Ll25/dm;->CL:Lk57/b;

    iput v10, v8, Ll25/dm;->CM:I

    const/4 v0, 0x1

    iput-byte v0, v8, Ll25/dm;->K2:B

    invoke-interface {v6, v5, v8}, Lp93/p;->B(Lp93/q;Lp58/f;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    move-object/from16 v1, v17

    if-ne v0, v1, :cond_c

    goto/16 :goto_2

    :catch_1
    move-exception v5

    :goto_0
    if-eqz v10, :cond_f

    sget-object v0, Ll25/c7;->B:Ljava/util/Set;

    check-cast v0, Ljava/lang/Iterable;

    iget-object v1, v9, Ll25/dk;->KP:Ll35/c1;

    invoke-static {v0, v1}, Lp52/b2;->BQ(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_e

    invoke-interface {v3}, Ll26/l;->T()Z

    move-result v0

    const/4 v7, 0x0

    if-eqz v0, :cond_4

    invoke-static {v5}, Ll25/n;->C(Ljava/lang/Exception;)Ljava/lang/Throwable;

    move-result-object v0

    invoke-static {v0}, Lj77/cm;->BC(Ljava/lang/Throwable;)Ll28/z;

    move-result-object v0

    sget-object v1, Ll28/z;->CF:Ll28/z;

    if-ne v0, v1, :cond_4

    const/4 v7, 0x1

    :cond_4
    iget-boolean v0, v4, Lp70/b2;->CF:Z

    move-object/from16 v13, p0

    move-object/from16 v14, v18

    if-nez v0, :cond_5

    invoke-interface {v3}, Ll26/l;->L()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_5

    invoke-interface {v3}, Ll26/l;->B()Z

    move-result v0

    if-nez v0, :cond_5

    invoke-interface {v3}, Ll26/l;->B1()Z

    move-result v0

    if-nez v0, :cond_5

    if-nez v7, :cond_5

    iget v0, v9, Ll25/dk;->KG:I

    if-gt v0, v10, :cond_5

    iget-object v0, v13, Lcom/anthropic/voice/internal/readaloud/h;->P:Lk07/fk;

    invoke-virtual {v0}, Lk07/fk;->BB()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_5

    invoke-static {v5}, Ll25/n;->B(Ljava/lang/Throwable;)Z

    move-result v0

    const/4 v6, 0x1

    if-nez v0, :cond_6

    invoke-static {v5}, Ll25/n;->C(Ljava/lang/Exception;)Ljava/lang/Throwable;

    move-result-object v0

    invoke-static {v0}, Lj77/cm;->BC(Ljava/lang/Throwable;)Ll28/z;

    move-result-object v0

    if-ne v0, v14, :cond_5

    iget-object v0, v13, Lcom/anthropic/voice/internal/readaloud/h;->G:Ll25/b2;

    iget-object v0, v0, Ll25/b2;->D:Lb13/bv;

    iget-object v0, v0, Lb13/bv;->G:Ljava/lang/Object;

    check-cast v0, Ld92/bw;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lj77/fc;->BQ(Ll09/f;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_6

    :cond_5
    const/4 v6, 0x0

    :cond_6
    if-eqz v6, :cond_d

    invoke-interface {v3}, Ll26/l;->R()Lj84/b52;

    move-result-object v0

    iget-object v1, v0, Lj84/b52;->CH:Ljava/lang/Object;

    check-cast v1, Lk84/fv;

    const/4 v4, 0x0

    if-eqz v1, :cond_7

    new-instance v4, Lk57/b;

    iget-object v0, v0, Lj84/b52;->CG:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Long;

    const/16 v2, 0x10

    invoke-direct {v4, v0, v1, v12, v2}, Lk57/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZB)V

    :cond_7
    iget-object v0, v9, Ll25/dk;->KH:Lk57/b;

    if-nez v0, :cond_8

    if-eqz v4, :cond_8

    new-instance v0, Ll35/c5;

    iget-object v1, v4, Lk57/b;->CH:Ljava/lang/Object;

    check-cast v1, Lk84/fv;

    iget-object v1, v1, Lk84/fv;->B:Ljava/lang/Throwable;

    const/16 v2, 0x1e

    invoke-static {v1, v12, v12, v2}, Lj78/k;->B8(Ljava/lang/Throwable;Ljava/lang/Integer;Ljava/lang/String;I)Ll35/c0;

    move-result-object v1

    invoke-direct {v0, v12, v1}, Ll35/c5;-><init>(Ljava/lang/Object;Ll35/c0;)V

    invoke-virtual {v13, v9, v0}, Lcom/anthropic/voice/internal/readaloud/h;->BH(Ll25/dk;Ll35/cc;)V

    :cond_8
    sget-object v0, Ll28/bc_;->B:Ll28/bf;

    iget v0, v9, Ll25/dk;->KG:I

    new-instance v1, Ljava/lang/Integer;

    invoke-direct {v1, v0}, Ljava/lang/Integer;-><init>(I)V

    new-instance v0, Ll28/bd;

    const-string v2, "after_attempt"

    invoke-direct {v0, v2, v1}, Ll28/bd;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v1, "thrown_class"

    invoke-static {v1, v5}, Lj77/f6;->C8(Ljava/lang/String;Ljava/lang/Throwable;)Ll28/bd;

    move-result-object v1

    filled-new-array {v0, v1}, [Ll28/bd;

    move-result-object v0

    const-string v1, "tts connect retry"

    invoke-static {v1, v0}, Ll28/bc_;->C(Ljava/lang/String;[Ll28/bd;)V

    invoke-static {v5}, Ll25/n;->C(Ljava/lang/Exception;)Ljava/lang/Throwable;

    move-result-object v0

    invoke-static {v0}, Lj77/cm;->BC(Ljava/lang/Throwable;)Ll28/z;

    move-result-object v0

    const-wide/16 v15, 0x834

    if-eq v0, v14, :cond_9

    iget-object v0, v13, Lcom/anthropic/voice/internal/readaloud/h;->G:Ll25/b2;

    iget-wide v0, v0, Ll25/b2;->H:J

    invoke-static {v0, v1}, Lp80/j;->P(J)J

    move-result-wide v15

    :cond_9
    sget-object v0, Lp74/f;->CG:Lp74/b;

    const-wide/16 v1, 0x3e8

    invoke-virtual {v0, v1, v2}, Lp74/f;->N(J)J

    move-result-wide v13

    add-long/2addr v13, v15

    new-instance v5, Ll25/dn;

    invoke-direct {v5, v9, v12}, Ll25/dn;-><init>(Ll25/dk;B)V

    iput-object v9, v8, Ll25/dm;->CF:Ll25/dk;

    iput-object v11, v8, Ll25/dm;->CG:Ljava/util/List;

    move-object/from16 v0, p3

    check-cast v0, Lp69/j;

    iput-object v0, v8, Ll25/dm;->CH:Lp69/j;

    iput-object v3, v8, Ll25/dm;->CJ:Ll26/l;

    iput-object v12, v8, Ll25/dm;->CK:Lp70/b2;

    iput-object v4, v8, Ll25/dm;->CL:Lk57/b;

    iput v10, v8, Ll25/dm;->CM:I

    iput v7, v8, Ll25/dm;->CN:I

    iput v6, v8, Ll25/dm;->CP:I

    iput-wide v15, v8, Ll25/dm;->JX:J

    iput-wide v13, v8, Ll25/dm;->JZ:J

    const/4 v0, 0x2

    iput-byte v0, v8, Ll25/dm;->K2:B

    invoke-static {v13, v14, v5, v8}, Lp90/b9;->C1(JLp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v5

    move-object/from16 v0, v17

    if-eq v5, v0, :cond_a

    :goto_1
    if-nez v5, :cond_c

    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/anthropic/voice/internal/readaloud/h;->C:Ll25/bv;

    iget-object v0, v0, Ll25/bv;->B:Lp90/b4;

    move-object/from16 v20, v0

    new-instance v0, Lj10/lq;

    move-object v1, v9

    move-object/from16 v2, p0

    move-object v5, v11

    invoke-direct/range {v0 .. v5}, Lj10/lq;-><init>(Ll25/dk;Lcom/anthropic/voice/internal/readaloud/h;Ll26/l;Lk57/b;Ljava/util/List;)V

    iput-object v9, v8, Ll25/dm;->CF:Ll25/dk;

    iput-object v11, v8, Ll25/dm;->CG:Ljava/util/List;

    move-object/from16 v1, p3

    check-cast v1, Lp69/j;

    iput-object v1, v8, Ll25/dm;->CH:Lp69/j;

    iput-object v12, v8, Ll25/dm;->CJ:Ll26/l;

    iput-object v12, v8, Ll25/dm;->CK:Lp70/b2;

    iput-object v12, v8, Ll25/dm;->CL:Lk57/b;

    iput v10, v8, Ll25/dm;->CM:I

    iput v7, v8, Ll25/dm;->CN:I

    iput v6, v8, Ll25/dm;->CP:I

    iput-wide v15, v8, Ll25/dm;->JX:J

    iput-wide v13, v8, Ll25/dm;->JZ:J

    const/4 v1, 0x3

    iput-byte v1, v8, Ll25/dm;->K2:B

    move-object/from16 v1, v20

    invoke-static {v1, v0, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v5

    move-object/from16 v0, v17

    if-ne v5, v0, :cond_b

    :cond_a
    :goto_2
    return-object v17

    :cond_b
    :goto_3
    move-object v3, v5

    check-cast v3, Ll26/l;

    if-nez v3, :cond_3

    :cond_c
    return-object v19

    :cond_d
    throw v5

    :cond_e
    throw v5

    :cond_f
    throw v5

    :catch_2
    move-exception v0

    throw v0

    :cond_10
    const-string v0, "Required value was null."

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    return-object v12
.end method

.method public final G()Z
    .locals 2

    iget-object p0, p0, Lcom/anthropic/voice/internal/readaloud/h;->C3:Le38/hl;

    sget-object v0, Lcom/anthropic/voice/internal/readaloud/h;->C5:[Lp77/h;

    const/4 v1, 0x3

    aget-object v0, v0, v1

    iget-object v0, p0, Le38/hl;->CF:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final H()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/h;->BN:Le38/hl;

    sget-object v1, Lcom/anthropic/voice/internal/readaloud/h;->C5:[Lp77/h;

    const/4 v2, 0x0

    aget-object v1, v1, v2

    iget-object v0, v0, Le38/hl;->CF:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public final J(Ll25/dk;)Z
    .locals 2

    invoke-virtual {p0}, Lcom/anthropic/voice/internal/readaloud/h;->K()Z

    move-result p0

    if-nez p0, :cond_0

    iget-object v0, p1, Ll25/dk;->K2:Ll25/b8;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ll25/b8;->B()Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    sget-object v0, Ll25/c7;->B:Ljava/util/Set;

    check-cast v0, Ljava/lang/Iterable;

    iget-object p1, p1, Ll25/dk;->KP:Ll35/c1;

    invoke-static {v0, p1}, Lp52/b2;->BQ(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return v1

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final K()Z
    .locals 1

    iget-object p0, p0, Lcom/anthropic/voice/internal/readaloud/h;->BP:Le38/hl;

    iget-object v0, p0, Le38/hl;->CF:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final L()Z
    .locals 1

    invoke-virtual {p0}, Lcom/anthropic/voice/internal/readaloud/h;->K()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Lcom/anthropic/voice/internal/readaloud/h;->BR:Le38/hl;

    iget-object v0, p0, Le38/hl;->CF:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final M()Z
    .locals 4

    invoke-virtual {p0}, Lcom/anthropic/voice/internal/readaloud/h;->L()Z

    move-result v0

    const/4 v2, 0x1

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/h;->BZ:Le38/hl;

    sget-object v1, Lcom/anthropic/voice/internal/readaloud/h;->C5:[Lp77/h;

    aget-object v1, v1, v2

    iget-object v0, v0, Le38/hl;->CF:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    invoke-virtual {p0}, Lcom/anthropic/voice/internal/readaloud/h;->H()Ljava/lang/String;

    move-result-object v0

    iget-object p0, p0, Lcom/anthropic/voice/internal/readaloud/h;->C2:Le38/hl;

    sget-object v1, Lcom/anthropic/voice/internal/readaloud/h;->C5:[Lp77/h;

    const/4 v3, 0x2

    aget-object v1, v1, v3

    iget-object v1, p0, Le38/hl;->CF:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    return v2

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public final N(Ll25/dk;Ll28/w;Ll17/d;)V
    .locals 9

    iget-boolean v0, p1, Ll25/dk;->KV:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p1, Ll25/dk;->KV:Z

    sget-object v0, Ll28/bc_;->B:Ll28/bf;

    const-string v0, "kind"

    invoke-static {v0, p2}, Lj77/f6;->C9(Ljava/lang/String;Ll28/w;)Ll28/bd;

    move-result-object v0

    const/4 v2, 0x0

    if-eqz p3, :cond_1

    iget-object v1, p3, Ll17/d;->B:Landroid/media/AudioTrack;

    invoke-virtual {v1}, Landroid/media/AudioTrack;->getState()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    :cond_1
    new-instance v1, Ll28/bd;

    const-string v3, "track_state"

    invoke-direct {v1, v3, v2}, Ll28/bd;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v3, 0x0

    if-eqz p3, :cond_2

    iget-object v2, p3, Ll17/d;->B:Landroid/media/AudioTrack;

    invoke-virtual {v2}, Landroid/media/AudioTrack;->getPlayState()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    :cond_2
    new-instance v2, Ll28/bd;

    const-string v4, "play_state"

    invoke-direct {v2, v4, v3}, Ll28/bd;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v4, 0x0

    if-eqz p3, :cond_3

    iget-object p3, p3, Ll17/d;->B:Landroid/media/AudioTrack;

    invoke-virtual {p3}, Landroid/media/AudioTrack;->getPlaybackHeadPosition()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    :cond_3
    new-instance v3, Ll28/bd;

    const-string v5, "head"

    invoke-direct {v3, v5, v4}, Ll28/bd;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v4, "interrupt"

    iget-object v5, p1, Ll25/dk;->KP:Ll35/c1;

    invoke-static {v4, v5}, Lj77/f6;->C7(Ljava/lang/String;Ljava/lang/Enum;)Ll28/bd;

    move-result-object v4

    invoke-virtual {p0}, Lcom/anthropic/voice/internal/readaloud/h;->K()Z

    move-result p0

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v6

    new-instance v5, Ll28/bd;

    const-string v7, "paused"

    invoke-direct {v5, v7, v6}, Ll28/bd;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    iget p1, p1, Ll25/dk;->KD:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    new-instance v6, Ll28/bd;

    const-string v8, "recoveries"

    invoke-direct {v6, v8, v7}, Ll28/bd;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array/range {v0 .. v6}, [Ll28/bd;

    move-result-object v0

    const-string v1, "tts_frame_drop"

    invoke-static {v1, v0}, Ll28/bc_;->C(Ljava/lang/String;[Ll28/bd;)V

    return-void
.end method

.method public final P(Ll09/h1;ZLjava/lang/String;Ll19/jv;)Ljava/lang/Object;
    .locals 9

    iget-object v0, p4, Ll19/jv;->CG:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p4, Ll19/jv;->CH:B

    sget-object v8, Lp51/b2;->B:Lp51/b2;

    if-eqz v0, :cond_0

    return-object v8

    :cond_0
    sget-object v0, Ll09/h1;->CF:Ll09/h1;

    if-ne p1, v0, :cond_1

    if-eqz p2, :cond_1

    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/h;->BD:Lp93/d1;

    invoke-virtual {v0}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lcom/anthropic/voice/internal/readaloud/h;->L()Z

    move-result v0

    if-nez v0, :cond_6

    :cond_1
    new-instance v0, Ll25/d0;

    new-instance v3, Ll35/c4;

    const/4 v4, 0x0

    invoke-direct {v3, v4, p1, p2}, Ll35/c4;-><init>(Ljava/lang/Object;Ll09/h1;Z)V

    move-object v1, p3

    const/4 v2, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/16 v7, 0x7f8

    invoke-direct/range {v0 .. v7}, Ll25/d0;-><init>(Ljava/lang/String;Ljava/lang/String;Ll35/cc;Lcom/anthropic/voice/VoiceError;Ljava/lang/Throwable;Ljava/lang/Long;I)V

    iget-object v1, p0, Lcom/anthropic/voice/internal/readaloud/h;->W:Li06/j;

    invoke-virtual {v1, v0}, Li06/j;->V(Ll25/d0;)V

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    sget-object v3, Lp59/b;->CF:Lp59/b;

    const/4 v2, 0x1

    if-eqz p1, :cond_5

    if-eq p1, v2, :cond_2

    const/4 v0, 0x3

    iput-byte v0, p4, Ll19/jv;->CH:B

    invoke-static {p0, v4, p4, v0}, Lcom/anthropic/voice/internal/readaloud/h;->BF(Lcom/anthropic/voice/internal/readaloud/h;Ll35/c1;Lp58/f;I)Ljava/lang/Object;

    move-result-object p0

    if-ne p0, v3, :cond_6

    goto :goto_0

    :cond_2
    const/4 v0, 0x2

    iput-byte v0, p4, Ll19/jv;->CH:B

    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/h;->C:Ll25/bv;

    iget-object v0, v0, Ll25/bv;->B:Lp90/b4;

    new-instance v1, Ll25/dq;

    invoke-direct {v1, p0, v2, v2}, Ll25/dq;-><init>(Lcom/anthropic/voice/internal/readaloud/h;ZB)V

    invoke-static {v0, v1, p4}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v3, :cond_3

    move-object v0, v8

    :cond_3
    if-eq v0, v3, :cond_4

    move-object v0, v8

    :cond_4
    if-ne v0, v3, :cond_6

    goto :goto_0

    :cond_5
    iput-byte v2, p4, Ll19/jv;->CH:B

    new-instance v0, Ld37/hj;

    const/16 v1, 0x15

    invoke-direct {v0, p0, p4, v1}, Ld37/hj;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v2, v0}, Lcom/anthropic/voice/internal/readaloud/h;->B2(ZLd37/hj;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_6

    :goto_0
    return-object v3

    :cond_6
    return-object v8
.end method

.method public final Q(Ll25/dk;Ljava/util/List;Lp69/b;)Lj83/s6;
    .locals 27

    .line 1
    invoke-static/range {p2 .. p2}, Lp52/b2;->D9(Ljava/util/List;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object v5

    .line 5
    check-cast v5, Ljava/lang/String;

    .line 6
    .line 7
    const/4 v8, 0x0

    .line 8
    if-eqz v5, :cond_0

    .line 9
    .line 10
    move-object/from16 v7, p1

    .line 11
    .line 12
    iget-object v0, v7, Ll25/dk;->CK:Ll33/b;

    .line 13
    .line 14
    sget-object v1, Ll33/b;->CJ:Ll33/b;

    .line 15
    .line 16
    if-ne v0, v1, :cond_0

    .line 17
    .line 18
    invoke-interface/range {p3 .. p3}, Lp69/b;->invoke()Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    move-result-object v26

    .line 22
    check-cast v26, Ll09/gb;

    .line 23
    .line 24
    if-nez v26, :cond_1

    .line 25
    .line 26
    :cond_0
    return-object v8

    .line 27
    :cond_1
    move-object/from16 v0, p0

    .line 28
    .line 29
    iget-object v0, v0, Lcom/anthropic/voice/internal/readaloud/h;->G:Ll25/b2;

    .line 30
    .line 31
    iget-boolean v1, v0, Ll25/b2;->K:Z

    .line 32
    .line 33
    const/4 v15, 0x3

    .line 34
    if-nez v1, :cond_2

    .line 35
    .line 36
    new-instance v0, Ll25/cw;

    .line 37
    .line 38
    invoke-direct {v0, v15, v8, v8}, Ll25/cw;-><init>(IILjava/lang/Boolean;)V

    .line 39
    .line 40
    .line 41
    iput-object v0, v7, Ll25/dk;->K1:Ll25/cw;

    .line 42
    .line 43
    return-object v8

    .line 44
    :cond_2
    iget-object v0, v0, Ll25/b2;->C:Ll25/bn;

    .line 45
    .line 46
    invoke-virtual {v0}, Ll25/bn;->invoke()Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    move-result-object v19

    .line 50
    check-cast v19, Ljava/lang/String;

    .line 51
    .line 52
    const-string v17, ""

    .line 53
    .line 54
    if-nez v19, :cond_3

    .line 55
    .line 56
    move-object/from16 v19, v17

    .line 57
    .line 58
    :cond_3
    sget-object v3, Ll25/ck;->J:Lp79/v;

    .line 59
    .line 60
    move-object/from16 v7, v19

    .line 61
    .line 62
    invoke-virtual {v3, v7, v8}, Lp79/v;->C(Ljava/lang/CharSequence;I)Lp79/s;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    const/4 v1, 0x0

    .line 67
    const/4 v10, 0x1

    .line 68
    if-eqz v0, :cond_4

    .line 69
    .line 70
    invoke-virtual {v0}, Lp79/s;->C()Ljava/util/List;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    check-cast v0, Lp52/bp;

    .line 75
    .line 76
    invoke-virtual {v0, v10}, Lp52/bp;->get(I)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v1

    .line 80
    check-cast v1, Ljava/lang/String;

    .line 81
    .line 82
    :cond_4
    const/4 v4, 0x1

    .line 83
    if-eqz v1, :cond_5

    .line 84
    .line 85
    const/4 v4, 0x0

    .line 86
    :cond_5
    move-object/from16 v6, v26

    .line 87
    .line 88
    iget v2, v6, Ll09/gb;->G:I

    .line 89
    .line 90
    iget-boolean v0, v6, Ll09/gb;->J:Z

    .line 91
    .line 92
    iget-boolean v6, v6, Ll09/gb;->H:Z

    .line 93
    .line 94
    invoke-static {v5}, Lj77/fg;->B7(Ljava/lang/String;)I

    .line 95
    .line 96
    .line 97
    move-result v1

    .line 98
    const/4 v9, 0x1

    .line 99
    const/16 v11, 0x3e8

    .line 100
    .line 101
    if-lt v1, v11, :cond_6

    .line 102
    .line 103
    const/4 v9, 0x0

    .line 104
    :cond_6
    if-nez v0, :cond_7

    .line 105
    .line 106
    sget-object v16, Lp52/b9;->CF:Lp52/b9;

    .line 107
    .line 108
    goto :goto_0

    .line 109
    :cond_7
    if-eqz v9, :cond_8

    .line 110
    .line 111
    sget-object v0, Ll25/ck;->D:Ljava/util/List;

    .line 112
    .line 113
    sget-object v1, Ll25/ck;->F:Ljava/util/List;

    .line 114
    .line 115
    invoke-static {v0, v1}, Lp52/b2;->CZ(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    sget-object v1, Ll25/ck;->G:Ljava/util/List;

    .line 120
    .line 121
    invoke-static {v0, v1}, Lp52/b2;->CZ(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 122
    .line 123
    .line 124
    move-result-object v16

    .line 125
    goto :goto_0

    .line 126
    :cond_8
    if-eqz v6, :cond_9

    .line 127
    .line 128
    sget-object v0, Ll25/ck;->D:Ljava/util/List;

    .line 129
    .line 130
    sget-object v1, Ll25/ck;->F:Ljava/util/List;

    .line 131
    .line 132
    invoke-static {v0, v1}, Lp52/b2;->CZ(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 133
    .line 134
    .line 135
    move-result-object v16

    .line 136
    goto :goto_0

    .line 137
    :cond_9
    sget-object v16, Ll25/ck;->D:Ljava/util/List;

    .line 138
    .line 139
    :goto_0
    invoke-virtual {v3, v7, v8}, Lp79/v;->C(Ljava/lang/CharSequence;I)Lp79/s;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    const/4 v3, 0x0

    .line 144
    if-eqz v0, :cond_a

    .line 145
    .line 146
    invoke-virtual {v0}, Lp79/s;->C()Ljava/util/List;

    .line 147
    .line 148
    .line 149
    move-result-object v0

    .line 150
    check-cast v0, Lp52/bp;

    .line 151
    .line 152
    invoke-virtual {v0, v10}, Lp52/bp;->get(I)Ljava/lang/Object;

    .line 153
    .line 154
    .line 155
    move-result-object v3

    .line 156
    check-cast v3, Ljava/lang/String;

    .line 157
    .line 158
    :cond_a
    if-eqz v3, :cond_b

    .line 159
    .line 160
    const-string v0, "en"

    .line 161
    .line 162
    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 163
    .line 164
    .line 165
    move-result v0

    .line 166
    const/4 v12, 0x1

    .line 167
    if-eqz v0, :cond_c

    .line 168
    .line 169
    :cond_b
    const/4 v12, 0x0

    .line 170
    :cond_c
    const/4 v11, 0x0

    .line 171
    if-nez v4, :cond_d

    .line 172
    .line 173
    if-eqz v12, :cond_18

    .line 174
    .line 175
    :cond_d
    sget-object v0, Ll25/ck;->H:Ljava/util/Set;

    .line 176
    .line 177
    check-cast v0, Ljava/lang/Iterable;

    .line 178
    .line 179
    invoke-static {v0, v3}, Lp52/b2;->BQ(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    .line 180
    .line 181
    .line 182
    move-result v0

    .line 183
    if-nez v0, :cond_18

    .line 184
    .line 185
    const/4 v4, 0x0

    .line 186
    const/4 v6, 0x0

    .line 187
    const/4 v7, 0x0

    .line 188
    if-eqz v12, :cond_e

    .line 189
    .line 190
    const/4 v11, 0x1

    .line 191
    goto/16 :goto_2

    .line 192
    .line 193
    :cond_e
    :goto_1
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 194
    .line 195
    .line 196
    move-result v0

    .line 197
    if-ge v7, v0, :cond_17

    .line 198
    .line 199
    invoke-virtual {v5, v7}, Ljava/lang/String;->charAt(I)C

    .line 200
    .line 201
    .line 202
    move-result v3

    .line 203
    invoke-static {v3}, Ljava/lang/Character;->isHighSurrogate(C)Z

    .line 204
    .line 205
    .line 206
    move-result v0

    .line 207
    if-eqz v0, :cond_f

    .line 208
    .line 209
    add-int/lit8 v0, v7, 0x1

    .line 210
    .line 211
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 212
    .line 213
    .line 214
    move-result v1

    .line 215
    if-ge v0, v1, :cond_f

    .line 216
    .line 217
    invoke-virtual {v5, v0}, Ljava/lang/String;->charAt(I)C

    .line 218
    .line 219
    .line 220
    move-result v0

    .line 221
    invoke-static {v0}, Ljava/lang/Character;->isLowSurrogate(C)Z

    .line 222
    .line 223
    .line 224
    move-result v0

    .line 225
    const/4 v1, 0x1

    .line 226
    if-nez v0, :cond_10

    .line 227
    .line 228
    :cond_f
    const/4 v1, 0x0

    .line 229
    :cond_10
    const/4 v12, 0x2

    .line 230
    if-nez v1, :cond_11

    .line 231
    .line 232
    const/4 v12, 0x1

    .line 233
    :cond_11
    add-int/2addr v12, v7

    .line 234
    if-eqz v1, :cond_12

    .line 235
    .line 236
    const v0, 0xd800

    .line 237
    .line 238
    .line 239
    sub-int/2addr v3, v0

    .line 240
    shl-int/lit8 v0, v3, 0xa

    .line 241
    .line 242
    add-int/lit8 v1, v7, 0x1

    .line 243
    .line 244
    invoke-virtual {v5, v1}, Ljava/lang/String;->charAt(I)C

    .line 245
    .line 246
    .line 247
    move-result v1

    .line 248
    const v3, 0xdc00

    .line 249
    .line 250
    .line 251
    sub-int/2addr v1, v3

    .line 252
    add-int/2addr v0, v1

    .line 253
    const/high16 v3, 0x10000

    .line 254
    .line 255
    add-int/2addr v3, v0

    .line 256
    :cond_12
    invoke-static {v3}, Lj77/fc;->BJ(I)Z

    .line 257
    .line 258
    .line 259
    move-result v0

    .line 260
    if-eqz v0, :cond_16

    .line 261
    .line 262
    add-int/2addr v4, v10

    .line 263
    invoke-static {v3}, Ljava/lang/Character$UnicodeScript;->of(I)Ljava/lang/Character$UnicodeScript;

    .line 264
    .line 265
    .line 266
    move-result-object v0

    .line 267
    sget-object v1, Ljava/lang/Character$UnicodeScript;->LATIN:Ljava/lang/Character$UnicodeScript;

    .line 268
    .line 269
    if-eq v0, v1, :cond_15

    .line 270
    .line 271
    if-eqz v16, :cond_13

    .line 272
    .line 273
    invoke-interface/range {v16 .. v16}, Ljava/util/Collection;->isEmpty()Z

    .line 274
    .line 275
    .line 276
    move-result v0

    .line 277
    if-nez v0, :cond_16

    .line 278
    .line 279
    :cond_13
    invoke-interface/range {v16 .. v16}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 280
    .line 281
    .line 282
    move-result-object v18

    .line 283
    :cond_14
    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->hasNext()Z

    .line 284
    .line 285
    .line 286
    move-result v0

    .line 287
    if-eqz v0, :cond_16

    .line 288
    .line 289
    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 290
    .line 291
    .line 292
    move-result-object v0

    .line 293
    check-cast v0, Lp76/n;

    .line 294
    .line 295
    iget v1, v0, Lp76/l;->CF:I

    .line 296
    .line 297
    iget v0, v0, Lp76/l;->CG:I

    .line 298
    .line 299
    if-gt v3, v0, :cond_14

    .line 300
    .line 301
    if-gt v1, v3, :cond_14

    .line 302
    .line 303
    :cond_15
    add-int/2addr v6, v10

    .line 304
    :cond_16
    move v7, v12

    .line 305
    goto :goto_1

    .line 306
    :cond_17
    sub-int v0, v4, v6

    .line 307
    .line 308
    int-to-double v0, v0

    .line 309
    int-to-double v3, v4

    .line 310
    const-wide v6, 0x3fb999999999999aL    # 0.1

    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    mul-double/2addr v3, v6

    .line 316
    cmpg-double v0, v0, v3

    .line 317
    .line 318
    if-gtz v0, :cond_18

    .line 319
    .line 320
    const/4 v11, 0x2

    .line 321
    :cond_18
    :goto_2
    if-nez v11, :cond_19

    .line 322
    .line 323
    new-instance v4, Ll25/ck;

    .line 324
    .line 325
    invoke-direct {v4, v15, v8}, Ll25/ck;-><init>(ILjava/util/List;)V

    .line 326
    .line 327
    .line 328
    goto/16 :goto_24

    .line 329
    .line 330
    :cond_19
    if-eqz v9, :cond_1a

    .line 331
    .line 332
    new-instance v0, Ll25/c9;

    .line 333
    .line 334
    move-object/from16 v1, v17

    .line 335
    .line 336
    invoke-direct {v0, v5, v1}, Ll25/c9;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 337
    .line 338
    .line 339
    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    .line 340
    .line 341
    .line 342
    move-result-object v3

    .line 343
    goto/16 :goto_23

    .line 344
    .line 345
    :cond_1a
    sget-object v0, Ll25/b7;->B:Lp79/v;

    .line 346
    .line 347
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 348
    .line 349
    .line 350
    move-result v0

    .line 351
    add-int/2addr v0, v10

    .line 352
    new-array v12, v0, [Z

    .line 353
    .line 354
    new-array v0, v10, [C

    .line 355
    .line 356
    const/16 v1, 0xa

    .line 357
    .line 358
    aput-char v1, v0, v8

    .line 359
    .line 360
    const/4 v1, 0x6

    .line 361
    invoke-static {v5, v0, v8, v1}, Lp79/x;->DQ(Ljava/lang/CharSequence;[CII)Ljava/util/List;

    .line 362
    .line 363
    .line 364
    move-result-object v0

    .line 365
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 366
    .line 367
    .line 368
    move-result-object v16

    .line 369
    const/4 v3, 0x0

    .line 370
    const/4 v7, 0x0

    .line 371
    :goto_3
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 372
    .line 373
    .line 374
    move-result v0

    .line 375
    if-eqz v0, :cond_2f

    .line 376
    .line 377
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 378
    .line 379
    .line 380
    move-result-object v4

    .line 381
    check-cast v4, Ljava/lang/String;

    .line 382
    .line 383
    const/16 v1, 0x3e

    .line 384
    .line 385
    if-eqz v3, :cond_1d

    .line 386
    .line 387
    iget v13, v3, Lb24/b;->C:I

    .line 388
    .line 389
    const/4 v6, 0x0

    .line 390
    const/4 v9, 0x0

    .line 391
    :goto_4
    if-ge v9, v13, :cond_1c

    .line 392
    .line 393
    :goto_5
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 394
    .line 395
    .line 396
    move-result v0

    .line 397
    if-ge v6, v0, :cond_1b

    .line 398
    .line 399
    invoke-virtual {v4, v6}, Ljava/lang/String;->charAt(I)C

    .line 400
    .line 401
    .line 402
    move-result v0

    .line 403
    invoke-static {v0}, Lm90/l2;->B4(C)Z

    .line 404
    .line 405
    .line 406
    move-result v0

    .line 407
    if-eqz v0, :cond_1b

    .line 408
    .line 409
    add-int/2addr v6, v10

    .line 410
    goto :goto_5

    .line 411
    :cond_1b
    invoke-static {v4, v6}, Lp79/x;->CR(Ljava/lang/CharSequence;I)Ljava/lang/Character;

    .line 412
    .line 413
    .line 414
    move-result-object v0

    .line 415
    if-eqz v0, :cond_1d

    .line 416
    .line 417
    invoke-virtual {v0}, Ljava/lang/Character;->charValue()C

    .line 418
    .line 419
    .line 420
    move-result v0

    .line 421
    if-ne v0, v1, :cond_1d

    .line 422
    .line 423
    add-int/2addr v6, v10

    .line 424
    add-int/2addr v9, v10

    .line 425
    goto :goto_4

    .line 426
    :cond_1c
    invoke-virtual {v4, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 427
    .line 428
    .line 429
    move-result-object v0

    .line 430
    invoke-static {v0}, Lp79/x;->FG(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 431
    .line 432
    .line 433
    move-result-object v0

    .line 434
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 435
    .line 436
    .line 437
    move-result-object v6

    .line 438
    goto :goto_6

    .line 439
    :cond_1d
    const/4 v6, 0x0

    .line 440
    :goto_6
    if-eqz v3, :cond_22

    .line 441
    .line 442
    iget-object v9, v3, Lb24/b;->D:Ljava/lang/String;

    .line 443
    .line 444
    if-eqz v6, :cond_22

    .line 445
    .line 446
    if-nez v9, :cond_1e

    .line 447
    .line 448
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 449
    .line 450
    .line 451
    move-result v0

    .line 452
    if-eqz v0, :cond_22

    .line 453
    .line 454
    const-string v0, "```"

    .line 455
    .line 456
    invoke-static {v6, v0, v8}, Lp79/b5;->C5(Ljava/lang/String;Ljava/lang/String;Z)Z

    .line 457
    .line 458
    .line 459
    move-result v0

    .line 460
    if-nez v0, :cond_22

    .line 461
    .line 462
    :cond_1e
    if-nez v9, :cond_1f

    .line 463
    .line 464
    sget-object v0, Ll25/b7;->D:Ljava/util/Set;

    .line 465
    .line 466
    invoke-interface {v0, v6}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 467
    .line 468
    .line 469
    move-result v0

    .line 470
    goto :goto_8

    .line 471
    :cond_1f
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 472
    .line 473
    .line 474
    move-result v0

    .line 475
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    .line 476
    .line 477
    .line 478
    move-result v1

    .line 479
    const/4 v13, 0x0

    .line 480
    if-lt v0, v1, :cond_20

    .line 481
    .line 482
    :goto_7
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 483
    .line 484
    .line 485
    move-result v1

    .line 486
    const/4 v0, 0x1

    .line 487
    if-ge v13, v1, :cond_21

    .line 488
    .line 489
    invoke-virtual {v6, v13}, Ljava/lang/String;->charAt(I)C

    .line 490
    .line 491
    .line 492
    move-result v0

    .line 493
    invoke-virtual {v9, v8}, Ljava/lang/String;->charAt(I)C

    .line 494
    .line 495
    .line 496
    move-result v1

    .line 497
    if-ne v0, v1, :cond_20

    .line 498
    .line 499
    add-int/2addr v13, v10

    .line 500
    goto :goto_7

    .line 501
    :cond_20
    const/4 v0, 0x0

    .line 502
    :cond_21
    :goto_8
    if-eqz v0, :cond_2e

    .line 503
    .line 504
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 505
    .line 506
    .line 507
    move-result v0

    .line 508
    add-int/2addr v0, v7

    .line 509
    invoke-static {v3, v5, v12, v0}, Ll25/b7;->B(Lb24/b;Ljava/lang/String;[ZI)V

    .line 510
    .line 511
    .line 512
    const/4 v3, 0x0

    .line 513
    goto/16 :goto_d

    .line 514
    .line 515
    :cond_22
    if-eqz v3, :cond_23

    .line 516
    .line 517
    invoke-static {v3, v5, v12, v7}, Ll25/b7;->B(Lb24/b;Ljava/lang/String;[ZI)V

    .line 518
    .line 519
    .line 520
    :cond_23
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 521
    .line 522
    .line 523
    move-result v6

    .line 524
    const/4 v3, 0x0

    .line 525
    :goto_9
    move-object v13, v4

    .line 526
    if-ge v3, v6, :cond_25

    .line 527
    .line 528
    invoke-virtual {v4, v3}, Ljava/lang/String;->charAt(I)C

    .line 529
    .line 530
    .line 531
    move-result v0

    .line 532
    if-eq v0, v1, :cond_24

    .line 533
    .line 534
    invoke-static {v0}, Lm90/l2;->B4(C)Z

    .line 535
    .line 536
    .line 537
    move-result v0

    .line 538
    if-nez v0, :cond_24

    .line 539
    .line 540
    invoke-virtual {v4, v8, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 541
    .line 542
    .line 543
    move-result-object v13

    .line 544
    goto :goto_a

    .line 545
    :cond_24
    add-int/2addr v3, v10

    .line 546
    goto :goto_9

    .line 547
    :cond_25
    :goto_a
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    .line 548
    .line 549
    .line 550
    move-result v0

    .line 551
    invoke-static {v4, v0}, Lp79/x;->CH(Ljava/lang/String;I)Ljava/lang/String;

    .line 552
    .line 553
    .line 554
    move-result-object v0

    .line 555
    invoke-static {v0}, Lp79/x;->FJ(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    .line 556
    .line 557
    .line 558
    move-result-object v0

    .line 559
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 560
    .line 561
    .line 562
    move-result-object v3

    .line 563
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 564
    .line 565
    .line 566
    move-result v9

    .line 567
    const/4 v0, 0x0

    .line 568
    :goto_b
    move-object v6, v3

    .line 569
    if-ge v0, v9, :cond_27

    .line 570
    .line 571
    invoke-virtual {v3, v0}, Ljava/lang/String;->charAt(I)C

    .line 572
    .line 573
    .line 574
    move-result v1

    .line 575
    invoke-virtual {v3, v8}, Ljava/lang/String;->charAt(I)C

    .line 576
    .line 577
    .line 578
    move-result v6

    .line 579
    if-ne v1, v6, :cond_26

    .line 580
    .line 581
    add-int/2addr v0, v10

    .line 582
    goto :goto_b

    .line 583
    :cond_26
    invoke-virtual {v3, v8, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 584
    .line 585
    .line 586
    move-result-object v6

    .line 587
    :cond_27
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 588
    .line 589
    .line 590
    move-result v0

    .line 591
    if-lt v0, v15, :cond_28

    .line 592
    .line 593
    const-string v0, "`~"

    .line 594
    .line 595
    invoke-virtual {v6, v8}, Ljava/lang/String;->charAt(I)C

    .line 596
    .line 597
    .line 598
    move-result v1

    .line 599
    invoke-static {v0, v1}, Lp79/x;->CG(Ljava/lang/CharSequence;C)Z

    .line 600
    .line 601
    .line 602
    move-result v0

    .line 603
    if-eqz v0, :cond_28

    .line 604
    .line 605
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 606
    .line 607
    .line 608
    move-result v0

    .line 609
    invoke-static {v3, v0}, Lp79/x;->CH(Ljava/lang/String;I)Ljava/lang/String;

    .line 610
    .line 611
    .line 612
    move-result-object v0

    .line 613
    invoke-static {v6, v15}, Lp79/x;->F8(Ljava/lang/String;I)Ljava/lang/String;

    .line 614
    .line 615
    .line 616
    move-result-object v1

    .line 617
    invoke-static {v0, v1, v8}, Lp79/x;->CF(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    .line 618
    .line 619
    .line 620
    move-result v0

    .line 621
    const/4 v14, 0x1

    .line 622
    if-eqz v0, :cond_29

    .line 623
    .line 624
    :cond_28
    const/4 v14, 0x0

    .line 625
    :cond_29
    if-nez v14, :cond_2a

    .line 626
    .line 627
    sget-object v0, Ll25/b7;->C:Ljava/util/Set;

    .line 628
    .line 629
    invoke-interface {v0, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 630
    .line 631
    .line 632
    move-result v0

    .line 633
    const/4 v3, 0x0

    .line 634
    if-eqz v0, :cond_2e

    .line 635
    .line 636
    :cond_2a
    const/4 v3, 0x0

    .line 637
    const/4 v9, 0x0

    .line 638
    :goto_c
    invoke-virtual {v13}, Ljava/lang/String;->length()I

    .line 639
    .line 640
    .line 641
    move-result v0

    .line 642
    if-ge v3, v0, :cond_2c

    .line 643
    .line 644
    invoke-virtual {v13, v3}, Ljava/lang/String;->charAt(I)C

    .line 645
    .line 646
    .line 647
    move-result v0

    .line 648
    const/16 v1, 0x3e

    .line 649
    .line 650
    if-ne v0, v1, :cond_2b

    .line 651
    .line 652
    add-int/2addr v9, v10

    .line 653
    :cond_2b
    add-int/2addr v3, v10

    .line 654
    goto :goto_c

    .line 655
    :cond_2c
    if-nez v14, :cond_2d

    .line 656
    .line 657
    const/4 v6, 0x0

    .line 658
    :cond_2d
    new-instance v3, Lb24/b;

    .line 659
    .line 660
    invoke-direct {v3, v7, v9, v6}, Lb24/b;-><init>(IILjava/lang/String;)V

    .line 661
    .line 662
    .line 663
    :cond_2e
    :goto_d
    invoke-static {v10, v7, v4}, Lz7/d;->D(IILjava/lang/String;)I

    .line 664
    .line 665
    .line 666
    move-result v7

    .line 667
    goto/16 :goto_3

    .line 668
    .line 669
    :cond_2f
    if-eqz v3, :cond_30

    .line 670
    .line 671
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 672
    .line 673
    .line 674
    move-result v0

    .line 675
    invoke-static {v3, v5, v12, v0}, Ll25/b7;->B(Lb24/b;Ljava/lang/String;[ZI)V

    .line 676
    .line 677
    .line 678
    :cond_30
    sget-object v15, Ll25/cj;->B:Ll25/cj;

    .line 679
    .line 680
    new-instance v0, Lf15/bm;

    .line 681
    .line 682
    const/16 v1, 0xe

    .line 683
    .line 684
    invoke-direct {v0, v12, v1}, Lf15/bm;-><init>([ZB)V

    .line 685
    .line 686
    .line 687
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 688
    .line 689
    .line 690
    move-result v1

    .line 691
    const/16 v3, 0x3e8

    .line 692
    .line 693
    if-ge v1, v3, :cond_32

    .line 694
    .line 695
    :cond_31
    const/16 v18, 0x0

    .line 696
    .line 697
    goto/16 :goto_1e

    .line 698
    .line 699
    :cond_32
    new-instance v3, Ll25/ch;

    .line 700
    .line 701
    invoke-direct {v3, v5, v2, v0}, Ll25/ch;-><init>(Ljava/lang/String;ILf15/bm;)V

    .line 702
    .line 703
    .line 704
    iget-object v0, v3, Ll25/ch;->M:Ljava/util/ArrayList;

    .line 705
    .line 706
    iget-object v1, v3, Ll25/ch;->N:Ljava/util/ArrayList;

    .line 707
    .line 708
    move-object/from16 v20, v1

    .line 709
    .line 710
    iget-object v1, v3, Ll25/ch;->P:Ljava/util/ArrayList;

    .line 711
    .line 712
    move-object/from16 v21, v1

    .line 713
    .line 714
    iget-object v9, v3, Ll25/ch;->L:Ljava/util/ArrayList;

    .line 715
    .line 716
    iget v7, v3, Ll25/ch;->F:I

    .line 717
    .line 718
    new-instance v6, Ll25/cf;

    .line 719
    .line 720
    invoke-direct {v6, v8, v7}, Ll25/cf;-><init>(II)V

    .line 721
    .line 722
    .line 723
    new-instance v24, Ljava/util/ArrayList;

    .line 724
    .line 725
    invoke-direct/range {v24 .. v24}, Ljava/util/ArrayList;-><init>()V

    .line 726
    .line 727
    .line 728
    const/4 v12, 0x0

    .line 729
    :goto_e
    if-ge v12, v7, :cond_41

    .line 730
    .line 731
    add-int/lit8 v4, v12, 0x1

    .line 732
    .line 733
    const/16 v1, 0x10

    .line 734
    .line 735
    invoke-virtual {v3, v12, v1}, Ll25/ch;->B(II)Z

    .line 736
    .line 737
    .line 738
    move-result v1

    .line 739
    const/16 v14, 0x101

    .line 740
    .line 741
    if-eqz v1, :cond_34

    .line 742
    .line 743
    :goto_f
    if-ge v4, v7, :cond_33

    .line 744
    .line 745
    const/16 v1, 0x38

    .line 746
    .line 747
    invoke-virtual {v3, v4, v1}, Ll25/ch;->B(II)Z

    .line 748
    .line 749
    .line 750
    move-result v1

    .line 751
    if-eqz v1, :cond_33

    .line 752
    .line 753
    add-int/2addr v4, v10

    .line 754
    goto :goto_f

    .line 755
    :cond_33
    if-ge v4, v7, :cond_40

    .line 756
    .line 757
    invoke-virtual {v3, v4, v14}, Ll25/ch;->B(II)Z

    .line 758
    .line 759
    .line 760
    move-result v1

    .line 761
    if-nez v1, :cond_40

    .line 762
    .line 763
    new-instance v1, Ll25/cc;

    .line 764
    .line 765
    invoke-direct {v1, v4, v4}, Ll25/cc;-><init>(II)V

    .line 766
    .line 767
    .line 768
    move-object/from16 v2, v21

    .line 769
    .line 770
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 771
    .line 772
    .line 773
    goto :goto_12

    .line 774
    :cond_34
    invoke-virtual {v3, v12, v14}, Ll25/ch;->B(II)Z

    .line 775
    .line 776
    .line 777
    move-result v16

    .line 778
    const/4 v2, 0x0

    .line 779
    const/4 v13, 0x0

    .line 780
    const/16 v18, 0x0

    .line 781
    .line 782
    if-eqz v16, :cond_40

    .line 783
    .line 784
    move v4, v12

    .line 785
    :goto_10
    if-ge v4, v7, :cond_3a

    .line 786
    .line 787
    invoke-virtual {v3, v4, v14}, Ll25/ch;->B(II)Z

    .line 788
    .line 789
    .line 790
    move-result v16

    .line 791
    if-eqz v16, :cond_3a

    .line 792
    .line 793
    if-nez v18, :cond_35

    .line 794
    .line 795
    invoke-virtual {v3, v4, v10}, Ll25/ch;->B(II)Z

    .line 796
    .line 797
    .line 798
    move-result v16

    .line 799
    const/16 v18, 0x0

    .line 800
    .line 801
    if-eqz v16, :cond_36

    .line 802
    .line 803
    :cond_35
    const/16 v18, 0x1

    .line 804
    .line 805
    :cond_36
    const/4 v1, 0x2

    .line 806
    invoke-virtual {v3, v4, v1}, Ll25/ch;->B(II)Z

    .line 807
    .line 808
    .line 809
    move-result v16

    .line 810
    if-eqz v16, :cond_39

    .line 811
    .line 812
    if-nez v13, :cond_37

    .line 813
    .line 814
    const/4 v13, 0x0

    .line 815
    if-le v4, v12, :cond_38

    .line 816
    .line 817
    add-int/lit8 v2, v4, -0x1

    .line 818
    .line 819
    invoke-virtual {v3, v2, v1}, Ll25/ch;->B(II)Z

    .line 820
    .line 821
    .line 822
    move-result v2

    .line 823
    if-eqz v2, :cond_38

    .line 824
    .line 825
    :cond_37
    const/4 v13, 0x1

    .line 826
    :cond_38
    const/4 v2, 0x1

    .line 827
    :cond_39
    add-int/2addr v4, v10

    .line 828
    goto :goto_10

    .line 829
    :cond_3a
    invoke-static {v3, v12}, Ll25/cj;->L(Ll25/ch;I)I

    .line 830
    .line 831
    .line 832
    move-result v16

    .line 833
    if-lez v12, :cond_3c

    .line 834
    .line 835
    if-ge v4, v7, :cond_3c

    .line 836
    .line 837
    if-nez v18, :cond_3b

    .line 838
    .line 839
    and-int/lit8 v1, v16, 0x10

    .line 840
    .line 841
    if-eqz v1, :cond_3c

    .line 842
    .line 843
    :cond_3b
    const/4 v1, 0x1

    .line 844
    goto :goto_11

    .line 845
    :cond_3c
    const/4 v1, 0x0

    .line 846
    :goto_11
    if-eqz v1, :cond_3d

    .line 847
    .line 848
    if-eqz v13, :cond_3d

    .line 849
    .line 850
    iput v12, v6, Ll25/cf;->C:I

    .line 851
    .line 852
    invoke-virtual {v9, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 853
    .line 854
    .line 855
    new-instance v6, Ll25/cf;

    .line 856
    .line 857
    invoke-direct {v6, v4, v7}, Ll25/cf;-><init>(II)V

    .line 858
    .line 859
    .line 860
    new-instance v1, Ll25/cc;

    .line 861
    .line 862
    invoke-direct {v1, v12, v4}, Ll25/cc;-><init>(II)V

    .line 863
    .line 864
    .line 865
    move-object/from16 v2, v24

    .line 866
    .line 867
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 868
    .line 869
    .line 870
    goto :goto_12

    .line 871
    :cond_3d
    if-eqz v1, :cond_40

    .line 872
    .line 873
    if-eqz v2, :cond_3e

    .line 874
    .line 875
    iget v1, v6, Ll25/cf;->D:I

    .line 876
    .line 877
    add-int/2addr v1, v10

    .line 878
    iput v1, v6, Ll25/cf;->D:I

    .line 879
    .line 880
    :cond_3e
    new-instance v1, Ll25/cd;

    .line 881
    .line 882
    const/4 v13, 0x1

    .line 883
    if-nez v16, :cond_3f

    .line 884
    .line 885
    const/4 v13, 0x0

    .line 886
    :cond_3f
    invoke-direct {v1, v12, v4, v2, v13}, Ll25/cd;-><init>(IIZZ)V

    .line 887
    .line 888
    .line 889
    move-object/from16 v2, v20

    .line 890
    .line 891
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 892
    .line 893
    .line 894
    :cond_40
    :goto_12
    move v12, v4

    .line 895
    goto/16 :goto_e

    .line 896
    .line 897
    :cond_41
    invoke-virtual {v9, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 898
    .line 899
    .line 900
    invoke-virtual/range {v24 .. v24}, Ljava/util/ArrayList;->size()I

    .line 901
    .line 902
    .line 903
    move-result v16

    .line 904
    const/4 v6, 0x0

    .line 905
    const/4 v12, 0x0

    .line 906
    :goto_13
    move/from16 v1, v16

    .line 907
    .line 908
    if-ge v12, v1, :cond_4a

    .line 909
    .line 910
    move-object/from16 v1, v24

    .line 911
    .line 912
    invoke-virtual {v1, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 913
    .line 914
    .line 915
    move-result-object v4

    .line 916
    add-int/2addr v12, v10

    .line 917
    add-int/lit8 v18, v6, 0x1

    .line 918
    .line 919
    if-ltz v6, :cond_49

    .line 920
    .line 921
    check-cast v4, Ll25/cc;

    .line 922
    .line 923
    new-instance v1, Ll25/cb;

    .line 924
    .line 925
    iget v2, v4, Ll25/cc;->B:I

    .line 926
    .line 927
    iget v4, v4, Ll25/cc;->C:I

    .line 928
    .line 929
    move/from16 v22, v4

    .line 930
    .line 931
    invoke-virtual {v9, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 932
    .line 933
    .line 934
    move-result-object v4

    .line 935
    check-cast v4, Ll25/cf;

    .line 936
    .line 937
    add-int/lit8 v13, v6, -0x1

    .line 938
    .line 939
    invoke-static {v9, v13}, Lp52/b2;->C4(Ljava/util/List;I)Ljava/lang/Object;

    .line 940
    .line 941
    .line 942
    move-result-object v23

    .line 943
    check-cast v23, Ll25/cf;

    .line 944
    .line 945
    iget v13, v4, Ll25/cf;->C:I

    .line 946
    .line 947
    sub-int/2addr v13, v10

    .line 948
    const/16 v14, 0x40

    .line 949
    .line 950
    invoke-virtual {v3, v13, v14}, Ll25/ch;->B(II)Z

    .line 951
    .line 952
    .line 953
    move-result v13

    .line 954
    if-eqz v13, :cond_43

    .line 955
    .line 956
    :cond_42
    const/4 v13, 0x1

    .line 957
    goto :goto_14

    .line 958
    :cond_43
    if-eqz v23, :cond_44

    .line 959
    .line 960
    move-object/from16 v13, v23

    .line 961
    .line 962
    invoke-static {v3, v13}, Ll25/cj;->K(Ll25/ch;Ll25/cf;)Z

    .line 963
    .line 964
    .line 965
    move-result v13

    .line 966
    if-eqz v13, :cond_44

    .line 967
    .line 968
    invoke-static {v3, v4}, Ll25/cj;->K(Ll25/ch;Ll25/cf;)Z

    .line 969
    .line 970
    .line 971
    move-result v13

    .line 972
    const/16 v23, 0x1

    .line 973
    .line 974
    if-nez v13, :cond_45

    .line 975
    .line 976
    :cond_44
    const/16 v23, 0x0

    .line 977
    .line 978
    :cond_45
    iget v13, v4, Ll25/cf;->D:I

    .line 979
    .line 980
    if-ne v13, v10, :cond_46

    .line 981
    .line 982
    iget v13, v4, Ll25/cf;->C:I

    .line 983
    .line 984
    iget v4, v4, Ll25/cf;->B:I

    .line 985
    .line 986
    sub-int v4, v13, v4

    .line 987
    .line 988
    const/16 v14, 0x78

    .line 989
    .line 990
    if-gt v4, v14, :cond_46

    .line 991
    .line 992
    invoke-static {v3, v13}, Ll25/cj;->L(Ll25/ch;I)I

    .line 993
    .line 994
    .line 995
    move-result v4

    .line 996
    if-nez v4, :cond_46

    .line 997
    .line 998
    if-eqz v23, :cond_42

    .line 999
    .line 1000
    :cond_46
    const/4 v13, 0x0

    .line 1001
    :goto_14
    invoke-virtual {v9, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1002
    .line 1003
    .line 1004
    move-result-object v4

    .line 1005
    check-cast v4, Ll25/cf;

    .line 1006
    .line 1007
    invoke-static {v3, v4}, Ll25/cj;->K(Ll25/ch;Ll25/cf;)Z

    .line 1008
    .line 1009
    .line 1010
    move-result v4

    .line 1011
    if-eqz v4, :cond_47

    .line 1012
    .line 1013
    move/from16 v4, v18

    .line 1014
    .line 1015
    invoke-virtual {v9, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1016
    .line 1017
    .line 1018
    move-result-object v4

    .line 1019
    check-cast v4, Ll25/cf;

    .line 1020
    .line 1021
    invoke-static {v3, v4}, Ll25/cj;->K(Ll25/ch;Ll25/cf;)Z

    .line 1022
    .line 1023
    .line 1024
    move-result v4

    .line 1025
    const/4 v6, 0x1

    .line 1026
    if-nez v4, :cond_48

    .line 1027
    .line 1028
    :cond_47
    const/4 v6, 0x0

    .line 1029
    :cond_48
    move/from16 v4, v22

    .line 1030
    .line 1031
    invoke-direct {v1, v2, v4, v13, v6}, Ll25/cb;-><init>(IIZZ)V

    .line 1032
    .line 1033
    .line 1034
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1035
    .line 1036
    .line 1037
    move/from16 v6, v18

    .line 1038
    .line 1039
    goto/16 :goto_13

    .line 1040
    .line 1041
    :cond_49
    invoke-static {}, Lp52/v;->B3()V

    .line 1042
    .line 1043
    .line 1044
    throw v8

    .line 1045
    :cond_4a
    iget v1, v3, Ll25/ch;->F:I

    .line 1046
    .line 1047
    const/16 v2, 0x3e8

    .line 1048
    .line 1049
    if-lt v1, v2, :cond_31

    .line 1050
    .line 1051
    invoke-static {v15, v3, v8, v1}, Ll25/cj;->B(Ll25/cj;Ll25/ch;II)Z

    .line 1052
    .line 1053
    .line 1054
    move-result v1

    .line 1055
    if-nez v1, :cond_31

    .line 1056
    .line 1057
    new-instance v18, Ljava/util/ArrayList;

    .line 1058
    .line 1059
    invoke-direct/range {v18 .. v18}, Ljava/util/ArrayList;-><init>()V

    .line 1060
    .line 1061
    .line 1062
    const/4 v6, 0x0

    .line 1063
    :goto_15
    if-ge v6, v7, :cond_65

    .line 1064
    .line 1065
    invoke-virtual/range {v18 .. v18}, Ljava/util/ArrayList;->size()I

    .line 1066
    .line 1067
    .line 1068
    move-result v1

    .line 1069
    sget-object v2, Ll25/cj;->C:Ljava/util/List;

    .line 1070
    .line 1071
    invoke-static {v2}, Lp52/v;->R(Ljava/util/List;)I

    .line 1072
    .line 1073
    .line 1074
    move-result v4

    .line 1075
    invoke-static {v1, v4}, Ljava/lang/Math;->min(II)I

    .line 1076
    .line 1077
    .line 1078
    move-result v1

    .line 1079
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1080
    .line 1081
    .line 1082
    move-result-object v4

    .line 1083
    check-cast v4, Ll25/cg;

    .line 1084
    .line 1085
    new-instance v22, Lb05/cc;

    .line 1086
    .line 1087
    iget-short v1, v4, Ll25/cg;->C:S

    .line 1088
    .line 1089
    iget v2, v3, Ll25/ch;->C:I

    .line 1090
    .line 1091
    const/16 v13, 0x4b0

    .line 1092
    .line 1093
    invoke-static {v1, v2, v13, v6}, Lt6/b8;->J(IIII)I

    .line 1094
    .line 1095
    .line 1096
    move-result v24

    .line 1097
    iget-short v1, v4, Ll25/cg;->B:S

    .line 1098
    .line 1099
    invoke-static {v1, v2, v13, v6}, Lt6/b8;->J(IIII)I

    .line 1100
    .line 1101
    .line 1102
    move-result v12

    .line 1103
    iget-short v1, v4, Ll25/cg;->D:S

    .line 1104
    .line 1105
    invoke-static {v1, v2, v13, v6}, Lt6/b8;->J(IIII)I

    .line 1106
    .line 1107
    .line 1108
    move-result v2

    .line 1109
    move-object/from16 v1, v22

    .line 1110
    .line 1111
    move/from16 v13, v24

    .line 1112
    .line 1113
    invoke-direct {v1, v13, v12, v2}, Lb05/cc;-><init>(III)V

    .line 1114
    .line 1115
    .line 1116
    invoke-static {v0, v12, v2}, Ll25/cj;->D(Ljava/util/List;II)Ljava/util/List;

    .line 1117
    .line 1118
    .line 1119
    move-result-object v1

    .line 1120
    add-int/lit8 v4, v12, -0x1

    .line 1121
    .line 1122
    invoke-static {v0, v13, v4}, Ll25/cj;->D(Ljava/util/List;II)Ljava/util/List;

    .line 1123
    .line 1124
    .line 1125
    move-result-object v4

    .line 1126
    new-instance v16, Lp52/bp;

    .line 1127
    .line 1128
    move-object/from16 v13, v16

    .line 1129
    .line 1130
    invoke-direct {v13, v4, v8}, Lp52/bp;-><init>(Ljava/lang/Object;B)V

    .line 1131
    .line 1132
    .line 1133
    invoke-static {v13, v1}, Lp52/b2;->CZ(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 1134
    .line 1135
    .line 1136
    move-result-object v14

    .line 1137
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1138
    .line 1139
    .line 1140
    move-result-object v23

    .line 1141
    :cond_4b
    invoke-interface/range {v23 .. v23}, Ljava/util/Iterator;->hasNext()Z

    .line 1142
    .line 1143
    .line 1144
    move-result v1

    .line 1145
    const/4 v4, 0x0

    .line 1146
    if-eqz v1, :cond_4c

    .line 1147
    .line 1148
    invoke-interface/range {v23 .. v23}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1149
    .line 1150
    .line 1151
    move-result-object v4

    .line 1152
    move-object v1, v4

    .line 1153
    check-cast v1, Ll25/cb;

    .line 1154
    .line 1155
    iget-boolean v13, v1, Ll25/cb;->D:Z

    .line 1156
    .line 1157
    if-nez v13, :cond_4b

    .line 1158
    .line 1159
    iget-boolean v13, v1, Ll25/cb;->F:Z

    .line 1160
    .line 1161
    if-nez v13, :cond_4b

    .line 1162
    .line 1163
    invoke-virtual {v15, v3, v6, v1}, Ll25/cj;->H(Ll25/ch;ILl25/cc;)Z

    .line 1164
    .line 1165
    .line 1166
    move-result v1

    .line 1167
    if-eqz v1, :cond_4b

    .line 1168
    .line 1169
    :cond_4c
    check-cast v4, Ll25/cb;

    .line 1170
    .line 1171
    if-nez v4, :cond_61

    .line 1172
    .line 1173
    const/4 v4, 0x0

    .line 1174
    if-gt v7, v2, :cond_4d

    .line 1175
    .line 1176
    iget-object v1, v3, Ll25/ch;->J:[I

    .line 1177
    .line 1178
    aget v13, v1, v7

    .line 1179
    .line 1180
    aget v1, v1, v6

    .line 1181
    .line 1182
    if-le v13, v1, :cond_4d

    .line 1183
    .line 1184
    iget v1, v3, Ll25/ch;->F:I

    .line 1185
    .line 1186
    invoke-static {v15, v3, v6, v1}, Ll25/cj;->B(Ll25/cj;Ll25/ch;II)Z

    .line 1187
    .line 1188
    .line 1189
    move-result v1

    .line 1190
    if-nez v1, :cond_4d

    .line 1191
    .line 1192
    new-instance v4, Ll25/cc;

    .line 1193
    .line 1194
    invoke-direct {v4, v7, v7}, Ll25/cc;-><init>(II)V

    .line 1195
    .line 1196
    .line 1197
    :cond_4d
    if-nez v4, :cond_61

    .line 1198
    .line 1199
    invoke-virtual/range {v16 .. v16}, Lp52/bp;->iterator()Ljava/util/Iterator;

    .line 1200
    .line 1201
    .line 1202
    move-result-object v16

    .line 1203
    :cond_4e
    move-object/from16 v1, v16

    .line 1204
    .line 1205
    check-cast v1, Lp52/bm;

    .line 1206
    .line 1207
    iget-object v4, v1, Lp52/bm;->CG:Ljava/util/ListIterator;

    .line 1208
    .line 1209
    invoke-interface {v4}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 1210
    .line 1211
    .line 1212
    move-result v13

    .line 1213
    const/4 v4, 0x0

    .line 1214
    if-eqz v13, :cond_4f

    .line 1215
    .line 1216
    iget-object v1, v1, Lp52/bm;->CG:Ljava/util/ListIterator;

    .line 1217
    .line 1218
    invoke-interface {v1}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 1219
    .line 1220
    .line 1221
    move-result-object v4

    .line 1222
    move-object v1, v4

    .line 1223
    check-cast v1, Ll25/cb;

    .line 1224
    .line 1225
    iget-boolean v13, v1, Ll25/cb;->D:Z

    .line 1226
    .line 1227
    if-nez v13, :cond_4e

    .line 1228
    .line 1229
    iget-boolean v13, v1, Ll25/cb;->F:Z

    .line 1230
    .line 1231
    if-nez v13, :cond_4e

    .line 1232
    .line 1233
    invoke-virtual {v15, v3, v6, v1}, Ll25/cj;->H(Ll25/ch;ILl25/cc;)Z

    .line 1234
    .line 1235
    .line 1236
    move-result v1

    .line 1237
    if-eqz v1, :cond_4e

    .line 1238
    .line 1239
    :cond_4f
    check-cast v4, Ll25/cb;

    .line 1240
    .line 1241
    if-nez v4, :cond_61

    .line 1242
    .line 1243
    new-instance v13, Ljava/util/ArrayList;

    .line 1244
    .line 1245
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 1246
    .line 1247
    .line 1248
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 1249
    .line 1250
    .line 1251
    move-result v16

    .line 1252
    const/4 v4, 0x0

    .line 1253
    :cond_50
    :goto_16
    move/from16 v1, v16

    .line 1254
    .line 1255
    if-ge v4, v1, :cond_51

    .line 1256
    .line 1257
    invoke-virtual {v14, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1258
    .line 1259
    .line 1260
    move-result-object v23

    .line 1261
    add-int/2addr v4, v10

    .line 1262
    move-object/from16 v25, v23

    .line 1263
    .line 1264
    check-cast v25, Ll25/cb;

    .line 1265
    .line 1266
    move-object/from16 v1, v25

    .line 1267
    .line 1268
    iget-boolean v1, v1, Ll25/cb;->F:Z

    .line 1269
    .line 1270
    if-eqz v1, :cond_50

    .line 1271
    .line 1272
    move-object/from16 v1, v25

    .line 1273
    .line 1274
    iget-boolean v1, v1, Ll25/cb;->D:Z

    .line 1275
    .line 1276
    if-nez v1, :cond_50

    .line 1277
    .line 1278
    move-object/from16 v1, v23

    .line 1279
    .line 1280
    invoke-virtual {v13, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1281
    .line 1282
    .line 1283
    goto :goto_16

    .line 1284
    :cond_51
    invoke-static {v3, v6, v12, v13}, Ll25/cj;->J(Ll25/ch;IILjava/util/ArrayList;)Ll25/cc;

    .line 1285
    .line 1286
    .line 1287
    move-result-object v4

    .line 1288
    if-nez v4, :cond_61

    .line 1289
    .line 1290
    new-instance v13, Ljava/util/ArrayList;

    .line 1291
    .line 1292
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 1293
    .line 1294
    .line 1295
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 1296
    .line 1297
    .line 1298
    move-result v16

    .line 1299
    const/4 v4, 0x0

    .line 1300
    :cond_52
    :goto_17
    move/from16 v1, v16

    .line 1301
    .line 1302
    if-ge v4, v1, :cond_53

    .line 1303
    .line 1304
    invoke-virtual {v14, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1305
    .line 1306
    .line 1307
    move-result-object v23

    .line 1308
    add-int/2addr v4, v10

    .line 1309
    move-object/from16 v25, v23

    .line 1310
    .line 1311
    check-cast v25, Ll25/cb;

    .line 1312
    .line 1313
    move-object/from16 v1, v25

    .line 1314
    .line 1315
    iget-boolean v1, v1, Ll25/cb;->D:Z

    .line 1316
    .line 1317
    if-eqz v1, :cond_52

    .line 1318
    .line 1319
    move-object/from16 v1, v25

    .line 1320
    .line 1321
    iget-boolean v1, v1, Ll25/cb;->F:Z

    .line 1322
    .line 1323
    if-nez v1, :cond_52

    .line 1324
    .line 1325
    move-object/from16 v1, v23

    .line 1326
    .line 1327
    invoke-virtual {v13, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1328
    .line 1329
    .line 1330
    goto :goto_17

    .line 1331
    :cond_53
    invoke-static {v3, v6, v12, v13}, Ll25/cj;->J(Ll25/ch;IILjava/util/ArrayList;)Ll25/cc;

    .line 1332
    .line 1333
    .line 1334
    move-result-object v4

    .line 1335
    if-nez v4, :cond_61

    .line 1336
    .line 1337
    new-instance v13, Ljava/util/ArrayList;

    .line 1338
    .line 1339
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 1340
    .line 1341
    .line 1342
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 1343
    .line 1344
    .line 1345
    move-result v16

    .line 1346
    const/4 v4, 0x0

    .line 1347
    :cond_54
    :goto_18
    move/from16 v1, v16

    .line 1348
    .line 1349
    if-ge v4, v1, :cond_55

    .line 1350
    .line 1351
    invoke-virtual {v14, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1352
    .line 1353
    .line 1354
    move-result-object v23

    .line 1355
    add-int/2addr v4, v10

    .line 1356
    move-object/from16 v25, v23

    .line 1357
    .line 1358
    check-cast v25, Ll25/cb;

    .line 1359
    .line 1360
    move-object/from16 v1, v25

    .line 1361
    .line 1362
    iget-boolean v1, v1, Ll25/cb;->D:Z

    .line 1363
    .line 1364
    if-eqz v1, :cond_54

    .line 1365
    .line 1366
    move-object/from16 v1, v25

    .line 1367
    .line 1368
    iget-boolean v1, v1, Ll25/cb;->F:Z

    .line 1369
    .line 1370
    if-eqz v1, :cond_54

    .line 1371
    .line 1372
    move-object/from16 v1, v23

    .line 1373
    .line 1374
    invoke-virtual {v13, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1375
    .line 1376
    .line 1377
    goto :goto_18

    .line 1378
    :cond_55
    invoke-static {v3, v6, v12, v13}, Ll25/cj;->J(Ll25/ch;IILjava/util/ArrayList;)Ll25/cc;

    .line 1379
    .line 1380
    .line 1381
    move-result-object v4

    .line 1382
    if-nez v4, :cond_61

    .line 1383
    .line 1384
    new-instance v23, Ljava/util/ArrayList;

    .line 1385
    .line 1386
    invoke-direct/range {v23 .. v23}, Ljava/util/ArrayList;-><init>()V

    .line 1387
    .line 1388
    .line 1389
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 1390
    .line 1391
    .line 1392
    move-result v14

    .line 1393
    add-int/lit8 v13, v24, 0x1

    .line 1394
    .line 1395
    const/4 v4, 0x0

    .line 1396
    :goto_19
    if-ge v4, v14, :cond_57

    .line 1397
    .line 1398
    add-int v16, v4, v14

    .line 1399
    .line 1400
    ushr-int/lit8 v16, v16, 0x1

    .line 1401
    .line 1402
    move/from16 v1, v16

    .line 1403
    .line 1404
    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1405
    .line 1406
    .line 1407
    move-result-object v1

    .line 1408
    check-cast v1, Ll25/cf;

    .line 1409
    .line 1410
    iget v1, v1, Ll25/cf;->C:I

    .line 1411
    .line 1412
    if-ge v1, v13, :cond_56

    .line 1413
    .line 1414
    add-int/lit8 v4, v16, 0x1

    .line 1415
    .line 1416
    goto :goto_19

    .line 1417
    :cond_56
    move/from16 v14, v16

    .line 1418
    .line 1419
    goto :goto_19

    .line 1420
    :cond_57
    :goto_1a
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 1421
    .line 1422
    .line 1423
    move-result v1

    .line 1424
    move-object/from16 v13, v23

    .line 1425
    .line 1426
    if-ge v4, v1, :cond_58

    .line 1427
    .line 1428
    invoke-virtual {v9, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1429
    .line 1430
    .line 1431
    move-result-object v1

    .line 1432
    check-cast v1, Ll25/cf;

    .line 1433
    .line 1434
    iget v1, v1, Ll25/cf;->B:I

    .line 1435
    .line 1436
    if-ge v1, v2, :cond_58

    .line 1437
    .line 1438
    add-int/lit8 v1, v4, 0x1

    .line 1439
    .line 1440
    invoke-virtual {v9, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1441
    .line 1442
    .line 1443
    move-result-object v4

    .line 1444
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1445
    .line 1446
    .line 1447
    move v4, v1

    .line 1448
    goto :goto_1a

    .line 1449
    :cond_58
    new-instance v1, Li50/cs;

    .line 1450
    .line 1451
    move-object/from16 v14, v22

    .line 1452
    .line 1453
    const/16 v4, 0x1a

    .line 1454
    .line 1455
    invoke-direct {v1, v14, v4}, Li50/cs;-><init>(Ljava/lang/Object;B)V

    .line 1456
    .line 1457
    .line 1458
    invoke-static {v13, v1}, Lp52/b2;->DD(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 1459
    .line 1460
    .line 1461
    move-result-object v1

    .line 1462
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1463
    .line 1464
    .line 1465
    move-result-object v22

    .line 1466
    :cond_59
    invoke-interface/range {v22 .. v22}, Ljava/util/Iterator;->hasNext()Z

    .line 1467
    .line 1468
    .line 1469
    move-result v1

    .line 1470
    const/4 v4, 0x0

    .line 1471
    if-eqz v1, :cond_61

    .line 1472
    .line 1473
    invoke-interface/range {v22 .. v22}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1474
    .line 1475
    .line 1476
    move-result-object v1

    .line 1477
    check-cast v1, Ll25/cf;

    .line 1478
    .line 1479
    iget v4, v1, Ll25/cf;->B:I

    .line 1480
    .line 1481
    add-int/2addr v4, v10

    .line 1482
    move/from16 v13, v24

    .line 1483
    .line 1484
    invoke-static {v13, v4}, Ljava/lang/Math;->max(II)I

    .line 1485
    .line 1486
    .line 1487
    move-result v13

    .line 1488
    iget v1, v1, Ll25/cf;->C:I

    .line 1489
    .line 1490
    sub-int/2addr v1, v10

    .line 1491
    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    .line 1492
    .line 1493
    .line 1494
    move-result v14

    .line 1495
    move-object/from16 v1, v20

    .line 1496
    .line 1497
    invoke-static {v1, v13, v14}, Ll25/cj;->D(Ljava/util/List;II)Ljava/util/List;

    .line 1498
    .line 1499
    .line 1500
    move-result-object v16

    .line 1501
    new-instance v4, Ljava/util/ArrayList;

    .line 1502
    .line 1503
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 1504
    .line 1505
    .line 1506
    invoke-interface/range {v16 .. v16}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1507
    .line 1508
    .line 1509
    move-result-object v23

    .line 1510
    :cond_5a
    :goto_1b
    invoke-interface/range {v23 .. v23}, Ljava/util/Iterator;->hasNext()Z

    .line 1511
    .line 1512
    .line 1513
    move-result v1

    .line 1514
    if-eqz v1, :cond_5b

    .line 1515
    .line 1516
    invoke-interface/range {v23 .. v23}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1517
    .line 1518
    .line 1519
    move-result-object v25

    .line 1520
    move-object/from16 v1, v25

    .line 1521
    .line 1522
    check-cast v1, Ll25/cd;

    .line 1523
    .line 1524
    iget-boolean v1, v1, Ll25/cd;->F:Z

    .line 1525
    .line 1526
    if-eqz v1, :cond_5a

    .line 1527
    .line 1528
    move-object/from16 v1, v25

    .line 1529
    .line 1530
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1531
    .line 1532
    .line 1533
    goto :goto_1b

    .line 1534
    :cond_5b
    move-object/from16 v1, v21

    .line 1535
    .line 1536
    invoke-static {v1, v13, v14}, Ll25/cj;->D(Ljava/util/List;II)Ljava/util/List;

    .line 1537
    .line 1538
    .line 1539
    move-result-object v1

    .line 1540
    invoke-static {v4, v1}, Lp52/b2;->CZ(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 1541
    .line 1542
    .line 1543
    move-result-object v13

    .line 1544
    new-instance v4, Ljava/util/ArrayList;

    .line 1545
    .line 1546
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 1547
    .line 1548
    .line 1549
    invoke-interface/range {v16 .. v16}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1550
    .line 1551
    .line 1552
    move-result-object v23

    .line 1553
    :cond_5c
    :goto_1c
    invoke-interface/range {v23 .. v23}, Ljava/util/Iterator;->hasNext()Z

    .line 1554
    .line 1555
    .line 1556
    move-result v1

    .line 1557
    if-eqz v1, :cond_5d

    .line 1558
    .line 1559
    invoke-interface/range {v23 .. v23}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1560
    .line 1561
    .line 1562
    move-result-object v1

    .line 1563
    move-object v14, v1

    .line 1564
    check-cast v14, Ll25/cd;

    .line 1565
    .line 1566
    iget-boolean v14, v14, Ll25/cd;->D:Z

    .line 1567
    .line 1568
    if-eqz v14, :cond_5c

    .line 1569
    .line 1570
    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1571
    .line 1572
    .line 1573
    goto :goto_1c

    .line 1574
    :cond_5d
    invoke-static {v3, v6, v12, v4}, Ll25/cj;->J(Ll25/ch;IILjava/util/ArrayList;)Ll25/cc;

    .line 1575
    .line 1576
    .line 1577
    move-result-object v4

    .line 1578
    if-nez v4, :cond_60

    .line 1579
    .line 1580
    invoke-static {v3, v6, v12, v13}, Ll25/cj;->J(Ll25/ch;IILjava/util/ArrayList;)Ll25/cc;

    .line 1581
    .line 1582
    .line 1583
    move-result-object v4

    .line 1584
    if-nez v4, :cond_60

    .line 1585
    .line 1586
    invoke-static/range {v16 .. v16}, Lc68/p;->S(Ljava/util/List;)Ljava/util/Iterator;

    .line 1587
    .line 1588
    .line 1589
    move-result-object v16

    .line 1590
    :cond_5e
    move-object/from16 v1, v16

    .line 1591
    .line 1592
    check-cast v1, Lp52/bm;

    .line 1593
    .line 1594
    iget-object v4, v1, Lp52/bm;->CG:Ljava/util/ListIterator;

    .line 1595
    .line 1596
    invoke-interface {v4}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 1597
    .line 1598
    .line 1599
    move-result v13

    .line 1600
    const/4 v4, 0x0

    .line 1601
    if-eqz v13, :cond_5f

    .line 1602
    .line 1603
    iget-object v1, v1, Lp52/bm;->CG:Ljava/util/ListIterator;

    .line 1604
    .line 1605
    invoke-interface {v1}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 1606
    .line 1607
    .line 1608
    move-result-object v4

    .line 1609
    move-object v1, v4

    .line 1610
    check-cast v1, Ll25/cd;

    .line 1611
    .line 1612
    invoke-virtual {v15, v3, v6, v1}, Ll25/cj;->H(Ll25/ch;ILl25/cc;)Z

    .line 1613
    .line 1614
    .line 1615
    move-result v1

    .line 1616
    if-eqz v1, :cond_5e

    .line 1617
    .line 1618
    :cond_5f
    check-cast v4, Ll25/cc;

    .line 1619
    .line 1620
    :cond_60
    if-eqz v4, :cond_59

    .line 1621
    .line 1622
    :cond_61
    if-eqz v4, :cond_31

    .line 1623
    .line 1624
    iget v12, v4, Ll25/cc;->B:I

    .line 1625
    .line 1626
    iget v4, v4, Ll25/cc;->C:I

    .line 1627
    .line 1628
    if-le v12, v6, :cond_31

    .line 1629
    .line 1630
    iget v1, v3, Ll25/ch;->R:I

    .line 1631
    .line 1632
    if-ltz v1, :cond_31

    .line 1633
    .line 1634
    const/4 v13, 0x1

    .line 1635
    if-ge v4, v7, :cond_62

    .line 1636
    .line 1637
    const/4 v13, 0x0

    .line 1638
    :cond_62
    new-instance v14, Ll25/c9;

    .line 1639
    .line 1640
    if-eqz v13, :cond_63

    .line 1641
    .line 1642
    iget-object v1, v3, Ll25/ch;->G:[I

    .line 1643
    .line 1644
    aget v1, v1, v6

    .line 1645
    .line 1646
    invoke-virtual {v5, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 1647
    .line 1648
    .line 1649
    move-result-object v1

    .line 1650
    goto :goto_1d

    .line 1651
    :cond_63
    invoke-virtual {v3, v6, v12}, Ll25/ch;->C(II)Ljava/lang/String;

    .line 1652
    .line 1653
    .line 1654
    move-result-object v1

    .line 1655
    :goto_1d
    move-object/from16 v2, v17

    .line 1656
    .line 1657
    if-nez v13, :cond_64

    .line 1658
    .line 1659
    invoke-virtual {v3, v12, v4}, Ll25/ch;->C(II)Ljava/lang/String;

    .line 1660
    .line 1661
    .line 1662
    move-result-object v2

    .line 1663
    :cond_64
    invoke-direct {v14, v1, v2}, Ll25/c9;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 1664
    .line 1665
    .line 1666
    move-object/from16 v1, v18

    .line 1667
    .line 1668
    invoke-virtual {v1, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1669
    .line 1670
    .line 1671
    move v6, v4

    .line 1672
    goto/16 :goto_15

    .line 1673
    .line 1674
    :cond_65
    :goto_1e
    const/4 v3, 0x0

    .line 1675
    if-eqz v18, :cond_67

    .line 1676
    .line 1677
    new-instance v3, Ljava/util/ArrayList;

    .line 1678
    .line 1679
    move-object/from16 v0, v18

    .line 1680
    .line 1681
    invoke-direct {v3, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 1682
    .line 1683
    .line 1684
    invoke-static/range {v18 .. v18}, Lp52/v;->R(Ljava/util/List;)I

    .line 1685
    .line 1686
    .line 1687
    move-result v7

    .line 1688
    const/4 v4, 0x1

    .line 1689
    if-gt v10, v7, :cond_67

    .line 1690
    .line 1691
    :goto_1f
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1692
    .line 1693
    .line 1694
    move-result-object v0

    .line 1695
    check-cast v0, Ll25/c9;

    .line 1696
    .line 1697
    iget-object v6, v0, Ll25/c9;->B:Ljava/lang/String;

    .line 1698
    .line 1699
    const/4 v5, 0x0

    .line 1700
    :goto_20
    sget-object v0, Ll25/b7;->B:Lp79/v;

    .line 1701
    .line 1702
    invoke-virtual {v0, v6, v5}, Lp79/v;->F(Ljava/lang/CharSequence;I)Lp79/s;

    .line 1703
    .line 1704
    .line 1705
    move-result-object v0

    .line 1706
    if-eqz v0, :cond_66

    .line 1707
    .line 1708
    invoke-virtual {v0}, Lp79/s;->getValue()Ljava/lang/String;

    .line 1709
    .line 1710
    .line 1711
    move-result-object v0

    .line 1712
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 1713
    .line 1714
    .line 1715
    move-result v0

    .line 1716
    add-int/2addr v5, v0

    .line 1717
    goto :goto_20

    .line 1718
    :cond_66
    add-int/lit8 v9, v4, -0x1

    .line 1719
    .line 1720
    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1721
    .line 1722
    .line 1723
    move-result-object v0

    .line 1724
    check-cast v0, Ll25/c9;

    .line 1725
    .line 1726
    iget-object v1, v0, Ll25/c9;->C:Ljava/lang/String;

    .line 1727
    .line 1728
    invoke-static {v6, v5}, Lp79/x;->F8(Ljava/lang/String;I)Ljava/lang/String;

    .line 1729
    .line 1730
    .line 1731
    move-result-object v2

    .line 1732
    invoke-static {v1, v2}, Le8/l;->B8(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 1733
    .line 1734
    .line 1735
    move-result-object v1

    .line 1736
    iget-object v0, v0, Ll25/c9;->B:Ljava/lang/String;

    .line 1737
    .line 1738
    new-instance v2, Ll25/c9;

    .line 1739
    .line 1740
    invoke-direct {v2, v0, v1}, Ll25/c9;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 1741
    .line 1742
    .line 1743
    invoke-virtual {v3, v9, v2}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 1744
    .line 1745
    .line 1746
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1747
    .line 1748
    .line 1749
    move-result-object v0

    .line 1750
    check-cast v0, Ll25/c9;

    .line 1751
    .line 1752
    invoke-static {v6, v5}, Lp79/x;->CH(Ljava/lang/String;I)Ljava/lang/String;

    .line 1753
    .line 1754
    .line 1755
    move-result-object v1

    .line 1756
    iget-object v2, v0, Ll25/c9;->C:Ljava/lang/String;

    .line 1757
    .line 1758
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1759
    .line 1760
    .line 1761
    new-instance v0, Ll25/c9;

    .line 1762
    .line 1763
    invoke-direct {v0, v1, v2}, Ll25/c9;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 1764
    .line 1765
    .line 1766
    invoke-virtual {v3, v4, v0}, Ljava/util/ArrayList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 1767
    .line 1768
    .line 1769
    if-eq v4, v7, :cond_67

    .line 1770
    .line 1771
    add-int/2addr v4, v10

    .line 1772
    goto :goto_1f

    .line 1773
    :cond_67
    if-eqz v3, :cond_6f

    .line 1774
    .line 1775
    invoke-static {v3, v10}, Lp52/b2;->BT(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 1776
    .line 1777
    .line 1778
    move-result-object v0

    .line 1779
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 1780
    .line 1781
    .line 1782
    move-result v1

    .line 1783
    if-nez v1, :cond_70

    .line 1784
    .line 1785
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1786
    .line 1787
    .line 1788
    move-result-object v16

    .line 1789
    :cond_68
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 1790
    .line 1791
    .line 1792
    move-result v0

    .line 1793
    if-eqz v0, :cond_70

    .line 1794
    .line 1795
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1796
    .line 1797
    .line 1798
    move-result-object v0

    .line 1799
    check-cast v0, Ll25/c9;

    .line 1800
    .line 1801
    sget-object v1, Ll25/cj;->B:Ll25/cj;

    .line 1802
    .line 1803
    iget-object v4, v0, Ll25/c9;->B:Ljava/lang/String;

    .line 1804
    .line 1805
    const/4 v5, 0x0

    .line 1806
    const/16 v17, 0x12c

    .line 1807
    .line 1808
    :goto_21
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 1809
    .line 1810
    .line 1811
    move-result v0

    .line 1812
    if-ge v5, v0, :cond_6e

    .line 1813
    .line 1814
    invoke-virtual {v4, v5}, Ljava/lang/String;->charAt(I)C

    .line 1815
    .line 1816
    .line 1817
    move-result v0

    .line 1818
    invoke-static {v0}, Ljava/lang/Character;->isHighSurrogate(C)Z

    .line 1819
    .line 1820
    .line 1821
    move-result v0

    .line 1822
    if-eqz v0, :cond_69

    .line 1823
    .line 1824
    add-int/lit8 v0, v5, 0x1

    .line 1825
    .line 1826
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 1827
    .line 1828
    .line 1829
    move-result v1

    .line 1830
    if-ge v0, v1, :cond_69

    .line 1831
    .line 1832
    invoke-virtual {v4, v0}, Ljava/lang/String;->charAt(I)C

    .line 1833
    .line 1834
    .line 1835
    move-result v0

    .line 1836
    invoke-static {v0}, Ljava/lang/Character;->isLowSurrogate(C)Z

    .line 1837
    .line 1838
    .line 1839
    move-result v0

    .line 1840
    const/4 v1, 0x1

    .line 1841
    if-nez v0, :cond_6a

    .line 1842
    .line 1843
    :cond_69
    const/4 v1, 0x0

    .line 1844
    :cond_6a
    const/4 v6, 0x2

    .line 1845
    if-nez v1, :cond_6b

    .line 1846
    .line 1847
    const/4 v6, 0x1

    .line 1848
    :cond_6b
    add-int/2addr v6, v5

    .line 1849
    if-eqz v1, :cond_6c

    .line 1850
    .line 1851
    add-int/lit8 v0, v5, 0x1

    .line 1852
    .line 1853
    invoke-virtual {v4, v0}, Ljava/lang/String;->charAt(I)C

    .line 1854
    .line 1855
    .line 1856
    :cond_6c
    add-int/lit8 v0, v17, -0x1

    .line 1857
    .line 1858
    if-nez v17, :cond_6d

    .line 1859
    .line 1860
    invoke-virtual {v4, v8, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 1861
    .line 1862
    .line 1863
    move-result-object v4

    .line 1864
    goto :goto_22

    .line 1865
    :cond_6d
    move v5, v6

    .line 1866
    move/from16 v17, v0

    .line 1867
    .line 1868
    goto :goto_21

    .line 1869
    :cond_6e
    :goto_22
    invoke-static {v4}, Ll25/cj;->C(Ljava/lang/String;)Z

    .line 1870
    .line 1871
    .line 1872
    move-result v0

    .line 1873
    if-eqz v0, :cond_68

    .line 1874
    .line 1875
    :cond_6f
    const/4 v3, 0x0

    .line 1876
    :cond_70
    :goto_23
    new-instance v4, Ll25/ck;

    .line 1877
    .line 1878
    if-nez v3, :cond_71

    .line 1879
    .line 1880
    const/4 v11, 0x3

    .line 1881
    :cond_71
    invoke-direct {v4, v11, v3}, Ll25/ck;-><init>(ILjava/util/List;)V

    .line 1882
    .line 1883
    .line 1884
    :goto_24
    iget-object v12, v4, Ll25/ck;->C:Ljava/util/List;

    .line 1885
    .line 1886
    move-object/from16 v6, v26

    .line 1887
    .line 1888
    iget-boolean v0, v6, Ll09/gb;->F:Z

    .line 1889
    .line 1890
    move-object/from16 v2, p0

    .line 1891
    .line 1892
    if-eqz v0, :cond_72

    .line 1893
    .line 1894
    iget-object v0, v2, Lcom/anthropic/voice/internal/readaloud/h;->Q:Le89/rf;

    .line 1895
    .line 1896
    iget-object v0, v0, Le89/rf;->CF:Lp69/g;

    .line 1897
    .line 1898
    const/4 v3, 0x1

    .line 1899
    if-nez v0, :cond_73

    .line 1900
    .line 1901
    :cond_72
    const/4 v3, 0x0

    .line 1902
    :cond_73
    iget v4, v4, Ll25/ck;->B:I

    .line 1903
    .line 1904
    move-object/from16 v7, p1

    .line 1905
    .line 1906
    if-nez v12, :cond_74

    .line 1907
    .line 1908
    new-instance v0, Ll25/cw;

    .line 1909
    .line 1910
    invoke-direct {v0, v4, v8, v8}, Ll25/cw;-><init>(IILjava/lang/Boolean;)V

    .line 1911
    .line 1912
    .line 1913
    iput-object v0, v7, Ll25/dk;->K1:Ll25/cw;

    .line 1914
    .line 1915
    return-object v8

    .line 1916
    :cond_74
    new-instance v9, Ll25/cw;

    .line 1917
    .line 1918
    invoke-interface {v12}, Ljava/util/List;->size()I

    .line 1919
    .line 1920
    .line 1921
    move-result v0

    .line 1922
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 1923
    .line 1924
    .line 1925
    move-result-object v1

    .line 1926
    invoke-direct {v9, v4, v0, v1}, Ll25/cw;-><init>(IILjava/lang/Boolean;)V

    .line 1927
    .line 1928
    .line 1929
    invoke-interface {v12, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 1930
    .line 1931
    .line 1932
    move-result-object v0

    .line 1933
    check-cast v0, Ll25/c9;

    .line 1934
    .line 1935
    iget-object v0, v0, Ll25/c9;->B:Ljava/lang/String;

    .line 1936
    .line 1937
    invoke-static {v0}, Lj77/fg;->B7(Ljava/lang/String;)I

    .line 1938
    .line 1939
    .line 1940
    move-result v0

    .line 1941
    iput v0, v9, Ll25/cw;->K0:I

    .line 1942
    .line 1943
    new-instance v13, Ll25/b1;

    .line 1944
    .line 1945
    if-eqz v3, :cond_76

    .line 1946
    .line 1947
    iget-object v0, v2, Lcom/anthropic/voice/internal/readaloud/h;->Q:Le89/rf;

    .line 1948
    .line 1949
    new-instance v14, Ll19/rw;

    .line 1950
    .line 1951
    invoke-direct {v14, v2, v9}, Ll19/rw;-><init>(Lcom/anthropic/voice/internal/readaloud/h;Ll25/cw;)V

    .line 1952
    .line 1953
    .line 1954
    :try_start_0
    iget-object v3, v0, Le89/rf;->CF:Lp69/g;

    .line 1955
    .line 1956
    if-eqz v3, :cond_75

    .line 1957
    .line 1958
    new-instance v0, Ll19/rw;

    .line 1959
    .line 1960
    const/4 v1, 0x6

    .line 1961
    invoke-direct {v0, v14, v1}, Ll19/rw;-><init>(Ljava/lang/Object;B)V

    .line 1962
    .line 1963
    .line 1964
    invoke-interface {v3, v0}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1965
    .line 1966
    .line 1967
    move-result-object v3

    .line 1968
    check-cast v3, Ll09/dz;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 1969
    .line 1970
    goto :goto_25

    .line 1971
    :catchall_0
    move-exception v0

    .line 1972
    const-string v1, "A hook or a setting of the app\'s threw in a reading"

    .line 1973
    .line 1974
    const/4 v2, 0x0

    .line 1975
    const/4 v3, 0x0

    .line 1976
    const/4 v4, 0x0

    .line 1977
    const/16 v5, 0x7c

    .line 1978
    .line 1979
    invoke-static/range {v0 .. v5}, Lj77/f5;->C5(Ljava/lang/Throwable;Ljava/lang/String;ILjava/util/Map;Ljava/util/List;I)V

    .line 1980
    .line 1981
    .line 1982
    :cond_75
    const/4 v3, 0x0

    .line 1983
    :goto_25
    if-nez v3, :cond_77

    .line 1984
    .line 1985
    new-instance v3, Ld94/p;

    .line 1986
    .line 1987
    invoke-direct {v3, v10}, Ld94/p;-><init>(B)V

    .line 1988
    .line 1989
    .line 1990
    invoke-virtual {v14, v8}, Ll19/rw;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 1991
    .line 1992
    .line 1993
    goto :goto_26

    .line 1994
    :cond_76
    new-instance v3, Ld94/p;

    .line 1995
    .line 1996
    invoke-direct {v3, v10}, Ld94/p;-><init>(B)V

    .line 1997
    .line 1998
    .line 1999
    :cond_77
    :goto_26
    new-instance v0, Ll19/xs;

    .line 2000
    .line 2001
    const/16 v1, 0x16

    .line 2002
    .line 2003
    invoke-direct {v0, v1}, Ll19/xs;-><init>(B)V

    .line 2004
    .line 2005
    .line 2006
    invoke-direct {v13, v3, v0}, Ll25/b1;-><init>(Ll09/dz;Ll19/xs;)V

    .line 2007
    .line 2008
    .line 2009
    iput-object v9, v7, Ll25/dk;->K1:Ll25/cw;

    .line 2010
    .line 2011
    iput-object v13, v7, Ll25/dk;->K4:Ll25/b1;

    .line 2012
    .line 2013
    move-object/from16 v0, v19

    .line 2014
    .line 2015
    iput-object v0, v7, Ll25/dk;->K5:Ljava/lang/String;

    .line 2016
    .line 2017
    new-instance v0, Lj83/s6;

    .line 2018
    .line 2019
    invoke-direct {v0, v12, v6, v13, v9}, Lj83/s6;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 2020
    .line 2021
    .line 2022
    return-object v0
.end method

.method public final R(Ll25/dk;JLl23/l;)Ljava/lang/Object;
    .locals 13

    .line 1
    sget-object v11, Lp51/b2;->B:Lp51/b2;

    .line 2
    .line 3
    move-object/from16 v2, p4

    .line 4
    .line 5
    iget-object v3, v2, Ll23/l;->CJ:Ljava/lang/Object;

    .line 6
    .line 7
    sget-object v10, Lp59/b;->CF:Lp59/b;

    .line 8
    .line 9
    iget-byte v0, v2, Ll23/l;->CK:B

    .line 10
    .line 11
    const/4 v8, 0x1

    .line 12
    const/4 v12, 0x0

    .line 13
    if-eqz v0, :cond_1

    .line 14
    .line 15
    if-eq v0, v8, :cond_0

    .line 16
    .line 17
    iget-object p1, v2, Ll23/l;->CL:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast p1, Ll25/dk;

    .line 20
    .line 21
    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    .line 23
    .line 24
    goto/16 :goto_2

    .line 25
    .line 26
    :catchall_0
    move-exception v0

    .line 27
    goto/16 :goto_3

    .line 28
    .line 29
    :cond_0
    iget-wide v4, v2, Ll23/l;->CH:J

    .line 30
    .line 31
    iget-wide p2, v2, Ll23/l;->CG:J

    .line 32
    .line 33
    iget-object v6, v2, Ll23/l;->CM:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v6, Lq00/d;

    .line 36
    .line 37
    iget-object p1, v2, Ll23/l;->CL:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast p1, Ll25/dk;

    .line 40
    .line 41
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    iget-object v0, p1, Ll25/dk;->CM:Lp80/j;

    .line 49
    .line 50
    if-eqz v0, :cond_6

    .line 51
    .line 52
    iget-wide v4, v0, Lp80/j;->CF:J

    .line 53
    .line 54
    const-wide/16 v0, 0x0

    .line 55
    .line 56
    cmp-long v0, p2, v0

    .line 57
    .line 58
    if-lez v0, :cond_6

    .line 59
    .line 60
    invoke-virtual {p1}, Ll25/dk;->H7()Ljava/lang/Exception;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    if-nez v0, :cond_2

    .line 65
    .line 66
    invoke-virtual {p1}, Ll25/dk;->H6()Z

    .line 67
    .line 68
    .line 69
    move-result v0

    .line 70
    if-eqz v0, :cond_6

    .line 71
    .line 72
    :cond_2
    iget-object v6, p0, Lcom/anthropic/voice/internal/readaloud/h;->B5:Lq00/d;

    .line 73
    .line 74
    iput-object p1, v2, Ll23/l;->CL:Ljava/lang/Object;

    .line 75
    .line 76
    iput-object v6, v2, Ll23/l;->CM:Ljava/lang/Object;

    .line 77
    .line 78
    iput-wide p2, v2, Ll23/l;->CG:J

    .line 79
    .line 80
    iput-wide v4, v2, Ll23/l;->CH:J

    .line 81
    .line 82
    iput-byte v8, v2, Ll23/l;->CK:B

    .line 83
    .line 84
    invoke-virtual {v6, v12, v2}, Lq00/d;->B(Ljava/lang/Object;Lp58/f;)Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    if-eq v0, v10, :cond_4

    .line 89
    .line 90
    :goto_0
    :try_start_1
    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/h;->BC:Ll25/dk;

    .line 91
    .line 92
    const/4 v1, 0x0

    .line 93
    const/4 v9, 0x3

    .line 94
    if-ne v0, p1, :cond_3

    .line 95
    .line 96
    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/h;->B6:Ll17/d;

    .line 97
    .line 98
    if-eqz v0, :cond_3

    .line 99
    .line 100
    iget-object v0, v0, Ll17/d;->B:Landroid/media/AudioTrack;

    .line 101
    .line 102
    invoke-virtual {v0}, Landroid/media/AudioTrack;->getPlayState()I

    .line 103
    .line 104
    .line 105
    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 106
    if-ne v0, v9, :cond_3

    .line 107
    .line 108
    const/4 v1, 0x1

    .line 109
    goto :goto_1

    .line 110
    :catchall_1
    move-exception v0

    .line 111
    goto :goto_4

    .line 112
    :cond_3
    :goto_1
    invoke-interface {v6, v12}, Lq00/b;->S(Ljava/lang/Object;)V

    .line 113
    .line 114
    .line 115
    if-eqz v1, :cond_6

    .line 116
    .line 117
    iget-object v0, p1, Ll25/dk;->KP:Ll35/c1;

    .line 118
    .line 119
    if-nez v0, :cond_6

    .line 120
    .line 121
    iput-boolean v8, p1, Ll25/dk;->JX:Z

    .line 122
    .line 123
    :try_start_2
    new-instance v0, Ll25/ds;

    .line 124
    .line 125
    invoke-direct {v0, p0, p1, v12}, Ll25/ds;-><init>(Lcom/anthropic/voice/internal/readaloud/h;Ll25/dk;B)V

    .line 126
    .line 127
    .line 128
    iget-object v1, p1, Ll25/dk;->CK:Ll33/b;

    .line 129
    .line 130
    iget-char v3, v1, Ll33/b;->CG:C

    .line 131
    .line 132
    new-instance v6, Ll19/rw;

    .line 133
    .line 134
    const/16 v1, 0x9

    .line 135
    .line 136
    invoke-direct {v6, p1, v1}, Ll19/rw;-><init>(Ljava/lang/Object;B)V

    .line 137
    .line 138
    .line 139
    new-instance v7, Ll25/ds;

    .line 140
    .line 141
    invoke-direct {v7, p0, p1, v8}, Ll25/ds;-><init>(Lcom/anthropic/voice/internal/readaloud/h;Ll25/dk;B)V

    .line 142
    .line 143
    .line 144
    new-instance v8, Lh92/b5;

    .line 145
    .line 146
    invoke-direct {v8, p1, v12, v9}, Lh92/b5;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 147
    .line 148
    .line 149
    iput-object p1, v2, Ll23/l;->CL:Ljava/lang/Object;

    .line 150
    .line 151
    iput-object v12, v2, Ll23/l;->CM:Ljava/lang/Object;

    .line 152
    .line 153
    iput-wide p2, v2, Ll23/l;->CG:J

    .line 154
    .line 155
    iput-wide v4, v2, Ll23/l;->CH:J

    .line 156
    .line 157
    const/4 v1, 0x2

    .line 158
    iput-byte v1, v2, Ll23/l;->CK:B

    .line 159
    .line 160
    sget v1, Ll25/fh;->F:I

    .line 161
    .line 162
    new-instance v9, Ll25/fg;

    .line 163
    .line 164
    invoke-direct {v9, v2}, Lp60/d;-><init>(Lp58/f;)V

    .line 165
    .line 166
    .line 167
    move-wide v1, p2

    .line 168
    invoke-static/range {v0 .. v9}, Ll25/fh;->B(Ll25/ds;JIJLl19/rw;Ll25/ds;Lh92/b5;Ll25/fg;)Ljava/lang/Object;

    .line 169
    .line 170
    .line 171
    move-result-object v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 172
    if-ne v3, v10, :cond_5

    .line 173
    .line 174
    :cond_4
    return-object v10

    .line 175
    :cond_5
    :goto_2
    :try_start_3
    check-cast v3, Ll25/bh;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 176
    .line 177
    iput-boolean v12, p1, Ll25/dk;->JX:Z

    .line 178
    .line 179
    instance-of v0, v3, Ll25/bb;

    .line 180
    .line 181
    if-eqz v0, :cond_6

    .line 182
    .line 183
    iget-object p0, p0, Lcom/anthropic/voice/internal/readaloud/h;->H:Lk07/fk;

    .line 184
    .line 185
    sget-wide v0, Ll25/fh;->D:J

    .line 186
    .line 187
    sget-object v2, Lp80/m;->CK:Lp80/m;

    .line 188
    .line 189
    invoke-static {v0, v1, v2}, Lp80/j;->B6(JLp80/m;)J

    .line 190
    .line 191
    .line 192
    move-result-wide v0

    .line 193
    iget-object v2, p1, Ll25/dk;->CK:Ll33/b;

    .line 194
    .line 195
    iget-object v4, v2, Ll33/b;->CF:Ljava/lang/String;

    .line 196
    .line 197
    new-instance v3, Ljava/lang/StringBuilder;

    .line 198
    .line 199
    const-string v2, "read-aloud: the audio track had not played out within "

    .line 200
    .line 201
    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    invoke-virtual {v3, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 205
    .line 206
    .line 207
    const-string v0, " s of the last write and was torn down (output_format "

    .line 208
    .line 209
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 213
    .line 214
    .line 215
    const-string v0, ")"

    .line 216
    .line 217
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 218
    .line 219
    .line 220
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 221
    .line 222
    .line 223
    move-result-object v0

    .line 224
    const-string v1, "read_aloud_play_out_capped"

    .line 225
    .line 226
    invoke-virtual {p0, v1, v0}, Lk07/fk;->BS(Ljava/lang/String;Ljava/lang/String;)V

    .line 227
    .line 228
    .line 229
    return-object v11

    .line 230
    :catchall_2
    move-exception v0

    .line 231
    :goto_3
    iput-boolean v12, p1, Ll25/dk;->JX:Z

    .line 232
    .line 233
    throw v0

    .line 234
    :goto_4
    invoke-interface {v6, v12}, Lq00/b;->S(Ljava/lang/Object;)V

    .line 235
    .line 236
    .line 237
    throw v0

    .line 238
    :cond_6
    return-object v11
.end method

.method public final S(Ll25/dt;)Ljava/lang/Object;
    .locals 3

    iget-object v0, p1, Ll25/dt;->CH:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p1, Ll25/dt;->CK:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v2, p1, Ll25/dt;->CG:Lq00/d;

    goto :goto_0

    :cond_0
    iget-object v2, p0, Lcom/anthropic/voice/internal/readaloud/h;->B5:Lq00/d;

    iput-object v2, p1, Ll25/dt;->CG:Lq00/d;

    const/4 v0, 0x1

    iput-boolean v0, p1, Ll25/dt;->CK:Z

    invoke-virtual {v2, v1, p1}, Lq00/d;->B(Ljava/lang/Object;Lp58/f;)Ljava/lang/Object;

    move-result-object p1

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne p1, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    :try_start_0
    iget-object p0, p0, Lcom/anthropic/voice/internal/readaloud/h;->B6:Ll17/d;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    invoke-interface {v2, v1}, Lq00/b;->S(Ljava/lang/Object;)V

    const/4 v2, 0x0

    if-eqz p0, :cond_3

    :try_start_1
    iget-object v0, p0, Ll17/d;->B:Landroid/media/AudioTrack;

    invoke-virtual {v0}, Landroid/media/AudioTrack;->getPlaybackHeadPosition()I

    move-result v0

    new-instance v2, Ljava/lang/Integer;

    invoke-direct {v2, v0}, Ljava/lang/Integer;-><init>(I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    new-instance v2, Lp51/l;

    invoke-direct {v2, v0}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    :goto_1
    instance-of v0, v2, Lp51/l;

    if-eqz v0, :cond_2

    const/4 v2, 0x0

    :cond_2
    check-cast v2, Ljava/lang/Integer;

    :cond_3
    return-object v2

    :catchall_1
    move-exception v0

    invoke-interface {v2, v1}, Lq00/b;->S(Ljava/lang/Object;)V

    throw v0
.end method

.method public final T(Lj83/s6;Ll25/dk;Lh43/bv;Lf15/dz;Lh34/kj;Ll19/rw;)Ll25/cv;
    .locals 9

    .line 1
    iget-object v0, p2, Ll25/dk;->CK:Ll33/b;

    .line 2
    .line 3
    iget-char v0, v0, Ll33/b;->CG:C

    .line 4
    .line 5
    mul-int/lit8 v5, v0, 0x2

    .line 6
    .line 7
    new-instance v0, Lcom/anthropic/voice/internal/readaloud/d;

    .line 8
    .line 9
    move-object v1, p3

    .line 10
    move-object v2, p0

    .line 11
    move-object v3, p2

    .line 12
    move-object v4, p6

    .line 13
    move-object v6, p5

    .line 14
    move-object v7, p4

    .line 15
    invoke-direct/range {v0 .. v7}, Lcom/anthropic/voice/internal/readaloud/d;-><init>(Lh43/bv;Lcom/anthropic/voice/internal/readaloud/h;Ll25/dk;Ll19/rw;ILh34/kj;Lf15/dz;)V

    .line 16
    .line 17
    .line 18
    new-instance v3, Ll25/cv;

    .line 19
    .line 20
    iget-object v4, p1, Lj83/s6;->CF:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v4, Ljava/util/List;

    .line 23
    .line 24
    iget-object v5, p1, Lj83/s6;->CG:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast v5, Ll09/gb;

    .line 27
    .line 28
    iget-object v6, p1, Lj83/s6;->CH:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v6, Ll25/b1;

    .line 31
    .line 32
    iget-object v7, p1, Lj83/s6;->CJ:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v7, Ll25/cw;

    .line 35
    .line 36
    new-instance p1, Ll25/cx;

    .line 37
    .line 38
    iget-object v1, p0, Lcom/anthropic/voice/internal/readaloud/h;->F:Ll28/n;

    .line 39
    .line 40
    invoke-direct {p1, v1}, Ll25/cx;-><init>(Ll28/n;)V

    .line 41
    .line 42
    .line 43
    sget-wide p2, Lcom/anthropic/voice/internal/readaloud/h;->C8:J

    .line 44
    .line 45
    sget-wide p4, Lcom/anthropic/voice/internal/readaloud/h;->C9:J

    .line 46
    .line 47
    iget-object p0, p0, Lcom/anthropic/voice/internal/readaloud/h;->P:Lk07/fk;

    .line 48
    .line 49
    move-object v8, v0

    .line 50
    invoke-direct/range {v3 .. v14}, Ll25/cv;-><init>(Ljava/util/List;Ll09/gb;Ll25/b1;Ll25/cw;Lcom/anthropic/voice/internal/readaloud/d;Lk07/fk;Ll25/cx;JJ)V

    .line 51
    .line 52
    .line 53
    return-object v3
.end method

.method public final V(Ll17/d;IIJLl25/dk;Lp69/k;Ll25/dv;)Ljava/lang/Object;
    .locals 20

    move-object/from16 v3, p6

    move/from16 v6, p2

    move/from16 v8, p3

    move-object/from16 v12, p7

    move-object/from16 v15, p1

    move-object/from16 v13, p8

    iget-object v1, v13, Ll25/dv;->K4:Ljava/lang/Object;

    sget-object v19, Lp59/b;->CF:Lp59/b;

    iget-byte v4, v13, Ll25/dv;->K6:B

    const-string v16, "AudioTrack.write returned "

    move-object/from16 v14, p0

    const/4 v0, 0x0

    const/4 v9, 0x1

    const/4 v11, 0x2

    if-eqz v4, :cond_3

    if-eq v4, v9, :cond_2

    iget v15, v13, Ll25/dv;->K2:I

    if-eq v4, v11, :cond_1

    iget v7, v13, Ll25/dv;->K1:I

    const/4 v2, 0x3

    if-eq v4, v2, :cond_0

    iget v10, v13, Ll25/dv;->K0:I

    iget v11, v13, Ll25/dv;->JZ:I

    iget-wide v2, v13, Ll25/dv;->K3:J

    move-wide/from16 p4, v2

    iget v8, v13, Ll25/dv;->JX:I

    iget v6, v13, Ll25/dv;->CP:I

    iget-object v2, v13, Ll25/dv;->CN:Lq00/d;

    move-object/from16 v18, v2

    iget-object v3, v13, Ll25/dv;->CM:Ljava/lang/Object;

    move-object/from16 v17, v3

    check-cast v17, Ljava/lang/Exception;

    iget-object v4, v13, Ll25/dv;->CL:Lp70/b7;

    iget-object v5, v13, Ll25/dv;->CK:Ljava/lang/Object;

    check-cast v5, Lp70/b5;

    iget-object v12, v13, Ll25/dv;->CH:Lp69/k;

    iget-object v3, v13, Ll25/dv;->CG:Ll25/dk;

    invoke-static {v1}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_8

    :cond_0
    iget v10, v13, Ll25/dv;->K0:I

    iget v11, v13, Ll25/dv;->JZ:I

    iget-wide v2, v13, Ll25/dv;->K3:J

    move-wide/from16 p4, v2

    iget v8, v13, Ll25/dv;->JX:I

    iget v6, v13, Ll25/dv;->CP:I

    iget-object v9, v13, Ll25/dv;->CM:Ljava/lang/Object;

    check-cast v9, Lq00/b;

    iget-object v4, v13, Ll25/dv;->CL:Lp70/b7;

    iget-object v5, v13, Ll25/dv;->CK:Ljava/lang/Object;

    check-cast v5, Lp70/b5;

    iget-object v12, v13, Ll25/dv;->CH:Lp69/k;

    iget-object v3, v13, Ll25/dv;->CG:Ll25/dk;

    :try_start_0
    invoke-static {v1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_4

    :catch_0
    move-exception v17

    goto/16 :goto_7

    :catch_1
    move-exception v16

    goto/16 :goto_c

    :cond_1
    iget v7, v13, Ll25/dv;->K1:I

    iget v10, v13, Ll25/dv;->K0:I

    iget v11, v13, Ll25/dv;->JZ:I

    iget-wide v2, v13, Ll25/dv;->K3:J

    move-wide/from16 p4, v2

    iget v8, v13, Ll25/dv;->JX:I

    iget v6, v13, Ll25/dv;->CP:I

    iget-object v5, v13, Ll25/dv;->CK:Ljava/lang/Object;

    check-cast v5, Lp70/b5;

    iget-object v12, v13, Ll25/dv;->CH:Lp69/k;

    iget-object v3, v13, Ll25/dv;->CG:Ll25/dk;

    invoke-static {v1}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_2
    iget v7, v13, Ll25/dv;->K1:I

    iget v10, v13, Ll25/dv;->K0:I

    iget v11, v13, Ll25/dv;->JZ:I

    iget-wide v2, v13, Ll25/dv;->K3:J

    move-wide/from16 p4, v2

    iget v8, v13, Ll25/dv;->JX:I

    iget v6, v13, Ll25/dv;->CP:I

    iget-object v4, v13, Ll25/dv;->CK:Ljava/lang/Object;

    check-cast v4, Lq00/b;

    iget-object v5, v13, Ll25/dv;->CJ:Lp70/b5;

    iget-object v12, v13, Ll25/dv;->CH:Lp69/k;

    iget-object v3, v13, Ll25/dv;->CG:Ll25/dk;

    iget-object v15, v13, Ll25/dv;->CF:Ll17/d;

    invoke-static {v1}, Lp51/j;->F(Ljava/lang/Object;)V

    goto :goto_0

    :cond_3
    invoke-static {v1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object v1, v15, Ll17/d;->B:Landroid/media/AudioTrack;

    invoke-virtual {v1}, Landroid/media/AudioTrack;->getPlayState()I

    move-result v10

    new-instance v5, Lp70/b5;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    const-wide/16 v1, 0x2

    div-long v1, p4, v1

    long-to-int v7, v1

    iget-object v4, v14, Lcom/anthropic/voice/internal/readaloud/h;->B5:Lq00/d;

    iput-object v15, v13, Ll25/dv;->CF:Ll17/d;

    iput-object v3, v13, Ll25/dv;->CG:Ll25/dk;

    iput-object v12, v13, Ll25/dv;->CH:Lp69/k;

    iput-object v5, v13, Ll25/dv;->CJ:Lp70/b5;

    iput-object v4, v13, Ll25/dv;->CK:Ljava/lang/Object;

    iput v6, v13, Ll25/dv;->CP:I

    iput v8, v13, Ll25/dv;->JX:I

    move-wide/from16 v1, p4

    iput-wide v1, v13, Ll25/dv;->K3:J

    iput v11, v13, Ll25/dv;->JZ:I

    iput v10, v13, Ll25/dv;->K0:I

    iput v7, v13, Ll25/dv;->K1:I

    iput-byte v9, v13, Ll25/dv;->K6:B

    invoke-virtual {v4, v0, v13}, Lq00/d;->B(Ljava/lang/Object;Lp58/f;)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v2, v19

    if-eq v1, v2, :cond_f

    :goto_0
    :try_start_1
    iget-object v1, v14, Lcom/anthropic/voice/internal/readaloud/h;->B6:Ll17/d;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    if-eq v1, v15, :cond_4

    invoke-interface {v4, v0}, Lq00/b;->S(Ljava/lang/Object;)V

    return-object v0

    :cond_4
    :try_start_2
    iget-object v1, v15, Ll17/d;->B:Landroid/media/AudioTrack;

    invoke-virtual {v1}, Landroid/media/AudioTrack;->getPlaybackHeadPosition()I

    move-result v1

    new-instance v9, Ljava/lang/Integer;

    invoke-direct {v9, v1}, Ljava/lang/Integer;-><init>(I)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v1

    :try_start_3
    new-instance v9, Lp51/l;

    invoke-direct {v9, v1}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    :goto_1
    new-instance v2, Ljava/lang/Integer;

    invoke-direct {v2, v8}, Ljava/lang/Integer;-><init>(I)V

    instance-of v1, v9, Lp51/l;

    if-eqz v1, :cond_5

    move-object v9, v2

    :cond_5
    check-cast v9, Ljava/lang/Number;

    invoke-virtual {v9}, Ljava/lang/Number;->intValue()I

    move-result v1

    move v2, v8

    if-lt v7, v8, :cond_6

    move v2, v7

    :cond_6
    invoke-static {v1, v8, v2}, Lp76/v;->K(III)I

    move-result v1

    iput v1, v5, Lp70/b5;->CF:I

    iget-wide v1, v3, Ll25/dk;->K9:J

    move-wide/from16 v17, v1

    iget v9, v5, Lp70/b5;->CF:I

    int-to-long v1, v9

    add-long v1, v17, v1

    iput-wide v1, v3, Ll25/dk;->K9:J

    iget-wide v1, v3, Ll25/dk;->KB:J

    move-wide/from16 v17, v1

    iget v9, v5, Lp70/b5;->CF:I

    sub-int v9, v7, v9

    if-gez v9, :cond_7

    const/4 v9, 0x0

    :cond_7
    int-to-long v1, v9

    add-long v1, v17, v1

    iput-wide v1, v3, Ll25/dk;->KB:J
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :try_start_4
    invoke-virtual {v15}, Ll17/d;->B()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :catchall_1
    :try_start_5
    iput-object v0, v14, Lcom/anthropic/voice/internal/readaloud/h;->B6:Ll17/d;

    const/4 v9, 0x5

    if-lez v11, :cond_8

    iget v1, v3, Ll25/dk;->KD:I

    const/4 v2, 0x0

    if-lt v1, v9, :cond_9

    goto :goto_2

    :catchall_2
    move-exception v1

    goto/16 :goto_d

    :cond_8
    :goto_2
    const/4 v2, 0x1

    :cond_9
    iput-boolean v2, v3, Ll25/dk;->KC:Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    invoke-interface {v4, v0}, Lq00/b;->S(Ljava/lang/Object;)V

    iget v1, v5, Lp70/b5;->CF:I

    sub-int v15, v7, v1

    if-gez v15, :cond_a

    const/4 v15, 0x0

    :cond_a
    if-lez v11, :cond_17

    iget v1, v3, Ll25/dk;->KD:I

    if-ge v1, v9, :cond_17

    new-instance v5, Lp70/b5;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    :cond_b
    iget v1, v5, Lp70/b5;->CF:I

    add-int/lit8 v1, v1, 0x1

    iput v1, v5, Lp70/b5;->CF:I

    int-to-long v1, v1

    const-wide/16 v17, 0xfa

    mul-long v17, v1, v17

    iput-object v0, v13, Ll25/dv;->CF:Ll17/d;

    iput-object v3, v13, Ll25/dv;->CG:Ll25/dk;

    iput-object v12, v13, Ll25/dv;->CH:Lp69/k;

    iput-object v0, v13, Ll25/dv;->CJ:Lp70/b5;

    iput-object v5, v13, Ll25/dv;->CK:Ljava/lang/Object;

    iput-object v0, v13, Ll25/dv;->CL:Lp70/b7;

    iput-object v0, v13, Ll25/dv;->CM:Ljava/lang/Object;

    iput-object v0, v13, Ll25/dv;->CN:Lq00/d;

    iput v6, v13, Ll25/dv;->CP:I

    iput v8, v13, Ll25/dv;->JX:I

    move-wide/from16 v1, p4

    iput-wide v1, v13, Ll25/dv;->K3:J

    iput v11, v13, Ll25/dv;->JZ:I

    iput v10, v13, Ll25/dv;->K0:I

    iput v7, v13, Ll25/dv;->K1:I

    iput v15, v13, Ll25/dv;->K2:I

    const/4 v1, 0x2

    iput-byte v1, v13, Ll25/dv;->K6:B

    move-wide/from16 v1, v17

    invoke-static {v1, v2, v13}, Lp90/b9;->V(JLp58/f;)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v2, v19

    if-eq v1, v2, :cond_f

    :goto_3
    iget-object v1, v14, Lcom/anthropic/voice/internal/readaloud/h;->BC:Ll25/dk;

    if-ne v1, v3, :cond_14

    new-instance v4, Lp70/b7;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    :try_start_6
    iget-object v9, v14, Lcom/anthropic/voice/internal/readaloud/h;->T:Ll07/c;
    :try_end_6
    .catch Ljava/util/concurrent/CancellationException; {:try_start_6 .. :try_end_6} :catch_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_b

    :try_start_7
    iget-object v1, v3, Ll25/dk;->CK:Ll33/b;

    iget-char v1, v1, Ll33/b;->CG:C
    :try_end_7
    .catch Ljava/util/concurrent/CancellationException; {:try_start_7 .. :try_end_7} :catch_6
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_7

    :try_start_8
    new-instance v2, Ljava/lang/Integer;

    invoke-direct {v2, v1}, Ljava/lang/Integer;-><init>(I)V
    :try_end_8
    .catch Ljava/util/concurrent/CancellationException; {:try_start_8 .. :try_end_8} :catch_6
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_a

    :try_start_9
    invoke-virtual {v9, v2}, Ll07/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    iput-object v1, v4, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v1, Ll17/d;
    :try_end_9
    .catch Ljava/util/concurrent/CancellationException; {:try_start_9 .. :try_end_9} :catch_6
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_8

    :try_start_a
    iget-object v1, v1, Ll17/d;->B:Landroid/media/AudioTrack;

    invoke-virtual {v1}, Landroid/media/AudioTrack;->getState()I

    move-result v1
    :try_end_a
    .catch Ljava/util/concurrent/CancellationException; {:try_start_a .. :try_end_a} :catch_6
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_a

    const/4 v2, 0x1

    if-ne v1, v2, :cond_e

    :try_start_b
    iget-object v9, v14, Lcom/anthropic/voice/internal/readaloud/h;->B5:Lq00/d;

    iput-object v0, v13, Ll25/dv;->CF:Ll17/d;

    iput-object v3, v13, Ll25/dv;->CG:Ll25/dk;

    iput-object v12, v13, Ll25/dv;->CH:Lp69/k;

    iput-object v0, v13, Ll25/dv;->CJ:Lp70/b5;

    iput-object v5, v13, Ll25/dv;->CK:Ljava/lang/Object;

    iput-object v4, v13, Ll25/dv;->CL:Lp70/b7;

    iput-object v9, v13, Ll25/dv;->CM:Ljava/lang/Object;

    iput v6, v13, Ll25/dv;->CP:I

    iput v8, v13, Ll25/dv;->JX:I

    move-wide/from16 v1, p4

    iput-wide v1, v13, Ll25/dv;->K3:J

    iput v11, v13, Ll25/dv;->JZ:I

    iput v10, v13, Ll25/dv;->K0:I

    iput v7, v13, Ll25/dv;->K1:I
    :try_end_b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_b .. :try_end_b} :catch_6
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_8

    :try_start_c
    iput v15, v13, Ll25/dv;->K2:I

    const/4 v1, 0x3

    iput-byte v1, v13, Ll25/dv;->K6:B
    :try_end_c
    .catch Ljava/util/concurrent/CancellationException; {:try_start_c .. :try_end_c} :catch_6
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_7

    :try_start_d
    invoke-virtual {v9, v0, v13}, Lq00/d;->B(Ljava/lang/Object;Lp58/f;)Ljava/lang/Object;

    move-result-object v1
    :try_end_d
    .catch Ljava/util/concurrent/CancellationException; {:try_start_d .. :try_end_d} :catch_6
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_5

    move-object/from16 v2, v19

    if-eq v1, v2, :cond_f

    :goto_4
    :try_start_e
    iget-object v1, v14, Lcom/anthropic/voice/internal/readaloud/h;->BC:Ll25/dk;
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    if-eq v1, v3, :cond_c

    :try_start_f
    iget-object v1, v4, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v1, Ll17/d;

    invoke-virtual {v1}, Ll17/d;->B()V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_3

    :catchall_3
    :try_start_10
    invoke-interface {v9, v0}, Lq00/b;->S(Ljava/lang/Object;)V
    :try_end_10
    .catch Ljava/util/concurrent/CancellationException; {:try_start_10 .. :try_end_10} :catch_1
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_2

    goto/16 :goto_a

    :catch_2
    move-exception v17

    goto :goto_7

    :cond_c
    :try_start_11
    iget-object v2, v4, Lp70/b7;->CF:Ljava/lang/Object;

    move-object v1, v2

    check-cast v1, Ll17/d;

    iput-object v1, v14, Lcom/anthropic/voice/internal/readaloud/h;->B6:Ll17/d;

    iget v1, v3, Ll25/dk;->KF:I

    add-int/lit8 v1, v1, 0x1

    iput v1, v3, Ll25/dk;->KF:I

    check-cast v2, Ll17/d;
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_5

    :try_start_12
    iget-object v1, v2, Ll17/d;->B:Landroid/media/AudioTrack;

    invoke-virtual {v1}, Landroid/media/AudioTrack;->play()V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_6

    :try_start_13
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/voice/internal/readaloud/h;->K()Z

    move-result v1
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_5

    if-eqz v1, :cond_d

    :try_start_14
    iget-object v1, v4, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v1, Ll17/d;

    iget-object v1, v1, Ll17/d;->B:Landroid/media/AudioTrack;

    invoke-virtual {v1}, Landroid/media/AudioTrack;->pause()V
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_4

    goto :goto_5

    :catchall_4
    move-exception v1

    goto :goto_6

    :cond_d
    :goto_5
    :try_start_15
    invoke-interface {v9, v0}, Lq00/b;->S(Ljava/lang/Object;)V
    :try_end_15
    .catch Ljava/util/concurrent/CancellationException; {:try_start_15 .. :try_end_15} :catch_1
    .catch Ljava/lang/Exception; {:try_start_15 .. :try_end_15} :catch_3

    iget v0, v3, Ll25/dk;->KD:I

    add-int/lit8 v0, v0, 0x1

    iput v0, v3, Ll25/dk;->KD:I

    iget v0, v5, Lp70/b5;->CF:I

    new-instance v1, Ljava/lang/Integer;

    invoke-direct {v1, v0}, Ljava/lang/Integer;-><init>(I)V

    new-instance v0, Ljava/lang/Integer;

    invoke-direct {v0, v6}, Ljava/lang/Integer;-><init>(I)V

    new-instance v2, Ljava/lang/Integer;

    invoke-direct {v2, v15}, Ljava/lang/Integer;-><init>(I)V

    invoke-interface {v12, v1, v0, v2}, Lp69/k;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v4, Lp70/b7;->CF:Ljava/lang/Object;

    return-object v0

    :catch_3
    move-exception v17

    goto :goto_7

    :catchall_5
    move-exception v1

    goto :goto_6

    :catchall_6
    move-exception v1

    goto :goto_6

    :catchall_7
    move-exception v1

    :goto_6
    :try_start_16
    invoke-interface {v9, v0}, Lq00/b;->S(Ljava/lang/Object;)V

    throw v1
    :try_end_16
    .catch Ljava/util/concurrent/CancellationException; {:try_start_16 .. :try_end_16} :catch_1
    .catch Ljava/lang/Exception; {:try_start_16 .. :try_end_16} :catch_4

    :catch_4
    move-exception v17

    goto :goto_7

    :catch_5
    move-exception v17

    goto :goto_7

    :catch_6
    move-exception v16

    goto/16 :goto_c

    :catch_7
    move-exception v17

    goto :goto_7

    :catch_8
    move-exception v17

    goto :goto_7

    :cond_e
    :try_start_17
    const-string v1, "rebuilt AudioTrack not STATE_INITIALIZED"

    new-instance v2, Ljava/lang/IllegalStateException;

    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v2
    :try_end_17
    .catch Ljava/util/concurrent/CancellationException; {:try_start_17 .. :try_end_17} :catch_6
    .catch Ljava/lang/Exception; {:try_start_17 .. :try_end_17} :catch_9

    :catch_9
    move-exception v17

    goto :goto_7

    :catch_a
    move-exception v17

    goto :goto_7

    :catch_b
    move-exception v17

    :goto_7
    iget-object v9, v14, Lcom/anthropic/voice/internal/readaloud/h;->B5:Lq00/d;

    move-object/from16 v18, v9

    iput-object v0, v13, Ll25/dv;->CF:Ll17/d;

    iput-object v3, v13, Ll25/dv;->CG:Ll25/dk;

    iput-object v12, v13, Ll25/dv;->CH:Lp69/k;

    iput-object v0, v13, Ll25/dv;->CJ:Lp70/b5;

    iput-object v5, v13, Ll25/dv;->CK:Ljava/lang/Object;

    iput-object v4, v13, Ll25/dv;->CL:Lp70/b7;

    move-object/from16 v1, v17

    iput-object v1, v13, Ll25/dv;->CM:Ljava/lang/Object;

    iput-object v9, v13, Ll25/dv;->CN:Lq00/d;

    iput v6, v13, Ll25/dv;->CP:I

    iput v8, v13, Ll25/dv;->JX:I

    move-wide/from16 v1, p4

    iput-wide v1, v13, Ll25/dv;->K3:J

    iput v11, v13, Ll25/dv;->JZ:I

    iput v10, v13, Ll25/dv;->K0:I

    iput v7, v13, Ll25/dv;->K1:I

    iput v15, v13, Ll25/dv;->K2:I

    const/4 v1, 0x4

    iput-byte v1, v13, Ll25/dv;->K6:B

    invoke-virtual {v9, v0, v13}, Lq00/d;->B(Ljava/lang/Object;Lp58/f;)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v2, v19

    if-ne v1, v2, :cond_10

    :cond_f
    return-object v19

    :cond_10
    :goto_8
    move-object/from16 v2, v18

    :try_start_18
    iget-object v9, v14, Lcom/anthropic/voice/internal/readaloud/h;->B6:Ll17/d;

    iget-object v1, v4, Lp70/b7;->CF:Ljava/lang/Object;

    if-ne v9, v1, :cond_11

    iput-object v0, v14, Lcom/anthropic/voice/internal/readaloud/h;->B6:Ll17/d;

    goto :goto_9

    :catchall_8
    move-exception v1

    goto :goto_b

    :cond_11
    :goto_9
    iget v1, v5, Lp70/b5;->CF:I

    const/4 v9, 0x0

    if-lt v1, v11, :cond_12

    const/4 v9, 0x1

    :cond_12
    iput-boolean v9, v3, Ll25/dk;->KC:Z
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_8

    invoke-interface {v2, v0}, Lq00/b;->S(Ljava/lang/Object;)V

    :try_start_19
    iget-object v1, v4, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v1, Ll17/d;

    if-eqz v1, :cond_13

    invoke-virtual {v1}, Ll17/d;->B()V
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_9

    :catchall_9
    :cond_13
    iget-object v1, v14, Lcom/anthropic/voice/internal/readaloud/h;->BC:Ll25/dk;

    if-eq v1, v3, :cond_15

    :cond_14
    :goto_a
    return-object v0

    :cond_15
    iget v1, v5, Lp70/b5;->CF:I

    if-lt v1, v11, :cond_b

    new-instance v3, Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException;

    new-instance v4, Ljava/lang/IllegalStateException;

    iget v0, v5, Lp70/b5;->CF:I

    const-string v1, " after "

    const-string v2, " recreate attempts"

    move-object/from16 v5, v16

    invoke-static {v5, v6, v0, v1, v2}, Le8/l;->V(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v1, v17

    invoke-direct {v4, v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v0, Ljava/lang/Integer;

    invoke-direct {v0, v6}, Ljava/lang/Integer;-><init>(I)V

    new-instance v1, Ljava/lang/Integer;

    invoke-direct {v1, v10}, Ljava/lang/Integer;-><init>(I)V

    invoke-direct {v3, v4, v0, v1}, Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException;-><init>(Ljava/lang/Exception;Ljava/lang/Integer;Ljava/lang/Integer;)V

    throw v3

    :goto_b
    invoke-interface {v2, v0}, Lq00/b;->S(Ljava/lang/Object;)V

    throw v1

    :goto_c
    :try_start_1a
    iget-object v0, v4, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ll17/d;

    if-eqz v0, :cond_16

    invoke-virtual {v0}, Ll17/d;->B()V
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_a

    :catchall_a
    :cond_16
    throw v16

    :cond_17
    new-instance v4, Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException;

    new-instance v5, Ljava/lang/IllegalStateException;

    iget v0, v3, Ll25/dk;->KD:I

    const-string v1, " (playState="

    const-string v2, ", recoveries="

    move-object/from16 v3, v16

    invoke-static {v3, v6, v10, v1, v2}, Lc68/p;->R(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", retries="

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v5, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    new-instance v0, Ljava/lang/Integer;

    invoke-direct {v0, v6}, Ljava/lang/Integer;-><init>(I)V

    new-instance v1, Ljava/lang/Integer;

    invoke-direct {v1, v10}, Ljava/lang/Integer;-><init>(I)V

    invoke-direct {v4, v5, v0, v1}, Lcom/anthropic/voice/internal/readaloud/AudioPlaybackException;-><init>(Ljava/lang/Exception;Ljava/lang/Integer;Ljava/lang/Integer;)V

    throw v4

    :goto_d
    invoke-interface {v4, v0}, Lq00/b;->S(Ljava/lang/Object;)V

    throw v1
.end method

.method public final W()V
    .locals 6

    iget-boolean v0, p0, Lcom/anthropic/voice/internal/readaloud/h;->BJ:Z

    if-nez v0, :cond_1

    new-instance v0, Ll25/dg;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, Ll25/dg;-><init>(Lcom/anthropic/voice/internal/readaloud/h;B)V

    iget-object v3, p0, Lcom/anthropic/voice/internal/readaloud/h;->J:Ll18/b;

    iget-boolean v1, v3, Ll18/b;->G:Z

    const/4 v5, 0x1

    if-nez v1, :cond_0

    new-instance v4, Lb08/b8;

    const/16 v1, 0x9

    invoke-direct {v4, v0, v1}, Lb08/b8;-><init>(Ljava/lang/Object;B)V

    iget-object v0, v3, Ll18/b;->B:Landroid/content/Context;

    new-instance v1, Landroid/content/IntentFilter;

    const-string v2, "android.media.AUDIO_BECOMING_NOISY"

    invoke-direct {v1, v2}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v4, v1}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    iput-object v4, v3, Ll18/b;->F:Lb08/b8;

    iput-boolean v5, v3, Ll18/b;->G:Z

    :cond_0
    iput-boolean v5, p0, Lcom/anthropic/voice/internal/readaloud/h;->BJ:Z

    :cond_1
    return-void
.end method

.method public final X(Ll17/d;Lcom/anthropic/voice/internal/readaloud/g;)Ljava/lang/Object;
    .locals 2

    sget-object v0, Lp90/cr;->CG:Lp90/cr;

    new-instance v1, Ll25/dw;

    invoke-direct {v1, p1, p0}, Ll25/dw;-><init>(Ll17/d;Lcom/anthropic/voice/internal/readaloud/h;)V

    invoke-static {v0, v1, p2}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_0

    return-object v0

    :cond_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public final Z(Ll25/dt;)Ljava/lang/Comparable;
    .locals 9

    iget-object v0, p1, Ll25/dt;->CH:Ljava/lang/Object;

    sget-object v3, Lp59/b;->CF:Lp59/b;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p1, Ll25/dt;->CK:Z

    const/4 v8, 0x0

    if-eqz v0, :cond_0

    iget-object v4, p1, Ll25/dt;->CG:Lq00/d;

    goto :goto_0

    :cond_0
    iget-object v4, p0, Lcom/anthropic/voice/internal/readaloud/h;->B5:Lq00/d;

    iput-object v4, p1, Ll25/dt;->CG:Lq00/d;

    const/4 v0, 0x1

    iput-boolean v0, p1, Ll25/dt;->CK:Z

    invoke-virtual {v4, v8, p1}, Lq00/d;->B(Ljava/lang/Object;Lp58/f;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v3, :cond_1

    return-object v3

    :cond_1
    :goto_0
    :try_start_0
    iget-object v5, p0, Lcom/anthropic/voice/internal/readaloud/h;->BC:Ll25/dk;

    const/4 v2, 0x0

    if-eqz v5, :cond_5

    iget-object p0, p0, Lcom/anthropic/voice/internal/readaloud/h;->B6:Ll17/d;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    const-wide/16 v6, 0x0

    if-eqz p0, :cond_4

    :try_start_1
    iget-object v0, p0, Ll17/d;->B:Landroid/media/AudioTrack;

    invoke-virtual {v0}, Landroid/media/AudioTrack;->getPlaybackHeadPosition()I

    move-result v0

    int-to-long v0, v0

    new-instance v3, Ljava/lang/Long;

    invoke-direct {v3, v0, v1}, Ljava/lang/Long;-><init>(J)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    :try_start_2
    new-instance v3, Lp51/l;

    invoke-direct {v3, v0}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    :goto_1
    invoke-static {v3}, Lp51/m;->B(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v0

    if-eqz v0, :cond_2

    instance-of v1, v0, Ljava/lang/Error;

    if-eqz v1, :cond_2

    throw v0

    :catchall_1
    move-exception v0

    goto :goto_2

    :cond_2
    instance-of v0, v3, Lp51/l;

    if-eqz v0, :cond_3

    const/4 v3, 0x0

    :cond_3
    check-cast v3, Ljava/lang/Long;

    if-eqz v3, :cond_4

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    :cond_4
    sget-object v0, Lp80/j;->CG:Lp80/h;

    iget-wide v0, v5, Ll25/dk;->K9:J

    iget-wide v2, v5, Ll25/dk;->CP:J

    invoke-static {v6, v7, v2, v3}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v2

    add-long/2addr v0, v2

    const-wide/16 v2, 0x3e8

    mul-long/2addr v0, v2

    iget-object v2, v5, Ll25/dk;->CK:Ll33/b;

    iget-char v2, v2, Ll33/b;->CG:C

    int-to-long v2, v2

    div-long/2addr v0, v2

    sget-object v2, Lp80/m;->CJ:Lp80/m;

    invoke-static {v0, v1, v2}, Lp80/l;->X(JLp80/m;)J

    move-result-wide v0

    new-instance v2, Lp80/j;

    invoke-direct {v2, v0, v1}, Lp80/j;-><init>(J)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :cond_5
    invoke-interface {v4, v8}, Lq00/b;->S(Ljava/lang/Object;)V

    return-object v2

    :goto_2
    invoke-interface {v4, v8}, Lq00/b;->S(Ljava/lang/Object;)V

    throw v0
.end method

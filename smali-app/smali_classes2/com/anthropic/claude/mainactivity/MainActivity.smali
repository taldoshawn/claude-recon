.class public final Lcom/anthropic/claude/mainactivity/MainActivity;
.super Lcom/anthropic/claude/ui/composeactivity/b;
.source "SourceFile"

# interfaces
.implements Lg16/p;
.implements Ld57/b6;


# static fields
.field public static final synthetic LM:I


# instance fields
.field public final K5:Lz9/c7;

.field public final K6:Lp51/h;

.field public final K7:Lp51/h;

.field public final K8:Lp51/h;

.field public final K9:Lp51/h;

.field public final KB:Lp51/h;

.field public final KC:Lp51/p;

.field public final KD:Lp51/p;

.field public KF:Lj72/p;

.field public final KG:Lp51/h;

.field public final KH:Lp51/h;

.field public final KJ:Lp51/h;

.field public final KK:Lp51/h;

.field public final KL:Lp51/h;

.field public final KM:Lp51/h;

.field public final KN:Lp51/h;

.field public final KP:Lp51/h;

.field public final KQ:Lp51/h;

.field public final KR:Lp51/h;

.field public final KS:Lp51/h;

.field public final KT:Lp51/h;

.field public final KV:Lp51/h;

.field public final KW:Lp51/h;

.field public final KX:Lk51/l8;

.field public final KZ:Ld98/dt9;

.field public L0:Z

.field public final L1:Lp51/p;

.field public L2:Ljava/lang/Boolean;

.field public L3:Lp69/b;

.field public L4:Z

.field public L5:Lh75/k5;

.field public final L6:Le50/bs;

.field public final L7:Lg74/b3;

.field public final L8:Lh94/c0;

.field public final L9:Lh94/c1;

.field public final LB:Lb70/w;

.field public LC:Z

.field public LD:Ld45/q;

.field public LF:Lh81/b1;

.field public LG:Lh94/bp;

.field public LH:Lp51/p;

.field public final LJ:Lp51/p;

.field public LK:I

.field public LL:I


# direct methods
.method public constructor <init>()V
    .locals 10

    invoke-direct {p0}, Lcom/anthropic/claude/ui/composeactivity/b;-><init>()V

    new-instance v3, Lh93/br;

    const/4 v7, 0x2

    invoke-direct {v3, v7}, Lh93/br;-><init>(B)V

    new-instance v4, Lz9/c7;

    const-class v0, Lh94/cn;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    new-instance v1, Lh94/cg;

    const/4 v6, 0x0

    invoke-direct {v1, p0, v6}, Lh94/cg;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;B)V

    new-instance v2, Lh94/cg;

    const/4 v5, 0x1

    invoke-direct {v2, p0, v5}, Lh94/cg;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;B)V

    invoke-direct {v4, v0, v1, v3, v2}, Lz9/c7;-><init>(Lp77/c;Lp69/b;Lp69/b;Lp69/b;)V

    iput-object v4, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->K5:Lz9/c7;

    new-instance v0, Lh94/cf;

    const/16 v3, 0xa

    invoke-direct {v0, p0, v3}, Lh94/cf;-><init>(Lg16/p;B)V

    invoke-static {v5, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->K6:Lp51/h;

    new-instance v0, Lh94/cf;

    const/16 v1, 0xb

    invoke-direct {v0, p0, v1}, Lh94/cf;-><init>(Lg16/p;B)V

    invoke-static {v5, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->K7:Lp51/h;

    new-instance v0, Lh94/cf;

    const/16 v1, 0xc

    invoke-direct {v0, p0, v1}, Lh94/cf;-><init>(Lg16/p;B)V

    invoke-static {v5, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->K8:Lp51/h;

    new-instance v0, Lh94/cf;

    const/16 v1, 0xd

    invoke-direct {v0, p0, v1}, Lh94/cf;-><init>(Lg16/p;B)V

    invoke-static {v5, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->K9:Lp51/h;

    new-instance v0, Lh94/cf;

    const/16 v1, 0xe

    invoke-direct {v0, p0, v1}, Lh94/cf;-><init>(Lg16/p;B)V

    invoke-static {v5, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KB:Lp51/h;

    new-instance v0, Lh94/c2;

    const/16 v8, 0x8

    invoke-direct {v0, p0, v8}, Lh94/c2;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;B)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KC:Lp51/p;

    new-instance v0, Lh94/c2;

    const/16 v9, 0x9

    invoke-direct {v0, p0, v9}, Lh94/c2;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;B)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KD:Lp51/p;

    new-instance v0, Lh94/cf;

    const/16 v1, 0xf

    invoke-direct {v0, p0, v1}, Lh94/cf;-><init>(Lg16/p;B)V

    invoke-static {v5, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KG:Lp51/h;

    new-instance v0, Lh94/cf;

    const/16 v1, 0x10

    invoke-direct {v0, p0, v1}, Lh94/cf;-><init>(Lg16/p;B)V

    invoke-static {v5, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KH:Lp51/h;

    new-instance v0, Lh94/cf;

    const/16 v1, 0x11

    invoke-direct {v0, p0, v1}, Lh94/cf;-><init>(Lg16/p;B)V

    invoke-static {v5, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KJ:Lp51/h;

    new-instance v0, Lh94/cf;

    const/16 v1, 0x12

    invoke-direct {v0, p0, v1}, Lh94/cf;-><init>(Lg16/p;B)V

    invoke-static {v5, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KK:Lp51/h;

    new-instance v0, Lh94/cf;

    invoke-direct {v0, p0, v6}, Lh94/cf;-><init>(Lg16/p;B)V

    invoke-static {v5, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KL:Lp51/h;

    new-instance v0, Lh94/cf;

    invoke-direct {v0, p0, v5}, Lh94/cf;-><init>(Lg16/p;B)V

    invoke-static {v5, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KM:Lp51/h;

    new-instance v0, Lh94/cf;

    invoke-direct {v0, p0, v7}, Lh94/cf;-><init>(Lg16/p;B)V

    invoke-static {v5, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KN:Lp51/h;

    new-instance v0, Lh94/cf;

    const/4 v4, 0x3

    invoke-direct {v0, p0, v4}, Lh94/cf;-><init>(Lg16/p;B)V

    invoke-static {v5, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KP:Lp51/h;

    new-instance v0, Lh94/cf;

    const/4 v1, 0x4

    invoke-direct {v0, p0, v1}, Lh94/cf;-><init>(Lg16/p;B)V

    invoke-static {v5, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KQ:Lp51/h;

    new-instance v0, Lh94/cf;

    const/4 v1, 0x5

    invoke-direct {v0, p0, v1}, Lh94/cf;-><init>(Lg16/p;B)V

    invoke-static {v5, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KR:Lp51/h;

    new-instance v0, Lh94/cf;

    const/4 v1, 0x6

    invoke-direct {v0, p0, v1}, Lh94/cf;-><init>(Lg16/p;B)V

    invoke-static {v5, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KS:Lp51/h;

    new-instance v0, Lh94/cf;

    const/4 v1, 0x7

    invoke-direct {v0, p0, v1}, Lh94/cf;-><init>(Lg16/p;B)V

    invoke-static {v5, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KT:Lp51/h;

    new-instance v0, Lh94/cf;

    invoke-direct {v0, p0, v8}, Lh94/cf;-><init>(Lg16/p;B)V

    invoke-static {v5, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KV:Lp51/h;

    new-instance v0, Lh94/cf;

    invoke-direct {v0, p0, v9}, Lh94/cf;-><init>(Lg16/p;B)V

    invoke-static {v5, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KW:Lp51/h;

    new-instance v0, Lk51/l8;

    invoke-direct {v0}, Lk51/l8;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KX:Lk51/l8;

    new-instance v0, Ld98/dt9;

    invoke-direct {v0}, Ld98/dt9;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KZ:Ld98/dt9;

    new-instance v0, Lh94/c2;

    invoke-direct {v0, p0, v3}, Lh94/c2;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;B)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->L1:Lp51/p;

    new-instance v3, Le50/bs;

    new-instance v0, Le4/f7;

    const/16 v1, 0x14

    invoke-direct {v0, p0, v1}, Le4/f7;-><init>(Ljava/lang/Object;B)V

    new-instance v1, Lh94/c0;

    invoke-direct {v1, p0, v7}, Lh94/c0;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;B)V

    new-instance v2, Lh94/c0;

    invoke-direct {v2, p0, v6}, Lh94/c0;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;B)V

    invoke-direct {v3, v0, v1, v2}, Le50/bs;-><init>(Lp69/j;Lp69/k;Lp69/k;)V

    iput-object v3, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->L6:Le50/bs;

    new-instance v0, Lg74/b3;

    invoke-direct {v0}, Lg74/b3;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->L7:Lg74/b3;

    new-instance v0, Lh94/c0;

    invoke-direct {v0, p0, v5}, Lh94/c0;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;B)V

    iput-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->L8:Lh94/c0;

    new-instance v0, Lh94/c1;

    invoke-direct {v0, p0, v6}, Lh94/c1;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;B)V

    iput-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->L9:Lh94/c1;

    new-instance v0, Lb70/w;

    new-instance v1, Lh94/c1;

    invoke-direct {v1, p0, v5}, Lh94/c1;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;B)V

    invoke-direct {v0, v1}, Lb70/w;-><init>(Lh94/c1;)V

    iput-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->LB:Lb70/w;

    new-instance v0, Lh93/br;

    invoke-direct {v0, p0, v4}, Lh93/br;-><init>(Ljava/lang/Object;B)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->LJ:Lp51/p;

    return-void
.end method

.method public static BJ()Ljava/lang/String;
    .locals 3

    const-class v0, Lg56/b9;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lg56/b9;

    const-class v0, Lg67/w;

    invoke-static {v0, v1}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg67/w;

    invoke-virtual {v0}, Lg66/b5;->B()Lg66/b4;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, v0, Lg66/b4;->C:Ljava/lang/Object;

    check-cast v0, Lk32/c;

    if-eqz v0, :cond_0

    iget-object v1, v0, Lk32/c;->B:Ljava/lang/String;

    :cond_0
    invoke-static {v2, v1}, Li3/b;->W(Lg56/g;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static BM(Lk26/g;)Ljava/util/List;
    .locals 4

    invoke-static {p0}, Lk26/h;->B2(Lk26/g;)Ljava/lang/String;

    move-result-object p0

    const/4 v2, 0x0

    if-eqz p0, :cond_1

    const-class v0, Lg39/b7;

    invoke-static {v0, v2}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg39/b7;

    iget-object v3, v0, Lg39/b7;->C:Lo88/f;

    monitor-enter v3

    :try_start_0
    iget-object v0, v0, Lg39/b7;->G:Ljava/util/LinkedHashMap;

    new-instance v1, Lk32/c7;

    invoke-direct {v1, p0}, Lk32/c7;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    if-nez v2, :cond_0

    sget-object v2, Lp52/b9;->CF:Lp52/b9;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v3

    goto :goto_2

    :goto_1
    monitor-exit v3

    throw v0

    :cond_1
    :goto_2
    if-nez v2, :cond_2

    sget-object v0, Lp52/b9;->CF:Lp52/b9;

    return-object v0

    :cond_2
    return-object v2
.end method


# virtual methods
.method public final B0()Lc68/b1;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->K8:Lp51/h;

    invoke-interface {p0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc68/b1;

    return-object v0
.end method

.method public final B1()Lg74/n;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KL:Lp51/h;

    invoke-interface {p0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg74/n;

    return-object v0
.end method

.method public final B2()Lg45/k;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KB:Lp51/h;

    invoke-interface {p0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg45/k;

    return-object v0
.end method

.method public final B3()Li58/q;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->LJ:Lp51/p;

    invoke-virtual {p0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li58/q;

    return-object v0
.end method

.method public final B4()Lh94/cr;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->K7:Lp51/h;

    invoke-interface {p0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh94/cr;

    return-object v0
.end method

.method public final B5()Lg53/m;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KJ:Lp51/h;

    invoke-interface {p0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg53/m;

    return-object v0
.end method

.method public final B6()I
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->L1:Lp51/p;

    invoke-virtual {p0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg74/b1;

    iget v0, v0, Lg74/b1;->B:I

    return v0
.end method

.method public final B7(Landroid/content/Intent;Lp69/b;)V
    .locals 10

    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KT:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg81/s;

    iget-object v1, v0, Lg81/s;->B:Lg62/c;

    invoke-interface {v1}, Lg62/c;->B()J

    move-result-wide v5

    iget-object v4, v0, Lg81/s;->C:Lg28/g;

    invoke-virtual {v4}, Ljava/util/AbstractMap;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_0
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg81/p;

    invoke-virtual {v0}, Lg81/p;->C()J

    move-result-wide v0

    const-wide/32 v7, 0xea60

    sub-long v7, v5, v7

    cmp-long v0, v0, v7

    if-gez v0, :cond_0

    invoke-interface {v3}, Ljava/util/Iterator;->remove()V

    goto :goto_0

    :cond_1
    if-eqz p1, :cond_b

    invoke-static {p1}, Lh94/b;->D(Landroid/content/Intent;)Z

    move-result v0

    const/4 v9, 0x1

    if-ne v0, v9, :cond_b

    invoke-static {p1}, Lg28/c;->V(Landroid/content/Intent;)Z

    move-result v0

    const-string v6, "com.anthropic.claude.intent.extra.FORWARDED_BY_DEEP_LINK"

    const-class v5, Lcom/anthropic/claude/mainactivity/MainActivity;

    if-eqz v0, :cond_2

    new-instance v7, Lg81/q;

    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    new-instance v1, Landroid/content/ComponentName;

    invoke-direct {v1, p0, v5}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0, v6, v9}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Landroid/content/Intent;->getFlags()I

    move-result p1

    invoke-virtual {v0, p1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    move-result-object v0

    invoke-direct {v7, v0}, Lg81/q;-><init>(Landroid/content/Intent;)V

    goto/16 :goto_1

    :cond_2
    const-string v0, "com.anthropic.claude.intent.extra.LINK_HAND_OFF_ID"

    invoke-static {p1, v0}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_3

    new-instance v7, Lg81/q;

    invoke-direct {v7, p1}, Lg81/q;-><init>(Landroid/content/Intent;)V

    goto/16 :goto_1

    :cond_3
    invoke-virtual {v4, v0}, Lg28/g;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg81/p;

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Lg81/p;->B()Landroid/content/Intent;

    move-result-object v3

    new-instance v0, Landroid/content/ComponentName;

    invoke-direct {v0, p0, v5}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v3, v0}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    invoke-virtual {p1}, Landroid/content/Intent;->getFlags()I

    move-result p1

    invoke-virtual {v3, p1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    new-instance v7, Lg81/q;

    invoke-direct {v7, v3}, Lg81/q;-><init>(Landroid/content/Intent;)V

    goto/16 :goto_1

    :cond_4
    const-string v0, "com.anthropic.claude.intent.extra.LINK_HAND_OFF_KIND"

    invoke-static {p1, v0}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    sget-object v0, Lg81/w;->CN:Lp61/c;

    invoke-virtual {v0}, Lp52/h;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_5
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v4, 0x0

    if-eqz v0, :cond_6

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v0, v4

    check-cast v0, Lg81/w;

    invoke-virtual {v0}, Lg81/w;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    :cond_6
    check-cast v4, Lg81/w;

    const-string v0, "com.anthropic.claude.intent.extra.LINK_HAND_OFF_SCHEME"

    invoke-static {p1, v0}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    sget-object v0, Lc70/rg;->CL:Lp61/c;

    invoke-virtual {v0}, Lp52/h;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_7
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_8

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Lc70/rg;

    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v8}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    :cond_8
    check-cast v3, Lc70/rg;

    if-nez v3, :cond_9

    sget-object v3, Lc70/rg;->CJ:Lc70/rg;

    :cond_9
    const-string v0, "com.anthropic.claude.intent.extra.LINK_HAND_OFF_PATH_WORD"

    invoke-static {p1, v0}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/4 v8, 0x0

    if-eqz p1, :cond_a

    sget-object v0, Lh94/d9;->B:Ljava/util/List;

    invoke-static {p1}, Lh94/db;->B(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    :cond_a
    new-instance v7, Lg81/r;

    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    new-instance v1, Landroid/content/ComponentName;

    invoke-direct {v1, p0, v5}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0, v6, v9}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Ld44/gj;

    const/16 v2, 0xd

    invoke-direct {v1, v2, v3, v8}, Ld44/gj;-><init>(ILc70/rg;Ljava/lang/String;)V

    invoke-direct {v7, v0, v1, v4}, Lg81/r;-><init>(Landroid/content/Intent;Ld44/gj;Lg81/w;)V

    goto :goto_1

    :cond_b
    new-instance v7, Lg81/q;

    invoke-direct {v7, p1}, Lg81/q;-><init>(Landroid/content/Intent;)V

    :goto_1
    instance-of v0, v7, Lg81/q;

    iget-object v9, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->K9:Lp51/h;

    if-eqz v0, :cond_15

    check-cast v7, Lg81/q;

    iget-object p1, v7, Lg81/q;->B:Landroid/content/Intent;

    if-eqz p1, :cond_e

    invoke-static {p1}, Lg28/c;->V(Landroid/content/Intent;)Z

    move-result v0

    if-nez v0, :cond_e

    invoke-static {p1}, Lh94/b;->D(Landroid/content/Intent;)Z

    move-result v0

    if-eqz v0, :cond_c

    invoke-static {p1}, Lh94/cv;->B(Landroid/content/Intent;)Z

    move-result v0

    goto :goto_2

    :cond_c
    invoke-static {p1}, Lh94/b;->K(Landroid/content/Intent;)Lh94/ct;

    move-result-object v1

    const/4 v0, 0x0

    if-eqz v1, :cond_d

    const/4 v0, 0x1

    :cond_d
    :goto_2
    if-eqz v0, :cond_e

    invoke-interface {p2}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lh94/d4;

    goto :goto_3

    :cond_e
    sget-object v3, Lh94/d4;->CF:Lh94/d4;

    :goto_3
    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->K6:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh94/cl;

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B6()I

    move-result v1

    new-instance v2, Lg74/b1;

    invoke-direct {v2, v1}, Lg74/b1;-><init>(I)V

    invoke-virtual {v0, p1, p0, v2, v3}, Lh94/cl;->C(Landroid/content/Intent;Landroid/content/Context;Lg74/b1;Lh94/d4;)Ld44/gt;

    move-result-object p2

    const/4 v4, 0x0

    if-eqz p1, :cond_12

    invoke-static {p1}, Lg28/c;->V(Landroid/content/Intent;)Z

    move-result v0

    if-nez v0, :cond_12

    instance-of v0, p2, Ld44/gs;

    if-nez v0, :cond_10

    instance-of v0, p2, Ld44/gk;

    if-nez v0, :cond_10

    instance-of v0, p2, Ld44/gr;

    if-nez v0, :cond_10

    if-eqz p2, :cond_f

    sget-object v0, Ld44/gl;->CH:Ld44/gl;

    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_f

    instance-of v0, p2, Ld44/gj;

    if-nez v0, :cond_f

    sget-object v0, Ld44/gm;->CH:Ld44/gm;

    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_f

    sget-object v0, Ld44/gn;->CH:Ld44/gn;

    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_f

    sget-object v0, Ld44/gp;->CH:Ld44/gp;

    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_f

    sget-object v0, Ld44/gq;->CH:Ld44/gq;

    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_f

    invoke-static {}, Lo80/k;->X()V

    return-void

    :cond_f
    invoke-static {p1}, Lh94/b;->M(Landroid/content/Intent;)Z

    move-result v0

    if-eqz v0, :cond_12

    :cond_10
    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KX:Lk51/l8;

    iget-object v1, v0, Lk51/l8;->B:Lp69/b;

    if-eqz v1, :cond_11

    invoke-interface {v1}, Lp69/b;->invoke()Ljava/lang/Object;

    :cond_11
    iget-object v0, v0, Lk51/l8;->C:Ljava/util/ArrayList;

    invoke-static {v0}, Lp52/b2;->DT(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_12

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk51/gp;

    invoke-virtual {v0, v4}, Lk51/gp;->G(Lk51/c1;)V

    goto :goto_4

    :cond_12
    invoke-interface {v9}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld44/bc_;

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B6()I

    move-result v1

    new-instance v2, Lg74/b1;

    invoke-direct {v2, v1}, Lg74/b1;-><init>(I)V

    check-cast v0, Ld44/g3;

    invoke-virtual {v0, p1, p2, v2}, Ld44/g3;->B(Landroid/content/Intent;Ld44/gt;Lg74/b1;)V

    if-eqz p1, :cond_14

    invoke-static {p1}, Lg28/c;->V(Landroid/content/Intent;)Z

    move-result v0

    if-eqz v0, :cond_13

    const/4 p1, 0x0

    :cond_13
    if-eqz p1, :cond_14

    sget-object v0, Lg28/h;->C:Ljava/util/Map;

    const-string v1, "com.anthropic.claude.intent.extra.PROCESS_STAMP"

    const-wide/16 v2, 0x0

    invoke-static {p1, v1, v2, v3}, Lg28/c;->J(Landroid/content/Intent;Ljava/lang/String;J)J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {p1}, Lh94/b;->D(Landroid/content/Intent;)Z

    move-result v0

    if-eqz v0, :cond_14

    const-string v0, "com.anthropic.claude.intent.extra.PERMISSIONS_NEEDED"

    invoke-static {p1, v0}, Lg28/c;->P(Landroid/content/Intent;Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_14

    invoke-static {v0}, Lp52/t;->C0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lp52/b2;->DZ(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v0

    invoke-static {p0}, Lz9/c0;->G(Lz9/b4;)Lz9/z;

    move-result-object v1

    new-instance v2, Lg12/x;

    const/16 v3, 0xc

    invoke-direct {v2, p0, v0, v3}, Lg12/x;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v0, 0x3

    invoke-static {v1, v4, v4, v2, v0}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    :cond_14
    return-void

    :cond_15
    check-cast v7, Lg81/r;

    invoke-virtual {v7}, Lg81/r;->D()Lg81/w;

    move-result-object v8

    if-eqz v8, :cond_16

    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KW:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk64/n;

    invoke-virtual {v8}, Lg81/w;->B()I

    move-result v1

    sget-object v3, Lk64/k;->CG:Lk64/k;

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v6, 0x1a

    invoke-static/range {v0 .. v6}, Lj78/cf;->CK(Lk64/n;ILjava/util/List;Lk64/k;Lk64/l;ZI)V

    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KV:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg81/n;

    invoke-virtual {v7}, Lg81/r;->B()Ld44/gj;

    move-result-object v1

    invoke-virtual {v1}, Ld44/gj;->B39()Ljava/lang/String;

    move-result-object v1

    check-cast v0, Lg81/x;

    invoke-virtual {v0, v8, v1}, Lg81/x;->B(Lg81/w;Ljava/lang/String;)V

    :cond_16
    invoke-interface {v9}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ld44/bc_;

    invoke-virtual {v7}, Lg81/r;->C()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v7}, Lg81/r;->B()Ld44/gj;

    move-result-object v1

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B6()I

    move-result p0

    new-instance v2, Lg74/b1;

    invoke-direct {v2, p0}, Lg74/b1;-><init>(I)V

    check-cast v3, Ld44/g3;

    invoke-virtual {v3, v0, v1, v2}, Ld44/g3;->B(Landroid/content/Intent;Ld44/gt;Lg74/b1;)V

    return-void
.end method

.method public final B8(I)Z
    .locals 7

    sget-object v4, Lg59/z;->CG:Lg59/z;

    const-string v5, "A New window start couldn\'t be handed to another window, so a second one opened"

    const/16 v2, 0x8

    const/4 v3, 0x0

    :try_start_0
    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KM:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lg74/bb;

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B6()I

    move-result v0

    new-instance v1, Lg74/b1;

    invoke-direct {v1, v0}, Lg74/b1;-><init>(I)V

    invoke-static {v1}, Lp52/v;->B1(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    invoke-interface {v6, v0}, Lg74/bb;->B(Ljava/util/Set;)Lg74/d;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lg74/d;->B()Z

    move-result v3
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception v0

    goto :goto_0

    :catch_1
    move-exception v0

    goto :goto_1

    :goto_0
    sget-object v1, Lg59/b1;->B:Lg59/b1;

    invoke-static {v0, v5, v4, v2}, Lg59/b1;->L(Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;I)V

    goto :goto_2

    :goto_1
    invoke-static {v0}, Lj77/w;->B9(Ljava/lang/NullPointerException;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v3, 0x1

    goto :goto_2

    :cond_0
    sget-object v1, Lg59/b1;->B:Lg59/b1;

    invoke-static {v0, v5, v4, v2}, Lg59/b1;->L(Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;I)V

    :cond_1
    :goto_2
    if-eqz v3, :cond_2

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B0()Lc68/b1;

    move-result-object v0

    new-instance v1, Lc70/bx;

    invoke-static {p0}, Lf89/p;->C2(Lcom/anthropic/claude/mainactivity/MainActivity;)I

    move-result p0

    const/16 v2, 0x14

    invoke-direct {v1, p0, p1, v2}, Lc70/bx;-><init>(IIB)V

    invoke-static {v0, v1}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    :cond_2
    return v3
.end method

.method public final B9(Ljava/lang/NullPointerException;)Z
    .locals 8

    invoke-static {p1}, Lj77/w;->B9(Ljava/lang/NullPointerException;)Z

    move-result v5

    if-nez v5, :cond_3

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x24

    if-lt v0, v1, :cond_2

    invoke-virtual {p0}, Landroid/app/Activity;->isInMultiWindowMode()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    if-nez v0, :cond_2

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_2

    invoke-virtual {p1}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    array-length v7, v6

    const/4 v4, 0x0

    :goto_0
    const/4 v3, 0x0

    if-ge v4, v7, :cond_0

    aget-object v3, v6, v4

    invoke-virtual {v3}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "android.os.Parcel"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    if-eqz v3, :cond_1

    invoke-virtual {v3}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    move-result-object v0

    :cond_1
    const-string v1, "android.app.IActivityTaskManager$Stub$Proxy"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {v3}, Ljava/lang/StackTraceElement;->getMethodName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "startActivity"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    :cond_2
    const/4 v0, 0x0

    return v0

    :cond_3
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Landroid/view/Window;->peekDecorView()Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Landroid/view/View;->cancelPendingInputEvents()V

    :cond_4
    if-eqz v5, :cond_5

    const-string v0, "activity_start_npe_ignored"

    goto :goto_1

    :cond_5
    const-string v0, "activity_start_npe_ignored_without_system_stack_trace"

    :goto_1
    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    if-eqz v5, :cond_6

    const-string v2, "Ignored a NullPointerException from Android\'s ActivityMetricsLogger as the app starts another screen"

    goto :goto_2

    :cond_6
    const-string v2, "Ignored a NullPointerException without the system\'s stack trace as the app starts another screen in a multi-window mode"

    :goto_2
    invoke-virtual {p0}, Landroid/app/Activity;->isInMultiWindowMode()Z

    move-result p0

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const-string v3, "multi_window"

    invoke-static {v3, v1}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Lg59/z;->CG:Lg59/z;

    move-object v3, p1

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/16 v7, 0xa8

    invoke-static/range {v0 .. v7}, Lf04/dp;->C8(Ljava/util/List;Lg59/z;Ljava/lang/String;Ljava/lang/Throwable;ZLjava/util/Map;Ljava/lang/Throwable;I)V

    const/4 v0, 0x1

    return v0
.end method

.method public final BB(Landroid/content/Intent;Z)V
    .locals 9

    invoke-static {p1}, Lg04/b;->B5(Landroid/content/Intent;)Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-static {p1}, Lg28/c;->V(Landroid/content/Intent;)Z

    move-result v0

    if-nez v0, :cond_5

    const-class v0, Lg21/t;

    const/4 v8, 0x0

    invoke-static {v0, v8}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lg21/t;

    sget-object v0, Lj63/cf;->C:Lj63/cf;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lj63/cf;->N()Lg21/h;

    move-result-object v0

    invoke-static {v4, v0}, Lg21/p;->N(Lg21/r;Lg21/n;)Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KS:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj69/k;

    check-cast v0, Lj69/b;

    invoke-virtual {v0, p0, p2}, Lj69/b;->B(Landroid/app/Activity;Z)Li02/dl;

    move-result-object v2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x23

    if-lt v0, v1, :cond_1

    :try_start_0
    invoke-virtual {v2}, Li02/dl;->BZ()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    new-instance v3, Lp51/l;

    invoke-direct {v3, v0}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    :goto_0
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    instance-of v1, v3, Lp51/l;

    if-eqz v1, :cond_0

    move-object v3, v0

    :cond_0
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_5

    :cond_1
    const-string v0, "com.anthropic.claude.intent.extra.FORWARDED_BY_DEEP_LINK"

    invoke-static {p1, v0, v8}, Lg28/c;->D(Landroid/content/Intent;Ljava/lang/String;Z)Z

    move-result v0

    iget-object v1, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KS:Lp51/h;

    invoke-interface {v1}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lj69/k;

    xor-int/lit8 v5, v0, 0x1

    invoke-virtual {p1}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    move-result-object v1

    :cond_2
    const-string v0, "com.anthropic.claude.mainactivity.AppOnlyCheckedShare"

    invoke-static {v1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    sget-object v0, Lj63/cf;->C:Lj63/cf;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lj63/cf;->L()Lg21/h;

    move-result-object v0

    invoke-static {v4, v0}, Lg21/p;->N(Lg21/r;Lg21/n;)Z

    move-result v7

    sget-object v0, Lg16/q;->C:Lg16/m;

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v1, Lj69/l;

    invoke-virtual {v0, v1, v8}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_3

    const-string v4, "mainactivity_share_refused"

    move-object v0, p1

    move-object v1, p0

    invoke-static/range {v0 .. v7}, Li93/m;->B6(Landroid/content/Intent;Lb6/s;Li02/dl;Lj69/k;Ljava/lang/String;ZZZ)V

    return-void

    :cond_3
    invoke-static {}, Lo80/k;->T()V

    return-void

    :cond_4
    new-instance v0, Lcom/anthropic/claude/core/di/DiException;

    const-string v1, "No global Di: call startDi { } first"

    invoke-direct {v0, v1, v8}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :cond_5
    return-void
.end method

.method public final BC()Z
    .locals 2

    invoke-virtual {p0}, Landroid/app/Activity;->isInMultiWindowMode()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v0, v0, Landroid/content/res/Configuration;->screenHeightDp:I

    const/16 v1, 0x1e0

    if-lt v0, v1, :cond_0

    const-class v0, Landroid/view/accessibility/AccessibilityManager;

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/accessibility/AccessibilityManager;

    invoke-virtual {v0}, Landroid/view/accessibility/AccessibilityManager;->isTouchExplorationEnabled()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final BD()V
    .locals 3

    new-instance v0, Lg59/m;

    const-string v1, "this window showed a screen before its session loaded"

    invoke-direct {v0, v1}, Lg59/m;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->LB:Lb70/w;

    invoke-virtual {v1, v0}, Lb70/w;->P(Lg59/m;)V

    iget-object p0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->K5:Lz9/c7;

    invoke-virtual {p0}, Lz9/c7;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh94/cn;

    iget-object v0, v0, Lh94/cn;->C:Lh9/cj;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    sget-object v2, Lj07/k;->M:Lj07/k;

    iget-object v0, v2, Lj07/k;->G:Ljava/lang/Long;

    if-nez v0, :cond_0

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, v2, Lj07/k;->G:Ljava/lang/Long;

    invoke-virtual {v2}, Lj07/k;->C()Ld54/mw;

    move-result-object v0

    iput-object v0, v2, Lj07/k;->K:Ld54/mw;

    :cond_0
    const-class v0, Ld54/bn5;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld54/bn5;

    invoke-interface {v0}, Ld54/bn5;->start()V

    sget-object v0, Landroid/graphics/Bitmap$Config;->ALPHA_8:Landroid/graphics/Bitmap$Config;

    const/16 v1, 0x40

    invoke-static {v1, v1, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->prepareToDraw()V

    return-void
.end method

.method public final BF()Ljava/lang/String;
    .locals 11

    iget-object v3, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->LD:Ld45/q;

    const/4 v9, 0x0

    if-eqz v3, :cond_11

    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->LF:Lh81/b1;

    if-eqz v0, :cond_10

    invoke-virtual {v0}, Lh81/b1;->invoke()Ljava/lang/Object;

    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v1, Ld54/w7;

    invoke-virtual {v0, v1, v9}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld54/w7;

    invoke-virtual {v0}, Ld54/w7;->B()Ljava/lang/Boolean;

    move-result-object v0

    if-eqz v0, :cond_10

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    iput-object v9, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->LF:Lh81/b1;

    goto/16 :goto_4

    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v1, v0, Landroid/content/res/Configuration;->keyboard:I

    const/4 v2, 0x2

    const/4 v10, 0x1

    if-ne v1, v2, :cond_1

    iget v0, v0, Landroid/content/res/Configuration;->hardKeyboardHidden:I

    if-ne v0, v10, :cond_1

    iput-object v9, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->LF:Lh81/b1;

    goto/16 :goto_4

    :cond_1
    const-class v0, Lg56/b9;

    invoke-static {v0, v9}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg56/b9;

    invoke-virtual {v0}, Lg56/b9;->N()Lg56/k;

    move-result-object v0

    sget-object v1, Lg56/k;->CH:Lg56/k;

    if-eq v0, v1, :cond_3

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1d

    if-lt v0, v1, :cond_3

    invoke-static {}, Lj93/bh;->BF()Ljava/util/ArrayList;

    move-result-object v5

    sget-object v0, Lj93/bv;->B:Lj93/bv;

    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_3

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v6

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v6, :cond_3

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/2addr v4, v10

    check-cast v0, Lj93/bw;

    sget-object v1, Lj93/bv;->D:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v1, v0}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp90/bd;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    invoke-static {v0}, Lj93/bv;->H(Lp90/bd;)Ljava/util/Map;

    move-result-object v1

    :cond_2
    if-eqz v1, :cond_10

    goto :goto_0

    :cond_3
    const-class v0, Li36/j;

    invoke-static {v0, v9}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Li36/j;

    const-class v0, Li36/dc;

    invoke-static {v0, v9}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Li36/dc;

    iget-object v4, v3, Ld45/q;->B:Ld45/bh;

    if-eqz v4, :cond_10

    iget-object v0, v3, Ld45/q;->D:Lb7/b0;

    invoke-virtual {v0}, Lb7/b0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_4

    const/4 v4, 0x0

    :cond_4
    if-eqz v4, :cond_10

    iget-object v7, v4, Ld45/bh;->KD:Ld48/b7;

    iget-object v5, v4, Ld45/bh;->LF:Ld45/bm;

    if-eqz v5, :cond_9

    iget v0, v5, Ld45/bm;->C:I

    iget-object v1, v7, Ld48/b7;->F:Lh9/cf;

    invoke-virtual {v1}, Lh9/cf;->N()I

    move-result v1

    if-ne v0, v1, :cond_5

    iget-object v0, v4, Ld45/bh;->KC:Lg33/n;

    invoke-interface {v0}, Lg33/n;->D()Z

    move-result v0

    if-eqz v0, :cond_6

    :cond_5
    const/4 v5, 0x0

    :cond_6
    if-eqz v5, :cond_9

    iget-object v0, v5, Ld45/bm;->B:Ljava/lang/String;

    iget-object v1, v7, Ld48/b7;->D:Lj4/b1;

    new-instance v2, Lk32/dg;

    invoke-direct {v2, v0}, Lk32/dg;-><init>(Ljava/lang/String;)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    invoke-virtual {v1, v2, v0}, Lj4/b1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iput-boolean v9, v7, Ld48/b7;->H:Z

    iget-object v1, v4, Ld45/bh;->LD:Lp90/b0;

    if-eqz v1, :cond_7

    invoke-virtual {v1, v0}, Lp90/cm;->C5(Ljava/lang/Object;)Z

    move-result v0

    if-eq v0, v10, :cond_8

    :cond_7
    const/4 v0, 0x7

    invoke-static {v4, v9, v0}, Ld45/bh;->PD(Ld45/bh;ZI)V

    :cond_8
    iget-object v5, v5, Ld45/bm;->B:Ljava/lang/String;

    goto :goto_1

    :cond_9
    const/4 v5, 0x0

    :goto_1
    if-eqz v5, :cond_10

    invoke-virtual {v3}, Ld45/q;->B()V

    new-instance v7, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$Bootstrapped;

    sget-object v0, Lc67/p;->CP:Lc67/p;

    invoke-direct {v7, v5, v0}, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$Bootstrapped;-><init>(Ljava/lang/String;Lc67/p;)V

    iput-object v7, v3, Ld45/q;->F:Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$Bootstrapped;

    new-instance v4, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;

    invoke-direct {v4, v5, v0}, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;-><init>(Ljava/lang/String;Lc67/p;)V

    iget-boolean v0, v3, Ld45/q;->C:Z

    if-nez v0, :cond_a

    invoke-static {v8, v4}, Li36/bj;->Q(Li36/dc;Lg32/j;)V

    :cond_a
    if-eqz v0, :cond_b

    const/4 v4, 0x0

    :cond_b
    const/4 v0, 0x0

    if-eqz v4, :cond_c

    invoke-static {v4}, Li36/bj;->T(Lg32/j;)Li36/c;

    move-result-object v0

    :cond_c
    invoke-static {v7}, Li36/bj;->T(Lg32/j;)Li36/c;

    move-result-object v1

    filled-new-array {v0, v1}, [Li36/c;

    move-result-object v0

    invoke-static {v0}, Lp52/t;->C0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    iput-object v4, v6, Li36/j;->CP:Ljava/util/List;

    move-object v5, v4

    check-cast v5, Ljava/util/ArrayList;

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v8

    const/4 v0, 0x0

    :goto_2
    if-ge v0, v8, :cond_d

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    add-int/2addr v0, v10

    check-cast v1, Li36/c;

    invoke-virtual {v6, v3, v1}, Li36/j;->H(Ljava/lang/Object;Li36/c;)V

    goto :goto_2

    :cond_d
    iget-object v0, v6, Li36/j;->CN:Lp93/cf;

    iget-object v0, v0, Lp93/cf;->CF:Lp93/cz;

    invoke-interface {v0}, Lp93/cz;->getValue()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v4}, Lp52/b2;->CF(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_e

    sget-object v0, Lp52/b9;->CF:Lp52/b9;

    iput-object v0, v6, Li36/j;->CP:Ljava/util/List;

    :cond_e
    iget-object v0, v7, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$Bootstrapped;->C:Lc67/p;

    invoke-static {v0}, Lh47/d;->C3(Lc67/p;)V

    iput-object v9, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->LF:Lh81/b1;

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    iget-boolean v0, v3, Ld45/q;->C:Z

    if-eqz v0, :cond_f

    const-string v0, "on_create_reopened"

    goto :goto_3

    :cond_f
    const-string v0, "on_create_opened"

    :goto_3
    const-string v1, "session_load_start"

    invoke-static {v0, v1}, Lg59/b1;->B(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v1, Li36/cg;

    invoke-virtual {v0, v1, v9}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Li36/cg;

    iget-object v0, v4, Li36/cg;->B:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    iget-object v0, v4, Li36/cg;->C:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    iget-object v0, v4, Li36/cg;->D:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    iget-object v0, v4, Li36/cg;->F:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    iget-object v0, v4, Li36/cg;->G:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->BD()V

    :cond_10
    :goto_4
    iget-object v0, v3, Ld45/q;->F:Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$Bootstrapped;

    if-eqz v0, :cond_11

    iget-object v0, v0, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$Bootstrapped;->B:Ljava/lang/String;

    return-object v0

    :cond_11
    return-object v9
.end method

.method public final BG(Z)V
    .locals 5

    const-class v0, Lg12/b;

    const/4 v2, 0x0

    invoke-static {v0, v2}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg12/b;

    const-class v0, Lg12/j;

    invoke-static {v0, v2}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    new-instance v1, Lh94/cb;

    invoke-direct {v1, p0, p1, v2}, Lh94/cb;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;ZLp58/f;)V

    const/4 v4, 0x2

    invoke-static {v3, v0, v2, v1, v4}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    return-void
.end method

.method public final BH(Lk26/g;Ljava/lang/String;Ljava/lang/String;)V
    .locals 7

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B0()Lc68/b1;

    move-result-object v0

    new-instance v1, Lc70/n2;

    const/4 v2, 0x5

    const/16 v3, 0x18

    invoke-direct {v1, v2, v3}, Lc70/n2;-><init>(IB)V

    invoke-static {v0, v1}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    invoke-static {p1}, Lcom/anthropic/claude/mainactivity/MainActivity;->BM(Lk26/g;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_1

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Lg74/b1;

    iget v0, v0, Lg74/b1;->B:I

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B6()I

    move-result v1

    if-eq v0, v1, :cond_0

    :cond_1
    check-cast v3, Lg74/b1;

    if-eqz v3, :cond_2

    iget v0, v3, Lg74/b1;->B:I

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/mainactivity/MainActivity;->X(I)V

    return-void

    :cond_2
    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    const-string v1, "com.anthropic.claude.intent.extra.SOURCE"

    const-string v2, "NewWindow"

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Ld98/zs;->B5(Ljava/lang/Object;)I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_6

    const-string v4, "com.anthropic.claude.intent.extra.ORGANIZATION_ID"

    const-string v5, "com.anthropic.claude.intent.extra.ACCOUNT_ID"

    if-eqz v0, :cond_4

    const/4 v1, 0x1

    if-ne v0, v1, :cond_5

    check-cast p1, Lk26/f;

    iget-object v6, p1, Lk26/f;->C:Ljava/lang/String;

    iget-object v0, p1, Lk26/f;->B:Lk26/bk;

    sget-object v1, Lk26/bk;->CF:Lk26/bk;

    const/4 v2, 0x1

    if-eq v0, v1, :cond_3

    const/4 v2, 0x0

    :cond_3
    const-string v0, "com.anthropic.claude.intent.extra.COWORK_SESSION"

    invoke-virtual {v3, v0, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "com.anthropic.claude.intent.extra.SESSION_ID"

    invoke-virtual {v0, v1, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {v0, v5, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {v0, v4, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto :goto_0

    :cond_4
    check-cast p1, Lk26/c;

    iget-object v0, p1, Lk26/c;->B:Ljava/lang/String;

    const-string v1, "com.anthropic.claude.intent.extra.CHAT_ID"

    invoke-virtual {v3, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {v3, v5, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {v3, v4, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    :cond_5
    :goto_0
    invoke-static {p0, v3}, Lf89/p;->C1(Lb6/s;Landroid/content/Intent;)Landroid/content/Intent;

    move-result-object v0

    invoke-static {p0, v0}, Lj77/w;->BS(Landroid/app/Activity;Landroid/content/Intent;)V

    return-void

    :cond_6
    invoke-static {}, Lo80/k;->X()V

    return-void
.end method

.method public final BK(Landroid/content/Intent;ILandroid/os/Bundle;)V
    .locals 2

    :try_start_0
    invoke-super {p0, p1, p2, p3}, Lcom/anthropic/claude/ui/composeactivity/b;->startActivityForResult(Landroid/content/Intent;ILandroid/os/Bundle;)V
    :try_end_0
    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    if-ltz p2, :cond_0

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B9(Ljava/lang/NullPointerException;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-void

    :cond_0
    throw v0
.end method

.method public final BL()V
    .locals 4

    :try_start_0
    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KM:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg74/bb;

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B6()I

    move-result v0

    new-instance v1, Lg74/b1;

    invoke-direct {v1, v0}, Lg74/b1;-><init>(I)V

    invoke-static {v1}, Lp52/v;->B1(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    invoke-interface {v3, v0}, Lg74/bb;->B(Ljava/util/Set;)Lg74/d;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B0()Lc68/b1;

    move-result-object v0

    new-instance v1, Lc70/n2;

    invoke-static {p0}, Lf89/p;->C2(Lcom/anthropic/claude/mainactivity/MainActivity;)I

    move-result p0

    const/16 v2, 0x18

    invoke-direct {v1, p0, v2}, Lc70/n2;-><init>(IB)V

    invoke-static {v0, v1}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    :cond_0
    return-void

    :catch_0
    move-exception v0

    sget-object v1, Lg59/b1;->B:Lg59/b1;

    sget-object v1, Lg59/z;->CG:Lg59/z;

    const-string v2, "Couldn\'t list the app\'s windows to count a New window start"

    const/16 v3, 0x8

    invoke-static {v0, v2, v1, v3}, Lg59/b1;->L(Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;I)V

    return-void
.end method

.method public final K()V
    .locals 0

    return-void
.end method

.method public final P(Z)V
    .locals 2

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B1()Lg74/n;

    move-result-object v0

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B6()I

    move-result v1

    invoke-virtual {v0, v1, p1}, Lg74/n;->H(IZ)V

    if-eqz p1, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KK:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li51/m;

    invoke-virtual {v0, p0}, Li51/m;->H(Lcom/anthropic/claude/ui/composeactivity/b;)V

    :cond_0
    return-void
.end method

.method public final S()V
    .locals 5

    const-wide/16 v1, 0x0

    invoke-static {v1, v2}, Lk3/k;->B7(J)I

    move-result v0

    invoke-static {v1, v2}, Lk3/k;->B7(J)I

    move-result v1

    new-instance v2, Lb6/bp;

    const/4 v4, 0x0

    invoke-direct {v2, v4}, Lb6/bp;-><init>(B)V

    new-instance v3, Lb6/br;

    invoke-direct {v3, v0, v1, v2, v4}, Lb6/br;-><init>(IILp69/g;I)V

    const/4 v0, 0x1

    invoke-static {p0, v4, v3, v0}, Lb6/z;->C(Lb6/s;Lb6/br;Lb6/br;I)V

    return-void
.end method

.method public final W(Lh9/m;I)V
    .locals 7

    check-cast p1, Lh9/bf;

    const v0, -0x53f9adb2

    invoke-virtual {p1, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p2, 0x6

    move v1, p2

    if-nez v0, :cond_1

    invoke-virtual {p1, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x2

    if-eqz v0, :cond_0

    const/4 v1, 0x4

    :cond_0
    or-int/2addr v1, p2

    :cond_1
    and-int/lit8 v0, v1, 0x3

    const/4 v2, 0x0

    const/4 v6, 0x2

    if-eq v0, v6, :cond_2

    const/4 v2, 0x1

    :cond_2
    and-int/lit8 v0, v1, 0x1

    invoke-virtual {p1, v2, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_9

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B1()Lg74/n;

    move-result-object v0

    invoke-virtual {v0}, Lg74/n;->N()Ljava/util/Set;

    move-result-object v4

    check-cast v4, Ljava/lang/Iterable;

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B1()Lg74/n;

    move-result-object v5

    instance-of v0, v4, Ljava/util/Collection;

    const/4 v2, 0x0

    const/4 v3, 0x0

    if-eqz v0, :cond_3

    move-object v0, v4

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_5

    :cond_3
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg74/b1;

    iget v1, v0, Lg74/b1;->B:I

    iget-object v1, v5, Lg74/n;->Q:Lh9/cj;

    invoke-virtual {v1}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map;

    invoke-interface {v1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    add-int/lit8 v3, v3, 0x1

    if-gez v3, :cond_4

    invoke-static {}, Lp52/v;->B2()V

    throw v2

    :cond_5
    if-ge v3, v6, :cond_6

    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_a

    new-instance v0, Lh94/c7;

    invoke-direct {v0, p0, p2, v2}, Lh94/c7;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;IB)V

    :goto_0
    iput-object v0, v3, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_6
    invoke-virtual {p1, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_7

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v3, v0, :cond_8

    :cond_7
    new-instance v3, Lh94/c8;

    invoke-direct {v3, p0}, Lh94/c8;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;)V

    invoke-virtual {p1, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8
    check-cast v3, Lp69/j;

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    invoke-static {p1, v0, v3}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    goto :goto_1

    :cond_9
    invoke-virtual {p1}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_a

    new-instance v0, Lh94/c7;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p2, v1}, Lh94/c7;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;IB)V

    goto :goto_0

    :cond_a
    return-void
.end method

.method public final X(I)V
    .locals 5

    invoke-static {p0}, Lz9/c0;->G(Lz9/b4;)Lz9/z;

    move-result-object v3

    const-class v0, Lg12/j;

    const/4 v2, 0x0

    invoke-static {v0, v2}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    new-instance v1, Lh94/c9;

    invoke-direct {v1, p0, p1, v2}, Lh94/c9;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;IB)V

    const/4 v4, 0x2

    invoke-static {v3, v0, v2, v1, v4}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    return-void
.end method

.method public final Z()Z
    .locals 2

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v0, v0, Landroid/content/res/Configuration;->screenWidthDp:I

    const/16 v1, 0x258

    if-ge v0, v1, :cond_0

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->BC()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 9

    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KG:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg29/n;

    iget-object v1, v0, Lg29/n;->B:Lg62/c;

    invoke-interface {v1}, Lg62/c;->G()J

    move-result-wide v1

    iput-wide v1, v0, Lg29/n;->C:J

    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KH:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lh24/cj;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    const/4 v1, 0x1

    const/4 v8, 0x0

    if-eqz v0, :cond_1

    if-ne v0, v1, :cond_3

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getEventTime()J

    move-result-wide v0

    iget-object v4, v3, Lh24/cj;->J:[I

    if-eqz v4, :cond_3

    iget-wide v5, v3, Lh24/cj;->K:J

    sub-long/2addr v0, v5

    long-to-int v0, v0

    array-length v1, v4

    add-int/lit8 v2, v1, 0x1

    invoke-static {v4, v2}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v5

    aput v0, v5, v1

    iput-object v8, v3, Lh24/cj;->J:[I

    iget-object v4, v3, Lh24/cj;->H:Lp52/s;

    monitor-enter v4

    :try_start_0
    iget-object v0, v3, Lh24/cj;->H:Lp52/s;

    iget v1, v0, Lp52/s;->CH:I

    const/16 v2, 0x20

    if-ne v1, v2, :cond_0

    invoke-virtual {v0}, Lp52/s;->removeFirst()Ljava/lang/Object;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    iget-object v0, v3, Lh24/cj;->H:Lp52/s;

    invoke-virtual {v0, v5}, Lp52/s;->addLast(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v4

    goto :goto_2

    :goto_1
    monitor-exit v4

    throw v0

    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getFlags()I

    move-result v5

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getEventTime()J

    move-result-wide v6

    const/4 v0, 0x5

    new-array v4, v0, [I

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getDeviceId()I

    move-result v0

    aput v0, v4, v8

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getSource()I

    move-result v0

    aput v0, v4, v1

    invoke-virtual {p1, v8}, Landroid/view/MotionEvent;->getToolType(I)I

    move-result v0

    const/4 v1, 0x2

    aput v0, v4, v1

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPressure()F

    move-result v0

    const/high16 v1, 0x447a0000    # 1000.0f

    mul-float/2addr v0, v1

    float-to-int v0, v0

    const/4 v2, 0x3

    aput v0, v4, v2

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getSize()F

    move-result v0

    mul-float/2addr v0, v1

    float-to-int v0, v0

    const/4 v1, 0x4

    aput v0, v4, v1

    invoke-virtual {v3, v5}, Lh24/cj;->B(I)Z

    move-result v0

    if-nez v0, :cond_2

    const/4 v4, 0x0

    :cond_2
    iput-object v4, v3, Lh24/cj;->J:[I

    iput-wide v6, v3, Lh24/cj;->K:J

    :cond_3
    :goto_2
    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->L3:Lp69/b;

    if-eqz v0, :cond_4

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    :cond_4
    iput-object v8, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->L3:Lp69/b;

    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KD:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj89/j;

    invoke-virtual {v0, p1}, Lj89/j;->C(Landroid/view/MotionEvent;)V

    invoke-super {p0, p1}, Lcom/anthropic/claude/ui/composeactivity/b;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    iget-object p0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KD:Lp51/p;

    invoke-virtual {p0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj89/j;

    invoke-virtual {v0}, Lj89/j;->B()V

    return p1
.end method

.method public final onApplyThemeResource(Landroid/content/res/Resources$Theme;IZ)V
    .locals 2

    iput p2, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->LK:I

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v0, v0, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v0, v0, 0x30

    iput v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->LL:I

    invoke-super {p0, p1, p2, p3}, Landroid/view/ContextThemeWrapper;->onApplyThemeResource(Landroid/content/res/Resources$Theme;IZ)V

    const v0, 0x7f1502ea

    const/4 v1, 0x1

    invoke-virtual {p1, v0, v1}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 4

    invoke-super {p0}, Lcom/anthropic/claude/ui/composeactivity/b;->onAttachedToWindow()V

    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->LD:Ld45/q;

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B2()Lg45/k;

    move-result-object v0

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v3, v0, Lg45/k;->T:Lg45/n;

    if-eqz v3, :cond_1

    iget-object v0, v3, Lg45/n;->B:Landroid/view/Window;

    if-eq v0, v1, :cond_0

    const/4 v3, 0x0

    :cond_0
    if-eqz v3, :cond_1

    const/4 v0, 0x1

    iput-boolean v0, v3, Lg45/n;->G:Z

    invoke-virtual {v3}, Lg45/n;->B()V

    :cond_1
    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->BF()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    iput-object v1, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->LF:Lh81/b1;

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1e

    if-lt v1, v2, :cond_2

    iget-object p0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->LG:Lh94/bp;

    if-eqz p0, :cond_2

    invoke-virtual {p0, v0}, Lh94/bp;->Z(Ljava/lang/String;)V

    :cond_2
    return-void
.end method

.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 3

    invoke-super {p0, p1}, Lb6/s;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->L3:Lp69/b;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    :cond_0
    const/4 v2, 0x0

    iput-object v2, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->L3:Lp69/b;

    iget p1, p1, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v0, p1, 0x30

    iget v1, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->LL:I

    if-ne v0, v1, :cond_1

    return-void

    :cond_1
    invoke-virtual {p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v1, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->LK:I

    invoke-virtual {p0, v0, v1, v2}, Lcom/anthropic/claude/mainactivity/MainActivity;->onApplyThemeResource(Landroid/content/res/Resources$Theme;IZ)V

    invoke-virtual {p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v0

    const v1, 0x1010054

    filled-new-array {v1}, [I

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    move-result-object v0

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p0

    invoke-virtual {v0, v2}, Landroid/content/res/TypedArray;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    invoke-virtual {p0, v1}, Landroid/view/Window;->setBackgroundDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {v0}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 23

    .line 64
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lg28/c;->C(Landroid/content/Intent;)V

    .line 65
    sget v9, Landroid/os/Build$VERSION;->SDK_INT:I

    move-object/from16 v8, p0

    const/16 v0, 0x1e

    const/16 v10, 0xb

    const/16 v20, 0x0

    if-lt v9, v0, :cond_6

    .line 66
    sget-object v3, Lh94/br;->K:Lh94/br;

    if-eqz v3, :cond_3

    .line 67
    sput-object v20, Lh94/br;->K:Lh94/br;

    .line 68
    iget-object v4, v3, Lh94/br;->F:Le54/cm;

    if-eqz v4, :cond_2

    .line 69
    iget-object v0, v3, Lh94/br;->J:Lh94/bx;

    .line 70
    invoke-virtual {v0}, Lh94/bx;->G()Z

    move-result v0

    if-eqz v0, :cond_0

    if-nez p1, :cond_0

    .line 71
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "android.intent.category.LAUNCHER"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->hasCategory(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-static {v0}, Lh94/b;->J(Landroid/content/Intent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lf89/p;->BK(Landroid/content/Intent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->Z()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->isTaskRoot()Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    const/4 v4, 0x0

    :cond_1
    if-eqz v4, :cond_2

    .line 72
    invoke-virtual {v4, v8}, Le54/cm;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh94/bp;

    goto :goto_0

    .line 73
    :cond_2
    invoke-static/range {p0 .. p0}, Lb6/b4;->N(Lcom/anthropic/claude/mainactivity/MainActivity;)Ljava/util/concurrent/Executor;

    move-result-object v4

    .line 74
    iget-object v0, v3, Lh94/br;->J:Lh94/bx;

    .line 75
    new-instance v1, Ld37/db;

    const/16 v2, 0x1a

    invoke-direct {v1, v2}, Ld37/db;-><init>(B)V

    const/4 v2, 0x4

    invoke-static {v0, v8, v1, v2}, Lh94/bx;->J(Lh94/bx;Landroid/app/Activity;Ld37/db;I)V

    new-instance v1, Lb6/p;

    invoke-direct {v1, v0, v10}, Lb6/p;-><init>(Ljava/lang/Object;B)V

    invoke-interface {v4, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    :cond_3
    const/4 v0, 0x0

    .line 76
    :goto_0
    iput-object v0, v8, Lcom/anthropic/claude/mainactivity/MainActivity;->LG:Lh94/bp;

    .line 77
    sget-object v0, Ld57/c;->C:Ld54/v4;

    if-eqz v0, :cond_4

    sput-object v20, Ld57/c;->C:Ld54/v4;

    invoke-virtual {v0}, Ld54/v4;->invoke()Ljava/lang/Object;

    .line 78
    :cond_4
    sget-object v0, Ld57/c;->D:Ld57/g;

    if-eqz v0, :cond_5

    sput-object v20, Ld57/c;->D:Ld57/g;

    invoke-virtual {v0}, Ld57/g;->invoke()Ljava/lang/Object;

    .line 79
    :cond_5
    sput-object v20, Ld57/c;->F:Ld38/f5;

    .line 80
    :cond_6
    invoke-static/range {p0 .. p0}, Lg28/c;->Z(Lb6/s;)V

    .line 81
    sget-object v0, Lg16/q;->C:Lg16/m;

    const/4 v15, 0x0

    if-nez v0, :cond_8

    .line 82
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lh94/b;->L(Landroid/app/Application;)V

    .line 83
    invoke-super {v8, v15}, Lcom/anthropic/claude/ui/composeactivity/b;->onCreate(Landroid/os/Bundle;)V

    .line 84
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-nez v0, :cond_7

    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->finishAndRemoveTask()V

    .line 85
    :cond_7
    invoke-static {}, Landroid/os/Process;->myPid()I

    move-result v0

    invoke-static {v0}, Landroid/os/Process;->killProcess(I)V

    return-void

    :cond_8
    const/4 v5, 0x3

    const/4 v7, 0x2

    if-nez p1, :cond_d

    .line 86
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lf89/p;->BK(Landroid/content/Intent;)Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lg28/c;->V(Landroid/content/Intent;)Z

    move-result v0

    if-nez v0, :cond_a

    .line 87
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B4()Lh94/cr;

    move-result-object v0

    check-cast v0, Lh94/cs;

    invoke-virtual {v0}, Lh94/cs;->B()Z

    move-result v0

    if-eqz v0, :cond_b

    .line 88
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B4()Lh94/cr;

    move-result-object v0

    check-cast v0, Lh94/cs;

    invoke-virtual {v0}, Lh94/cs;->C()Z

    move-result v0

    if-nez v0, :cond_9

    invoke-virtual {v8, v7}, Lcom/anthropic/claude/mainactivity/MainActivity;->B8(I)Z

    move-result v0

    goto :goto_2

    .line 89
    :cond_9
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->BL()V

    :cond_a
    :goto_1
    const/4 v0, 0x0

    goto :goto_2

    .line 90
    :cond_b
    const-class v0, Lg56/b9;

    .line 91
    invoke-static {v0, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    .line 92
    check-cast v0, Lg56/b9;

    .line 93
    invoke-virtual {v0}, Lg56/b9;->R()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_c

    .line 94
    invoke-virtual {v8, v5}, Lcom/anthropic/claude/mainactivity/MainActivity;->B8(I)Z

    move-result v0

    goto :goto_2

    .line 95
    :cond_c
    iget-object v0, v8, Lcom/anthropic/claude/mainactivity/MainActivity;->LB:Lb70/w;

    .line 96
    iput v7, v0, Lb70/w;->CG:I

    goto :goto_1

    :goto_2
    if-eqz v0, :cond_d

    .line 97
    invoke-super {v8, v15}, Lcom/anthropic/claude/ui/composeactivity/b;->onCreate(Landroid/os/Bundle;)V

    .line 98
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->finishAndRemoveTask()V

    return-void

    :cond_d
    const/16 v6, 0x1f

    if-lt v9, v6, :cond_e

    .line 99
    iget-object v0, v8, Lcom/anthropic/claude/mainactivity/MainActivity;->KP:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg74/x;

    .line 100
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B6()I

    move-result v1

    invoke-interface {v0, v1}, Lg74/x;->B(I)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, v8, Lcom/anthropic/claude/mainactivity/MainActivity;->L2:Ljava/lang/Boolean;

    .line 101
    :cond_e
    iget-object v0, v8, Lcom/anthropic/claude/mainactivity/MainActivity;->L2:Ljava/lang/Boolean;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_f

    .line 102
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B3()Li58/q;

    move-result-object v0

    const-string v1, "listed_own_task_on_build"

    .line 103
    iget-object v0, v0, Li58/q;->B:Landroid/content/SharedPreferences;

    .line 104
    invoke-interface {v0, v1, v15}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 105
    sget-object v1, Landroid/os/Build;->FINGERPRINT:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v22

    .line 106
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    .line 107
    sget-object v16, Lg59/z;->CF:Lg59/z;

    .line 108
    const-string v17, "MainActivity: Android doesn\'t list this window\'s task among Claude\'s tasks"

    .line 109
    const-string v0, "closes_window"

    invoke-static/range {v22 .. v22}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    .line 110
    new-instance v3, Lg59/b2;

    invoke-direct {v3, v0, v1}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    .line 111
    const-string v0, "task_root"

    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->isTaskRoot()Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    .line 112
    new-instance v4, Lg59/b2;

    invoke-direct {v4, v0, v1}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    .line 113
    const-string v0, "launcher_category"

    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v1

    const-string v2, "android.intent.category.LAUNCHER"

    invoke-virtual {v1, v2}, Landroid/content/Intent;->hasCategory(Ljava/lang/String;)Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    .line 114
    new-instance v2, Lg59/b2;

    invoke-direct {v2, v0, v1}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    .line 115
    filled-new-array {v3, v4, v2}, [Lg59/b2;

    move-result-object v18

    .line 116
    const-string v0, "main_window_outside_claudes_tasks"

    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v19

    const/16 v21, 0x30

    .line 117
    invoke-static/range {v16 .. v21}, Lg59/b1;->P(Lg59/z;Ljava/lang/String;[Lg59/b2;Ljava/util/List;Ljava/lang/Throwable;I)V

    if-eqz v22, :cond_f

    .line 118
    invoke-super {v8, v15}, Lcom/anthropic/claude/ui/composeactivity/b;->onCreate(Landroid/os/Bundle;)V

    .line 119
    invoke-static/range {p0 .. p0}, Lf07/bv;->R(Landroid/app/Activity;)Landroid/content/Intent;

    move-result-object v0

    const/high16 v1, 0x1000000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v8, v0}, Lj77/w;->BS(Landroid/app/Activity;Landroid/content/Intent;)V

    .line 120
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->finish()V

    return-void

    .line 121
    :cond_f
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-static {v0}, Lh94/b;->J(Landroid/content/Intent;)Z

    move-result v0

    if-eqz v0, :cond_10

    .line 122
    const-class v0, Ld54/m5;

    .line 123
    invoke-static {v0, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    .line 124
    check-cast v0, Ld54/m5;

    .line 125
    iget-object v0, v0, Ld54/m5;->CF:Lc09/b6;

    invoke-virtual {v0}, Lc09/b6;->B7()V

    :cond_10
    const/16 v0, 0x21

    if-lt v9, v0, :cond_11

    .line 126
    const-class v0, Ld54/bz;

    .line 127
    invoke-static {v0, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    .line 128
    check-cast v0, Ld54/bz;

    .line 129
    invoke-static/range {p0 .. p0}, Lz9/c0;->G(Lz9/b4;)Lz9/z;

    move-result-object v1

    iget-object v0, v0, Ld54/bz;->B:Lp90/b4;

    new-instance v2, Lc69/g;

    invoke-direct {v2, v8, v15, v10}, Lc69/g;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 130
    invoke-static {v1, v0, v15, v2, v7}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    .line 131
    :cond_11
    sget-object v0, Lj93/cw;->B:Lj93/cw;

    invoke-static {}, Lj93/cw;->B()Z

    move-result v0

    const/4 v12, 0x1

    if-eqz v0, :cond_12

    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v0

    const v1, 0x7f150283

    invoke-virtual {v0, v1, v12}, Landroid/content/res/Resources$Theme;->applyStyle(IZ)V

    .line 132
    :cond_12
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v0, v6, :cond_13

    new-instance v21, Lq4/j;

    move-object/from16 v0, v21

    invoke-direct {v0, v8}, Lq4/j;-><init>(Landroid/app/Activity;)V

    goto :goto_3

    .line 133
    :cond_13
    new-instance v21, Le37/c6;

    move-object/from16 v0, v21

    invoke-direct {v0, v8}, Le37/c6;-><init>(Landroid/app/Activity;)V

    .line 134
    :goto_3
    invoke-virtual/range {v21 .. v21}, Le37/c6;->W()V

    .line 135
    invoke-super/range {p0 .. p1}, Lcom/anthropic/claude/ui/composeactivity/b;->onCreate(Landroid/os/Bundle;)V

    .line 136
    const-class v0, Ld54/b5;

    .line 137
    invoke-static {v0, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    .line 138
    check-cast v0, Ld54/b5;

    .line 139
    iget-object v0, v0, Ld54/b5;->B:Lc09/b6;

    invoke-virtual {v0}, Lc09/b6;->B7()V

    const/4 v0, 0x1

    if-nez p1, :cond_14

    const/4 v0, 0x0

    .line 140
    :cond_14
    sget-wide v1, Lj07/t;->C:J

    const-wide/16 v3, -0x1

    cmp-long v1, v1, v3

    if-nez v1, :cond_15

    .line 141
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v1

    sput-wide v1, Lj07/t;->C:J

    .line 142
    sput-boolean v0, Lj07/t;->D:Z

    :cond_15
    if-ge v9, v6, :cond_16

    .line 143
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "android.intent.category.LAUNCHER"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->hasCategory(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_16

    sget-object v0, Lg81/s;->D:Lp51/p;

    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 144
    const-string v1, "com.anthropic.claude.intent.extra.LINK_HAND_OFF_ID"

    invoke-static {v0, v1}, Lg28/c;->R(Landroid/content/Intent;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_16

    .line 145
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "com.anthropic.claude.intent.extra.START_CHAT_MODE"

    invoke-static {v0, v1}, Lg28/c;->R(Landroid/content/Intent;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_16

    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lh94/b;->H(Landroid/content/Intent;)Z

    move-result v0

    if-nez v0, :cond_16

    .line 146
    invoke-virtual/range {p0 .. p0}, Lb6/s;->getOnBackPressedDispatcher()Lb6/bl;

    move-result-object v0

    new-instance v1, Lh94/c1;

    invoke-direct {v1, v8, v5}, Lh94/c1;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;B)V

    invoke-static {v0, v15, v1, v5}, Lc00/h;->F(Lb6/bl;Lz9/b4;Lp69/g;I)Lb6/bm;

    .line 147
    :cond_16
    iget-object v0, v8, Lcom/anthropic/claude/mainactivity/MainActivity;->KQ:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj63/bb;

    .line 148
    iget v5, v0, Lj63/bb;->W:I

    .line 149
    invoke-static {}, Lcom/anthropic/claude/mainactivity/MainActivity;->BJ()Ljava/lang/String;

    move-result-object v9

    const/4 v11, 0x1

    if-eqz v9, :cond_18

    .line 150
    const-class v0, Lg33/m;

    .line 151
    invoke-static {v0, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    .line 152
    check-cast v0, Lg33/m;

    .line 153
    check-cast v0, Lh80/b1;

    .line 154
    invoke-virtual {v0, v9}, Lh80/b1;->D(Ljava/lang/String;)Lh80/b0;

    move-result-object v0

    .line 155
    iget-boolean v0, v0, Lh80/b0;->C:Z

    if-nez v0, :cond_17

    .line 156
    const-class v0, Lg56/b9;

    .line 157
    invoke-static {v0, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    .line 158
    check-cast v0, Lg56/b9;

    .line 159
    invoke-virtual {v0, v9}, Lg56/b9;->H(Ljava/lang/String;)Lg56/b;

    move-result-object v0

    if-eqz v0, :cond_18

    .line 160
    :cond_17
    iget-object v0, v8, Lcom/anthropic/claude/mainactivity/MainActivity;->KQ:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lj63/bb;

    .line 161
    iget-object v0, v8, Lcom/anthropic/claude/mainactivity/MainActivity;->KR:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj63/cj;

    .line 162
    new-instance v5, Lj63/ck;

    invoke-direct {v5, v0, v12}, Lj63/ck;-><init>(Lj63/cj;B)V

    .line 163
    iget-object v4, v3, Lj63/bb;->D:Lo88/f;

    .line 164
    monitor-enter v4

    .line 165
    :try_start_0
    invoke-virtual {v3}, Lj63/bb;->B8()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {v5, v0}, Lj63/ck;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 166
    monitor-exit v4

    goto/16 :goto_8

    :catchall_0
    move-exception v0

    monitor-exit v4

    throw v0

    .line 167
    :cond_18
    iget-object v0, v8, Lcom/anthropic/claude/mainactivity/MainActivity;->KQ:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj63/bb;

    .line 168
    invoke-virtual/range {p0 .. p1}, Lcom/anthropic/claude/ui/composeactivity/b;->R(Landroid/os/Bundle;)Landroid/os/Bundle;

    move-result-object v1

    .line 169
    iget-object v2, v8, Lcom/anthropic/claude/mainactivity/MainActivity;->KR:Lp51/h;

    invoke-interface {v2}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lj63/cj;

    if-eqz v1, :cond_2b

    .line 170
    const-string v2, "com.anthropic.claude.sharing.inbound.CHOOSER_SHARES"

    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v6

    if-eqz v6, :cond_2b

    .line 171
    const-string v1, "account"

    invoke-virtual {v6, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-nez v9, :cond_19

    const/4 v9, 0x0

    :cond_19
    invoke-static {v1, v9}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2b

    .line 172
    const-string v1, "shares"

    invoke-virtual {v6, v1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v7

    if-eqz v7, :cond_27

    .line 173
    const-string v1, "count"

    invoke-virtual {v7, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result v1

    invoke-static {v15, v1}, Lp76/v;->X(II)Lp76/n;

    move-result-object v1

    .line 174
    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 175
    invoke-virtual {v1}, Lp76/l;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_1a
    :goto_4
    move-object/from16 v1, v16

    check-cast v1, Lp76/m;

    .line 176
    iget-boolean v1, v1, Lp76/m;->CH:Z

    if-eqz v1, :cond_26

    move-object/from16 v1, v16

    .line 177
    check-cast v1, Lp52/bh;

    invoke-virtual {v1}, Lp52/bh;->nextInt()I

    move-result v1

    .line 178
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v7, v1}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v3

    const/4 v14, 0x0

    if-eqz v3, :cond_25

    .line 179
    const-string v12, "mime_type"

    const-string v13, "address"

    sget-object v1, Lj63/bw;->CG:Lp61/c;

    .line 180
    invoke-virtual {v1}, Lp52/h;->iterator()Ljava/util/Iterator;

    move-result-object v17

    :cond_1b
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const/4 v4, 0x0

    if-eqz v1, :cond_1c

    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v1, v4

    check-cast v1, Lj63/bw;

    .line 181
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v1

    const-string v2, "kind"

    invoke-virtual {v3, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1b

    :cond_1c
    check-cast v4, Lj63/bw;

    if-nez v4, :cond_1e

    :cond_1d
    const/4 v4, 0x0

    goto/16 :goto_5

    :cond_1e
    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    if-eqz v1, :cond_20

    if-eq v1, v11, :cond_1f

    .line 182
    new-instance v4, Lj63/m;

    .line 183
    invoke-virtual {v3, v13}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    if-eqz v13, :cond_1d

    .line 184
    const-string v1, "name"

    invoke-virtual {v3, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1d

    .line 185
    invoke-virtual {v3, v12}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_1d

    .line 186
    invoke-direct {v4, v13, v1, v2}, Lj63/m;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_5

    .line 187
    :cond_1f
    sget-object v1, Lj63/n;->K5:Ljava/util/List;

    .line 188
    invoke-virtual {v3, v13}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_1d

    .line 189
    const-string v1, "intent_mime_type"

    invoke-virtual {v3, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    if-eqz v13, :cond_1d

    .line 190
    invoke-virtual {v3, v12}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1d

    .line 191
    const-string v2, "sender_granted"

    invoke-virtual {v3, v2}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    move-result v2

    .line 192
    const-string v12, "waits_for_send"

    invoke-virtual {v3, v12}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    move-result v12

    .line 193
    invoke-static {v4, v13, v1, v2, v12}, Lj63/j;->B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZ)Lj63/n;

    move-result-object v4

    goto :goto_5

    .line 194
    :cond_20
    const-string v1, "text"

    invoke-virtual {v3, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    if-eqz v12, :cond_1d

    .line 195
    const-string v1, "source"

    invoke-virtual {v3, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    const/4 v4, 0x0

    if-eqz v13, :cond_23

    sget-object v1, Lc70/df;->K4:Lp61/c;

    .line 196
    invoke-virtual {v1}, Lp52/h;->iterator()Ljava/util/Iterator;

    move-result-object v17

    :cond_21
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const/4 v4, 0x0

    if-eqz v1, :cond_22

    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v1, v4

    check-cast v1, Lc70/df;

    .line 197
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v13}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_21

    .line 198
    :cond_22
    check-cast v4, Lc70/df;

    .line 199
    :cond_23
    const-string v1, "with_files"

    invoke-virtual {v3, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    move-result v1

    .line 200
    invoke-static {v12, v4, v1}, Lj63/j;->C(Ljava/lang/String;Lc70/df;Z)Lj63/bc_;

    move-result-object v4

    :goto_5
    if-eqz v4, :cond_25

    .line 201
    const-string v1, "key"

    invoke-virtual {v3, v1}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;)J

    move-result-wide v12

    const-string v1, "behind"

    invoke-virtual {v3, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_24

    const/4 v1, 0x0

    :cond_24
    new-instance v14, Lj63/b4;

    invoke-direct {v14, v12, v13, v4, v1}, Lj63/b4;-><init>(JLj63/x;Ljava/lang/String;)V

    :cond_25
    if-eqz v14, :cond_1a

    .line 202
    invoke-virtual {v9, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_4

    .line 203
    :cond_26
    new-instance v1, Lj63/b5;

    invoke-direct {v1, v9}, Lj63/b5;-><init>(Ljava/util/ArrayList;)V

    goto :goto_6

    .line 204
    :cond_27
    const-string v1, "keys"

    invoke-virtual {v6, v1}, Landroid/os/BaseBundle;->getLongArray(Ljava/lang/String;)[J

    move-result-object v2

    if-eqz v2, :cond_2b

    new-instance v1, Lj63/b6;

    invoke-static {v2}, Lp52/t;->D6([J)Ljava/util/List;

    move-result-object v2

    invoke-direct {v1, v2}, Lj63/b6;-><init>(Ljava/util/List;)V

    .line 205
    :goto_6
    const-string v2, "mark"

    const-wide/16 v3, 0x0

    invoke-virtual {v6, v2, v3, v4}, Landroid/os/BaseBundle;->getLong(Ljava/lang/String;J)J

    move-result-wide v2

    new-instance v4, Lj57/b0;

    .line 206
    iget-object v6, v10, Lj63/cj;->B:Landroid/content/SharedPreferences;

    const/16 v7, 0xc

    .line 207
    invoke-direct {v4, v6, v7, v15}, Lj57/b0;-><init>(Ljava/lang/Object;BB)V

    .line 208
    instance-of v6, v1, Lj63/b5;

    if-eqz v6, :cond_29

    move-object v6, v1

    check-cast v6, Lj63/b5;

    invoke-virtual {v6}, Lj63/b5;->B()Ljava/util/List;

    move-result-object v6

    .line 209
    new-instance v9, Ljava/util/ArrayList;

    const/16 v7, 0xa

    invoke-static {v6, v7}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-direct {v9, v7}, Ljava/util/ArrayList;-><init>(I)V

    .line 210
    check-cast v6, Ljava/util/ArrayList;

    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v10

    const/4 v7, 0x0

    :goto_7
    if-ge v7, v10, :cond_28

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v12

    add-int/2addr v7, v11

    .line 211
    check-cast v12, Lj63/b4;

    invoke-virtual {v12}, Lj63/b4;->B39()Lj63/x;

    move-result-object v12

    invoke-virtual {v9, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_7

    .line 212
    :cond_28
    invoke-virtual {v0, v9}, Lj63/bb;->B6(Ljava/util/List;)Z

    move-result v7

    const/4 v6, 0x1

    if-nez v7, :cond_2a

    :cond_29
    const/4 v6, 0x0

    .line 213
    :cond_2a
    iget-object v7, v0, Lj63/bb;->D:Lo88/f;

    .line 214
    monitor-enter v7

    .line 215
    :try_start_1
    invoke-virtual/range {v0 .. v6}, Lj63/bb;->BH(Lj63/b7;JLj57/b0;IZ)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 216
    monitor-exit v7

    goto :goto_8

    :catchall_1
    move-exception v0

    monitor-exit v7

    throw v0

    .line 217
    :cond_2b
    :goto_8
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B6()I

    move-result v9

    .line 218
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B1()Lg74/n;

    move-result-object v0

    invoke-virtual {v0}, Lg74/n;->M()Ljava/util/Set;

    move-result-object v0

    .line 219
    new-instance v1, Lg74/b1;

    invoke-direct {v1, v9}, Lg74/b1;-><init>(I)V

    .line 220
    invoke-static {v1}, Lp52/v;->B1(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v1

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2c

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B1()Lg74/n;

    move-result-object v0

    invoke-virtual {v0}, Lg74/n;->N()Ljava/util/Set;

    move-result-object v0

    .line 221
    new-instance v1, Lg74/b1;

    invoke-direct {v1, v9}, Lg74/b1;-><init>(I)V

    .line 222
    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    const/4 v13, 0x1

    if-nez v0, :cond_2d

    :cond_2c
    const/4 v13, 0x0

    .line 223
    :cond_2d
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B1()Lg74/n;

    move-result-object v1

    .line 224
    invoke-virtual/range {p0 .. p0}, Lb6/s;->getLifecycle()Lz9/x;

    move-result-object v14

    .line 225
    sget v10, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1d

    const/4 v7, 0x1

    if-lt v10, v0, :cond_2e

    const/4 v7, 0x0

    .line 226
    :cond_2e
    new-instance v6, Lh94/c2;

    invoke-direct {v6, v8, v11}, Lh94/c2;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;B)V

    new-instance v4, Lh94/c2;

    const/4 v2, 0x2

    invoke-direct {v4, v8, v2}, Lh94/c2;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;B)V

    new-instance v5, Lh91/cw;

    const/16 v0, 0x14

    invoke-direct {v5, v0}, Lh91/cw;-><init>(B)V

    new-instance v3, Lh94/c2;

    const/4 v0, 0x3

    invoke-direct {v3, v8, v0}, Lh94/c2;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;B)V

    .line 227
    invoke-virtual {v1, v9}, Lg74/n;->T(I)Lg74/k;

    move-result-object v12

    .line 228
    iget v0, v12, Lg74/k;->CG:I

    if-lez v0, :cond_2f

    sub-int/2addr v0, v11

    .line 229
    invoke-static {v12, v15, v0, v11}, Lg74/k;->B(Lg74/k;III)Lg74/k;

    move-result-object v0

    goto :goto_9

    .line 230
    :cond_2f
    iget v0, v12, Lg74/k;->CF:I

    add-int/2addr v0, v11

    .line 231
    invoke-static {v12, v0, v15, v2}, Lg74/k;->B(Lg74/k;III)Lg74/k;

    move-result-object v0

    :goto_9
    invoke-virtual {v1, v9, v0}, Lg74/n;->B(ILg74/l;)V

    .line 232
    new-instance v0, Lg74/h;

    move v2, v9

    invoke-direct/range {v0 .. v7}, Lg74/h;-><init>(Lg74/n;ILh94/c2;Lh94/c2;Lh91/cw;Lh94/c2;Z)V

    .line 233
    invoke-virtual {v14, v0}, Lz9/x;->B(Lz9/b3;)V

    .line 234
    iget-object v0, v8, Lcom/anthropic/claude/mainactivity/MainActivity;->KN:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh80/dp;

    .line 235
    new-instance v1, Lh94/c2;

    const/4 v2, 0x4

    invoke-direct {v1, v8, v2}, Lh94/c2;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;B)V

    .line 236
    iget-object v0, v0, Lh80/dp;->G:Ljava/util/LinkedHashMap;

    .line 237
    new-instance v2, Lg74/b1;

    invoke-direct {v2, v9}, Lg74/b1;-><init>(I)V

    .line 238
    new-instance v3, Lh80/dn;

    invoke-direct {v3, v8, v1}, Lh80/dn;-><init>(Ljava/lang/Object;Lp69/b;)V

    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 239
    invoke-virtual/range {p0 .. p0}, Lb6/s;->getLifecycle()Lz9/x;

    move-result-object v0

    new-instance v1, Lh94/c4;

    invoke-direct {v1, v8, v9}, Lh94/c4;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;I)V

    invoke-virtual {v0, v1}, Lz9/x;->B(Lz9/b3;)V

    .line 240
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lg28/c;->V(Landroid/content/Intent;)Z

    move-result v0

    if-nez v0, :cond_30

    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "android.intent.category.LAUNCHER"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->hasCategory(Ljava/lang/String;)Z

    move-result v0

    const/16 v19, 0x0

    if-eqz v0, :cond_31

    sget-object v0, Lg81/s;->D:Lp51/p;

    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 241
    const-string v1, "com.anthropic.claude.intent.extra.LINK_HAND_OFF_ID"

    invoke-static {v0, v1}, Lg28/c;->R(Landroid/content/Intent;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_31

    .line 242
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lh94/cv;->B(Landroid/content/Intent;)Z

    move-result v0

    if-nez v0, :cond_31

    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lh94/b;->H(Landroid/content/Intent;)Z

    move-result v0

    if-nez v0, :cond_31

    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lf89/p;->BK(Landroid/content/Intent;)Z

    move-result v0

    if-nez v0, :cond_31

    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lh94/b;->M(Landroid/content/Intent;)Z

    move-result v0

    if-nez v0, :cond_31

    :cond_30
    const/16 v19, 0x1

    :cond_31
    if-nez p1, :cond_32

    if-nez v19, :cond_33

    .line 243
    :cond_32
    const-class v0, Ld54/w7;

    .line 244
    invoke-static {v0, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    .line 245
    check-cast v0, Ld54/w7;

    .line 246
    iget-object v0, v0, Ld54/w7;->B:Landroid/content/SharedPreferences;

    const-string v1, "shell_crash_check_left_a_chat_at_ms"

    invoke-interface {v0, v1}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_33

    .line 247
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 248
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 249
    invoke-interface {v0, v1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    const-string v2, "shell_crash_check_reopens_the_chat"

    invoke-interface {v1, v2}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    .line 250
    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    :cond_33
    if-nez p1, :cond_34

    if-eqz v13, :cond_34

    const/4 v0, 0x1

    if-nez v19, :cond_35

    :cond_34
    const/4 v0, 0x0

    .line 251
    :cond_35
    iput-boolean v0, v8, Lcom/anthropic/claude/mainactivity/MainActivity;->LC:Z

    .line 252
    const-class v0, Ld54/w7;

    .line 253
    invoke-static {v0, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    .line 254
    check-cast v0, Ld54/w7;

    .line 255
    invoke-virtual {v0}, Ld54/w7;->C()V

    .line 256
    iget-object v0, v8, Lcom/anthropic/claude/mainactivity/MainActivity;->KK:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li51/m;

    .line 257
    sget-object v1, Li51/s;->CH:Li51/s;

    invoke-virtual {v0, v8, v1}, Li51/m;->C(Lcom/anthropic/claude/ui/composeactivity/b;Li51/t;)V

    .line 258
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    .line 259
    const-class v1, Lg56/b9;

    .line 260
    invoke-virtual {v0, v1, v15}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg56/b9;

    .line 261
    invoke-virtual {v0}, Lg56/b9;->R()Ljava/lang/String;

    move-result-object v0

    const/16 v18, 0x1

    if-nez v0, :cond_36

    const/16 v18, 0x0

    .line 262
    :cond_36
    invoke-virtual/range {p0 .. p1}, Lcom/anthropic/claude/ui/composeactivity/b;->R(Landroid/os/Bundle;)Landroid/os/Bundle;

    move-result-object v0

    if-nez v0, :cond_37

    const/4 v13, 0x1

    if-eqz v18, :cond_38

    :cond_37
    const/4 v13, 0x0

    .line 263
    :cond_38
    sget-object v0, Lh75/bm;->F:Lc48/m;

    .line 264
    iput-boolean v13, v0, Lc48/m;->CF:Z

    const/16 v6, 0x1f

    if-gt v6, v10, :cond_39

    const/16 v0, 0x22

    if-lt v10, v0, :cond_3a

    :cond_39
    const/16 v0, 0x23

    const/4 v4, 0x0

    if-ne v10, v0, :cond_3b

    :cond_3a
    const/4 v4, 0x1

    .line 265
    :cond_3b
    invoke-static {}, Landroid/animation/ValueAnimator;->areAnimatorsEnabled()Z

    move-result v0

    if-eqz v0, :cond_3c

    sget-object v0, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    const-string v1, "samsung"

    invoke-static {v0, v1}, Lp79/b5;->BX(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    const/16 v16, 0x1

    if-eqz v0, :cond_3d

    :cond_3c
    const/16 v16, 0x0

    .line 266
    :cond_3d
    new-instance v3, Lp70/b7;

    .line 267
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    const/4 v1, 0x0

    if-lt v10, v6, :cond_4a

    .line 268
    const-class v0, Lg12/j;

    .line 269
    invoke-static {v0, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    .line 270
    check-cast v0, Lg12/j;

    .line 271
    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    .line 272
    invoke-virtual {v0, v11, v15}, Lp90/b4;->FJ(ILjava/lang/String;)Lp90/b4;

    move-result-object v0

    .line 273
    invoke-static {v0}, Lp90/b9;->K(Lp90/b4;)Ljava/util/concurrent/Executor;

    move-result-object v5

    .line 274
    new-instance v6, Lc63/d;

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B3()Li58/q;

    move-result-object v12

    new-instance v0, Lh94/c5;

    invoke-direct {v0, v5, v15}, Lh94/c5;-><init>(Ljava/util/concurrent/Executor;B)V

    invoke-direct {v6, v12, v15, v0}, Lc63/d;-><init>(Li58/q;ZLp69/g;)V

    .line 275
    new-instance v7, Lc63/d;

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B3()Li58/q;

    move-result-object v0

    new-instance v2, Lh94/c5;

    invoke-direct {v2, v5, v11}, Lh94/c5;-><init>(Ljava/util/concurrent/Executor;B)V

    invoke-direct {v7, v0, v11, v2}, Lc63/d;-><init>(Li58/q;ZLp69/g;)V

    .line 276
    sget-object v0, Lh94/b;->B:Ljava/lang/Boolean;

    const v14, 0x18e93bf

    if-eqz v0, :cond_3e

    .line 277
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    goto :goto_a

    .line 278
    :cond_3e
    const-string v0, "signed_in_splash_handoff_asked_by_version"

    .line 279
    iget-object v2, v12, Li58/q;->B:Landroid/content/SharedPreferences;

    .line 280
    invoke-interface {v2, v0, v15}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    const/4 v5, 0x1

    if-eq v0, v14, :cond_3f

    const/4 v5, 0x0

    .line 281
    :cond_3f
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    .line 282
    sput-object v0, Lh94/b;->B:Ljava/lang/Boolean;

    :goto_a
    if-eqz v4, :cond_41

    :cond_40
    const/4 v12, 0x0

    goto :goto_b

    :cond_41
    if-nez v13, :cond_42

    if-eqz v18, :cond_40

    if-eqz v16, :cond_40

    if-nez p1, :cond_43

    :cond_42
    move-object v12, v6

    goto :goto_b

    .line 283
    :cond_43
    invoke-virtual/range {p0 .. p1}, Lcom/anthropic/claude/ui/composeactivity/b;->R(Landroid/os/Bundle;)Landroid/os/Bundle;

    move-result-object v0

    if-eqz v0, :cond_40

    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getLastNonConfigurationInstance()Ljava/lang/Object;

    move-result-object v0

    move-object v12, v7

    if-nez v0, :cond_40

    :goto_b
    if-eqz v12, :cond_45

    if-nez v13, :cond_44

    .line 284
    invoke-virtual {v12}, Lc63/d;->B6()Z

    move-result v0

    if-eqz v0, :cond_45

    .line 285
    :cond_44
    iget-object v0, v12, Lc63/d;->CF:Ljava/lang/Object;

    check-cast v0, Li58/q;

    const-string v2, "signed_in_splash_handoff_asked_by_version"

    .line 286
    iget-object v0, v0, Li58/q;->B:Landroid/content/SharedPreferences;

    .line 287
    invoke-interface {v0, v2, v15}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    if-eq v0, v14, :cond_45

    .line 288
    new-instance v1, Lc66/k;

    invoke-direct {v1, v12}, Lc66/k;-><init>(Lc63/d;)V

    :cond_45
    if-eqz v18, :cond_48

    if-eqz v12, :cond_48

    .line 289
    invoke-virtual {v12}, Lc63/d;->B6()Z

    move-result v0

    if-ne v0, v11, :cond_48

    if-nez v1, :cond_46

    const-string v0, "stopped"

    goto :goto_c

    :cond_46
    if-nez p1, :cond_47

    const-string v0, "fresh"

    goto :goto_c

    :cond_47
    const-string v0, "restored"

    .line 290
    :goto_c
    const-string v2, "splash_handoff"

    invoke-static {v0, v2}, Lg59/b1;->B(Ljava/lang/Object;Ljava/lang/String;)V

    .line 291
    sget-object v12, Li36/z;->B:Li36/z;

    invoke-virtual {v12, v2, v0}, Li36/z;->L(Ljava/lang/String;Ljava/lang/String;)V

    :cond_48
    if-eqz v18, :cond_49

    if-eqz v1, :cond_49

    .line 292
    new-instance v0, Lh75/k5;

    const/4 v2, 0x2

    invoke-direct {v0, v8, v3, v1, v2}, Lh75/k5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object v0, v8, Lcom/anthropic/claude/mainactivity/MainActivity;->L5:Lh75/k5;

    .line 293
    :cond_49
    invoke-virtual/range {p0 .. p0}, Lb6/s;->getLifecycle()Lz9/x;

    move-result-object v12

    .line 294
    new-instance v0, Lh94/cd;

    move-object v2, v8

    invoke-direct/range {v0 .. v7}, Lh94/cd;-><init>(Lc66/k;Lcom/anthropic/claude/mainactivity/MainActivity;Lp70/b7;ZZLc63/d;Lc63/d;)V

    .line 295
    invoke-virtual {v12, v0}, Lz9/x;->B(Lz9/b3;)V

    :cond_4a
    if-eqz v1, :cond_4b

    move-object v0, v1

    if-nez v18, :cond_4c

    :cond_4b
    const/4 v0, 0x0

    :cond_4c
    const/16 v2, 0x22

    if-lt v10, v2, :cond_4e

    .line 296
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B3()Li58/q;

    move-result-object v2

    const-string v4, "launch_logo_next_launch"

    .line 297
    iget-object v2, v2, Li58/q;->B:Landroid/content/SharedPreferences;

    .line 298
    invoke-interface {v2, v4, v15}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v2

    if-eqz v2, :cond_4e

    if-eqz v18, :cond_4e

    if-eqz v16, :cond_4e

    if-nez p1, :cond_4e

    if-eqz v19, :cond_4e

    .line 299
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, Lg28/c;->V(Landroid/content/Intent;)Z

    move-result v2

    if-nez v2, :cond_4e

    iget-boolean v2, v8, Lcom/anthropic/claude/mainactivity/MainActivity;->LC:Z

    if-nez v2, :cond_4e

    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getReferrer()Landroid/net/Uri;

    move-result-object v2

    const/4 v4, 0x0

    if-eqz v2, :cond_4d

    invoke-virtual {v2}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    move-result-object v4

    :cond_4d
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    invoke-static {v4, v2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4e

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B3()Li58/q;

    move-result-object v2

    const-string v4, "signed_in_stacked_splash_next_launch"

    .line 300
    iget-object v2, v2, Li58/q;->B:Landroid/content/SharedPreferences;

    .line 301
    invoke-interface {v2, v4, v15}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v2

    if-nez v2, :cond_4e

    .line 302
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->BC()Z

    move-result v2

    if-eqz v2, :cond_4e

    .line 303
    new-instance v2, Lh94/c2;

    invoke-direct {v2, v8, v15}, Lh94/c2;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;B)V

    invoke-static {v2}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v2

    iput-object v2, v8, Lcom/anthropic/claude/mainactivity/MainActivity;->LH:Lp51/p;

    :cond_4e
    const/4 v5, 0x0

    if-eqz v0, :cond_4f

    if-eqz p1, :cond_4f

    .line 304
    new-instance v5, Lk44/b0;

    .line 305
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 306
    new-instance v2, Lk37/f;

    const/16 v4, 0x9

    invoke-direct {v2, v4}, Lk37/f;-><init>(B)V

    iput-object v2, v5, Lk44/b0;->D:Lp69/b;

    :cond_4f
    const/4 v6, 0x0

    if-eqz v0, :cond_50

    if-nez p1, :cond_50

    .line 307
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v2

    invoke-static {v2}, Lh94/b;->J(Landroid/content/Intent;)Z

    move-result v2

    if-nez v2, :cond_50

    new-instance v6, Lk37/g;

    invoke-direct {v6}, Lk37/g;-><init>()V

    :cond_50
    const/4 v7, 0x0

    if-eqz v6, :cond_52

    .line 308
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v2

    const-string v4, "android.intent.category.LAUNCHER"

    invoke-virtual {v2, v4}, Landroid/content/Intent;->hasCategory(Ljava/lang/String;)Z

    move-result v2

    move-object v4, v6

    if-nez v2, :cond_51

    const/4 v4, 0x0

    :cond_51
    if-eqz v4, :cond_52

    new-instance v7, Lh94/d8;

    .line 309
    invoke-direct {v7, v8}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    const v2, 0x7f08028b

    .line 310
    invoke-virtual {v7, v2}, Landroid/view/View;->setBackgroundResource(I)V

    .line 311
    :cond_52
    iput-object v7, v3, Lp70/b7;->CF:Ljava/lang/Object;

    .line 312
    new-instance v2, Lf4/d7;

    const/4 v4, 0x2

    invoke-direct {v2, v8, v0, v4}, Lf4/d7;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v11, v21

    .line 313
    invoke-virtual {v11, v2}, Le37/c6;->BP(Lq4/k;)V

    if-eqz v13, :cond_53

    const/4 v2, 0x1

    if-nez v1, :cond_54

    const/16 v4, 0x1f

    if-lt v10, v4, :cond_54

    :cond_53
    const/4 v2, 0x0

    :cond_54
    const/4 v12, 0x1

    if-eqz v2, :cond_55

    .line 314
    sget-object v4, Lh75/bm;->B:Lc48/m;

    .line 315
    iput-boolean v12, v4, Lc48/m;->CF:Z

    :cond_55
    if-nez v0, :cond_56

    if-eqz v2, :cond_57

    .line 316
    :cond_56
    new-instance v2, Lh94/c3;

    move-object v4, v8

    move-object v7, v1

    invoke-direct/range {v2 .. v7}, Lh94/c3;-><init>(Lp70/b7;Lcom/anthropic/claude/mainactivity/MainActivity;Lk44/b0;Lk37/g;Lc66/k;)V

    .line 317
    invoke-virtual {v11, v2}, Le37/c6;->BQ(Lh94/c3;)V

    .line 318
    :cond_57
    const-class v1, Ld44/hf;

    .line 319
    invoke-static {v1, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v4

    .line 320
    check-cast v4, Ld44/hf;

    .line 321
    new-instance v1, Lh94/c1;

    const/4 v7, 0x2

    invoke-direct {v1, v8, v7}, Lh94/c1;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;B)V

    .line 322
    iget-object v11, v4, Ld44/hf;->B:Ld44/hc;

    iget-object v14, v4, Ld44/hf;->G:Ld54/cv;

    new-instance v16, Ld44/hd;

    move-object/from16 v2, v16

    invoke-direct {v2, v4, v1, v15}, Ld44/hd;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 323
    iget-boolean v1, v11, Ld44/hc;->L:Z

    if-nez v1, :cond_58

    .line 324
    iput-boolean v12, v11, Ld44/hc;->L:Z

    .line 325
    iget v15, v11, Ld44/hc;->J:I

    .line 326
    new-instance v12, Ld44/hb;

    move-object v13, v11

    const/16 v17, 0x0

    invoke-direct/range {v12 .. v17}, Ld44/hb;-><init>(Ld44/hc;Ld54/cv;ILd44/hd;Lp58/f;)V

    .line 327
    iget-object v1, v11, Ld44/hc;->F:Lp92/k;

    invoke-interface {v1, v12}, Lp92/b2;->G(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_58
    const/4 v15, 0x0

    if-nez p1, :cond_59

    .line 328
    iget-object v1, v8, Lcom/anthropic/claude/mainactivity/MainActivity;->LB:Lb70/w;

    .line 329
    iget v1, v1, Lb70/w;->CG:I

    if-eq v1, v7, :cond_59

    .line 330
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v8, v1, v15}, Lcom/anthropic/claude/mainactivity/MainActivity;->BB(Landroid/content/Intent;Z)V

    .line 331
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v1

    new-instance v2, Lh94/p;

    const/16 v4, 0xc

    invoke-direct {v2, v8, v15, v4}, Lh94/p;-><init>(Ljava/lang/Object;ZB)V

    invoke-virtual {v8, v1, v2}, Lcom/anthropic/claude/mainactivity/MainActivity;->B7(Landroid/content/Intent;Lp69/b;)V

    .line 332
    :cond_59
    iget-object v1, v8, Lcom/anthropic/claude/mainactivity/MainActivity;->LB:Lb70/w;

    .line 333
    iget v1, v1, Lb70/w;->CG:I

    if-ne v1, v7, :cond_5a

    .line 334
    sget-object v1, Lg59/b1;->B:Lg59/b1;

    const-string v1, "MainActivity: a New window start is waiting for this window\'s session to load, to decide whether to hand it to another window"

    new-array v2, v15, [Lg59/b2;

    .line 335
    const-string v4, "Log"

    invoke-static {v1, v2, v4}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    .line 336
    invoke-static/range {p0 .. p0}, Lz9/c0;->G(Lz9/b4;)Lz9/z;

    move-result-object v1

    new-instance v2, Lh94/cb;

    invoke-direct {v2, v8, v15, v15}, Lh94/cb;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;Lp58/f;B)V

    const/4 v4, 0x3

    .line 337
    invoke-static {v1, v15, v15, v2, v4}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    .line 338
    :cond_5a
    iget-object v1, v8, Lcom/anthropic/claude/ui/composeactivity/b;->CG:Lz9/b4;

    .line 339
    invoke-static {v8, v1}, Ll01/b;->J(Lcom/anthropic/claude/ui/composeactivity/b;Lz9/b4;)Ll01/bd;

    move-result-object v16

    .line 340
    new-instance v4, Li05/c7;

    .line 341
    const-class v1, Lg14/f;

    .line 342
    invoke-static {v1, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v1

    .line 343
    check-cast v1, Lg14/f;

    .line 344
    new-instance v2, Ld44/b;

    const/16 v11, 0x8

    invoke-direct {v2, v8, v9, v11}, Ld44/b;-><init>(Ljava/lang/Object;IB)V

    invoke-direct {v4, v8, v1, v2}, Li05/c7;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;Lg14/f;Ld44/b;)V

    .line 345
    new-instance v11, Ld37/dd;

    move v12, v9

    move-object v13, v8

    move-object v14, v5

    move-object v15, v6

    invoke-direct/range {v11 .. v16}, Ld37/dd;-><init>(ILcom/anthropic/claude/mainactivity/MainActivity;Lk44/b0;Lk37/g;Ll01/bd;)V

    .line 346
    new-instance v1, Li9/d;

    const v2, 0x5be79d1c

    const/4 v12, 0x1

    invoke-direct {v1, v2, v11, v12}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    .line 347
    new-instance v2, Lg19/d;

    const/16 v5, 0xb

    invoke-direct {v2, v4, v1, v5}, Lg19/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 348
    new-instance v1, Li9/d;

    const v4, 0x25bc26bd

    invoke-direct {v1, v4, v2, v12}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    .line 349
    const-class v2, Lk62/b;

    const/4 v15, 0x0

    .line 350
    invoke-static {v2, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v2

    .line 351
    check-cast v2, Lk62/b;

    .line 352
    invoke-static {v8, v2, v1}, Lk30/b;->B9(Lcom/anthropic/claude/ui/composeactivity/b;Lk62/b;Li9/d;)V

    .line 353
    iget-object v1, v8, Lcom/anthropic/claude/mainactivity/MainActivity;->LB:Lb70/w;

    .line 354
    iget v1, v1, Lb70/w;->CG:I

    if-eq v1, v7, :cond_64

    .line 355
    const-class v1, Ld38/h5;

    .line 356
    invoke-static {v1, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v1

    .line 357
    check-cast v1, Ld38/h5;

    .line 358
    sget-object v2, Ld38/h5;->CG:Ld38/h5;

    if-ne v1, v2, :cond_64

    .line 359
    invoke-virtual {v8, v15}, Lcom/anthropic/claude/mainactivity/MainActivity;->BG(Z)V

    .line 360
    invoke-virtual/range {p0 .. p1}, Lcom/anthropic/claude/ui/composeactivity/b;->R(Landroid/os/Bundle;)Landroid/os/Bundle;

    move-result-object v17

    .line 361
    new-instance v11, Lc66/j;

    invoke-direct {v11}, Lc66/j;-><init>()V

    .line 362
    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v1

    invoke-virtual {v1}, Lg16/m;->J()Lg16/b2;

    move-result-object v9

    const/4 v2, 0x1

    if-nez v17, :cond_5b

    const/4 v2, 0x0

    :cond_5b
    new-instance v12, Ld38/bb;

    move-object/from16 v14, p1

    move/from16 v15, v19

    move-object/from16 v16, v0

    invoke-direct/range {v12 .. v17}, Ld38/bb;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;Landroid/os/Bundle;ZLc66/k;Landroid/os/Bundle;)V

    .line 363
    const-class v0, Lg53/m;

    const/4 v15, 0x0

    .line 364
    invoke-virtual {v9, v0, v15}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lg53/m;

    .line 365
    iget-object v4, v6, Lg53/m;->V:Lo88/f;

    .line 366
    monitor-enter v4

    .line 367
    :try_start_2
    iget-object v0, v6, Lg53/m;->P:Ljava/util/LinkedHashSet;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_4

    .line 368
    monitor-exit v4

    if-eqz v0, :cond_60

    .line 369
    const-class v0, Ld38/c2;

    .line 370
    invoke-virtual {v9, v0, v15}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld38/c2;

    .line 371
    sget-object v0, Li36/z;->B:Li36/z;

    invoke-virtual {v0}, Li36/z;->S()Ljava/lang/Boolean;

    move-result-object v0

    .line 372
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_60

    .line 373
    invoke-static {v9}, Lcom/anthropic/claude/app/main/r;->R(Lg16/b2;)Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    move-result-object v0

    if-eqz v0, :cond_60

    .line 374
    iget-object v4, v0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->B:Ljava/lang/String;

    .line 375
    iget-object v7, v0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->C:Ljava/lang/String;

    if-eqz v7, :cond_60

    .line 376
    const-class v0, Lh80/b1;

    .line 377
    invoke-virtual {v9, v0, v15}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lh80/b1;

    .line 378
    invoke-virtual {v13, v4}, Lh80/b1;->D(Ljava/lang/String;)Lh80/b0;

    move-result-object v0

    .line 379
    iget-boolean v0, v0, Lh80/b0;->C:Z

    if-nez v0, :cond_60

    .line 380
    const-class v0, Lg56/b9;

    .line 381
    invoke-virtual {v9, v0, v15}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg56/b9;

    .line 382
    invoke-virtual {v0, v4}, Lg56/b9;->H(Ljava/lang/String;)Lg56/b;

    move-result-object v0

    if-nez v0, :cond_60

    .line 383
    invoke-static {}, Lj4/k;->B()Lj4/l;

    move-result-object v5

    const/4 v14, 0x0

    if-eqz v5, :cond_5c

    .line 384
    invoke-virtual {v5}, Lj4/l;->G()Lp69/g;

    move-result-object v14

    .line 385
    :cond_5c
    invoke-static {v5}, Lj4/k;->C(Lj4/l;)Lj4/l;

    move-result-object v15

    .line 386
    :try_start_3
    const-class v0, Lg67/w;

    const/4 v1, 0x0

    .line 387
    invoke-virtual {v9, v0, v1}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg67/w;

    .line 388
    invoke-virtual {v0}, Lg66/b5;->B()Lg66/b4;

    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 389
    invoke-static {v5, v15, v14}, Lj4/k;->F(Lj4/l;Lj4/l;Lp69/g;)V

    if-eqz v0, :cond_5d

    .line 390
    iget-object v0, v0, Lg66/b4;->C:Ljava/lang/Object;

    .line 391
    check-cast v0, Lk32/c;

    .line 392
    iget-object v0, v0, Lk32/c;->B:Ljava/lang/String;

    .line 393
    invoke-virtual {v13, v0}, Lh80/b1;->D(Ljava/lang/String;)Lh80/b0;

    move-result-object v0

    .line 394
    iget-boolean v0, v0, Lh80/b0;->C:Z

    const/4 v1, 0x1

    if-eq v0, v1, :cond_60

    .line 395
    :cond_5d
    const-class v0, Ld38/g9;

    const/4 v15, 0x0

    .line 396
    invoke-virtual {v9, v0, v15}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld38/g9;

    .line 397
    invoke-virtual {v0, v4}, Ld38/g9;->F(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_60

    new-instance v0, Lg53/q;

    .line 398
    invoke-direct {v0, v4, v7}, Lg53/q;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 399
    invoke-virtual {v12, v0}, Ld38/bb;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_60

    .line 400
    new-instance v0, Lg53/n;

    .line 401
    invoke-direct {v0, v4}, Lg53/n;-><init>(Ljava/lang/String;)V

    .line 402
    invoke-virtual {v6, v0}, Lg53/m;->K(Lg53/n;)Lg16/b4;

    move-result-object v6

    .line 403
    invoke-static {}, Lj4/k;->B()Lj4/l;

    move-result-object v4

    const/4 v5, 0x0

    if-eqz v4, :cond_5e

    .line 404
    invoke-virtual {v4}, Lj4/l;->G()Lp69/g;

    move-result-object v5

    .line 405
    :cond_5e
    invoke-static {v4}, Lj4/k;->C(Lj4/l;)Lj4/l;

    move-result-object v9

    .line 406
    :try_start_4
    const-class v0, Lg69/j;

    .line 407
    invoke-virtual {v6, v0, v15}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg69/j;

    .line 408
    invoke-virtual {v0}, Lg66/b5;->C()Lg66/b4;

    move-result-object v1

    invoke-virtual {v0}, Lg66/b5;->B()Lg66/b4;

    move-result-object v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 409
    invoke-static {v4, v9, v5}, Lj4/k;->F(Lj4/l;Lj4/l;Lp69/g;)V

    if-nez v1, :cond_60

    if-eqz v2, :cond_5f

    if-eqz v0, :cond_5f

    .line 410
    iget-object v0, v0, Lg66/b4;->C:Ljava/lang/Object;

    .line 411
    check-cast v0, Lk32/dg;

    .line 412
    iget-object v0, v0, Lk32/dg;->B:Ljava/lang/String;

    .line 413
    invoke-static {v0, v7}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_60

    .line 414
    :cond_5f
    const-class v0, Ld45/r;

    .line 415
    invoke-virtual {v6, v0, v15}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld45/r;

    .line 416
    invoke-virtual {v0, v7, v11, v2, v15}, Ld45/r;->B(Ljava/lang/String;Lp90/b4;ZZ)Ld45/q;

    move-result-object v4

    goto :goto_d

    :catchall_2
    move-exception v0

    .line 417
    invoke-static {v4, v9, v5}, Lj4/k;->F(Lj4/l;Lj4/l;Lp69/g;)V

    throw v0

    :catchall_3
    move-exception v0

    .line 418
    invoke-static {v5, v15, v14}, Lj4/k;->F(Lj4/l;Lj4/l;Lp69/g;)V

    throw v0

    :cond_60
    const/4 v4, 0x0

    :goto_d
    if-eqz v4, :cond_63

    if-nez p1, :cond_61

    .line 419
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-static {v0}, Lh94/b;->J(Landroid/content/Intent;)Z

    move-result v0

    if-nez v0, :cond_62

    .line 420
    :cond_61
    new-instance v0, Lh81/b1;

    const/4 v1, 0x2

    invoke-direct {v0, v11, v1}, Lh81/b1;-><init>(Ljava/lang/Object;B)V

    iput-object v0, v8, Lcom/anthropic/claude/mainactivity/MainActivity;->LF:Lh81/b1;

    .line 421
    :cond_62
    invoke-virtual/range {p0 .. p0}, Lb6/s;->getLifecycle()Lz9/x;

    move-result-object v0

    .line 422
    new-instance v1, Lb83/b;

    invoke-direct {v1, v4, v8}, Lb83/b;-><init>(Ld45/q;Lcom/anthropic/claude/mainactivity/MainActivity;)V

    .line 423
    invoke-virtual {v0, v1}, Lz9/x;->B(Lz9/b3;)V

    .line 424
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const-string v0, "MainActivity: began to load the session in onCreate"

    const/4 v1, 0x0

    new-array v1, v1, [Lg59/b2;

    .line 425
    const-string v2, "Log"

    invoke-static {v0, v1, v2}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    .line 426
    const-string v0, "session_load_start"

    const-string v1, "on_create"

    invoke-static {v1, v0}, Lg59/b1;->B(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_e

    :cond_63
    const/4 v4, 0x0

    .line 427
    :goto_e
    iput-object v4, v8, Lcom/anthropic/claude/mainactivity/MainActivity;->LD:Ld45/q;

    goto :goto_f

    :catchall_4
    move-exception v0

    .line 428
    monitor-exit v4

    throw v0

    .line 429
    :cond_64
    :goto_f
    iget-object v0, v8, Lcom/anthropic/claude/mainactivity/MainActivity;->LG:Lh94/bp;

    if-nez v0, :cond_65

    iget-object v0, v8, Lcom/anthropic/claude/mainactivity/MainActivity;->LH:Lp51/p;

    if-eqz v0, :cond_65

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh94/b9;

    .line 430
    :cond_65
    const-class v0, Lg56/b9;

    const/4 v15, 0x0

    .line 431
    invoke-static {v0, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    .line 432
    check-cast v0, Lg56/b9;

    .line 433
    invoke-virtual {v0}, Lg56/b9;->N()Lg56/k;

    move-result-object v0

    sget-object v1, Lg56/k;->CH:Lg56/k;

    if-eq v0, v1, :cond_68

    .line 434
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez p1, :cond_66

    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-static {v0}, Lh94/b;->J(Landroid/content/Intent;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_67

    :cond_66
    const/4 v1, 0x1

    :cond_67
    xor-int/lit8 v0, v18, 0x1

    invoke-static {v4, v1, v0}, Lj93/bh;->BD(Landroid/content/res/AssetManager;ZZ)V

    .line 435
    :cond_68
    iget-object v0, v3, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Lh94/d8;

    if-eqz v0, :cond_69

    new-instance v1, Landroid/view/ViewGroup$LayoutParams;

    const/4 v2, -0x1

    invoke-direct {v1, v2, v2}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {v8, v0, v1}, Lb6/s;->addContentView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    .line 436
    :cond_69
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B2()Lg45/k;

    move-result-object v9

    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 437
    iget-object v0, v9, Lg45/k;->T:Lg45/n;

    if-eqz v0, :cond_6a

    .line 438
    iget-object v1, v0, Lg45/n;->B:Landroid/view/Window;

    invoke-virtual {v1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v1

    new-instance v2, Ld48/dc;

    const/4 v3, 0x4

    invoke-direct {v2, v0, v3}, Ld48/dc;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v1, v2}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 439
    :cond_6a
    iput-object v15, v9, Lg45/k;->T:Lg45/n;

    .line 440
    iget-object v0, v9, Lg45/k;->V:Lg45/g;

    if-eqz v0, :cond_6b

    iget-object v1, v9, Lg45/k;->W:Lcom/anthropic/claude/mainactivity/MainActivity;

    if-eqz v1, :cond_6b

    invoke-interface {v1}, Lz9/b4;->getLifecycle()Lz9/x;

    move-result-object v1

    if-eqz v1, :cond_6b

    invoke-virtual {v1, v0}, Lz9/x;->F(Lz9/b3;)V

    .line 441
    :cond_6b
    invoke-virtual {v9}, Lg45/k;->J()V

    .line 442
    sget-object v3, Lp52/b9;->CF:Lp52/b9;

    iput-object v3, v9, Lg45/k;->J:Ljava/util/List;

    .line 443
    iput-object v3, v9, Lg45/k;->K:Ljava/util/List;

    .line 444
    iput-object v15, v9, Lg45/k;->L:Lc09/b6;

    .line 445
    iget-object v0, v9, Lg45/k;->M:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V

    .line 446
    iget-object v0, v9, Lg45/k;->B2:Lh9/cj;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 447
    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    .line 448
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, v4}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v0, v9, Lg45/k;->Q:Ljava/lang/ref/WeakReference;

    .line 449
    iput-boolean v15, v9, Lg45/k;->R:Z

    .line 450
    iget-object v0, v9, Lg45/k;->S:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0, v3}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 451
    sget-object v0, Lg45/l;->B:Lp51/p;

    .line 452
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_6d

    .line 453
    :try_start_5
    invoke-virtual {v4}, Landroid/view/Window;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lc1/f;->J(Landroid/content/Context;)Landroid/view/Display;

    move-result-object v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    goto :goto_10

    :catchall_5
    move-exception v0

    .line 454
    new-instance v1, Lp51/l;

    invoke-direct {v1, v0}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    .line 455
    :goto_10
    instance-of v0, v1, Lp51/l;

    if-eqz v0, :cond_6c

    const/4 v1, 0x0

    .line 456
    :cond_6c
    check-cast v1, Landroid/view/Display;

    goto :goto_11

    .line 457
    :cond_6d
    invoke-virtual {v4}, Landroid/view/Window;->getWindowManager()Landroid/view/WindowManager;

    move-result-object v0

    invoke-interface {v0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v1

    :goto_11
    const/4 v6, 0x0

    const/4 v12, 0x1

    if-eqz v1, :cond_70

    .line 458
    invoke-virtual {v1}, Landroid/view/Display;->getSupportedModes()[Landroid/view/Display$Mode;

    move-result-object v13

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    array-length v0, v13

    const/4 v2, 0x0

    if-eqz v0, :cond_6f

    aget-object v0, v13, v20

    invoke-virtual {v0}, Landroid/view/Display$Mode;->getRefreshRate()F

    move-result v3

    .line 459
    array-length v0, v13

    add-int/lit8 v5, v0, -0x1

    const/4 v0, 0x1

    if-gt v12, v5, :cond_6e

    .line 460
    :goto_12
    aget-object v2, v13, v0

    invoke-virtual {v2}, Landroid/view/Display$Mode;->getRefreshRate()F

    move-result v2

    invoke-static {v3, v2}, Ljava/lang/Math;->max(FF)F

    move-result v3

    if-eq v0, v5, :cond_6e

    add-int/2addr v0, v12

    goto :goto_12

    :cond_6e
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    :cond_6f
    if-eqz v2, :cond_70

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v0

    invoke-static {v0}, Lp72/c;->D(F)I

    move-result v6

    .line 461
    :cond_70
    iput v6, v9, Lg45/k;->B1:I

    .line 462
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const-wide/16 v2, 0x0

    const/16 v5, 0x1f

    if-lt v0, v5, :cond_71

    if-lez v6, :cond_71

    int-to-long v2, v6

    const-wide/32 v5, 0x3b9aca00

    div-long v2, v5, v2

    :cond_71
    iput-wide v2, v9, Lg45/k;->N:J

    .line 463
    invoke-virtual {v4}, Landroid/view/Window;->getContext()Landroid/content/Context;

    move-result-object v0

    const-class v2, Landroid/hardware/display/DisplayManager;

    invoke-virtual {v0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/hardware/display/DisplayManager;

    .line 464
    new-instance v5, Lg45/f;

    invoke-direct {v5, v9}, Lg45/f;-><init>(Lg45/k;)V

    .line 465
    new-instance v0, Lg45/g;

    move-object v3, v9

    invoke-direct/range {v0 .. v5}, Lg45/g;-><init>(Landroid/view/Display;Landroid/hardware/display/DisplayManager;Lg45/k;Landroid/view/Window;Lg45/f;)V

    .line 466
    iput-object v0, v9, Lg45/k;->V:Lg45/g;

    .line 467
    iput-object v8, v9, Lg45/k;->W:Lcom/anthropic/claude/mainactivity/MainActivity;

    .line 468
    invoke-interface/range {p0 .. p0}, Lz9/b4;->getLifecycle()Lz9/x;

    move-result-object v1

    invoke-virtual {v1, v0}, Lz9/x;->B(Lz9/b3;)V

    .line 469
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B2()Lg45/k;

    move-result-object v3

    .line 470
    new-instance v0, Le89/sm;

    const/16 v1, 0x10

    invoke-direct {v0, v1}, Le89/sm;-><init>(B)V

    .line 471
    iget-object v1, v3, Lg45/k;->J:Ljava/util/List;

    new-instance v2, Lg45/b3;

    const-wide/32 v4, 0x5f5e100

    invoke-direct {v2, v4, v5, v0}, Lg45/b3;-><init>(JLg45/b2;)V

    invoke-static {v1, v2}, Lp52/b2;->D0(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v0

    iput-object v0, v3, Lg45/k;->J:Ljava/util/List;

    .line 472
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B2()Lg45/k;

    move-result-object v3

    .line 473
    const-class v4, Lg59/p;

    .line 474
    invoke-static {v4, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    .line 475
    check-cast v0, Lg59/p;

    .line 476
    new-instance v1, Lh94/b8;

    invoke-direct {v1, v0}, Lh94/b8;-><init>(Lg59/p;)V

    .line 477
    iget-object v0, v3, Lg45/k;->K:Ljava/util/List;

    .line 478
    invoke-static {v0, v1}, Lp52/b2;->D0(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v0

    iput-object v0, v3, Lg45/k;->K:Ljava/util/List;

    .line 479
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B2()Lg45/k;

    move-result-object v6

    .line 480
    const-class v0, Lg21/t;

    .line 481
    invoke-static {v0, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v3

    .line 482
    check-cast v3, Lg21/t;

    .line 483
    const-class v0, Lc68/b1;

    .line 484
    invoke-static {v0, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v5

    .line 485
    check-cast v5, Lc68/b1;

    .line 486
    invoke-static {v4, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    .line 487
    check-cast v0, Lg59/p;

    .line 488
    const-class v1, Li36/j;

    .line 489
    invoke-static {v1, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v1

    .line 490
    check-cast v1, Li36/j;

    .line 491
    invoke-static {v6, v3, v5, v0, v1}, Lh94/b;->F(Lg45/k;Lg21/t;Lc68/b1;Lg59/p;Li36/j;)V

    .line 492
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B1()Lg74/n;

    move-result-object v5

    .line 493
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B2()Lg45/k;

    move-result-object v7

    new-instance v0, Lc09/b6;

    new-instance v1, Lh75/bs;

    .line 494
    const-class v2, Lg21/t;

    .line 495
    invoke-static {v2, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v2

    .line 496
    check-cast v2, Lg21/t;

    .line 497
    invoke-direct {v1, v2}, Lh75/bs;-><init>(Lg21/t;)V

    .line 498
    const-class v2, Lc68/b1;

    .line 499
    invoke-static {v2, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v2

    .line 500
    check-cast v2, Lc68/b1;

    .line 501
    const-class v3, Lg59/p;

    .line 502
    invoke-static {v3, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v3

    .line 503
    check-cast v3, Lg59/p;

    .line 504
    new-instance v4, Ld37/kk;

    const/4 v6, 0x5

    invoke-direct {v4, v5, v6}, Ld37/kk;-><init>(Lg74/n;B)V

    .line 505
    const-class v5, Lg12/b;

    .line 506
    invoke-static {v5, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v5

    .line 507
    check-cast v5, Lg12/b;

    .line 508
    const-class v6, Lg12/j;

    .line 509
    invoke-static {v6, v15}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v6

    .line 510
    check-cast v6, Lg12/j;

    .line 511
    invoke-direct/range {v0 .. v6}, Lc09/b6;-><init>(Lh75/bs;Lc68/b1;Lg59/p;Ld37/kk;Lg12/b;Lg12/j;)V

    .line 512
    iput-object v0, v7, Lg45/k;->L:Lc09/b6;

    .line 513
    new-instance v9, Li36/c2;

    new-instance v0, Lh25/q;

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B2()Lg45/k;

    move-result-object v2

    .line 514
    const-string v4, ""

    const-string v5, "5e589e30f685"

    const/4 v1, 0x1

    const/4 v3, 0x0

    const/4 v6, 0x0

    const/16 v7, 0xe

    .line 515
    invoke-direct/range {v0 .. v7}, Lh25/q;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    .line 516
    new-instance v11, Lh25/q;

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B2()Lg45/k;

    move-result-object v13

    .line 517
    const-string v15, ""

    const-string v16, "f77b15ba2cdb"

    const/4 v14, 0x0

    const/16 v17, 0x0

    const/16 v18, 0xf

    .line 518
    invoke-direct/range {v11 .. v18}, Lh25/q;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    .line 519
    const-class v1, Li36/j;

    .line 520
    invoke-static {v1, v3}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v3

    .line 521
    check-cast v3, Li36/j;

    .line 522
    invoke-static/range {p0 .. p0}, Lz9/c0;->G(Lz9/b4;)Lz9/z;

    move-result-object v4

    new-instance v5, Lh34/ff;

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B2()Lg45/k;

    move-result-object v1

    invoke-direct {v5, v1}, Lh34/ff;-><init>(Ljava/lang/Object;)V

    move-object v1, v0

    move-object v0, v9

    move-object v2, v11

    invoke-direct/range {v0 .. v5}, Li36/c2;-><init>(Lh25/q;Lh25/q;Li36/j;Lz9/z;Lh34/ff;)V

    .line 523
    invoke-virtual/range {p0 .. p0}, Lb6/s;->getLifecycle()Lz9/x;

    move-result-object v0

    new-instance v1, Lj07/v;

    invoke-direct {v1, v8}, Lj07/v;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;)V

    invoke-virtual {v0, v1}, Lz9/x;->B(Lz9/b3;)V

    if-eqz p1, :cond_72

    .line 524
    const-string v0, "android_holds_an_offer"

    move-object/from16 v1, p1

    invoke-virtual {v1, v0}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v12, :cond_73

    :cond_72
    const/4 v1, 0x0

    :cond_73
    iput-boolean v1, v8, Lcom/anthropic/claude/mainactivity/MainActivity;->L0:Z

    const/16 v0, 0x25

    if-lt v10, v0, :cond_74

    .line 525
    invoke-static/range {p0 .. p0}, Lz9/c0;->G(Lz9/b4;)Lz9/z;

    move-result-object v0

    new-instance v1, Lh94/cb;

    const/4 v2, 0x2

    invoke-direct {v1, v8, v6, v2}, Lh94/cb;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;Lp58/f;B)V

    const/4 v2, 0x3

    .line 526
    invoke-static {v0, v6, v6, v1, v2}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    .line 527
    :cond_74
    sget-object v3, Lj07/k;->M:Lj07/k;

    .line 528
    iget-object v0, v3, Lj07/k;->F:Ljava/lang/Long;

    if-nez v0, :cond_75

    .line 529
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    .line 530
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, v3, Lj07/k;->F:Ljava/lang/Long;

    .line 531
    invoke-virtual {v3}, Lj07/k;->C()Ld54/mw;

    move-result-object v0

    iput-object v0, v3, Lj07/k;->J:Ld54/mw;

    .line 532
    :cond_75
    iget-object v0, v8, Lcom/anthropic/claude/mainactivity/MainActivity;->LF:Lh81/b1;

    if-eqz v0, :cond_76

    invoke-virtual {v0}, Lh81/b1;->invoke()Ljava/lang/Object;

    :cond_76
    return-void
.end method

.method public final onDestroy()V
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->LG:Lh94/bp;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lh94/bp;->B()V

    :cond_0
    invoke-super {p0}, Landroid/app/Activity;->onDestroy()V

    return-void
.end method

.method public final onHandoffActivityDataRequested(Landroid/app/HandoffActivityDataRequestInfo;)Landroid/app/HandoffActivityData;
    .locals 3

    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KZ:Ld98/dt9;

    iget-object v0, v0, Ld98/dt9;->B:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    invoke-static {v0}, Lp52/b2;->CF(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk32/bp;

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    iget-object v2, v0, Lk32/bp;->B:Ljava/lang/String;

    :cond_0
    const/4 v1, 0x0

    if-eqz v2, :cond_1

    const-class v0, Lg37/j;

    invoke-static {v0, v1}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg37/j;

    invoke-static {v0, v2}, Lh94/bs;->C(Lg37/j;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v2, v0}, Lh94/b4;->B(Lcom/anthropic/claude/mainactivity/MainActivity;Ljava/lang/String;Ljava/lang/String;)Landroid/app/HandoffActivityData;

    move-result-object v0

    return-object v0

    :cond_1
    return-object v1
.end method

.method public final onNewIntent(Landroid/content/Intent;)V
    .locals 5

    invoke-super {p0, p1}, Lb6/s;->onNewIntent(Landroid/content/Intent;)V

    invoke-static {p1}, Lh94/b;->J(Landroid/content/Intent;)Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->L5:Lh75/k5;

    if-eqz v0, :cond_0

    const-string v1, "link"

    invoke-virtual {v0, v1}, Lh75/k5;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    iput-object v2, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->LF:Lh81/b1;

    :cond_1
    new-instance v0, Lg59/m;

    const-string v1, "another start reached this window"

    invoke-direct {v0, v1}, Lg59/m;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->LB:Lb70/w;

    invoke-virtual {v1, v0}, Lb70/w;->P(Lg59/m;)V

    invoke-static {p1}, Lf89/p;->BK(Landroid/content/Intent;)Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B4()Lh94/cr;

    move-result-object v0

    check-cast v0, Lh94/cs;

    invoke-virtual {v0}, Lh94/cs;->C()Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-static {p0}, Lf89/p;->C2(Lcom/anthropic/claude/mainactivity/MainActivity;)I

    move-result v3

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B0()Lc68/b1;

    move-result-object v0

    new-instance v1, Lc70/n2;

    const/16 v2, 0x18

    invoke-direct {v1, v3, v2}, Lc70/n2;-><init>(IB)V

    invoke-static {v0, v1}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x23

    if-lt v0, v1, :cond_3

    const/4 v0, 0x2

    if-ne v3, v0, :cond_3

    invoke-virtual {p0}, Landroid/app/Activity;->getReferrer()Landroid/net/Uri;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    move-result-object v1

    :cond_2
    const-string v0, "android"

    invoke-static {v1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {p1}, Landroid/content/Intent;->getFlags()I

    move-result p1

    const/high16 v0, 0x40000

    and-int/2addr p1, v0

    const/4 v4, 0x1

    if-nez p1, :cond_4

    :cond_3
    const/4 v4, 0x0

    :cond_4
    const/4 v0, 0x4

    if-eq v3, v0, :cond_5

    invoke-virtual {p0}, Landroid/app/Activity;->isInMultiWindowMode()Z

    move-result v0

    if-nez v0, :cond_5

    invoke-static {p0}, Lg14/j;->D(Landroid/content/Context;)Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_6

    :cond_5
    const/4 v1, 0x0

    :cond_6
    const/4 v0, 0x1

    if-nez v4, :cond_7

    if-nez v1, :cond_7

    const/4 v0, 0x0

    :cond_7
    invoke-static {p0, v0}, Lf89/p;->C3(Lb6/s;Z)Landroid/content/Intent;

    move-result-object v0

    invoke-static {p0, v0}, Lj77/w;->BS(Landroid/app/Activity;Landroid/content/Intent;)V

    return-void

    :cond_8
    invoke-static {p1}, Lf89/p;->BK(Landroid/content/Intent;)Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B4()Lh94/cr;

    move-result-object v0

    check-cast v0, Lh94/cs;

    invoke-virtual {v0}, Lh94/cs;->B()Z

    move-result v0

    const/4 v1, 0x2

    if-nez v0, :cond_9

    const-class v0, Lg56/b9;

    invoke-static {v0, v2}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg56/b9;

    invoke-virtual {v0}, Lg56/b9;->R()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x3

    if-eqz v0, :cond_9

    const/4 v1, 0x4

    :cond_9
    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B0()Lc68/b1;

    move-result-object v0

    new-instance v2, Lc70/bx;

    invoke-static {p0}, Lf89/p;->C2(Lcom/anthropic/claude/mainactivity/MainActivity;)I

    move-result v3

    const/16 v4, 0x14

    invoke-direct {v2, v3, v1, v4}, Lc70/bx;-><init>(IIB)V

    invoke-static {v0, v2}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    :cond_a
    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0}, Lcom/anthropic/claude/mainactivity/MainActivity;->BB(Landroid/content/Intent;Z)V

    new-instance v0, Lh94/p;

    const/16 v1, 0xd

    invoke-direct {v0, p0, v1}, Lh94/p;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {p0, p1, v0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B7(Landroid/content/Intent;Lp69/b;)V

    return-void
.end method

.method public final onPostResume()V
    .locals 5

    invoke-super {p0}, Landroid/app/Activity;->onPostResume()V

    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1e

    if-lt v3, v0, :cond_1

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->LG:Lh94/bp;

    if-eqz v0, :cond_0

    new-instance v1, Lh94/p;

    const/16 v2, 0xe

    invoke-direct {v1, p0, v2}, Lh94/p;-><init>(Ljava/lang/Object;B)V

    new-instance v2, Lh94/c2;

    const/4 v4, 0x5

    invoke-direct {v2, p0, v4}, Lh94/c2;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;B)V

    invoke-virtual {v0, v1, v2}, Lh94/bp;->B1(Lh94/p;Lh94/c2;)Z

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    :cond_0
    const/16 v0, 0x22

    if-lt v3, v0, :cond_1

    iget-object p0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->LH:Lp51/p;

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh94/b9;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lh94/b9;->C()V

    :cond_1
    return-void
.end method

.method public final onResume()V
    .locals 4

    invoke-super {p0}, Lcom/anthropic/claude/ui/composeactivity/b;->onResume()V

    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KH:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lh24/cj;

    new-instance v0, Lh91/cw;

    const/16 v1, 0x15

    invoke-direct {v0, v1}, Lh91/cw;-><init>(B)V

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Ljava/lang/ref/WeakReference;

    invoke-direct {v1, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v1, v3, Lh24/cj;->P:Ljava/lang/ref/WeakReference;

    iput-object v0, v3, Lh24/cj;->Q:Lp69/g;

    const/4 v2, 0x0

    iput-boolean v2, v3, Lh24/cj;->M:Z

    invoke-virtual {v3}, Lh24/cj;->D()Z

    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v1, Ld54/w7;

    invoke-virtual {v0, v1, v2}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld54/w7;

    iget-object v0, v0, Ld54/w7;->B:Landroid/content/SharedPreferences;

    const-string v1, "shell_crash_check_left_a_chat_at_ms"

    invoke-interface {v0, v1}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface {v0, v1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    const-string v2, "shell_crash_check_reopens_the_chat"

    invoke-interface {v1, v2}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V

    :cond_0
    return-void
.end method

.method public final onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 20

    move-object/from16 v1, p0

    iget-object v0, v1, Lcom/anthropic/claude/mainactivity/MainActivity;->KQ:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj63/bb;

    invoke-static {}, Lcom/anthropic/claude/mainactivity/MainActivity;->BJ()Ljava/lang/String;

    move-result-object v9

    iget-object v1, v1, Lcom/anthropic/claude/mainactivity/MainActivity;->KR:Lp51/h;

    invoke-interface {v1}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lj63/cj;

    invoke-static {v0, v1}, Lj63/ch;->C(Lj63/bb;Lj63/cj;)Lj63/b2;

    move-result-object v17

    new-instance v4, Landroid/os/Bundle;

    invoke-direct {v4}, Landroid/os/Bundle;-><init>()V

    invoke-virtual/range {v17 .. v17}, Lj63/b2;->D()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const-string v1, "count"

    invoke-virtual {v4, v1, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    invoke-virtual/range {v17 .. v17}, Lj63/b2;->D()Ljava/util/List;

    move-result-object v6

    check-cast v6, Ljava/util/ArrayList;

    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v13

    const/4 v5, 0x0

    const/4 v7, 0x0

    :goto_0
    if-ge v5, v13, :cond_6

    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v18

    add-int/lit8 v5, v5, 0x1

    add-int/lit8 v19, v7, 0x1

    if-ltz v7, :cond_5

    check-cast v18, Lj63/b4;

    invoke-virtual/range {v18 .. v18}, Lj63/b4;->B38()J

    move-result-wide v14

    invoke-virtual/range {v18 .. v18}, Lj63/b4;->B39()Lj63/x;

    move-result-object v16

    invoke-virtual/range {v18 .. v18}, Lj63/b4;->B40()Ljava/lang/String;

    move-result-object v10

    new-instance v3, Landroid/os/Bundle;

    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    invoke-static/range {v16 .. v16}, Lj18/bf5;->R(Lj63/x;)I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_4

    const-string v8, "kind"

    if-eqz v0, :cond_1

    const-string v11, "mime_type"

    const-string v12, "address"

    const/4 v1, 0x1

    if-eq v0, v1, :cond_0

    const-string v0, "FILE_BY_NAME"

    invoke-virtual {v3, v8, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    check-cast v16, Lj63/m;

    invoke-virtual/range {v16 .. v16}, Lj63/m;->B38()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v12, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "name"

    invoke-virtual/range {v16 .. v16}, Lj63/m;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual/range {v16 .. v16}, Lj63/m;->D9()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v11, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_0
    const-string v0, "ATTACHMENT"

    invoke-virtual {v3, v8, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    check-cast v16, Lj63/n;

    invoke-virtual/range {v16 .. v16}, Lj63/n;->B40()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v12, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "intent_mime_type"

    invoke-virtual/range {v16 .. v16}, Lj63/n;->B38()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual/range {v16 .. v16}, Lj63/n;->B42()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v11, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "sender_granted"

    invoke-virtual/range {v16 .. v16}, Lj63/n;->B41()Z

    move-result v1

    invoke-virtual {v3, v0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    const-string v0, "waits_for_send"

    invoke-virtual/range {v16 .. v16}, Lj63/n;->Q6()Z

    move-result v1

    invoke-virtual {v3, v0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    goto :goto_1

    :cond_1
    const-string v0, "TEXT"

    invoke-virtual {v3, v8, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    check-cast v16, Lj63/bc_;

    invoke-virtual/range {v16 .. v16}, Lj63/bc_;->getText()Ljava/lang/String;

    move-result-object v0

    const-string v1, "text"

    invoke-virtual {v3, v1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual/range {v16 .. v16}, Lj63/bc_;->B38()Lc70/df;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v1

    :cond_2
    const-string v0, "source"

    invoke-virtual {v3, v0, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "with_files"

    invoke-virtual/range {v16 .. v16}, Lj63/bc_;->B39()Z

    move-result v1

    invoke-virtual {v3, v0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    :goto_1
    const-string v0, "key"

    invoke-virtual {v3, v0, v14, v15}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    if-eqz v10, :cond_3

    new-instance v0, Lk32/dg;

    invoke-direct {v0, v10}, Lk32/dg;-><init>(Ljava/lang/String;)V

    iget-object v0, v0, Lk32/dg;->B:Ljava/lang/String;

    const-string v1, "behind"

    invoke-virtual {v3, v1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_3
    invoke-static {v7}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v0, v3}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    move/from16 v7, v19

    goto/16 :goto_0

    :cond_4
    invoke-static {}, Lo80/k;->X()V

    return-void

    :cond_5
    invoke-static {}, Lp52/v;->B3()V

    const/4 v0, 0x0

    throw v0

    :cond_6
    new-instance v3, Landroid/os/Bundle;

    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    const-string v0, "mark"

    invoke-virtual/range {v17 .. v17}, Lj63/b2;->C()J

    move-result-wide v1

    invoke-virtual {v3, v0, v1, v2}, Landroid/os/BaseBundle;->putLong(Ljava/lang/String;J)V

    if-nez v9, :cond_7

    const/4 v9, 0x0

    :cond_7
    const-string v0, "account"

    invoke-virtual {v3, v0, v9}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual/range {v17 .. v17}, Lj63/b2;->D()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    const/4 v6, 0x0

    if-nez v0, :cond_8

    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_0
    invoke-virtual {v5, v4}, Landroid/os/Parcel;->writeBundle(Landroid/os/Bundle;)V

    invoke-virtual {v5}, Landroid/os/Parcel;->dataSize()I

    move-result v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v5}, Landroid/os/Parcel;->recycle()V

    :cond_8
    const/high16 v0, 0x10000

    if-gt v6, v0, :cond_9

    const-string v0, "shares"

    invoke-virtual {v3, v0, v4}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_3

    :cond_9
    sget-object v5, Lg31/d;->CG:Lg31/d;

    sget-object v4, Lg31/l;->B:Lc48/m;

    if-eqz v4, :cond_a

    invoke-virtual {v4, v5}, Lc48/m;->H(Lg31/k;)Z

    move-result v0

    if-eqz v0, :cond_a

    const-string v0, "Not saving the shares waiting for the Send to sheet: "

    const-string v1, " bytes is over the 65536-byte limit"

    invoke-static {v6, v0, v1}, Le8/l;->P(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "Claude"

    invoke-virtual {v4, v5, v1, v0}, Lc48/m;->J(Lg31/k;Ljava/lang/String;Ljava/lang/String;)V

    :cond_a
    invoke-virtual/range {v17 .. v17}, Lj63/b2;->D()Ljava/util/List;

    move-result-object v4

    new-instance v6, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {v4, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v6, v0}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v4, Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v7

    const/4 v5, 0x0

    :goto_2
    if-ge v5, v7, :cond_b

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v5, v5, 0x1

    check-cast v0, Lj63/b4;

    invoke-virtual {v0}, Lj63/b4;->B38()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_b
    invoke-static {v6}, Lp52/b2;->BS(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lp52/b2;->DV(Ljava/util/Collection;)[J

    move-result-object v0

    const-string v1, "keys"

    invoke-virtual {v3, v1, v0}, Landroid/os/BaseBundle;->putLongArray(Ljava/lang/String;[J)V

    :goto_3
    const-string v0, "com.anthropic.claude.sharing.inbound.CHOOSER_SHARES"

    move-object/from16 v4, p1

    invoke-virtual {v4, v0, v3}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B5()Lg53/m;

    move-result-object v0

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B6()I

    move-result v1

    new-instance v2, Lg74/b1;

    invoke-direct {v2, v1}, Lg74/b1;-><init>(I)V

    invoke-virtual {v0, v2}, Lg53/m;->B8(Ljava/lang/Object;)Lg53/q;

    move-result-object v0

    if-eqz v0, :cond_c

    const-string v1, "shown_session"

    iget-object v0, v0, Lg53/q;->CH:Ljava/lang/String;

    invoke-virtual {v4, v1, v0}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_c
    const-string v0, "android_holds_an_offer"

    move-object/from16 v1, p0

    iget-boolean v1, v1, Lcom/anthropic/claude/mainactivity/MainActivity;->L0:Z

    invoke-virtual {v4, v0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    invoke-super/range {p0 .. p1}, Lcom/anthropic/claude/ui/composeactivity/b;->onSaveInstanceState(Landroid/os/Bundle;)V

    return-void

    :catchall_0
    move-exception v0

    invoke-virtual {v5}, Landroid/os/Parcel;->recycle()V

    throw v0
.end method

.method public final onStart()V
    .locals 10

    invoke-super {p0}, Lcom/anthropic/claude/ui/composeactivity/b;->onStart()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_1

    invoke-static {}, Ljava/lang/Math;->random()D

    move-result-wide v0

    const-wide v2, 0x3f847ae147ae147bL    # 0.01

    cmpg-double v0, v0, v2

    if-gez v0, :cond_1

    new-instance v3, Lh39/b0;

    const-class v0, Lg21/t;

    const/4 v9, 0x0

    invoke-static {v0, v9}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg21/t;

    const-class v1, Lg62/c;

    invoke-static {v1, v9}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lg62/c;

    invoke-direct {v3, v0, v1}, Lh39/b0;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v3}, Lh39/b0;->Q()Z

    move-result v0

    if-eqz v0, :cond_1

    :try_start_0
    new-instance v0, Lj72/p;

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B2()Lg45/k;

    move-result-object v2

    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v3

    invoke-virtual {v3}, Lg16/m;->J()Lg16/b2;

    move-result-object v3

    const-class v4, Li36/j;

    invoke-virtual {v3, v4, v9}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Li36/j;

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B5()Lg53/m;

    move-result-object v4

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B0()Lc68/b1;

    move-result-object v5

    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v6

    invoke-virtual {v6}, Lg16/m;->J()Lg16/b2;

    move-result-object v6

    const-class v7, Lg56/b9;

    invoke-virtual {v6, v7, v9}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lg56/b9;

    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v7

    invoke-virtual {v7}, Lg16/m;->J()Lg16/b2;

    move-result-object v7

    const-class v8, Lg56/b0;

    invoke-virtual {v7, v8, v9}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lg56/b0;

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B1()Lg74/n;

    move-result-object v8

    invoke-direct/range {v0 .. v8}, Lj72/p;-><init>(Landroid/view/Window;Lg45/k;Li36/j;Lg53/m;Lc68/b1;Lg56/b9;Lg56/b0;Lg74/n;)V

    invoke-virtual {v0}, Lj72/p;->start()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    new-instance v0, Lp51/l;

    invoke-direct {v0, v1}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    :goto_0
    instance-of v1, v0, Lp51/l;

    if-eqz v1, :cond_0

    const/4 v0, 0x0

    :cond_0
    check-cast v0, Lj72/p;

    iput-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KF:Lj72/p;

    :cond_1
    return-void
.end method

.method public final onStop()V
    .locals 12

    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x25

    const/4 v10, 0x0

    if-lt v7, v0, :cond_1

    iget-boolean v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->L0:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KZ:Ld98/dt9;

    iget-object v0, v0, Ld98/dt9;->B:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    invoke-static {v0}, Lp52/b2;->CF(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk32/bp;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v1, v0, Lk32/bp;->B:Ljava/lang/String;

    :cond_0
    if-nez v1, :cond_1

    invoke-virtual {p0}, Landroid/app/Activity;->isChangingConfigurations()Z

    move-result v0

    if-nez v0, :cond_1

    iput-boolean v10, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->L0:Z

    invoke-static {p0, v10}, Lh94/b4;->C(Lcom/anthropic/claude/mainactivity/MainActivity;Z)V

    :cond_1
    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KD:Lp51/p;

    invoke-virtual {v0}, Lp51/p;->C()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj89/j;

    invoke-virtual {v0}, Lj89/j;->G()V

    :cond_2
    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KF:Lj72/p;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Lj72/p;->C()V

    :cond_3
    iput-object v10, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KF:Lj72/p;

    invoke-super {p0}, Landroid/app/Activity;->onStop()V

    const/4 v9, 0x1

    iput-boolean v9, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->L4:Z

    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->L3:Lp69/b;

    if-eqz v0, :cond_4

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    :cond_4
    iput-object v10, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->L3:Lp69/b;

    invoke-virtual {p0}, Landroid/app/Activity;->isChangingConfigurations()Z

    move-result v0

    if-eqz v0, :cond_5

    new-instance v3, Lg59/m;

    const-string v0, "the window was recreated before its session loaded"

    invoke-direct {v3, v0}, Lg59/m;-><init>(Ljava/lang/String;)V

    goto :goto_0

    :cond_5
    new-instance v3, Lg59/m;

    const-string v0, "the window left the screen before its session loaded"

    invoke-direct {v3, v0}, Lg59/m;-><init>(Ljava/lang/String;)V

    :goto_0
    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->LB:Lb70/w;

    invoke-virtual {v0, v3}, Lb70/w;->P(Lg59/m;)V

    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KQ:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj63/bb;

    iget-object v1, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KR:Lp51/h;

    invoke-interface {v1}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lj63/cj;

    invoke-static {v0, v1}, Lj63/ch;->C(Lj63/bb;Lj63/cj;)Lj63/b2;

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B5()Lg53/m;

    move-result-object v0

    invoke-virtual {v0}, Lg53/m;->B2()Lg16/b2;

    move-result-object v0

    const-class v5, Lc66/b;

    if-eqz v0, :cond_7

    invoke-virtual {v0, v5, v10}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc66/b;

    if-eqz v0, :cond_7

    iget-object v0, v0, Lc66/b;->B:Lg21/k;

    invoke-interface {v0}, Lg21/r;->C()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_6

    sget-object v1, Ld37/q;->C:Ld37/q;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ld37/q;->BS()Lg21/n;

    move-result-object v1

    invoke-static {v0, v1}, Lg21/p;->N(Lg21/r;Lg21/n;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    :cond_6
    if-eqz v2, :cond_7

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B3()Li58/q;

    move-result-object v1

    iget-object v1, v1, Li58/q;->B:Landroid/content/SharedPreferences;

    const-string v2, "session_load_in_on_create_next_launch"

    invoke-interface {v1, v2, v10}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    if-eq v0, v1, :cond_7

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/mainactivity/MainActivity;->BG(Z)V

    :cond_7
    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B5()Lg53/m;

    move-result-object v0

    invoke-virtual {v0}, Lg53/m;->B2()Lg16/b2;

    move-result-object v0

    const-class v3, Lg12/j;

    const-class v4, Lg12/b;

    const/4 v11, 0x2

    if-eqz v0, :cond_a

    invoke-virtual {v0, v5, v10}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc66/b;

    if-eqz v0, :cond_a

    iget-object v0, v0, Lc66/b;->B:Lg21/k;

    invoke-interface {v0}, Lg21/r;->J()Z

    move-result v1

    if-eqz v1, :cond_8

    sget-object v1, Ld37/q;->C:Ld37/q;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ld37/q;->W()Lg21/n;

    move-result-object v1

    invoke-static {v0, v1}, Lg21/p;->N(Lg21/r;Lg21/n;)Z

    move-result v0

    const/4 v6, 0x1

    if-nez v0, :cond_9

    :cond_8
    const/4 v6, 0x0

    :cond_9
    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B3()Li58/q;

    move-result-object v0

    iget-object v0, v0, Li58/q;->B:Landroid/content/SharedPreferences;

    const-string v1, "cronet_starts_after_first_screen_next_launch"

    invoke-interface {v0, v1, v10}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eq v6, v0, :cond_a

    invoke-static {v4, v10}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lg12/b;

    invoke-static {v3, v10}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    new-instance v1, Lh94/c8;

    invoke-direct {v1, p0, v6, v9}, Lh94/c8;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;ZB)V

    invoke-static {v8, v0, v10, v1, v11}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    :cond_a
    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B5()Lg53/m;

    move-result-object v0

    invoke-virtual {v0}, Lg53/m;->B2()Lg16/b2;

    move-result-object v0

    if-eqz v0, :cond_d

    invoke-virtual {v0, v5, v10}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc66/b;

    if-eqz v0, :cond_d

    iget-object v6, v0, Lc66/b;->B:Lg21/k;

    invoke-interface {v6}, Lg21/r;->C()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_c

    sget-object v0, Ld37/q;->C:Ld37/q;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ld37/q;->Z()Lg21/b1;

    move-result-object v0

    sget-object v1, Lg59/z;->CH:Lg59/z;

    sget-object v2, Lq13/bc_;->B:Lq13/bc_;

    invoke-static {v6, v0, v2, v1}, Lg21/p;->Q(Lg21/r;Lg21/b1;Lq09/d;Lg59/z;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    const/4 v1, 0x0

    if-eqz v0, :cond_b

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v1

    :cond_b
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    :cond_c
    if-eqz v1, :cond_d

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v6

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B3()Li58/q;

    move-result-object v0

    iget-object v0, v0, Li58/q;->B:Landroid/content/SharedPreferences;

    const-string v1, "io_gate_places_next_launch"

    invoke-interface {v0, v1, v10}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    if-eq v6, v0, :cond_d

    invoke-static {v4, v10}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lg12/b;

    invoke-static {v3, v10}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    new-instance v1, Lh94/c9;

    invoke-direct {v1, p0, v6, v9}, Lh94/c9;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;IB)V

    invoke-static {v8, v0, v10, v1, v11}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    :cond_d
    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B5()Lg53/m;

    move-result-object v0

    invoke-virtual {v0}, Lg53/m;->B2()Lg16/b2;

    move-result-object v0

    if-eqz v0, :cond_f

    invoke-virtual {v0, v5, v10}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc66/b;

    if-eqz v0, :cond_f

    iget-object v0, v0, Lc66/b;->B:Lg21/k;

    invoke-interface {v0}, Lg21/r;->C()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_e

    sget-object v1, Ld37/q;->C:Ld37/q;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ld37/q;->BZ()Lg21/n;

    move-result-object v1

    invoke-static {v0, v1}, Lg21/p;->N(Lg21/r;Lg21/n;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    :cond_e
    if-eqz v2, :cond_f

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B3()Li58/q;

    move-result-object v0

    iget-object v0, v0, Li58/q;->B:Landroid/content/SharedPreferences;

    const-string v1, "telemetry_awaits_first_screen_next_launch"

    invoke-interface {v0, v1, v10}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eq v6, v0, :cond_f

    invoke-static {v4, v10}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lg12/b;

    invoke-static {v3, v10}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    new-instance v1, Lh94/c8;

    const/4 v2, 0x4

    invoke-direct {v1, p0, v6, v2}, Lh94/c8;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;ZB)V

    invoke-static {v8, v0, v10, v1, v11}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    :cond_f
    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B5()Lg53/m;

    move-result-object v0

    invoke-virtual {v0}, Lg53/m;->B2()Lg16/b2;

    move-result-object v0

    if-eqz v0, :cond_11

    invoke-virtual {v0, v5, v10}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc66/b;

    if-eqz v0, :cond_11

    iget-object v0, v0, Lc66/b;->B:Lg21/k;

    invoke-interface {v0}, Lg21/r;->C()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_10

    sget-object v1, Ld37/q;->C:Ld37/q;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ld37/q;->BF()Lg21/n;

    move-result-object v1

    invoke-static {v0, v1}, Lg21/p;->N(Lg21/r;Lg21/n;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    :cond_10
    if-eqz v2, :cond_11

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B3()Li58/q;

    move-result-object v0

    iget-object v0, v0, Li58/q;->B:Landroid/content/SharedPreferences;

    const-string v1, "late_first_screen_reads_code_next_launch"

    invoke-interface {v0, v1, v10}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eq v6, v0, :cond_11

    invoke-static {v4, v10}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lg12/b;

    invoke-static {v3, v10}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    new-instance v1, Lh94/c8;

    invoke-direct {v1, p0, v6, v11}, Lh94/c8;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;ZB)V

    invoke-static {v8, v0, v10, v1, v11}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    :cond_11
    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->L2:Ljava/lang/Boolean;

    sget-object v8, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v8}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_12

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B3()Li58/q;

    move-result-object v0

    iget-object v0, v0, Li58/q;->B:Landroid/content/SharedPreferences;

    const-string v1, "listed_own_task_on_build"

    invoke-interface {v0, v1, v10}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sget-object v1, Landroid/os/Build;->FINGERPRINT:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_12

    invoke-static {v4, v10}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lg12/b;

    invoke-static {v3, v10}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    new-instance v1, Ld71/hs;

    const/16 v2, 0xa

    invoke-direct {v1, p0, v10, v2}, Ld71/hs;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-static {v6, v0, v10, v1, v11}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    :cond_12
    const/16 v0, 0x1e

    if-lt v7, v0, :cond_13

    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->LG:Lh94/bp;

    if-eqz v0, :cond_13

    invoke-virtual {v0}, Lh94/bp;->B0()V

    :cond_13
    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B5()Lg53/m;

    move-result-object v0

    invoke-virtual {v0}, Lg53/m;->B2()Lg16/b2;

    move-result-object v0

    const/4 v6, 0x0

    if-eqz v0, :cond_14

    invoke-virtual {v0, v5, v10}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lc66/b;

    :cond_14
    const/4 v0, 0x0

    if-eqz v6, :cond_15

    invoke-virtual {v6}, Lc66/b;->D()Ljava/lang/Boolean;

    move-result-object v0

    invoke-static {v0, v8}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    :cond_15
    if-nez v0, :cond_16

    invoke-static {v4, v10}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lg12/b;

    invoke-static {v3, v10}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    new-instance v1, Lg77/c;

    const/16 v2, 0x1d

    invoke-direct {v1, p0, v2}, Lg77/c;-><init>(Ljava/lang/Object;B)V

    invoke-static {v8, v0, v10, v1, v11}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    :cond_16
    if-eqz v6, :cond_1a

    invoke-virtual {v6}, Lc66/b;->C()Ljava/lang/Boolean;

    move-result-object v0

    if-eqz v0, :cond_1a

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    if-eqz v8, :cond_17

    invoke-virtual {v6}, Lc66/b;->B()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_17

    const-string v1, ":base"

    invoke-static {v0, v1, v10}, Lp79/b5;->BW(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    const/4 v6, 0x1

    if-eq v0, v9, :cond_18

    :cond_17
    const/4 v6, 0x0

    :cond_18
    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B3()Li58/q;

    move-result-object v0

    iget-object v0, v0, Li58/q;->B:Landroid/content/SharedPreferences;

    const-string v1, "launch_picture_next_launch"

    invoke-interface {v0, v1, v10}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-ne v8, v0, :cond_19

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B3()Li58/q;

    move-result-object v0

    iget-object v0, v0, Li58/q;->B:Landroid/content/SharedPreferences;

    const-string v1, "launch_picture_as_base_next_launch"

    invoke-interface {v0, v1, v10}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eq v6, v0, :cond_1a

    :cond_19
    invoke-static {v4, v10}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lg12/b;

    invoke-static {v3, v10}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    new-instance v1, Ld37/j8;

    invoke-direct {v1, v8, p0, v6, v10}, Ld37/j8;-><init>(ZLcom/anthropic/claude/mainactivity/MainActivity;ZLp58/f;)V

    invoke-static {v9, v0, v10, v1, v11}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    :cond_1a
    const/16 v0, 0x22

    if-lt v7, v0, :cond_1c

    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->LH:Lp51/p;

    if-eqz v0, :cond_1c

    invoke-virtual {v0}, Lp51/p;->C()Z

    move-result v1

    if-nez v1, :cond_1b

    const/4 v0, 0x0

    :cond_1b
    if-eqz v0, :cond_1c

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh94/b9;

    if-eqz v0, :cond_1c

    invoke-virtual {v0}, Lh94/b9;->B()V

    :cond_1c
    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B5()Lg53/m;

    move-result-object v0

    invoke-virtual {v0}, Lg53/m;->B2()Lg16/b2;

    move-result-object v0

    if-eqz v0, :cond_20

    invoke-virtual {v0, v5, v10}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lc66/b;

    if-eqz v5, :cond_20

    iget-object v0, v5, Lc66/b;->B:Lg21/k;

    invoke-interface {v0}, Lg21/r;->C()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_1f

    sget-object v1, Ld37/q;->C:Ld37/q;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ld37/q;->B1()Lg21/n;

    move-result-object v1

    invoke-static {v0, v1}, Lg21/p;->N(Lg21/r;Lg21/n;)Z

    move-result v0

    if-eqz v0, :cond_1d

    invoke-virtual {v5}, Lc66/b;->B()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    if-nez v0, :cond_1e

    :cond_1d
    const/4 v1, 0x0

    :cond_1e
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    :cond_1f
    if-eqz v2, :cond_20

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B3()Li58/q;

    move-result-object v0

    iget-object v0, v0, Li58/q;->B:Landroid/content/SharedPreferences;

    const-string v1, "launch_logo_next_launch"

    invoke-interface {v0, v1, v10}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eq v5, v0, :cond_20

    invoke-static {v4, v10}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lg12/b;

    invoke-static {v3, v10}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    new-instance v1, Lh94/c8;

    const/4 v2, 0x3

    invoke-direct {v1, p0, v5, v2}, Lh94/c8;-><init>(Lcom/anthropic/claude/mainactivity/MainActivity;ZB)V

    invoke-static {v4, v0, v10, v1, v11}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    :cond_20
    return-void
.end method

.method public final onUserInteraction()V
    .locals 3

    invoke-super {p0}, Landroid/app/Activity;->onUserInteraction()V

    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KG:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg29/n;

    iget-object v1, v0, Lg29/n;->B:Lg62/c;

    invoke-interface {v1}, Lg62/c;->G()J

    move-result-wide v1

    iput-wide v1, v0, Lg29/n;->C:J

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    iget-object p0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->LG:Lh94/bp;

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Lh94/bp;->C()V

    :cond_0
    return-void
.end method

.method public final onWindowFocusChanged(Z)V
    .locals 8

    invoke-super {p0, p1}, Lcom/anthropic/claude/ui/composeactivity/b;->onWindowFocusChanged(Z)V

    iget-object v0, p0, Lcom/anthropic/claude/mainactivity/MainActivity;->KN:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lh80/dp;

    invoke-virtual {p0}, Lcom/anthropic/claude/mainactivity/MainActivity;->B6()I

    move-result v0

    iget-object v6, v2, Lh80/dp;->K:Ljava/util/LinkedHashMap;

    if-eqz p1, :cond_0

    new-instance v1, Lg74/b1;

    invoke-direct {v1, v0}, Lg74/b1;-><init>(I)V

    invoke-interface {v6, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    :cond_0
    iget-object v0, v2, Lh80/dp;->D:Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    iget-object v7, v2, Lh80/dp;->B:Lg74/n;

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_1
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v0, v5

    check-cast v0, Lg74/b1;

    iget v1, v0, Lg74/b1;->B:I

    iget-object v1, v7, Lg74/n;->Q:Lh9/cj;

    invoke-virtual {v1}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map;

    invoke-interface {v1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v7

    const/4 v4, 0x0

    :goto_1
    if-ge v4, v7, :cond_3

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    add-int/lit8 v4, v4, 0x1

    check-cast v5, Lg74/b1;

    iget v0, v5, Lg74/b1;->B:I

    invoke-virtual {v2, v0}, Lh80/dp;->F(I)Lh80/dm;

    move-result-object v0

    invoke-virtual {v6, v5}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lh80/dm;

    invoke-virtual {v0, v1}, Lh80/dm;->D(Lh80/dm;)Lh80/dm;

    move-result-object v0

    invoke-interface {v6, v5, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_3
    :goto_2
    if-eqz p1, :cond_4

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x21

    if-ge v0, v1, :cond_4

    sget-object v0, Lk56/n4;->P:Lk56/c2;

    invoke-virtual {v0, p0}, Lk56/c2;->G(Lb6/s;)Lk56/n4;

    :cond_4
    return-void
.end method

.method public final startActivityForResult(Landroid/content/Intent;ILandroid/os/Bundle;)V
    .locals 4

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x24

    if-ge v0, v2, :cond_2

    invoke-virtual {p0}, Lb6/s;->getLifecycle()Lz9/x;

    move-result-object v0

    invoke-virtual {v0}, Lz9/x;->C()Lz9/w;

    move-result-object v0

    sget-object v1, Lz9/w;->CK:Lz9/w;

    invoke-virtual {v0, v1}, Lz9/w;->B(Lz9/w;)Z

    move-result v0

    if-nez v0, :cond_2

    sget-object v0, Li05/c7;->S:Ljava/util/LinkedHashSet;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_2

    :cond_0
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li05/c7;

    invoke-virtual {v0}, Li05/c7;->C()Z

    move-result v1

    if-eqz v1, :cond_1

    iget-boolean v1, v0, Li05/c7;->H:Z

    if-nez v1, :cond_1

    iget-object v0, v0, Li05/c7;->L:Landroid/view/View;

    if-eqz v0, :cond_1

    return-void

    :cond_2
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    const-string v1, "android.intent.action.CHOOSER"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    invoke-virtual {p1}, Landroid/content/Intent;->getFlags()I

    move-result v0

    const/high16 v1, 0x10080000

    and-int/2addr v0, v1

    if-nez v0, :cond_4

    :cond_3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x21

    if-gt v1, v0, :cond_4

    if-ge v0, v2, :cond_4

    invoke-static {p0}, Li05/bz;->B(Lb6/s;)Z

    move-result v0

    if-nez v0, :cond_4

    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0, p1}, Landroid/content/Intent;-><init>(Landroid/content/Intent;)V

    const/high16 v1, 0x40000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    move-result-object p1

    :cond_4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0, p1, p2, p3}, Lcom/anthropic/claude/mainactivity/MainActivity;->BK(Landroid/content/Intent;ILandroid/os/Bundle;)V

    return-void
.end method

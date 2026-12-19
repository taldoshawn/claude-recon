.class public final Lcom/anthropic/claude/bell/VoiceModeService;
.super Landroid/app/Service;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# static fields
.field public static final KK:J

.field public static final KL:J

.field public static final KM:J

.field public static final KN:J

.field public static final KP:J

.field public static final KQ:J

.field public static final synthetic KR:I


# instance fields
.field public CF:Ld92/br;

.field public CG:Lio/sentry/internal/debugmeta/d;

.field public CH:Lp90/cx;

.field public CJ:Landroid/media/session/MediaSession;

.field public final CK:Ld89/jz;

.field public final CL:Ld89/ln;

.field public final CM:Lg12/j;

.field public final CN:Lg62/c;

.field public final CP:Lg29/d;

.field public final JX:Lg74/n;

.field public final JZ:Lg56/bg;

.field public K0:Lp96/f;

.field public final K1:Lp96/f;

.field public final K2:Ld72/mw;

.field public final K3:Ld72/mw;

.field public K4:Lp90/cx;

.field public K5:Lp90/cx;

.field public K6:I

.field public K7:Ljava/lang/ref/WeakReference;

.field public K8:Lp90/cx;

.field public K9:I

.field public KB:Z

.field public KC:Z

.field public KD:J

.field public volatile KF:Z

.field public KG:Ld89/js;

.field public KH:Ljava/lang/Long;

.field public KJ:Lp90/cx;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    sget-object v0, Lp80/j;->CG:Lp80/h;

    sget-object v4, Lp80/m;->CL:Lp80/m;

    const/4 v2, 0x1

    invoke-static {v2, v4}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/bell/VoiceModeService;->KK:J

    const/16 v6, 0x1e

    invoke-static {v6, v4}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/bell/VoiceModeService;->KL:J

    sget-object v3, Lp80/m;->CK:Lp80/m;

    const/4 v5, 0x5

    invoke-static {v5, v3}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/bell/VoiceModeService;->KM:J

    invoke-static {v6, v3}, Lp80/l;->W(ILp80/m;)J

    invoke-static {v2, v4}, Lp80/l;->W(ILp80/m;)J

    invoke-static {v6, v3}, Lp80/l;->W(ILp80/m;)J

    const/4 v0, 0x0

    invoke-static {v0, v3}, Lp80/l;->W(ILp80/m;)J

    invoke-static {v0, v3}, Lp80/l;->W(ILp80/m;)J

    const/4 v0, 0x3

    invoke-static {v0, v3}, Lp80/l;->W(ILp80/m;)J

    invoke-static {v5, v3}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v4

    invoke-static {v6, v3}, Lp80/l;->W(ILp80/m;)J

    const/16 v0, 0xa

    invoke-static {v0, v3}, Lp80/l;->W(ILp80/m;)J

    invoke-static {v2, v3}, Lp80/l;->W(ILp80/m;)J

    new-instance v0, Lp80/j;

    sget-object v0, Lp52/bc_;->CF:Lp52/bc_;

    invoke-static {v0}, Lp52/b2;->DZ(Ljava/lang/Iterable;)Ljava/util/Set;

    invoke-static {v0}, Lp52/b2;->DZ(Ljava/lang/Iterable;)Ljava/util/Set;

    const/4 v6, 0x2

    invoke-static {v6, v3}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    invoke-static {v4, v5, v0, v1}, Lp80/j;->B2(JJ)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/bell/VoiceModeService;->KN:J

    invoke-static {v6, v3}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/bell/VoiceModeService;->KP:J

    invoke-static {v2, v3}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/bell/VoiceModeService;->KQ:J

    return-void
.end method

.method public constructor <init>()V
    .locals 8

    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    new-instance v0, Ld89/jz;

    invoke-direct {v0, p0}, Ld89/jz;-><init>(Lcom/anthropic/claude/bell/VoiceModeService;)V

    iput-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CK:Ld89/jz;

    const-class v0, Ld89/ln;

    const/4 v2, 0x0

    invoke-static {v0, v2}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld89/ln;

    iput-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CL:Ld89/ln;

    const-class v0, Lg12/j;

    invoke-static {v0, v2}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg12/j;

    iput-object v3, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CM:Lg12/j;

    const-class v0, Lg62/c;

    invoke-static {v0, v2}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg62/c;

    iput-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CN:Lg62/c;

    const-class v0, Lg29/d;

    invoke-static {v0, v2}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg29/d;

    iput-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CP:Lg29/d;

    const-class v0, Lg74/n;

    invoke-static {v0, v2}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg74/n;

    iput-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->JX:Lg74/n;

    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v1, Ld89/w;

    invoke-virtual {v0, v1, v2}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    const-class v0, Lg56/bg;

    invoke-static {v0, v2}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg56/bg;

    iput-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->JZ:Lg56/bg;

    invoke-interface {v3}, Lg12/j;->getDefault()Lp90/b4;

    move-result-object v0

    invoke-static {}, Lp90/b9;->J()Lp90/d0;

    move-result-object v1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0, v1}, Lm90/jk;->C9(Lp58/k;Lp58/k;)Lp58/k;

    move-result-object v0

    invoke-static {v0}, Lp90/b9;->D(Lp58/k;)Lp96/f;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->K0:Lp96/f;

    invoke-interface {v3}, Lg12/j;->D()Lp90/b4;

    move-result-object v0

    invoke-static {}, Lp90/b9;->J()Lp90/d0;

    move-result-object v1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0, v1}, Lm90/jk;->C9(Lp58/k;Lp58/k;)Lp58/k;

    move-result-object v0

    invoke-static {v0}, Lp90/b9;->D(Lp58/k;)Lp96/f;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->K1:Lp96/f;

    new-instance v0, Ld72/mw;

    const-string v4, ""

    const-string v5, "57b5935eb327"

    move-object v2, p0

    const/4 v1, 0x1

    const/4 v3, 0x0

    const/4 v6, 0x0

    const/16 v7, 0xc

    invoke-direct/range {v0 .. v7}, Ld72/mw;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    iput-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->K2:Ld72/mw;

    new-instance v0, Ld72/mw;

    const-string v4, ""

    const-string v5, "964e0a95c766"

    const/16 v7, 0xf

    invoke-direct/range {v0 .. v7}, Ld72/mw;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    iput-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->K3:Ld72/mw;

    return-void

    :cond_0
    invoke-static {}, Lo80/k;->T()V

    throw v2
.end method

.method public static B(Lcom/anthropic/claude/bell/VoiceModeService;ZZI)Landroid/app/Notification;
    .locals 12

    and-int/lit8 v0, p3, 0x2

    const/4 v10, 0x0

    if-eqz v0, :cond_0

    const/4 v10, 0x1

    :cond_0
    and-int/lit8 v0, p3, 0x4

    if-eqz v0, :cond_1

    const/4 p2, 0x0

    :cond_1
    new-instance v3, Landroid/content/Intent;

    const-string v0, "android.intent.action.VIEW"

    invoke-direct {v3, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    new-instance v0, Landroid/content/ComponentName;

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    const-string v2, "com.anthropic.claude.deeplink.CallWindowActivity"

    invoke-direct {v0, v1, v2}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    const/high16 v0, 0x30000000

    invoke-virtual {v3, v0}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CG:Lio/sentry/internal/debugmeta/d;

    if-eqz v0, :cond_2

    iget-object v0, v0, Lio/sentry/internal/debugmeta/d;->CG:Ljava/lang/Object;

    check-cast v0, Lp69/g;

    invoke-interface {v0, v3}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    const/16 v0, 0x1f4

    const/high16 v2, 0xc000000

    invoke-static {p0, v0, v3, v2}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v11

    new-instance v0, Landroid/content/Intent;

    const-class v4, Lcom/anthropic/claude/bell/VoiceModeService;

    invoke-direct {v0, p0, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "com.anthropic.claude.bell.STOP"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    const/16 v1, 0x1f7

    invoke-static {p0, v1, v0, v2}, Landroid/app/PendingIntent;->getService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v6

    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CF:Ld92/br;

    const/4 v3, 0x0

    const/4 p3, 0x1

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Ld92/br;->CL()Z

    move-result v0

    if-ne v0, p3, :cond_3

    const/4 v3, 0x1

    :cond_3
    new-instance v5, Landroid/content/Intent;

    invoke-direct {v5, p0, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    if-eqz v3, :cond_4

    const-string v0, "com.anthropic.claude.bell.UNMUTE"

    goto :goto_0

    :cond_4
    const-string v0, "com.anthropic.claude.bell.MUTE"

    :goto_0
    invoke-virtual {v5, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v0

    const/16 v1, 0x1f8

    invoke-static {p0, v1, v0, v2}, Landroid/app/PendingIntent;->getService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v5

    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CF:Ld92/br;

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Ld92/br;->BM()Z

    move-result v0

    if-eq v0, p3, :cond_6

    :cond_5
    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CF:Ld92/br;

    const/4 v8, 0x1

    if-eqz v0, :cond_7

    invoke-virtual {v0}, Ld92/br;->B4()Z

    move-result v0

    if-ne v0, p3, :cond_7

    :cond_6
    const/4 v8, 0x0

    :cond_7
    new-instance v4, Lb05/bv;

    const v0, 0x7f0800aa

    if-eqz v3, :cond_8

    const v0, 0x7f0800ab

    :cond_8
    invoke-static {p0, v0}, Landroidx/core/graphics/drawable/IconCompat;->D(Landroid/content/Context;I)Landroidx/core/graphics/drawable/IconCompat;

    move-result-object v0

    const v1, 0x7f140311

    if-eqz v3, :cond_9

    const v1, 0x7f140316

    :cond_9
    invoke-static {p0, v1}, Lg35/f;->F(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v4, v0, v1, v5}, Lb05/bv;-><init>(Landroidx/core/graphics/drawable/IconCompat;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)V

    iput-boolean v3, v4, Lb05/bv;->D:Z

    invoke-virtual {v4}, Lb05/bv;->B()Lp4/l;

    move-result-object v9

    invoke-virtual {p0}, Lcom/anthropic/claude/bell/VoiceModeService;->N()Z

    move-result v0

    if-eqz v0, :cond_a

    sget-wide v4, Lj93/d;->M:J

    goto :goto_1

    :cond_a
    invoke-static {}, Lj93/bd;->L()Lj93/x;

    move-result-object v0

    iget-object v0, v0, Lj93/x;->B:Lj93/s;

    invoke-interface {v0}, Lj93/s;->CT()J

    move-result-wide v4

    :goto_1
    new-instance v3, Lp4/q;

    sget-object v0, Lg39/k;->CK:Lg39/k;

    const-string v0, "voice_mode_notification_channel_v2"

    invoke-direct {v3, p0, v0}, Lp4/q;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/bell/VoiceModeService;->M()Z

    move-result v0

    const v1, 0x7f141808

    if-eqz v0, :cond_b

    const v1, 0x7f142889

    :cond_b
    invoke-static {p0, v1}, Lg35/f;->F(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp4/q;->H(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    iput-object v0, v3, Lp4/q;->G:Ljava/lang/CharSequence;

    iget-object v7, v3, Lp4/q;->BF:Landroid/app/Notification;

    const v0, 0x7f080259

    iput v0, v7, Landroid/app/Notification;->icon:I

    invoke-static {v4, v5}, Lk3/k;->B7(J)I

    move-result v0

    iput v0, v3, Lp4/q;->B4:I

    iput-boolean p3, v3, Lp4/q;->B0:Z

    iput-boolean p3, v3, Lp4/q;->B1:Z

    const/4 v0, 0x2

    invoke-virtual {v3, v0, p3}, Lp4/q;->S(IZ)V

    const/16 v0, 0x10

    const/4 v2, 0x0

    invoke-virtual {v3, v0, v2}, Lp4/q;->S(IZ)V

    if-eqz p1, :cond_c

    new-instance v0, Lk61/c;

    invoke-direct {v0, p0}, Lk61/c;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0}, Lk61/c;->B()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_d

    :cond_c
    const-string v1, "call"

    :cond_d
    iput-object v1, v3, Lp4/q;->B2:Ljava/lang/String;

    iget-wide v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->KD:J

    iput-wide v0, v7, Landroid/app/Notification;->when:J

    iput-boolean p3, v3, Lp4/q;->N:Z

    sget-object v0, Landroid/os/Build;->MODEL:Ljava/lang/String;

    const-string v1, "I2501"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_e

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x25

    if-lt v0, v4, :cond_e

    const/4 v1, 0x1

    :cond_e
    xor-int/lit8 v0, v1, 0x1

    iput-boolean v0, v3, Lp4/q;->P:Z

    iput-object v11, v3, Lp4/q;->J:Landroid/app/PendingIntent;

    iput-object v6, v7, Landroid/app/Notification;->deleteIntent:Landroid/app/PendingIntent;

    const/4 v0, 0x2

    if-nez p2, :cond_f

    const/4 v0, 0x1

    :cond_f
    iput v0, v3, Lp4/q;->BC:I

    iput-boolean p1, v3, Lp4/q;->BG:Z

    if-eqz v10, :cond_14

    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1c

    const/4 v1, 0x0

    if-lt v4, v0, :cond_10

    const-class v0, Landroid/app/ActivityManager;

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/ActivityManager;

    if-eqz v0, :cond_10

    invoke-static {v0}, Lc32/b;->B3(Landroid/app/ActivityManager;)Z

    move-result v0

    if-ne v0, p3, :cond_10

    const/4 v1, 0x1

    :cond_10
    const/16 v0, 0x1f

    if-lt v4, v0, :cond_14

    const/16 v0, 0x21

    if-lt v4, v0, :cond_11

    if-nez v1, :cond_14

    :cond_11
    sget-object v0, Lg39/k;->CK:Lg39/k;

    invoke-static {p0, v0}, Lg39/q;->C(Landroid/content/Context;Lg39/k;)Z

    move-result v0

    if-eqz v0, :cond_14

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v0

    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/pm/PackageItemInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    move-result-object v7

    const v0, 0x7f0800be

    invoke-static {p0, v0}, Landroidx/core/graphics/drawable/IconCompat;->D(Landroid/content/Context;I)Landroidx/core/graphics/drawable/IconCompat;

    move-result-object v0

    new-instance v4, Lp4/bs;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    iput-object v7, v4, Lp4/bs;->B:Ljava/lang/CharSequence;

    iput-object v0, v4, Lp4/bs;->C:Landroidx/core/graphics/drawable/IconCompat;

    iput-object v2, v4, Lp4/bs;->D:Ljava/lang/String;

    iput-object v2, v4, Lp4/bs;->F:Ljava/lang/String;

    iput-boolean v2, v4, Lp4/bs;->G:Z

    iput-boolean p3, v4, Lp4/bs;->H:Z

    new-instance v5, Lp4/t;

    const-string v0, "hangUpIntent is required"

    invoke-static {v6, v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    invoke-direct {v5}, Lp4/bn;-><init>()V

    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_13

    const/4 v0, 0x2

    iput v0, v5, Lp4/t;->G:I

    iput-object v4, v5, Lp4/t;->H:Lp4/bs;

    iput-object v2, v5, Lp4/t;->J:Landroid/app/PendingIntent;

    iput-object v2, v5, Lp4/t;->K:Landroid/app/PendingIntent;

    iput-object v6, v5, Lp4/t;->L:Landroid/app/PendingIntent;

    invoke-virtual {v3, v5}, Lp4/q;->B5(Lp4/bn;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/bell/VoiceModeService;->M()Z

    move-result v0

    if-eqz v0, :cond_12

    const v0, 0x7f142889

    invoke-static {p0, v0}, Lg35/f;->F(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v3, p0}, Lp4/q;->P(Ljava/lang/CharSequence;)V

    :cond_12
    if-eqz v8, :cond_16

    invoke-virtual {v3, v9}, Lp4/q;->C(Lp4/l;)V

    goto :goto_2

    :cond_13
    const-string v0, "person must have a non-empty a name"

    invoke-static {v0}, Lp99/d;->B3(Ljava/lang/String;)V

    return-object v2

    :cond_14
    if-eqz v8, :cond_15

    invoke-virtual {v3, v9}, Lp4/q;->C(Lp4/l;)V

    :cond_15
    const v0, 0x7f140315

    invoke-static {p0, v0}, Lg35/f;->F(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v3, v2, p0, v6}, Lp4/q;->B(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)V

    :cond_16
    :goto_2
    invoke-virtual {v3}, Lp4/q;->F()Landroid/app/Notification;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object v0
.end method

.method public static L(Ld89/lg;)Z
    .locals 1

    check-cast p0, Ld92/br;

    invoke-virtual {p0}, Ld92/br;->BM()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Ld92/br;->BV()Ld92/bg;

    move-result-object v0

    iget-object v0, v0, Ld92/bg;->Z:Ll30/c;

    iget-object v0, v0, Ll30/c;->B:Ll19/mt;

    iget-object v0, v0, Ll19/mt;->W:Lp93/cf;

    iget-object v0, v0, Lp93/cf;->CF:Lp93/cz;

    invoke-interface {v0}, Lp93/cz;->getValue()Ljava/lang/Object;

    move-result-object v0

    instance-of v0, v0, Ll09/d3;

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method


# virtual methods
.method public final C()V
    .locals 3

    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CN:Lg62/c;

    invoke-interface {v0}, Lg62/c;->B()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->KH:Ljava/lang/Long;

    const/4 v1, 0x0

    iput-boolean v1, p0, Lcom/anthropic/claude/bell/VoiceModeService;->KC:Z

    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CL:Ld89/ln;

    invoke-static {v0, v1}, Ld89/ln;->L(Ld89/ln;Z)V

    iget-boolean v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->KF:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Landroid/app/Service;->stopForeground(I)V

    iput-boolean v1, p0, Lcom/anthropic/claude/bell/VoiceModeService;->KF:Z

    :cond_0
    new-instance v0, Lp4/bp;

    invoke-direct {v0, p0}, Lp4/bp;-><init>(Landroid/content/Context;)V

    iget-object v0, v0, Lp4/bp;->B:Landroid/app/NotificationManager;

    const/16 v2, 0x1f4

    invoke-virtual {v0, v1, v2}, Landroid/app/NotificationManager;->cancel(Ljava/lang/String;I)V

    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V

    return-void
.end method

.method public final D(JIZ)V
    .locals 11

    iget v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->K6:I

    if-eq p3, v0, :cond_0

    return-void

    :cond_0
    sget-object v0, Lg39/k;->CK:Lg39/k;

    invoke-static {p0, v0}, Lg39/q;->C(Landroid/content/Context;Lg39/k;)Z

    move-result v7

    iget-object v3, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CF:Ld92/br;

    const/4 v6, 0x0

    const/4 v8, 0x1

    if-eqz v3, :cond_b

    invoke-virtual {v3, v6, v7}, Ld92/br;->DH(ZZ)V

    xor-int/lit8 v4, v7, 0x1

    iput-boolean v4, v3, Ld92/br;->MZ:Z

    if-nez v7, :cond_1

    invoke-virtual {v3}, Ld92/br;->BV()Ld92/bg;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_1
    invoke-virtual {v3, v6}, Ld92/br;->CH(Z)V

    if-nez v7, :cond_7

    invoke-virtual {v3}, Ld92/br;->BV()Ld92/bg;

    move-result-object v0

    iget-object v5, v0, Ld92/bg;->B6:Ld92/g;

    iget-object v0, v5, Ld92/g;->M:Ljava/lang/Object;

    check-cast v0, Lp90/cx;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lp90/cm;->F()Z

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v8, :cond_3

    :cond_2
    const/4 v1, 0x0

    :cond_3
    iget-object v0, v5, Ld92/g;->M:Ljava/lang/Object;

    check-cast v0, Lp90/cx;

    if-eqz v0, :cond_4

    invoke-virtual {v0, v6}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_4
    if-nez v1, :cond_5

    iget-boolean v0, v3, Ld92/br;->NL:Z

    if-eqz v0, :cond_6

    :cond_5
    iget-object v0, v3, Ld92/br;->NM:Lh9/cj;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    :cond_6
    iput-boolean v6, v3, Ld92/br;->NL:Z

    :cond_7
    if-nez v7, :cond_8

    invoke-virtual {v3}, Ld92/br;->Q()Z

    :cond_8
    if-nez v7, :cond_9

    invoke-virtual {v3}, Ld92/br;->Q()Z

    move-result v0

    if-nez v0, :cond_9

    invoke-virtual {v3, v8}, Ld92/br;->D9(Z)V

    iput-boolean v8, v3, Ld92/br;->MW:Z

    :cond_9
    invoke-virtual {v3}, Ld92/br;->BV()Ld92/bg;

    move-result-object v0

    iget-object v0, v0, Ld92/bg;->Z:Ll30/c;

    iget-object v0, v0, Ll30/c;->B:Ll19/mt;

    iget-object v0, v0, Ll19/mt;->DK:Ll19/lv;

    invoke-virtual {v0, v4}, Ll19/lv;->F(Z)V

    invoke-virtual {v3}, Ld92/br;->CP()Z

    move-result v0

    if-eqz v0, :cond_a

    iput-boolean v8, v3, Ld92/br;->MT:Z

    :cond_a
    invoke-virtual {v3, v6}, Ld92/br;->DK(Z)V

    :cond_b
    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->K5:Lp90/cx;

    if-eqz v0, :cond_c

    invoke-virtual {v0, v6}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_c
    new-instance v0, Lp4/bp;

    invoke-direct {v0, p0}, Lp4/bp;-><init>(Landroid/content/Context;)V

    iget-object v0, v0, Lp4/bp;->B:Landroid/app/NotificationManager;

    invoke-virtual {v0}, Landroid/app/NotificationManager;->areNotificationsEnabled()Z

    move-result v0

    iget-object v3, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CM:Lg12/j;

    const/4 v4, 0x2

    if-eqz v0, :cond_d

    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->K0:Lp96/f;

    invoke-interface {v3}, Lg12/j;->B()Lp90/b4;

    move-result-object v1

    new-instance v2, Ld65/n;

    const/16 v5, 0x11

    invoke-direct {v2, p0, v5}, Ld65/n;-><init>(Ljava/lang/Object;B)V

    invoke-static {v0, v1, v6, v2, v4}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->K5:Lp90/cx;

    :cond_d
    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CF:Ld92/br;

    if-eqz v0, :cond_e

    invoke-virtual {v0}, Ld92/br;->BM()Z

    move-result v0

    if-ne v0, v8, :cond_e

    if-eqz p4, :cond_f

    :cond_e
    const/4 v8, 0x0

    :cond_f
    move-wide v9, p1

    if-nez v8, :cond_11

    if-eqz v7, :cond_10

    sget-wide v9, Lcom/anthropic/claude/bell/VoiceModeService;->KL:J

    goto :goto_0

    :cond_10
    sget-wide v9, Lcom/anthropic/claude/bell/VoiceModeService;->KK:J

    :cond_11
    :goto_0
    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->K4:Lp90/cx;

    if-eqz v0, :cond_12

    invoke-virtual {v0, v6}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_12
    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->K0:Lp96/f;

    invoke-interface {v3}, Lg12/j;->B()Lp90/b4;

    move-result-object v1

    new-instance v6, Ld89/k3;

    move-wide v2, p1

    move p1, p4

    move p4, p3

    move-wide p2, v2

    invoke-direct/range {v6 .. v15}, Ld89/k3;-><init>(ZZJLcom/anthropic/claude/bell/VoiceModeService;ZJI)V

    const/4 v2, 0x0

    invoke-static {v0, v1, v2, v6, v4}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->K4:Lp90/cx;

    return-void
.end method

.method public final F(Ld89/mk;)V
    .locals 5

    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CF:Ld92/br;

    const/4 v3, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ld92/br;->BV()Ld92/bg;

    move-result-object v0

    iget-object v3, v0, Ld92/bg;->Z:Ll30/c;

    :cond_0
    const/4 v2, 0x0

    iput-boolean v2, p0, Lcom/anthropic/claude/bell/VoiceModeService;->KF:Z

    invoke-virtual {p0, p1}, Lcom/anthropic/claude/bell/VoiceModeService;->K(Ld89/mk;)V

    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CH:Lp90/cx;

    if-eqz v0, :cond_1

    invoke-virtual {v0, v2}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_1
    if-nez v3, :cond_2

    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Landroid/app/Service;->stopForeground(I)V

    new-instance v0, Lp4/bp;

    invoke-direct {v0, p0}, Lp4/bp;-><init>(Landroid/content/Context;)V

    iget-object v0, v0, Lp4/bp;->B:Landroid/app/NotificationManager;

    const/16 v1, 0x1f4

    invoke-virtual {v0, v2, v1}, Landroid/app/NotificationManager;->cancel(Ljava/lang/String;I)V

    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V

    return-void

    :cond_2
    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->K1:Lp96/f;

    new-instance v1, Ld89/r;

    const/4 v4, 0x2

    invoke-direct {v1, p1, p0, v3, v4}, Ld89/r;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v3, 0x3

    invoke-static {v0, v2, v2, v1, v3}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CH:Lp90/cx;

    return-void
.end method

.method public final G(Ld89/mk;Z)V
    .locals 6

    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CL:Ld89/ln;

    iget-object v2, v0, Ld89/ln;->N:Ld89/lf;

    iget v1, v0, Ld89/ln;->P:I

    add-int/lit8 v1, v1, 0x1

    iput v1, v0, Ld89/ln;->P:I

    iput-boolean p2, v0, Ld89/ln;->S:Z

    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CF:Ld92/br;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ld92/br;->B6()Z

    move-result v0

    const/4 v3, 0x1

    if-eq v0, v1, :cond_1

    :cond_0
    const/4 v3, 0x0

    :cond_1
    invoke-virtual {p0, p1}, Lcom/anthropic/claude/bell/VoiceModeService;->F(Ld89/mk;)V

    sget-object v0, Ld89/mk;->CN:Ld89/mk;

    if-ne p1, v0, :cond_3

    if-eqz v2, :cond_4

    iget-object v4, v2, Ld89/lf;->H:Ld89/fd;

    iget-object v5, v4, Ld89/fd;->C:Le99/f4;

    iget-boolean v0, v2, Ld89/lf;->P:Z

    if-nez v0, :cond_4

    iput-boolean v1, v2, Ld89/lf;->Q:Z

    iget-boolean v0, v2, Ld89/lf;->V:Z

    if-eqz v0, :cond_2

    invoke-virtual {v2}, Ld89/lf;->J()V

    iget-object v0, v4, Ld89/fd;->H:Le99/f4;

    invoke-virtual {v0}, Le99/f4;->invoke()Ljava/lang/Object;

    return-void

    :cond_2
    iput-boolean v3, v2, Ld89/lf;->Z:Z

    invoke-virtual {v5}, Le99/f4;->invoke()Ljava/lang/Object;

    return-void

    :cond_3
    if-eqz v2, :cond_4

    invoke-virtual {v2, v3, p2}, Ld89/lf;->H(ZZ)V

    :cond_4
    return-void
.end method

.method public final H(Ljava/lang/String;)V
    .locals 4

    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CG:Lio/sentry/internal/debugmeta/d;

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    iget-object v0, v0, Lio/sentry/internal/debugmeta/d;->CF:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    new-instance v1, Lk32/c;

    invoke-direct {v1, v0}, Lk32/c;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CF:Ld92/br;

    if-nez v0, :cond_0

    const/4 v1, 0x0

    :cond_0
    if-eqz v1, :cond_1

    iget-object v2, v1, Lk32/c;->B:Ljava/lang/String;

    :cond_1
    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CL:Ld89/ln;

    iget-object v0, v0, Ld89/ln;->N:Ld89/lf;

    move-object v1, v2

    if-eqz v0, :cond_2

    iget-object v1, v0, Ld89/lf;->D:Ljava/lang/String;

    :cond_2
    const/4 v0, 0x0

    if-eqz v1, :cond_3

    invoke-static {p1, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    :cond_3
    sget-object v3, Ld89/mk;->CM:Ld89/mk;

    if-eqz v0, :cond_4

    const/4 v0, 0x0

    invoke-virtual {p0, v3, v0}, Lcom/anthropic/claude/bell/VoiceModeService;->G(Ld89/mk;Z)V

    return-void

    :cond_4
    const/4 v0, 0x0

    if-eqz v2, :cond_5

    invoke-static {p1, v2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    :cond_5
    if-eqz v0, :cond_6

    iget-object p0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CF:Ld92/br;

    if-eqz p0, :cond_6

    invoke-virtual {p0, v3}, Ld92/br;->M(Ld89/mk;)V

    :cond_6
    return-void
.end method

.method public final K(Ld89/mk;)V
    .locals 5

    iget-object v3, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CL:Ld89/ln;

    const/4 v2, 0x0

    invoke-static {v3, v2}, Ld89/ln;->L(Ld89/ln;Z)V

    iget-object v0, v3, Ld89/ln;->R:Lh9/cj;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CJ:Landroid/media/session/MediaSession;

    if-eqz v0, :cond_0

    invoke-virtual {v0, v2}, Landroid/media/session/MediaSession;->setActive(Z)V

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CJ:Landroid/media/session/MediaSession;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/media/session/MediaSession;->release()V

    :cond_1
    iput-object v2, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CJ:Landroid/media/session/MediaSession;

    iget-object v4, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CF:Ld92/br;

    if-eqz v4, :cond_2

    iput-object v2, v3, Ld89/ln;->N:Ld89/lf;

    iget v0, v3, Ld89/ln;->Q:I

    add-int/lit8 v0, v0, 0x1

    iput v0, v3, Ld89/ln;->Q:I

    :cond_2
    if-eqz v4, :cond_3

    invoke-virtual {v4, p1}, Ld92/br;->M(Ld89/mk;)V

    :cond_3
    iput-object v2, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CF:Ld92/br;

    iput-object v2, p0, Lcom/anthropic/claude/bell/VoiceModeService;->K7:Ljava/lang/ref/WeakReference;

    iput-boolean v2, p0, Lcom/anthropic/claude/bell/VoiceModeService;->KC:Z

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->KD:J

    iget-object p0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->K0:Lp96/f;

    invoke-static {p0, v2}, Lp90/b9;->Q(Lp90/b8;Ljava/util/concurrent/CancellationException;)V

    return-void
.end method

.method public final M()Z
    .locals 2

    iget-object p0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CF:Ld92/br;

    const/4 v0, 0x0

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Ld92/br;->C7()Ll09/cf;

    move-result-object v0

    :cond_0
    sget-object v1, Ll09/cf;->K4:Ll09/cf;

    if-ne v0, v1, :cond_1

    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public final N()Z
    .locals 5

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v0, v0, Landroid/content/res/Configuration;->uiMode:I

    and-int/lit8 v0, v0, 0x30

    const/16 v1, 0x20

    const/4 v4, 0x0

    if-ne v0, v1, :cond_0

    const/4 v4, 0x1

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->JZ:Lg56/bg;

    check-cast v0, Lg56/b9;

    invoke-virtual {v0}, Lg56/b9;->Z()Lg56/bc_;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_5

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-class v1, Landroid/app/UiModeManager;

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/UiModeManager;

    const/4 v3, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/app/UiModeManager;->getNightMode()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    :cond_1
    const/4 v1, 0x1

    if-eqz v3, :cond_2

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v2, 0x2

    if-ne v0, v2, :cond_2

    return v1

    :cond_2
    if-eqz v3, :cond_5

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne v0, v1, :cond_5

    if-eqz v4, :cond_4

    const-class v0, Landroid/os/PowerManager;

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/PowerManager;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Landroid/os/PowerManager;->isPowerSaveMode()Z

    move-result v0

    if-eqz v0, :cond_4

    :cond_3
    return v1

    :cond_4
    const/4 v0, 0x0

    return v0

    :cond_5
    return v4
.end method

.method public final P()Ld89/js;
    .locals 6

    new-instance v3, Ld89/js;

    invoke-virtual {p0}, Lcom/anthropic/claude/bell/VoiceModeService;->N()Z

    move-result v5

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Configuration;->getLocales()Landroid/os/LocaleList;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CF:Ld92/br;

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ld92/br;->BM()Z

    move-result v0

    const/4 v1, 0x0

    if-eq v0, v2, :cond_2

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CF:Ld92/br;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ld92/br;->CL()Z

    move-result v0

    if-ne v0, v2, :cond_1

    const/4 v1, 0x1

    :cond_1
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    :cond_2
    invoke-virtual {p0}, Lcom/anthropic/claude/bell/VoiceModeService;->M()Z

    move-result p0

    invoke-direct {v3, v5, v4, v1, p0}, Ld89/js;-><init>(ZLandroid/os/LocaleList;Ljava/lang/Boolean;Z)V

    return-object v3
.end method

.method public final Q(I)Ljava/lang/RuntimeException;
    .locals 5

    const/4 v0, 0x0

    const/4 v1, 0x4

    const/4 v2, 0x1

    invoke-static {p0, v2, v0, v1}, Lcom/anthropic/claude/bell/VoiceModeService;->B(Lcom/anthropic/claude/bell/VoiceModeService;ZZI)Landroid/app/Notification;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x1d

    if-lt v3, v4, :cond_0

    invoke-static {p0, v0, p1}, Lb61/q;->B3(Lcom/anthropic/claude/bell/VoiceModeService;Landroid/app/Notification;I)V

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_1

    :cond_0
    const/16 p1, 0x1f4

    invoke-virtual {p0, p1, v0}, Landroid/app/Service;->startForeground(ILandroid/app/Notification;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    :goto_0
    move-object p1, v1

    :goto_1
    if-eqz p1, :cond_1

    return-object p1

    :cond_1
    iget-object p1, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CH:Lp90/cx;

    if-eqz p1, :cond_2

    invoke-virtual {p1, v1}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_2
    iput-boolean v2, p0, Lcom/anthropic/claude/bell/VoiceModeService;->KF:Z

    iput-object v1, p0, Lcom/anthropic/claude/bell/VoiceModeService;->KG:Ld89/js;

    return-object v1
.end method

.method public final R(I)V
    .locals 9

    const/4 v0, 0x1

    const/4 v2, 0x0

    const/4 v4, 0x1

    const/4 v5, 0x3

    const/4 v6, 0x2

    if-eq p1, v0, :cond_0

    if-eq p1, v6, :cond_0

    const/4 v0, 0x0

    if-eq p1, v5, :cond_0

    throw v2

    :cond_0
    const/4 v1, 0x0

    if-ne p1, v5, :cond_1

    const/4 v1, 0x1

    :cond_1
    invoke-static {p0, v0, v1, v6}, Lcom/anthropic/claude/bell/VoiceModeService;->B(Lcom/anthropic/claude/bell/VoiceModeService;ZZI)Landroid/app/Notification;

    move-result-object v3

    iget-boolean v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->KF:Z

    const/4 v7, 0x0

    if-eqz v0, :cond_8

    :try_start_0
    const-class v0, Landroid/app/NotificationManager;

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/NotificationManager;

    if-eqz v0, :cond_2

    const/16 v1, 0x1f4

    invoke-virtual {v0, v1, v3}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    goto :goto_1

    :cond_2
    :goto_0
    if-eq p1, v4, :cond_8

    invoke-virtual {p0}, Lcom/anthropic/claude/bell/VoiceModeService;->P()Ld89/js;

    move-result-object v7

    goto :goto_4

    :goto_1
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    if-eq p1, v4, :cond_5

    if-eq p1, v6, :cond_4

    if-ne p1, v5, :cond_3

    const-string v2, "BellModeService: heads-up re-alert raced FGS teardown; dropped."

    goto :goto_2

    :cond_3
    throw v2

    :cond_4
    const-string v2, "BellModeService: CallStyle re-post raced FGS teardown; dropped."

    goto :goto_2

    :cond_5
    const-string v2, "BellModeService: CallStyle upgrade rejected after startForeground; kept plain notification."

    :goto_2
    instance-of v3, v1, Ljava/lang/IllegalArgumentException;

    if-nez v3, :cond_6

    instance-of v3, v1, Ljava/lang/SecurityException;

    if-eqz v3, :cond_7

    :cond_6
    sget-object v3, Lg59/z;->CF:Lg59/z;

    goto :goto_3

    :cond_7
    sget-object v3, Lg59/z;->CG:Lg59/z;

    :goto_3
    new-instance v4, Lp51/k;

    const-string v5, "category"

    const-string v6, "bell"

    invoke-direct {v4, v5, v6}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {p1}, Ld79/c6;->B(I)Ljava/lang/String;

    move-result-object v5

    new-instance v6, Lp51/k;

    const-string v8, "phase"

    invoke-direct {v6, v8, v5}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v4, v6}, [Lp51/k;

    move-result-object v4

    invoke-static {v4}, Lp52/bk;->BC([Lp51/k;)Ljava/util/Map;

    move-result-object v4

    invoke-static {p1}, Ld79/c6;->B(I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v6

    const-string v8, "bell_notification_repost_refused"

    filled-new-array {v8, v5, v6}, [Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    const/16 v6, 0x10

    invoke-static/range {v0 .. v6}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    :cond_8
    :goto_4
    iput-object v7, p0, Lcom/anthropic/claude/bell/VoiceModeService;->KG:Ld89/js;

    return-void
.end method

.method public final S()V
    .locals 2

    invoke-virtual {p0}, Lcom/anthropic/claude/bell/VoiceModeService;->P()Ld89/js;

    move-result-object v0

    iget-object v1, p0, Lcom/anthropic/claude/bell/VoiceModeService;->KG:Ld89/js;

    invoke-virtual {v0, v1}, Lg51/c;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x2

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/bell/VoiceModeService;->R(I)V

    :cond_0
    return-void
.end method

.method public final T()V
    .locals 2

    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->K0:Lp96/f;

    invoke-static {v0}, Lp90/b9;->BC(Lp90/b8;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CM:Lg12/j;

    invoke-interface {v0}, Lg12/j;->getDefault()Lp90/b4;

    move-result-object v0

    invoke-static {}, Lp90/b9;->J()Lp90/d0;

    move-result-object v1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0, v1}, Lm90/jk;->C9(Lp58/k;Lp58/k;)Lp58/k;

    move-result-object v0

    invoke-static {v0}, Lp90/b9;->D(Lp58/k;)Lp96/f;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->K0:Lp96/f;

    :cond_0
    return-void
.end method

.method public final V(Landroid/media/session/MediaSession;)V
    .locals 5

    iget-object p0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CF:Ld92/br;

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Ld92/br;->CL()Z

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    :cond_0
    const/4 v1, 0x0

    :cond_1
    new-instance v0, Landroid/media/session/PlaybackState$Builder;

    invoke-direct {v0}, Landroid/media/session/PlaybackState$Builder;-><init>()V

    const/4 v2, 0x3

    if-eqz v1, :cond_2

    const/4 v2, 0x2

    :cond_2
    const/high16 v1, 0x3f800000    # 1.0f

    const-wide/16 v3, -0x1

    invoke-virtual {v0, v2, v3, v4, v1}, Landroid/media/session/PlaybackState$Builder;->setState(IJF)Landroid/media/session/PlaybackState$Builder;

    move-result-object v0

    const-wide/16 v1, 0x204

    invoke-virtual {v0, v1, v2}, Landroid/media/session/PlaybackState$Builder;->setActions(J)Landroid/media/session/PlaybackState$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroid/media/session/PlaybackState$Builder;->build()Landroid/media/session/PlaybackState;

    move-result-object v0

    if-eqz p1, :cond_3

    invoke-virtual {p1, v0}, Landroid/media/session/MediaSession;->setPlaybackState(Landroid/media/session/PlaybackState;)V

    :cond_3
    return-void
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
    invoke-super {p0, p1}, Landroid/app/Service;->attachBaseContext(Landroid/content/Context;)V

    return-void
.end method

.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->KB:Z

    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CK:Ld89/jz;

    return-object v0
.end method

.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 0

    invoke-super {p0, p1}, Landroid/app/Service;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/bell/VoiceModeService;->S()V

    return-void
.end method

.method public final onCreate()V
    .locals 7

    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CL:Ld89/ln;

    const/4 v1, 0x1

    invoke-static {v0, v1}, Ld89/ln;->L(Ld89/ln;Z)V

    iget-object v1, p0, Lcom/anthropic/claude/bell/VoiceModeService;->K2:Ld72/mw;

    iput-object v1, v0, Ld89/ln;->V:Ld72/mw;

    iget-object v1, p0, Lcom/anthropic/claude/bell/VoiceModeService;->K3:Ld72/mw;

    iput-object v1, v0, Ld89/ln;->W:Ld72/mw;

    sget-object v0, Lg39/k;->CK:Lg39/k;

    invoke-static {p0, v0}, Lg39/q;->K(Landroid/content/Context;Lg39/k;)Ljava/lang/String;

    iget-wide v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->KD:J

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CN:Lg62/c;

    invoke-interface {v0}, Lg62/c;->D()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->KD:J

    :cond_0
    const/4 v0, 0x2

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/bell/VoiceModeService;->Q(I)Ljava/lang/RuntimeException;

    move-result-object v1

    if-eqz v1, :cond_1

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    new-instance v3, Lp51/k;

    const-string v2, "category"

    const-string v4, "bell"

    invoke-direct {v3, v2, v4}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v2, Lp51/k;

    const-string v4, "phase"

    const-string v5, "onCreate"

    invoke-direct {v2, v4, v5}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v3, v2}, [Lp51/k;

    move-result-object v2

    invoke-static {v2}, Lp52/bk;->BC([Lp51/k;)Ljava/util/Map;

    move-result-object v4

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v2

    const-string v3, "bell_service_not_promoted"

    const-string v5, "on_create"

    filled-new-array {v3, v5, v2}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    const-string v2, "BellModeService.onCreate: startForeground(mediaPlayback) failed."

    sget-object v3, Lg59/z;->CG:Lg59/z;

    const/16 v6, 0x10

    invoke-static/range {v0 .. v6}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    :cond_1
    return-void
.end method

.method public final onDestroy()V
    .locals 4

    const/4 v2, 0x0

    iput-boolean v2, p0, Lcom/anthropic/claude/bell/VoiceModeService;->KF:Z

    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CH:Lp90/cx;

    if-eqz v0, :cond_0

    invoke-virtual {v0, v2}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    iget-object v3, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CL:Ld89/ln;

    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->K2:Ld72/mw;

    iget-object v1, v3, Ld89/ln;->V:Ld72/mw;

    if-ne v1, v0, :cond_1

    iput-object v2, v3, Ld89/ln;->V:Ld72/mw;

    :cond_1
    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->K3:Ld72/mw;

    iget-object v1, v3, Ld89/ln;->W:Ld72/mw;

    if-ne v1, v0, :cond_2

    iput-object v2, v3, Ld89/ln;->W:Ld72/mw;

    :cond_2
    iget-object v0, v3, Ld89/ln;->T:Ld89/mk;

    if-nez v0, :cond_3

    sget-object v0, Ld89/mk;->CP:Ld89/mk;

    :cond_3
    invoke-virtual {p0, v0}, Lcom/anthropic/claude/bell/VoiceModeService;->K(Ld89/mk;)V

    new-instance v0, Lp4/bp;

    invoke-direct {v0, p0}, Lp4/bp;-><init>(Landroid/content/Context;)V

    iget-object v0, v0, Lp4/bp;->B:Landroid/app/NotificationManager;

    const/16 v1, 0x1f4

    invoke-virtual {v0, v2, v1}, Landroid/app/NotificationManager;->cancel(Ljava/lang/String;I)V

    return-void
.end method

.method public final onRebind(Landroid/content/Intent;)V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->KB:Z

    return-void
.end method

.method public final onStartCommand(Landroid/content/Intent;II)I
    .locals 9

    iput p3, p0, Lcom/anthropic/claude/bell/VoiceModeService;->K9:I

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    :cond_0
    const-string v4, "com.anthropic.claude.bell.MUTE"

    invoke-static {v0, v4}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v6, 0x1

    const/4 v7, 0x2

    const/4 v8, 0x0

    if-nez v0, :cond_13

    const/4 v0, 0x0

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    :cond_1
    const-string v1, "com.anthropic.claude.bell.UNMUTE"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_13

    const/4 v0, 0x0

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    :cond_2
    const-string v1, "com.anthropic.claude.bell.STOP"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    sget-object v0, Ld89/mk;->CJ:Ld89/mk;

    invoke-virtual {p0, v0, v6}, Lcom/anthropic/claude/bell/VoiceModeService;->G(Ld89/mk;Z)V

    return v7

    :cond_3
    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->KH:Ljava/lang/Long;

    if-eqz v0, :cond_6

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    const-wide v2, 0x7fffffffffffffffL

    if-eqz p1, :cond_4

    const-string v2, "com.anthropic.claude.bell.ASKED_AT_MS"

    const-wide v3, 0x7fffffffffffffffL

    invoke-static {p1, v2, v3, v4}, Lg28/c;->J(Landroid/content/Intent;Ljava/lang/String;J)J

    move-result-wide v2

    :cond_4
    cmp-long v0, v2, v0

    if-gtz v0, :cond_6

    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CF:Ld92/br;

    if-nez v0, :cond_1b

    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CH:Lp90/cx;

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Lp90/cm;->F()Z

    move-result v0

    if-eq v0, v6, :cond_1b

    :cond_5
    invoke-virtual {p0, p3}, Landroid/app/Service;->stopSelf(I)V

    return v7

    :cond_6
    iget-wide v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->KD:J

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-nez v0, :cond_7

    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CN:Lg62/c;

    invoke-interface {v0}, Lg62/c;->D()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->KD:J

    :cond_7
    const/16 v0, 0x82

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/bell/VoiceModeService;->Q(I)Ljava/lang/RuntimeException;

    move-result-object v1

    const/16 v2, 0x1f

    if-eqz v1, :cond_a

    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    const-string v5, "bell"

    const-string v6, "category"

    sget-object v3, Lg59/z;->CG:Lg59/z;

    if-lt v4, v2, :cond_8

    invoke-static {v1}, Lb16/b;->X(Ljava/lang/RuntimeException;)Z

    move-result v0

    if-eqz v0, :cond_8

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    invoke-static {v6, v5}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "bell_service_not_promoted"

    const-string v5, "in_background"

    filled-new-array {v2, v5}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    const-string v2, "BellModeService: startForeground() not allowed, app is in background. Stopping service."

    const/16 v6, 0x10

    invoke-static/range {v0 .. v6}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    invoke-virtual {p0}, Lcom/anthropic/claude/bell/VoiceModeService;->C()V

    return v7

    :cond_8
    if-lt v4, v2, :cond_9

    instance-of v0, v1, Ljava/lang/SecurityException;

    if-eqz v0, :cond_9

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    invoke-static {v6, v5}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "BellModeService: startForeground() failed microphone FGS permission check. Stopping service."

    const/4 v5, 0x0

    const/16 v6, 0x30

    invoke-static/range {v0 .. v6}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    invoke-virtual {p0}, Lcom/anthropic/claude/bell/VoiceModeService;->C()V

    return v7

    :cond_9
    throw v1

    :cond_a
    iput-object v8, p0, Lcom/anthropic/claude/bell/VoiceModeService;->KH:Ljava/lang/Long;

    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1c

    if-lt v3, v0, :cond_b

    const-class v0, Landroid/app/ActivityManager;

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/ActivityManager;

    if-eqz v0, :cond_b

    invoke-static {v0}, Lc32/b;->B3(Landroid/app/ActivityManager;)Z

    move-result v0

    const/4 v4, 0x1

    if-eq v0, v6, :cond_c

    :cond_b
    const/4 v4, 0x0

    :cond_c
    if-lt v3, v2, :cond_e

    const/16 v0, 0x21

    if-lt v3, v0, :cond_d

    if-nez v4, :cond_e

    :cond_d
    sget-object v0, Lg39/k;->CK:Lg39/k;

    invoke-static {p0, v0}, Lg39/q;->C(Landroid/content/Context;Lg39/k;)Z

    move-result v0

    const/4 v3, 0x1

    if-nez v0, :cond_f

    :cond_e
    const/4 v3, 0x0

    :cond_f
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    new-instance v5, Lg59/b2;

    const-string v1, "call_style"

    invoke-direct {v5, v1, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    new-instance v1, Lg59/b2;

    const-string v2, "background_restricted"

    invoke-direct {v1, v2, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v5, v1}, [Lg59/b2;

    move-result-object v0

    const-string v1, "Log"

    const-string v2, "Bell Mode: promoted to foreground"

    invoke-static {v2, v0, v1}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    if-eqz v3, :cond_10

    invoke-virtual {p0, v6}, Lcom/anthropic/claude/bell/VoiceModeService;->R(I)V

    :cond_10
    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CJ:Landroid/media/session/MediaSession;

    if-eqz v0, :cond_11

    invoke-virtual {v0, v8}, Landroid/media/session/MediaSession;->setActive(Z)V

    :cond_11
    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CJ:Landroid/media/session/MediaSession;

    if-eqz v0, :cond_12

    invoke-virtual {v0}, Landroid/media/session/MediaSession;->release()V

    :cond_12
    iput-object v8, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CJ:Landroid/media/session/MediaSession;

    new-instance v3, Landroid/media/session/MediaSession;

    const-string v0, "BellModeVoice"

    invoke-direct {v3, p0, v0}, Landroid/media/session/MediaSession;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    new-instance v0, Lb59/b9;

    invoke-direct {v0, p0, v6}, Lb59/b9;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v3, v0}, Landroid/media/session/MediaSession;->setCallback(Landroid/media/session/MediaSession$Callback;)V

    invoke-virtual {v3, v6}, Landroid/media/session/MediaSession;->setActive(Z)V

    invoke-virtual {p0, v3}, Lcom/anthropic/claude/bell/VoiceModeService;->V(Landroid/media/session/MediaSession;)V

    iput-object v3, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CJ:Landroid/media/session/MediaSession;

    return v7

    :cond_13
    iget-object v3, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CF:Ld92/br;

    if-nez v3, :cond_14

    iget-boolean v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->KB:Z

    if-eqz v0, :cond_14

    iput-boolean v6, p0, Lcom/anthropic/claude/bell/VoiceModeService;->KC:Z

    return v7

    :cond_14
    if-nez v3, :cond_16

    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CH:Lp90/cx;

    if-eqz v0, :cond_15

    invoke-virtual {v0}, Lp90/cm;->F()Z

    move-result v0

    if-eq v0, v6, :cond_1b

    :cond_15
    invoke-virtual {p0}, Lcom/anthropic/claude/bell/VoiceModeService;->C()V

    return v7

    :cond_16
    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->KJ:Lp90/cx;

    if-eqz v0, :cond_17

    invoke-virtual {v0, v8}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_17
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v4}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_18

    invoke-virtual {v3}, Ld92/br;->BM()Z

    move-result v0

    goto :goto_0

    :cond_18
    invoke-static {v3}, Lcom/anthropic/claude/bell/VoiceModeService;->L(Ld89/lg;)Z

    move-result v1

    const/4 v0, 0x1

    if-eqz v1, :cond_19

    const/4 v0, 0x0

    :cond_19
    :goto_0
    if-nez v0, :cond_1b

    if-eqz v4, :cond_1a

    invoke-virtual {v3}, Ld92/br;->CL()Z

    move-result v0

    if-eqz v0, :cond_1a

    invoke-virtual {v3, v6}, Ld92/br;->D9(Z)V

    return v7

    :cond_1a
    if-nez v4, :cond_1c

    invoke-virtual {v3}, Ld92/br;->CL()Z

    move-result v0

    if-nez v0, :cond_1c

    :cond_1b
    return v7

    :cond_1c
    if-nez v4, :cond_1d

    invoke-static {p0}, Lg14/g;->C(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_1d

    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->K0:Lp96/f;

    iget-object v1, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CM:Lg12/j;

    invoke-interface {v1}, Lg12/j;->B()Lp90/b4;

    move-result-object v1

    new-instance v2, Ld77/fr;

    const/16 v4, 0xa

    invoke-direct {v2, p0, v3, v4}, Ld77/fr;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v0, v1, v8, v2, v7}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->KJ:Lp90/cx;

    return v7

    :cond_1d
    invoke-virtual {v3}, Ld92/br;->DM()V

    return v7
.end method

.method public final onTaskRemoved(Landroid/content/Intent;)V
    .locals 8

    invoke-super {p0, p1}, Landroid/app/Service;->onTaskRemoved(Landroid/content/Intent;)V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-ge v0, v1, :cond_0

    iget v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->K9:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->K9:I

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CL:Ld89/ln;

    iget-object v3, v0, Ld89/ln;->N:Ld89/lf;

    const/4 v4, 0x0

    if-eqz v3, :cond_1

    iget-object v0, v3, Ld89/lf;->C:Ld89/fk;

    iget-object v4, v0, Ld89/fk;->K:Ljava/lang/Object;

    check-cast v4, Lg74/b1;

    :cond_1
    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->K8:Lp90/cx;

    const/4 v6, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {v0, v6}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_2
    iget-object v5, p0, Lcom/anthropic/claude/bell/VoiceModeService;->JX:Lg74/n;

    const/4 v1, 0x1

    if-nez v3, :cond_3

    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CH:Lp90/cx;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Lp90/cm;->F()Z

    move-result v0

    if-eq v0, v1, :cond_6

    :cond_3
    if-eqz v4, :cond_4

    iget v0, v4, Lg74/b1;->B:I

    invoke-virtual {v5, v0}, Lg74/n;->S(I)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-virtual {p0}, Lcom/anthropic/claude/bell/VoiceModeService;->T()V

    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->K0:Lp96/f;

    iget-object v1, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CM:Lg12/j;

    invoke-interface {v1}, Lg12/j;->B()Lp90/b4;

    move-result-object v1

    new-instance v2, Ld89/r;

    const/4 v7, 0x4

    invoke-direct {v2, p0, v4, v3, v7}, Ld89/r;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v3, 0x2

    invoke-static {v0, v1, v6, v2, v3}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->K8:Lp90/cx;

    goto :goto_0

    :cond_4
    if-nez v4, :cond_5

    if-eqz v3, :cond_5

    iget-object v0, v3, Ld89/lf;->C:Ld89/fk;

    iget-boolean v0, v0, Ld89/fk;->B:Z

    if-eq v0, v1, :cond_6

    :cond_5
    sget-object v0, Ld89/mk;->CK:Ld89/mk;

    invoke-virtual {p0, v0, v1}, Lcom/anthropic/claude/bell/VoiceModeService;->G(Ld89/mk;Z)V

    :cond_6
    :goto_0
    invoke-virtual {v5}, Lg74/n;->V()V

    return-void
.end method

.method public final onUnbind(Landroid/content/Intent;)Z
    .locals 2

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->KB:Z

    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CF:Ld92/br;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CL:Ld89/ln;

    iget-object v0, v0, Ld89/ln;->T:Ld89/mk;

    if-eqz v0, :cond_1

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/bell/VoiceModeService;->F(Ld89/mk;)V

    return v1

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->CH:Lp90/cx;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lp90/cm;->F()Z

    move-result v0

    if-ne v0, v1, :cond_2

    :cond_1
    return v1

    :cond_2
    iget v0, p0, Lcom/anthropic/claude/bell/VoiceModeService;->K9:I

    invoke-virtual {p0, v0}, Landroid/app/Service;->stopSelf(I)V

    return v1
.end method

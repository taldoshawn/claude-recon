.class public final Lcom/anthropic/claude/bell/tts/TTSPlaybackService;
.super Landroid/app/Service;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# static fields
.field public static final CM:Ld94/c5;

.field public static final CN:Lp93/d1;

.field public static final CP:Ljava/util/LinkedHashMap;

.field public static final JX:Lp93/d1;


# instance fields
.field public CF:Landroid/media/session/MediaSession;

.field public CG:Z

.field public CH:Ld94/b6;

.field public CJ:Z

.field public CK:Ljava/lang/RuntimeException;

.field public CL:Lp96/f;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ld94/c5;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->CM:Ld94/c5;

    const/4 v0, 0x0

    invoke-static {v0}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    move-result-object v0

    sput-object v0, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->CN:Lp93/d1;

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    sput-object v0, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->CP:Ljava/util/LinkedHashMap;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lp93/v;->D(Ljava/lang/Object;)Lp93/d1;

    move-result-object v0

    sput-object v0, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->JX:Lp93/d1;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    return-void
.end method


# virtual methods
.method public final B()Landroid/graphics/Bitmap;
    .locals 8

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-static {}, Lj93/bd;->K()Lj93/x;

    move-result-object v1

    sget-object v2, Lj93/t;->CH:Lj93/t;

    invoke-static {v1, v2}, Lj78/cf;->CN(Lj93/x;Lj93/t;)Lj93/v;

    move-result-object v1

    if-eqz v1, :cond_2

    const/16 v2, 0x21

    if-lt v0, v2, :cond_0

    new-instance v3, Ld94/b3;

    iget-wide v4, v1, Lj93/v;->B:J

    iget-wide v0, v1, Lj93/v;->C:J

    const v2, 0x3e99999a    # 0.3f

    invoke-static {v0, v1, v2}, Lk3/b1;->D(JF)J

    move-result-wide v0

    invoke-direct {v3, v4, v5, v0, v1}, Ld94/b3;-><init>(JJ)V

    goto :goto_0

    :cond_0
    new-instance v3, Ld94/b3;

    sget-object v0, Lj93/d;->B:Lj93/d;

    invoke-static {}, Lj93/bd;->L()Lj93/x;

    move-result-object v0

    iget-object v0, v0, Lj93/x;->B:Lj93/s;

    invoke-interface {v0}, Lj93/s;->C8()J

    move-result-wide v0

    const-wide v4, -0x2688a900000000L

    invoke-direct {v3, v4, v5, v0, v1}, Ld94/b3;-><init>(JJ)V

    :goto_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    const/high16 v1, 0x43800000    # 256.0f

    mul-float/2addr v0, v1

    float-to-int v5, v0

    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v5, v5, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v7, Landroid/graphics/Canvas;

    invoke-direct {v7, v6}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    iget-wide v0, v3, Ld94/b3;->B:J

    invoke-static {v0, v1}, Lk3/k;->B7(J)I

    move-result v0

    invoke-virtual {v7, v0}, Landroid/graphics/Canvas;->drawColor(I)V

    const v0, 0x7f080259

    invoke-virtual {p0, v0}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p0

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->mutate()Landroid/graphics/drawable/Drawable;

    move-result-object v4

    if-eqz v4, :cond_1

    iget-wide v0, v3, Ld94/b3;->C:J

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v0, v1, v2}, Lk3/b1;->D(JF)J

    move-result-wide v0

    invoke-static {v0, v1}, Lk3/k;->B7(J)I

    move-result v0

    invoke-virtual {v4, v0}, Landroid/graphics/drawable/Drawable;->setTint(I)V

    iget-wide v0, v3, Ld94/b3;->C:J

    invoke-static {v0, v1}, Lk3/b1;->F(J)F

    move-result v0

    const/high16 v1, 0x437f0000    # 255.0f

    mul-float/2addr v0, v1

    invoke-static {v0}, Lp72/c;->D(F)I

    move-result v0

    invoke-virtual {v4, v0}, Landroid/graphics/drawable/Drawable;->setAlpha(I)V

    mul-int/lit8 v0, v5, 0x3

    div-int/lit8 v0, v0, 0x8

    mul-int/lit8 v1, v5, 0x5

    div-int/lit8 v1, v1, 0x8

    invoke-virtual {v4, v0, v0, v1, v1}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    invoke-virtual {v4, v7}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    :cond_1
    return-object v6

    :cond_2
    const-string v0, "Required value was null."

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    const/4 v0, 0x0

    return-object v0
.end method

.method public final C(I)Landroid/media/MediaMetadata;
    .locals 4

    new-instance v3, Landroid/media/MediaMetadata$Builder;

    invoke-direct {v3}, Landroid/media/MediaMetadata$Builder;-><init>()V

    invoke-static {p1}, Ld2/fn;->X(I)I

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    const/4 v1, 0x1

    if-eq v0, v1, :cond_0

    const v0, 0x7f142707

    invoke-static {p0, v0}, Lg35/f;->F(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :cond_0
    const v0, 0x7f142708

    invoke-static {p0, v0}, Lg35/f;->F(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v1

    :cond_1
    :goto_0
    if-nez v1, :cond_2

    const v0, 0x7f142706

    invoke-static {p0, v0}, Lg35/f;->F(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v1

    :cond_2
    const-string v0, "android.media.metadata.TITLE"

    invoke-virtual {v3, v0, v1}, Landroid/media/MediaMetadata$Builder;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/media/MediaMetadata$Builder;

    move-result-object v0

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v1

    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/content/pm/PackageItemInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "android.media.metadata.ARTIST"

    invoke-virtual {v0, v2, v1}, Landroid/media/MediaMetadata$Builder;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/media/MediaMetadata$Builder;

    move-result-object v3

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_3

    const-string v0, "android.media.metadata.ART"

    invoke-virtual {p0}, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->B()Landroid/graphics/Bitmap;

    move-result-object p0

    invoke-virtual {v3, v0, p0}, Landroid/media/MediaMetadata$Builder;->putBitmap(Ljava/lang/String;Landroid/graphics/Bitmap;)Landroid/media/MediaMetadata$Builder;

    :cond_3
    invoke-virtual {v3}, Landroid/media/MediaMetadata$Builder;->build()Landroid/media/MediaMetadata;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object v0
.end method

.method public final D(Ld94/b6;)Landroid/app/Notification;
    .locals 6

    iget v0, p1, Ld94/b6;->JX:I

    const/4 v1, 0x2

    if-ne v0, v1, :cond_0

    const v0, 0x7f14270a

    invoke-static {p0, v0}, Lg35/f;->F(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v0

    const-string v1, "com.anthropic.claude.tts.PLAY"

    invoke-virtual {p0, v1}, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->S(Ljava/lang/String;)Landroid/app/PendingIntent;

    move-result-object v1

    new-instance v2, Landroid/app/Notification$Action$Builder;

    const v3, 0x7f0800ae

    invoke-static {p0, v3}, Landroid/graphics/drawable/Icon;->createWithResource(Landroid/content/Context;I)Landroid/graphics/drawable/Icon;

    move-result-object v3

    invoke-direct {v2, v3, v0, v1}, Landroid/app/Notification$Action$Builder;-><init>(Landroid/graphics/drawable/Icon;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)V

    invoke-virtual {v2}, Landroid/app/Notification$Action$Builder;->build()Landroid/app/Notification$Action;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_0

    :cond_0
    const v0, 0x7f142709

    invoke-static {p0, v0}, Lg35/f;->F(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v0

    const-string v1, "com.anthropic.claude.tts.PAUSE"

    invoke-virtual {p0, v1}, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->S(Ljava/lang/String;)Landroid/app/PendingIntent;

    move-result-object v1

    new-instance v2, Landroid/app/Notification$Action$Builder;

    const v3, 0x7f0800ad

    invoke-static {p0, v3}, Landroid/graphics/drawable/Icon;->createWithResource(Landroid/content/Context;I)Landroid/graphics/drawable/Icon;

    move-result-object v3

    invoke-direct {v2, v3, v0, v1}, Landroid/app/Notification$Action$Builder;-><init>(Landroid/graphics/drawable/Icon;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)V

    invoke-virtual {v2}, Landroid/app/Notification$Action$Builder;->build()Landroid/app/Notification$Action;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :goto_0
    new-instance v4, Landroid/app/Notification$Builder;

    sget-object v0, Lg39/k;->CK:Lg39/k;

    const-string v0, "tts_playback_notification_channel"

    invoke-direct {v4, p0, v0}, Landroid/app/Notification$Builder;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    iget p1, p1, Ld94/b6;->JZ:I

    invoke-static {p1}, Ld2/fn;->X(I)I

    move-result v0

    const/4 v1, 0x0

    const/4 v5, 0x1

    if-eqz v0, :cond_2

    if-eq v0, v5, :cond_1

    const v0, 0x7f142707

    invoke-static {p0, v0}, Lg35/f;->F(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v1

    goto :goto_1

    :cond_1
    const v0, 0x7f142708

    invoke-static {p0, v0}, Lg35/f;->F(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v1

    :cond_2
    :goto_1
    if-nez v1, :cond_3

    const v0, 0x7f14270b

    invoke-static {p0, v0}, Lg35/f;->F(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v1

    :cond_3
    invoke-virtual {v4, v1}, Landroid/app/Notification$Builder;->setContentTitle(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object v0

    const v1, 0x7f080259

    invoke-virtual {v0, v1}, Landroid/app/Notification$Builder;->setSmallIcon(I)Landroid/app/Notification$Builder;

    move-result-object v0

    invoke-virtual {p0}, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->B()Landroid/graphics/Bitmap;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/app/Notification$Builder;->setLargeIcon(Landroid/graphics/Bitmap;)Landroid/app/Notification$Builder;

    move-result-object v0

    sget-object v1, Lj93/d;->B:Lj93/d;

    const-wide v1, -0x2688a900000000L

    invoke-static {v1, v2}, Lk3/k;->B7(J)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/app/Notification$Builder;->setColor(I)Landroid/app/Notification$Builder;

    move-result-object v0

    invoke-virtual {v0, v5}, Landroid/app/Notification$Builder;->setOngoing(Z)Landroid/app/Notification$Builder;

    move-result-object v0

    invoke-virtual {p0}, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->N()Landroid/app/PendingIntent;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/app/Notification$Builder;->setContentIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    move-result-object v0

    invoke-virtual {v0, v5}, Landroid/app/Notification$Builder;->setVisibility(I)Landroid/app/Notification$Builder;

    move-result-object v0

    invoke-virtual {v0, v5}, Landroid/app/Notification$Builder;->setOnlyAlertOnce(Z)Landroid/app/Notification$Builder;

    move-result-object v0

    invoke-virtual {v0, v3}, Landroid/app/Notification$Builder;->addAction(Landroid/app/Notification$Action;)Landroid/app/Notification$Builder;

    move-result-object v3

    const v0, 0x7f140315

    invoke-static {p0, v0}, Lg35/f;->F(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v0

    const-string v1, "com.anthropic.claude.tts.STOP"

    invoke-virtual {p0, v1}, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->S(Ljava/lang/String;)Landroid/app/PendingIntent;

    move-result-object v1

    new-instance v2, Landroid/app/Notification$Action$Builder;

    const v4, 0x7f0800b4

    invoke-static {p0, v4}, Landroid/graphics/drawable/Icon;->createWithResource(Landroid/content/Context;I)Landroid/graphics/drawable/Icon;

    move-result-object v4

    invoke-direct {v2, v4, v0, v1}, Landroid/app/Notification$Action$Builder;-><init>(Landroid/graphics/drawable/Icon;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)V

    invoke-virtual {v2}, Landroid/app/Notification$Action$Builder;->build()Landroid/app/Notification$Action;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v3, v0}, Landroid/app/Notification$Builder;->addAction(Landroid/app/Notification$Action;)Landroid/app/Notification$Builder;

    move-result-object v3

    new-instance v0, Landroid/app/Notification$MediaStyle;

    invoke-direct {v0}, Landroid/app/Notification$MediaStyle;-><init>()V

    invoke-virtual {p0}, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->G()Landroid/media/session/MediaSession;

    move-result-object p0

    invoke-virtual {p0}, Landroid/media/session/MediaSession;->getSessionToken()Landroid/media/session/MediaSession$Token;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/app/Notification$MediaStyle;->setMediaSession(Landroid/media/session/MediaSession$Token;)Landroid/app/Notification$MediaStyle;

    move-result-object v0

    const/4 v1, 0x0

    filled-new-array {v1, v5}, [I

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/app/Notification$MediaStyle;->setShowActionsInCompactView([I)Landroid/app/Notification$MediaStyle;

    move-result-object v0

    invoke-virtual {v3, v0}, Landroid/app/Notification$Builder;->setStyle(Landroid/app/Notification$Style;)Landroid/app/Notification$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Notification$Builder;->build()Landroid/app/Notification;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object v0
.end method

.method public final F(Ld94/b6;I)Landroid/media/session/PlaybackState;
    .locals 6

    new-instance v3, Landroid/media/session/PlaybackState$Builder;

    invoke-direct {v3}, Landroid/media/session/PlaybackState$Builder;-><init>()V

    iget p1, p1, Ld94/b6;->JX:I

    invoke-static {p1}, Ld2/fn;->X(I)I

    move-result v0

    const/4 v1, 0x3

    if-eqz v0, :cond_0

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eq v0, v2, :cond_0

    const/4 v1, 0x6

    :cond_0
    const/high16 v0, 0x3f800000    # 1.0f

    const-wide/16 v4, -0x1

    invoke-virtual {v3, v1, v4, v5, v0}, Landroid/media/session/PlaybackState$Builder;->setState(IJF)Landroid/media/session/PlaybackState$Builder;

    move-result-object v0

    const-wide/16 v1, 0x207

    invoke-virtual {v0, v1, v2}, Landroid/media/session/PlaybackState$Builder;->setActions(J)Landroid/media/session/PlaybackState$Builder;

    move-result-object v4

    new-instance v3, Landroid/media/session/PlaybackState$CustomAction$Builder;

    const v0, 0x7f140315

    invoke-static {p0, v0}, Lg35/f;->F(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object p0

    const-string v0, "stop"

    const v1, 0x7f0800b4

    invoke-direct {v3, v0, p0, v1}, Landroid/media/session/PlaybackState$CustomAction$Builder;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    const-string v1, "refused_plays"

    invoke-virtual {v0, v1, p2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    invoke-virtual {v3, v0}, Landroid/media/session/PlaybackState$CustomAction$Builder;->setExtras(Landroid/os/Bundle;)Landroid/media/session/PlaybackState$CustomAction$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroid/media/session/PlaybackState$CustomAction$Builder;->build()Landroid/media/session/PlaybackState$CustomAction;

    move-result-object v0

    invoke-virtual {v4, v0}, Landroid/media/session/PlaybackState$Builder;->addCustomAction(Landroid/media/session/PlaybackState$CustomAction;)Landroid/media/session/PlaybackState$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroid/media/session/PlaybackState$Builder;->build()Landroid/media/session/PlaybackState;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object v0
.end method

.method public final G()Landroid/media/session/MediaSession;
    .locals 7

    iget-object v0, p0, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->CF:Landroid/media/session/MediaSession;

    if-eqz v0, :cond_1

    iget-boolean v1, p0, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->CG:Z

    if-nez v1, :cond_0

    const/4 v0, 0x0

    :cond_0
    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    invoke-virtual {p0}, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->R()V

    new-instance v4, Landroid/media/session/MediaSession;

    const-string v0, "TTSPlayback"

    invoke-direct {v4, p0, v0}, Landroid/media/session/MediaSession;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    new-instance v0, Lb59/b9;

    new-instance v1, Ld89/h6;

    const/16 v2, 0xc

    invoke-direct {v1, v2}, Ld89/h6;-><init>(B)V

    invoke-direct {v0, v1}, Lb59/b9;-><init>(Ld89/h6;)V

    invoke-virtual {v4, v0}, Landroid/media/session/MediaSession;->setCallback(Landroid/media/session/MediaSession$Callback;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->N()Landroid/app/PendingIntent;

    move-result-object v0

    invoke-virtual {v4, v0}, Landroid/media/session/MediaSession;->setSessionActivity(Landroid/app/PendingIntent;)V

    const/4 v2, 0x1

    invoke-virtual {p0, v2}, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->C(I)Landroid/media/MediaMetadata;

    move-result-object v0

    invoke-virtual {v4, v0}, Landroid/media/session/MediaSession;->setMetadata(Landroid/media/MediaMetadata;)V

    invoke-static {}, Ld94/c5;->B()Ld94/d;

    move-result-object v5

    instance-of v0, v5, Ld94/c;

    if-eqz v0, :cond_2

    check-cast v5, Ld94/c;

    goto :goto_0

    :cond_2
    const/4 v5, 0x0

    :goto_0
    if-eqz v5, :cond_8

    iget-object v0, v5, Ld94/c;->B:Lp93/cz;

    invoke-interface {v0}, Lp93/cz;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iget-object v1, v5, Ld94/c;->C:Lp93/cz;

    invoke-interface {v1}, Lp93/cz;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ll09/h2;

    const/4 v6, 0x2

    if-eqz v0, :cond_3

    new-instance v3, Ld94/b6;

    invoke-direct {v3, v6, v2}, Ld94/b6;-><init>(II)V

    goto :goto_1

    :cond_3
    if-eqz v1, :cond_4

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v1, 0x3

    if-eq v0, v2, :cond_7

    if-eq v0, v6, :cond_6

    if-eq v0, v1, :cond_5

    :cond_4
    new-instance v3, Ld94/b6;

    invoke-direct {v3, v2, v2}, Ld94/b6;-><init>(II)V

    goto :goto_1

    :cond_5
    new-instance v3, Ld94/b6;

    invoke-direct {v3, v6, v1}, Ld94/b6;-><init>(II)V

    goto :goto_1

    :cond_6
    new-instance v3, Ld94/b6;

    invoke-direct {v3, v1, v1}, Ld94/b6;-><init>(II)V

    goto :goto_1

    :cond_7
    new-instance v3, Ld94/b6;

    invoke-direct {v3, v1, v6}, Ld94/b6;-><init>(II)V

    :goto_1
    iget-object v0, v5, Ld94/c;->D:Lp93/cz;

    invoke-interface {v0}, Lp93/cz;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    invoke-virtual {p0, v3, v0}, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->F(Ld94/b6;I)Landroid/media/session/PlaybackState;

    move-result-object v0

    invoke-virtual {v4, v0}, Landroid/media/session/MediaSession;->setPlaybackState(Landroid/media/session/PlaybackState;)V

    :cond_8
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->CH:Ld94/b6;

    iput-object v4, p0, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->CF:Landroid/media/session/MediaSession;

    iput-boolean v2, p0, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->CG:Z

    return-object v4
.end method

.method public final H()Landroid/app/Notification;
    .locals 5

    new-instance v3, Lp4/q;

    sget-object v0, Lg39/k;->CK:Lg39/k;

    const-string v0, "tts_playback_notification_channel"

    invoke-direct {v3, p0, v0}, Lp4/q;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    const v0, 0x7f14270b

    invoke-static {p0, v0}, Lg35/f;->F(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp4/q;->H(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    iput-object v0, v3, Lp4/q;->G:Ljava/lang/CharSequence;

    iget-object v0, v3, Lp4/q;->BF:Landroid/app/Notification;

    const v1, 0x7f080259

    iput v1, v0, Landroid/app/Notification;->icon:I

    sget-object v0, Lj93/d;->B:Lj93/d;

    const-wide v0, -0x2688a900000000L

    invoke-static {v0, v1}, Lk3/k;->B7(J)I

    move-result v0

    iput v0, v3, Lp4/q;->B4:I

    const/4 v0, 0x2

    const/4 v2, 0x1

    invoke-virtual {v3, v0, v2}, Lp4/q;->S(IZ)V

    const/16 v0, 0x10

    const/4 v4, 0x0

    invoke-virtual {v3, v0, v4}, Lp4/q;->S(IZ)V

    invoke-virtual {p0}, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->N()Landroid/app/PendingIntent;

    move-result-object v0

    iput-object v0, v3, Lp4/q;->J:Landroid/app/PendingIntent;

    const v0, 0x7f140315

    invoke-static {p0, v0}, Lg35/f;->F(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v0

    const-string v1, "com.anthropic.claude.tts.STOP"

    invoke-virtual {p0, v1}, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->S(Ljava/lang/String;)Landroid/app/PendingIntent;

    move-result-object p0

    invoke-virtual {v3, v4, v0, p0}, Lp4/q;->B(ILjava/lang/CharSequence;Landroid/app/PendingIntent;)V

    const/4 v0, -0x1

    iput v0, v3, Lp4/q;->M:I

    iput-boolean v2, v3, Lp4/q;->BG:Z

    invoke-virtual {v3}, Lp4/q;->F()Landroid/app/Notification;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object v0
.end method

.method public final K()V
    .locals 5

    iget-object v0, p0, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->CL:Lp96/f;

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-static {}, Lp90/b9;->J()Lp90/d0;

    move-result-object v0

    const-class v1, Lg12/j;

    const/4 v2, 0x0

    invoke-static {v1, v2}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lg12/j;

    invoke-interface {v1}, Lg12/j;->D()Lp90/b4;

    move-result-object v1

    invoke-static {v0, v1}, Lm90/jk;->C9(Lp58/k;Lp58/k;)Lp58/k;

    move-result-object v0

    invoke-static {v0}, Lp90/b9;->D(Lp58/k;)Lp96/f;

    move-result-object v3

    iput-object v3, p0, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->CL:Lp96/f;

    const-class v0, Ld89/ln;

    invoke-static {v0, v2}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld89/ln;

    new-instance v1, Ld77/fr;

    const/16 v4, 0x14

    invoke-direct {v1, v0, p0, v4}, Ld77/fr;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v0, 0x3

    invoke-static {v3, v2, v2, v1, v0}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    return-void
.end method

.method public final L()Landroid/app/Notification;
    .locals 5

    invoke-static {}, Ld94/c5;->B()Ld94/d;

    move-result-object v3

    if-eqz v3, :cond_5

    instance-of v0, v3, Ld94/c;

    if-eqz v0, :cond_5

    check-cast v3, Ld94/c;

    iget-object v0, v3, Ld94/c;->B:Lp93/cz;

    invoke-interface {v0}, Lp93/cz;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iget-object v1, v3, Ld94/c;->C:Lp93/cz;

    invoke-interface {v1}, Lp93/cz;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ll09/h2;

    const/4 v2, 0x2

    const/4 v4, 0x1

    if-eqz v0, :cond_0

    new-instance v3, Ld94/b6;

    invoke-direct {v3, v2, v4}, Ld94/b6;-><init>(II)V

    goto :goto_0

    :cond_0
    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v1, 0x3

    if-eq v0, v4, :cond_4

    if-eq v0, v2, :cond_3

    if-eq v0, v1, :cond_2

    :cond_1
    new-instance v3, Ld94/b6;

    invoke-direct {v3, v4, v4}, Ld94/b6;-><init>(II)V

    goto :goto_0

    :cond_2
    new-instance v3, Ld94/b6;

    invoke-direct {v3, v2, v1}, Ld94/b6;-><init>(II)V

    goto :goto_0

    :cond_3
    new-instance v3, Ld94/b6;

    invoke-direct {v3, v1, v1}, Ld94/b6;-><init>(II)V

    goto :goto_0

    :cond_4
    new-instance v3, Ld94/b6;

    invoke-direct {v3, v1, v2}, Ld94/b6;-><init>(II)V

    :goto_0
    invoke-virtual {p0, v3}, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->D(Ld94/b6;)Landroid/app/Notification;

    move-result-object p0

    return-object p0

    :cond_5
    invoke-virtual {p0}, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->H()Landroid/app/Notification;

    move-result-object v0

    return-object v0
.end method

.method public final M(Ld94/b4;I)V
    .locals 2

    invoke-static {}, Ld94/c5;->B()Ld94/d;

    move-result-object v0

    if-eqz v0, :cond_0

    sget-object v1, Ld94/b5;->CH:Ld94/b5;

    invoke-interface {v0, p1, v1}, Ld94/d;->B(Ld94/b4;Ld94/b5;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    invoke-virtual {p0, v0}, Landroid/app/Service;->stopForeground(I)V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->CJ:Z

    invoke-virtual {p0, p2}, Landroid/app/Service;->stopSelf(I)V

    :goto_0
    return-void
.end method

.method public final N()Landroid/app/PendingIntent;
    .locals 4

    new-instance v3, Landroid/content/Intent;

    const-string v0, "android.intent.action.VIEW"

    invoke-direct {v3, v0}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    new-instance v0, Landroid/content/ComponentName;

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    const-string v2, "com.anthropic.claude.deeplink.AppOnlyDeepLinkActivity"

    invoke-direct {v0, v1, v2}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v3, v0}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    const/high16 v0, 0x30000000

    invoke-virtual {v3, v0}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    invoke-static {}, Ld94/c5;->B()Ld94/d;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ld94/d;->C()Lp69/g;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0, v3}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    const/16 v0, 0x1f5

    const/high16 v1, 0xc000000

    invoke-static {p0, v0, v3, v1}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object p0
.end method

.method public final P(Landroid/app/Notification;)V
    .locals 7

    iget-boolean v0, p0, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->CJ:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    :try_start_0
    sget-object v3, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->CM:Ld94/c5;

    monitor-enter v3
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    invoke-static {}, Ld94/c5;->B()Ld94/d;

    move-result-object v0

    if-eqz v0, :cond_1

    const-class v0, Landroid/app/NotificationManager;

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/NotificationManager;

    if-eqz v0, :cond_1

    const/16 v1, 0x1f5

    invoke-virtual {v0, v1, p1}, Landroid/app/NotificationManager;->notify(ILandroid/app/Notification;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_1
    :goto_0
    :try_start_2
    monitor-exit v3

    return-void

    :goto_1
    monitor-exit v3

    throw v0
    :try_end_2
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_0

    :catch_0
    move-exception v1

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const-string v2, "TTSPlaybackService: the system refused to update the read-aloud notification."

    sget-object v3, Lg59/z;->CG:Lg59/z;

    const-string v4, "category"

    const-string v5, "tts"

    invoke-static {v4, v5}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v5, 0x0

    const/16 v6, 0x30

    invoke-static/range {v0 .. v6}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    return-void
.end method

.method public final Q(Ljava/lang/String;)Ljava/lang/RuntimeException;
    .locals 7

    :try_start_0
    invoke-virtual {p0}, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->L()Landroid/app/Notification;

    move-result-object v0

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1d

    if-lt v1, v2, :cond_0

    invoke-static {p0, v0}, Lb61/q;->B4(Lcom/anthropic/claude/bell/tts/TTSPlaybackService;Landroid/app/Notification;)V

    goto :goto_0

    :catch_0
    move-exception v0

    move-object p0, v0

    move-object v1, p0

    goto :goto_1

    :cond_0
    const/16 v1, 0x1f5

    invoke-virtual {p0, v1, v0}, Landroid/app/Service;->startForeground(ILandroid/app/Notification;)V

    :goto_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->CJ:Z
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 p0, 0x0

    return-object p0

    :goto_1
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const-string p0, "TTSPlaybackService: startForeground(mediaPlayback) failed ("

    const-string v2, ")."

    invoke-static {p0, p1, v2}, Ld54/ss;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    new-instance p0, Lp51/k;

    const-string v3, "category"

    const-string v4, "tts"

    invoke-direct {p0, v3, v4}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v3, Lp51/k;

    const-string v4, "phase"

    invoke-direct {v3, v4, p1}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {p0, v3}, [Lp51/k;

    move-result-object p0

    invoke-static {p0}, Lp52/bk;->BC([Lp51/k;)Ljava/util/Map;

    move-result-object v4

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p0

    const-string v3, "read_aloud_service_refused"

    filled-new-array {v3, p1, p0}, [Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    const/16 v6, 0x10

    sget-object v3, Lg59/z;->CG:Lg59/z;

    invoke-static/range {v0 .. v6}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    return-object v1
.end method

.method public final R()V
    .locals 2

    iget-object v0, p0, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->CF:Landroid/media/session/MediaSession;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0, v1}, Landroid/media/session/MediaSession;->setActive(Z)V

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->CF:Landroid/media/session/MediaSession;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/media/session/MediaSession;->release()V

    :cond_1
    iput-object v1, p0, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->CF:Landroid/media/session/MediaSession;

    iput-boolean v1, p0, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->CG:Z

    return-void
.end method

.method public final S(Ljava/lang/String;)Landroid/app/PendingIntent;
    .locals 2

    new-instance v0, Landroid/content/Intent;

    const-class v1, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, p1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object p1

    const/16 v0, 0x1f6

    const/high16 v1, 0xc000000

    invoke-static {p0, v0, p1, v1}, Landroid/app/PendingIntent;->getService(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object p0
.end method

.method public final T(Z)V
    .locals 5

    new-instance v0, Landroid/media/session/PlaybackState$Builder;

    invoke-direct {v0}, Landroid/media/session/PlaybackState$Builder;-><init>()V

    const/4 v1, 0x3

    if-nez p1, :cond_0

    const/4 v1, 0x2

    :cond_0
    const-wide/16 v2, -0x1

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/media/session/PlaybackState$Builder;->setState(IJF)Landroid/media/session/PlaybackState$Builder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-wide/16 v1, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/media/session/PlaybackState$Builder;->setActions(J)Landroid/media/session/PlaybackState$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroid/media/session/PlaybackState$Builder;->build()Landroid/media/session/PlaybackState;

    move-result-object v0

    iget-object p0, p0, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->CF:Landroid/media/session/MediaSession;

    if-eqz p0, :cond_1

    invoke-virtual {p0, v0}, Landroid/media/session/MediaSession;->setPlaybackState(Landroid/media/session/PlaybackState;)V

    :cond_1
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

    const/4 v0, 0x0

    return-object v0
.end method

.method public final onCreate()V
    .locals 3

    invoke-super {p0}, Landroid/app/Service;->onCreate()V

    sget-object v0, Lg39/k;->CL:Lg39/k;

    invoke-static {p0, v0}, Lg39/q;->K(Landroid/content/Context;Lg39/k;)Ljava/lang/String;

    const-string v0, "on_create"

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->Q(Ljava/lang/String;)Ljava/lang/RuntimeException;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->CK:Ljava/lang/RuntimeException;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    sget-object v1, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->JX:Lp93/d1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v2, 0x0

    invoke-virtual {v1, v2, v0}, Lp93/d1;->R(Ljava/lang/Object;Ljava/lang/Object;)Z

    invoke-static {}, Ld94/c5;->B()Ld94/d;

    move-result-object v0

    instance-of v0, v0, Ld94/c;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->K()V

    :cond_0
    return-void
.end method

.method public final onDestroy()V
    .locals 3

    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    iget-object v0, p0, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->CL:Lp96/f;

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    invoke-static {v0, v2}, Lp90/b9;->Q(Lp90/b8;Ljava/util/concurrent/CancellationException;)V

    :cond_0
    const-class v0, Landroid/app/NotificationManager;

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/NotificationManager;

    const/16 v1, 0x1f5

    invoke-virtual {v0, v1}, Landroid/app/NotificationManager;->cancel(I)V

    invoke-virtual {p0}, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->R()V

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    sget-object v1, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->JX:Lp93/d1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1, v2, v0}, Lp93/d1;->R(Ljava/lang/Object;Ljava/lang/Object;)Z

    return-void
.end method

.method public final onStartCommand(Landroid/content/Intent;II)I
    .locals 12

    .line 1
    iget-object v6, p0, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->CK:Ljava/lang/RuntimeException;

    .line 2
    .line 3
    const-string v7, "com.anthropic.claude.tts.PLAY"

    .line 4
    .line 5
    const-string v8, "com.anthropic.claude.tts.STOP"

    .line 6
    .line 7
    const-string v9, "com.anthropic.claude.tts.UPDATE_STATE"

    .line 8
    .line 9
    const-string v10, "com.anthropic.claude.tts.PAUSE"

    .line 10
    .line 11
    if-eqz v6, :cond_4

    .line 12
    .line 13
    const/4 v3, 0x0

    .line 14
    if-eqz p1, :cond_0

    .line 15
    .line 16
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v3

    .line 20
    :cond_0
    if-eqz v3, :cond_1

    .line 21
    .line 22
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    sparse-switch v0, :sswitch_data_0

    .line 27
    .line 28
    .line 29
    goto :goto_0

    .line 30
    :sswitch_0
    invoke-virtual {v3, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_1

    .line 35
    .line 36
    const-string v3, "pause"

    .line 37
    .line 38
    goto :goto_1

    .line 39
    :sswitch_1
    invoke-virtual {v3, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    move-result v0

    .line 43
    if-eqz v0, :cond_1

    .line 44
    .line 45
    const-string v3, "update"

    .line 46
    .line 47
    goto :goto_1

    .line 48
    :sswitch_2
    invoke-virtual {v3, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_1

    .line 53
    .line 54
    const-string v3, "stop"

    .line 55
    .line 56
    goto :goto_1

    .line 57
    :sswitch_3
    invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-eqz v0, :cond_1

    .line 62
    .line 63
    const-string v3, "play"

    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_1
    :goto_0
    if-nez p1, :cond_2

    .line 67
    .line 68
    const-string v3, "system"

    .line 69
    .line 70
    goto :goto_1

    .line 71
    :cond_2
    const-string v3, "hold"

    .line 72
    .line 73
    :goto_1
    and-int/lit8 v0, p2, 0x2

    .line 74
    .line 75
    if-eqz v0, :cond_3

    .line 76
    .line 77
    const-string v5, "retry"

    .line 78
    .line 79
    goto :goto_2

    .line 80
    :cond_3
    const-string v5, "first_try"

    .line 81
    .line 82
    :goto_2
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    .line 83
    .line 84
    new-instance v1, Lcom/anthropic/claude/core/telemetry/SilentException;

    .line 85
    .line 86
    const-string v2, "TTSPlaybackService: started after Android refused it the foreground in onCreate."

    .line 87
    .line 88
    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    const-string v2, "category"

    .line 92
    .line 93
    const-string v4, "tts"

    .line 94
    .line 95
    invoke-static {v2, v4}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    .line 104
    .line 105
    move-result-object v2

    .line 106
    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    const-string v6, "read_aloud_service_refused"

    .line 111
    .line 112
    const-string v11, "started_by"

    .line 113
    .line 114
    filled-new-array {v6, v11, v3, v5, v2}, [Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v2

    .line 118
    invoke-static {v2}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    .line 119
    .line 120
    .line 121
    move-result-object v5

    .line 122
    sget-object v3, Lg59/z;->CG:Lg59/z;

    .line 123
    .line 124
    const/4 v2, 0x0

    .line 125
    const/16 v6, 0x12

    .line 126
    .line 127
    invoke-static/range {v0 .. v6}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    .line 128
    .line 129
    .line 130
    :cond_4
    const/4 v1, 0x0

    .line 131
    iput-object v1, p0, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->CK:Ljava/lang/RuntimeException;

    .line 132
    .line 133
    const/4 v3, 0x0

    .line 134
    if-eqz p1, :cond_5

    .line 135
    .line 136
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v3

    .line 140
    :cond_5
    const/4 v2, 0x1

    .line 141
    const/4 v4, 0x2

    .line 142
    if-eqz v3, :cond_8

    .line 143
    .line 144
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    .line 145
    .line 146
    .line 147
    move-result v0

    .line 148
    sparse-switch v0, :sswitch_data_1

    .line 149
    .line 150
    .line 151
    goto :goto_3

    .line 152
    :sswitch_4
    invoke-virtual {v3, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    if-eqz v0, :cond_8

    .line 157
    .line 158
    sget-object v0, Ld94/b4;->CH:Ld94/b4;

    .line 159
    .line 160
    invoke-virtual {p0, v0, p3}, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->M(Ld94/b4;I)V

    .line 161
    .line 162
    .line 163
    return v4

    .line 164
    :sswitch_5
    invoke-virtual {v3, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v0

    .line 168
    if-eqz v0, :cond_8

    .line 169
    .line 170
    invoke-static {}, Ld94/c5;->B()Ld94/d;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    if-nez v0, :cond_6

    .line 175
    .line 176
    invoke-virtual {p0, v2}, Landroid/app/Service;->stopForeground(I)V

    .line 177
    .line 178
    .line 179
    iput-boolean v1, p0, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->CJ:Z

    .line 180
    .line 181
    invoke-virtual {p0, p3}, Landroid/app/Service;->stopSelf(I)V

    .line 182
    .line 183
    .line 184
    return v4

    .line 185
    :cond_6
    instance-of v0, v0, Ld94/b;

    .line 186
    .line 187
    if-eqz v0, :cond_7

    .line 188
    .line 189
    const-string v0, "is_playing"

    .line 190
    .line 191
    invoke-static {p1, v0, v2}, Lg28/c;->D(Landroid/content/Intent;Ljava/lang/String;Z)Z

    .line 192
    .line 193
    .line 194
    move-result p1

    .line 195
    invoke-virtual {p0, p1}, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->T(Z)V

    .line 196
    .line 197
    .line 198
    :cond_7
    return v4

    .line 199
    :sswitch_6
    invoke-virtual {v3, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 200
    .line 201
    .line 202
    move-result v0

    .line 203
    if-eqz v0, :cond_8

    .line 204
    .line 205
    sget-object v0, Ld94/b4;->CJ:Ld94/b4;

    .line 206
    .line 207
    invoke-virtual {p0, v0, p3}, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->M(Ld94/b4;I)V

    .line 208
    .line 209
    .line 210
    return v4

    .line 211
    :sswitch_7
    invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 212
    .line 213
    .line 214
    move-result v0

    .line 215
    if-eqz v0, :cond_8

    .line 216
    .line 217
    sget-object v0, Ld94/b4;->CG:Ld94/b4;

    .line 218
    .line 219
    invoke-virtual {p0, v0, p3}, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->M(Ld94/b4;I)V

    .line 220
    .line 221
    .line 222
    return v4

    .line 223
    :cond_8
    :goto_3
    const-string v0, "on_start"

    .line 224
    .line 225
    invoke-virtual {p0, v0}, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->Q(Ljava/lang/String;)Ljava/lang/RuntimeException;

    .line 226
    .line 227
    .line 228
    move-result-object v0

    .line 229
    if-eqz v0, :cond_9

    .line 230
    .line 231
    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V

    .line 232
    .line 233
    .line 234
    return v4

    .line 235
    :cond_9
    invoke-static {}, Ld94/c5;->B()Ld94/d;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    if-eqz v0, :cond_a

    .line 240
    .line 241
    instance-of v0, v0, Ld94/c;

    .line 242
    .line 243
    if-eqz v0, :cond_a

    .line 244
    .line 245
    invoke-virtual {p0}, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->K()V

    .line 246
    .line 247
    .line 248
    return v4

    .line 249
    :cond_a
    invoke-virtual {p0}, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->R()V

    .line 250
    .line 251
    .line 252
    new-instance v0, Landroid/media/session/MediaSession;

    .line 253
    .line 254
    const-string v1, "TTSPlayback"

    .line 255
    .line 256
    invoke-direct {v0, p0, v1}, Landroid/media/session/MediaSession;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    .line 257
    .line 258
    .line 259
    invoke-virtual {v0, v2}, Landroid/media/session/MediaSession;->setActive(Z)V

    .line 260
    .line 261
    .line 262
    iput-object v0, p0, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->CF:Landroid/media/session/MediaSession;

    .line 263
    .line 264
    invoke-virtual {p0, v2}, Lcom/anthropic/claude/bell/tts/TTSPlaybackService;->T(Z)V

    .line 265
    .line 266
    .line 267
    return v4

    .line 268
    nop

    .line 269
    :sswitch_data_0
    .sparse-switch
        0x1191c9f0 -> :sswitch_3
        0x119346be -> :sswitch_2
        0x1b23ac37 -> :sswitch_1
        0x20a2be9a -> :sswitch_0
    .end sparse-switch

    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    :sswitch_data_1
    .sparse-switch
        0x1191c9f0 -> :sswitch_7
        0x119346be -> :sswitch_6
        0x1b23ac37 -> :sswitch_5
        0x20a2be9a -> :sswitch_4
    .end sparse-switch
.end method

.method public final onTaskRemoved(Landroid/content/Intent;)V
    .locals 2

    invoke-super {p0, p1}, Landroid/app/Service;->onTaskRemoved(Landroid/content/Intent;)V

    const-class v0, Lg74/n;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg74/n;

    invoke-virtual {v0}, Lg74/n;->V()V

    return-void
.end method

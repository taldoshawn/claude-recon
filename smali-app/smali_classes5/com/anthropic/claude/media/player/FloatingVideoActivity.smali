.class public final Lcom/anthropic/claude/media/player/FloatingVideoActivity;
.super Lb6/s;
.source "SourceFile"


# static fields
.field public static CG:Li05/bx;


# instance fields
.field public CF:Lf10/n;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lb6/s;-><init>()V

    return-void
.end method


# virtual methods
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 10

    invoke-super {p0, p1}, Lb6/s;->onCreate(Landroid/os/Bundle;)V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x21

    const/4 v2, 0x0

    const/4 v9, 0x0

    if-lt v0, v1, :cond_5

    sget-object v3, Lcom/anthropic/claude/media/player/FloatingVideoActivity;->CG:Li05/bx;

    if-eqz v3, :cond_5

    iget-object v6, v3, Li05/bx;->K:Lcom/anthropic/claude/mainactivity/MainActivity;

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    const-string v1, "com.anthropic.claude.media.player.FLOAT_AT_A_PRESS"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_0

    iget-object v0, v3, Li05/bx;->F:Ld54/rw;

    invoke-virtual {v0}, Ld54/rw;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_5

    invoke-virtual {v6}, Lb6/s;->getLifecycle()Lz9/x;

    move-result-object v0

    invoke-virtual {v0}, Lz9/x;->C()Lz9/w;

    move-result-object v0

    sget-object v1, Lz9/w;->CK:Lz9/w;

    if-ne v0, v1, :cond_0

    iget-boolean v0, v3, Li05/bx;->R:Z

    if-eqz v0, :cond_5

    :cond_0
    invoke-virtual {v3}, Li05/bx;->V()Z

    move-result v0

    if-eqz v0, :cond_5

    iput-object p0, v3, Li05/bx;->S:Lcom/anthropic/claude/media/player/FloatingVideoActivity;

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/view/Window;->addFlags(I)V

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v3, v1, v2}, Li05/bx;->J(Landroid/view/View;Lo6/q;)V

    iget-object v5, v3, Li05/bx;->N:Landroid/view/SurfaceView;

    if-eqz v5, :cond_3

    invoke-virtual {v5}, Landroid/view/View;->getWidth()I

    move-result v0

    if-lez v0, :cond_1

    invoke-virtual {v5}, Landroid/view/View;->getHeight()I

    move-result v0

    if-gtz v0, :cond_2

    :cond_1
    const/4 v5, 0x0

    :cond_2
    if-eqz v5, :cond_3

    invoke-virtual {v5}, Landroid/view/View;->getWidth()I

    move-result v0

    invoke-virtual {v5}, Landroid/view/View;->getHeight()I

    move-result v2

    sget-object v5, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v0, v2, v5}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v3, Li05/bx;->M:Landroid/view/Surface;

    new-instance v2, Li05/br;

    invoke-direct {v2, p0, v5, v9}, Li05/br;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    new-instance v7, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v8

    invoke-direct {v7, v8}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    invoke-static {v0, v5, v2, v7}, Landroid/view/PixelCopy;->request(Landroid/view/Surface;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V

    :cond_3
    const/4 v7, 0x1

    if-eqz v4, :cond_4

    invoke-virtual {v6, v7}, Landroid/app/Activity;->moveTaskToBack(Z)Z

    :cond_4
    new-instance v0, Lf10/n;

    move-object v2, p0

    const/16 v5, 0x17

    invoke-direct/range {v0 .. v5}, Lf10/n;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZB)V

    iput-object v0, p0, Lcom/anthropic/claude/media/player/FloatingVideoActivity;->CF:Lf10/n;

    new-instance v0, Lc05/l;

    invoke-direct {v0, p0, v3, v7}, Lc05/l;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {p0, v0}, Lb6/s;->addOnPictureInPictureModeChangedListener(Lq7/b;)V

    invoke-virtual {p0}, Lb6/s;->getLifecycle()Lz9/x;

    move-result-object v0

    new-instance v1, Ld47/v;

    const/4 v2, 0x3

    invoke-direct {v1, v3, p0, v2}, Ld47/v;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v0, v1}, Lz9/x;->B(Lz9/b3;)V

    const/4 v2, 0x1

    :cond_5
    sput-object v9, Lcom/anthropic/claude/media/player/FloatingVideoActivity;->CG:Li05/bx;

    if-nez v2, :cond_6

    invoke-virtual {p0}, Landroid/app/Activity;->finishAndRemoveTask()V

    :cond_6
    return-void
.end method

.method public final onEnterAnimationComplete()V
    .locals 1

    invoke-super {p0}, Landroid/app/Activity;->onEnterAnimationComplete()V

    iget-object v0, p0, Lcom/anthropic/claude/media/player/FloatingVideoActivity;->CF:Lf10/n;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lf10/n;->invoke()Ljava/lang/Object;

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/anthropic/claude/media/player/FloatingVideoActivity;->CF:Lf10/n;

    return-void
.end method

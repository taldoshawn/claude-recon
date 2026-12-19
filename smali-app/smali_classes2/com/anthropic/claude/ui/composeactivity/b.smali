.class public abstract Lcom/anthropic/claude/ui/composeactivity/b;
.super Lb6/s;
.source "SourceFile"


# instance fields
.field public final CF:Lz9/c7;

.field public CG:Lz9/b4;

.field public final CH:Lc09/b6;

.field public final CJ:Lk51/kx;

.field public CK:Lk46/k;

.field public CL:Lg92/bl;

.field public CM:Z

.field public CN:Landroid/app/ActivityManager$TaskDescription;

.field public CP:Ljava/lang/Integer;

.field public final JX:Lk46/c;

.field public final JZ:Lk46/c;

.field public final K0:Lk46/c;

.field public K1:Z

.field public K2:Z

.field public final K3:Lk46/d;

.field public final K4:Lb6/p;


# direct methods
.method public constructor <init>()V
    .locals 7

    invoke-direct {p0}, Lb6/s;-><init>()V

    new-instance v3, Lk41/b;

    const/16 v0, 0x11

    invoke-direct {v3, v0}, Lk41/b;-><init>(B)V

    new-instance v4, Lz9/c7;

    const-class v0, Lk46/g;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    new-instance v1, Lk46/f;

    const/4 v5, 0x0

    invoke-direct {v1, p0, v5}, Lk46/f;-><init>(Lcom/anthropic/claude/ui/composeactivity/b;B)V

    new-instance v2, Lk46/f;

    const/4 v6, 0x1

    invoke-direct {v2, p0, v6}, Lk46/f;-><init>(Lcom/anthropic/claude/ui/composeactivity/b;B)V

    invoke-direct {v4, v0, v1, v3, v2}, Lz9/c7;-><init>(Lp77/c;Lp69/b;Lp69/b;Lp69/b;)V

    iput-object v4, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CF:Lz9/c7;

    iput-object p0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CG:Lz9/b4;

    new-instance v0, Lc09/b6;

    const/16 v1, 0x13

    invoke-direct {v0, v1}, Lc09/b6;-><init>(B)V

    iput-object v0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CH:Lc09/b6;

    new-instance v0, Lk51/kx;

    invoke-direct {v0}, Lk51/kx;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CJ:Lk51/kx;

    iput-boolean v6, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CM:Z

    new-instance v0, Lk46/c;

    invoke-direct {v0, p0, v5}, Lk46/c;-><init>(Lcom/anthropic/claude/ui/composeactivity/b;B)V

    iput-object v0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->JX:Lk46/c;

    new-instance v0, Lk46/c;

    invoke-direct {v0, p0, v6}, Lk46/c;-><init>(Lcom/anthropic/claude/ui/composeactivity/b;B)V

    iput-object v0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->JZ:Lk46/c;

    new-instance v0, Lk46/c;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, Lk46/c;-><init>(Lcom/anthropic/claude/ui/composeactivity/b;B)V

    iput-object v0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->K0:Lk46/c;

    new-instance v0, Lk46/d;

    invoke-direct {v0, p0, v5}, Lk46/d;-><init>(Ljava/lang/Object;B)V

    iput-object v0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->K3:Lk46/d;

    new-instance v0, Lb6/p;

    const/16 v1, 0x17

    invoke-direct {v0, p0, v1}, Lb6/p;-><init>(Ljava/lang/Object;B)V

    iput-object v0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->K4:Lb6/p;

    return-void
.end method

.method public static final M(Lcom/anthropic/claude/ui/composeactivity/b;Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-super {p0, p1}, Landroid/app/Activity;->dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    return v0
.end method

.method public static final N(Lcom/anthropic/claude/ui/composeactivity/b;IILandroid/content/Intent;)V
    .locals 0

    invoke-super {p0, p1, p2, p3}, Lb6/s;->onActivityResult(IILandroid/content/Intent;)V

    return-void
.end method

.method public static final Q(Lp70/b2;Lcom/anthropic/claude/ui/composeactivity/b;)V
    .locals 7

    iget-boolean v0, p0, Lp70/b2;->CF:Z

    if-nez v0, :cond_3

    invoke-virtual {p1}, Landroid/app/Activity;->isDestroyed()Z

    move-result v0

    if-nez v0, :cond_3

    :try_start_0
    invoke-super {p1}, Lb6/s;->reportFullyDrawn()V
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    sget-object v0, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    sget-object v2, Landroid/os/Build;->BRAND:Ljava/lang/String;

    filled-new-array {v0, v2}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    const/4 v3, 0x0

    if-nez v2, :cond_1

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const-string v2, "samsung"

    invoke-static {v0, v2}, Lp79/b5;->BX(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v3, 0x1

    :cond_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1c

    if-gt v0, v2, :cond_2

    if-nez v3, :cond_3

    :cond_2
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const-string v2, "Failed to call reportFullyDrawn"

    sget-object v3, Lg59/z;->CG:Lg59/z;

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v6, 0x38

    invoke-static/range {v0 .. v6}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    :cond_3
    :goto_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lp70/b2;->CF:Z

    return-void
.end method

.method public static final T(Lcom/anthropic/claude/ui/composeactivity/b;Landroid/content/Intent;ILandroid/os/Bundle;)V
    .locals 0

    invoke-super {p0, p1, p2, p3}, Lb6/s;->startActivityForResult(Landroid/content/Intent;ILandroid/os/Bundle;)V

    return-void
.end method

.method public static final V(Lcom/anthropic/claude/ui/composeactivity/b;Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-super {p0, p1}, Landroid/app/Activity;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    return v0
.end method


# virtual methods
.method public final H()V
    .locals 4

    iget-boolean v0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->K2:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    iget-object v1, p0, Lcom/anthropic/claude/ui/composeactivity/b;->K4:Lb6/p;

    invoke-virtual {v0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p0

    invoke-virtual {p0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    const-wide/16 v2, 0x3e8

    invoke-virtual {v0, v1, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method

.method public K()V
    .locals 0

    return-void
.end method

.method public final L()Z
    .locals 2

    iget-object p0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CL:Lg92/bl;

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Lg92/bl;->C()Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    return v1

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public P(Z)V
    .locals 0

    return-void
.end method

.method public final R(Landroid/os/Bundle;)Landroid/os/Bundle;
    .locals 2

    if-eqz p1, :cond_0

    const-string v0, "com.anthropic.claude.ui.composeactivity.VERSION_CODE"

    const/4 v1, -0x1

    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    invoke-virtual {p0}, Lcom/anthropic/claude/ui/composeactivity/b;->K()V

    const v1, 0x18e93bf

    if-ne v0, v1, :cond_0

    return-object p1

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public S()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x3

    invoke-static {p0, v0, v0, v1}, Lb6/z;->C(Lb6/s;Lb6/br;Lb6/br;I)V

    return-void
.end method

.method public final dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z
    .locals 10

    iget-object v3, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CH:Lc09/b6;

    iget-object v0, v3, Lc09/b6;->CJ:Ljava/lang/Object;

    check-cast v0, Lk56/h5;

    iget-object v4, v3, Lc09/b6;->CJ:Ljava/lang/Object;

    check-cast v4, Lk56/h5;

    invoke-static {v0, p1}, Lk56/h8;->X(Lk56/h5;Landroid/view/MotionEvent;)V

    const/4 v0, 0x2

    invoke-virtual {p1, v0}, Landroid/view/InputEvent;->isFromSource(I)Z

    move-result v0

    const/4 v7, 0x1

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/anthropic/claude/ui/composeactivity/b;->L()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v3, v3, Lc09/b6;->CM:Ljava/lang/Object;

    check-cast v3, Lk56/nq;

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v1

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v5, v0

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v0, v0

    const/16 v2, 0x20

    shl-long/2addr v5, v2

    const-wide v8, 0xffffffffL

    and-long/2addr v0, v8

    or-long/2addr v0, v5

    invoke-virtual {v3}, Lk56/nq;->B()Lk56/np;

    move-result-object v2

    if-eqz v2, :cond_0

    iget-object v2, v2, Lk56/np;->B:Ld39/b7;

    new-instance v3, Lk2/d;

    invoke-direct {v3, v0, v1}, Lk2/d;-><init>(J)V

    invoke-virtual {v2, v3}, Ld39/b7;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-ne v0, v7, :cond_0

    invoke-static {p1}, Landroid/view/MotionEvent;->obtain(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    move-result-object p1

    const/16 v0, 0xa

    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->setAction(I)V

    invoke-super {p0, p1}, Landroid/app/Activity;->dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z

    invoke-virtual {p1}, Landroid/view/MotionEvent;->recycle()V

    return v7

    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4, p1, v0}, Lk56/nk;->J(Lk56/h5;Landroid/view/MotionEvent;Landroid/view/View;)Z

    move-result v0

    if-eqz v0, :cond_1

    return v7

    :cond_1
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->peekDecorView()Landroid/view/View;

    move-result-object v0

    iget-object p0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->JZ:Lk46/c;

    invoke-static {v4, p1, p0, v0}, Lk56/h8;->M(Lk56/h5;Landroid/view/MotionEvent;Lp69/g;Landroid/view/View;)Z

    move-result v0

    return v0
.end method

.method public final dispatchKeyEvent(Landroid/view/KeyEvent;)Z
    .locals 5

    invoke-virtual {p0}, Lcom/anthropic/claude/ui/composeactivity/b;->L()Z

    move-result v4

    iget-object v3, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CH:Lc09/b6;

    if-nez v4, :cond_0

    iget-object v0, v3, Lc09/b6;->CJ:Ljava/lang/Object;

    check-cast v0, Lk56/h5;

    iget-object v0, v0, Lk56/h5;->G:Lg12/s;

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0, p1, v1}, Lk56/h8;->S(Lg12/s;Landroid/view/KeyEvent;Landroid/view/View;)Z

    move-result v0

    if-nez v0, :cond_4

    :cond_0
    if-eqz v4, :cond_1

    iget-object v0, v3, Lc09/b6;->CJ:Ljava/lang/Object;

    check-cast v0, Lk56/h5;

    invoke-static {v0, p1}, Lk56/h8;->B1(Lk56/h5;Landroid/view/KeyEvent;)V

    goto :goto_0

    :cond_1
    iget-object v0, v3, Lc09/b6;->CJ:Ljava/lang/Object;

    check-cast v0, Lk56/h5;

    invoke-static {v0, p1}, Lk56/h8;->B0(Lk56/h5;Landroid/view/KeyEvent;)V

    :goto_0
    if-nez v4, :cond_2

    iget-object v0, v3, Lc09/b6;->CH:Ljava/lang/Object;

    check-cast v0, Lk56/pt;

    invoke-virtual {p0}, Landroid/app/Activity;->getCurrentFocus()Landroid/view/View;

    move-result-object v1

    invoke-static {v0, p1, v1}, Lk56/q0;->F(Lk56/pt;Landroid/view/KeyEvent;Landroid/view/View;)Z

    move-result v0

    if-nez v0, :cond_4

    :cond_2
    invoke-super {p0, p1}, Lp4/f;->dispatchKeyEvent(Landroid/view/KeyEvent;)Z

    move-result v0

    if-nez v0, :cond_4

    if-nez v4, :cond_3

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CJ:Lk51/kx;

    iget-boolean v1, p0, Lk51/kx;->CG:Z

    iget-object v2, v3, Lc09/b6;->CJ:Ljava/lang/Object;

    check-cast v2, Lk56/h5;

    invoke-static {v0, p1, v1, v2}, Lk51/b4;->BL(Landroid/view/Window;Landroid/view/KeyEvent;ZLk56/h5;)Z

    move-result v0

    if-nez v0, :cond_4

    :cond_3
    const/4 v0, 0x0

    return v0

    :cond_4
    const/4 v0, 0x1

    return v0
.end method

.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 13

    iget-object v4, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CH:Lc09/b6;

    iget-object v0, v4, Lc09/b6;->CJ:Ljava/lang/Object;

    check-cast v0, Lk56/h5;

    iget-object v3, v4, Lc09/b6;->CM:Ljava/lang/Object;

    check-cast v3, Lk56/nq;

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0, p1, v1}, Lk56/h8;->B3(Lk56/h5;Landroid/view/MotionEvent;Landroid/view/Window;)V

    iget-object v4, v4, Lc09/b6;->CJ:Ljava/lang/Object;

    check-cast v4, Lk56/h5;

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4, p1, v0}, Lk56/h8;->B2(Lk56/h5;Landroid/view/MotionEvent;Landroid/view/Window;)V

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v6

    const/4 v5, 0x0

    if-nez v6, :cond_0

    const/4 v5, 0x1

    :cond_0
    const/4 v0, 0x0

    const/4 v1, 0x3

    if-ne v6, v1, :cond_1

    const/4 v0, 0x1

    :cond_1
    const/4 v11, 0x1

    if-eq v6, v11, :cond_2

    const/4 v6, 0x0

    if-eqz v0, :cond_3

    :cond_2
    const/4 v6, 0x1

    :cond_3
    if-eqz v5, :cond_4

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p0, p1, v0}, Lk56/h8;->BX(Landroid/app/Activity;Landroid/view/MotionEvent;Landroid/view/View;)Z

    move-result v0

    iput-boolean v0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->K1:Z

    :cond_4
    iget-boolean v0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->K1:Z

    if-nez v0, :cond_12

    invoke-virtual {p0}, Lcom/anthropic/claude/ui/composeactivity/b;->L()Z

    move-result v0

    if-nez v0, :cond_11

    if-eqz v5, :cond_7

    iget-object v0, v3, Lk56/nq;->C:Lp80/t;

    const/4 v1, 0x0

    if-eqz v0, :cond_5

    invoke-interface {v0}, Lp80/t;->F()Z

    move-result v0

    if-ne v0, v11, :cond_5

    const/4 v1, 0x1

    :cond_5
    iput-boolean v1, v3, Lk56/nq;->D:Z

    const/4 v2, 0x0

    if-eqz v1, :cond_6

    iget-object v0, v3, Lk56/nq;->F:Lp80/t;

    if-eqz v0, :cond_6

    invoke-interface {v0}, Lp80/t;->F()Z

    move-result v0

    if-ne v0, v11, :cond_6

    const/4 v2, 0x1

    :cond_6
    iput-boolean v2, v3, Lk56/nq;->G:Z

    :cond_7
    iget-boolean v10, v3, Lk56/nq;->D:Z

    iget-boolean v0, v3, Lk56/nq;->G:Z

    const/4 v12, 0x0

    if-eqz v0, :cond_c

    if-nez v5, :cond_8

    if-eqz v6, :cond_c

    :cond_8
    sget-object v0, Lp80/j;->CG:Lp80/h;

    iget-object v9, v3, Lk56/nq;->B:Lp80/z;

    iget-object v0, v3, Lk56/nq;->C:Lp80/t;

    const-wide/16 v7, 0x0

    if-eqz v0, :cond_9

    invoke-interface {v0}, Lp80/t;->B()J

    move-result-wide v0

    invoke-static {v0, v1}, Lp80/j;->B9(J)J

    move-result-wide v7

    :cond_9
    const-wide/16 v1, 0x0

    invoke-static {v1, v2, v7, v8}, Lp80/j;->J(JJ)I

    move-result v0

    if-lez v0, :cond_a

    invoke-interface {v9}, Lp80/z;->B()Lp80/t;

    move-result-object v0

    invoke-interface {v0, v1, v2}, Lp80/t;->D7(J)Lp80/t;

    move-result-object v0

    iput-object v0, v3, Lk56/nq;->C:Lp80/t;

    :cond_a
    invoke-static {v7, v8, v1, v2}, Lp80/j;->J(JJ)I

    move-result v0

    if-gtz v0, :cond_b

    iget-boolean v0, v3, Lk56/nq;->D:Z

    if-nez v0, :cond_b

    iput-object v12, v3, Lk56/nq;->F:Lp80/t;

    :cond_b
    invoke-static {v1, v2, v1, v2}, Lp80/j;->J(JJ)I

    move-result v0

    if-lez v0, :cond_c

    invoke-interface {v9}, Lp80/z;->B()Lp80/t;

    move-result-object v0

    invoke-interface {v0, v1, v2}, Lp80/t;->D7(J)Lp80/t;

    move-result-object v0

    iput-object v0, v3, Lk56/nq;->F:Lp80/t;

    :cond_c
    if-eqz v6, :cond_d

    iput-boolean v12, v3, Lk56/nq;->D:Z

    :cond_d
    if-nez v10, :cond_12

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getX()F

    move-result v0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getY()F

    move-result v1

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v7, v0

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v0, v0

    const/16 v2, 0x20

    shl-long/2addr v7, v2

    const-wide v9, 0xffffffffL

    and-long/2addr v0, v9

    or-long/2addr v0, v7

    if-eqz v5, :cond_10

    invoke-virtual {v3}, Lk56/nq;->B()Lk56/np;

    move-result-object v5

    if-eqz v5, :cond_e

    iget-object v2, v5, Lk56/np;->B:Ld39/b7;

    new-instance v7, Lk2/d;

    invoke-direct {v7, v0, v1}, Lk2/d;-><init>(J)V

    invoke-virtual {v2, v7}, Ld39/b7;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_f

    :cond_e
    const/4 v5, 0x0

    :cond_f
    iput-object v5, v3, Lk56/nq;->J:Lk56/np;

    :cond_10
    iget-object v0, v3, Lk56/nq;->J:Lk56/np;

    if-eqz v0, :cond_11

    if-eqz v6, :cond_12

    iput-object v12, v3, Lk56/nq;->J:Lk56/np;

    return v11

    :cond_11
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4, p1, v0}, Lk56/nk;->J(Lk56/h5;Landroid/view/MotionEvent;Landroid/view/View;)Z

    move-result v0

    if-eqz v0, :cond_13

    :cond_12
    return v11

    :cond_13
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->peekDecorView()Landroid/view/View;

    move-result-object v0

    iget-object p0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->K0:Lk46/c;

    invoke-static {v4, p1, p0, v0}, Lk56/h8;->M(Lk56/h5;Landroid/view/MotionEvent;Lp69/g;Landroid/view/View;)Z

    move-result v0

    return v0
.end method

.method public final keepKeyboardPlaceOnReturn$Claude_ui_compose_activity(Landroid/view/View;)V
    .locals 3

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x22

    if-lt v0, v1, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CK:Lk46/k;

    if-nez v0, :cond_0

    new-instance v2, Lk46/k;

    iget-object v0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CH:Lc09/b6;

    iget-object v0, v0, Lc09/b6;->CN:Ljava/lang/Object;

    check-cast v0, Lk56/gw;

    invoke-direct {v2, p0, p1, v0}, Lk46/k;-><init>(Lcom/anthropic/claude/ui/composeactivity/b;Landroid/view/View;Lk56/gw;)V

    sget-object v0, Lq8/bc_;->B:Ljava/lang/reflect/Field;

    invoke-static {p1, v2}, Lq8/b2;->C(Landroid/view/View;Lq8/m;)V

    invoke-static {p1, v2}, Lq8/bq;->B(Landroid/view/View;Lp15/k;)V

    invoke-virtual {p0}, Lb6/s;->getLifecycle()Lz9/x;

    move-result-object v0

    invoke-virtual {v0, v2}, Lz9/x;->B(Lz9/b3;)V

    iput-object v2, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CK:Lk46/k;

    :cond_0
    return-void
.end method

.method public final onActionModeFinished(Landroid/view/ActionMode;)V
    .locals 2

    invoke-super {p0, p1}, Landroid/app/Activity;->onActionModeFinished(Landroid/view/ActionMode;)V

    iget-object v0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CL:Lg92/bl;

    if-eqz v0, :cond_0

    iget-object v1, v0, Lg92/bl;->CG:Landroid/view/ActionMode;

    if-ne p1, v1, :cond_0

    const/4 v1, 0x0

    iput-object v1, v0, Lg92/bl;->CG:Landroid/view/ActionMode;

    :cond_0
    return-void
.end method

.method public final onActivityResult(IILandroid/content/Intent;)V
    .locals 6

    new-instance v0, Lf16/lh;

    move-object v1, p0

    move v2, p1

    move v3, p2

    move-object v4, p3

    const/4 v5, 0x3

    invoke-direct/range {v0 .. v5}, Lf16/lh;-><init>(Ljava/lang/Object;IILjava/lang/Object;B)V

    invoke-static {v0}, Lg72/l;->F(Lf16/lh;)V

    return-void
.end method

.method public onAttachedToWindow()V
    .locals 1

    invoke-super {p0}, Landroid/app/Activity;->onAttachedToWindow()V

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    iget-object p0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CJ:Lk51/kx;

    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->addOnTouchModeChangeListener(Landroid/view/ViewTreeObserver$OnTouchModeChangeListener;)V

    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 5

    invoke-virtual {p0, p1}, Lcom/anthropic/claude/ui/composeactivity/b;->R(Landroid/os/Bundle;)Landroid/os/Bundle;

    move-result-object p1

    const-string v3, "androidx.lifecycle.BundlableSavedStateRegistry.key"

    const/4 v2, 0x0

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CF:Lz9/c7;

    invoke-virtual {v0}, Lz9/c7;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk46/g;

    iget-object v1, v0, Lk46/g;->C:Landroid/os/Bundle;

    if-eqz v1, :cond_1

    iput-object v2, v0, Lk46/g;->C:Landroid/os/Bundle;

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0, p1}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    invoke-virtual {v0, v3, v1}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    move-object p1, v0

    :cond_1
    :goto_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1d

    if-gt v0, v1, :cond_3

    if-eqz p1, :cond_3

    invoke-virtual {p1, v3}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v3

    if-eqz v3, :cond_3

    invoke-virtual {v3}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_2
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v3, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    goto :goto_1

    :cond_3
    invoke-super {p0, p1}, Lb6/s;->onCreate(Landroid/os/Bundle;)V

    new-instance v0, Li36/ds;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, Li36/ds;-><init>(Landroid/content/Context;B)V

    invoke-virtual {p0, v0}, Lb6/s;->addOnMultiWindowModeChangedListener(Lq7/b;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/ui/composeactivity/b;->S()V

    iput-boolean v2, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CM:Z

    iget-object v0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CN:Landroid/app/ActivityManager$TaskDescription;

    if-eqz v0, :cond_4

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/ui/composeactivity/b;->setTaskDescription(Landroid/app/ActivityManager$TaskDescription;)V

    :cond_4
    return-void
.end method

.method public final onCreateView(Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;
    .locals 1

    const-string v0, "ViewStub"

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Landroid/view/ViewStub;

    invoke-direct {v0, p2, p3}, Landroid/view/ViewStub;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-object v0

    :cond_0
    invoke-super {p0, p1, p2, p3}, Landroid/app/Activity;->onCreateView(Ljava/lang/String;Landroid/content/Context;Landroid/util/AttributeSet;)Landroid/view/View;

    move-result-object v0

    return-object v0
.end method

.method public final onDetachedFromWindow()V
    .locals 2

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    iget-object v1, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CJ:Lk51/kx;

    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->removeOnTouchModeChangeListener(Landroid/view/ViewTreeObserver$OnTouchModeChangeListener;)V

    invoke-super {p0}, Landroid/app/Activity;->onDetachedFromWindow()V

    return-void
.end method

.method public final onEnterAnimationComplete()V
    .locals 2

    invoke-super {p0}, Landroid/app/Activity;->onEnterAnimationComplete()V

    iget-object p0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CH:Lc09/b6;

    iget-object v0, p0, Lc09/b6;->CL:Ljava/lang/Object;

    check-cast v0, Lk56/pg;

    iget-object v0, v0, Lk56/pg;->B:Lh9/cj;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public final onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 1

    invoke-virtual {p0}, Lcom/anthropic/claude/ui/composeactivity/b;->L()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CH:Lc09/b6;

    iget-object v0, v0, Lc09/b6;->CG:Ljava/lang/Object;

    check-cast v0, Lk56/dh;

    invoke-static {v0, p2}, Lk56/q;->BK(Lk56/dh;Landroid/view/KeyEvent;)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    invoke-super {p0, p1, p2}, Landroid/app/Activity;->onKeyDown(ILandroid/view/KeyEvent;)Z

    move-result v0

    if-eqz v0, :cond_2

    :cond_1
    const/4 v0, 0x1

    return v0

    :cond_2
    const/4 v0, 0x0

    return v0
.end method

.method public final onKeyShortcut(ILandroid/view/KeyEvent;)Z
    .locals 3

    iget-object v2, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CH:Lc09/b6;

    iget-object v0, v2, Lc09/b6;->CJ:Ljava/lang/Object;

    check-cast v0, Lk56/h5;

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v1

    invoke-virtual {v1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0, p2, v1}, Lk56/nk;->D(Lk56/h5;Landroid/view/KeyEvent;Landroid/view/View;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0}, Lcom/anthropic/claude/ui/composeactivity/b;->L()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, v2, Lc09/b6;->CH:Ljava/lang/Object;

    check-cast v0, Lk56/pt;

    invoke-static {v0, p2}, Lk56/q0;->G(Lk56/pt;Landroid/view/KeyEvent;)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    invoke-super {p0, p1, p2}, Landroid/app/Activity;->onKeyShortcut(ILandroid/view/KeyEvent;)Z

    move-result v0

    if-nez v0, :cond_1

    const/4 v0, 0x0

    return v0

    :cond_1
    const/4 v0, 0x1

    return v0
.end method

.method public final onKeyUp(ILandroid/view/KeyEvent;)Z
    .locals 1

    invoke-virtual {p0}, Lcom/anthropic/claude/ui/composeactivity/b;->L()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CH:Lc09/b6;

    iget-object v0, v0, Lc09/b6;->CG:Ljava/lang/Object;

    check-cast v0, Lk56/dh;

    invoke-static {v0, p2}, Lk56/q;->BK(Lk56/dh;Landroid/view/KeyEvent;)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    invoke-super {p0, p1, p2}, Landroid/app/Activity;->onKeyUp(ILandroid/view/KeyEvent;)Z

    move-result v0

    if-eqz v0, :cond_2

    :cond_1
    const/4 v0, 0x1

    return v0

    :cond_2
    const/4 v0, 0x0

    return v0
.end method

.method public onPause()V
    .locals 5

    iget-object v4, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CH:Lc09/b6;

    iget-object v3, v4, Lc09/b6;->CJ:Ljava/lang/Object;

    check-cast v3, Lk56/h5;

    sget-object v0, Lk56/h7;->B:Ljava/util/Set;

    const/4 v2, 0x0

    iput-object v2, v3, Lk56/h5;->C:Lp80/t;

    iput-object v2, v3, Lk56/h5;->H:Lp51/k;

    iput-object v2, v3, Lk56/h5;->L:Lp51/k;

    iput-object v2, v3, Lk56/h5;->N:Lp51/k;

    iget-object v0, v3, Lk56/h5;->F:Lk56/lx;

    iput-object v2, v0, Lk56/lx;->B:Li99/bb;

    iput-object v2, v0, Lk56/lx;->C:Li99/bb;

    iget-boolean v0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->K2:Z

    if-eqz v0, :cond_0

    iput-boolean v2, p0, Lcom/anthropic/claude/ui/composeactivity/b;->K2:Z

    iget-object v0, v4, Lc09/b6;->CK:Ljava/lang/Object;

    check-cast v0, Lk56/nm;

    iget-object v0, v0, Lk56/nm;->B:Lh9/cj;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    invoke-virtual {p0, v2}, Lcom/anthropic/claude/ui/composeactivity/b;->P(Z)V

    :cond_0
    invoke-super {p0}, Landroid/app/Activity;->onPause()V

    return-void
.end method

.method public final onProvideKeyboardShortcuts(Ljava/util/List;Landroid/view/Menu;I)V
    .locals 2

    invoke-super {p0, p1, p2, p3}, Landroid/app/Activity;->onProvideKeyboardShortcuts(Ljava/util/List;Landroid/view/Menu;I)V

    invoke-virtual {p0}, Lcom/anthropic/claude/ui/composeactivity/b;->L()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CH:Lc09/b6;

    iget-object v0, v0, Lc09/b6;->CH:Ljava/lang/Object;

    check-cast v0, Lk56/pt;

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v1

    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object p0

    invoke-virtual {v1, p0}, Landroid/content/pm/PackageItemInfo;->loadLabel(Landroid/content/pm/PackageManager;)Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0, v1}, Lk56/q0;->D(Lk56/pt;Ljava/lang/CharSequence;)Landroid/view/KeyboardShortcutGroup;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_0
    return-void
.end method

.method public final onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 1

    sget-object v0, Lk46/q;->B:Lp69/b;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    instance-of v0, v0, Lk46/l;

    if-nez v0, :cond_0

    invoke-super {p0, p1, p2, p3}, Lb6/s;->onRequestPermissionsResult(I[Ljava/lang/String;[I)V

    return-void

    :cond_0
    new-instance v0, Lcom/anthropic/claude/ui/composeactivity/AnotherPromptIsOpen;

    invoke-direct {v0}, Lcom/anthropic/claude/ui/composeactivity/AnotherPromptIsOpen;-><init>()V

    throw v0
.end method

.method public final onRestoreInstanceState(Landroid/os/Bundle;)V
    .locals 0

    invoke-virtual {p0, p1}, Lcom/anthropic/claude/ui/composeactivity/b;->R(Landroid/os/Bundle;)Landroid/os/Bundle;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-super {p0, p1}, Landroid/app/Activity;->onRestoreInstanceState(Landroid/os/Bundle;)V

    :cond_0
    return-void
.end method

.method public onResume()V
    .locals 3

    invoke-super {p0}, Landroid/app/Activity;->onResume()V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/4 v1, 0x0

    const/16 v2, 0x25

    if-lt v0, v2, :cond_0

    const/4 v1, 0x1

    :cond_0
    iput-boolean v1, p0, Lcom/anthropic/claude/ui/composeactivity/b;->K2:Z

    invoke-virtual {p0}, Lcom/anthropic/claude/ui/composeactivity/b;->H()V

    return-void
.end method

.method public onSaveInstanceState(Landroid/os/Bundle;)V
    .locals 3

    invoke-super {p0, p1}, Lb6/s;->onSaveInstanceState(Landroid/os/Bundle;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/ui/composeactivity/b;->K()V

    const-string v0, "com.anthropic.claude.ui.composeactivity.VERSION_CODE"

    const v1, 0x18e93bf

    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    iget-object v0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CF:Lz9/c7;

    invoke-virtual {v0}, Lz9/c7;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lk46/g;

    const/4 v2, 0x0

    iput-object v2, v1, Lk46/g;->C:Landroid/os/Bundle;

    invoke-virtual {p0}, Landroid/app/Activity;->isChangingConfigurations()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {v0}, Lz9/c7;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk46/g;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v0, v1}, Lj77/z;->B1(Landroid/os/Bundle;Lk46/g;Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public onStart()V
    .locals 2

    invoke-super {p0}, Landroid/app/Activity;->onStart()V

    iget-object p0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CH:Lc09/b6;

    iget-object v0, p0, Lc09/b6;->CL:Ljava/lang/Object;

    check-cast v0, Lk56/pg;

    iget-object v0, v0, Lk56/pg;->B:Lh9/cj;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public final onTopResumedActivityChanged(Z)V
    .locals 2

    invoke-super {p0, p1}, Landroid/app/Activity;->onTopResumedActivityChanged(Z)V

    if-eqz p1, :cond_0

    iget-boolean v0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->K2:Z

    if-eqz v0, :cond_0

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const-string v0, "in_front_from"

    const-string v1, "android"

    invoke-static {v1, v0}, Lg59/b1;->B(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_0
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->K2:Z

    iget-object v0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CH:Lc09/b6;

    iget-object v0, v0, Lc09/b6;->CK:Ljava/lang/Object;

    check-cast v0, Lk56/nm;

    iget-object v0, v0, Lk56/nm;->B:Lh9/cj;

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    invoke-virtual {p0, p1}, Lcom/anthropic/claude/ui/composeactivity/b;->P(Z)V

    return-void
.end method

.method public onWindowFocusChanged(Z)V
    .locals 4

    invoke-super {p0, p1}, Landroid/app/Activity;->onWindowFocusChanged(Z)V

    if-eqz p1, :cond_1

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x22

    if-lt v0, v1, :cond_1

    iget-object v3, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CK:Lk46/k;

    if-eqz v3, :cond_1

    iget-boolean v0, v3, Lk46/k;->JX:Z

    if-nez v0, :cond_0

    sget-wide v0, Lk46/k;->K4:J

    invoke-virtual {v3, v0, v1}, Lk46/k;->J(J)V

    :cond_0
    const/4 v0, 0x0

    iput-boolean v0, v3, Lk46/k;->JZ:Z

    iget-boolean v0, v3, Lk46/k;->K0:Z

    if-eqz v0, :cond_1

    iget-object v0, v3, Lk46/k;->CJ:Landroid/view/View;

    iget-object v1, v3, Lk46/k;->K1:Lk46/j;

    sget-wide v2, Lk46/k;->K6:J

    invoke-static {v2, v3}, Lp80/j;->P(J)J

    move-result-wide v2

    invoke-virtual {v0, v1, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_1
    invoke-virtual {p0}, Lcom/anthropic/claude/ui/composeactivity/b;->H()V

    return-void
.end method

.method public final reportFullyDrawn()V
    .locals 7

    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/View;->getOverlay()Landroid/view/ViewOverlay;

    move-result-object v1

    new-instance v3, Lp70/b2;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    new-instance v2, Lk46/h;

    new-instance v0, Lf04/bc_;

    invoke-direct {v0, v3, p0}, Lf04/bc_;-><init>(Lp70/b2;Lcom/anthropic/claude/ui/composeactivity/b;)V

    invoke-direct {v2, v0}, Lk46/h;-><init>(Lf04/bc_;)V

    invoke-virtual {v1, v2}, Landroid/view/ViewOverlay;->add(Landroid/graphics/drawable/Drawable;)V

    new-instance v6, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {v6, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v0, Lc08/b7;

    move-object v4, p0

    const/4 v5, 0x2

    invoke-direct/range {v0 .. v5}, Lc08/b7;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v6, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions;
    .locals 8

    const/4 v5, 0x0

    :try_start_0
    invoke-virtual {p1}, Landroid/view/DragEvent;->getClipData()Landroid/content/ClipData;

    move-result-object v4

    if-eqz v4, :cond_1

    invoke-static {p0}, Li3/b;->BR(Landroid/app/Activity;)Lg92/bl;

    move-result-object v3

    if-eqz v3, :cond_1

    iget-boolean v0, v3, Lg92/bl;->CN:Z

    if-eqz v0, :cond_0

    const/4 v3, 0x0

    :cond_0
    if-eqz v3, :cond_1

    invoke-virtual {v3, v4}, Lg92/bl;->D(Landroid/content/ClipData;)V

    :cond_1
    invoke-static {p0}, Li3/b;->BR(Landroid/app/Activity;)Lg92/bl;

    move-result-object v0

    const/4 v1, 0x1

    if-eqz v0, :cond_2

    iget-boolean v0, v0, Lg92/bl;->CM:Z

    if-eq v0, v1, :cond_4

    :cond_2
    invoke-super {p0, p1}, Landroid/app/Activity;->requestDragAndDropPermissions(Landroid/view/DragEvent;)Landroid/view/DragAndDropPermissions;

    move-result-object p1

    if-eqz p1, :cond_4

    invoke-static {p0}, Li3/b;->BR(Landroid/app/Activity;)Lg92/bl;

    move-result-object p0

    if-eqz p0, :cond_3

    iput-boolean v1, p0, Lg92/bl;->CP:Z
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_3
    return-object p1

    :cond_4
    return-object v5

    :catch_0
    move-exception v3

    const-string v0, "drop_grant_refused"

    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-static {v3}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "Android refused read permission for a content URI dropped from another app ("

    const-string v4, "); the drop is still delivered, without that permission"

    invoke-static {v2, v1, v4}, Ld54/ss;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    sget-object v1, Lg59/z;->CG:Lg59/z;

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/16 v7, 0xe8

    invoke-static/range {v0 .. v7}, Lf04/dp;->C8(Ljava/util/List;Lg59/z;Ljava/lang/String;Ljava/lang/Throwable;ZLjava/util/Map;Ljava/lang/Throwable;I)V

    return-object v5
.end method

.method public final setTaskDescription(Landroid/app/ActivityManager$TaskDescription;)V
    .locals 1

    iget-boolean v0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CM:Z

    if-eqz v0, :cond_0

    iput-object p1, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CN:Landroid/app/ActivityManager$TaskDescription;

    return-void

    :cond_0
    invoke-super {p0, p1}, Landroid/app/Activity;->setTaskDescription(Landroid/app/ActivityManager$TaskDescription;)V

    return-void
.end method

.method public startActivityForResult(Landroid/content/Intent;ILandroid/os/Bundle;)V
    .locals 6

    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    const-string v1, "android.intent.action.CREATE_DOCUMENT"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CP:Ljava/lang/Integer;

    :cond_0
    if-gez p2, :cond_1

    invoke-super {p0, p1, p2, p3}, Lb6/s;->startActivityForResult(Landroid/content/Intent;ILandroid/os/Bundle;)V

    return-void

    :cond_1
    new-instance v0, Ld37/k2;

    move-object v1, p0

    move-object v2, p1

    move v3, p2

    move-object v4, p3

    const/16 v5, 0x18

    invoke-direct/range {v0 .. v5}, Ld37/k2;-><init>(Ljava/lang/Object;Ljava/lang/Object;ILjava/lang/Object;B)V

    new-instance v1, Lk36/c;

    const/16 v2, 0xb

    invoke-direct {v1, v2}, Lk36/c;-><init>(B)V

    invoke-static {p0, v0, v1}, Lk46/q;->B(Landroid/app/Activity;Lp69/b;Lp69/g;)V

    return-void
.end method

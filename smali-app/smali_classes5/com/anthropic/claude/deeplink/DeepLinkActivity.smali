.class public Lcom/anthropic/claude/deeplink/DeepLinkActivity;
.super Lb6/s;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# static fields
.field public static final synthetic K1:I


# instance fields
.field public final CF:Lp51/h;

.field public final CG:Lp51/h;

.field public final CH:Lp51/h;

.field public final CJ:Lp51/h;

.field public final CK:Lp51/h;

.field public final CL:Lp51/h;

.field public final CM:Lp51/h;

.field public CN:Landroid/content/Intent;

.field public CP:Lp90/cx;

.field public final JX:Lp52/s;

.field public JZ:Li02/dl;

.field public K0:Z


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Lb6/s;-><init>()V

    new-instance v0, Lf24/d;

    const/16 v1, 0xe

    invoke-direct {v0, p0, v1}, Lf24/d;-><init>(Ljava/lang/Object;B)V

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->CF:Lp51/h;

    new-instance v0, Lf24/d;

    const/16 v2, 0xf

    invoke-direct {v0, p0, v2}, Lf24/d;-><init>(Ljava/lang/Object;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->CG:Lp51/h;

    new-instance v0, Lf24/d;

    const/16 v2, 0x10

    invoke-direct {v0, p0, v2}, Lf24/d;-><init>(Ljava/lang/Object;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->CH:Lp51/h;

    new-instance v0, Lf24/d;

    const/16 v2, 0x11

    invoke-direct {v0, p0, v2}, Lf24/d;-><init>(Ljava/lang/Object;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->CJ:Lp51/h;

    new-instance v0, Lf24/d;

    const/16 v2, 0x12

    invoke-direct {v0, p0, v2}, Lf24/d;-><init>(Ljava/lang/Object;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->CK:Lp51/h;

    new-instance v0, Lf24/d;

    const/16 v2, 0x13

    invoke-direct {v0, p0, v2}, Lf24/d;-><init>(Ljava/lang/Object;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->CL:Lp51/h;

    new-instance v0, Lf24/d;

    const/16 v2, 0x14

    invoke-direct {v0, p0, v2}, Lf24/d;-><init>(Ljava/lang/Object;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->CM:Lp51/h;

    new-instance v0, Lp52/s;

    invoke-direct {v0}, Lp52/s;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->JX:Lp52/s;

    return-void
.end method

.method public static B2(ILjava/lang/Exception;)V
    .locals 8

    sget-object v4, Lg31/j;->CG:Lg31/j;

    sget-object v3, Lg31/l;->B:Lc48/m;

    if-eqz v3, :cond_0

    invoke-virtual {v3, v4}, Lc48/m;->H(Lg31/k;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p0}, Lf88/g6;->F(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1}, Lf07/bb;->BN(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "Share forward failed ("

    const-string v5, "): "

    invoke-static {v2, v0, v5, v1}, Lj7/b;->V(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "Claude"

    invoke-virtual {v3, v4, v1, v0}, Lc48/m;->J(Lg31/k;Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    instance-of v3, p1, Ljava/lang/SecurityException;

    if-eqz v3, :cond_1

    const-string v0, "denied"

    goto :goto_0

    :cond_1
    const-string v0, "failed"

    :goto_0
    const-string v1, "deeplink_share_forward"

    invoke-static {p0}, Lf88/g6;->F(I)Ljava/lang/String;

    move-result-object v2

    filled-new-array {v1, v2, v0}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sget-object v1, Lg59/z;->CG:Lg59/z;

    if-eqz v3, :cond_2

    const-string v2, "Share dropped: no access to a shared URI"

    goto :goto_1

    :cond_2
    invoke-static {p1}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    const-string v2, "Share dropped: its forward failed: "

    invoke-virtual {v2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    :goto_1
    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/16 v7, 0xf8

    invoke-static/range {v0 .. v7}, Lf04/dp;->C8(Ljava/util/List;Lg59/z;Ljava/lang/String;Ljava/lang/Throwable;ZLjava/util/Map;Ljava/lang/Throwable;I)V

    return-void
.end method

.method public static B5(Landroid/net/Uri;)Ljava/lang/String;
    .locals 1

    sget-object v0, Lf52/b4;->JX:Lp93/cl;

    invoke-static {p0}, Lf04/fh;->BZ(Landroid/net/Uri;)Lf52/b4;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, v0, Lf52/b4;->C:Ljava/lang/String;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    invoke-virtual {p0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p0}, Lf08/b;->BP(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "state"

    invoke-static {p0, v0}, Lg65/m;->B5(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_1
    const/4 v0, 0x0

    return-object v0
.end method

.method public static L(Landroid/content/Intent;)Z
    .locals 4

    const-string v0, "android.intent.extra.STREAM"

    invoke-static {p0, v0}, Lg28/c;->R(Landroid/content/Intent;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_3

    invoke-virtual {p0}, Landroid/content/Intent;->getClipData()Landroid/content/ClipData;

    move-result-object p0

    const/4 v2, 0x0

    if-eqz p0, :cond_2

    invoke-virtual {p0}, Landroid/content/ClipData;->getItemCount()I

    move-result v0

    invoke-static {v2, v0}, Lp76/v;->X(II)Lp76/n;

    move-result-object v0

    instance-of v1, v0, Ljava/util/Collection;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_2

    :cond_0
    invoke-virtual {v0}, Lp76/l;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_1
    move-object v0, v3

    check-cast v0, Lp76/m;

    iget-boolean v0, v0, Lp76/m;->CH:Z

    if-eqz v0, :cond_2

    move-object v0, v3

    check-cast v0, Lp52/bh;

    invoke-virtual {v0}, Lp52/bh;->nextInt()I

    move-result v0

    invoke-virtual {p0, v0}, Landroid/content/ClipData;->getItemAt(I)Landroid/content/ClipData$Item;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/ClipData$Item;->getUri()Landroid/net/Uri;

    move-result-object v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_2
    return v2

    :cond_3
    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.method public static Q(Landroid/content/Intent;)V
    .locals 2

    const-string v0, "android.intent.action.SEND"

    invoke-virtual {p0, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    const-string v0, "android.intent.extra.STREAM"

    invoke-virtual {p0, v0}, Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V

    const-string v0, "android.intent.extra.SUBJECT"

    invoke-virtual {p0, v0}, Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V

    invoke-static {}, Li93/m;->T()Landroid/content/ClipData;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroid/content/Intent;->setClipData(Landroid/content/ClipData;)V

    invoke-virtual {p0}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v1

    :cond_0
    const-string v0, "content"

    invoke-static {v1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Landroid/content/Intent;->getType()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1

    const-string v0, "*/*"

    :cond_1
    const/4 v1, 0x0

    invoke-virtual {p0, v1, v0}, Landroid/content/Intent;->setDataAndType(Landroid/net/Uri;Ljava/lang/String;)Landroid/content/Intent;

    :cond_2
    const/4 v0, 0x3

    invoke-virtual {p0, v0}, Landroid/content/Intent;->removeFlags(I)V

    const-string v0, "com.anthropic.claude.intent.extra.SHARE_ATTACHMENT_DROPPED"

    const/4 v1, 0x1

    invoke-virtual {p0, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    return-void
.end method


# virtual methods
.method public final B0()Ljava/lang/String;
    .locals 1

    sget-object v0, Lg39/t;->B:Ljava/util/Set;

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "com.anthropic.claude.intent.extra.ORGANIZATION_ID"

    invoke-static {p0, v0}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lg39/t;->C(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final B1(Landroid/content/Intent;)V
    .locals 5

    invoke-static {p1}, Lg28/c;->V(Landroid/content/Intent;)Z

    move-result v0

    if-nez v0, :cond_6

    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    const-string v1, "android.intent.action.VIEW"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-virtual {p1}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    move-result-object v1

    :cond_0
    const-string v0, "com.anthropic.claude.deeplink.AppOnlyDeepLinkActivity"

    invoke-static {v1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    sget-object v0, Lg16/q;->C:Lg16/m;

    if-eqz v0, :cond_6

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v1, Lk54/bn;

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lk54/bn;

    if-eqz v4, :cond_6

    invoke-virtual {p1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v0

    if-eqz v0, :cond_6

    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_6

    const-string v0, "claude"

    const/4 v1, 0x1

    invoke-static {v3, v0, v1}, Lg65/m;->X(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Lh94/d9;->B:Ljava/util/List;

    invoke-static {v3}, Lh94/d9;->J(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_1
    const-string v0, "https"

    invoke-static {v3, v0, v1}, Lg65/m;->X(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_2

    const-string v0, "http"

    invoke-static {v3, v0, v1}, Lg65/m;->X(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_6

    :cond_2
    invoke-static {v3}, Lf04/fx;->BV(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_6

    new-instance v1, Lg65/m;

    invoke-direct {v1, v3}, Lg65/m;-><init>(Ljava/lang/String;)V

    invoke-static {v3}, Lg28/n;->K(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_3

    const/4 v1, 0x0

    :cond_3
    const/4 v0, 0x0

    if-eqz v1, :cond_4

    iget-object v0, v1, Lg65/m;->B:Ljava/lang/String;

    :cond_4
    :goto_0
    if-nez v0, :cond_5

    const/4 v0, 0x0

    :cond_5
    new-instance v1, Lf92/gt;

    const/16 v2, 0x1a

    invoke-direct {v1, p0, p1, v2}, Lf92/gt;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v4, v0, v1}, Lk54/bn;->B(Ljava/lang/String;Lp69/b;)V

    :cond_6
    return-void
.end method

.method public B3(Landroid/content/Intent;Lh94/d4;)V
    .locals 9

    :try_start_0
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v3

    sget-object v0, Lh94/cv;->B:Ljava/util/Set;

    check-cast v0, Ljava/lang/Iterable;

    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lp52/b2;->BQ(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v0

    const/4 v4, 0x0

    const/4 v5, 0x0

    if-nez v0, :cond_2

    instance-of v0, v3, Ljava/lang/SecurityException;

    if-eqz v0, :cond_1

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x24

    if-lt v0, v1, :cond_1

    invoke-static {p1}, Lh94/b;->D(Landroid/content/Intent;)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "from_app_only_entry"

    goto :goto_0

    :cond_0
    const-string v0, "from_exported_entry"

    :goto_0
    const-string v1, "deeplink_forward_refused"

    filled-new-array {v1, v0}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sget-object v1, Lg59/z;->CG:Lg59/z;

    const-string v2, "Android refused to pass a link or tap on to MainActivity. Only its action and address go on, so the app may not open what was tapped"

    const/4 v6, 0x0

    const/16 v7, 0xe8

    invoke-static/range {v0 .. v7}, Lf04/dp;->C8(Ljava/util/List;Lg59/z;Ljava/lang/String;Ljava/lang/Throwable;ZLjava/util/Map;Ljava/lang/Throwable;I)V

    new-instance v3, Landroid/content/Intent;

    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object p1

    const-class v1, Lcom/anthropic/claude/mainactivity/MainActivity;

    invoke-direct {v3, v0, p1, p0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;Landroid/content/Context;Ljava/lang/Class;)V

    const/high16 v0, 0x34000000

    invoke-virtual {v3, v0}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    sget-object v0, Lh94/d4;->CF:Lh94/d4;

    invoke-static {v3, v0}, Lh94/b;->G(Landroid/content/Intent;Lh94/d4;)Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    return-void

    :cond_1
    throw v3

    :cond_2
    const/4 v1, 0x1

    invoke-static {v1, v3}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->B2(ILjava/lang/Exception;)V

    instance-of v3, v3, Ljava/lang/SecurityException;

    invoke-static {p1}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->L(Landroid/content/Intent;)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {p1}, Landroid/content/Intent;->getType()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-static {v0}, Li93/c4;->BK(Ljava/lang/String;)Z

    move-result v0

    const/4 v6, 0x1

    if-eq v0, v1, :cond_4

    :cond_3
    const/4 v6, 0x0

    :cond_4
    const v1, 0x7f1413db

    if-eqz v6, :cond_5

    const v1, 0x7f1413d6

    :cond_5
    if-eqz v3, :cond_9

    invoke-virtual {p1}, Landroid/content/Intent;->getType()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_7

    invoke-virtual {p1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v0

    const/4 v2, 0x0

    if-eqz v0, :cond_6

    invoke-virtual {v0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v2

    :cond_6
    const-string v0, "content"

    invoke-static {v2, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9

    :cond_7
    invoke-static {p1}, Li93/m;->BZ(Landroid/content/Intent;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_9

    sget-object v0, Lg16/q;->C:Lg16/m;

    const/4 v3, 0x0

    if-eqz v0, :cond_8

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v2, Lg21/t;

    invoke-virtual {v0, v2, v4}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg21/t;

    if-eqz v0, :cond_8

    new-instance v3, Lh75/bs;

    invoke-direct {v3, v0}, Lh75/bs;-><init>(Lg21/t;)V

    :cond_8
    const/4 v7, 0x1

    if-eqz v3, :cond_a

    iget-object v0, v3, Lh75/bs;->B:Lg21/t;

    sget-object v2, Lj63/cf;->C:Lj63/cf;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lj63/cf;->P()Lg21/h;

    move-result-object v2

    invoke-static {v0, v2}, Lg21/p;->N(Lg21/r;Lg21/n;)Z

    move-result v0

    if-nez v0, :cond_a

    :cond_9
    const/4 v7, 0x0

    :cond_a
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    const-string v2, "android.intent.action.SEND"

    invoke-static {v0, v2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    invoke-static {p1}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->L(Landroid/content/Intent;)Z

    move-result v0

    if-eqz v0, :cond_c

    const-string v0, "android.intent.extra.TEXT"

    invoke-static {p1, v0}, Lg28/c;->F(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/CharSequence;

    move-result-object v0

    if-eqz v0, :cond_c

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v2, 0x6

    invoke-static {v0, v2}, Lj63/j;->D(Ljava/lang/String;I)Lj63/bc_;

    move-result-object v0

    iget-object v0, v0, Lj63/bc_;->JX:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_c

    if-nez v8, :cond_b

    if-eqz v7, :cond_c

    :cond_b
    :try_start_1
    invoke-static {p1}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->Q(Landroid/content/Intent;)V

    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    const/4 v0, 0x1

    goto :goto_1

    :catch_1
    move-exception v0

    const/4 v2, 0x2

    invoke-static {v2, v0}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->B2(ILjava/lang/Exception;)V

    :cond_c
    const/4 v0, 0x0

    :goto_1
    sget-object v3, Lg16/q;->C:Lg16/m;

    if-nez v0, :cond_d

    invoke-virtual {p0}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->P()Landroid/content/Intent;

    move-result-object v2

    invoke-virtual {p0, v2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    :cond_d
    if-eqz v0, :cond_f

    if-eqz v8, :cond_f

    if-eqz v7, :cond_10

    if-eqz v3, :cond_10

    invoke-virtual {v3}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v1, Lj63/bb;

    invoke-virtual {v0, v1, v4}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj63/bb;

    if-eqz v0, :cond_10

    iget-object v0, v0, Lj63/bb;->H:Lp92/k;

    if-eqz v6, :cond_e

    sget-object v1, Lj63/p;->CH:Lj63/p;

    goto :goto_2

    :cond_e
    sget-object v1, Lj63/v;->CH:Lj63/v;

    :goto_2
    invoke-interface {v0, v1}, Lp92/b2;->G(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    :cond_f
    if-eqz v3, :cond_10

    invoke-virtual {v3}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v2, Lk64/n;

    invoke-virtual {v0, v2, v4}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk64/n;

    if-eqz v0, :cond_10

    sget-object v3, Lk64/k;->CG:Lk64/k;

    const/4 v2, 0x0

    const/16 v6, 0x1a

    invoke-static/range {v0 .. v6}, Lj78/cf;->CK(Lk64/n;ILjava/util/List;Lk64/k;Lk64/l;ZI)V

    :cond_10
    :goto_3
    return-void
.end method

.method public final B4()V
    .locals 3

    iget-object v2, p0, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->CN:Landroid/content/Intent;

    if-nez v2, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->CN:Landroid/content/Intent;

    invoke-static {v2}, Lh94/b;->D(Landroid/content/Intent;)Z

    move-result v0

    if-nez v0, :cond_3

    invoke-static {v2}, Lh94/b;->D(Landroid/content/Intent;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {v2}, Lh94/cv;->B(Landroid/content/Intent;)Z

    move-result v0

    goto :goto_0

    :cond_1
    invoke-static {v2}, Lh94/b;->K(Landroid/content/Intent;)Lh94/ct;

    move-result-object v1

    const/4 v0, 0x1

    if-nez v1, :cond_2

    const/4 v0, 0x0

    :cond_2
    :goto_0
    if-eqz v0, :cond_3

    invoke-static {p0}, Lh94/b;->N(Landroid/app/Activity;)Lh94/d4;

    move-result-object v0

    goto :goto_1

    :cond_3
    sget-object v0, Lh94/d4;->CF:Lh94/d4;

    :goto_1
    invoke-virtual {p0, v2, v0}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->B6(Landroid/content/Intent;Lh94/d4;)V

    return-void
.end method

.method public final B6(Landroid/content/Intent;Lh94/d4;)V
    .locals 6

    invoke-static {p1, p2}, Lh94/b;->G(Landroid/content/Intent;Lh94/d4;)Landroid/content/Intent;

    move-result-object p1

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_2

    invoke-static {p1}, Lh94/b;->D(Landroid/content/Intent;)Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object v0, Lg16/q;->C:Lg16/m;

    if-eqz v0, :cond_2

    :try_start_0
    invoke-static {p1}, Lf89/p;->CB(Landroid/content/Intent;)Lh56/d;

    move-result-object v3

    if-eqz v3, :cond_2

    iget-object v0, p0, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->CG:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld54/km;

    check-cast v0, Ld54/bl8;

    invoke-virtual {v0, v3}, Ld54/bl8;->B(Lh56/d;)Lg74/b1;

    move-result-object v0

    if-eqz v0, :cond_2

    iget v5, v0, Lg74/b1;->B:I

    invoke-static {p0}, Lg28/c;->B(Landroid/content/Context;)Lp78/r;

    move-result-object v0

    invoke-static {v0}, Lp78/t;->CB(Lp78/r;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x2

    if-lt v1, v2, :cond_2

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

    check-cast v0, Lp51/k;

    iget-object v0, v0, Lp51/k;->CG:Ljava/lang/Object;

    check-cast v0, Landroid/app/ActivityManager$RecentTaskInfo;

    invoke-static {v0}, Lg28/c;->G(Landroid/app/ActivityManager$RecentTaskInfo;)I

    move-result v0

    if-ne v0, v5, :cond_0

    :cond_1
    check-cast v3, Lp51/k;

    if-eqz v3, :cond_2

    iget-object v0, v3, Lp51/k;->CF:Ljava/lang/Object;

    check-cast v0, Landroid/app/ActivityManager$AppTask;

    if-eqz v0, :cond_2

    const/4 v1, 0x0

    invoke-virtual {v0, p0, p1, v1}, Landroid/app/ActivityManager$AppTask;->startActivity(Landroid/content/Context;Landroid/content/Intent;Landroid/os/Bundle;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    instance-of v1, v0, Ljava/lang/NullPointerException;

    if-eqz v1, :cond_2

    check-cast v0, Ljava/lang/NullPointerException;

    invoke-static {v0}, Lj77/w;->B9(Ljava/lang/NullPointerException;)Z

    move-result v0

    if-nez v0, :cond_3

    :cond_2
    invoke-virtual {p0, p1, p2}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->B3(Landroid/content/Intent;Lh94/d4;)V

    :cond_3
    :goto_0
    return-void
.end method

.method public final B7(Landroid/net/Uri;Lg36/q;)Ljava/lang/Object;
    .locals 8

    iget-object v3, p2, Lg36/q;->CG:Ljava/lang/Object;

    iget-boolean v0, p2, Lg36/q;->CH:Z

    const/4 v5, 0x0

    if-eqz v0, :cond_0

    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v3

    goto :goto_1

    :cond_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    :try_start_1
    invoke-static {p1}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->B5(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_1

    const-string v3, ""

    :cond_1
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_3

    iget-object p0, p0, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->CJ:Lp51/h;

    invoke-interface {p0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lf52/b9;

    const/4 v0, 0x1

    iput-boolean v0, p2, Lg36/q;->CH:Z

    check-cast v4, Lf52/bb;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lf44/dp;

    const/4 v1, 0x4

    invoke-direct {v0, v4, p2, v1}, Lf44/dp;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v4, v3, v0}, Lf52/bb;->B(Ljava/lang/String;Lf44/dp;)Ljava/lang/Object;

    move-result-object v3
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    :try_start_2
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    if-nez v0, :cond_3

    const/4 v5, 0x1

    goto :goto_2

    :goto_1
    const-string v0, "deeplink_connector_callback_check"

    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-static {v3}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "Connector or GitHub callback kept in the app: could not check who started the sign-in ("

    const-string v4, ")"

    invoke-static {v2, v1, v4}, Ld54/ss;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    sget-object v1, Lg59/z;->CG:Lg59/z;

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/16 v7, 0xe8

    invoke-static/range {v0 .. v7}, Lf04/dp;->C8(Ljava/util/List;Lg59/z;Ljava/lang/String;Ljava/lang/Throwable;ZLjava/util/Map;Ljava/lang/Throwable;I)V

    :cond_3
    :goto_2
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :catch_1
    move-exception v0

    throw v0
.end method

.method public final B8()V
    .locals 5

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "com.anthropic.claude.intent.extra.QUICK_ACTION"

    invoke-static {v0, v1}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_0

    return-void

    :cond_0
    new-instance v3, Lp52/d;

    sget-object v0, Lc70/x1;->CM:Lp61/c;

    const/4 v1, 0x0

    invoke-direct {v3, v0, v1}, Lp52/d;-><init>(Ljava/lang/Object;B)V

    :cond_1
    invoke-virtual {v3}, Lp52/d;->hasNext()Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {v3}, Lp52/d;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v0, v2

    check-cast v0, Lc70/x1;

    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v4}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_2
    check-cast v2, Lc70/x1;

    if-nez v2, :cond_3

    sget-object v2, Lc70/x1;->CG:Lc70/x1;

    :cond_3
    invoke-virtual {p0}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->S()Lc68/b1;

    move-result-object p0

    new-instance v0, Lc70/x0;

    invoke-direct {v0, v2}, Lc70/x0;-><init>(Lc70/x1;)V

    invoke-static {p0, v0}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    return-void
.end method

.method public final H(Landroid/net/Uri;)Z
    .locals 5

    sget-object v0, Lg16/q;->C:Lg16/m;

    const/4 v2, 0x0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v1, Lk54/bc_;

    invoke-virtual {v0, v1, v2}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk54/bc_;

    if-eqz v0, :cond_3

    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0, v1}, Lk54/bd;->B(Lk54/bc_;Ljava/lang/String;)Z

    move-result v0

    const/4 v4, 0x1

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->R()V

    return v4

    :cond_0
    invoke-virtual {p1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lh94/d9;->H(Ljava/lang/String;)Z

    move-result v1

    const-string v3, "DeepLinkActivity"

    invoke-static {p0, v0, v3, v4, v1}, Lk54/g;->M(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;ZZ)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Lh94/d9;->B:Ljava/util/List;

    invoke-static {p1}, Lh94/d9;->N(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lh94/d9;->H(Ljava/lang/String;)Z

    move-result v0

    invoke-static {p0, v1, v3, v4, v0}, Lk54/g;->M(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;ZZ)Z

    move-result v0

    if-ne v0, v4, :cond_3

    :cond_1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->Z(Landroid/content/Intent;)Z

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {p0, v4}, Landroid/app/Activity;->moveTaskToBack(Z)Z

    :cond_2
    invoke-virtual {p0}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->R()V

    return v4

    :cond_3
    return v2
.end method

.method public final K(ZLp69/b;)V
    .locals 8

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    const-string v1, "android.intent.action.VIEW"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-interface {p2}, Lp69/b;->invoke()Ljava/lang/Object;

    return-void

    :cond_0
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v0

    if-eqz v0, :cond_e

    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v3

    invoke-virtual {v3}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lg28/n;->K(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1

    const/4 v3, 0x0

    :cond_1
    if-eqz v3, :cond_e

    invoke-virtual {v3}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v0

    const/4 v4, 0x0

    if-eqz v0, :cond_2

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_2
    const-string v0, "http"

    invoke-static {v4, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    const-string v0, "https"

    invoke-static {v4, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    invoke-interface {p2}, Lp69/b;->invoke()Ljava/lang/Object;

    return-void

    :cond_3
    invoke-virtual {v3}, Landroid/net/Uri;->getUserInfo()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_5

    invoke-virtual {v3}, Landroid/net/Uri;->getEncodedPath()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_4

    const-string v0, ""

    :cond_4
    invoke-static {v0}, Lg28/n;->B(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :cond_5
    if-nez v1, :cond_6

    invoke-interface {p2}, Lp69/b;->invoke()Ljava/lang/Object;

    return-void

    :cond_6
    invoke-virtual {v3}, Landroid/net/Uri;->getFragment()Ljava/lang/String;

    move-result-object v0

    const-string v1, "no_universal_links"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v4, 0x0

    const/4 v5, 0x1

    const/4 v6, 0x2

    const/16 v7, 0x1d

    if-eqz v0, :cond_b

    invoke-virtual {p0, v3}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->H(Landroid/net/Uri;)Z

    move-result v0

    if-nez v0, :cond_a

    invoke-static {v3}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->B5(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_7

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_8

    :cond_7
    const/4 v1, 0x1

    :cond_8
    if-nez v1, :cond_9

    new-instance v0, Lg81/f;

    invoke-direct {v0, p0, p2, v4}, Lg81/f;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {p0}, Lz9/c0;->G(Lz9/b4;)Lz9/z;

    move-result-object v1

    new-instance v2, Lf41/kp;

    invoke-direct {v2, p0, v3, v0, v7}, Lf41/kp;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v1, v4, v6, v2, v5}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->CP:Lp90/cx;

    invoke-virtual {v0}, Lp90/cm;->C4()Z

    return-void

    :cond_9
    invoke-interface {p2}, Lp69/b;->invoke()Ljava/lang/Object;

    :cond_a
    return-void

    :cond_b
    if-eqz p1, :cond_d

    invoke-virtual {v3}, Landroid/net/Uri;->getFragment()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_d

    invoke-static {v3}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->B5(Landroid/net/Uri;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    if-eqz v0, :cond_c

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-eqz v0, :cond_c

    const/4 v1, 0x0

    :cond_c
    if-nez v1, :cond_d

    new-instance v0, Lf84/dm;

    const/16 v1, 0x1c

    invoke-direct {v0, p2, p0, v3, v1}, Lf84/dm;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {p0}, Lz9/c0;->G(Lz9/b4;)Lz9/z;

    move-result-object v1

    new-instance v2, Lf41/kp;

    invoke-direct {v2, p0, v3, v0, v7}, Lf41/kp;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v1, v4, v6, v2, v5}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->CP:Lp90/cx;

    invoke-virtual {v0}, Lp90/cm;->C4()Z

    return-void

    :cond_d
    invoke-interface {p2}, Lp69/b;->invoke()Ljava/lang/Object;

    return-void

    :cond_e
    invoke-interface {p2}, Lp69/b;->invoke()Ljava/lang/Object;

    return-void
.end method

.method public final M()Landroid/content/Intent;
    .locals 8

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lg28/c;->S(Landroid/content/Intent;)V

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "com.anthropic.claude.intent.extra.KEPT_TITLE"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v4, Landroid/content/ComponentName;

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    move-result-object v1

    :cond_0
    const-string v0, "com.anthropic.claude.deeplink.AppOnlyDeepLinkActivity"

    invoke-static {v1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "com.anthropic.claude.mainactivity.AppOnlyMainActivity"

    goto :goto_0

    :cond_1
    const-class v0, Lcom/anthropic/claude/mainactivity/MainActivity;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    :goto_0
    invoke-direct {v4, p0, v0}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    invoke-static {v3, v4}, Lg04/b;->BB(Landroid/content/Intent;Landroid/content/ComponentName;)Landroid/content/Intent;

    move-result-object v0

    iget-object v2, p0, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->JZ:Li02/dl;

    sget-object v1, Lg16/q;->C:Lg16/m;

    const/4 v4, 0x0

    const/4 v5, 0x0

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Lg16/m;->J()Lg16/b2;

    move-result-object v1

    const-class v3, Lg21/t;

    invoke-virtual {v1, v3, v4}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lg21/t;

    if-eqz v1, :cond_2

    new-instance v4, Lh75/bs;

    invoke-direct {v4, v1}, Lh75/bs;-><init>(Lg21/t;)V

    :cond_2
    if-eqz v2, :cond_8

    if-eqz v4, :cond_3

    iget-object v1, v4, Lh75/bs;->B:Lg21/t;

    sget-object v3, Lj63/cf;->C:Lj63/cf;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lj63/cf;->N()Lg21/h;

    move-result-object v3

    invoke-static {v1, v3}, Lg21/p;->N(Lg21/r;Lg21/n;)Z

    move-result v1

    if-eqz v1, :cond_8

    :cond_3
    sget-object v1, Lg16/q;->C:Lg16/m;

    if-eqz v1, :cond_7

    invoke-virtual {v1}, Lg16/m;->J()Lg16/b2;

    move-result-object v1

    const-class v3, Lj69/l;

    invoke-virtual {v1, v3, v5}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_6

    iget-object v1, p0, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->CK:Lp51/h;

    invoke-interface {v1}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lj69/k;

    if-eqz v4, :cond_4

    iget-object v1, v4, Lh75/bs;->B:Lg21/t;

    sget-object v4, Lj63/cf;->C:Lj63/cf;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lj63/cf;->L()Lg21/h;

    move-result-object v4

    invoke-static {v1, v4}, Lg21/p;->N(Lg21/r;Lg21/n;)Z

    move-result v1

    const/4 v4, 0x1

    if-eqz v1, :cond_5

    :cond_4
    const/4 v4, 0x0

    :cond_5
    xor-int/lit8 v7, v4, 0x1

    const-string v4, "deeplink_share_refused"

    move-object v1, p0

    const/4 v5, 0x1

    const/4 v6, 0x0

    invoke-static/range {v0 .. v7}, Li93/m;->B6(Landroid/content/Intent;Lb6/s;Li02/dl;Lj69/k;Ljava/lang/String;ZZZ)V

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x22

    if-ne v1, v2, :cond_8

    const-string v1, "com.anthropic.claude.intent.extra.WAITS_FOR_SEND"

    invoke-static {v0, v1}, Lg28/c;->R(Landroid/content/Intent;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_8

    new-instance v1, Landroid/content/ComponentName;

    const-string v2, "com.anthropic.claude.mainactivity.AppOnlyCheckedShare"

    invoke-direct {v1, p0, v2}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    return-object v0

    :cond_6
    invoke-static {}, Lo80/k;->T()V

    return-object v5

    :cond_7
    new-instance v0, Lcom/anthropic/claude/core/di/DiException;

    const-string v1, "No global Di: call startDi { } first"

    invoke-direct {v0, v1, v5}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :cond_8
    return-object v0
.end method

.method public final N(Li02/dl;)Landroid/content/Intent;
    .locals 27

    .line 1
    sget-object v12, Lg81/j;->JX:Lg81/j;

    .line 2
    .line 3
    sget-object v13, Lg81/j;->JZ:Lg81/j;

    .line 4
    .line 5
    sget-object v26, Lg81/j;->K0:Lg81/j;

    .line 6
    .line 7
    sget-object v15, Lg81/j;->CP:Lg81/j;

    .line 8
    .line 9
    sget-object v16, Lg81/j;->CN:Lg81/j;

    .line 10
    .line 11
    sget-object v17, Lg81/j;->CM:Lg81/j;

    .line 12
    .line 13
    sget-object v18, Lg81/j;->CL:Lg81/j;

    .line 14
    .line 15
    sget-object v10, Lg81/j;->CK:Lg81/j;

    .line 16
    .line 17
    sget-object v19, Lg81/j;->CJ:Lg81/j;

    .line 18
    .line 19
    sget-object v20, Lg81/j;->CH:Lg81/j;

    .line 20
    .line 21
    sget-object v21, Lg81/j;->CG:Lg81/j;

    .line 22
    .line 23
    sget-object v22, Lg81/j;->CF:Lg81/j;

    .line 24
    .line 25
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->P()Landroid/content/Intent;

    .line 26
    .line 27
    .line 28
    move-result-object v25

    .line 29
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {v0}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    move-object/from16 v8, v22

    .line 38
    .line 39
    move-object/from16 v9, p0

    .line 40
    .line 41
    const/4 v11, 0x0

    .line 42
    const/4 v14, 0x1

    .line 43
    if-eqz v3, :cond_8

    .line 44
    .line 45
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 46
    .line 47
    move-object/from16 v8, v21

    .line 48
    .line 49
    const/16 v1, 0x23

    .line 50
    .line 51
    if-lt v0, v1, :cond_8

    .line 52
    .line 53
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    invoke-virtual {v0}, Landroid/content/Intent;->getFlags()I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    and-int/2addr v0, v14

    .line 62
    move-object/from16 v8, v20

    .line 63
    .line 64
    if-eqz v0, :cond_8

    .line 65
    .line 66
    invoke-virtual {v3}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    const-string v1, "content"

    .line 71
    .line 72
    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    move-object/from16 v8, v19

    .line 77
    .line 78
    if-eqz v0, :cond_8

    .line 79
    .line 80
    :try_start_0
    invoke-virtual/range {p1 .. p1}, Li02/dl;->BZ()Z

    .line 81
    .line 82
    .line 83
    move-result v0

    .line 84
    if-eqz v0, :cond_0

    .line 85
    .line 86
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-virtual {v0}, Landroid/content/Intent;->getFlags()I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    const/high16 v1, 0x3000000

    .line 95
    .line 96
    and-int/2addr v0, v1

    .line 97
    move-object v8, v10

    .line 98
    if-ne v0, v1, :cond_8

    .line 99
    .line 100
    :cond_0
    invoke-static {v3}, Lf07/bv;->BS(Landroid/net/Uri;)Lg72/p;

    .line 101
    .line 102
    .line 103
    move-result-object v4

    .line 104
    move-object/from16 v8, v18

    .line 105
    .line 106
    if-eqz v4, :cond_8

    .line 107
    .line 108
    invoke-virtual {v4}, Lg72/p;->C()Z

    .line 109
    .line 110
    .line 111
    move-result v23

    .line 112
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    iget-object v1, v4, Lg72/p;->B:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_3

    .line 117
    .line 118
    :try_start_1
    invoke-virtual {v0, v1, v11}, Landroid/content/pm/PackageManager;->resolveContentProvider(Ljava/lang/String;I)Landroid/content/pm/ProviderInfo;

    .line 119
    .line 120
    .line 121
    move-result-object v4

    .line 122
    if-nez v4, :cond_1

    .line 123
    .line 124
    move-object/from16 v8, v17

    .line 125
    .line 126
    if-eqz v23, :cond_8

    .line 127
    .line 128
    :cond_1
    const/4 v0, 0x0

    .line 129
    if-eqz v4, :cond_2

    .line 130
    .line 131
    iget-object v0, v4, Landroid/content/pm/ProviderInfo;->packageName:Ljava/lang/String;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 132
    .line 133
    goto :goto_0

    .line 134
    :catch_0
    move-exception v0

    .line 135
    goto :goto_1

    .line 136
    :cond_2
    :goto_0
    :try_start_2
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    move-object/from16 v8, v16

    .line 145
    .line 146
    if-nez v0, :cond_8

    .line 147
    .line 148
    if-eqz v4, :cond_3

    .line 149
    .line 150
    invoke-static {v9, v4, v3}, Li93/m;->B9(Lb6/s;Landroid/content/pm/ProviderInfo;Landroid/net/Uri;)Z

    .line 151
    .line 152
    .line 153
    move-result v0

    .line 154
    move-object v8, v15

    .line 155
    if-eqz v0, :cond_8

    .line 156
    .line 157
    :cond_3
    if-nez v23, :cond_4

    .line 158
    .line 159
    if-eqz v4, :cond_4

    .line 160
    .line 161
    invoke-static {v4}, Lg42/bb;->W(Landroid/content/pm/ProviderInfo;)Z

    .line 162
    .line 163
    .line 164
    move-result v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 165
    const/4 v4, 0x1

    .line 166
    if-eq v0, v14, :cond_5

    .line 167
    .line 168
    :cond_4
    const/4 v4, 0x0

    .line 169
    :cond_5
    move-object/from16 v0, p1

    .line 170
    .line 171
    :try_start_3
    iget-object v0, v0, Li02/dl;->CF:Ljava/lang/Object;

    .line 172
    .line 173
    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 174
    .line 175
    .line 176
    invoke-static {v0}, Lj32/p;->F(Ljava/lang/Object;)Landroid/app/ComponentCaller;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    invoke-static {v0, v3}, Lj32/p;->B(Landroid/app/ComponentCaller;Landroid/net/Uri;)I

    .line 181
    .line 182
    .line 183
    move-result v0
    :try_end_3
    .catch Ljava/lang/SecurityException; {:try_start_3 .. :try_end_3} :catch_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 184
    if-nez v0, :cond_6

    .line 185
    .line 186
    :try_start_4
    new-instance v8, Lg81/l;

    .line 187
    .line 188
    invoke-direct {v8, v3}, Lg81/m;-><init>(Landroid/net/Uri;)V

    .line 189
    .line 190
    .line 191
    goto :goto_2

    .line 192
    :cond_6
    move-object/from16 v8, v26

    .line 193
    .line 194
    if-eqz v4, :cond_8

    .line 195
    .line 196
    iget-object v0, v9, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->CK:Lp51/h;

    .line 197
    .line 198
    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    check-cast v0, Lj69/k;

    .line 203
    .line 204
    check-cast v0, Lj69/b;

    .line 205
    .line 206
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 207
    .line 208
    .line 209
    invoke-static {}, Landroid/os/Process;->myPid()I

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    invoke-static {}, Landroid/os/Process;->myUid()I

    .line 214
    .line 215
    .line 216
    move-result v1

    .line 217
    invoke-virtual {v9, v3, v0, v1, v14}, Landroid/content/Context;->checkUriPermission(Landroid/net/Uri;III)I

    .line 218
    .line 219
    .line 220
    move-result v0

    .line 221
    const/4 v1, 0x1

    .line 222
    if-eqz v0, :cond_7

    .line 223
    .line 224
    const/4 v1, 0x0

    .line 225
    :cond_7
    if-eqz v1, :cond_8

    .line 226
    .line 227
    new-instance v8, Lg81/k;

    .line 228
    .line 229
    invoke-direct {v8, v3}, Lg81/m;-><init>(Landroid/net/Uri;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 230
    .line 231
    .line 232
    goto :goto_2

    .line 233
    :catch_1
    move-object v8, v13

    .line 234
    goto :goto_2

    .line 235
    :catch_2
    move-object v8, v12

    .line 236
    goto :goto_2

    .line 237
    :catch_3
    move-exception v0

    .line 238
    :goto_1
    new-instance v8, Lg81/h;

    .line 239
    .line 240
    invoke-direct {v8, v0}, Lg81/h;-><init>(Ljava/lang/Exception;)V

    .line 241
    .line 242
    .line 243
    :cond_8
    :goto_2
    instance-of v0, v8, Lg81/l;

    .line 244
    .line 245
    if-eqz v0, :cond_9

    .line 246
    .line 247
    const-string v6, "passed"

    .line 248
    .line 249
    goto :goto_3

    .line 250
    :cond_9
    instance-of v0, v8, Lg81/k;

    .line 251
    .line 252
    if-eqz v0, :cond_a

    .line 253
    .line 254
    const-string v6, "passed_by_held_grant"

    .line 255
    .line 256
    goto :goto_3

    .line 257
    :cond_a
    instance-of v0, v8, Lg81/j;

    .line 258
    .line 259
    if-eqz v0, :cond_b

    .line 260
    .line 261
    move-object v0, v8

    .line 262
    check-cast v0, Lg81/j;

    .line 263
    .line 264
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 265
    .line 266
    .line 267
    move-result-object v0

    .line 268
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 269
    .line 270
    invoke-virtual {v0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 271
    .line 272
    .line 273
    move-result-object v6

    .line 274
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 275
    .line 276
    .line 277
    goto :goto_3

    .line 278
    :cond_b
    const-string v6, "check_threw"

    .line 279
    .line 280
    :goto_3
    instance-of v0, v8, Lg81/h;

    .line 281
    .line 282
    move/from16 v23, v0

    .line 283
    .line 284
    const/4 v0, 0x0

    .line 285
    if-eqz v23, :cond_c

    .line 286
    .line 287
    move-object v0, v8

    .line 288
    check-cast v0, Lg81/h;

    .line 289
    .line 290
    :cond_c
    const/4 v3, 0x0

    .line 291
    if-eqz v0, :cond_d

    .line 292
    .line 293
    iget-object v3, v0, Lg81/h;->B:Ljava/lang/Exception;

    .line 294
    .line 295
    :cond_d
    move-object v7, v6

    .line 296
    if-eqz v3, :cond_e

    .line 297
    .line 298
    invoke-static {v3}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    const-string v1, "; "

    .line 303
    .line 304
    invoke-static {v6, v1, v0}, Ld54/ss;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v7

    .line 308
    :cond_e
    sget-object v5, Lg31/d;->CG:Lg31/d;

    .line 309
    .line 310
    sget-object v4, Lg31/l;->B:Lc48/m;

    .line 311
    .line 312
    if-eqz v4, :cond_f

    .line 313
    .line 314
    invoke-virtual {v4, v5}, Lc48/m;->H(Lg31/k;)Z

    .line 315
    .line 316
    .line 317
    move-result v0

    .line 318
    if-eqz v0, :cond_f

    .line 319
    .line 320
    const-string v0, "Open with: "

    .line 321
    .line 322
    invoke-virtual {v0, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 323
    .line 324
    .line 325
    move-result-object v0

    .line 326
    const-string v1, "Claude"

    .line 327
    .line 328
    invoke-virtual {v4, v5, v1, v0}, Lc48/m;->J(Lg31/k;Ljava/lang/String;Ljava/lang/String;)V

    .line 329
    .line 330
    .line 331
    :cond_f
    instance-of v0, v8, Lg81/m;

    .line 332
    .line 333
    move/from16 v24, v0

    .line 334
    .line 335
    const/4 v0, 0x0

    .line 336
    if-eqz v24, :cond_10

    .line 337
    .line 338
    move-object v0, v8

    .line 339
    check-cast v0, Lg81/m;

    .line 340
    .line 341
    :cond_10
    const/4 v4, 0x0

    .line 342
    if-eqz v0, :cond_11

    .line 343
    .line 344
    iget-object v4, v0, Lg81/m;->B:Landroid/net/Uri;

    .line 345
    .line 346
    :cond_11
    if-nez v4, :cond_1e

    .line 347
    .line 348
    const/4 v4, 0x0

    .line 349
    const/4 v5, 0x0

    .line 350
    if-ne v8, v10, :cond_1a

    .line 351
    .line 352
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 353
    .line 354
    .line 355
    move-result-object v0

    .line 356
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 357
    .line 358
    .line 359
    const-string v1, "com.anthropic.claude.intent.extra.FILE_EXTENSION_GROUP"

    .line 360
    .line 361
    invoke-static {v0, v1}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    .line 362
    .line 363
    .line 364
    move-result-object v6

    .line 365
    sget-object v0, Lc70/pm;->JZ:Lp61/c;

    .line 366
    .line 367
    invoke-virtual {v0}, Lp52/h;->iterator()Ljava/util/Iterator;

    .line 368
    .line 369
    .line 370
    move-result-object v16

    .line 371
    :cond_12
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 372
    .line 373
    .line 374
    move-result v0

    .line 375
    const/4 v3, 0x0

    .line 376
    if-eqz v0, :cond_13

    .line 377
    .line 378
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 379
    .line 380
    .line 381
    move-result-object v3

    .line 382
    move-object v0, v3

    .line 383
    check-cast v0, Lc70/pm;

    .line 384
    .line 385
    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 386
    .line 387
    .line 388
    move-result-object v0

    .line 389
    invoke-static {v0, v6}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 390
    .line 391
    .line 392
    move-result v0

    .line 393
    if-eqz v0, :cond_12

    .line 394
    .line 395
    :cond_13
    check-cast v3, Lc70/pm;

    .line 396
    .line 397
    const/4 v0, 0x0

    .line 398
    if-eqz v3, :cond_14

    .line 399
    .line 400
    new-instance v0, Lc70/n;

    .line 401
    .line 402
    const/4 v1, 0x7

    .line 403
    invoke-direct {v0, v3, v1}, Lc70/n;-><init>(Ljava/lang/Enum;B)V

    .line 404
    .line 405
    .line 406
    :cond_14
    if-eqz v0, :cond_15

    .line 407
    .line 408
    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->S()Lc68/b1;

    .line 409
    .line 410
    .line 411
    move-result-object v1

    .line 412
    invoke-static {v1, v0}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    .line 413
    .line 414
    .line 415
    :cond_15
    iget-object v0, v9, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->CM:Lp51/h;

    .line 416
    .line 417
    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    .line 418
    .line 419
    .line 420
    move-result-object v0

    .line 421
    check-cast v0, Lh34/fp;

    .line 422
    .line 423
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 424
    .line 425
    .line 426
    move-result-object v1

    .line 427
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 428
    .line 429
    .line 430
    const-string v2, "com.anthropic.claude.intent.extra.HAND_OFF_ID"

    .line 431
    .line 432
    invoke-static {v1, v2}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    .line 433
    .line 434
    .line 435
    move-result-object v1

    .line 436
    iget-object v6, v0, Lh34/fp;->B:Ljava/util/concurrent/atomic/AtomicReference;

    .line 437
    .line 438
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 439
    .line 440
    .line 441
    move-result-object v3

    .line 442
    check-cast v3, Lh34/fn;

    .line 443
    .line 444
    if-eqz v3, :cond_19

    .line 445
    .line 446
    iget-object v0, v3, Lh34/fn;->B:Ljava/lang/String;

    .line 447
    .line 448
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 449
    .line 450
    .line 451
    move-result v0

    .line 452
    if-nez v0, :cond_16

    .line 453
    .line 454
    const/4 v3, 0x0

    .line 455
    :cond_16
    if-eqz v3, :cond_19

    .line 456
    .line 457
    :cond_17
    invoke-virtual {v6, v3, v11}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 458
    .line 459
    .line 460
    move-result v0

    .line 461
    if-eqz v0, :cond_18

    .line 462
    .line 463
    iget-object v0, v3, Lh34/fn;->C:Lf44/kk;

    .line 464
    .line 465
    invoke-virtual {v0}, Lf44/kk;->invoke()Ljava/lang/Object;

    .line 466
    .line 467
    .line 468
    return-object v25

    .line 469
    :cond_18
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 470
    .line 471
    .line 472
    move-result-object v0

    .line 473
    if-eq v0, v3, :cond_17

    .line 474
    .line 475
    :cond_19
    const v1, 0x7f14184c    # 1.968519E38f

    .line 476
    .line 477
    .line 478
    goto :goto_4

    .line 479
    :cond_1a
    const-string v0, "deeplink_open_with_refused"

    .line 480
    .line 481
    filled-new-array {v0, v6}, [Ljava/lang/String;

    .line 482
    .line 483
    .line 484
    move-result-object v0

    .line 485
    invoke-static {v0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    .line 486
    .line 487
    .line 488
    move-result-object v0

    .line 489
    sget-object v1, Lg59/z;->CG:Lg59/z;

    .line 490
    .line 491
    const-string v2, "Open with Claude refused a file (check: "

    .line 492
    .line 493
    const-string v6, ")"

    .line 494
    .line 495
    invoke-static {v2, v7, v6}, Ld54/ss;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 496
    .line 497
    .line 498
    move-result-object v2

    .line 499
    const/4 v6, 0x0

    .line 500
    const/16 v7, 0xe8

    .line 501
    .line 502
    invoke-static/range {v0 .. v7}, Lf04/dp;->C8(Ljava/util/List;Lg59/z;Ljava/lang/String;Ljava/lang/Throwable;ZLjava/util/Map;Ljava/lang/Throwable;I)V

    .line 503
    .line 504
    .line 505
    move-object/from16 v0, v22

    .line 506
    .line 507
    if-eq v8, v0, :cond_1c

    .line 508
    .line 509
    move-object/from16 v0, v19

    .line 510
    .line 511
    if-eq v8, v0, :cond_1c

    .line 512
    .line 513
    move-object/from16 v0, v18

    .line 514
    .line 515
    if-eq v8, v0, :cond_1c

    .line 516
    .line 517
    move-object/from16 v0, v16

    .line 518
    .line 519
    if-eq v8, v0, :cond_1c

    .line 520
    .line 521
    if-eq v8, v10, :cond_1c

    .line 522
    .line 523
    if-nez v24, :cond_1c

    .line 524
    .line 525
    move-object/from16 v0, v21

    .line 526
    .line 527
    if-eq v8, v0, :cond_1b

    .line 528
    .line 529
    move-object/from16 v0, v20

    .line 530
    .line 531
    if-eq v8, v0, :cond_1b

    .line 532
    .line 533
    move-object/from16 v0, v17

    .line 534
    .line 535
    if-eq v8, v0, :cond_1b

    .line 536
    .line 537
    if-eq v8, v15, :cond_1b

    .line 538
    .line 539
    if-eq v8, v12, :cond_1b

    .line 540
    .line 541
    if-eq v8, v13, :cond_1b

    .line 542
    .line 543
    move-object/from16 v0, v26

    .line 544
    .line 545
    if-eq v8, v0, :cond_1b

    .line 546
    .line 547
    if-nez v23, :cond_1b

    .line 548
    .line 549
    invoke-static {}, Lo80/k;->X()V

    .line 550
    .line 551
    .line 552
    return-object v11

    .line 553
    :cond_1b
    invoke-virtual/range {p0 .. p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 554
    .line 555
    .line 556
    move-result-object v0

    .line 557
    invoke-virtual {v0}, Landroid/content/Intent;->getType()Ljava/lang/String;

    .line 558
    .line 559
    .line 560
    move-result-object v0

    .line 561
    const v1, 0x7f1413d6

    .line 562
    .line 563
    .line 564
    if-eqz v0, :cond_1d

    .line 565
    .line 566
    invoke-static {v0}, Li93/c4;->BK(Ljava/lang/String;)Z

    .line 567
    .line 568
    .line 569
    move-result v0

    .line 570
    if-nez v0, :cond_1d

    .line 571
    .line 572
    :cond_1c
    const v1, 0x7f1413db

    .line 573
    .line 574
    .line 575
    :cond_1d
    :goto_4
    iget-object v0, v9, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->CL:Lp51/h;

    .line 576
    .line 577
    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    .line 578
    .line 579
    .line 580
    move-result-object v0

    .line 581
    check-cast v0, Lk64/n;

    .line 582
    .line 583
    sget-object v3, Lk64/k;->CG:Lk64/k;

    .line 584
    .line 585
    const/4 v2, 0x0

    .line 586
    const/16 v6, 0x1a

    .line 587
    .line 588
    invoke-static/range {v0 .. v6}, Lj78/cf;->CK(Lk64/n;ILjava/util/List;Lk64/k;Lk64/l;ZI)V

    .line 589
    .line 590
    .line 591
    return-object v25

    .line 592
    :cond_1e
    const-string v0, "android.intent.action.SEND"

    .line 593
    .line 594
    move-object/from16 v1, v25

    .line 595
    .line 596
    invoke-virtual {v1, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    .line 597
    .line 598
    .line 599
    move-result-object v0

    .line 600
    const-string v1, "*/*"

    .line 601
    .line 602
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    .line 603
    .line 604
    .line 605
    move-result-object v0

    .line 606
    const-string v1, "android.intent.extra.STREAM"

    .line 607
    .line 608
    invoke-virtual {v0, v1, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 609
    .line 610
    .line 611
    move-result-object v0

    .line 612
    const-string v1, "android.intent.extra.shortcut.ID"

    .line 613
    .line 614
    const-string v2, "quick_action_new_chat"

    .line 615
    .line 616
    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 617
    .line 618
    .line 619
    move-result-object v0

    .line 620
    const-string v1, "com.anthropic.claude.intent.extra.ARRIVED_THROUGH_OPEN_WITH"

    .line 621
    .line 622
    invoke-virtual {v0, v1, v14}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 623
    .line 624
    .line 625
    move-result-object v0

    .line 626
    invoke-static {v11, v4}, Landroid/content/ClipData;->newRawUri(Ljava/lang/CharSequence;Landroid/net/Uri;)Landroid/content/ClipData;

    .line 627
    .line 628
    .line 629
    move-result-object v1

    .line 630
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setClipData(Landroid/content/ClipData;)V

    .line 631
    .line 632
    .line 633
    invoke-virtual {v0, v14}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 634
    .line 635
    .line 636
    move-result-object v0

    .line 637
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 638
    .line 639
    .line 640
    return-object v0
.end method

.method public final P()Landroid/content/Intent;
    .locals 4

    new-instance v2, Landroid/content/Intent;

    invoke-direct {v2}, Landroid/content/Intent;-><init>()V

    new-instance v3, Landroid/content/ComponentName;

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    move-result-object v1

    :cond_0
    const-string v0, "com.anthropic.claude.deeplink.AppOnlyDeepLinkActivity"

    invoke-static {v1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "com.anthropic.claude.mainactivity.AppOnlyMainActivity"

    goto :goto_0

    :cond_1
    const-class v0, Lcom/anthropic/claude/mainactivity/MainActivity;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    :goto_0
    invoke-direct {v3, p0, v0}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    invoke-virtual {v2, v3}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/high16 v1, 0x34000000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    return-object v0
.end method

.method public final R()V
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->JX:Lp52/s;

    invoke-virtual {v0}, Lp52/s;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    :cond_0
    return-void
.end method

.method public final S()Lc68/b1;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->CF:Lp51/h;

    invoke-interface {p0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc68/b1;

    return-object v0
.end method

.method public final T(I)Landroid/content/Intent;
    .locals 10

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lf89/p;->CB(Landroid/content/Intent;)Lh56/d;

    move-result-object v8

    invoke-virtual {p0}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->S()Lc68/b1;

    move-result-object v9

    new-instance v0, Lc70/kw;

    const/4 v4, 0x0

    if-eqz v8, :cond_0

    iget-object v4, v8, Lh56/d;->CF:Ljava/lang/String;

    :cond_0
    invoke-virtual {p0}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->B0()Ljava/lang/String;

    move-result-object v7

    move v1, p1

    const/16 v2, 0x1c

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-direct/range {v0 .. v7}, Lc70/kw;-><init>(IILjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v9, v0}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->P()Landroid/content/Intent;

    move-result-object p0

    if-eqz v8, :cond_6

    iget-object v9, v8, Lh56/d;->CF:Ljava/lang/String;

    iget-object v3, v8, Lh56/d;->CG:Ljava/lang/String;

    iget-object v4, v8, Lh56/d;->CH:Ljava/lang/String;

    iget-object v5, v8, Lh56/d;->CJ:Ljava/lang/String;

    iget-object v6, v8, Lh56/d;->CL:Ljava/lang/String;

    iget-object v7, v8, Lh56/d;->CM:Ljava/lang/String;

    iget-object v8, v8, Lh56/d;->CN:Ljava/lang/String;

    const-string v0, "com.anthropic.claude.intent.extra.CHAT_ID"

    invoke-virtual {p0, v0, v9}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    if-eqz v3, :cond_1

    const-string v0, "com.anthropic.claude.intent.extra.ACCOUNT_ID"

    invoke-virtual {p0, v0, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    :cond_1
    if-eqz v4, :cond_2

    const-string v0, "com.anthropic.claude.intent.extra.ORGANIZATION_ID"

    invoke-virtual {p0, v0, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    :cond_2
    if-eqz v5, :cond_3

    const-string v0, "com.anthropic.claude.intent.extra.PROJECT_ID"

    invoke-virtual {p0, v0, v5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    :cond_3
    const-string v0, "com.anthropic.claude.intent.extra.SOURCE"

    const-string v1, "Shortcut"

    invoke-virtual {p0, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    if-eqz v6, :cond_4

    const-string v0, "com.anthropic.claude.intent.extra.ARTIFACT_IDENTIFIER"

    invoke-virtual {p0, v0, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    :cond_4
    if-eqz v7, :cond_5

    const-string v0, "com.anthropic.claude.intent.extra.FEATURE_CATEGORY"

    invoke-virtual {p0, v0, v7}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    :cond_5
    if-eqz v8, :cond_6

    const-string v0, "com.anthropic.claude.intent.extra.MESSAGE_ID"

    invoke-virtual {p0, v0, v8}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    :cond_6
    return-object p0
.end method

.method public final V(Lg81/g;)V
    .locals 3

    invoke-virtual {p0}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->B4()V

    iget-object v0, p1, Lg81/g;->B:Landroid/content/Intent;

    invoke-virtual {p0, v0}, Landroid/app/Activity;->setIntent(Landroid/content/Intent;)V

    iget-object v0, p1, Lg81/g;->D:Li02/dl;

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, Lg04/b;->B5(Landroid/content/Intent;)Z

    move-result v1

    if-nez v1, :cond_0

    const/4 v0, 0x0

    :cond_0
    iput-object v0, p0, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->JZ:Li02/dl;

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lg28/c;->C(Landroid/content/Intent;)V

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lg28/c;->V(Landroid/content/Intent;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->W()Z

    move-result v0

    invoke-virtual {p0}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->X()V

    invoke-virtual {p0}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->B8()V

    new-instance v1, Lf92/gt;

    const/16 v2, 0x19

    invoke-direct {v1, p0, p1, v2}, Lf92/gt;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {p0, v0, v1}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->K(ZLp69/b;)V

    return-void

    :cond_1
    invoke-virtual {p0}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->P()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    return-void
.end method

.method public final W()Z
    .locals 3

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "android.intent.category.BROWSABLE"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->hasCategory(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    new-instance v0, Landroid/content/Intent;

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    invoke-virtual {p0, v0}, Landroid/app/Activity;->setIntent(Landroid/content/Intent;)V

    const/4 v0, 0x1

    return v0
.end method

.method public final X()V
    .locals 3

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_4

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v0

    if-nez v0, :cond_4

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "com.anthropic.claude.intent.extra.HAND_OFF_CHAT_ID"

    invoke-static {v0, v1}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v2, 0x0

    if-eqz v0, :cond_3

    sget-object v1, Lk32/cm;->B:Lk32/cm;

    invoke-static {v0}, Lk32/cm;->H(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    :cond_0
    const/4 v1, 0x0

    if-eqz v0, :cond_1

    new-instance v1, Lk32/bp;

    invoke-direct {v1, v0}, Lk32/bp;-><init>(Ljava/lang/String;)V

    :cond_1
    const/4 v0, 0x0

    if-eqz v1, :cond_2

    iget-object v0, v1, Lk32/bp;->B:Ljava/lang/String;

    :cond_2
    if-eqz v0, :cond_3

    const-string v1, "claude://claude.ai/chat/"

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    :cond_3
    if-eqz v2, :cond_4

    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.intent.action.VIEW"

    invoke-static {v2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    invoke-virtual {p0, v0}, Landroid/app/Activity;->setIntent(Landroid/content/Intent;)V

    sget-object v0, Lg16/q;->C:Lg16/m;

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v1, Lc68/b1;

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc68/b1;

    if-eqz v0, :cond_4

    new-instance v1, Lc70/nd;

    const/16 v2, 0x17

    invoke-direct {v1, v2}, Lc70/nd;-><init>(B)V

    invoke-static {v0, v1}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    :cond_4
    return-void
.end method

.method public final Z(Landroid/content/Intent;)Z
    .locals 6

    const-string v3, "android.intent.extra.REFERRER"

    const-class v4, Landroid/net/Uri;

    invoke-static {p1, v3, v4}, Lg28/c;->M(Landroid/content/Intent;Ljava/lang/String;Ljava/lang/Class;)Landroid/os/Parcelable;

    move-result-object v2

    check-cast v2, Landroid/net/Uri;

    const-string v5, "android.intent.extra.REFERRER_NAME"

    if-nez v2, :cond_0

    invoke-static {p1, v5}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v2

    :cond_0
    if-nez v2, :cond_3

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    if-eq p1, v0, :cond_2

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0, v3, v4}, Lg28/c;->M(Landroid/content/Intent;Ljava/lang/String;Ljava/lang/Class;)Landroid/os/Parcelable;

    move-result-object v1

    check-cast v1, Landroid/net/Uri;

    if-nez v1, :cond_1

    invoke-static {v0, v5}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1

    :cond_1
    if-eqz v1, :cond_2

    :catchall_0
    const/4 v2, 0x0

    goto :goto_0

    :cond_2
    :try_start_0
    invoke-virtual {p0}, Landroid/app/Activity;->getReferrer()Landroid/net/Uri;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_3
    :goto_0
    const/4 v0, 0x0

    if-eqz v2, :cond_4

    invoke-virtual {v2}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v0

    :cond_4
    const-string v1, "android-app"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-virtual {v2}, Landroid/net/Uri;->getHost()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    invoke-static {v0, p0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_6

    :cond_5
    const/4 v1, 0x0

    :cond_6
    return v1
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 6

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lg28/c;->C(Landroid/content/Intent;)V

    invoke-static {p0}, Lg28/c;->Z(Lb6/s;)V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-lt v0, v1, :cond_1

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v4

    const-wide/16 v2, 0x3e8

    add-long/2addr v4, v2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v0, v1, :cond_0

    new-instance v3, Lq4/j;

    invoke-direct {v3, p0}, Lq4/j;-><init>(Landroid/app/Activity;)V

    goto :goto_0

    :cond_0
    new-instance v3, Le37/c6;

    invoke-direct {v3, p0}, Le37/c6;-><init>(Landroid/app/Activity;)V

    :goto_0
    invoke-virtual {v3}, Le37/c6;->W()V

    new-instance v0, Lb05/dr;

    invoke-direct {v0, v4, v5}, Lb05/dr;-><init>(J)V

    invoke-virtual {v3, v0}, Le37/c6;->BP(Lq4/k;)V

    :cond_1
    invoke-super {p0, p1}, Lb6/s;->onCreate(Landroid/os/Bundle;)V

    sget-object v0, Lk56/n4;->P:Lk56/c2;

    invoke-static {p0}, Lk56/c2;->K(Landroid/app/Activity;)V

    invoke-virtual {p0}, Landroid/app/Activity;->getLastNonConfigurationInstance()Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_2

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lg28/c;->V(Landroid/content/Intent;)Z

    move-result v0

    iput-boolean v0, p0, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->K0:Z

    if-eqz v0, :cond_3

    :cond_2
    return-void

    :cond_3
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->B1(Landroid/content/Intent;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->W()Z

    move-result v0

    invoke-virtual {p0}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->X()V

    invoke-virtual {p0}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->B8()V

    new-instance v1, Lg0/d;

    const/16 v2, 0x12

    invoke-direct {v1, p0, v2}, Lg0/d;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {p0, v0, v1}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->K(ZLp69/b;)V

    return-void
.end method

.method public final onNewIntent(Landroid/content/Intent;)V
    .locals 5

    invoke-super {p0, p1}, Lb6/s;->onNewIntent(Landroid/content/Intent;)V

    invoke-virtual {p0, p1}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->B1(Landroid/content/Intent;)V

    new-instance v3, Lg81/g;

    invoke-static {p0}, Lh94/b;->P(Landroid/app/Activity;)Lh94/d4;

    move-result-object v4

    invoke-virtual {p1}, Landroid/content/Intent;->getComponent()Landroid/content/ComponentName;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/content/ComponentName;->getClassName()Ljava/lang/String;

    move-result-object v1

    :cond_0
    const-string v0, "com.anthropic.claude.deeplink.OpenWithClaude"

    invoke-static {v1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v2, 0x1

    if-nez v0, :cond_1

    invoke-static {p1}, Lg04/b;->B5(Landroid/content/Intent;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    sget-object v0, Lg16/q;->C:Lg16/m;

    if-eqz v0, :cond_2

    :cond_1
    iget-object v0, p0, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->CK:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj69/k;

    check-cast v0, Lj69/b;

    invoke-virtual {v0, p0, v2}, Lj69/b;->B(Landroid/app/Activity;Z)Li02/dl;

    move-result-object v1

    :cond_2
    invoke-direct {v3, p1, v4, v1}, Lg81/g;-><init>(Landroid/content/Intent;Lh94/d4;Li02/dl;)V

    iget-object v0, p0, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->CP:Lp90/cx;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Lp90/cm;->F()Z

    move-result v0

    if-ne v0, v2, :cond_3

    iget-object p0, p0, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->JX:Lp52/s;

    invoke-virtual {p0, v3}, Lp52/s;->addLast(Ljava/lang/Object;)V

    return-void

    :cond_3
    invoke-virtual {p0, v3}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->V(Lg81/g;)V

    return-void
.end method

.method public final onResume()V
    .locals 2

    invoke-super {p0}, Landroid/app/Activity;->onResume()V

    iget-object v0, p0, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->CP:Lp90/cx;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lp90/cm;->F()Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    return-void

    :cond_0
    iget-boolean v0, p0, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->K0:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lg28/c;->V(Landroid/content/Intent;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->P()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    return-void

    :cond_1
    invoke-virtual {p0}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->B4()V

    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    return-void
.end method

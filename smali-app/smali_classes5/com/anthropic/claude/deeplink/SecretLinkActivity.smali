.class public final Lcom/anthropic/claude/deeplink/SecretLinkActivity;
.super Lcom/anthropic/claude/deeplink/DeepLinkActivity;
.source "SourceFile"


# instance fields
.field public final K2:Lp51/h;

.field public K3:Z


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;-><init>()V

    new-instance v0, Lf24/d;

    const/16 v1, 0x15

    invoke-direct {v0, p0, v1}, Lf24/d;-><init>(Ljava/lang/Object;B)V

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/deeplink/SecretLinkActivity;->K2:Lp51/h;

    return-void
.end method


# virtual methods
.method public final B3(Landroid/content/Intent;Lh94/d4;)V
    .locals 13

    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    const-string v1, "android.intent.action.VIEW"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1, p2}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->B3(Landroid/content/Intent;Lh94/d4;)V

    return-void

    :cond_0
    sget-object v3, Lg81/w;->CL:Lg81/w;

    invoke-virtual {p1}, Landroid/content/Intent;->getDataString()Ljava/lang/String;

    move-result-object v4

    const/4 v10, 0x1

    const/16 v11, 0xd

    if-eqz v4, :cond_1

    sget-object v0, Lh94/d9;->B:Ljava/util/List;

    invoke-static {v4, v11}, Lh94/db;->C(Ljava/lang/String;I)Ld44/gj;

    move-result-object v0

    iget-object v5, v0, Ld44/gj;->K0:Ljava/lang/String;

    iget-object v0, v0, Ld44/gj;->JZ:Lc70/rg;

    sget-object v1, Lc70/rg;->CH:Lc70/rg;

    if-eq v0, v1, :cond_5

    const-string v0, "https"

    invoke-static {v4, v0, v10}, Lg65/m;->X(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_2

    const-string v0, "http"

    invoke-static {v4, v0, v10}, Lg65/m;->X(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_2

    :cond_1
    const/4 v3, 0x0

    goto :goto_0

    :cond_2
    invoke-static {v4}, Lh94/d9;->K(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_3

    const-string v0, "magic-link"

    invoke-static {v5, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    sget-object v3, Lg81/w;->CH:Lg81/w;

    goto :goto_0

    :cond_3
    if-eqz v4, :cond_4

    const-string v0, "sso-callback"

    invoke-static {v5, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    sget-object v3, Lg81/w;->CJ:Lg81/w;

    goto :goto_0

    :cond_4
    if-eqz v4, :cond_5

    invoke-static {}, Lh94/d9;->F()Ljava/util/ArrayList;

    move-result-object v0

    invoke-static {v0, v5}, Lp52/b2;->BQ(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    sget-object v3, Lg81/w;->CK:Lg81/w;

    :cond_5
    :goto_0
    if-nez v3, :cond_6

    invoke-super {p0, p1, p2}, Lcom/anthropic/claude/deeplink/DeepLinkActivity;->B3(Landroid/content/Intent;Lh94/d4;)V

    return-void

    :cond_6
    sget-object v0, Lg16/q;->C:Lg16/m;

    const/high16 v12, 0x34000000

    if-nez v0, :cond_7

    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    new-instance v1, Landroid/content/ComponentName;

    const-class v2, Lcom/anthropic/claude/mainactivity/MainActivity;

    invoke-direct {v1, p0, v2}, Landroid/content/ComponentName;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0, v12}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    return-void

    :cond_7
    iget-object v0, p0, Lcom/anthropic/claude/deeplink/SecretLinkActivity;->K2:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lg81/s;

    iget-object v0, v5, Lg81/s;->B:Lg62/c;

    invoke-interface {v0}, Lg62/c;->B()J

    move-result-wide v6

    iget-object v0, v5, Lg81/s;->C:Lg28/g;

    invoke-virtual {v0}, Ljava/util/AbstractMap;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_8
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_9

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg81/p;

    invoke-virtual {v0}, Lg81/p;->C()J

    move-result-wide v0

    const-wide/32 v8, 0xea60

    sub-long v8, v6, v8

    cmp-long v0, v0, v8

    if-gez v0, :cond_8

    invoke-interface {v4}, Ljava/util/Iterator;->remove()V

    goto :goto_1

    :cond_9
    const/16 v0, 0x20

    new-array v0, v0, [B

    sget-object v1, Lg81/s;->D:Lp51/p;

    invoke-virtual {v1}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/security/SecureRandom;

    invoke-virtual {v1, v0}, Ljava/security/SecureRandom;->nextBytes([B)V

    invoke-static {v0}, Lp79/g;->S([B)Ljava/lang/String;

    move-result-object v6

    iget-object v8, v5, Lg81/s;->C:Lg28/g;

    new-instance v7, Lg81/p;

    new-instance v4, Landroid/content/Intent;

    invoke-direct {v4, p1}, Landroid/content/Intent;-><init>(Landroid/content/Intent;)V

    invoke-static {v4}, Lg28/c;->S(Landroid/content/Intent;)V

    const/4 v9, 0x0

    invoke-virtual {v4, v9}, Landroid/content/Intent;->setClipData(Landroid/content/ClipData;)V

    const-string v0, "com.anthropic.claude.intent.extra.SHARE_ATTACHMENT_DROPPED"

    invoke-virtual {v4, v0}, Landroid/content/Intent;->removeExtra(Ljava/lang/String;)V

    invoke-static {v4, p2}, Lh94/b;->G(Landroid/content/Intent;Lh94/d4;)Landroid/content/Intent;

    iget-object v0, v5, Lg81/s;->B:Lg62/c;

    invoke-interface {v0}, Lg62/c;->B()J

    move-result-wide v0

    invoke-direct {v7, v4, v0, v1}, Lg81/p;-><init>(Landroid/content/Intent;J)V

    invoke-virtual {v8, v6, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1}, Landroid/content/Intent;->getDataString()Ljava/lang/String;

    move-result-object p1

    const/4 v4, 0x0

    if-eqz p1, :cond_a

    sget-object v0, Lh94/d9;->B:Ljava/util/List;

    invoke-static {p1, v11}, Lh94/db;->C(Ljava/lang/String;I)Ld44/gj;

    move-result-object v4

    :cond_a
    new-instance v0, Landroid/content/ComponentName;

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    const-string v2, "com.anthropic.claude.mainactivity.AppOnlyMainActivity"

    invoke-direct {v0, v1, v2}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v0}, Landroid/content/Intent;->makeMainActivity(Landroid/content/ComponentName;)Landroid/content/Intent;

    move-result-object v0

    const-string v1, "com.anthropic.claude.intent.extra.LINK_HAND_OFF_ID"

    invoke-virtual {v0, v1, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v0

    const-string v1, "com.anthropic.claude.intent.extra.LINK_HAND_OFF_KIND"

    iget-object v2, v3, Lg81/w;->CF:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v3

    if-eqz v4, :cond_b

    iget-object v0, v4, Ld44/gj;->JZ:Lc70/rg;

    const-string v1, "com.anthropic.claude.intent.extra.LINK_HAND_OFF_SCHEME"

    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    :cond_b
    if-eqz v4, :cond_c

    iget-object v0, v4, Ld44/gj;->K0:Ljava/lang/String;

    if-eqz v0, :cond_c

    const-string v1, "com.anthropic.claude.intent.extra.LINK_HAND_OFF_PATH_WORD"

    invoke-virtual {v3, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    :cond_c
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v3, v12}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    invoke-virtual {p0, v3}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    iput-boolean v10, p0, Lcom/anthropic/claude/deeplink/SecretLinkActivity;->K3:Z

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-ge v0, v1, :cond_d

    invoke-virtual {p0, v9, v9}, Landroid/app/Activity;->overridePendingTransition(II)V

    :cond_d
    return-void
.end method

.method public final finish()V
    .locals 2

    invoke-super {p0}, Landroid/app/Activity;->finish()V

    iget-boolean v0, p0, Lcom/anthropic/claude/deeplink/SecretLinkActivity;->K3:Z

    if-eqz v0, :cond_0

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-ge v0, v1, :cond_0

    const/4 v0, 0x0

    invoke-virtual {p0, v0, v0}, Landroid/app/Activity;->overridePendingTransition(II)V

    :cond_0
    return-void
.end method

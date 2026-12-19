.class public final Lcom/anthropic/claude/app/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public final synthetic CF:Lk54/k;

.field public final synthetic CG:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lk54/k;Landroid/content/Context;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/b;->CF:Lk54/k;

    iput-object p2, p0, Lcom/anthropic/claude/app/b;->CG:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    check-cast p1, Lg65/m;

    iget-object v3, p1, Lg65/m;->B:Ljava/lang/String;

    check-cast p2, Lp69/b;

    sget-object v0, Lcom/anthropic/claude/app/g;->B:Lp79/v;

    invoke-static {v3}, Lg28/n;->L(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    const-string v0, "AuthenticatedWebScreen"

    iget-object p0, p0, Lcom/anthropic/claude/app/b;->CF:Lk54/k;

    invoke-interface {p0, v3, v0}, Lk54/k;->B(Ljava/lang/String;Ljava/lang/String;)Z

    goto :goto_0

    :cond_0
    invoke-static {v3}, Lg65/m;->Q(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "no_universal_links"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    new-instance v2, Landroid/content/Intent;

    const-string v0, "android.intent.action.VIEW"

    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1

    invoke-direct {v2, v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    const-string v0, "android.intent.category.BROWSABLE"

    invoke-virtual {v2, v0}, Landroid/content/Intent;->addCategory(Ljava/lang/String;)Landroid/content/Intent;

    iget-object p0, p0, Lcom/anthropic/claude/app/b;->CG:Landroid/content/Context;

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    const/high16 v0, 0x10000000

    invoke-virtual {v2, v0}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    :try_start_0
    invoke-virtual {p0, v2}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_0
    .catch Landroid/content/ActivityNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-interface {p2}, Lp69/b;->invoke()Ljava/lang/Object;

    :catch_0
    :cond_1
    :goto_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

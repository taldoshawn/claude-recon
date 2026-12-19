.class public final Lcom/anthropic/claude/madewidget/appwidget/WidgetTapActivity;
.super Lcom/anthropic/claude/ui/composeactivity/b;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# static fields
.field public static final K6:Lh48/cd;


# instance fields
.field public K5:Lh34/gf;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lh48/cd;

    const/16 v1, 0x17

    invoke-direct {v0, v1}, Lh48/cd;-><init>(B)V

    sput-object v0, Lcom/anthropic/claude/madewidget/appwidget/WidgetTapActivity;->K6:Lh48/cd;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lcom/anthropic/claude/ui/composeactivity/b;-><init>()V

    return-void
.end method


# virtual methods
.method public final K()V
    .locals 2

    .line 1
    const-class v0, Ld57/b3;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Ld57/b3;

    .line 9
    .line 10
    return-void
.end method

.method public final S()V
    .locals 4

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    const-string v1, "com.anthropic.claude.madewidget.ASK"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-super {p0}, Lcom/anthropic/claude/ui/composeactivity/b;->S()V

    return-void

    :cond_0
    new-instance v0, Lb6/br;

    new-instance v1, Lb6/bq;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Lb6/bq;-><init>(B)V

    const/4 v3, 0x2

    invoke-direct {v0, v2, v2, v1, v3}, Lb6/br;-><init>(IILp69/g;I)V

    invoke-static {p0, v0, v2, v3}, Lb6/z;->C(Lb6/s;Lb6/br;Lb6/br;I)V

    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 7

    invoke-super {p0, p1}, Lcom/anthropic/claude/ui/composeactivity/b;->onCreate(Landroid/os/Bundle;)V

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    const-string v1, "com.anthropic.claude.madewidget.ASK"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    const-class v0, Lh88/bw;

    invoke-static {v0, v2}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh88/bw;

    check-cast v0, Lh82/cs;

    iget-object v3, v0, Lh82/cs;->G:Lh34/gf;

    if-eqz p1, :cond_0

    const/4 v3, 0x0

    :cond_0
    if-nez v3, :cond_1

    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    return-void

    :cond_1
    iget-object v0, v3, Lh34/gf;->D:Ljava/lang/Object;

    check-cast v0, Lp90/b0;

    sget-object v1, Lp51/b2;->B:Lp51/b2;

    invoke-virtual {v0, v1}, Lp90/cm;->C5(Ljava/lang/Object;)Z

    iput-object v3, p0, Lcom/anthropic/claude/madewidget/appwidget/WidgetTapActivity;->K5:Lh34/gf;

    new-instance v0, Lh40/c2;

    const/16 v1, 0x8

    invoke-direct {v0, v3, v1}, Lh40/c2;-><init>(Ljava/lang/Object;B)V

    new-instance v1, Li9/d;

    const v2, 0x218d1789

    const/4 v4, 0x1

    invoke-direct {v1, v2, v0, v4}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    invoke-static {p0, v1}, Lh02/c;->C3(Lcom/anthropic/claude/ui/composeactivity/b;Li9/d;)V

    iget-object v0, v3, Lh34/gf;->F:Ljava/lang/Object;

    check-cast v0, Lp90/b0;

    new-instance v1, Lh39/l;

    const/16 v2, 0x1c

    invoke-direct {v1, p0, v2}, Lh39/l;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v0, v1}, Lp90/cm;->BM(Lp69/g;)Lp90/bp;

    return-void

    :cond_2
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v5}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v3

    if-eqz v3, :cond_4

    invoke-virtual {v3}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v0

    const-string v1, "made-widget"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    const/4 v3, 0x0

    :cond_3
    if-eqz v3, :cond_4

    invoke-virtual {v3}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_4

    const/16 v1, 0xa

    invoke-static {v0, v1}, Lp79/b5;->C7(Ljava/lang/String;I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v6

    invoke-virtual {v3}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Lc55/k;

    const-string v0, "row"

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    const-string v0, "key"

    invoke-static {v5, v0}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_5

    :cond_4
    const/4 v4, 0x0

    goto :goto_0

    :cond_5
    const/4 v0, 0x7

    invoke-direct {v4, v6, v3, v0}, Lc55/k;-><init>(ILjava/lang/String;B)V

    :goto_0
    if-eqz p1, :cond_6

    const/4 v4, 0x0

    :cond_6
    if-nez v4, :cond_7

    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    return-void

    :cond_7
    invoke-static {p0}, Lz9/c0;->G(Lz9/b4;)Lz9/z;

    move-result-object v0

    new-instance v1, Le81/dm;

    invoke-direct {v1, p0, v4}, Le81/dm;-><init>(Lcom/anthropic/claude/madewidget/appwidget/WidgetTapActivity;Lc55/k;)V

    const/4 v3, 0x3

    invoke-static {v0, v2, v2, v1, v3}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    return-void
.end method

.method public final onDestroy()V
    .locals 2

    invoke-super {p0}, Landroid/app/Activity;->onDestroy()V

    iget-object p0, p0, Lcom/anthropic/claude/madewidget/appwidget/WidgetTapActivity;->K5:Lh34/gf;

    if-eqz p0, :cond_0

    iget-object v0, p0, Lh34/gf;->F:Ljava/lang/Object;

    check-cast v0, Lp90/b0;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lp90/cm;->C5(Ljava/lang/Object;)Z

    :cond_0
    return-void
.end method

.method public final onPause()V
    .locals 2

    invoke-super {p0}, Lcom/anthropic/claude/ui/composeactivity/b;->onPause()V

    const-class v0, Ld59/h;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld59/h;

    invoke-virtual {v0}, Ld59/h;->H()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Lcom/anthropic/claude/madewidget/appwidget/WidgetTapActivity;->K5:Lh34/gf;

    if-eqz p0, :cond_0

    iget-object v0, p0, Lh34/gf;->F:Ljava/lang/Object;

    check-cast v0, Lp90/b0;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lp90/cm;->C5(Ljava/lang/Object;)Z

    :cond_0
    return-void
.end method

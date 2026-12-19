.class public final Lcom/anthropic/claude/madewidget/appwidget/WidgetTapReceiver;
.super Landroid/content/BroadcastReceiver;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/content/BroadcastReceiver;-><init>()V

    return-void
.end method


# virtual methods
.method public final onReceive(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 6

    invoke-virtual {p2}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v3

    if-eqz v3, :cond_1

    invoke-virtual {v3}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v0

    const-string v1, "made-widget"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v3, 0x0

    :cond_0
    if-eqz v3, :cond_1

    invoke-virtual {v3}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    const/16 v1, 0xa

    invoke-static {v0, v1}, Lp79/b5;->C7(Ljava/lang/String;I)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v5

    invoke-virtual {v3}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Lc55/k;

    const-string v0, "row"

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    const-string v0, "key"

    invoke-static {p2, v0}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_2

    :cond_1
    const/4 v4, 0x0

    goto :goto_0

    :cond_2
    const/4 v0, 0x7

    invoke-direct {v4, v5, v3, v0}, Lc55/k;-><init>(ILjava/lang/String;B)V

    :goto_0
    if-nez v4, :cond_3

    return-void

    :cond_3
    const-class v0, Lh82/f;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh82/f;

    invoke-virtual {p0}, Landroid/content/BroadcastReceiver;->goAsync()Landroid/content/BroadcastReceiver$PendingResult;

    move-result-object v1

    new-instance v2, Ld54/kj;

    invoke-direct {v2, p0, v4, p1}, Ld54/kj;-><init>(Lcom/anthropic/claude/madewidget/appwidget/WidgetTapReceiver;Lc55/k;Landroid/content/Context;)V

    sget-wide v3, Lh82/f;->H:J

    invoke-virtual {v0, v1, v3, v4, v2}, Lh82/f;->J(Landroid/content/BroadcastReceiver$PendingResult;JLp69/j;)V

    return-void
.end method

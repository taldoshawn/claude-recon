.class public final Lcom/anthropic/claude/widget/ClaudeAppWidgetReceiver;
.super Lu6/cf;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# instance fields
.field public final CG:Lk88/w;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lu6/cf;-><init>()V

    new-instance v0, Lk88/w;

    invoke-direct {v0}, Lk88/w;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/widget/ClaudeAppWidgetReceiver;->CG:Lk88/w;

    return-void
.end method


# virtual methods
.method public final D()Lu6/bv;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/widget/ClaudeAppWidgetReceiver;->CG:Lk88/w;

    return-object v0
.end method

.method public final onAppWidgetOptionsChanged(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;ILandroid/os/Bundle;)V
    .locals 5

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const/4 v4, 0x0

    new-array v0, v4, [Lg59/b2;

    const-string v1, "Log"

    const-string v2, "widget_draw: Android says a widget\'s options changed (usually a resize)"

    invoke-static {v2, v0, v1}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    invoke-super {p0, p1, p2, p3, p4}, Lu6/cf;->onAppWidgetOptionsChanged(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;ILandroid/os/Bundle;)V

    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v1, Lk88/c3;

    invoke-virtual {v0, v1, v4}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lk88/c3;

    if-eqz v3, :cond_0

    iget-object v0, v3, Lk88/c3;->C:Lk88/d3;

    invoke-static {v0}, Lk88/gc;->B(Lg21/t;)Lk88/d8;

    move-result-object v0

    sget-object v1, Lk88/d8;->CF:Lk88/d8;

    if-ne v0, v1, :cond_0

    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v1, Lg12/b;

    invoke-virtual {v0, v1, v4}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg12/b;

    if-eqz v0, :cond_0

    new-instance v1, Lk88/b3;

    invoke-direct {v1, v3, p1, p3, v4}, Lk88/b3;-><init>(Ljava/lang/Object;Ljava/lang/Object;IB)V

    const/4 v2, 0x3

    invoke-static {v0, v4, v4, v1, v2}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    :cond_0
    return-void
.end method

.method public final onDeleted(Landroid/content/Context;[I)V
    .locals 5

    invoke-super {p0, p1, p2}, Lu6/cf;->onDeleted(Landroid/content/Context;[I)V

    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v1, Lk88/kq;

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lk88/kq;

    if-eqz v3, :cond_0

    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v1, Lg12/b;

    invoke-virtual {v0, v1, v2}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg12/b;

    if-eqz v0, :cond_0

    new-instance v1, Lk88/t;

    const/4 v4, 0x1

    invoke-direct {v1, v3, p2, v2, v4}, Lk88/t;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lp58/f;B)V

    const/4 v3, 0x3

    invoke-static {v0, v2, v2, v1, v3}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    :cond_0
    return-void
.end method

.method public final onDisabled(Landroid/content/Context;)V
    .locals 3

    invoke-super {p0, p1}, Landroid/appwidget/AppWidgetProvider;->onDisabled(Landroid/content/Context;)V

    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v1, Lk88/fv;

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk88/fv;

    if-eqz v0, :cond_0

    check-cast v0, Lk88/fm;

    invoke-virtual {v0, v2}, Lk88/fm;->B(Z)V

    :cond_0
    return-void
.end method

.method public final onRestored(Landroid/content/Context;[I[I)V
    .locals 9

    invoke-super {p0, p1, p2, p3}, Landroid/appwidget/AppWidgetProvider;->onRestored(Landroid/content/Context;[I[I)V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    invoke-static {p1}, Landroid/appwidget/AppWidgetManager;->getInstance(Landroid/content/Context;)Landroid/appwidget/AppWidgetManager;

    move-result-object v3

    new-instance p0, Landroid/os/Bundle;

    invoke-direct {p0}, Landroid/os/Bundle;-><init>()V

    const-string v0, "appWidgetRestoreCompleted"

    const/4 v1, 0x1

    invoke-virtual {p0, v0, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    array-length v4, p3

    const/4 v0, 0x0

    :goto_0
    if-ge v0, v4, :cond_0

    aget v1, p3, v0

    invoke-virtual {v3, v1, p0}, Landroid/appwidget/AppWidgetManager;->updateAppWidgetOptions(ILandroid/os/Bundle;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    :try_start_0
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const-string v3, "widget_draw: a restore is drawing its widgets"

    const-string v4, "widgets"

    array-length v0, p3

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v1, Lg59/b2;

    invoke-direct {v1, v4, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v1}, [Lg59/b2;

    move-result-object v0

    const-string v1, "Log"

    invoke-static {v3, v0, v1}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v1, Lk88/kq;

    const/4 v8, 0x0

    invoke-virtual {v0, v1, v8}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lk88/kq;

    if-eqz v1, :cond_1

    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v2, Lk88/jv;

    invoke-virtual {v0, v2, v8}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lk88/jv;

    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v2, Lg12/b;

    invoke-virtual {v0, v2, v8}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lg12/b;

    if-eqz v7, :cond_1

    new-instance v0, Lj25/dk;

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    const/16 v6, 0x16

    invoke-direct/range {v0 .. v6}, Lj25/dk;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v1, 0x3

    invoke-static {v7, v8, v8, v0, v1}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :cond_1
    return-void

    :catch_0
    move-exception v0

    sget-object v1, Lg59/b1;->B:Lg59/b1;

    sget-object v1, Lg59/z;->CG:Lg59/z;

    const-string v2, "Couldn\'t start restoring widgets\' settings from backup"

    const/16 v3, 0x8

    invoke-static {v0, v2, v1, v3}, Lg59/b1;->L(Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;I)V

    return-void
.end method

.method public final onUpdate(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;[I)V
    .locals 4

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    array-length v0, p3

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v1, Lg59/b2;

    const-string v2, "widgets"

    invoke-direct {v1, v2, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v1}, [Lg59/b2;

    move-result-object v0

    const-string v1, "Log"

    const-string v2, "widget_draw: the widgets\' update ran (Android\'s update broadcast, a language change, or straight after a restore)"

    invoke-static {v2, v0, v1}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    invoke-super {p0, p1, p2, p3}, Lu6/cf;->onUpdate(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;[I)V

    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v1, Lk88/kq;

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lk88/kq;

    if-eqz v3, :cond_0

    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v1, Lg12/b;

    invoke-virtual {v0, v1, v2}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg12/b;

    if-eqz v0, :cond_0

    new-instance v1, Lk88/b4;

    invoke-direct {v1, p3, v3, p1, v2}, Lk88/b4;-><init>([ILk88/kq;Landroid/content/Context;Lp58/f;)V

    const/4 v3, 0x3

    invoke-static {v0, v2, v2, v1, v3}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    :cond_0
    return-void
.end method

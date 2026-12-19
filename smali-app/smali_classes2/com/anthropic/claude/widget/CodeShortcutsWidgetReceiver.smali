.class public final Lcom/anthropic/claude/widget/CodeShortcutsWidgetReceiver;
.super Lu6/cf;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# instance fields
.field public final CG:Lk88/ch;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lu6/cf;-><init>()V

    new-instance v0, Lk88/ch;

    invoke-direct {v0}, Lk88/ch;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/widget/CodeShortcutsWidgetReceiver;->CG:Lk88/ch;

    return-void
.end method


# virtual methods
.method public final D()Lu6/bv;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/widget/CodeShortcutsWidgetReceiver;->CG:Lk88/ch;

    return-object v0
.end method

.method public final G(Landroid/content/Context;)V
    .locals 5

    const-class v0, Lg12/b;

    const/4 v2, 0x0

    invoke-static {v0, v2}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg12/b;

    const-class v0, Lg12/j;

    invoke-static {v0, v2}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    new-instance v1, Ld37/dp;

    invoke-direct {v1, p1, p0}, Ld37/dp;-><init>(Landroid/content/Context;Lcom/anthropic/claude/widget/CodeShortcutsWidgetReceiver;)V

    const/4 v4, 0x2

    invoke-static {v3, v0, v2, v1, v4}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    return-void
.end method

.method public final onAppWidgetOptionsChanged(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;ILandroid/os/Bundle;)V
    .locals 0

    invoke-super {p0, p1, p2, p3, p4}, Lu6/cf;->onAppWidgetOptionsChanged(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;ILandroid/os/Bundle;)V

    invoke-virtual {p0, p1}, Lcom/anthropic/claude/widget/CodeShortcutsWidgetReceiver;->G(Landroid/content/Context;)V

    return-void
.end method

.method public final onEnabled(Landroid/content/Context;)V
    .locals 4

    invoke-super {p0, p1}, Landroid/appwidget/AppWidgetProvider;->onEnabled(Landroid/content/Context;)V

    const-class v0, Lg12/b;

    const/4 v2, 0x0

    invoke-static {v0, v2}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg12/b;

    new-instance v1, Li48/d;

    const/4 v3, 0x1

    invoke-direct {v1, p1, p0, v3}, Li48/d;-><init>(Landroid/content/Context;Lu6/cf;B)V

    const/4 v3, 0x3

    invoke-static {v0, v2, v2, v1, v3}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    invoke-virtual {p0, p1}, Lcom/anthropic/claude/widget/CodeShortcutsWidgetReceiver;->G(Landroid/content/Context;)V

    return-void
.end method

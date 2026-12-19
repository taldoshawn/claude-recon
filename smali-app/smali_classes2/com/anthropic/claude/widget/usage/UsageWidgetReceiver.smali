.class public final Lcom/anthropic/claude/widget/usage/UsageWidgetReceiver;
.super Lu6/cf;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# instance fields
.field public final CG:Lk92/k;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lu6/cf;-><init>()V

    new-instance v0, Lk92/k;

    invoke-direct {v0}, Lk92/k;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/widget/usage/UsageWidgetReceiver;->CG:Lk92/k;

    return-void
.end method


# virtual methods
.method public final D()Lu6/bv;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/widget/usage/UsageWidgetReceiver;->CG:Lk92/k;

    return-object v0
.end method

.method public final onDisabled(Landroid/content/Context;)V
    .locals 4

    invoke-super {p0, p1}, Landroid/appwidget/AppWidgetProvider;->onDisabled(Landroid/content/Context;)V

    const-class v0, Lg12/b;

    const/4 v2, 0x0

    invoke-static {v0, v2}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg12/b;

    new-instance v1, Lk89/z;

    const/4 v3, 0x1

    invoke-direct {v1, p0, v3}, Lk89/z;-><init>(Lu6/cf;B)V

    const/4 v3, 0x3

    invoke-static {v0, v2, v2, v1, v3}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    return-void
.end method

.method public final onEnabled(Landroid/content/Context;)V
    .locals 6

    invoke-super {p0, p1}, Landroid/appwidget/AppWidgetProvider;->onEnabled(Landroid/content/Context;)V

    const-class v0, Lk92/c0;

    const/4 v2, 0x0

    invoke-static {v0, v2}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk92/c0;

    check-cast v0, Lk92/bs;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lk92/bs;->C(Z)V

    invoke-virtual {v0}, Lk92/bs;->F()V

    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v3, Lg12/b;

    invoke-virtual {v0, v3, v2}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg12/b;

    new-instance v1, Lk89/z;

    const/4 v4, 0x2

    invoke-direct {v1, p0, v4}, Lk89/z;-><init>(Lu6/cf;B)V

    const/4 v5, 0x3

    invoke-static {v0, v2, v2, v1, v5}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    invoke-static {}, Lg16/p;->J()Lg16/m;

    move-result-object v0

    invoke-virtual {v0}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    invoke-virtual {v0, v3, v2}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg12/b;

    new-instance v1, Li48/d;

    invoke-direct {v1, p1, p0, v4}, Li48/d;-><init>(Landroid/content/Context;Lu6/cf;B)V

    invoke-static {v0, v2, v2, v1, v5}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    return-void
.end method

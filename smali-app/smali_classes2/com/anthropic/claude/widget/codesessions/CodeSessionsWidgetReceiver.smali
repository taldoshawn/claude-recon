.class public final Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetReceiver;
.super Lu6/cf;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# instance fields
.field public final CG:Lk89/c;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lu6/cf;-><init>()V

    new-instance v0, Lk89/c;

    invoke-direct {v0}, Lk89/c;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetReceiver;->CG:Lk89/c;

    return-void
.end method


# virtual methods
.method public final D()Lu6/bv;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/widget/codesessions/CodeSessionsWidgetReceiver;->CG:Lk89/c;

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

    new-instance v1, Ld27/w;

    const/16 v3, 0x1d

    invoke-direct {v1, p0, v3}, Ld27/w;-><init>(Ljava/lang/Object;B)V

    const/4 v3, 0x3

    invoke-static {v0, v2, v2, v1, v3}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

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

    new-instance v1, Lk89/z;

    invoke-direct {v1, p0, v2}, Lk89/z;-><init>(Lu6/cf;B)V

    const/4 v3, 0x3

    invoke-static {v0, v2, v2, v1, v3}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    return-void
.end method

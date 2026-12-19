.class public final Lcom/anthropic/claude/madewidget/ui/WidgetPickerActivity;
.super Lcom/anthropic/claude/ui/composeactivity/b;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# static fields
.field public static final synthetic KC:I


# instance fields
.field public final K5:Lp51/h;

.field public final K6:Lp51/h;

.field public final K7:Lp51/h;

.field public final K8:Lh9/cj;

.field public final K9:Lh9/cj;

.field public final KB:Lh9/cj;


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Lcom/anthropic/claude/ui/composeactivity/b;-><init>()V

    new-instance v0, Lh45/h;

    const/4 v1, 0x4

    invoke-direct {v0, p0, v1}, Lh45/h;-><init>(Lg16/p;B)V

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/madewidget/ui/WidgetPickerActivity;->K5:Lp51/h;

    new-instance v0, Lh45/h;

    const/4 v2, 0x5

    invoke-direct {v0, p0, v2}, Lh45/h;-><init>(Lg16/p;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/madewidget/ui/WidgetPickerActivity;->K6:Lp51/h;

    new-instance v0, Lh45/h;

    const/4 v2, 0x6

    invoke-direct {v0, p0, v2}, Lh45/h;-><init>(Lg16/p;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/madewidget/ui/WidgetPickerActivity;->K7:Lp51/h;

    const/4 v1, 0x0

    invoke-static {v1}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/madewidget/ui/WidgetPickerActivity;->K8:Lh9/cj;

    sget-object v0, Lp52/bb;->CF:Lp52/bb;

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/madewidget/ui/WidgetPickerActivity;->K9:Lh9/cj;

    invoke-static {v1}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/madewidget/ui/WidgetPickerActivity;->KB:Lh9/cj;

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

.method public final W(Lh88/bv;Ljava/lang/String;)V
    .locals 5

    const-class v0, Lh82/f4;

    const/4 v4, 0x0

    invoke-static {v0, v4}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lh82/f4;

    new-instance v0, Lh82/cn;

    check-cast p1, Lh81/j;

    iget-object v1, p1, Lh81/j;->B:Lh88/dd;

    invoke-direct {v0, v1, p2, v4}, Lh82/cn;-><init>(Lh88/dd;Ljava/lang/String;Z)V

    iget-object v1, v3, Lh82/f4;->H:Ld54/c1;

    invoke-virtual {v1, v0}, Ld54/c1;->B(Ljava/lang/Object;)V

    iget-object v0, v3, Lh82/f4;->G:Lg62/c;

    invoke-interface {v0}, Lg62/c;->B()J

    move-result-wide v0

    iget-object v2, v3, Lh82/f4;->J:Lh9/cg;

    invoke-virtual {v2, v0, v1}, Lh9/cg;->P(J)V

    invoke-virtual {v3}, Lh82/f4;->B()V

    invoke-static {p0, v4}, Lh82/f4;->F(Landroid/content/Context;Ljava/lang/String;)V

    return-void
.end method

.method public final moveTaskToBack(Z)Z
    .locals 1

    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    const/4 v0, 0x1

    return v0
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 4

    invoke-super {p0, p1}, Lcom/anthropic/claude/ui/composeactivity/b;->onCreate(Landroid/os/Bundle;)V

    const/4 v3, 0x0

    invoke-virtual {p0, v3}, Landroid/app/Activity;->setResult(I)V

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "appWidgetId"

    invoke-static {v0, v1, v3}, Lg28/c;->H(Landroid/content/Intent;Ljava/lang/String;I)I

    move-result v0

    invoke-static {p0}, Lz9/c0;->G(Lz9/b4;)Lz9/z;

    move-result-object v1

    new-instance v2, Lh93/cd;

    invoke-direct {v2, p0, v0}, Lh93/cd;-><init>(Lcom/anthropic/claude/madewidget/ui/WidgetPickerActivity;I)V

    const/4 v0, 0x3

    invoke-static {v1, v3, v3, v2, v0}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    return-void
.end method

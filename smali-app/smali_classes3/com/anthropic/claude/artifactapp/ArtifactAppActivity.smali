.class public final Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;
.super Lcom/anthropic/claude/ui/composeactivity/b;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# static fields
.field public static final synthetic KV:I


# instance fields
.field public final K5:Lp51/h;

.field public final K6:Lp51/h;

.field public final K7:Lp51/h;

.field public final K8:Lp51/h;

.field public final K9:Lp51/h;

.field public final KB:Lp51/h;

.field public final KC:Lp51/h;

.field public final KD:Lp51/h;

.field public final KF:Lh9/cj;

.field public KG:Ld79/r;

.field public KH:Lp80/n;

.field public KJ:Lp90/cx;

.field public final KK:Lh9/cf;

.field public KL:Ld79/b3;

.field public KM:Lg33/n;

.field public KN:Z

.field public KP:Li14/j;

.field public KQ:Lj83/h0;

.field public final KR:Lh9/cj;

.field public final KS:Lh9/cj;

.field public final KT:Lh9/cj;


# direct methods
.method public constructor <init>()V
    .locals 4

    invoke-direct {p0}, Lcom/anthropic/claude/ui/composeactivity/b;-><init>()V

    new-instance v0, Ld79/j;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Ld79/j;-><init>(Lg16/p;B)V

    const/4 v2, 0x1

    invoke-static {v2, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->K5:Lp51/h;

    new-instance v0, Ld79/j;

    invoke-direct {v0, p0, v2}, Ld79/j;-><init>(Lg16/p;B)V

    invoke-static {v2, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->K6:Lp51/h;

    new-instance v0, Ld79/j;

    const/4 v3, 0x2

    invoke-direct {v0, p0, v3}, Ld79/j;-><init>(Lg16/p;B)V

    invoke-static {v2, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->K7:Lp51/h;

    new-instance v0, Ld79/j;

    const/4 v3, 0x3

    invoke-direct {v0, p0, v3}, Ld79/j;-><init>(Lg16/p;B)V

    invoke-static {v2, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->K8:Lp51/h;

    new-instance v0, Ld79/j;

    const/4 v3, 0x4

    invoke-direct {v0, p0, v3}, Ld79/j;-><init>(Lg16/p;B)V

    invoke-static {v2, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->K9:Lp51/h;

    new-instance v0, Ld79/j;

    const/4 v3, 0x5

    invoke-direct {v0, p0, v3}, Ld79/j;-><init>(Lg16/p;B)V

    invoke-static {v2, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->KB:Lp51/h;

    new-instance v0, Ld79/j;

    const/4 v3, 0x6

    invoke-direct {v0, p0, v3}, Ld79/j;-><init>(Lg16/p;B)V

    invoke-static {v2, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->KC:Lp51/h;

    new-instance v0, Ld79/j;

    const/4 v3, 0x7

    invoke-direct {v0, p0, v3}, Ld79/j;-><init>(Lg16/p;B)V

    invoke-static {v2, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->KD:Lp51/h;

    invoke-static {v1}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->KF:Lh9/cj;

    new-instance v0, Lh9/cf;

    invoke-direct {v0, v1}, Lh9/cf;-><init>(I)V

    iput-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->KK:Lh9/cf;

    sget-object v0, Li14/g;->B:Li14/g;

    iput-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->KP:Li14/j;

    invoke-static {v1}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->KR:Lh9/cj;

    invoke-static {v1}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->KS:Lh9/cj;

    invoke-static {v1}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->KT:Lh9/cj;

    return-void
.end method


# virtual methods
.method public final B0(Ld79/r;Ld79/g;)Ljava/lang/Object;
    .locals 4

    iget-object v3, p2, Ld79/g;->CH:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p2, Ld79/g;->CK:Z

    if-eqz v0, :cond_0

    iget-object p1, p2, Ld79/g;->CG:Ld79/r;

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->K7:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    new-instance v1, Ld77/fr;

    const/4 v2, 0x3

    invoke-direct {v1, p0, p1, v2}, Ld77/fr;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object p1, p2, Ld79/g;->CG:Ld79/r;

    const/4 v2, 0x1

    iput-boolean v2, p2, Ld79/g;->CK:Z

    invoke-static {v0, v1, p2}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    iget-object p0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->K9:Lp51/h;

    invoke-interface {p0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh80/b1;

    iget-object v1, p1, Ld79/r;->C:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lh80/b1;->D(Ljava/lang/String;)Lh80/b0;

    move-result-object v0

    iget-boolean v0, v0, Lh80/b0;->C:Z

    if-nez v0, :cond_2

    const/4 v2, 0x1

    :cond_2
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public final B1()V
    .locals 2

    invoke-virtual {p0}, Lb6/s;->getLifecycle()Lz9/x;

    move-result-object v0

    invoke-virtual {v0}, Lz9/x;->C()Lz9/w;

    move-result-object v0

    sget-object v1, Lz9/w;->CJ:Lz9/w;

    invoke-virtual {v0, v1}, Lz9/w;->B(Lz9/w;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->B2(Ld79/r;)V

    return-void

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->KN:Z

    invoke-virtual {p0}, Landroid/app/Activity;->finishAndRemoveTask()V

    return-void
.end method

.method public final B2(Ld79/r;)V
    .locals 3

    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    if-nez p1, :cond_1

    invoke-static {p0}, Lf07/bv;->R(Landroid/app/Activity;)Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    goto :goto_0

    :cond_1
    iget-object v0, p1, Ld79/r;->C:Ljava/lang/String;

    iget-object v1, p1, Ld79/r;->D:Ljava/lang/String;

    sget-object v2, Lh59/c;->CJ:Lh59/c;

    invoke-static {p0, v2, v0, v1}, Lh69/p;->D(Landroid/content/Context;Lh59/c;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v0

    const-string v1, "com.anthropic.claude.artifactapp.extra.PIN"

    invoke-static {p1}, Ld79/p;->M(Ld79/r;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/high16 v1, 0x10000000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    :goto_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->KN:Z

    invoke-virtual {p0}, Landroid/app/Activity;->finishAndRemoveTask()V

    return-void
.end method

.method public final B3(Ld79/r;Ld70/bg;)Ljava/lang/Object;
    .locals 6

    iget-object v0, p2, Ld70/bg;->CG:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p2, Ld70/bg;->CH:Z

    if-nez v0, :cond_2

    invoke-virtual {p0}, Lb6/s;->getLifecycle()Lz9/x;

    move-result-object v0

    sget-object v1, Lp90/bm;->B:Lp98/f;

    sget-object v1, Lp96/q;->B:Lp91/d;

    iget-object v3, v1, Lp91/d;->CK:Lp91/d;

    invoke-interface {p2}, Lp58/f;->getContext()Lp58/k;

    move-result-object v1

    invoke-virtual {v3, v1}, Lp91/d;->FD(Lp58/k;)Z

    move-result v2

    sget-object v1, Lz9/w;->CJ:Lz9/w;

    if-nez v2, :cond_1

    invoke-virtual {v0}, Lz9/x;->C()Lz9/w;

    move-result-object v4

    sget-object v5, Lz9/w;->CF:Lz9/w;

    if-eq v4, v5, :cond_0

    invoke-virtual {v0}, Lz9/x;->C()Lz9/w;

    move-result-object v4

    invoke-virtual {v4, v1}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v4

    if-ltz v4, :cond_1

    invoke-virtual {p0, p1}, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->B2(Ld79/r;)V

    goto :goto_0

    :cond_0
    new-instance v0, Landroidx/lifecycle/LifecycleDestroyedException;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    new-instance v4, Ld38/gf;

    const/4 v5, 0x7

    invoke-direct {v4, p0, p1, v5}, Ld38/gf;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v5, 0x1

    iput-boolean v5, p2, Ld70/bg;->CH:Z

    move-object v5, p2

    invoke-static/range {v0 .. v5}, Ll58/b;->BZ(Lz9/x;Lz9/w;ZLp90/b4;Lp69/b;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_2

    return-object v1

    :cond_2
    :goto_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public final B4(Lg16/b2;Ld79/r;Z)V
    .locals 6

    iget-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->KJ:Lp90/cx;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lp90/cm;->F()Z

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    :cond_0
    iget-boolean v0, p2, Ld79/r;->F:Z

    if-nez v0, :cond_2

    :cond_1
    return-void

    :cond_2
    invoke-static {p0}, Lz9/c0;->G(Lz9/b4;)Lz9/z;

    move-result-object v0

    new-instance v3, Ld37/hw;

    move-object v4, p1

    move-object v5, p2

    move p1, p3

    const/4 p2, 0x5

    invoke-direct/range {v3 .. v8}, Ld37/hw;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZB)V

    const/4 v1, 0x0

    const/4 v2, 0x3

    invoke-static {v0, v1, v1, v3, v2}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->KJ:Lp90/cx;

    return-void
.end method

.method public final B5(Lg16/b2;)V
    .locals 1

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    new-instance v0, Lg53/f;

    invoke-direct {v0, p1}, Lg53/f;-><init>(Lg16/b2;)V

    :cond_0
    iget-object p0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->KF:Lh9/cj;

    invoke-virtual {p0, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public final B6(Landroid/content/Intent;)V
    .locals 9

    invoke-virtual {p1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v0

    invoke-static {v0}, Ld72/rf;->BF(Landroid/net/Uri;)Ld79/r;

    move-result-object v1

    const-string v0, "com.anthropic.claude.artifactapp.extra.LABEL"

    invoke-static {p1, v0}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v0, "com.anthropic.claude.artifactapp.extra.ICON"

    invoke-static {p1, v0}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v0, "com.anthropic.claude.artifactapp.extra.TINT"

    invoke-static {p1, v0}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v0, "com.anthropic.claude.artifactapp.extra.SHAPE"

    invoke-static {p1, v0}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v1, :cond_0

    if-eqz v2, :cond_0

    new-instance v0, Ld79/s;

    invoke-direct/range {v0 .. v5}, Ld79/s;-><init>(Ld79/r;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    return-void

    :cond_1
    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object v4

    const/4 v8, 0x0

    invoke-virtual {p1, v8}, Landroid/content/Intent;->replaceExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    invoke-static {p0}, Lz9/c0;->G(Lz9/b4;)Lz9/z;

    move-result-object v7

    new-instance v1, Ld40/l;

    move-object v2, p0

    move-object v3, p1

    move-object v5, v0

    const/16 v6, 0x16

    invoke-direct/range {v1 .. v6}, Ld40/l;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v0, 0x3

    invoke-static {v7, v8, v8, v1, v0}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    return-void
.end method

.method public final P(Z)V
    .locals 1

    if-eqz p1, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->KB:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li51/m;

    invoke-virtual {v0, p0}, Li51/m;->H(Lcom/anthropic/claude/ui/composeactivity/b;)V

    :cond_0
    return-void
.end method

.method public final W(Ll01/bd;Ld79/r;Lh9/m;I)V
    .locals 8

    .line 1
    check-cast p3, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x6263257c

    .line 4
    .line 5
    .line 6
    invoke-virtual {p3, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p3, p1, p4, p4}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p3, p2, p4, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {p3, p0, p4, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-static {p3, v0}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    new-instance v0, Ld72/px;

    .line 28
    .line 29
    const/16 v1, 0x14

    .line 30
    .line 31
    invoke-direct {v0, v1}, Ld72/px;-><init>(B)V

    .line 32
    .line 33
    .line 34
    const/4 v1, 0x0

    .line 35
    invoke-static {p3, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    check-cast v1, Lp69/b;

    .line 40
    .line 41
    new-instance v0, Ld79/c;

    .line 42
    .line 43
    invoke-direct {v0, p1, p0, p2}, Ld79/c;-><init>(Ll01/bd;Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;Ld79/r;)V

    .line 44
    .line 45
    .line 46
    const v2, 0x662845bc

    .line 47
    .line 48
    .line 49
    invoke-static {v2, v0, p3}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    move-object v4, p3

    .line 54
    const/4 v0, 0x0

    .line 55
    const/4 v2, 0x0

    .line 56
    const/16 v5, 0xc36

    .line 57
    .line 58
    const/4 v6, 0x4

    .line 59
    invoke-static/range {v0 .. v6}, Ld37/gm;->D(Lg74/b1;Lp69/b;Ld98/dt9;Li9/d;Lh9/m;II)V

    .line 60
    .line 61
    .line 62
    goto :goto_0

    .line 63
    :cond_0
    invoke-virtual {p3}, Lh9/bf;->C4()V

    .line 64
    .line 65
    .line 66
    :goto_0
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    .line 67
    .line 68
    .line 69
    move-result-object v0

    .line 70
    if-eqz v0, :cond_1

    .line 71
    .line 72
    new-instance v7, Lb00/q;

    .line 73
    .line 74
    move p3, p4

    .line 75
    const/16 p4, 0x1c

    .line 76
    .line 77
    invoke-direct/range {v7 .. v12}, Lb00/q;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    .line 78
    .line 79
    .line 80
    iput-object v7, v0, Lh9/ct;->F:Lp69/j;

    .line 81
    .line 82
    :cond_1
    return-void
.end method

.method public final X()Lg16/b2;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->KF:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg53/f;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lg53/f;->B:Lg16/b2;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final Z(Ld79/r;Ld79/g;)Ljava/lang/Object;
    .locals 4

    iget-object v3, p2, Ld79/g;->CH:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p2, Ld79/g;->CK:Z

    if-eqz v0, :cond_0

    iget-object p1, p2, Ld79/g;->CG:Ld79/r;

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->K7:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    new-instance v1, Ld77/p;

    const/4 v2, 0x3

    invoke-direct {v1, p0, p1, v2}, Ld77/p;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object p1, p2, Ld79/g;->CG:Ld79/r;

    const/4 v2, 0x1

    iput-boolean v2, p2, Ld79/g;->CK:Z

    invoke-static {v0, v1, p2}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    iget-object p0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->K9:Lp51/h;

    invoke-interface {p0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh80/b1;

    iget-object v1, p1, Ld79/r;->C:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lh80/b1;->D(Ljava/lang/String;)Lh80/b0;

    move-result-object v0

    iget-boolean v0, v0, Lh80/b0;->C:Z

    if-nez v0, :cond_2

    const/4 v2, 0x1

    :cond_2
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 7

    invoke-super {p0, p1}, Lcom/anthropic/claude/ui/composeactivity/b;->onCreate(Landroid/os/Bundle;)V

    sget-object v0, Lk56/n4;->P:Lk56/c2;

    invoke-virtual {v0, p0}, Lk56/c2;->G(Lb6/s;)Lk56/n4;

    move-result-object v0

    invoke-virtual {v0}, Lk56/n4;->C()V

    sget-object v0, Lg16/q;->C:Lg16/m;

    const/4 v6, 0x0

    if-nez v0, :cond_0

    invoke-virtual {p0, v6}, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->B2(Ld79/r;)V

    return-void

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->KB:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li51/m;

    sget-object v1, Li51/s;->CH:Li51/s;

    invoke-virtual {v0, p0, v1}, Li51/m;->C(Lcom/anthropic/claude/ui/composeactivity/b;Li51/t;)V

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v0

    invoke-static {v0}, Ld72/rf;->BF(Landroid/net/Uri;)Ld79/r;

    move-result-object v3

    if-nez v3, :cond_1

    invoke-virtual {p0, v6}, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->B2(Ld79/r;)V

    return-void

    :cond_1
    iput-object v3, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->KG:Ld79/r;

    new-instance v4, Lj83/h0;

    iget-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->KC:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc68/b1;

    new-instance v1, Ld2/fs;

    const/16 v2, 0xf

    invoke-direct {v1, p0, v6, v2}, Ld2/fs;-><init>(Ljava/lang/Object;ZB)V

    const/16 v2, 0x1c

    invoke-direct {v4, v0, v1, v2}, Lj83/h0;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object v4, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->KQ:Lj83/h0;

    if-nez p1, :cond_2

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Intent;->getFlags()I

    move-result v0

    const/high16 v1, 0x100000

    and-int/2addr v0, v1

    const/4 v1, 0x1

    if-eqz v0, :cond_3

    :cond_2
    const/4 v1, 0x0

    :cond_3
    if-eqz v1, :cond_4

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iput-object v0, v4, Lj83/h0;->CJ:Ljava/lang/Object;

    :cond_4
    if-eqz v1, :cond_5

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "com.anthropic.claude.artifactapp.extra.PIN"

    invoke-static {v0, v1}, Lg28/c;->R(Landroid/content/Intent;Ljava/lang/String;)Z

    move-result v0

    const/4 v5, 0x1

    if-eqz v0, :cond_6

    :cond_5
    const/4 v5, 0x0

    :cond_6
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->B6(Landroid/content/Intent;)V

    invoke-virtual {p0}, Lb6/s;->getOnBackPressedDispatcher()Lb6/bl;

    move-result-object v0

    new-instance v1, Ld72/r5;

    const/16 v2, 0x9

    invoke-direct {v1, v3, p0, v2}, Ld72/r5;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v2, 0x2

    invoke-static {v0, p0, v1, v2}, Lc00/h;->F(Lb6/bl;Lz9/b4;Lp69/g;I)Lb6/bm;

    invoke-static {p0}, Lz9/c0;->G(Lz9/b4;)Lz9/z;

    move-result-object v0

    new-instance v1, Ld79/h;

    invoke-direct {v1, p0, v3, v4, v5}, Ld79/h;-><init>(Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;Ld79/r;Lj83/h0;Z)V

    const/4 v2, 0x3

    invoke-static {v0, v6, v6, v1, v2}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    iget-object v0, p0, Lcom/anthropic/claude/ui/composeactivity/b;->CG:Lz9/b4;

    invoke-static {p0, v0}, Ll01/b;->J(Lcom/anthropic/claude/ui/composeactivity/b;Lz9/b4;)Ll01/bd;

    move-result-object v0

    const-class v1, Lk62/b;

    invoke-static {v1, v6}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lk62/b;

    new-instance v2, Ld79/c;

    invoke-direct {v2, p0, v0, v3}, Ld79/c;-><init>(Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;Ll01/bd;Ld79/r;)V

    new-instance v0, Li9/d;

    const/4 v3, 0x1

    const v4, -0x483980b8

    invoke-direct {v0, v4, v2, v3}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    invoke-static {p0, v1, v0}, Lk30/b;->B9(Lcom/anthropic/claude/ui/composeactivity/b;Lk62/b;Li9/d;)V

    return-void
.end method

.method public final onNewIntent(Landroid/content/Intent;)V
    .locals 3

    invoke-super {p0, p1}, Lb6/s;->onNewIntent(Landroid/content/Intent;)V

    iget-object v2, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->KQ:Lj83/h0;

    if-eqz v2, :cond_1

    invoke-virtual {p0}, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->X()Lg16/b2;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    :cond_0
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, v2, Lj83/h0;->CJ:Ljava/lang/Object;

    :cond_1
    invoke-virtual {p0, p1}, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->B6(Landroid/content/Intent;)V

    return-void
.end method

.method public final onPause()V
    .locals 3

    invoke-super {p0}, Lcom/anthropic/claude/ui/composeactivity/b;->onPause()V

    iget-object v2, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->KG:Ld79/r;

    if-eqz v2, :cond_1

    iget-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->KM:Lg33/n;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lg33/n;->D()Z

    move-result v0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->K9:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh80/b1;

    iget-object v1, v2, Ld79/r;->C:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lh80/b1;->D(Ljava/lang/String;)Lh80/b0;

    move-result-object v0

    iget-boolean v0, v0, Lh80/b0;->C:Z

    :goto_0
    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    move-result v1

    if-eqz v1, :cond_1

    iget-boolean v1, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->KN:Z

    if-nez v1, :cond_1

    if-eqz v0, :cond_1

    invoke-static {p0}, Lf07/bv;->R(Landroid/app/Activity;)Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    :cond_1
    return-void
.end method

.method public final onResume()V
    .locals 4

    invoke-super {p0}, Lcom/anthropic/claude/ui/composeactivity/b;->onResume()V

    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->K8:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld59/h;

    invoke-virtual {v0}, Ld59/h;->F()Z

    move-result v0

    if-nez v0, :cond_3

    invoke-virtual {p0}, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->X()Lg16/b2;

    move-result-object v0

    if-eqz v0, :cond_3

    new-instance v1, Lg53/f;

    invoke-direct {v1, v0}, Lg53/f;-><init>(Lg16/b2;)V

    invoke-virtual {v0}, Lg16/b2;->K()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    :cond_0
    const/4 v2, 0x0

    if-eqz v1, :cond_1

    iget-object v2, v1, Lg53/f;->B:Lg16/b2;

    :cond_1
    if-eqz v2, :cond_3

    iget-object v3, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->KG:Ld79/r;

    if-eqz v3, :cond_3

    iget-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->KL:Ld79/b3;

    if-eqz v0, :cond_3

    invoke-virtual {v0, v3}, Ld79/b3;->D(Ld79/r;)Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_3

    iget-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->KQ:Lj83/h0;

    if-eqz v0, :cond_2

    invoke-virtual {v0, v3}, Lj83/h0;->BK(Ld79/r;)V

    :cond_2
    const-class v0, Ld38/cn;

    const/4 v1, 0x0

    invoke-virtual {v2, v0, v1}, Lg16/b2;->G(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld38/cn;

    check-cast v0, Ld38/cl;

    invoke-virtual {v0}, Ld38/cl;->K()V

    invoke-virtual {p0, v2, v3, v1}, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->B4(Lg16/b2;Ld79/r;Z)V

    :cond_3
    return-void
.end method

.method public final onStart()V
    .locals 3

    invoke-super {p0}, Lcom/anthropic/claude/ui/composeactivity/b;->onStart()V

    iget-object v2, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->KG:Ld79/r;

    if-eqz v2, :cond_0

    invoke-virtual {p0}, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->X()Lg16/b2;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lg16/b2;->K()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->K6:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg56/b9;

    invoke-static {v2, p0, v0}, Ld79/p;->C(Ld79/r;Landroid/content/Context;Lg56/g;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->K9:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh80/b1;

    iget-object v1, v2, Ld79/r;->C:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lh80/b1;->D(Ljava/lang/String;)Lh80/b0;

    move-result-object v0

    iget-boolean v0, v0, Lh80/b0;->C:Z

    if-nez v0, :cond_1

    iget-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->KL:Ld79/b3;

    if-eqz v0, :cond_0

    invoke-virtual {v0, v2}, Ld79/b3;->D(Ld79/r;)Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    return-void

    :cond_1
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->B5(Lg16/b2;)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->B2(Ld79/r;)V

    return-void
.end method

.method public final onStop()V
    .locals 2

    invoke-super {p0}, Landroid/app/Activity;->onStop()V

    iget-object v0, p0, Lcom/anthropic/claude/artifactapp/ArtifactAppActivity;->KQ:Lj83/h0;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    iput-object v1, v0, Lj83/h0;->CJ:Ljava/lang/Object;

    :cond_0
    return-void
.end method

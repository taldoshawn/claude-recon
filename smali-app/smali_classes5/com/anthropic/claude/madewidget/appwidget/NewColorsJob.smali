.class public final Lcom/anthropic/claude/madewidget/appwidget/NewColorsJob;
.super Landroid/app/job/JobService;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# static fields
.field public static final synthetic CF:I


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/app/job/JobService;-><init>()V

    return-void
.end method


# virtual methods
.method public final onStartJob(Landroid/app/job/JobParameters;)Z
    .locals 4

    invoke-virtual {p0}, Landroid/app/Service;->getApplication()Landroid/app/Application;

    move-result-object v0

    instance-of v0, v0, Lg16/p;

    const/4 v2, 0x0

    if-nez v0, :cond_0

    return v2

    :cond_0
    const-class v0, Lh82/f;

    invoke-static {v0, v2}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh82/f;

    new-instance v1, Lh82/c8;

    const/4 v3, 0x1

    invoke-direct {v1, v3, v2}, Lp60/l;-><init>(ILp58/f;)V

    invoke-virtual {v0, v1}, Lh82/f;->K(Lp69/g;)Lp90/cx;

    move-result-object v0

    new-instance v1, Lh41/q;

    const/16 v2, 0x19

    invoke-direct {v1, p0, p1, v2}, Lh41/q;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v0, v1}, Lp90/cm;->BM(Lp69/g;)Lp90/bp;

    return v3
.end method

.method public final onStopJob(Landroid/app/job/JobParameters;)Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

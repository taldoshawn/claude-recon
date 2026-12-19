.class public final Lcom/anthropic/claude/notification/NotificationAnswerActivity;
.super Lb6/s;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/anthropic/claude/notification/NotificationAnswerActivity$b;
    }
.end annotation


# static fields
.field public static final CP:J

.field public static final JX:J

.field public static final JZ:J

.field public static final K0:J

.field public static final K1:J

.field public static final synthetic K2:I


# instance fields
.field public final CF:Lp51/h;

.field public final CG:Lp51/h;

.field public final CH:Lp51/h;

.field public final CJ:Lp51/h;

.field public final CK:Lz9/c7;

.field public CL:Z

.field public CM:Lp90/c7;

.field public final CN:Lp90/b0;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    sget-object v0, Lp80/j;->CG:Lp80/h;

    sget-object v0, Lp80/m;->CK:Lp80/m;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v1

    sput-wide v1, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->CP:J

    sget-object v3, Lp80/m;->CJ:Lp80/m;

    const/16 v1, 0x1f4

    invoke-static {v1, v3}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v1

    sput-wide v1, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->JX:J

    const/4 v1, 0x3

    invoke-static {v1, v0}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->JZ:J

    const/16 v0, 0x5dc

    invoke-static {v0, v3}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->K0:J

    const/16 v0, 0x64

    invoke-static {v0, v3}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->K1:J

    return-void
.end method

.method public constructor <init>()V
    .locals 6

    invoke-direct {p0}, Lb6/s;-><init>()V

    new-instance v0, Lh45/h;

    const/16 v1, 0xd

    invoke-direct {v0, p0, v1}, Lh45/h;-><init>(Lg16/p;B)V

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->CF:Lp51/h;

    new-instance v0, Lh45/h;

    const/16 v2, 0xe

    invoke-direct {v0, p0, v2}, Lh45/h;-><init>(Lg16/p;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->CG:Lp51/h;

    new-instance v0, Lh45/h;

    const/16 v2, 0xf

    invoke-direct {v0, p0, v2}, Lh45/h;-><init>(Lg16/p;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->CH:Lp51/h;

    new-instance v0, Lh45/h;

    const/16 v2, 0x10

    invoke-direct {v0, p0, v2}, Lh45/h;-><init>(Lg16/p;B)V

    invoke-static {v1, v0}, Lp51/j;->C(ILp69/b;)Lp51/h;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->CJ:Lp51/h;

    new-instance v3, Li34/t;

    invoke-direct {v3, p0, v1}, Li34/t;-><init>(Lcom/anthropic/claude/notification/NotificationAnswerActivity;B)V

    new-instance v4, Lz9/c7;

    const-class v0, Lcom/anthropic/claude/notification/NotificationAnswerActivity$b;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    new-instance v1, Li34/t;

    const/4 v2, 0x2

    invoke-direct {v1, p0, v2}, Li34/t;-><init>(Lcom/anthropic/claude/notification/NotificationAnswerActivity;B)V

    new-instance v2, Li34/t;

    const/4 v5, 0x3

    invoke-direct {v2, p0, v5}, Li34/t;-><init>(Lcom/anthropic/claude/notification/NotificationAnswerActivity;B)V

    invoke-direct {v4, v0, v1, v3, v2}, Lz9/c7;-><init>(Lp77/c;Lp69/b;Lp69/b;Lp69/b;)V

    iput-object v4, p0, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->CK:Lz9/c7;

    invoke-static {}, Lp90/b9;->C()Lp90/b0;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->CN:Lp90/b0;

    return-void
.end method

.method public static synthetic K(Lcom/anthropic/claude/notification/NotificationAnswerActivity;Landroid/content/Intent;Ld59/m;)V
    .locals 2

    sget-object v0, Ld59/m;->CG:Ld59/m;

    const/4 v1, 0x0

    if-ne p2, v0, :cond_0

    invoke-static {p1}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->N(Landroid/content/Intent;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v1, 0x1

    :cond_0
    invoke-virtual {p0, p1, p2, v1}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->H(Landroid/content/Intent;Ld59/m;Z)V

    return-void
.end method

.method public static N(Landroid/content/Intent;)Z
    .locals 2

    const-string v0, "com.anthropic.claude.notification.CAME_LOCKED"

    const/4 v1, 0x0

    invoke-static {p0, v0, v1}, Lg28/c;->D(Landroid/content/Intent;Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method


# virtual methods
.method public final H(Landroid/content/Intent;Ld59/m;Z)V
    .locals 5

    if-eqz p3, :cond_0

    :try_start_0
    sget v0, Lcom/anthropic/claude/notification/HubPermissionActionReceiver;->CK:I

    invoke-static {p0, p1}, Lh02/bk;->BP(Lcom/anthropic/claude/notification/NotificationAnswerActivity;Landroid/content/Intent;)V

    :cond_0
    invoke-virtual {p0, p1}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->V(Landroid/content/Intent;)Lp69/g;

    move-result-object p0

    if-eqz p0, :cond_1

    invoke-interface {p0, p2}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :cond_1
    return-void

    :catch_0
    move-exception v4

    new-instance v3, Lcom/anthropic/claude/core/telemetry/SilentException;

    invoke-static {v4}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "NotificationAnswerActivity: sending or refusing a notification answer threw ("

    const-string v2, ")"

    invoke-static {v1, v0, v2}, Ld54/ss;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v3, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    invoke-static {v3, v4}, Lf04/ds;->BW(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    const/4 v0, 0x0

    const/4 v1, 0x7

    invoke-static {v3, v0, v0, v1}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V

    return-void
.end method

.method public final L(Lp69/g;Lp69/g;)V
    .locals 8

    invoke-virtual {p0}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->R()Lcom/anthropic/claude/notification/NotificationAnswerActivity$b;

    move-result-object v0

    iget-object v6, v0, Lcom/anthropic/claude/notification/NotificationAnswerActivity$b;->C:Ljava/util/ArrayList;

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v7

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v7, :cond_1

    invoke-virtual {v6, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    add-int/lit8 v2, v2, 0x1

    invoke-interface {p1, v5}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->R()Lcom/anthropic/claude/notification/NotificationAnswerActivity$b;

    move-result-object v0

    iget-object v0, v0, Lcom/anthropic/claude/notification/NotificationAnswerActivity$b;->C:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    invoke-virtual {p0}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->R()Lcom/anthropic/claude/notification/NotificationAnswerActivity$b;

    move-result-object v0

    iget-object v0, v0, Lcom/anthropic/claude/notification/NotificationAnswerActivity$b;->C:Ljava/util/ArrayList;

    invoke-static {v0, v4}, Lp52/b7;->BB(Ljava/util/Collection;Ljava/lang/Iterable;)V

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result p1

    const/4 v2, 0x0

    :goto_1
    if-ge v2, p1, :cond_2

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v2, v2, 0x1

    check-cast v0, Landroid/content/Intent;

    invoke-interface {p2, v0}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ld59/m;

    invoke-static {p0, v0, v1}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->K(Lcom/anthropic/claude/notification/NotificationAnswerActivity;Landroid/content/Intent;Ld59/m;)V

    goto :goto_1

    :cond_2
    invoke-virtual {p0}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->P()V

    return-void
.end method

.method public final M(Landroid/content/Intent;Li34/s;)Ljava/lang/Object;
    .locals 9

    iget-object v3, p2, Li34/s;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p2, Li34/s;->CJ:B

    const/4 v7, 0x1

    if-eqz v0, :cond_0

    if-eq v0, v7, :cond_7

    return-object v3

    :cond_0
    iget-object v5, p0, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->CF:Lp51/h;

    sget-object v6, Lp59/b;->CF:Lp59/b;

    const/4 v8, 0x2

    if-eqz p1, :cond_9

    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    const-string v1, "com.anthropic.claude.action.ARTIFACT_ACCESS_APPROVE"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    const-string v1, "com.anthropic.claude.action.ARTIFACT_ACCESS_DECLINE"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    :cond_1
    move-object v1, p1

    :cond_2
    const/4 v3, 0x0

    if-eqz v1, :cond_3

    new-instance v3, Li34/b;

    invoke-direct {v3, v1}, Li34/b;-><init>(Landroid/content/Intent;)V

    :cond_3
    const-string v0, "com.anthropic.claude.intent.extra.CCR_APPROVE_CARD_TEXT"

    invoke-static {p1, v0}, Lg28/c;->K(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_8

    invoke-static {p0, v4}, Lf04/dp;->CN(Landroid/content/ContextWrapper;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_4

    const/4 v4, 0x0

    :cond_4
    if-eqz v4, :cond_8

    invoke-interface {v5}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld59/h;

    const v2, 0x7f1417db

    if-eqz v3, :cond_5

    iget-boolean v1, v3, Li34/b;->CJ:Z

    if-nez v1, :cond_5

    const v2, 0x7f1417f7

    :cond_5
    invoke-static {p0, v2}, Lg35/f;->F(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v2

    const v5, 0x7f1417da

    if-eqz v3, :cond_6

    iget-boolean v1, v3, Li34/b;->CJ:Z

    const v5, 0x7f1417cd

    if-nez v1, :cond_6

    const v5, 0x7f140093

    :cond_6
    invoke-static {p0, v5}, Lg35/f;->F(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v3

    iput-byte v7, p2, Li34/s;->CJ:B

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v5, Ld59/g;

    invoke-direct {v5, v0, p2, v8}, Ld59/g;-><init>(Ld59/h;Lp58/f;B)V

    move-object v1, p0

    invoke-virtual/range {v0 .. v5}, Ld59/h;->M(Lb6/s;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ld59/g;)Ljava/lang/Enum;

    move-result-object v3

    if-eq v3, v6, :cond_b

    :cond_7
    check-cast v3, Ld59/bg;

    if-eqz v3, :cond_8

    return-object v3

    :cond_8
    sget-object v0, Ld59/bg;->CH:Ld59/bg;

    return-object v0

    :cond_9
    invoke-interface {v5}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ld59/h;

    const v0, 0x7f140092

    invoke-static {p0, v0}, Lg35/f;->F(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v4

    const v0, 0x7f140093

    invoke-static {p0, v0}, Lg35/f;->F(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v0

    iput-byte v8, p2, Li34/s;->CJ:B

    invoke-virtual {v3}, Ld59/h;->F()Z

    move-result v1

    if-nez v1, :cond_a

    sget-object v0, Ld59/bg;->CF:Ld59/bg;

    goto :goto_0

    :cond_a
    new-instance v1, Ld59/g;

    invoke-direct {v1, v3, p2, v7}, Ld59/g;-><init>(Ld59/h;Lp58/f;B)V

    invoke-virtual {v3, p0, v4, v0, v1}, Ld59/h;->L(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ld59/g;)Ljava/lang/Enum;

    move-result-object v0

    :goto_0
    if-ne v0, v6, :cond_c

    :cond_b
    return-object v6

    :cond_c
    return-object v0
.end method

.method public final P()V
    .locals 1

    invoke-virtual {p0}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->R()Lcom/anthropic/claude/notification/NotificationAnswerActivity$b;

    move-result-object v0

    iget-object v0, v0, Lcom/anthropic/claude/notification/NotificationAnswerActivity$b;->C:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroid/app/Activity;->isFinishing()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    :cond_0
    return-void
.end method

.method public final Q()Lg62/c;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->CH:Lp51/h;

    invoke-interface {p0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg62/c;

    return-object v0
.end method

.method public final R()Lcom/anthropic/claude/notification/NotificationAnswerActivity$b;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->CK:Lz9/c7;

    invoke-virtual {p0}, Lz9/c7;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/notification/NotificationAnswerActivity$b;

    return-object v0
.end method

.method public final S(Landroid/content/Intent;)I
    .locals 6

    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    const-string v1, "com.anthropic.claude.action.ARTIFACT_ACCESS_APPROVE"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    const-string v1, "com.anthropic.claude.action.ARTIFACT_ACCESS_DECLINE"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    :cond_0
    move-object v1, p1

    :cond_1
    const/4 v0, 0x0

    if-eqz v1, :cond_2

    new-instance v0, Li34/b;

    invoke-direct {v0, v1}, Li34/b;-><init>(Landroid/content/Intent;)V

    :cond_2
    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v0, :cond_5

    sget-object v1, Lg40/c;->B:Ljava/util/HashMap;

    iget v0, v0, Li34/b;->CK:I

    const-class v1, Landroid/app/NotificationManager;

    invoke-virtual {p0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/app/NotificationManager;

    const/4 v2, 0x0

    if-eqz v1, :cond_3

    invoke-static {v1, v0}, Lg40/c;->D(Landroid/app/NotificationManager;I)Landroid/app/Notification;

    move-result-object v0

    if-eqz v0, :cond_3

    iget-object v2, v0, Landroid/app/Notification;->actions:[Landroid/app/Notification$Action;

    :cond_3
    if-eqz v2, :cond_4

    array-length v0, v2

    if-eqz v0, :cond_4

    return v5

    :cond_4
    return v4

    :cond_5
    sget v0, Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionReceiver;->CK:I

    invoke-virtual {p0}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->Q()Lg62/c;

    move-result-object p0

    invoke-interface {p0}, Lg62/c;->F()Lp80/n;

    move-result-object v0

    iget-wide v0, v0, Lp80/n;->CF:J

    invoke-static {p1}, Lf07/l;->BG(Landroid/content/Intent;)Lg42/h;

    move-result-object v2

    if-eqz v2, :cond_7

    iget-wide v2, v2, Lg42/h;->C:J

    cmp-long v0, v0, v2

    if-gez v0, :cond_6

    return v5

    :cond_6
    return v4

    :cond_7
    const/4 v0, 0x0

    return v0
.end method

.method public final T(Landroid/content/Intent;)V
    .locals 6

    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    const-string v1, "com.anthropic.claude.action.ARTIFACT_ACCESS_APPROVE"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    const-string v1, "com.anthropic.claude.action.ARTIFACT_ACCESS_DECLINE"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    :cond_0
    move-object v1, p1

    :cond_1
    const/4 v0, 0x0

    if-eqz v1, :cond_2

    new-instance v0, Li34/b;

    invoke-direct {v0, v1}, Li34/b;-><init>(Landroid/content/Intent;)V

    :cond_2
    if-eqz v0, :cond_3

    :try_start_0
    sget-object v1, Lg40/c;->B:Ljava/util/HashMap;

    iget v2, v0, Li34/b;->CK:I

    const-class v0, Landroid/app/NotificationManager;

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/NotificationManager;

    if-eqz v0, :cond_4

    invoke-static {v0, v2}, Lg40/c;->D(Landroid/app/NotificationManager;I)Landroid/app/Notification;

    move-result-object v0

    if-eqz v0, :cond_4

    iget-object v0, v0, Landroid/app/Notification;->contentIntent:Landroid/app/PendingIntent;

    if-eqz v0, :cond_4

    invoke-static {v0, p0}, Lf07/bv;->C4(Landroid/app/PendingIntent;Lcom/anthropic/claude/notification/NotificationAnswerActivity;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    goto :goto_0

    :cond_3
    sget v0, Lcom/anthropic/claude/code/remote/notification/CCRPermissionActionReceiver;->CK:I

    invoke-static {p1}, Lf07/l;->BH(Landroid/content/Intent;)Lf24/c;

    move-result-object p1

    iget-object v4, p1, Lf24/c;->C:Ljava/lang/String;

    if-eqz v4, :cond_4

    :try_start_1
    sget-object v0, Lg42/bd;->B:Ljava/lang/Object;

    iget v5, p1, Lf24/c;->L:I

    const-class v0, Landroid/app/NotificationManager;

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/app/NotificationManager;

    if-eqz v2, :cond_4

    sget-object v3, Lg42/bd;->B:Ljava/lang/Object;

    monitor-enter v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-static {v2, v5, v4}, Lg42/bd;->Z(Landroid/app/NotificationManager;ILjava/lang/String;)Landroid/app/Notification;

    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    monitor-exit v3

    if-eqz v0, :cond_4

    iget-object v0, v0, Landroid/app/Notification;->contentIntent:Landroid/app/PendingIntent;

    if-eqz v0, :cond_4

    invoke-static {v0, p0}, Lf07/bv;->C4(Landroid/app/PendingIntent;Lcom/anthropic/claude/notification/NotificationAnswerActivity;)V

    goto :goto_0

    :catchall_0
    move-exception v0

    monitor-exit v3

    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    :cond_4
    :goto_0
    return-void
.end method

.method public final V(Landroid/content/Intent;)Lp69/g;
    .locals 5

    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    if-eqz v3, :cond_3

    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result v0

    sparse-switch v0, :sswitch_data_0

    goto :goto_0

    :sswitch_0
    const-string v0, "com.anthropic.claude.action.HUB_PERMISSION_APPROVE"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :sswitch_1
    const-string v0, "com.anthropic.claude.action.HUB_PERMISSION_DENY_WITH_COMMENT"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    :cond_0
    new-instance v0, Li34/q;

    const/4 v1, 0x2

    invoke-direct {v0, p0, p1, v1}, Li34/q;-><init>(Lcom/anthropic/claude/notification/NotificationAnswerActivity;Landroid/content/Intent;B)V

    return-object v0

    :sswitch_2
    const-string v0, "com.anthropic.claude.action.CCR_PERMISSION_APPROVE"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :sswitch_3
    const-string v0, "com.anthropic.claude.action.CCR_PERMISSION_DENY_WITH_COMMENT"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :sswitch_4
    const-string v0, "com.anthropic.claude.action.SESSION_QUESTION_REPLY"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    :sswitch_5
    const-string v0, "com.anthropic.claude.action.SESSION_REPLY"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    :cond_1
    new-instance v0, Li34/q;

    invoke-direct {v0, p0, p1, v4}, Li34/q;-><init>(Lcom/anthropic/claude/notification/NotificationAnswerActivity;Landroid/content/Intent;B)V

    return-object v0

    :sswitch_6
    const-string v0, "com.anthropic.claude.action.CCR_PERMISSION_DENY_WITH_COMMENT_AND_PROMPT_TAP"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    :cond_2
    new-instance v0, Li34/q;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p1, v1}, Li34/q;-><init>(Lcom/anthropic/claude/notification/NotificationAnswerActivity;Landroid/content/Intent;B)V

    return-object v0

    :cond_3
    :goto_0
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    const-string v1, "com.anthropic.claude.action.ARTIFACT_ACCESS_APPROVE"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    const-string v1, "com.anthropic.claude.action.ARTIFACT_ACCESS_DECLINE"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    const/4 p1, 0x0

    :cond_4
    const/4 v0, 0x0

    if-eqz p1, :cond_5

    new-instance v0, Li34/b;

    invoke-direct {v0, p1}, Li34/b;-><init>(Landroid/content/Intent;)V

    :cond_5
    if-eqz v0, :cond_6

    new-instance v1, Lh99/c;

    const/16 v2, 0x14

    invoke-direct {v1, v0, p0, v2}, Lh99/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    return-object v1

    :cond_6
    return-object v4

    nop

    :sswitch_data_0
    .sparse-switch
        -0x3d48029e -> :sswitch_6
        -0x3594dbd6 -> :sswitch_5
        0x3f5327d1 -> :sswitch_4
        0x5a4dbacd -> :sswitch_3
        0x6bc24fe1 -> :sswitch_2
        0x70d254ca -> :sswitch_1
        0x7502d21e -> :sswitch_0
    .end sparse-switch
.end method

.method public final W(Landroid/content/Intent;)V
    .locals 13

    invoke-virtual {p0, p1}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->V(Landroid/content/Intent;)Lp69/g;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->P()V

    return-void

    :cond_0
    invoke-virtual {p0, p1}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->S(Landroid/content/Intent;)I

    move-result v4

    sget-object v5, Ld59/m;->CF:Ld59/m;

    const/4 v0, 0x2

    if-ne v4, v0, :cond_1

    invoke-virtual {p0, p1}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->T(Landroid/content/Intent;)V

    invoke-static {p0, p1, v5}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->K(Lcom/anthropic/claude/notification/NotificationAnswerActivity;Landroid/content/Intent;Ld59/m;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->P()V

    return-void

    :cond_1
    const-string v0, "com.anthropic.claude.intent.extra.ACCOUNT_ID"

    invoke-static {p1, v0}, Lg28/c;->K(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_2

    const/4 v3, 0x0

    :cond_2
    const-string v0, "com.anthropic.claude.intent.extra.ORGANIZATION_ID"

    invoke-static {p1, v0}, Lg28/c;->K(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    if-nez v7, :cond_3

    const/4 v7, 0x0

    :cond_3
    if-nez v4, :cond_4

    invoke-static {p0}, Lg14/g;->C(Landroid/content/Context;)Z

    move-result v0

    const/4 v6, 0x1

    if-nez v0, :cond_5

    :cond_4
    const/4 v6, 0x0

    :cond_5
    const/4 v10, 0x1

    if-eqz v3, :cond_20

    if-eqz v7, :cond_20

    if-eqz v6, :cond_b

    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_a

    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result v0

    const v1, 0x3f5327d1

    if-eq v0, v1, :cond_7

    const v1, 0x6bc24fe1

    if-eq v0, v1, :cond_6

    const v1, 0x7502d21e

    if-ne v0, v1, :cond_a

    const-string v0, "com.anthropic.claude.action.HUB_PERMISSION_APPROVE"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    goto :goto_0

    :cond_6
    const-string v0, "com.anthropic.claude.action.CCR_PERMISSION_APPROVE"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    :goto_0
    const/4 v0, 0x1

    goto :goto_2

    :cond_7
    const-string v0, "com.anthropic.claude.action.SESSION_QUESTION_REPLY"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    :try_start_0
    invoke-static {p1}, Lp4/bv;->D(Landroid/content/Intent;)I

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v10, :cond_8

    const/4 v1, 0x0

    :cond_8
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    new-instance v3, Lp51/l;

    invoke-direct {v3, v0}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    :goto_1
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    instance-of v1, v3, Lp51/l;

    if-eqz v1, :cond_9

    move-object v3, v0

    :cond_9
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    goto :goto_2

    :cond_a
    const/4 v0, 0x0

    :goto_2
    if-eqz v0, :cond_20

    :cond_b
    if-nez v4, :cond_c

    iget-object v0, p0, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->CG:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld59/b6;

    check-cast v0, Ld47/cp;

    iget-object v0, v0, Ld47/cp;->B:Ld59/p;

    invoke-virtual {v0}, Ld59/p;->C()Z

    move-result v0

    if-eqz v0, :cond_20

    :cond_c
    invoke-virtual {p0}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->R()Lcom/anthropic/claude/notification/NotificationAnswerActivity$b;

    move-result-object v0

    iget-object v0, v0, Lcom/anthropic/claude/notification/NotificationAnswerActivity$b;->C:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    const/4 v11, 0x0

    const/16 v12, 0x19

    if-nez v0, :cond_13

    if-nez v6, :cond_f

    invoke-virtual {p0}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->R()Lcom/anthropic/claude/notification/NotificationAnswerActivity$b;

    move-result-object v0

    iget-object v3, v0, Lcom/anthropic/claude/notification/NotificationAnswerActivity$b;->C:Ljava/util/ArrayList;

    if-eqz v3, :cond_d

    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_13

    :cond_d
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v8

    const/4 v7, 0x0

    :cond_e
    if-ge v7, v8, :cond_13

    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/2addr v7, v10

    check-cast v0, Landroid/content/Intent;

    invoke-static {v0}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->N(Landroid/content/Intent;)Z

    move-result v0

    if-eqz v0, :cond_e

    :cond_f
    invoke-static {p0, p1, v5}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->K(Lcom/anthropic/claude/notification/NotificationAnswerActivity;Landroid/content/Intent;Ld59/m;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->R()Lcom/anthropic/claude/notification/NotificationAnswerActivity$b;

    move-result-object v0

    iget-object p1, v0, Lcom/anthropic/claude/notification/NotificationAnswerActivity$b;->C:Ljava/util/ArrayList;

    if-eqz p1, :cond_10

    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_12

    :cond_10
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v4

    const/4 v3, 0x0

    :cond_11
    if-ge v3, v4, :cond_12

    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/2addr v3, v10

    check-cast v0, Landroid/content/Intent;

    invoke-static {v0}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->N(Landroid/content/Intent;)Z

    move-result v0

    if-eqz v0, :cond_11

    iget-object v0, p0, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->CM:Lp90/c7;

    if-eqz v0, :cond_12

    invoke-interface {v0, v11}, Lp90/c7;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_12
    new-instance v0, Li13/cg;

    const/16 v1, 0x18

    invoke-direct {v0, p0, v1}, Li13/cg;-><init>(Ljava/lang/Object;B)V

    new-instance v1, Li13/cg;

    invoke-direct {v1, v12}, Li13/cg;-><init>(B)V

    invoke-virtual {p0, v0, v1}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->L(Lp69/g;Lp69/g;)V

    return-void

    :cond_13
    iget-object v0, p0, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->CM:Lp90/c7;

    if-eqz v0, :cond_1b

    invoke-virtual {p0}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->R()Lcom/anthropic/claude/notification/NotificationAnswerActivity$b;

    move-result-object v0

    iget-object v3, v0, Lcom/anthropic/claude/notification/NotificationAnswerActivity$b;->C:Ljava/util/ArrayList;

    if-eqz v3, :cond_14

    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_16

    :cond_14
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v8

    const/4 v7, 0x0

    :cond_15
    if-ge v7, v8, :cond_16

    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/2addr v7, v10

    check-cast v0, Landroid/content/Intent;

    invoke-virtual {p1, v0}, Landroid/content/Intent;->filterEquals(Landroid/content/Intent;)Z

    move-result v0

    if-eqz v0, :cond_15

    goto :goto_3

    :cond_16
    invoke-virtual {p0}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->R()Lcom/anthropic/claude/notification/NotificationAnswerActivity$b;

    move-result-object v0

    iget-object v0, v0, Lcom/anthropic/claude/notification/NotificationAnswerActivity$b;->C:Ljava/util/ArrayList;

    invoke-static {v0, p1}, Lp52/b2;->D0(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v8

    invoke-virtual {v8}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1b

    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    move-result v9

    const/4 v7, 0x0

    :cond_17
    if-ge v7, v9, :cond_1b

    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    add-int/2addr v7, v10

    check-cast v3, Landroid/content/Intent;

    invoke-virtual {v3}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    const-string v1, "com.anthropic.claude.action.ARTIFACT_ACCESS_APPROVE"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_18

    invoke-virtual {v3}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v0

    const-string v1, "com.anthropic.claude.action.ARTIFACT_ACCESS_DECLINE"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_18

    const/4 v3, 0x0

    :cond_18
    const/4 v0, 0x0

    if-eqz v3, :cond_19

    new-instance v0, Li34/b;

    invoke-direct {v0, v3}, Li34/b;-><init>(Landroid/content/Intent;)V

    :cond_19
    if-eqz v0, :cond_17

    invoke-static {p0, p1, v5}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->K(Lcom/anthropic/claude/notification/NotificationAnswerActivity;Landroid/content/Intent;Ld59/m;)V

    iget-object v0, p0, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->CM:Lp90/c7;

    if-eqz v0, :cond_1a

    invoke-interface {v0, v11}, Lp90/c7;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_1a
    new-instance v0, Li13/cg;

    invoke-direct {v0, v12}, Li13/cg;-><init>(B)V

    new-instance v1, Li13/cg;

    const/16 v2, 0x1a

    invoke-direct {v1, v2}, Li13/cg;-><init>(B)V

    invoke-virtual {p0, v1, v0}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->L(Lp69/g;Lp69/g;)V

    return-void

    :cond_1b
    :goto_3
    const-string v0, "com.anthropic.claude.notification.CAME_LOCKED"

    invoke-virtual {p1, v0, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    if-nez v4, :cond_1e

    invoke-virtual {p0}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->R()Lcom/anthropic/claude/notification/NotificationAnswerActivity$b;

    move-result-object v0

    iget-object v3, v0, Lcom/anthropic/claude/notification/NotificationAnswerActivity$b;->C:Ljava/util/ArrayList;

    if-eqz v3, :cond_1c

    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1d

    :cond_1c
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v5

    const/4 v4, 0x0

    :goto_4
    if-ge v4, v5, :cond_1d

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/2addr v4, v10

    check-cast v0, Landroid/content/Intent;

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->S(Landroid/content/Intent;)I

    move-result v0

    if-eqz v0, :cond_1e

    goto :goto_4

    :cond_1d
    iget-object v0, p0, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->CF:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld59/h;

    xor-int/lit8 v1, v6, 0x1

    invoke-virtual {v0, v1}, Ld59/h;->G(Z)Z

    move-result v0

    if-nez v0, :cond_1e

    iget-object v0, p0, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->CJ:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg12/b;

    new-instance v1, Lc86/r;

    const/16 v2, 0xe

    invoke-direct {v1, p0, p1, v2}, Lc86/r;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v2, 0x4

    invoke-static {v0, v11, v2, v1, v10}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    invoke-virtual {p0}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->P()V

    return-void

    :cond_1e
    invoke-virtual {p0}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->R()Lcom/anthropic/claude/notification/NotificationAnswerActivity$b;

    move-result-object v0

    iget-object v0, v0, Lcom/anthropic/claude/notification/NotificationAnswerActivity$b;->C:Ljava/util/ArrayList;

    invoke-virtual {p0}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->Q()Lg62/c;

    move-result-object v1

    invoke-interface {v1}, Lg62/c;->B()J

    move-result-wide v1

    const-string v3, "com.anthropic.claude.notification.TAKEN_AT"

    invoke-virtual {p1, v3, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p0}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->R()Lcom/anthropic/claude/notification/NotificationAnswerActivity$b;

    move-result-object v0

    iget-object v0, v0, Lcom/anthropic/claude/notification/NotificationAnswerActivity$b;->C:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-ne v0, v10, :cond_1f

    invoke-static {p0}, Lz9/c0;->G(Lz9/b4;)Lz9/z;

    move-result-object v0

    new-instance v1, Lcom/anthropic/claude/notification/b;

    invoke-direct {v1, p0}, Lcom/anthropic/claude/notification/b;-><init>(Lcom/anthropic/claude/notification/NotificationAnswerActivity;)V

    const/4 v2, 0x3

    invoke-static {v0, v11, v11, v1, v2}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    :cond_1f
    return-void

    :cond_20
    invoke-virtual {p0, p1, v5, v10}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->H(Landroid/content/Intent;Ld59/m;Z)V

    invoke-virtual {p0}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->P()V

    return-void
.end method

.method public final X(Li34/s;)Ljava/lang/Object;
    .locals 12

    iget-object v0, p1, Li34/s;->CG:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p1, Li34/s;->CJ:B

    sget-object v7, Lz9/w;->CF:Lz9/w;

    sget-object v1, Lz9/w;->CK:Lz9/w;

    sget-object v6, Lp59/b;->CF:Lp59/b;

    move-object v5, p1

    const/4 v8, 0x0

    const/4 v9, 0x2

    const/4 v10, 0x1

    if-eqz v0, :cond_0

    if-eq v0, v10, :cond_3

    if-eq v0, v9, :cond_4

    goto/16 :goto_1

    :cond_0
    invoke-virtual {p0}, Lb6/s;->getLifecycle()Lz9/x;

    move-result-object v0

    sget-object v2, Lp90/bm;->B:Lp98/f;

    sget-object v2, Lp96/q;->B:Lp91/d;

    iget-object v3, v2, Lp91/d;->CK:Lp91/d;

    invoke-interface {p1}, Lp58/f;->getContext()Lp58/k;

    move-result-object v2

    invoke-virtual {v3, v2}, Lp91/d;->FD(Lp58/k;)Z

    move-result v2

    if-nez v2, :cond_2

    invoke-virtual {v0}, Lz9/x;->C()Lz9/w;

    move-result-object v4

    if-eq v4, v7, :cond_1

    invoke-virtual {v0}, Lz9/x;->C()Lz9/w;

    move-result-object v4

    invoke-virtual {v4, v1}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v4

    if-ltz v4, :cond_2

    goto :goto_0

    :cond_1
    new-instance v0, Landroidx/lifecycle/LifecycleDestroyedException;

    invoke-direct {v0, v8}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    new-instance v4, Lh45/h;

    const/16 v11, 0x11

    invoke-direct {v4, v11}, Lh45/h;-><init>(B)V

    iput-byte v10, p1, Li34/s;->CJ:B

    invoke-static/range {v0 .. v5}, Ll58/b;->BZ(Lz9/x;Lz9/w;ZLp90/b4;Lp69/b;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v6, :cond_7

    :cond_3
    :goto_0
    new-instance v0, Li34/r;

    invoke-direct {v0, p0, v9}, Li34/r;-><init>(Lcom/anthropic/claude/notification/NotificationAnswerActivity;B)V

    iput-byte v9, p1, Li34/s;->CJ:B

    sget-wide v2, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->CP:J

    invoke-static {v2, v3, v0, p1}, Lp90/b9;->C2(JLp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v6, :cond_7

    :cond_4
    invoke-virtual {p0}, Lb6/s;->getLifecycle()Lz9/x;

    move-result-object v0

    sget-object v2, Lp90/bm;->B:Lp98/f;

    sget-object v2, Lp96/q;->B:Lp91/d;

    iget-object v3, v2, Lp91/d;->CK:Lp91/d;

    invoke-interface {p1}, Lp58/f;->getContext()Lp58/k;

    move-result-object v2

    invoke-virtual {v3, v2}, Lp91/d;->FD(Lp58/k;)Z

    move-result v2

    if-nez v2, :cond_6

    invoke-virtual {v0}, Lz9/x;->C()Lz9/w;

    move-result-object v4

    if-eq v4, v7, :cond_5

    invoke-virtual {v0}, Lz9/x;->C()Lz9/w;

    move-result-object v4

    invoke-virtual {v4, v1}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result v4

    if-ltz v4, :cond_6

    goto :goto_1

    :cond_5
    new-instance v0, Landroidx/lifecycle/LifecycleDestroyedException;

    invoke-direct {v0, v8}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_6
    new-instance v4, Lh45/h;

    const/16 v7, 0x12

    invoke-direct {v4, v7}, Lh45/h;-><init>(B)V

    const/4 v7, 0x3

    iput-byte v7, p1, Li34/s;->CJ:B

    invoke-static/range {v0 .. v5}, Ll58/b;->BZ(Lz9/x;Lz9/w;ZLp90/b4;Lp69/b;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v6, :cond_8

    :cond_7
    return-object v6

    :cond_8
    :goto_1
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 5

    invoke-super {p0, p1}, Lb6/s;->onCreate(Landroid/os/Bundle;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->R()Lcom/anthropic/claude/notification/NotificationAnswerActivity$b;

    move-result-object v0

    iget-object v0, v0, Lcom/anthropic/claude/notification/NotificationAnswerActivity$b;->C:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    const/4 v2, 0x0

    const/4 v3, 0x3

    if-nez v0, :cond_0

    invoke-static {p0}, Lz9/c0;->G(Lz9/b4;)Lz9/z;

    move-result-object v0

    new-instance v1, Lcom/anthropic/claude/notification/b;

    invoke-direct {v1, p0}, Lcom/anthropic/claude/notification/b;-><init>(Lcom/anthropic/claude/notification/NotificationAnswerActivity;)V

    invoke-static {v0, v2, v2, v1, v3}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    return-void

    :cond_0
    if-eqz p1, :cond_1

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Ld59/m;->CJ:Ld59/m;

    invoke-static {p0, v0, v1}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->K(Lcom/anthropic/claude/notification/NotificationAnswerActivity;Landroid/content/Intent;Ld59/m;)V

    invoke-static {p0}, Lz9/c0;->G(Lz9/b4;)Lz9/z;

    move-result-object v0

    new-instance v1, Li34/r;

    const/4 v4, 0x1

    invoke-direct {v1, p0, v4}, Li34/r;-><init>(Lcom/anthropic/claude/notification/NotificationAnswerActivity;B)V

    invoke-static {v0, v2, v2, v1, v3}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    return-void

    :cond_1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->W(Landroid/content/Intent;)V

    return-void
.end method

.method public final onDestroy()V
    .locals 3

    invoke-virtual {p0}, Landroid/app/Activity;->isChangingConfigurations()Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v0, Li13/cg;

    const/16 v1, 0x19

    invoke-direct {v0, v1}, Li13/cg;-><init>(B)V

    new-instance v1, Li13/cg;

    const/16 v2, 0x1a

    invoke-direct {v1, v2}, Li13/cg;-><init>(B)V

    invoke-virtual {p0, v1, v0}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->L(Lp69/g;Lp69/g;)V

    :cond_0
    invoke-super {p0}, Landroid/app/Activity;->onDestroy()V

    return-void
.end method

.method public final onEnterAnimationComplete()V
    .locals 1

    invoke-super {p0}, Landroid/app/Activity;->onEnterAnimationComplete()V

    iget-object p0, p0, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->CN:Lp90/b0;

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    invoke-virtual {p0, v0}, Lp90/cm;->C5(Ljava/lang/Object;)Z

    return-void
.end method

.method public final onNewIntent(Landroid/content/Intent;)V
    .locals 0

    invoke-super {p0, p1}, Lb6/s;->onNewIntent(Landroid/content/Intent;)V

    invoke-virtual {p0, p1}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->W(Landroid/content/Intent;)V

    return-void
.end method

.method public final onStop()V
    .locals 4

    invoke-super {p0}, Landroid/app/Activity;->onStop()V

    invoke-virtual {p0}, Landroid/app/Activity;->isChangingConfigurations()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {p0}, Lg14/g;->C(Landroid/content/Context;)Z

    move-result v0

    iget-boolean v1, p0, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->CL:Z

    const/16 v2, 0x19

    if-eqz v1, :cond_3

    if-nez v0, :cond_0

    const-class v0, Landroid/os/PowerManager;

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/PowerManager;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/os/PowerManager;->isInteractive()Z

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->CM:Lp90/c7;

    if-nez v0, :cond_2

    :cond_1
    return-void

    :cond_2
    const/4 v1, 0x0

    invoke-interface {v0, v1}, Lp90/c7;->J(Ljava/util/concurrent/CancellationException;)V

    iput-boolean v1, p0, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->CL:Z

    iput-object v1, p0, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->CM:Lp90/c7;

    new-instance v0, Li13/cg;

    invoke-direct {v0, v2}, Li13/cg;-><init>(B)V

    new-instance v1, Li13/cg;

    const/16 v2, 0x1a

    invoke-direct {v1, v2}, Li13/cg;-><init>(B)V

    invoke-virtual {p0, v1, v0}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->L(Lp69/g;Lp69/g;)V

    return-void

    :cond_3
    new-instance v1, Lf36/p4;

    const/16 v3, 0x18

    invoke-direct {v1, v0, p0, v3}, Lf36/p4;-><init>(ZLjava/lang/Object;B)V

    new-instance v0, Li13/cg;

    invoke-direct {v0, v2}, Li13/cg;-><init>(B)V

    invoke-virtual {p0, v1, v0}, Lcom/anthropic/claude/notification/NotificationAnswerActivity;->L(Lp69/g;Lp69/g;)V

    return-void
.end method

.class public final Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/b;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public final synthetic CH:Lh14/h3;


# direct methods
.method public constructor <init>(Lh14/h3;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/b;->CH:Lh14/h3;

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/b;->CH:Lh14/h3;

    invoke-virtual {p0}, Lh14/h3;->Q()Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/MobileAppUseDestination$CalendarSelection;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/MobileAppUseDestination$CalendarSelection;-><init>(Ld08/c9;)V

    invoke-virtual {p0, v0}, Lh14/h3;->X(Ljava/lang/Object;)V

    :cond_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

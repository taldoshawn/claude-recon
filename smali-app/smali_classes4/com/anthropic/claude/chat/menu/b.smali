.class public final Lcom/anthropic/claude/chat/menu/b;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public final synthetic CH:Le50/v;

.field public final synthetic CJ:Ll08/j;

.field public final synthetic CK:Lp69/b;


# direct methods
.method public constructor <init>(Le50/v;Ll08/j;Lp69/b;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/chat/menu/b;->CH:Le50/v;

    iput-object p2, p0, Lcom/anthropic/claude/chat/menu/b;->CJ:Ll08/j;

    iput-object p3, p0, Lcom/anthropic/claude/chat/menu/b;->CK:Lp69/b;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    sget-object v6, Lp51/b2;->B:Lp51/b2;

    iget-object v4, p0, Lcom/anthropic/claude/chat/menu/b;->CH:Le50/v;

    if-eqz v4, :cond_3

    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_1

    const/4 v1, 0x1

    if-eq v0, v1, :cond_0

    sget-object v3, Lcom/anthropic/claude/chat/menu/ChatItemMenuDialogDestination$ChangeProject;->INSTANCE:Lcom/anthropic/claude/chat/menu/ChatItemMenuDialogDestination$ChangeProject;

    goto :goto_0

    :cond_0
    sget-object v3, Lcom/anthropic/claude/chat/menu/ChatItemMenuDialogDestination$Delete;->INSTANCE:Lcom/anthropic/claude/chat/menu/ChatItemMenuDialogDestination$Delete;

    goto :goto_0

    :cond_1
    sget-object v3, Lcom/anthropic/claude/chat/menu/ChatItemMenuDialogDestination$Rename;->INSTANCE:Lcom/anthropic/claude/chat/menu/ChatItemMenuDialogDestination$Rename;

    :goto_0
    iget-object v5, p0, Lcom/anthropic/claude/chat/menu/b;->CJ:Ll08/j;

    iget-object v0, v5, Ll08/j;->CG:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll51/b;

    iget-object v0, v0, Ll51/b;->B:Ll39/b;

    iget-object v0, v0, Ll39/b;->B:Ljava/lang/Object;

    sget-object v1, Lcom/anthropic/claude/chat/menu/ChatItemMenuDialogDestination$Dismissed;->INSTANCE:Lcom/anthropic/claude/chat/menu/ChatItemMenuDialogDestination$Dismissed;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    new-instance v0, Ld51/q;

    const/16 v1, 0x10

    invoke-direct {v0, v3, v1}, Ld51/q;-><init>(Ljava/lang/Object;B)V

    new-instance v1, Le50/t;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Le50/t;-><init>(B)V

    invoke-virtual {v5, v1, v0}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    :cond_2
    sget-object v0, Le50/v;->CH:Le50/v;

    if-ne v4, v0, :cond_3

    iget-object p0, p0, Lcom/anthropic/claude/chat/menu/b;->CK:Lp69/b;

    invoke-interface {p0}, Lp69/b;->invoke()Ljava/lang/Object;

    :cond_3
    return-object v6
.end method

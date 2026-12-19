.class public final Lcom/anthropic/claude/chat/share/c;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public final synthetic CH:Le87/j;

.field public final synthetic CJ:Lh14/h3;


# direct methods
.method public constructor <init>(Le87/j;Lh14/h3;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/chat/share/c;->CH:Le87/j;

    iput-object p2, p0, Lcom/anthropic/claude/chat/share/c;->CJ:Lh14/h3;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/chat/share/c;->CH:Le87/j;

    invoke-virtual {v0}, Le87/j;->K()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object p0, p0, Lcom/anthropic/claude/chat/share/c;->CJ:Lh14/h3;

    sget-object v0, Lcom/anthropic/claude/chat/share/ChatShareDestination$Settings;->INSTANCE:Lcom/anthropic/claude/chat/share/ChatShareDestination$Settings;

    invoke-virtual {p0, v0}, Lh14/h3;->W(Ljava/lang/Object;)V

    :cond_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

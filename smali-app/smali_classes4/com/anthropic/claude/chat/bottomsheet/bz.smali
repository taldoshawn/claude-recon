.class public final Lcom/anthropic/claude/chat/bottomsheet/bz;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public final synthetic CF:Ll08/j;


# direct methods
.method public constructor <init>(Ll08/j;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/bz;->CF:Ll08/j;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Lk32/d5;

    iget-object v0, p1, Lk32/d5;->B:Ljava/lang/String;

    new-instance v1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ChannelEvent;

    const/4 v2, 0x1

    invoke-direct {v1, v0, v2}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ChannelEvent;-><init>(Ljava/lang/String;Z)V

    new-instance v0, Ld99/c;

    const/16 v2, 0x17

    invoke-direct {v0, v2}, Ld99/c;-><init>(B)V

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/bz;->CF:Ll08/j;

    invoke-static {p0, v1, v0}, Lcom/anthropic/claude/chat/bottomsheet/bp;->J(Ll08/j;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;Lp69/g;)Z

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

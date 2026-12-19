.class public final Lcom/anthropic/claude/chat/share/g;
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

    iput-object p1, p0, Lcom/anthropic/claude/chat/share/g;->CF:Ll08/j;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Lk32/d5;

    iget-object v0, p1, Lk32/d5;->B:Ljava/lang/String;

    new-instance v1, Lcom/anthropic/claude/chat/share/SharedChatModalBottomSheetDestination$ViewEvent;

    invoke-direct {v1, v0}, Lcom/anthropic/claude/chat/share/SharedChatModalBottomSheetDestination$ViewEvent;-><init>(Ljava/lang/String;)V

    new-instance v0, Le86/c8;

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Le86/c8;-><init>(Ljava/lang/Object;B)V

    new-instance v1, Le86/ct;

    const/16 v2, 0x12

    invoke-direct {v1, v2}, Le86/ct;-><init>(B)V

    iget-object p0, p0, Lcom/anthropic/claude/chat/share/g;->CF:Ll08/j;

    invoke-virtual {p0, v1, v0}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.class public final Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ChannelEvent;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ChannelEvent"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.ChannelEvent\nmessageId\nstacked\nc:V\u00c8\u00c7zZ"


# instance fields
.field public final B:Ljava/lang/String;

.field public final C:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ChannelEvent;->B:Ljava/lang/String;

    iput-boolean p2, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ChannelEvent;->C:Z

    return-void
.end method

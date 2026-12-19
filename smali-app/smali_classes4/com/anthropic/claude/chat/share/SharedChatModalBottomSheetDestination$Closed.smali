.class public final Lcom/anthropic/claude/chat/share/SharedChatModalBottomSheetDestination$Closed;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chat/share/SharedChatModalBottomSheetDestination;
.implements Lcom/anthropic/claude/core/logging/EmptyDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chat/share/SharedChatModalBottomSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Closed"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/chat/share/SharedChatModalBottomSheetDestination$Closed;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.share.SharedChatModalBottomSheetDestination.Closed\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/chat/share/SharedChatModalBottomSheetDestination$Closed;

    const-string v1, "Closed"

    const v2, -0x3312a68c

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/chat/share/SharedChatModalBottomSheetDestination$Closed;->INSTANCE:Lcom/anthropic/claude/chat/share/SharedChatModalBottomSheetDestination$Closed;

    return-void
.end method

.class public final Lcom/anthropic/claude/chat/share/SharedChatModalBottomSheetDestination$ViewEvent;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chat/share/SharedChatModalBottomSheetDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chat/share/SharedChatModalBottomSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ViewEvent"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.share.SharedChatModalBottomSheetDestination.ViewEvent\nmessageId\nc:V\u00c8\u00c7"


# instance fields
.field public final B:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/share/SharedChatModalBottomSheetDestination$ViewEvent;->B:Ljava/lang/String;

    return-void
.end method

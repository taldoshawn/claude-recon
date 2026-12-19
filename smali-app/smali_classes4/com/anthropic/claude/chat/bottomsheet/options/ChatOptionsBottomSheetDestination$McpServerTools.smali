.class public final Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination$McpServerTools;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "McpServerTools"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination.McpServerTools\nserverId\nc:V\u00d9\u00d7"


# instance fields
.field public final B:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination$McpServerTools;->B:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .line 64
    invoke-direct {p0, p1}, Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination$McpServerTools;-><init>(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final B38()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination$McpServerTools;->B:Ljava/lang/String;

    return-object v0
.end method

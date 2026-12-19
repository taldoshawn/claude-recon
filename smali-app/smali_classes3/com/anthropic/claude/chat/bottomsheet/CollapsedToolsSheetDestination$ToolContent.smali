.class public final Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$ToolContent;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ToolContent"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.bottomsheet.CollapsedToolsSheetDestination.ToolContent\nblockId\nrowKey\nc:Mn?T"


# instance fields
.field public final B:Le65/c6;

.field public final C:Ljava/lang/String;


# direct methods
.method public constructor <init>(Le65/c6;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$ToolContent;->B:Le65/c6;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$ToolContent;->C:Ljava/lang/String;

    return-void
.end method

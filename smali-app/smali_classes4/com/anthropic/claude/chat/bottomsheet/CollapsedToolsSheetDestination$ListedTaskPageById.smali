.class public final Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$ListedTaskPageById;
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
    name = "ListedTaskPageById"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.bottomsheet.CollapsedToolsSheetDestination.ListedTaskPageById\nblockId\ntaskId\nnameFingerprint\nrowKey\nc:M:T:In?T"


# instance fields
.field public final B:Le65/c6;

.field public final C:Ljava/lang/String;

.field public final D:I

.field public final F:Ljava/lang/String;


# direct methods
.method public constructor <init>(Le65/c6;Ljava/lang/String;ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$ListedTaskPageById;->B:Le65/c6;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$ListedTaskPageById;->C:Ljava/lang/String;

    iput p3, p0, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$ListedTaskPageById;->D:I

    iput-object p4, p0, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$ListedTaskPageById;->F:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$ListedTaskPageById;->B:Le65/c6;

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$ListedTaskPageById;->F:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v1, "ListedTaskPageById(blockId="

    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", rowKey="

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

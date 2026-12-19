.class public final Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewImage;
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
    name = "PreviewImage"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.PreviewImage\nimage\ntitle\ndownload\nshowBackButton\ndeliveredFileId\nc:Mn?Tn?MzZnV\u00d4?\u00cb"


# instance fields
.field public final B:Lc84/cc;

.field public final C:Ljava/lang/String;

.field public final D:Le00/df;

.field public final F:Z

.field public final G:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lc84/cc;Ljava/lang/String;Le00/df;Ljava/lang/String;I)V
    .locals 2

    and-int/lit8 v0, p5, 0x4

    if-eqz v0, :cond_0

    const/4 p3, 0x0

    :cond_0
    and-int/lit8 v0, p5, 0x8

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    const/4 v1, 0x0

    :cond_1
    and-int/lit8 v0, p5, 0x10

    if-eqz v0, :cond_2

    const/4 p4, 0x0

    :cond_2
    move-object p5, p4

    move p4, v1

    invoke-direct/range {p0 .. p5}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewImage;-><init>(Lc84/cc;Ljava/lang/String;Le00/df;ZLjava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lc84/cc;Ljava/lang/String;Le00/df;ZLjava/lang/String;)V
    .locals 0

    .line 64
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 65
    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewImage;->B:Lc84/cc;

    .line 66
    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewImage;->C:Ljava/lang/String;

    .line 67
    iput-object p3, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewImage;->D:Le00/df;

    .line 68
    iput-boolean p4, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewImage;->F:Z

    .line 69
    iput-object p5, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewImage;->G:Ljava/lang/String;

    return-void
.end method

.method public static B39(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewImage;)Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewImage;
    .locals 6

    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewImage;->B:Lc84/cc;

    iget-object v2, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewImage;->C:Ljava/lang/String;

    iget-object v3, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewImage;->D:Le00/df;

    iget-object v5, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewImage;->G:Ljava/lang/String;

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewImage;

    const/4 v4, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewImage;-><init>(Lc84/cc;Ljava/lang/String;Le00/df;ZLjava/lang/String;)V

    return-object v0
.end method


# virtual methods
.method public final B38()Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;
    .locals 7

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;

    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewImage;->B:Lc84/cc;

    iget-object v2, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewImage;->C:Ljava/lang/String;

    iget-object v3, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewImage;->D:Le00/df;

    iget-object v4, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewImage;->G:Ljava/lang/String;

    if-nez v4, :cond_2

    instance-of v4, v3, Le00/db;

    const/4 v5, 0x0

    if-eqz v4, :cond_0

    move-object v5, v3

    check-cast v5, Le00/db;

    :cond_0
    const/4 v4, 0x0

    if-eqz v5, :cond_2

    iget-object v5, v5, Le00/db;->B:Ld73/h;

    instance-of v6, v5, Ld73/b4;

    if-eqz v6, :cond_1

    check-cast v5, Ld73/b4;

    goto :goto_0

    :cond_1
    const/4 v5, 0x0

    :goto_0
    if-eqz v5, :cond_2

    iget-object v4, v5, Ld73/b4;->C:Ljava/lang/String;

    :cond_2
    const/4 v5, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;-><init>(Lc84/cc;Ljava/lang/String;Le00/df;Ljava/lang/String;Ljava/lang/Long;)V

    return-object v0
.end method

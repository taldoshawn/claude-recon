.class public final Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OpenFile;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "TextFile"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.bottomsheet.ChatScreenFileSheetDestination.TextFile\nfile\ndownloadableReplyFile\ndownloadPath\nclaudeFile\nfollowedDocument\nc:MzZnV\u00e4?\u00e6n?Mn?T"


# instance fields
.field public final B:Lk26/bb;

.field public final C:Z

.field public final D:Ljava/lang/String;

.field public final F:Ld73/h;

.field public final G:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lk26/bb;ZLjava/lang/String;Ld73/h;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;->B:Lk26/bb;

    iput-boolean p2, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;->C:Z

    iput-object p3, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;->D:Ljava/lang/String;

    iput-object p4, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;->F:Ld73/h;

    iput-object p5, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;->G:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Lk26/bb;ZLjava/lang/String;Ld73/h;Ljava/lang/String;I)V
    .locals 0

    .line 64
    invoke-direct/range {p0 .. p5}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;-><init>(Lk26/bb;ZLjava/lang/String;Ld73/h;Ljava/lang/String;)V

    return-void
.end method

.method public static B38(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;Lk26/bb;Ljava/lang/String;Ld73/h;)Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;
    .locals 6

    iget-boolean v2, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;->C:Z

    iget-object v5, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;->G:Ljava/lang/String;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;

    move-object v1, p1

    move-object v3, p2

    move-object v4, p3

    invoke-direct/range {v0 .. v5}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;-><init>(Lk26/bb;ZLjava/lang/String;Ld73/h;Ljava/lang/String;)V

    return-object v0
.end method


# virtual methods
.method public final B39()Ld73/h;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;->F:Ld73/h;

    return-object v0
.end method

.method public final BW()Lk26/bb;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;->B:Lk26/bb;

    return-object v0
.end method

.method public final HX()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;->D:Ljava/lang/String;

    return-object v0
.end method

.method public final VZ()Z
    .locals 1

    iget-boolean v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;->C:Z

    return v0
.end method

.method public final WQ()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;->G:Ljava/lang/String;

    return-object v0
.end method

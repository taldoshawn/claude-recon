.class public final Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;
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
    name = "OfficeFile"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.bottomsheet.ChatScreenFileSheetDestination.OfficeFile\nfile\nbytes\ndownloadableReplyFile\ndownloadPath\nclaudeFile\nfollowedDocument\nc:M:MzZnV\u00e4?\u00e6n?Mn?T"


# instance fields
.field public final B:Lk26/bb;

.field public final C:Lh34/w;

.field public final D:Z

.field public final F:Ljava/lang/String;

.field public final G:Ld73/h;

.field public final H:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lk26/bb;Lh34/w;Ljava/lang/String;)V
    .locals 7

    .line 64
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v4, p3

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    .line 65
    invoke-direct/range {v0 .. v6}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;-><init>(Lk26/bb;Lh34/w;ZLjava/lang/String;Ld73/h;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lk26/bb;Lh34/w;ZLjava/lang/String;Ld73/h;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;->B:Lk26/bb;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;->C:Lh34/w;

    iput-boolean p3, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;->D:Z

    iput-object p4, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;->F:Ljava/lang/String;

    iput-object p5, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;->G:Ld73/h;

    iput-object p6, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;->H:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Lk26/bb;Lh34/w;ZLjava/lang/String;Ld73/h;Ljava/lang/String;I)V
    .locals 0

    .line 72
    invoke-direct/range {p0 .. p6}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;-><init>(Lk26/bb;Lh34/w;ZLjava/lang/String;Ld73/h;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final B38()Ld73/h;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;->G:Ld73/h;

    return-object v0
.end method

.method public final BW()Lk26/bb;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;->B:Lk26/bb;

    return-object v0
.end method

.method public final HX()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;->F:Ljava/lang/String;

    return-object v0
.end method

.method public final VZ()Z
    .locals 1

    iget-boolean v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;->D:Z

    return v0
.end method

.method public final WQ()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;->H:Ljava/lang/String;

    return-object v0
.end method

.class public final Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination;
.implements Ll07/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ViewArtifact"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.bottomsheet.ChatScreenArtifactSheetDestination.ViewArtifact\nparams\nfallbackSheet\nopenedFrom\ncopyNumber\nsource\nc:Mn?Mn?MzI:?M"


# instance fields
.field public final B:Ld77/m;

.field public final C:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;

.field public final D:Lc70/pk;

.field public final F:I

.field public final G:Lc70/cp;


# direct methods
.method public constructor <init>(Ld77/m;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;Lc70/pk;ILc70/cp;)V
    .locals 0

    .line 64
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 65
    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->B:Ld77/m;

    .line 66
    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->C:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;

    .line 67
    iput-object p3, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->D:Lc70/pk;

    .line 68
    iput p4, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->F:I

    .line 69
    iput-object p5, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->G:Lc70/cp;

    return-void
.end method

.method public synthetic constructor <init>(Ld77/m;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;Lc70/pk;ILc70/cp;I)V
    .locals 1

    and-int/lit8 v0, p6, 0x2

    if-eqz v0, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 v0, p6, 0x4

    if-eqz v0, :cond_1

    const/4 p3, 0x0

    :cond_1
    and-int/lit8 v0, p6, 0x8

    if-eqz v0, :cond_2

    const/4 p4, 0x0

    :cond_2
    invoke-direct/range {p0 .. p5}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;-><init>(Ld77/m;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;Lc70/pk;ILc70/cp;)V

    return-void
.end method

.method public static C(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;Ld77/m;I)Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;
    .locals 6

    and-int/lit8 v0, p2, 0x1

    if-eqz v0, :cond_0

    iget-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->B:Ld77/m;

    :cond_0
    iget-object v2, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->C:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;

    iget-object v3, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->D:Lc70/pk;

    and-int/lit8 v0, p2, 0x8

    const/4 v4, 0x0

    if-eqz v0, :cond_1

    iget v4, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->F:I

    :cond_1
    iget-object v5, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->G:Lc70/cp;

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;

    move-object v1, p1

    invoke-direct/range {v0 .. v5}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;-><init>(Ld77/m;Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;Lc70/pk;ILc70/cp;)V

    return-object v0
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    if-eq p0, p1, :cond_1

    instance-of v0, p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->B:Ld77/m;

    check-cast p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;

    iget-object v1, p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->B:Ld77/m;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->C:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;

    iget-object v1, p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->C:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->D:Lc70/pk;

    iget-object v1, p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->D:Lc70/pk;

    if-ne v0, v1, :cond_0

    iget v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->F:I

    iget v1, p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->F:I

    if-eq v0, v1, :cond_1

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    const/4 v0, 0x1

    return v0
.end method

.method public final hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->B:Ld77/m;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->C:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :cond_0
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->D:Lc70/pk;

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :cond_1
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenArtifactSheetDestination$ViewArtifact;->F:I

    add-int/2addr v0, v1

    return v0
.end method

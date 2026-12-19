.class public abstract Lcom/anthropic/claude/chat/bottomsheet/b8;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Ll08/j;)V
    .locals 3

    const/4 v0, 0x1

    new-array v0, v0, [Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination;

    sget-object v1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$Closed;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$Closed;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    new-instance v1, Ld98/b75;

    const/16 v2, 0x14

    invoke-direct {v1, v0, v2}, Ld98/b75;-><init>([Ljava/lang/Object;B)V

    new-instance v0, Le00/bl;

    const/4 v2, 0x7

    invoke-direct {v0, v2}, Le00/bl;-><init>(B)V

    invoke-virtual {p0, v0, v1}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    return-void
.end method

.method public static final C(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination;)Z
    .locals 1

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$SentPdf;

    if-nez v0, :cond_2

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$SentBlob;

    if-nez v0, :cond_2

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;

    if-eqz v0, :cond_0

    check-cast p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;

    invoke-virtual {p0}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$OfficeFile;->B38()Ld73/h;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_0
    sget-object v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$Closed;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$Closed;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$TextFile;

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$Pdf;

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$Media;

    if-nez v0, :cond_1

    instance-of p0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$SheetBesideTheChat;

    if-nez p0, :cond_1

    invoke-static {}, Lo80/k;->X()V

    :cond_1
    const/4 v0, 0x0

    return v0

    :cond_2
    :goto_0
    const/4 v0, 0x1

    return v0
.end method

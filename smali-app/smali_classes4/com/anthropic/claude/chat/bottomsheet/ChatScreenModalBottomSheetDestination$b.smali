.class public final Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.ImagePage\nimage\ntitle\ndownload\nfileUuid\nsizeBytes\nc:Mn?Tn?MnV\u00d4?\u00cbn?J"


# instance fields
.field public final B:Lc84/cc;

.field public final C:Ljava/lang/String;

.field public final D:Le00/df;

.field public final F:Ljava/lang/String;

.field public final G:Ljava/lang/Long;


# direct methods
.method public constructor <init>(Lc84/cc;Ljava/lang/String;Le00/df;Ljava/lang/String;Ljava/lang/Long;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->B:Lc84/cc;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->C:Ljava/lang/String;

    iput-object p3, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->D:Le00/df;

    iput-object p4, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->F:Ljava/lang/String;

    iput-object p5, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->G:Ljava/lang/Long;

    return-void
.end method

.method public synthetic constructor <init>(Lc84/cc;Ljava/lang/String;Le00/df;Ljava/lang/String;Ljava/lang/Long;I)V
    .locals 0

    .line 64
    invoke-direct/range {p0 .. p5}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;-><init>(Lc84/cc;Ljava/lang/String;Le00/df;Ljava/lang/String;Ljava/lang/Long;)V

    return-void
.end method


# virtual methods
.method public final B()Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$MarkupImage;
    .locals 8

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$MarkupImage;

    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->D:Le00/df;

    invoke-static {v1}, Lcom/anthropic/claude/chat/bottomsheet/bp;->D(Le00/df;)Ld73/h;

    move-result-object v2

    iget-object v3, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->B:Lc84/cc;

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->C:Ljava/lang/String;

    if-eqz v2, :cond_0

    new-instance v1, Le00/dg;

    invoke-direct {v1, v2}, Le00/dg;-><init>(Ld73/h;)V

    goto :goto_0

    :cond_0
    new-instance v1, Le00/dl;

    invoke-direct {v1, v3, p0}, Le00/dl;-><init>(Lc84/cc;Ljava/lang/String;)V

    :goto_0
    iget-object v6, v3, Lc84/cc;->G:Ljava/lang/String;

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v7, 0x1e

    invoke-direct/range {v0 .. v7}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$MarkupImage;-><init>(Le00/dm;ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;I)V

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v3, 0x1

    if-ne p0, p1, :cond_0

    return v3

    :cond_0
    instance-of v0, p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;

    const/4 v2, 0x0

    if-nez v0, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->B:Lc84/cc;

    iget-object v1, p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->B:Lc84/cc;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    return v2

    :cond_2
    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->C:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->C:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    return v2

    :cond_3
    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->D:Le00/df;

    iget-object v1, p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->D:Le00/df;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    return v2

    :cond_4
    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->F:Ljava/lang/String;

    iget-object v1, p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->F:Ljava/lang/String;

    if-nez v0, :cond_6

    const/4 v0, 0x1

    if-eqz v1, :cond_7

    :cond_5
    const/4 v0, 0x0

    goto :goto_0

    :cond_6
    if-eqz v1, :cond_5

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    :cond_7
    :goto_0
    if-nez v0, :cond_8

    return v2

    :cond_8
    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->G:Ljava/lang/Long;

    iget-object v0, p1, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->G:Ljava/lang/Long;

    invoke-static {p0, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9

    return v2

    :cond_9
    return v3
.end method

.method public final hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->B:Lc84/cc;

    invoke-virtual {v0}, Lc84/cc;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->C:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    :cond_0
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->D:Le00/df;

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :cond_1
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->F:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    :cond_2
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$b;->G:Ljava/lang/Long;

    const/4 v1, 0x0

    if-eqz p0, :cond_3

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result v1

    :cond_3
    add-int/2addr v0, v1

    return v0
.end method

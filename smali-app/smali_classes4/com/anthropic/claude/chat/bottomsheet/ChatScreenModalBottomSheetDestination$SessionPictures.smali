.class public final Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionPictures;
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
    name = "SessionPictures"
.end annotation


# static fields
.field public static final F:Lf88/mz; = null

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.SessionPictures\npictures\nindex\nstacked\nc:[m3:IzZ"


# instance fields
.field public final B:Ljava/util/List;

.field public final C:I

.field public final D:Z


# direct methods
.method public constructor <init>(ILjava/util/List;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionPictures;->B:Ljava/util/List;

    iput p1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionPictures;->C:I

    iput-boolean p3, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionPictures;->D:Z

    return-void
.end method

.method public static B38(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionPictures;I)Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionPictures;
    .locals 2

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionPictures;->B:Ljava/util/List;

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionPictures;

    const/4 v1, 0x0

    invoke-direct {v0, p1, p0, v1}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$SessionPictures;-><init>(ILjava/util/List;Z)V

    return-object v0
.end method

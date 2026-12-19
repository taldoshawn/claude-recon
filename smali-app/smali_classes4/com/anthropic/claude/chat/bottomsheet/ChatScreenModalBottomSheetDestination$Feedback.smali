.class public final Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Feedback;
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
    name = "Feedback"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.Feedback\nmessageId\nfeedbackType\nisFeedbackTypeChangeable\nc:V\u00c8\u00c7:?#0tZ"


# instance fields
.field public final B:Ljava/lang/String;

.field public final C:Lc84/r;

.field public final D:Z


# direct methods
.method public synthetic constructor <init>(Lc84/r;Ljava/lang/String;)V
    .locals 1

    .line 72
    const/4 v0, 0x1

    .line 73
    invoke-direct {p0, p2, p1, v0}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Feedback;-><init>(Ljava/lang/String;Lc84/r;Z)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 64
    sget-object v0, Lc84/r;->K0:Lc84/r;

    const/4 v1, 0x0

    .line 65
    invoke-direct {p0, p1, v0, v1}, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Feedback;-><init>(Ljava/lang/String;Lc84/r;Z)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lc84/r;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Feedback;->B:Ljava/lang/String;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Feedback;->C:Lc84/r;

    iput-boolean p3, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$Feedback;->D:Z

    return-void
.end method

.method public static a(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, Lc84/s;->F:Lc84/s;

    return-object v0
.end method

.class public final Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ReceivedMessage;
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
    name = "ReceivedMessage"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.ReceivedMessage\nreplyId\nindex\nc:V\u00c8\u00c7:I"


# instance fields
.field public final B:Ljava/lang/String;

.field public final C:I


# direct methods
.method public constructor <init>(Ljava/lang/String;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ReceivedMessage;->B:Ljava/lang/String;

    iput p2, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$ReceivedMessage;->C:I

    return-void
.end method

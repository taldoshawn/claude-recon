.class public final Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$SentBlob;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination;
.implements Ll07/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "SentBlob"
.end annotation


# static fields
.field public static final synthetic JX:I


# instance fields
.field public final B:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewBlob;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewBlob;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$SentBlob;->B:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewBlob;

    return-void
.end method


# virtual methods
.method public final B38()Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewBlob;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenFileSheetDestination$SentBlob;->B:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$PreviewBlob;

    return-object v0
.end method

.method public final CZ()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

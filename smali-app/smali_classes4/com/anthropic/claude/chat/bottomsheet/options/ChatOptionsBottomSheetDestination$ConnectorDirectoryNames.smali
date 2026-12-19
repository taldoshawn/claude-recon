.class public final Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination$ConnectorDirectoryNames;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ConnectorDirectoryNames"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination.ConnectorDirectoryNames\nlist\nnames\nc:M:[T"


# instance fields
.field public final B:Ld08/r;

.field public final C:Ljava/util/List;


# direct methods
.method public constructor <init>(Ld08/r;Ljava/util/List;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination$ConnectorDirectoryNames;->B:Ld08/r;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination$ConnectorDirectoryNames;->C:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final B38()Ld08/r;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination$ConnectorDirectoryNames;->B:Ld08/r;

    return-object v0
.end method

.method public final B39()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination$ConnectorDirectoryNames;->C:Ljava/util/List;

    return-object v0
.end method

.class public final Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination$ModuleRowPage;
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
    name = "ModuleRowPage"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.bottomsheet.options.ChatOptionsBottomSheetDestination.ModuleRowPage\nrowKey\nsubPageKey\nisUntracked\nc:Tn?TzZ"


# instance fields
.field public final B:Ljava/lang/String;

.field public final C:Ljava/lang/String;

.field public final D:Z


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 3

    and-int/lit8 v0, p1, 0x4

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    :cond_0
    const-string v0, "launch_option"

    const/4 v2, 0x0

    invoke-direct {p0, v0, v2, v1}, Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination$ModuleRowPage;-><init>(Ljava/lang/String;Ljava/lang/String;Z)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    .line 64
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 65
    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination$ModuleRowPage;->B:Ljava/lang/String;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination$ModuleRowPage;->C:Ljava/lang/String;

    iput-boolean p3, p0, Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination$ModuleRowPage;->D:Z

    return-void
.end method


# virtual methods
.method public final B38()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination$ModuleRowPage;->C:Ljava/lang/String;

    return-object v0
.end method

.method public final JV()Z
    .locals 1

    iget-boolean v0, p0, Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination$ModuleRowPage;->D:Z

    return v0
.end method

.method public final PX()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/options/ChatOptionsBottomSheetDestination$ModuleRowPage;->B:Ljava/lang/String;

    return-object v0
.end method

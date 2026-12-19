.class public final Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$HostPage;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "HostPage"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.bottomsheet.CollapsedToolsSheetDestination.HostPage\nsheet\nc:M"


# instance fields
.field public final B:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$HostPage;->B:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;

    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 3

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/CollapsedToolsSheetDestination$HostPage;->B:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;

    invoke-static {p0}, Lg32/k;->C(Lg32/j;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "HostPage("

    const-string v2, ")"

    invoke-static {v1, v0, v2}, Ld54/ss;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

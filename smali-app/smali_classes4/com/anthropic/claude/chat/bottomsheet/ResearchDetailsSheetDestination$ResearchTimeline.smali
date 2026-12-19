.class public final Lcom/anthropic/claude/chat/bottomsheet/ResearchDetailsSheetDestination$ResearchTimeline;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chat/bottomsheet/ResearchDetailsSheetDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chat/bottomsheet/ResearchDetailsSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ResearchTimeline"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ResearchDetailsSheetDestination$ResearchTimeline;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.bottomsheet.ResearchDetailsSheetDestination.ResearchTimeline\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/ResearchDetailsSheetDestination$ResearchTimeline;

    const-string v1, "ResearchTimeline"

    const v2, -0x22ed225d

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/chat/bottomsheet/ResearchDetailsSheetDestination$ResearchTimeline;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ResearchDetailsSheetDestination$ResearchTimeline;

    return-void
.end method

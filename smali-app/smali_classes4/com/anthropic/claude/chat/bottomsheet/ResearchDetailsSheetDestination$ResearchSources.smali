.class public final Lcom/anthropic/claude/chat/bottomsheet/ResearchDetailsSheetDestination$ResearchSources;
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
    name = "ResearchSources"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ResearchDetailsSheetDestination$ResearchSources;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.bottomsheet.ResearchDetailsSheetDestination.ResearchSources\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/ResearchDetailsSheetDestination$ResearchSources;

    const-string v1, "ResearchSources"

    const v2, -0x339521ea    # -6.1569112E7f

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/chat/bottomsheet/ResearchDetailsSheetDestination$ResearchSources;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ResearchDetailsSheetDestination$ResearchSources;

    return-void
.end method

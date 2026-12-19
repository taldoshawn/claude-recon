.class public final Lcom/anthropic/claude/project/details/TickedChatsSheetDestination$Closed;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/project/details/TickedChatsSheetDestination;
.implements Lcom/anthropic/claude/core/logging/EmptyDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/project/details/TickedChatsSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Closed"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/project/details/TickedChatsSheetDestination$Closed;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.project.details.TickedChatsSheetDestination.Closed\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/project/details/TickedChatsSheetDestination$Closed;

    const-string v1, "Closed"

    const v2, -0x67b27ab2

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/project/details/TickedChatsSheetDestination$Closed;->INSTANCE:Lcom/anthropic/claude/project/details/TickedChatsSheetDestination$Closed;

    return-void
.end method

.class public final Lcom/anthropic/claude/code/remote/devices/CloudSessionsSheetDestination$Dismissed;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/code/remote/devices/CloudSessionsSheetDestination;
.implements Lcom/anthropic/claude/core/logging/EmptyDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/code/remote/devices/CloudSessionsSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Dismissed"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/code/remote/devices/CloudSessionsSheetDestination$Dismissed;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.code.remote.devices.CloudSessionsSheetDestination.Dismissed\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/code/remote/devices/CloudSessionsSheetDestination$Dismissed;

    const-string v1, "Dismissed"

    const v2, -0x7a3a6fdd

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/code/remote/devices/CloudSessionsSheetDestination$Dismissed;->INSTANCE:Lcom/anthropic/claude/code/remote/devices/CloudSessionsSheetDestination$Dismissed;

    return-void
.end method

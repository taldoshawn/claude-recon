.class public final Lcom/anthropic/claude/code/remote/devices/DeviceSessionsSheetDestination$DeviceSessions;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/code/remote/devices/DeviceSessionsSheetDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/code/remote/devices/DeviceSessionsSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "DeviceSessions"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/code/remote/devices/DeviceSessionsSheetDestination$DeviceSessions;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.code.remote.devices.DeviceSessionsSheetDestination.DeviceSessions\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/code/remote/devices/DeviceSessionsSheetDestination$DeviceSessions;

    const-string v1, "DeviceSessions"

    const v2, -0xa8c5efa

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/code/remote/devices/DeviceSessionsSheetDestination$DeviceSessions;->INSTANCE:Lcom/anthropic/claude/code/remote/devices/DeviceSessionsSheetDestination$DeviceSessions;

    return-void
.end method

.class public final Lcom/anthropic/claude/code/remote/devices/CloudSessionsSheetDestination$Environments;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/code/remote/devices/CloudSessionsSheetDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/code/remote/devices/CloudSessionsSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Environments"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/code/remote/devices/CloudSessionsSheetDestination$Environments;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.code.remote.devices.CloudSessionsSheetDestination.Environments\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/code/remote/devices/CloudSessionsSheetDestination$Environments;

    const-string v1, "Environments"

    const v2, 0x70d05b06

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/code/remote/devices/CloudSessionsSheetDestination$Environments;->INSTANCE:Lcom/anthropic/claude/code/remote/devices/CloudSessionsSheetDestination$Environments;

    return-void
.end method

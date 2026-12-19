.class public final Lcom/anthropic/claude/code/remote/devices/CloudSessionsSheetDestination$EditEnvironment;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/code/remote/devices/CloudSessionsSheetDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/code/remote/devices/CloudSessionsSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "EditEnvironment"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.code.remote.devices.CloudSessionsSheetDestination.EditEnvironment\nenvironmentId\nc:T"


# instance fields
.field public final B:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/devices/CloudSessionsSheetDestination$EditEnvironment;->B:Ljava/lang/String;

    return-void
.end method

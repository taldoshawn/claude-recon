.class public final Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$PermissionModeSelection;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "PermissionModeSelection"
.end annotation


# static fields
.field public static final CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$PermissionModeSelection;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$PermissionModeSelection;

    const-string v1, "PermissionModeSelection"

    const v2, -0x1408e405

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$PermissionModeSelection;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$PermissionModeSelection;

    return-void
.end method

.class public final Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ConnectorDirectory;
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
    name = "ConnectorDirectory"
.end annotation


# static fields
.field public static final CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ConnectorDirectory;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ConnectorDirectory;

    const-string v1, "ConnectorDirectory"

    const v2, 0x21760d9f

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ConnectorDirectory;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ConnectorDirectory;

    return-void
.end method

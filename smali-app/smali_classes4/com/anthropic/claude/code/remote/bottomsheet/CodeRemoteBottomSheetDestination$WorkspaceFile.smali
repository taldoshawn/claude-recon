.class public final Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WorkspaceFile;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "WorkspaceFile"
.end annotation


# instance fields
.field public final JX:Lf16/b95;

.field public final JZ:Lf16/dt2;

.field public K0:Z


# direct methods
.method public constructor <init>(Lf16/b95;Lf16/dt2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WorkspaceFile;->JX:Lf16/b95;

    iput-object p2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WorkspaceFile;->JZ:Lf16/dt2;

    return-void
.end method


# virtual methods
.method public final B37()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WorkspaceFile;->JX:Lf16/b95;

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$WorkspaceFile;->JZ:Lf16/dt2;

    filled-new-array {v0, p0}, [Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

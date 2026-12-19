.class public final Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ReceivedMessageDetail;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$StepPage;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ReceivedMessageDetail"
.end annotation


# instance fields
.field public final JX:Ljava/lang/String;

.field public final JZ:Lj18/b38;

.field public final K0:Ljava/lang/String;

.field public final K1:Lj18/ns;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lj18/b38;Ljava/lang/String;Lj18/ns;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ReceivedMessageDetail;->JX:Ljava/lang/String;

    iput-object p2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ReceivedMessageDetail;->JZ:Lj18/b38;

    iput-object p3, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ReceivedMessageDetail;->K0:Ljava/lang/String;

    iput-object p4, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ReceivedMessageDetail;->K1:Lj18/ns;

    return-void
.end method


# virtual methods
.method public final B37()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ReceivedMessageDetail;->K1:Lj18/ns;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ReceivedMessageDetail;->JX:Ljava/lang/String;

    iget-object v2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ReceivedMessageDetail;->JZ:Lj18/b38;

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ReceivedMessageDetail;->K0:Ljava/lang/String;

    filled-new-array {v0, v2, p0, v1}, [Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.class public final Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentMedia;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentViewer;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "AttachmentMedia"
.end annotation


# instance fields
.field public final JX:Lj10/b;

.field public final JZ:Lc70/q5;


# direct methods
.method public constructor <init>(Lj10/b;Lc70/q5;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentMedia;->JX:Lj10/b;

    iput-object p2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentMedia;->JZ:Lc70/q5;

    return-void
.end method


# virtual methods
.method public final B37()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentMedia;->JZ:Lc70/q5;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$AttachmentMedia;->JX:Lj10/b;

    filled-new-array {p0, v0}, [Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

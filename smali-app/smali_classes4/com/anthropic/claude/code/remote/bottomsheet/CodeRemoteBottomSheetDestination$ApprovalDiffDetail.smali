.class public final Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ApprovalDiffDetail;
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
    name = "ApprovalDiffDetail"
.end annotation


# instance fields
.field public final B:Ljava/lang/String;

.field public final C:Ljava/lang/String;

.field public final D:Ljava/lang/String;

.field public final F:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ApprovalDiffDetail;->B:Ljava/lang/String;

    iput-object p2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ApprovalDiffDetail;->C:Ljava/lang/String;

    iput-object p3, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ApprovalDiffDetail;->D:Ljava/lang/String;

    iput-boolean p4, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$ApprovalDiffDetail;->F:Z

    return-void
.end method

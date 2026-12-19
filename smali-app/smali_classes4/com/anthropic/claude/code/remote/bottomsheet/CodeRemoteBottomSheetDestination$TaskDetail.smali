.class public final Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$TaskDetail;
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
    name = "TaskDetail"
.end annotation


# instance fields
.field public final B:Ljava/lang/String;

.field public final C:Z

.field public final D:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;ZLjava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$TaskDetail;->B:Ljava/lang/String;

    iput-boolean p2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$TaskDetail;->C:Z

    iput-object p3, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$TaskDetail;->D:Ljava/lang/String;

    return-void
.end method

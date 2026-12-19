.class public final Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$Usage;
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
    name = "Usage"
.end annotation


# instance fields
.field public final B:Lk73/fj;

.field public final C:Z


# direct methods
.method public constructor <init>(Lk73/fj;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$Usage;->B:Lk73/fj;

    iput-boolean p2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/CodeRemoteBottomSheetDestination$Usage;->C:Z

    return-void
.end method

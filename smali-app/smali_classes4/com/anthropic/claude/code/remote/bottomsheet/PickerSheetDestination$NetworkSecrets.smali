.class public final Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$NetworkSecrets;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "NetworkSecrets"
.end annotation


# instance fields
.field public final B:Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$EditCloudEnvironment;

.field public final C:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$EditCloudEnvironment;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$NetworkSecrets;->B:Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$EditCloudEnvironment;

    iput-object p2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$NetworkSecrets;->C:Ljava/lang/String;

    return-void
.end method

.class public final Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$BranchRepoSelection;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "BranchRepoSelection"
.end annotation


# static fields
.field public static final CH:Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$BranchRepoSelection;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$BranchRepoSelection;

    const-string v1, "BranchRepoSelection"

    const v2, 0x159a0d09

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$BranchRepoSelection;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$BranchRepoSelection;

    return-void
.end method

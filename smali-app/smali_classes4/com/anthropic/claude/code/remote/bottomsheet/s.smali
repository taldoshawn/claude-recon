.class public abstract Lcom/anthropic/claude/code/remote/bottomsheet/s;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lf16/bq8;)Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination;
    .locals 2

    sget-object v0, Lf16/bq7;->CH:Lf16/bq7;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    sget-object v1, Lf33/z1;->CH:Lf33/z1;

    if-eqz v0, :cond_0

    new-instance v0, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$RepositorySelection;

    invoke-direct {v0, v1}, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$RepositorySelection;-><init>(Lf33/z1;)V

    return-object v0

    :cond_0
    sget-object v0, Lf16/bq6;->CH:Lf16/bq6;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$EnvironmentSelection;

    invoke-direct {v0, v1}, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$EnvironmentSelection;-><init>(Lf33/z1;)V

    return-object v0

    :cond_1
    sget-object v0, Lf16/bq5;->CH:Lf16/bq5;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_2

    new-instance v0, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$ConnectGitHub;

    invoke-direct {v0, v1}, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$ConnectGitHub;-><init>(Lf33/z1;)V

    return-object v0

    :cond_2
    invoke-static {}, Lo80/k;->X()V

    const/4 v0, 0x0

    return-object v0
.end method

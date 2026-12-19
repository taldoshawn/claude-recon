.class public final Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$AddRepositoryAfterConnectCard;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$AddRepositoryPicker;
.implements Lcom/anthropic/claude/core/logging/UntrackedDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "AddRepositoryAfterConnectCard"
.end annotation


# static fields
.field public static final CH:Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$AddRepositoryAfterConnectCard;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$AddRepositoryAfterConnectCard;

    const v1, 0x47a0109a

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$AddRepositoryAfterConnectCard;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$AddRepositoryAfterConnectCard;

    return-void
.end method


# virtual methods
.method public final D5()Lf33/z1;
    .locals 1

    sget-object v0, Lf33/z1;->CM:Lf33/z1;

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    invoke-static {p0}, Lg32/k;->C(Lg32/j;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

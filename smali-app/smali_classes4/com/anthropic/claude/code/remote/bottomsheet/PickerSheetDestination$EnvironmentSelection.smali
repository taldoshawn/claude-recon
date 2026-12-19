.class public final Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$EnvironmentSelection;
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
    name = "EnvironmentSelection"
.end annotation


# instance fields
.field public final JX:Lf33/z1;


# direct methods
.method public constructor <init>(Lf33/z1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$EnvironmentSelection;->JX:Lf33/z1;

    return-void
.end method


# virtual methods
.method public final B37()Ljava/lang/Object;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$EnvironmentSelection;->JX:Lf33/z1;

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

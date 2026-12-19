.class public final Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$AddRepositoryToSession;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$AddRepositoryPicker;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "AddRepositoryToSession"
.end annotation


# static fields
.field public static final CH:Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$AddRepositoryToSession;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$AddRepositoryToSession;

    const-string v1, "AddRepositoryToSession"

    const v2, -0x2e924de1

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$AddRepositoryToSession;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$AddRepositoryToSession;

    return-void
.end method


# virtual methods
.method public final D5()Lf33/z1;
    .locals 1

    sget-object v0, Lf33/z1;->CK:Lf33/z1;

    return-object v0
.end method

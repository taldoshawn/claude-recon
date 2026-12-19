.class public final Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$AddAnotherRepositoryToSession;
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
    name = "AddAnotherRepositoryToSession"
.end annotation


# static fields
.field public static final CH:Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$AddAnotherRepositoryToSession;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$AddAnotherRepositoryToSession;

    const-string v1, "AddAnotherRepositoryToSession"

    const v2, 0x293b5900

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$AddAnotherRepositoryToSession;->CH:Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$AddAnotherRepositoryToSession;

    return-void
.end method


# virtual methods
.method public final D5()Lf33/z1;
    .locals 1

    sget-object v0, Lf33/z1;->CL:Lf33/z1;

    return-object v0
.end method

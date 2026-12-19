.class public final Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$SubfolderSelection;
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
    name = "SubfolderSelection"
.end annotation


# instance fields
.field public final B:Lf33/ct2;

.field public final C:Ljava/util/List;


# direct methods
.method public constructor <init>(Lf33/ct2;Ljava/util/List;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$SubfolderSelection;->B:Lf33/ct2;

    iput-object p2, p0, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$SubfolderSelection;->C:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 3

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/bottomsheet/PickerSheetDestination$SubfolderSelection;->C:Ljava/util/List;

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v0

    const-string v1, "SubfolderSelection(depth="

    const-string v2, ")"

    invoke-static {v0, v1, v2}, Le8/l;->P(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

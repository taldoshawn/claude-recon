.class public final Lcom/anthropic/claude/chat/bottomsheet/model/ModelSelectorBottomSheetDestination$SelectModel;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chat/bottomsheet/model/ModelSelectorBottomSheetDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chat/bottomsheet/model/ModelSelectorBottomSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "SelectModel"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.bottomsheet.model.ModelSelectorBottomSheetDestination.SelectModel\nvoiceScoped\nc:Z"


# instance fields
.field public final B:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lcom/anthropic/claude/chat/bottomsheet/model/ModelSelectorBottomSheetDestination$SelectModel;->B:Z

    return-void
.end method


# virtual methods
.method public final C()Z
    .locals 1

    iget-boolean v0, p0, Lcom/anthropic/claude/chat/bottomsheet/model/ModelSelectorBottomSheetDestination$SelectModel;->B:Z

    return v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v2, 0x1

    if-ne p0, p1, :cond_0

    return v2

    :cond_0
    instance-of v0, p1, Lcom/anthropic/claude/chat/bottomsheet/model/ModelSelectorBottomSheetDestination$SelectModel;

    const/4 v3, 0x0

    if-nez v0, :cond_1

    return v3

    :cond_1
    check-cast p1, Lcom/anthropic/claude/chat/bottomsheet/model/ModelSelectorBottomSheetDestination$SelectModel;

    iget-boolean v0, p0, Lcom/anthropic/claude/chat/bottomsheet/model/ModelSelectorBottomSheetDestination$SelectModel;->B:Z

    iget-boolean v1, p1, Lcom/anthropic/claude/chat/bottomsheet/model/ModelSelectorBottomSheetDestination$SelectModel;->B:Z

    if-eq v0, v1, :cond_2

    return v3

    :cond_2
    return v2
.end method

.method public final hashCode()I
    .locals 1

    iget-boolean p0, p0, Lcom/anthropic/claude/chat/bottomsheet/model/ModelSelectorBottomSheetDestination$SelectModel;->B:Z

    invoke-static {p0}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v0

    return v0
.end method

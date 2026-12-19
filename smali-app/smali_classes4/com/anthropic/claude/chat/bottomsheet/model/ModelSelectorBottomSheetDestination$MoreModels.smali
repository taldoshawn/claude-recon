.class public final Lcom/anthropic/claude/chat/bottomsheet/model/ModelSelectorBottomSheetDestination$MoreModels;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chat/bottomsheet/model/ModelSelectorBottomSheetDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chat/bottomsheet/model/ModelSelectorBottomSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "MoreModels"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/model/ModelSelectorBottomSheetDestination$MoreModels;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.bottomsheet.model.ModelSelectorBottomSheetDestination.MoreModels\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/model/ModelSelectorBottomSheetDestination$MoreModels;

    const v1, 0x3e310adf

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/chat/bottomsheet/model/ModelSelectorBottomSheetDestination$MoreModels;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/model/ModelSelectorBottomSheetDestination$MoreModels;

    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "MoreModels"

    return-object v0
.end method

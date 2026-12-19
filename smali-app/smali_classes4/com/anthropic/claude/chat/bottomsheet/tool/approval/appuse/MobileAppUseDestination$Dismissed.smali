.class public final Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/MobileAppUseDestination$Dismissed;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/MobileAppUseDestination;
.implements Lcom/anthropic/claude/core/logging/EmptyDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/MobileAppUseDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Dismissed"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/MobileAppUseDestination$Dismissed;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.bottomsheet.tool.approval.appuse.MobileAppUseDestination.Dismissed\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/MobileAppUseDestination$Dismissed;

    const-string v1, "Dismissed"

    const v2, 0x4ae8947d    # 7621182.5f

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/MobileAppUseDestination$Dismissed;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/MobileAppUseDestination$Dismissed;

    return-void
.end method

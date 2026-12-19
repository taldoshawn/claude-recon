.class public final Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/MobileAppUseDestination$Approval;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/MobileAppUseDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/MobileAppUseDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Approval"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/MobileAppUseDestination$Approval;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.bottomsheet.tool.approval.appuse.MobileAppUseDestination.Approval\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/MobileAppUseDestination$Approval;

    const-string v1, "Approval"

    const v2, -0x12153411

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/MobileAppUseDestination$Approval;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/tool/approval/appuse/MobileAppUseDestination$Approval;

    return-void
.end method

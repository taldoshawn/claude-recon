.class public final Lcom/anthropic/claude/chat/menu/ChatItemMenuDialogDestination$ChangeProject;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chat/menu/ChatItemMenuDialogDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chat/menu/ChatItemMenuDialogDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ChangeProject"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/chat/menu/ChatItemMenuDialogDestination$ChangeProject;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.menu.ChatItemMenuDialogDestination.ChangeProject\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/chat/menu/ChatItemMenuDialogDestination$ChangeProject;

    const-string v1, "ChangeProject"

    const v2, 0x38533e9d

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/chat/menu/ChatItemMenuDialogDestination$ChangeProject;->INSTANCE:Lcom/anthropic/claude/chat/menu/ChatItemMenuDialogDestination$ChangeProject;

    return-void
.end method

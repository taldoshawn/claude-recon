.class public final Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$VoiceSettings;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "VoiceSettings"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$VoiceSettings;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.bottomsheet.ChatScreenModalBottomSheetDestination.VoiceSettings\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$VoiceSettings;

    const v1, 0x5872cf3b

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$VoiceSettings;->INSTANCE:Lcom/anthropic/claude/chat/bottomsheet/ChatScreenModalBottomSheetDestination$VoiceSettings;

    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "VoiceSettings"

    return-object v0
.end method

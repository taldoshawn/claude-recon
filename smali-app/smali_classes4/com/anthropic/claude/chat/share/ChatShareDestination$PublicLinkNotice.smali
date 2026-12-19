.class public final Lcom/anthropic/claude/chat/share/ChatShareDestination$PublicLinkNotice;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chat/share/ChatShareDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chat/share/ChatShareDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "PublicLinkNotice"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/chat/share/ChatShareDestination$PublicLinkNotice;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.share.ChatShareDestination.PublicLinkNotice\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/chat/share/ChatShareDestination$PublicLinkNotice;

    const-string v1, "PublicLinkNotice"

    const v2, 0x1dbd35de

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/chat/share/ChatShareDestination$PublicLinkNotice;->INSTANCE:Lcom/anthropic/claude/chat/share/ChatShareDestination$PublicLinkNotice;

    return-void
.end method

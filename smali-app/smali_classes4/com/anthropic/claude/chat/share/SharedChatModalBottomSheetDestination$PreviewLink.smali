.class public final Lcom/anthropic/claude/chat/share/SharedChatModalBottomSheetDestination$PreviewLink;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chat/share/SharedChatModalBottomSheetDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chat/share/SharedChatModalBottomSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "PreviewLink"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.share.SharedChatModalBottomSheetDestination.PreviewLink\nsource\nurl\nc:Mn?T"


# instance fields
.field public final B:Lk09/lq;

.field public final C:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lk09/lq;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/share/SharedChatModalBottomSheetDestination$PreviewLink;->B:Lk09/lq;

    iput-object p2, p0, Lcom/anthropic/claude/chat/share/SharedChatModalBottomSheetDestination$PreviewLink;->C:Ljava/lang/String;

    return-void
.end method

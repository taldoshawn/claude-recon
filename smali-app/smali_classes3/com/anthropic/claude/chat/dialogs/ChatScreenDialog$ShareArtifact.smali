.class public final Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$ShareArtifact;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ShareArtifact"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.dialogs.ChatScreenDialog.ShareArtifact\nparams\nc:M"


# instance fields
.field public final B:Ld77/s;


# direct methods
.method public constructor <init>(Ld77/s;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$ShareArtifact;->B:Ld77/s;

    return-void
.end method


# virtual methods
.method public final B38()Ld77/s;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/chat/dialogs/ChatScreenDialog$ShareArtifact;->B:Ld77/s;

    return-object v0
.end method

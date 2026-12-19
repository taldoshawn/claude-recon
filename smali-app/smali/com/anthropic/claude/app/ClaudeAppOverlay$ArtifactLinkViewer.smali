.class public final Lcom/anthropic/claude/app/ClaudeAppOverlay$ArtifactLinkViewer;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/app/ClaudeAppOverlay$ShellPlacedViewer;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/app/ClaudeAppOverlay;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ArtifactLinkViewer"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "ClaudeAppOverlay.ArtifactLinkViewer\nparams\nc:M"


# instance fields
.field public final B:Ld66/f;


# direct methods
.method public constructor <init>(Ld66/f;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ArtifactLinkViewer;->B:Ld66/f;

    return-void
.end method


# virtual methods
.method public final DW()Z
    .locals 1

    invoke-interface {p0}, Lcom/anthropic/router/model/Overlay;->CH()Z

    move-result v0

    return v0
.end method

.class public final Lcom/anthropic/claude/app/ClaudeAppOverlay$CodeArtifactViewer;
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
    name = "CodeArtifactViewer"
.end annotation


# instance fields
.field public final B:Ld68/gl;


# direct methods
.method public constructor <init>(Ld68/gl;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/ClaudeAppOverlay$CodeArtifactViewer;->B:Ld68/gl;

    return-void
.end method

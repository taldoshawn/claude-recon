.class public final Lcom/anthropic/claude/app/ClaudeAppOverlay$ViewerCover;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/app/ClaudeAppOverlay;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/app/ClaudeAppOverlay;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ViewerCover"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/app/ClaudeAppOverlay$ViewerCover;

.field public static final a:Ljava/lang/String; = "ClaudeAppOverlay.CodeArtifactFullScreen\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ViewerCover;

    const v1, 0x8049ad2

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/app/ClaudeAppOverlay$ViewerCover;->INSTANCE:Lcom/anthropic/claude/app/ClaudeAppOverlay$ViewerCover;

    return-void
.end method


# virtual methods
.method public final LZ()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "ViewerCover"

    return-object v0
.end method

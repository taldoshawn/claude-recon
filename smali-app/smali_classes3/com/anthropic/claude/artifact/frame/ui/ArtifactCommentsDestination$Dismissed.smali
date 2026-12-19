.class public final Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$Dismissed;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination;
.implements Lcom/anthropic/claude/core/logging/EmptyDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Dismissed"
.end annotation


# static fields
.field public static final CH:Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$Dismissed;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$Dismissed;

    const-string v1, "Dismissed"

    const v2, 0x2678eda5

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$Dismissed;->CH:Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$Dismissed;

    return-void
.end method


# virtual methods
.method public final bridge B()I
    .locals 1

    const/4 v0, 0x3

    return v0
.end method

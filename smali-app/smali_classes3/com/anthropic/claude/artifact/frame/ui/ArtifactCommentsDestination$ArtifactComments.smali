.class public final Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$ArtifactComments;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ArtifactComments"
.end annotation


# static fields
.field public static final CH:Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$ArtifactComments;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$ArtifactComments;

    const-string v1, "ArtifactComments"

    const v2, 0x6145d96a

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$ArtifactComments;->CH:Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$ArtifactComments;

    return-void
.end method


# virtual methods
.method public final bridge B()I
    .locals 1

    const/4 v0, 0x3

    return v0
.end method

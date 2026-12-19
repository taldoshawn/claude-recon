.class public final Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$ArtifactCommentDraft;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ArtifactCommentDraft"
.end annotation


# instance fields
.field public final B:Ld64/bk;


# direct methods
.method public constructor <init>(Ld64/bk;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination$ArtifactCommentDraft;->B:Ld64/bk;

    return-void
.end method


# virtual methods
.method public final bridge B()I
    .locals 1

    const/4 v0, 0x3

    return v0
.end method

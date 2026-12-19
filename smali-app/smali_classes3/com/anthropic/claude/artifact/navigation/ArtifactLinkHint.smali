.class public final Lcom/anthropic/claude/artifact/navigation/ArtifactLinkHint;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Ll04/d0;


# instance fields
.field public final B:Ld74/b3;

.field public final C:Z

.field public final D:Ld68/jd;

.field public final F:Ld68/gl;


# direct methods
.method public synthetic constructor <init>(Ld74/b3;)V
    .locals 1

    .line 64
    const/4 v0, 0x0

    .line 65
    invoke-direct {p0, p1, v0, v0, v0}, Lcom/anthropic/claude/artifact/navigation/ArtifactLinkHint;-><init>(Ld74/b3;ZLd68/jd;Ld68/gl;)V

    return-void
.end method

.method public constructor <init>(Ld74/b3;ZLd68/jd;Ld68/gl;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/artifact/navigation/ArtifactLinkHint;->B:Ld74/b3;

    iput-boolean p2, p0, Lcom/anthropic/claude/artifact/navigation/ArtifactLinkHint;->C:Z

    iput-object p3, p0, Lcom/anthropic/claude/artifact/navigation/ArtifactLinkHint;->D:Ld68/jd;

    iput-object p4, p0, Lcom/anthropic/claude/artifact/navigation/ArtifactLinkHint;->F:Ld68/gl;

    return-void
.end method

.method public static B38(Lcom/anthropic/claude/artifact/navigation/ArtifactLinkHint;Ld74/b2;Ld68/jd;Ld68/gl;I)Lcom/anthropic/claude/artifact/navigation/ArtifactLinkHint;
    .locals 2

    and-int/lit8 v0, p4, 0x1

    if-eqz v0, :cond_0

    iget-object p1, p0, Lcom/anthropic/claude/artifact/navigation/ArtifactLinkHint;->B:Ld74/b3;

    :cond_0
    and-int/lit8 v0, p4, 0x2

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    iget-boolean v1, p0, Lcom/anthropic/claude/artifact/navigation/ArtifactLinkHint;->C:Z

    :cond_1
    and-int/lit8 v0, p4, 0x4

    if-eqz v0, :cond_2

    iget-object p2, p0, Lcom/anthropic/claude/artifact/navigation/ArtifactLinkHint;->D:Ld68/jd;

    :cond_2
    and-int/lit8 v0, p4, 0x8

    if-eqz v0, :cond_3

    iget-object p3, p0, Lcom/anthropic/claude/artifact/navigation/ArtifactLinkHint;->F:Ld68/gl;

    :cond_3
    new-instance v0, Lcom/anthropic/claude/artifact/navigation/ArtifactLinkHint;

    invoke-direct {v0, p1, v1, p2, p3}, Lcom/anthropic/claude/artifact/navigation/ArtifactLinkHint;-><init>(Ld74/b3;ZLd68/jd;Ld68/gl;)V

    return-object v0
.end method


# virtual methods
.method public final B39()Ld74/b3;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/artifact/navigation/ArtifactLinkHint;->B:Ld74/b3;

    return-object v0
.end method

.method public final B40()Ld68/gl;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/artifact/navigation/ArtifactLinkHint;->F:Ld68/gl;

    return-object v0
.end method

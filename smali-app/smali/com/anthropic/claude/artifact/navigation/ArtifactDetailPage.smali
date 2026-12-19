.class public final Lcom/anthropic/claude/artifact/navigation/ArtifactDetailPage;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/router/model/Destination;
.implements Lk58/bn;
.implements Lk58/bm;


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.artifact.navigation.ArtifactDetailPage\nlink\ntitle\nisOwn\nc:#0:?T:Z"


# instance fields
.field public final B:Ld68/bm;

.field public final C:Ljava/lang/String;

.field public final D:Z


# direct methods
.method public constructor <init>(Ld68/bm;Ljava/lang/String;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/artifact/navigation/ArtifactDetailPage;->B:Ld68/bm;

    iput-object p2, p0, Lcom/anthropic/claude/artifact/navigation/ArtifactDetailPage;->C:Ljava/lang/String;

    iput-boolean p3, p0, Lcom/anthropic/claude/artifact/navigation/ArtifactDetailPage;->D:Z

    return-void
.end method

.method public static a(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, Ld68/bn;->B:Ld68/bn;

    return-object v0
.end method


# virtual methods
.method public final B()I
    .locals 1

    const/4 v0, 0x3

    return v0
.end method

.method public final B38()Ld68/gl;
    .locals 11

    new-instance v10, Ld68/gl;

    new-instance v0, Ld68/fc;

    iget-object v1, p0, Lcom/anthropic/claude/artifact/navigation/ArtifactDetailPage;->C:Ljava/lang/String;

    iget-object v2, p0, Lcom/anthropic/claude/artifact/navigation/ArtifactDetailPage;->B:Ld68/bm;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0x1c

    invoke-direct/range {v0 .. v5}, Ld68/fc;-><init>(Ljava/lang/String;Ld68/bm;Ld68/f8;Ljava/lang/Integer;I)V

    new-instance v2, Ld68/c2;

    iget-boolean p0, p0, Lcom/anthropic/claude/artifact/navigation/ArtifactDetailPage;->D:Z

    invoke-direct {v2, p0}, Ld68/c2;-><init>(Z)V

    move-object v1, v0

    move-object v0, v10

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const v9, 0x1ffffc

    invoke-direct/range {v0 .. v9}, Ld68/gl;-><init>(Ld68/fc;Ld68/c8;Lc70/hm;ZZZLjava/lang/String;Ld68/j2;I)V

    return-object v10
.end method

.method public final CT()Ll04/c;
    .locals 1

    sget-object v0, Lj67/b;->CH:Lj67/b;

    return-object v0
.end method

.method public final Q8()Ljava/lang/Object;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/artifact/navigation/ArtifactDetailPage;->B:Ld68/bm;

    invoke-virtual {p0}, Ld68/bm;->ZL()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lk32/c2;->B(Ljava/lang/String;)Lk32/c2;

    move-result-object v0

    return-object v0
.end method

.method public final getKey()Ljava/lang/Object;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/artifact/navigation/ArtifactDetailPage;->B:Ld68/bm;

    invoke-virtual {p0}, Ld68/bm;->B48()Ld68/bm;

    move-result-object v0

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    iget-object v2, p0, Lcom/anthropic/claude/artifact/navigation/ArtifactDetailPage;->B:Ld68/bm;

    iget-object v0, p0, Lcom/anthropic/claude/artifact/navigation/ArtifactDetailPage;->C:Ljava/lang/String;

    const/4 v3, 0x0

    if-eqz v0, :cond_0

    const/4 v3, 0x1

    :cond_0
    iget-boolean p0, p0, Lcom/anthropic/claude/artifact/navigation/ArtifactDetailPage;->D:Z

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v0, "ArtifactDetailPage(link="

    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ", hasTitle="

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v0, ", isOwn="

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-static {v1, p0, v0}, Le57/j;->D(Ljava/lang/StringBuilder;ZLjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

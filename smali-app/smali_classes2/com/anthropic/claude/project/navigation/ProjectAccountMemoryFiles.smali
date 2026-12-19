.class public final Lcom/anthropic/claude/project/navigation/ProjectAccountMemoryFiles;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/project/navigation/ProjectPage;


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.project.navigation.ProjectAccountMemoryFiles\nprojectId\nc:V\u00cf\u00d0"


# instance fields
.field public final B:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/project/navigation/ProjectAccountMemoryFiles;->B:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final BD()I
    .locals 1

    const/4 v0, 0x3

    return v0
.end method

.method public final getKey()Ljava/lang/Object;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/project/navigation/ProjectAccountMemoryFiles;->B:Ljava/lang/String;

    new-instance v0, Lk32/dn;

    invoke-direct {v0, p0}, Lk32/dn;-><init>(Ljava/lang/String;)V

    return-object v0
.end method

.method public final getParent()Lcom/anthropic/router/model/Destination;
    .locals 2

    new-instance v0, Lcom/anthropic/claude/project/navigation/ProjectMemory;

    new-instance v1, Li77/g;

    iget-object p0, p0, Lcom/anthropic/claude/project/navigation/ProjectAccountMemoryFiles;->B:Ljava/lang/String;

    invoke-direct {v1, p0}, Li77/g;-><init>(Ljava/lang/String;)V

    invoke-direct {v0, v1}, Lcom/anthropic/claude/project/navigation/ProjectMemory;-><init>(Li77/g;)V

    return-object v0
.end method

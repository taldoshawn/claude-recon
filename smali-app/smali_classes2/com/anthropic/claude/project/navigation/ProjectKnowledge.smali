.class public final Lcom/anthropic/claude/project/navigation/ProjectKnowledge;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/project/navigation/ProjectPage;


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.project.navigation.ProjectKnowledge\nparams\nc:M"


# instance fields
.field public final B:Li79/cl;


# direct methods
.method public constructor <init>(Li79/cl;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/project/navigation/ProjectKnowledge;->B:Li79/cl;

    return-void
.end method


# virtual methods
.method public final BD()I
    .locals 1

    const/4 v0, 0x3

    return v0
.end method

.method public final getKey()Ljava/lang/Object;
    .locals 2

    iget-object p0, p0, Lcom/anthropic/claude/project/navigation/ProjectKnowledge;->B:Li79/cl;

    invoke-virtual {p0}, Li79/cl;->N1()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Lk32/dn;

    invoke-direct {v1, v0}, Lk32/dn;-><init>(Ljava/lang/String;)V

    return-object v1
.end method

.method public final getParent()Lcom/anthropic/router/model/Destination;
    .locals 3

    new-instance v0, Lcom/anthropic/claude/project/navigation/ProjectDetails;

    new-instance v1, Li75/cg;

    iget-object p0, p0, Lcom/anthropic/claude/project/navigation/ProjectKnowledge;->B:Li79/cl;

    invoke-virtual {p0}, Li79/cl;->N1()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Li75/cg;-><init>(Ljava/lang/String;)V

    invoke-direct {v0, v1}, Lcom/anthropic/claude/project/navigation/ProjectDetails;-><init>(Li75/cg;)V

    return-object v0
.end method

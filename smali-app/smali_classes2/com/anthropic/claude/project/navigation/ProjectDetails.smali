.class public final Lcom/anthropic/claude/project/navigation/ProjectDetails;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/project/navigation/ProjectPage;
.implements Lk58/l;


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.project.navigation.ProjectDetails\nparams\nc:M"


# instance fields
.field public final B:Li75/cg;


# direct methods
.method public constructor <init>(Li75/cg;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/project/navigation/ProjectDetails;->B:Li75/cg;

    return-void
.end method


# virtual methods
.method public final BD()I
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final SD()I
    .locals 1

    const/4 v0, 0x3

    return v0
.end method

.method public final VM()Z
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/project/navigation/ProjectDetails;->B:Li75/cg;

    invoke-virtual {p0}, Li75/cg;->VM()Z

    move-result v0

    return v0
.end method

.method public final getKey()Ljava/lang/Object;
    .locals 2

    iget-object p0, p0, Lcom/anthropic/claude/project/navigation/ProjectDetails;->B:Li75/cg;

    invoke-virtual {p0}, Li75/cg;->N1()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Lk32/dn;

    invoke-direct {v1, v0}, Lk32/dn;-><init>(Ljava/lang/String;)V

    return-object v1
.end method

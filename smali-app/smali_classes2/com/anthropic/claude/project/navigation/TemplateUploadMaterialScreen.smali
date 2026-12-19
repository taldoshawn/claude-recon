.class public final Lcom/anthropic/claude/project/navigation/TemplateUploadMaterialScreen;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/project/navigation/ProjectPage;


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.project.navigation.TemplateUploadMaterialScreen\nparams\nc:M"


# instance fields
.field public final B:Li74/bf;


# direct methods
.method public constructor <init>(Li74/bf;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/project/navigation/TemplateUploadMaterialScreen;->B:Li74/bf;

    return-void
.end method


# virtual methods
.method public final BD()I
    .locals 1

    const/4 v0, 0x2

    return v0
.end method

.method public final getKey()Ljava/lang/Object;
    .locals 2

    iget-object p0, p0, Lcom/anthropic/claude/project/navigation/TemplateUploadMaterialScreen;->B:Li74/bf;

    invoke-virtual {p0}, Li74/bf;->N1()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Lk32/dn;

    invoke-direct {v1, v0}, Lk32/dn;-><init>(Ljava/lang/String;)V

    return-object v1
.end method

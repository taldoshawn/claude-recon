.class public final Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Dismissed;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination;
.implements Lcom/anthropic/claude/core/logging/EmptyDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Dismissed"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Dismissed;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.project.knowledge.ProjectKnowledgePreviewDestination.Dismissed\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Dismissed;

    const-string v1, "Dismissed"

    const v2, -0xea30154

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Dismissed;->INSTANCE:Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Dismissed;

    return-void
.end method

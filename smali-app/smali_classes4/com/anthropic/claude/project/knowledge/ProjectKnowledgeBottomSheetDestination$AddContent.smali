.class public final Lcom/anthropic/claude/project/knowledge/ProjectKnowledgeBottomSheetDestination$AddContent;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/project/knowledge/ProjectKnowledgeBottomSheetDestination;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/project/knowledge/ProjectKnowledgeBottomSheetDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "AddContent"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/project/knowledge/ProjectKnowledgeBottomSheetDestination$AddContent;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.project.knowledge.ProjectKnowledgeBottomSheetDestination.AddContent\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/project/knowledge/ProjectKnowledgeBottomSheetDestination$AddContent;

    const-string v1, "AddContent"

    const v2, -0x7642c65f

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/project/knowledge/ProjectKnowledgeBottomSheetDestination$AddContent;->INSTANCE:Lcom/anthropic/claude/project/knowledge/ProjectKnowledgeBottomSheetDestination$AddContent;

    return-void
.end method

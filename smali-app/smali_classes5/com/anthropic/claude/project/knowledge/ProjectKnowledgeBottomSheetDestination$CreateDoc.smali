.class public final Lcom/anthropic/claude/project/knowledge/ProjectKnowledgeBottomSheetDestination$CreateDoc;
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
    name = "CreateDoc"
.end annotation


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/project/knowledge/ProjectKnowledgeBottomSheetDestination$CreateDoc;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.project.knowledge.ProjectKnowledgeBottomSheetDestination.CreateDoc\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/project/knowledge/ProjectKnowledgeBottomSheetDestination$CreateDoc;

    const-string v1, "CreateDoc"

    const v2, -0x407cf78d

    invoke-direct {v0, v2, v1}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/project/knowledge/ProjectKnowledgeBottomSheetDestination$CreateDoc;->INSTANCE:Lcom/anthropic/claude/project/knowledge/ProjectKnowledgeBottomSheetDestination$CreateDoc;

    return-void
.end method

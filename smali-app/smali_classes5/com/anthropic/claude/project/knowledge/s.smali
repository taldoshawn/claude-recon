.class public final enum Lcom/anthropic/claude/project/knowledge/s;
.super Ljava/lang/Enum;
.source "SourceFile"


# static fields
.field public static final enum CF:Lcom/anthropic/claude/project/knowledge/s;

.field public static final enum CG:Lcom/anthropic/claude/project/knowledge/s;

.field public static final synthetic CH:[Lcom/anthropic/claude/project/knowledge/s;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.project.knowledge.ProjectKnowledgePreviewDestination.Preview.Kind\ne"


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v3, Lcom/anthropic/claude/project/knowledge/s;

    const-string v0, "File"

    const/4 v1, 0x0

    invoke-direct {v3, v0, v1}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v3, Lcom/anthropic/claude/project/knowledge/s;->CF:Lcom/anthropic/claude/project/knowledge/s;

    new-instance v0, Lcom/anthropic/claude/project/knowledge/s;

    const-string v1, "Doc"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/anthropic/claude/project/knowledge/s;->CG:Lcom/anthropic/claude/project/knowledge/s;

    filled-new-array {v3, v0}, [Lcom/anthropic/claude/project/knowledge/s;

    move-result-object v0

    sput-object v0, Lcom/anthropic/claude/project/knowledge/s;->CH:[Lcom/anthropic/claude/project/knowledge/s;

    return-void
.end method

.method public static values()[Lcom/anthropic/claude/project/knowledge/s;
    .locals 1

    sget-object v0, Lcom/anthropic/claude/project/knowledge/s;->CH:[Lcom/anthropic/claude/project/knowledge/s;

    invoke-virtual {v0}, Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/anthropic/claude/project/knowledge/s;

    return-object v0
.end method

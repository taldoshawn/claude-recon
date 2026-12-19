.class public final Lcom/anthropic/claude/project/knowledge/c;
.super Lg51/c;
.source "SourceFile"


# static fields
.field public static final synthetic JX:I


# instance fields
.field public final B:Ljava/lang/String;

.field public final C:Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Preview;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Preview;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/project/knowledge/c;->B:Ljava/lang/String;

    iput-object p2, p0, Lcom/anthropic/claude/project/knowledge/c;->C:Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Preview;

    return-void
.end method


# virtual methods
.method public final B38()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/project/knowledge/c;->B:Ljava/lang/String;

    return-object v0
.end method

.method public final B39()Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Preview;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/project/knowledge/c;->C:Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Preview;

    return-object v0
.end method

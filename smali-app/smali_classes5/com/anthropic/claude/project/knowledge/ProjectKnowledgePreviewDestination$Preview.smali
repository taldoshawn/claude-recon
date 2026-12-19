.class public final Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Preview;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination;
.implements Ll07/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Preview"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.project.knowledge.ProjectKnowledgePreviewDestination.Preview\nfileId\nkind\nc:T:M"


# instance fields
.field public final B:Ljava/lang/String;

.field public final C:Lcom/anthropic/claude/project/knowledge/s;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/anthropic/claude/project/knowledge/s;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Preview;->B:Ljava/lang/String;

    iput-object p2, p0, Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Preview;->C:Lcom/anthropic/claude/project/knowledge/s;

    return-void
.end method

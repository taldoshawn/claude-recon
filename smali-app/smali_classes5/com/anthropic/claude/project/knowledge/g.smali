.class public final Lcom/anthropic/claude/project/knowledge/g;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CH:Z

.field public final synthetic CJ:Li88/ck;

.field public final synthetic CK:Ljava/lang/String;

.field public final synthetic CL:Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Preview;

.field public final synthetic CM:Lp69/g;


# direct methods
.method public constructor <init>(Li88/ck;Ljava/lang/String;Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Preview;Lp69/g;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/project/knowledge/g;->CJ:Li88/ck;

    iput-object p2, p0, Lcom/anthropic/claude/project/knowledge/g;->CK:Ljava/lang/String;

    iput-object p3, p0, Lcom/anthropic/claude/project/knowledge/g;->CL:Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Preview;

    iput-object p4, p0, Lcom/anthropic/claude/project/knowledge/g;->CM:Lp69/g;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/project/knowledge/g;->CH:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/project/knowledge/g;->CL:Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Preview;

    iget-object v0, v0, Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Preview;->B:Ljava/lang/String;

    const/4 v1, 0x1

    iput-boolean v1, p0, Lcom/anthropic/claude/project/knowledge/g;->CH:Z

    iget-object v1, p0, Lcom/anthropic/claude/project/knowledge/g;->CJ:Li88/ck;

    iget-object v2, p0, Lcom/anthropic/claude/project/knowledge/g;->CK:Ljava/lang/String;

    invoke-virtual {v1, v2, v0, p0}, Li88/ck;->CC(Ljava/lang/String;Ljava/lang/String;Lg51/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_0

    return-object v1

    :cond_0
    iget-object p0, p0, Lcom/anthropic/claude/project/knowledge/g;->CM:Lp69/g;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {p0, v0}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.class public final Lcom/anthropic/claude/project/knowledge/d;
.super Lg51/g;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lg51/g;->CH:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination;

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    sget-object v1, Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Dismissed;->INSTANCE:Lcom/anthropic/claude/project/knowledge/ProjectKnowledgePreviewDestination$Dismissed;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

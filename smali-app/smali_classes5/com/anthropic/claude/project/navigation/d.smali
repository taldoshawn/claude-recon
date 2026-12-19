.class public final synthetic Lcom/anthropic/claude/project/navigation/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public final synthetic CF:Lk58/bb;

.field public final synthetic CG:Li75/cg;


# direct methods
.method public synthetic constructor <init>(Lk58/bb;Li75/cg;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/project/navigation/d;->CF:Lk58/bb;

    iput-object p2, p0, Lcom/anthropic/claude/project/navigation/d;->CG:Li75/cg;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    iget-object v0, p0, Lcom/anthropic/claude/project/navigation/d;->CF:Lk58/bb;

    iget-object v11, v0, Lk58/bb;->L:Le58/bp;

    new-instance v0, Ll04/d6;

    new-instance v1, Lcom/anthropic/claude/project/navigation/ProjectKnowledge;

    new-instance v2, Li79/cl;

    iget-object p0, p0, Lcom/anthropic/claude/project/navigation/d;->CG:Li75/cg;

    iget-object v4, p0, Li75/cg;->B:Ljava/lang/String;

    invoke-direct {v2, v4}, Li79/cl;-><init>(Ljava/lang/String;)V

    invoke-direct {v1, v2}, Lcom/anthropic/claude/project/navigation/ProjectKnowledge;-><init>(Li79/cl;)V

    const/4 v5, 0x0

    if-eqz v3, :cond_0

    new-instance v5, Lcom/anthropic/claude/project/navigation/AddContentAsked;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    :cond_0
    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/16 v10, 0x3ee

    invoke-direct/range {v0 .. v10}, Ll04/d6;-><init>(Lcom/anthropic/router/model/Destination;Ljava/lang/String;Ll04/bf;ZLl04/d0;ZIZZI)V

    invoke-virtual {v11, v0}, Le58/bp;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

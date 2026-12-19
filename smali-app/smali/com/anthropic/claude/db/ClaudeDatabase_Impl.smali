.class public final Lcom/anthropic/claude/db/ClaudeDatabase_Impl;
.super Lcom/anthropic/claude/db/ClaudeDatabase;
.source "SourceFile"


# instance fields
.field public final N:Lp51/p;

.field public final P:Lp51/p;

.field public final Q:Lp51/p;

.field public final R:Lp51/p;

.field public final S:Lp51/p;

.field public final T:Lp51/p;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lcom/anthropic/claude/db/ClaudeDatabase;-><init>()V

    new-instance v0, Lg80/b0;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lg80/b0;-><init>(Lcom/anthropic/claude/db/ClaudeDatabase_Impl;B)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/db/ClaudeDatabase_Impl;->N:Lp51/p;

    new-instance v0, Lg80/b0;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, Lg80/b0;-><init>(Lcom/anthropic/claude/db/ClaudeDatabase_Impl;B)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/db/ClaudeDatabase_Impl;->P:Lp51/p;

    new-instance v0, Lg80/b0;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, Lg80/b0;-><init>(Lcom/anthropic/claude/db/ClaudeDatabase_Impl;B)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/db/ClaudeDatabase_Impl;->Q:Lp51/p;

    new-instance v0, Lg80/b0;

    const/4 v1, 0x3

    invoke-direct {v0, p0, v1}, Lg80/b0;-><init>(Lcom/anthropic/claude/db/ClaudeDatabase_Impl;B)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/db/ClaudeDatabase_Impl;->R:Lp51/p;

    new-instance v0, Lg80/b0;

    const/4 v1, 0x4

    invoke-direct {v0, p0, v1}, Lg80/b0;-><init>(Lcom/anthropic/claude/db/ClaudeDatabase_Impl;B)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/db/ClaudeDatabase_Impl;->S:Lp51/p;

    new-instance v0, Lg80/b0;

    const/4 v1, 0x5

    invoke-direct {v0, p0, v1}, Lg80/b0;-><init>(Lcom/anthropic/claude/db/ClaudeDatabase_Impl;B)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/db/ClaudeDatabase_Impl;->T:Lp51/p;

    return-void
.end method


# virtual methods
.method public final C()Ljava/util/List;
    .locals 1

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    return-object v0
.end method

.method public final D()Lb76/b2;
    .locals 10

    new-instance v7, Ljava/util/LinkedHashMap;

    invoke-direct {v7}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance v8, Ljava/util/LinkedHashMap;

    invoke-direct {v8}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance v9, Lb76/b2;

    const-string v5, "cachedProjects"

    const-string v6, "projectIdListEntries"

    const-string v0, "cachedMessages"

    const-string v1, "cachedConversations"

    const-string v2, "chatIdListEntries"

    const-string v3, "cachedCoworkSessions"

    const-string v4, "cachedArtifacts"

    filled-new-array/range {v0 .. v6}, [Ljava/lang/String;

    move-result-object v0

    invoke-direct {v9, p0, v7, v8, v0}, Lb76/b2;-><init>(Lb76/bf;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;)V

    return-object v9
.end method

.method public final F()Lf81/m;
    .locals 1

    new-instance v0, Lf81/m;

    invoke-direct {v0, p0}, Lf81/m;-><init>(Lcom/anthropic/claude/db/ClaudeDatabase_Impl;)V

    return-object v0
.end method

.method public final H()Ljava/util/Set;
    .locals 1

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    return-object v0
.end method

.method public final J()Ljava/util/Map;
    .locals 3

    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    const-class v0, Lg80/g;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    sget-object v2, Lp52/b9;->CF:Lp52/b9;

    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-class v0, Lg80/n;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-class v0, Lg80/l;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-class v0, Lg80/d;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-class v0, Lg80/j;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-class v0, Lg80/bj;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v1
.end method

.method public final K()Ljava/util/Map;
    .locals 3

    new-instance v1, Ljava/util/LinkedHashMap;

    invoke-direct {v1}, Ljava/util/LinkedHashMap;-><init>()V

    const-class v0, Lg80/g;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    sget-object v2, Lp52/b9;->CF:Lp52/b9;

    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-class v0, Lg80/n;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-class v0, Lg80/l;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-class v0, Lg80/d;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-class v0, Lg80/j;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-class v0, Lg80/bj;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v1
.end method

.method public final M()Lg80/d;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/db/ClaudeDatabase_Impl;->R:Lp51/p;

    invoke-virtual {p0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg80/d;

    return-object v0
.end method

.method public final N()Lg80/g;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/db/ClaudeDatabase_Impl;->N:Lp51/p;

    invoke-virtual {p0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg80/g;

    return-object v0
.end method

.method public final P()Lg80/j;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/db/ClaudeDatabase_Impl;->S:Lp51/p;

    invoke-virtual {p0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg80/j;

    return-object v0
.end method

.method public final Q()Lg80/l;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/db/ClaudeDatabase_Impl;->Q:Lp51/p;

    invoke-virtual {p0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg80/l;

    return-object v0
.end method

.method public final R()Lg80/n;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/db/ClaudeDatabase_Impl;->P:Lp51/p;

    invoke-virtual {p0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg80/n;

    return-object v0
.end method

.method public final S()Lg80/bj;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/db/ClaudeDatabase_Impl;->T:Lp51/p;

    invoke-virtual {p0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg80/bj;

    return-object v0
.end method

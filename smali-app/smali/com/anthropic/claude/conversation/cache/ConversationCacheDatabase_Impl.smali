.class public final Lcom/anthropic/claude/conversation/cache/ConversationCacheDatabase_Impl;
.super Lcom/anthropic/claude/conversation/cache/ConversationCacheDatabase;
.source "SourceFile"


# instance fields
.field public final M:Lp51/p;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lcom/anthropic/claude/conversation/cache/ConversationCacheDatabase;-><init>()V

    new-instance v0, Lf62/bv;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, Lf62/bv;-><init>(Ljava/lang/Object;B)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/conversation/cache/ConversationCacheDatabase_Impl;->M:Lp51/p;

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
    .locals 6

    new-instance v3, Ljava/util/LinkedHashMap;

    invoke-direct {v3}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance v4, Ljava/util/LinkedHashMap;

    invoke-direct {v4}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance v0, Lb76/b2;

    const-string v1, "snapshot_headers"

    const-string v2, "snapshot_messages"

    const-string v5, "executed_client_tools"

    filled-new-array {v5, v1, v2}, [Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, p0, v3, v4, v1}, Lb76/b2;-><init>(Lb76/bf;Ljava/util/Map;Ljava/util/Map;[Ljava/lang/String;)V

    return-object v0
.end method

.method public final F()Lf81/m;
    .locals 1

    new-instance v0, Lf81/m;

    invoke-direct {v0, p0}, Lf81/m;-><init>(Lcom/anthropic/claude/conversation/cache/ConversationCacheDatabase_Impl;)V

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

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    const-class v1, Lf81/b7;

    invoke-static {v1}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    sget-object v2, Lp52/b9;->CF:Lp52/b9;

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public final K()Ljava/util/Map;
    .locals 3

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    const-class v1, Lf81/b7;

    invoke-static {v1}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    sget-object v2, Lp52/b9;->CF:Lp52/b9;

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public final M()Lf81/b7;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/conversation/cache/ConversationCacheDatabase_Impl;->M:Lp51/p;

    invoke-virtual {p0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf81/b7;

    return-object v0
.end method

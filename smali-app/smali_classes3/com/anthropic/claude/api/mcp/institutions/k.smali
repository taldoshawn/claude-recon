.class public final Lcom/anthropic/claude/api/mcp/institutions/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq09/d;


# instance fields
.field public final B:Lq09/d;


# direct methods
.method public constructor <init>(Lq09/d;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/api/mcp/institutions/k;->B:Lq09/d;

    return-void
.end method


# virtual methods
.method public final deserialize(Lq12/f;)Ljava/lang/Object;
    .locals 3

    :try_start_0
    iget-object p0, p0, Lcom/anthropic/claude/api/mcp/institutions/k;->B:Lq09/d;

    invoke-interface {p0, p1}, Lq09/c;->deserialize(Lq12/f;)Ljava/lang/Object;

    move-result-object p1
    :try_end_0
    .catch Lkotlinx/serialization/json/JsonDecodingException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Lkotlinx/serialization/SerializationException; {:try_start_0 .. :try_end_0} :catch_1

    return-object p1

    :catch_0
    move-exception v0

    :try_start_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v1

    if-eqz v1, :cond_0

    move-object v0, v1

    :cond_0
    throw v0
    :try_end_1
    .catch Lkotlinx/serialization/SerializationException; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    move-exception v0

    new-instance v1, Lcom/anthropic/claude/api/mcp/institutions/UnreadableElement;

    const/4 v2, 0x0

    invoke-direct {v1, v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1
.end method

.method public final getDescriptor()Lq11/g;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/api/mcp/institutions/k;->B:Lq09/d;

    invoke-interface {p0}, Lq09/j;->getDescriptor()Lq11/g;

    move-result-object v0

    return-object v0
.end method

.method public final serialize(Lq12/g;Ljava/lang/Object;)V
    .locals 0

    iget-object p0, p0, Lcom/anthropic/claude/api/mcp/institutions/k;->B:Lq09/d;

    invoke-interface {p0, p1, p2}, Lq09/j;->serialize(Lq12/g;Ljava/lang/Object;)V

    return-void
.end method

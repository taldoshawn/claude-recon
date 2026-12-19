.class public final Lcom/anthropic/claude/api/mcp/institutions/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq09/d;


# static fields
.field public static final B:Lcom/anthropic/claude/api/mcp/institutions/j;

.field public static final C:Lq13/g;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/api/mcp/institutions/j;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/anthropic/claude/api/mcp/institutions/j;->B:Lcom/anthropic/claude/api/mcp/institutions/j;

    const-class v0, Ld09/hw;

    invoke-static {v0}, Lg51/p;->B(Ljava/lang/Class;)Lg51/n;

    move-result-object v0

    new-instance v1, Lq13/g;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2}, Lq13/g;-><init>(Lq09/d;B)V

    sput-object v1, Lcom/anthropic/claude/api/mcp/institutions/j;->C:Lq13/g;

    return-void
.end method


# virtual methods
.method public final deserialize(Lq12/f;)Ljava/lang/Object;
    .locals 3

    sget-object v0, Lcom/anthropic/claude/api/mcp/institutions/j;->C:Lq13/g;

    invoke-virtual {v0, p1}, Lq13/b;->deserialize(Lq12/f;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/util/List;

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v0

    const/16 v1, 0x64

    if-gt v0, v1, :cond_1

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const/4 v2, 0x0

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld09/hw;

    iget-object v1, v0, Ld09/hw;->B:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    iget-object v0, v0, Ld09/hw;->C:Ljava/lang/String;

    invoke-static {v1, v2, v0}, Lz7/d;->D(IILjava/lang/String;)I

    move-result v2

    goto :goto_0

    :cond_0
    const/16 v0, 0x1388

    if-gt v2, v0, :cond_1

    return-object p0

    :cond_1
    new-instance v0, Lcom/anthropic/claude/api/mcp/institutions/TooMuchToLayOut;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0
.end method

.method public final getDescriptor()Lq11/g;
    .locals 1

    sget-object v0, Lcom/anthropic/claude/api/mcp/institutions/j;->C:Lq13/g;

    iget-object v0, v0, Lq13/g;->D:Lq13/bg;

    check-cast v0, Lq13/f;

    return-object v0
.end method

.method public final serialize(Lq12/g;Ljava/lang/Object;)V
    .locals 1

    check-cast p2, Ljava/util/List;

    sget-object v0, Lcom/anthropic/claude/api/mcp/institutions/j;->C:Lq13/g;

    invoke-virtual {v0, p1, p2}, Lq13/t;->serialize(Lq12/g;Ljava/lang/Object;)V

    return-void
.end method

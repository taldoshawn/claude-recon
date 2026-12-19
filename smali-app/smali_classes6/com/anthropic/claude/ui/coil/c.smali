.class public abstract Lcom/anthropic/claude/ui/coil/c;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Ljava/nio/ByteBuffer;)Lk40/b0;
    .locals 2

    const/4 v0, 0x0

    :try_start_0
    invoke-static {p0}, Lc32/b;->D(Ljava/nio/ByteBuffer;)Landroid/graphics/ImageDecoder$Source;

    move-result-object p0

    new-instance v1, Lcom/anthropic/claude/ui/coil/b;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    invoke-static {p0, v1}, Lj7/k;->P(Landroid/graphics/ImageDecoder$Source;Lcom/anthropic/claude/ui/coil/b;)V
    :try_end_0
    .catch Lcom/anthropic/claude/ui/coil/HeaderRead; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1

    return-object v0

    :catch_0
    move-exception p0

    iget-object v0, p0, Lcom/anthropic/claude/ui/coil/HeaderRead;->CF:Lk40/b0;

    :catch_1
    return-object v0
.end method

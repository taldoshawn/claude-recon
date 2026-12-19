.class public final synthetic Lcom/anthropic/claude/ui/coil/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/graphics/ImageDecoder$OnHeaderDecodedListener;


# virtual methods
.method public final onHeaderDecoded(Landroid/graphics/ImageDecoder;Landroid/graphics/ImageDecoder$ImageInfo;Landroid/graphics/ImageDecoder$Source;)V
    .locals 5

    new-instance v3, Lcom/anthropic/claude/ui/coil/HeaderRead;

    new-instance v4, Lk40/b0;

    invoke-static {p2}, Lj7/k;->X(Landroid/graphics/ImageDecoder$ImageInfo;)Z

    move-result v0

    invoke-static {p2}, Lh24/bs;->X(Landroid/graphics/ImageDecoder$ImageInfo;)Landroid/util/Size;

    move-result-object v1

    invoke-virtual {v1}, Landroid/util/Size;->getWidth()I

    move-result v1

    invoke-static {p2}, Lh24/bs;->X(Landroid/graphics/ImageDecoder$ImageInfo;)Landroid/util/Size;

    move-result-object p2

    invoke-virtual {p2}, Landroid/util/Size;->getHeight()I

    move-result v2

    invoke-direct {v4, v1, v2, v0}, Lk40/b0;-><init>(IIZ)V

    invoke-direct {v3, v4}, Lcom/anthropic/claude/ui/coil/HeaderRead;-><init>(Lk40/b0;)V

    throw v3
.end method

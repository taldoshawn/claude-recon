.class public final Lcom/anthropic/claude/networking/http/TransportException;
.super Ljava/io/IOException;
.source "SourceFile"


# instance fields
.field public final CF:I

.field public final CG:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(IILjava/io/IOException;)V
    .locals 2

    .line 64
    and-int/lit8 v0, p2, 0x2

    const/4 v1, 0x0

    if-nez v0, :cond_0

    .line 65
    const-string v1, "TOO_LARGE"

    :cond_0
    and-int/lit8 v0, p2, 0x4

    if-eqz v0, :cond_1

    const/4 p3, 0x0

    :cond_1
    invoke-direct {p0, p1, v1, p3}, Lcom/anthropic/claude/networking/http/TransportException;-><init>(ILjava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public constructor <init>(ILjava/lang/String;Ljava/lang/Throwable;)V
    .locals 4

    invoke-static {p2}, Lh05/k;->CS(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {p1}, Lf88/g6;->M(I)Ljava/lang/String;

    move-result-object v1

    const-string v2, " ("

    const-string v3, ")"

    invoke-static {v1, v2, v0, v3}, Lj7/b;->V(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    invoke-static {p1}, Lf88/g6;->M(I)Ljava/lang/String;

    move-result-object v0

    :goto_0
    invoke-direct {p0, v0, p3}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    iput p1, p0, Lcom/anthropic/claude/networking/http/TransportException;->CF:I

    invoke-static {p2}, Lh05/k;->CS(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/networking/http/TransportException;->CG:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final B()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/networking/http/TransportException;->CG:Ljava/lang/String;

    return-object v0
.end method

.method public final C()I
    .locals 1

    iget v0, p0, Lcom/anthropic/claude/networking/http/TransportException;->CF:I

    return v0
.end method

.class public interface abstract Lcom/anthropic/voice/d;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract B(Ll09/cd;)Ljava/lang/AutoCloseable;
.end method

.method public abstract C()Ljava/lang/String;
.end method

.method public D()Lp93/p;
    .locals 2

    new-instance v0, Lk38/f;

    const/4 v1, 0x4

    invoke-direct {v0, p0, v1}, Lk38/f;-><init>(Ljava/lang/Object;B)V

    new-instance v1, Lp93/cg;

    invoke-direct {v1, v0}, Lp93/cg;-><init>(Lp69/j;)V

    return-object v1
.end method

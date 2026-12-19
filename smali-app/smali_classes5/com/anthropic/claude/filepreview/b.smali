.class public final synthetic Lcom/anthropic/claude/filepreview/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc29/n;


# instance fields
.field public final synthetic B:Lc29/n;


# direct methods
.method public synthetic constructor <init>(Lc29/n;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/filepreview/b;->B:Lc29/n;

    return-void
.end method


# virtual methods
.method public final B(Lc31/m;Lc42/s;Lc26/v;)Lc29/p;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/filepreview/b;->B:Lc29/n;

    invoke-interface {p0, p1, p2, p3}, Lc29/n;->B(Lc31/m;Lc42/s;Lc26/v;)Lc29/p;

    move-result-object p1

    if-eqz p1, :cond_0

    return-object p1

    :cond_0
    new-instance v0, Lcom/anthropic/claude/filepreview/StaysStill;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0
.end method

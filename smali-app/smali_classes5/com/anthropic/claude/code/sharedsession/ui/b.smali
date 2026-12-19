.class public final Lcom/anthropic/claude/code/sharedsession/ui/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc42/c;


# instance fields
.field public final CF:Lp90/b0;


# direct methods
.method public constructor <init>(Lc42/l;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lc42/d;

    new-instance v1, Lcom/anthropic/claude/code/sharedsession/ui/SharePicturesOnlyImageLoader$NotFetched;

    const-string v2, "a shared session\'s page fetches no image but the share\'s own"

    invoke-direct {v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    const/4 v2, 0x0

    invoke-direct {v0, v2, p1, v1}, Lc42/d;-><init>(Lc26/r;Lc42/l;Ljava/lang/Throwable;)V

    invoke-static {v0}, Lp90/b9;->B(Ljava/lang/Object;)Lp90/b0;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/sharedsession/ui/b;->CF:Lp90/b0;

    return-void
.end method


# virtual methods
.method public final F1()Lp90/bd;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/code/sharedsession/ui/b;->CF:Lp90/b0;

    return-object v0
.end method

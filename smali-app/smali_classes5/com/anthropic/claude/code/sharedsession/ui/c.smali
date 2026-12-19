.class public final Lcom/anthropic/claude/code/sharedsession/ui/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc26/v;


# instance fields
.field public final B:Lc26/v;


# direct methods
.method public constructor <init>(Lc26/b4;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/code/sharedsession/ui/c;->B:Lc26/v;

    new-instance v0, Lc26/g;

    invoke-direct {v0}, Lc26/g;-><init>()V

    return-void
.end method


# virtual methods
.method public final B()Lc42/h;
    .locals 1

    sget-object v0, Lc42/h;->S:Lc42/h;

    return-object v0
.end method

.method public final C(Lc42/l;Lp58/f;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Lf33/cj0;

    const/16 v1, 0x17

    invoke-direct {v0, p0, p2, v1}, Lf33/cj0;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, p1, v0}, Lcom/anthropic/claude/code/sharedsession/ui/c;->H(Lc42/l;Lf33/cj0;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final D()Lc26/t;
    .locals 2

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "a shared session\'s page builds no loader of its own"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final F()Lc37/g;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final G(Lc42/l;)Lc42/c;
    .locals 3

    .line 1
    iget-object v2, p0, Lcom/anthropic/claude/code/sharedsession/ui/c;->B:Lc26/v;

    .line 2
    .line 3
    if-eqz v2, :cond_2

    .line 4
    .line 5
    iget-object v0, p1, Lc42/l;->C:Ljava/lang/Object;

    .line 6
    .line 7
    instance-of v1, v0, Lc84/cc;

    .line 8
    .line 9
    if-eqz v1, :cond_0

    .line 10
    .line 11
    check-cast v0, Lc84/cc;

    .line 12
    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    const/4 v1, 0x0

    .line 16
    if-eqz v0, :cond_1

    .line 17
    .line 18
    invoke-static {v0}, Lf40/b0;->B(Lc84/cc;)Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    :cond_1
    if-nez v1, :cond_3

    .line 23
    .line 24
    :cond_2
    const/4 v2, 0x0

    .line 25
    :cond_3
    if-eqz v2, :cond_4

    .line 26
    .line 27
    invoke-static {p1}, Lc42/l;->B5(Lc42/l;)Lc42/g;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-static {v0}, Lk40/b5;->X(Lc42/g;)V

    .line 32
    .line 33
    .line 34
    invoke-static {v0}, Lk40/b5;->Q(Lc42/g;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {v0}, Lc42/g;->B()Lc42/l;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-interface {v2, v0}, Lc26/v;->G(Lc42/l;)Lc42/c;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    if-eqz v0, :cond_4

    .line 46
    .line 47
    return-object v0

    .line 48
    :cond_4
    new-instance v0, Lcom/anthropic/claude/code/sharedsession/ui/b;

    .line 49
    .line 50
    invoke-direct {v0, p1}, Lcom/anthropic/claude/code/sharedsession/ui/b;-><init>(Lc42/l;)V

    .line 51
    .line 52
    .line 53
    return-object v0
.end method

.method public final H(Lc42/l;Lf33/cj0;)Ljava/lang/Object;
    .locals 4

    iget-object v3, p2, Lf33/cj0;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p2, Lf33/cj0;->CH:Z

    if-eqz v0, :cond_0

    iget-object p1, p2, Lf33/cj0;->CJ:Ljava/lang/Object;

    check-cast p1, Lc42/l;

    goto :goto_1

    :cond_0
    iget-object v3, p0, Lcom/anthropic/claude/code/sharedsession/ui/c;->B:Lc26/v;

    if-eqz v3, :cond_3

    iget-object v0, p1, Lc42/l;->C:Ljava/lang/Object;

    instance-of v1, v0, Lc84/cc;

    if-eqz v1, :cond_1

    check-cast v0, Lc84/cc;

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    const/4 v1, 0x0

    if-eqz v0, :cond_2

    invoke-static {v0}, Lf40/b0;->B(Lc84/cc;)Ljava/lang/String;

    move-result-object v1

    :cond_2
    if-nez v1, :cond_4

    :cond_3
    const/4 v3, 0x0

    :cond_4
    if-eqz v3, :cond_6

    invoke-static {p1}, Lc42/l;->B5(Lc42/l;)Lc42/g;

    move-result-object v0

    invoke-static {v0}, Lk40/b5;->X(Lc42/g;)V

    invoke-static {v0}, Lk40/b5;->Q(Lc42/g;)V

    invoke-virtual {v0}, Lc42/g;->B()Lc42/l;

    move-result-object v0

    iput-object p1, p2, Lf33/cj0;->CJ:Ljava/lang/Object;

    const/4 v1, 0x1

    iput-boolean v1, p2, Lf33/cj0;->CH:Z

    invoke-interface {v3, v0, p2}, Lc26/v;->C(Lc42/l;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_5

    return-object v0

    :cond_5
    :goto_1
    check-cast v3, Lc42/p;

    if-eqz v3, :cond_6

    return-object v3

    :cond_6
    new-instance v0, Lc42/d;

    new-instance v1, Lcom/anthropic/claude/code/sharedsession/ui/SharePicturesOnlyImageLoader$NotFetched;

    const-string v2, "a shared session\'s page fetches no image but the share\'s own"

    invoke-direct {v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    const/4 v2, 0x0

    invoke-direct {v0, v2, p1, v1}, Lc42/d;-><init>(Lc26/r;Lc42/l;Ljava/lang/Throwable;)V

    return-object v0
.end method

.class public final Lcom/anthropic/claude/code/remote/state/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final B:Lf33/c0;

.field public final C:Lh34/jd;

.field public final D:Ld54/vc;

.field public final F:Lg12/j;

.field public final G:Lg33/n;

.field public final H:Ljava/util/LinkedHashSet;

.field public final J:Lq00/d;


# direct methods
.method public constructor <init>(Lf33/c0;Lh34/jd;Ld54/vc;Lg12/j;Lg33/n;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/state/b;->B:Lf33/c0;

    iput-object p2, p0, Lcom/anthropic/claude/code/remote/state/b;->C:Lh34/jd;

    iput-object p3, p0, Lcom/anthropic/claude/code/remote/state/b;->D:Ld54/vc;

    iput-object p4, p0, Lcom/anthropic/claude/code/remote/state/b;->F:Lg12/j;

    iput-object p5, p0, Lcom/anthropic/claude/code/remote/state/b;->G:Lg33/n;

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/state/b;->H:Ljava/util/LinkedHashSet;

    new-instance v0, Lq00/d;

    invoke-direct {v0}, Lq00/d;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/state/b;->J:Lq00/d;

    return-void
.end method


# virtual methods
.method public final B(Lf16/c4;Lf33/cg;Lf14/c0;)Ljava/io/Serializable;
    .locals 4

    iget-object v3, p3, Lf14/c0;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p3, Lf14/c0;->CH:Z

    if-eqz v0, :cond_0

    iget-object p2, p3, Lf14/c0;->CJ:Ljava/lang/Object;

    check-cast p2, Lf33/cg;

    goto :goto_0

    :cond_0
    iput-object p2, p3, Lf14/c0;->CJ:Ljava/lang/Object;

    const/4 v0, 0x1

    iput-boolean v0, p3, Lf14/c0;->CH:Z

    new-instance v0, Lf19/c3;

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/state/b;->B:Lf33/c0;

    const/16 v1, 0x1b

    invoke-direct {v0, p0, p3, v1}, Lf19/c3;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, p1, v0}, Lf33/c0;->C(Lf16/c6;Lf19/c3;)Ljava/lang/Object;

    move-result-object v3

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    check-cast v3, Lj18/dq;

    const/4 v2, 0x0

    if-eqz v3, :cond_4

    invoke-virtual {v3}, Lj18/dq;->C()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lg25/bd;->C(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2}, Lf33/cg;->B()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {v3}, Lj18/dq;->B()[B

    move-result-object v0

    invoke-virtual {p2}, Lf33/cg;->B()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lf16/c01;->B([BLjava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_3

    :cond_2
    const/4 v3, 0x0

    :cond_3
    if-eqz v3, :cond_4

    invoke-virtual {v3}, Lj18/dq;->B()[B

    move-result-object v2

    :cond_4
    return-object v2
.end method

.method public final C(Lf16/c4;Ljava/lang/String;Lf14/c0;)Ljava/lang/Object;
    .locals 4

    iget-object v2, p3, Lf14/c0;->CG:Ljava/lang/Object;

    invoke-static {v2}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p3, Lf14/c0;->CH:Z

    if-eqz v0, :cond_0

    iget-object p2, p3, Lf14/c0;->CJ:Ljava/lang/Object;

    check-cast p2, Ljava/lang/String;

    goto :goto_0

    :cond_0
    iput-object p2, p3, Lf14/c0;->CJ:Ljava/lang/Object;

    const/4 v0, 0x1

    iput-boolean v0, p3, Lf14/c0;->CH:Z

    new-instance v0, Lf19/c3;

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/state/b;->B:Lf33/c0;

    const/16 v1, 0x1b

    invoke-direct {v0, p0, p3, v1}, Lf19/c3;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, p1, v0}, Lf33/c0;->C(Lf16/c6;Lf19/c3;)Ljava/lang/Object;

    move-result-object v2

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v2, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    check-cast v2, Lj18/dq;

    if-nez v2, :cond_2

    sget-object v0, Lf33/cj;->CH:Lf33/cj;

    return-object v0

    :cond_2
    invoke-virtual {v2}, Lj18/dq;->C()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lg25/bd;->C(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_3

    invoke-virtual {v2}, Lj18/dq;->B()[B

    move-result-object v0

    invoke-static {v0, v3}, Lf16/c01;->B([BLjava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-static {p2, v3}, Lf16/c01;->D(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_4

    :cond_3
    sget-object v0, Lf33/ch;->CH:Lf33/ch;

    return-object v0

    :cond_4
    new-instance v1, Lf33/cg;

    invoke-direct {v1, v0, v3}, Lf33/cg;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-object v1
.end method

.method public final D()V
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/state/b;->G:Lg33/n;

    invoke-interface {p0}, Lg33/n;->D()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-interface {p0}, Lg33/n;->C()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p0}, Lg33/n;->D()Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "This account\'s sign-out has begun"

    invoke-static {v0}, Lm00/d;->J(Ljava/lang/String;)V

    return-void

    :cond_1
    new-instance v0, Lcom/anthropic/claude/code/remote/state/ChannelPictureSaves$SignOutOfAnotherSession;

    invoke-direct {v0}, Lcom/anthropic/claude/code/remote/state/ChannelPictureSaves$SignOutOfAnotherSession;-><init>()V

    throw v0
.end method

.method public final F(Lf16/c4;Ljava/lang/String;Le81/cz;)Ljava/lang/Object;
    .locals 8

    iget-object v3, p3, Le81/cz;->CM:Ljava/lang/Object;

    iget-byte v0, p3, Le81/cz;->CL:B

    sget-object v5, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x1

    const/4 v2, 0x2

    const/4 v6, 0x0

    const/4 v7, 0x3

    if-eqz v0, :cond_3

    if-eq v0, v1, :cond_2

    if-eq v0, v2, :cond_1

    iget-object v4, p3, Le81/cz;->CJ:Ljava/lang/Object;

    if-ne v0, v7, :cond_0

    check-cast v4, Lf33/cp;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    return-object v4

    :cond_0
    check-cast v4, Ljava/lang/Throwable;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_1
    iget-object p1, p3, Le81/cz;->CH:Ljava/lang/Object;

    check-cast p1, Lf16/c4;

    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v4

    goto :goto_2

    :cond_2
    iget-object v4, p3, Le81/cz;->CJ:Ljava/lang/Object;

    check-cast v4, Lq00/b;

    iget-object p2, p3, Le81/cz;->CG:Ljava/lang/Object;

    check-cast p2, Ljava/lang/String;

    iget-object p1, p3, Le81/cz;->CH:Ljava/lang/Object;

    check-cast p1, Lf16/c4;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    goto :goto_0

    :cond_3
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iput-object p1, p3, Le81/cz;->CH:Ljava/lang/Object;

    iput-object p2, p3, Le81/cz;->CG:Ljava/lang/Object;

    iget-object v4, p0, Lcom/anthropic/claude/code/remote/state/b;->J:Lq00/d;

    iput-object v4, p3, Le81/cz;->CJ:Ljava/lang/Object;

    iput-byte v1, p3, Le81/cz;->CL:B

    invoke-virtual {v4, v6, p3}, Lq00/d;->B(Ljava/lang/Object;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v5, :cond_6

    :goto_0
    :try_start_1
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/state/b;->H:Ljava/util/LinkedHashSet;

    invoke-virtual {p1}, Lf16/c4;->BM()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    move-result v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    invoke-interface {v4, v6}, Lq00/b;->S(Ljava/lang/Object;)V

    if-nez v0, :cond_4

    sget-object v0, Lf33/cl;->CH:Lf33/cl;

    return-object v0

    :cond_4
    :try_start_2
    iput-object p1, p3, Le81/cz;->CH:Ljava/lang/Object;

    iput-object v6, p3, Le81/cz;->CG:Ljava/lang/Object;

    iput-object v6, p3, Le81/cz;->CJ:Ljava/lang/Object;

    iput-byte v2, p3, Le81/cz;->CL:B

    new-instance v0, Lf16/gk;

    const/16 v1, 0x9

    invoke-direct {v0, p0, p3, v1}, Lf16/gk;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, p1, p2, v0}, Lcom/anthropic/claude/code/remote/state/b;->G(Lf16/c4;Ljava/lang/String;Lf16/gk;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v5, :cond_6

    :goto_1
    check-cast v3, Lf33/cn;

    if-nez v3, :cond_5

    sget-object v3, Lf33/cm;->CH:Lf33/cm;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :cond_5
    sget-object v4, Lp90/cr;->CG:Lp90/cr;

    new-instance v0, Lf29/g;

    invoke-direct {v0, p0, p1}, Lf29/g;-><init>(Lcom/anthropic/claude/code/remote/state/b;Lf16/c4;)V

    iput-object v6, p3, Le81/cz;->CH:Ljava/lang/Object;

    iput-object v6, p3, Le81/cz;->CG:Ljava/lang/Object;

    iput-object v3, p3, Le81/cz;->CJ:Ljava/lang/Object;

    iput-byte v7, p3, Le81/cz;->CL:B

    invoke-static {v4, v0, p3}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object p3

    if-eq p3, v5, :cond_6

    return-object v3

    :goto_2
    sget-object v3, Lp90/cr;->CG:Lp90/cr;

    new-instance v0, Lf29/g;

    invoke-direct {v0, p0, p1}, Lf29/g;-><init>(Lcom/anthropic/claude/code/remote/state/b;Lf16/c4;)V

    iput-object v6, p3, Le81/cz;->CH:Ljava/lang/Object;

    iput-object v6, p3, Le81/cz;->CG:Ljava/lang/Object;

    iput-object v4, p3, Le81/cz;->CJ:Ljava/lang/Object;

    const/4 v1, 0x4

    iput-byte v1, p3, Le81/cz;->CL:B

    invoke-static {v3, v0, p3}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v5, :cond_7

    :cond_6
    return-object v5

    :cond_7
    :goto_3
    throw v4

    :catchall_1
    move-exception v0

    invoke-interface {v4, v6}, Lq00/b;->S(Ljava/lang/Object;)V

    throw v0
.end method

.method public final G(Lf16/c4;Ljava/lang/String;Lf16/gk;)Ljava/lang/Object;
    .locals 9

    iget-object v4, p3, Lf16/gk;->CG:Ljava/lang/Object;

    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p3, Lf16/gk;->CH:B

    sget-object v6, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x1

    const/4 v8, 0x0

    if-eqz v0, :cond_1

    iget-object v2, p3, Lf16/gk;->CK:Ljava/lang/Object;

    check-cast v2, Lh34/jd;

    if-eq v0, v1, :cond_0

    return-object v4

    :cond_0
    iget-object p2, p3, Lf16/gk;->CJ:Ljava/lang/Object;

    check-cast p2, Ljava/lang/String;

    goto :goto_0

    :cond_1
    iget-object v2, p0, Lcom/anthropic/claude/code/remote/state/b;->C:Lh34/jd;

    if-eqz v2, :cond_2

    iput-object p2, p3, Lf16/gk;->CJ:Ljava/lang/Object;

    iput-object v2, p3, Lf16/gk;->CK:Ljava/lang/Object;

    iput-byte v1, p3, Lf16/gk;->CH:B

    new-instance v0, Lf19/c3;

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/state/b;->B:Lf33/c0;

    const/16 v3, 0x1b

    invoke-direct {v0, v1, p3, v3}, Lf19/c3;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v1, p1, v0}, Lf33/c0;->C(Lf16/c6;Lf19/c3;)Ljava/lang/Object;

    move-result-object v4

    if-eq v4, v6, :cond_4

    :goto_0
    check-cast v4, Lj18/dq;

    if-eqz v4, :cond_2

    invoke-virtual {v4}, Lj18/dq;->B()[B

    move-result-object v0

    invoke-virtual {v4}, Lj18/dq;->C()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lf16/c01;->B([BLjava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {v4}, Lj18/dq;->C()Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Lf16/c01;->C(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_3

    :cond_2
    return-object v8

    :cond_3
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/state/b;->F:Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v7

    new-instance v0, Ld76/d;

    move-object v1, p0

    const/4 v5, 0x4

    invoke-direct/range {v0 .. v5}, Ld76/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object v8, p3, Lf16/gk;->CJ:Ljava/lang/Object;

    iput-object v8, p3, Lf16/gk;->CK:Ljava/lang/Object;

    const/4 v1, 0x2

    iput-byte v1, p3, Lf16/gk;->CH:B

    invoke-static {v7, v0, p3}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v6, :cond_5

    :cond_4
    return-object v6

    :cond_5
    return-object v0
.end method

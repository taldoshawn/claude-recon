.class public abstract Lcom/anthropic/claude/ui/components/error/b;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static B(IILk42/t;)Lk42/t;
    .locals 7

    const/4 v4, 0x0

    if-eqz p2, :cond_0

    invoke-interface {p2}, Lk42/t;->getDuration()I

    move-result v4

    :cond_0
    sget-object v5, Lp52/b9;->CF:Lp52/b9;

    if-nez p2, :cond_1

    new-instance v0, Lk42/l;

    move v1, p0

    move v2, p1

    const/4 v3, 0x0

    const/4 v6, 0x4

    invoke-direct/range {v0 .. v6}, Lk42/l;-><init>(IILk42/p;ILjava/util/List;I)V

    return-object v0

    :cond_1
    new-instance v1, Lk42/d;

    move v2, p0

    move v3, p1

    move v6, v4

    move-object v4, p2

    invoke-direct/range {v1 .. v6}, Lk42/d;-><init>(IILk42/t;Ljava/util/List;I)V

    return-object v1
.end method

.method public static final C(Lk42/t;)Z
    .locals 1

    instance-of v0, p0, Lk42/r;

    if-eqz v0, :cond_0

    check-cast p0, Lk42/r;

    iget-boolean v0, p0, Lk42/r;->JZ:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public static final D(Lk42/t;)Z
    .locals 4

    instance-of v0, p0, Lk42/g;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    check-cast p0, Lk42/g;

    iget-object v3, p0, Lk42/g;->JX:Lg35/m;

    new-instance v0, Lg35/h;

    const v2, 0x7f14121a

    invoke-direct {v0, v2}, Lg35/h;-><init>(I)V

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v0, Lg35/h;

    const v2, 0x7f1411f3

    invoke-direct {v0, v2}, Lg35/h;-><init>(I)V

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    return v1

    :cond_0
    const/4 v0, 0x1

    return v0

    :cond_1
    instance-of v0, p0, Lk42/q;

    if-eqz v0, :cond_2

    check-cast p0, Lk42/q;

    iget-object v0, p0, Lk42/q;->K0:Lk42/t;

    invoke-static {v0}, Lcom/anthropic/claude/ui/components/error/b;->D(Lk42/t;)Z

    move-result v0

    return v0

    :cond_2
    return v1
.end method

.method public static final F(Lk42/t;)Ljava/lang/String;
    .locals 1

    instance-of v0, p0, Lk42/b;

    if-eqz v0, :cond_0

    const-string v0, "ActionableError"

    return-object v0

    :cond_0
    instance-of v0, p0, Lk42/c;

    if-eqz v0, :cond_1

    const-string v0, "ApiError"

    return-object v0

    :cond_1
    instance-of v0, p0, Lk42/d;

    if-eqz v0, :cond_2

    const-string v0, "Counted"

    return-object v0

    :cond_2
    instance-of v0, p0, Lk42/f;

    if-eqz v0, :cond_3

    const-string v0, "DevicePermissionDeniedError"

    return-object v0

    :cond_3
    instance-of v0, p0, Lk42/g;

    if-eqz v0, :cond_4

    const-string v0, "GenericMessage"

    return-object v0

    :cond_4
    instance-of v0, p0, Lk42/h;

    if-eqz v0, :cond_5

    const-string v0, "GenericMessageWithArgs"

    return-object v0

    :cond_5
    instance-of v0, p0, Lk42/j;

    if-eqz v0, :cond_6

    const-string v0, "NamingMessage"

    return-object v0

    :cond_6
    sget-object v0, Lk42/k;->CH:Lk42/k;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    const-string v0, "NetworkOfflineError"

    return-object v0

    :cond_7
    instance-of v0, p0, Lk42/l;

    if-eqz v0, :cond_8

    const-string v0, "PluralMessage"

    return-object v0

    :cond_8
    instance-of v0, p0, Lk42/m;

    if-eqz v0, :cond_9

    const-string v0, "RawMessage"

    return-object v0

    :cond_9
    sget-object v0, Lk42/n;->CH:Lk42/n;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    const-string v0, "RegionUnavailable"

    return-object v0

    :cond_a
    instance-of v0, p0, Lk42/q;

    if-eqz v0, :cond_b

    const-string v0, "Titled"

    return-object v0

    :cond_b
    instance-of v0, p0, Lk42/r;

    if-eqz v0, :cond_c

    const-string v0, "UnknownError"

    return-object v0

    :cond_c
    instance-of p0, p0, Lk42/s;

    if-eqz p0, :cond_d

    const-string v0, "ValidationError"

    return-object v0

    :cond_d
    invoke-static {}, Lo80/k;->X()V

    const/4 v0, 0x0

    return-object v0
.end method

.method public static G(Lk42/t;Lp92/p;)V
    .locals 6

    instance-of v0, p0, Lk42/c;

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, Lk42/c;

    iget-object v0, v0, Lk42/c;->JX:Lcom/anthropic/claude/api/errors/b;

    const/4 v1, 0x2

    invoke-static {v0, p1, p0, v1}, Lcom/anthropic/claude/ui/components/snackbar/b;->C(Lcom/anthropic/claude/api/errors/b;Lp92/p;Lk42/t;I)V

    return-void

    :cond_0
    invoke-interface {p1, p0}, Lp92/b2;->G(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v4, Lg31/c;->CG:Lg31/c;

    sget-object v3, Lg31/l;->B:Lc48/m;

    if-eqz v3, :cond_1

    invoke-virtual {v3, v4}, Lc48/m;->H(Lg31/k;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    invoke-static {p0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-virtual {v0}, Lp70/h;->D()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Lcom/anthropic/claude/ui/components/error/ErrorMessageException;

    invoke-direct {v1}, Ljava/lang/RuntimeException;-><init>()V

    invoke-static {v1}, Lf07/bb;->BN(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v1

    const-string v2, ": "

    const-string v5, "ErrorMessage: "

    invoke-static {v5, v0, v2, v1}, Lj7/b;->V(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "ErrorMessage"

    invoke-virtual {v3, v4, v1, v0}, Lc48/m;->J(Lg31/k;Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    return-void
.end method

.method public static final H(Ld27/d;)Lk42/t;
    .locals 4

    instance-of v0, p0, Ld27/b;

    if-eqz v0, :cond_0

    new-instance v0, Lk42/c;

    check-cast p0, Ld27/b;

    iget-object v1, p0, Ld27/b;->CG:Lcom/anthropic/claude/api/errors/b;

    const/4 v2, 0x0

    const/16 v3, 0xe

    invoke-direct {v0, v1, v2, v3}, Lk42/c;-><init>(Lcom/anthropic/claude/api/errors/b;Ljava/lang/String;I)V

    return-object v0

    :cond_0
    check-cast p0, Ld27/c;

    iget-object v0, p0, Ld27/c;->B:Ljava/lang/Throwable;

    invoke-static {v0}, Lcom/anthropic/claude/ui/components/error/b;->J(Ljava/lang/Throwable;)Lk42/t;

    move-result-object v0

    return-object v0
.end method

.method public static final J(Ljava/lang/Throwable;)Lk42/t;
    .locals 8

    sget-object v0, Lg59/q;->B:Lp51/p;

    instance-of v0, p0, Lcom/anthropic/claude/core/telemetry/ClaudeRegionUnavailableException;

    if-eqz v0, :cond_0

    sget-object v0, Lk42/n;->CH:Lk42/n;

    return-object v0

    :cond_0
    instance-of v0, p0, Lcom/anthropic/claude/api/result/EarlierMoveUnansweredException;

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    if-eqz v0, :cond_1

    new-instance v0, Lk42/g;

    new-instance v1, Lg35/h;

    const v5, 0x7f1411fa

    invoke-direct {v1, v5}, Lg35/h;-><init>(I)V

    const/4 v5, 0x0

    const/16 v6, 0x1e

    invoke-direct/range {v0 .. v6}, Lk42/g;-><init>(Lg35/m;Lk42/p;Lp69/b;Lk42/b0;II)V

    return-object v0

    :cond_1
    instance-of v0, p0, Lcom/anthropic/claude/api/result/ChangeDroppedAtSignInException;

    const/4 v5, 0x1

    const/16 v6, 0xe

    if-eqz v0, :cond_2

    new-instance v0, Lk42/g;

    new-instance v1, Lg35/h;

    const v7, 0x7f1411f3

    invoke-direct {v1, v7}, Lg35/h;-><init>(I)V

    invoke-direct/range {v0 .. v6}, Lk42/g;-><init>(Lg35/m;Lk42/p;Lp69/b;Lk42/b0;II)V

    return-object v0

    :cond_2
    invoke-static {p0}, Lk92/b8;->B7(Ljava/lang/Throwable;)Z

    move-result v0

    if-eqz v0, :cond_3

    new-instance v0, Lk42/g;

    new-instance v1, Lg35/h;

    const v7, 0x7f14121a

    invoke-direct {v1, v7}, Lg35/h;-><init>(I)V

    invoke-direct/range {v0 .. v6}, Lk42/g;-><init>(Lg35/m;Lk42/p;Lp69/b;Lk42/b0;II)V

    return-object v0

    :cond_3
    invoke-static {p0}, Lg59/q;->W(Ljava/lang/Throwable;)Lcom/anthropic/claude/networking/http/TransportException;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Lcom/anthropic/claude/networking/http/TransportException;->B()Ljava/lang/String;

    move-result-object v1

    :cond_4
    const-string v0, "PROXY_LOGON_NOT_GIVEN"

    invoke-static {v1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    new-instance v0, Lk42/g;

    new-instance v1, Lg35/h;

    const v7, 0x7f141220

    invoke-direct {v1, v7}, Lg35/h;-><init>(I)V

    invoke-direct/range {v0 .. v6}, Lk42/g;-><init>(Lg35/m;Lk42/p;Lp69/b;Lk42/b0;II)V

    return-object v0

    :cond_5
    invoke-static {p0}, Lg59/q;->H(Ljava/lang/Throwable;)Z

    move-result v0

    if-eqz v0, :cond_6

    sget-object v0, Lk42/k;->CH:Lk42/k;

    return-object v0

    :cond_6
    new-instance v4, Lk42/r;

    invoke-static {p0}, Lg59/q;->G(Ljava/lang/Throwable;)Z

    move-result v0

    invoke-direct {v4, v5, v2, v0}, Lk42/r;-><init>(IZZ)V

    sget-object v0, Lk42/b3;->B:Lh9/b7;

    instance-of v0, p0, Lcom/anthropic/claude/networking/http/TransportException;

    move-object v1, p0

    if-nez v0, :cond_8

    new-instance v0, Lk36/c;

    const/16 v1, 0x9

    invoke-direct {v0, v1}, Lk36/c;-><init>(B)V

    invoke-static {p0, v0}, Lp78/t;->BZ(Ljava/lang/Object;Lp69/g;)Lp78/r;

    move-result-object v0

    const/16 v1, 0x14

    invoke-static {v0, v1}, Lp78/t;->C8(Lp78/r;I)Lp78/r;

    move-result-object v0

    invoke-static {v0}, Lp78/t;->C2(Lp78/r;)Ljava/lang/Object;

    move-result-object v1

    instance-of v0, v1, Ljava/io/IOException;

    if-eqz v0, :cond_7

    check-cast v1, Ljava/io/IOException;

    goto :goto_0

    :cond_7
    const/4 v1, 0x0

    :cond_8
    :goto_0
    if-eqz v1, :cond_9

    invoke-static {v1}, Lg59/q;->C(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_e

    :cond_9
    invoke-static {p0}, Lg59/q;->C(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v3

    const-string v0, "UPLOAD_REWIND_UNSUPPORTED"

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_a

    const/4 v3, 0x0

    :cond_a
    if-nez v3, :cond_e

    sget-object v0, Lk42/b3;->C:Ljava/util/List;

    if-eqz v0, :cond_b

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_d

    :cond_b
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_c
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_d

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-static {v1}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-virtual {v1}, Lp70/h;->C()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_c

    invoke-static {v1, v0, v2}, Lp79/b5;->C5(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-ne v0, v5, :cond_c

    invoke-static {p0}, Lz7/d;->T(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v3

    goto :goto_1

    :cond_d
    const-string v3, "other_exception"

    :cond_e
    :goto_1
    iput-object v3, v4, Lk42/r;->K0:Ljava/lang/String;

    invoke-static {p0}, Lg59/q;->W(Ljava/lang/Throwable;)Lcom/anthropic/claude/networking/http/TransportException;

    move-result-object v0

    if-eqz v0, :cond_f

    invoke-virtual {v0}, Lcom/anthropic/claude/networking/http/TransportException;->B()Ljava/lang/String;

    move-result-object v0

    const-string v1, "ERR_CERT_DATE_INVALID"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    goto :goto_2

    :cond_f
    sget-object v0, Lg59/r;->B:Ljava/util/Set;

    invoke-static {p0}, Lg59/q;->B(Ljava/lang/Throwable;)Lp78/r;

    move-result-object v0

    invoke-interface {v0}, Lp78/r;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_10
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_12

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Throwable;

    instance-of v0, v0, Ljavax/net/ssl/SSLException;

    if-eqz v0, :cond_10

    invoke-static {p0}, Lg59/q;->B(Ljava/lang/Throwable;)Lp78/r;

    move-result-object p0

    invoke-interface {p0}, Lp78/r;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_11
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_12

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Throwable;

    instance-of v2, v1, Ljava/security/cert/CertificateExpiredException;

    const/4 v0, 0x1

    if-nez v2, :cond_13

    instance-of v1, v1, Ljava/security/cert/CertificateNotYetValidException;

    if-eqz v1, :cond_11

    goto :goto_2

    :cond_12
    const/4 v0, 0x0

    :cond_13
    :goto_2
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    iput-object v0, v4, Lk42/r;->K1:Ljava/lang/Boolean;

    return-object v4
.end method

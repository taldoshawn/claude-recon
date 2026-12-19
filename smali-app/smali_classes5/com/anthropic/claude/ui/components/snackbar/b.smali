.class public abstract Lcom/anthropic/claude/ui/components/snackbar/b;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Ld27/g;Lp92/p;)V
    .locals 3

    instance-of v0, p0, Ld27/f;

    if-eqz v0, :cond_0

    return-void

    :cond_0
    move-object v0, p0

    check-cast v0, Ld27/d;

    instance-of v0, v0, Ld27/b;

    if-eqz v0, :cond_1

    check-cast p0, Ld27/b;

    iget-object v0, p0, Ld27/b;->CG:Lcom/anthropic/claude/api/errors/b;

    const/4 v1, 0x0

    const/4 v2, 0x6

    invoke-static {v0, p1, v1, v2}, Lcom/anthropic/claude/ui/components/snackbar/b;->C(Lcom/anthropic/claude/api/errors/b;Lp92/p;Lk42/t;I)V

    return-void

    :cond_1
    check-cast p0, Ld27/c;

    iget-object v0, p0, Ld27/c;->B:Ljava/lang/Throwable;

    invoke-static {v0, p1}, Lcom/anthropic/claude/ui/components/snackbar/b;->D(Ljava/lang/Throwable;Lp92/p;)V

    return-void
.end method

.method public static C(Lcom/anthropic/claude/api/errors/b;Lp92/p;Lk42/t;I)V
    .locals 6

    and-int/lit8 v0, p3, 0x4

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    new-instance p2, Lk42/c;

    const/16 v0, 0xe

    invoke-direct {p2, p0, v2, v0}, Lk42/c;-><init>(Lcom/anthropic/claude/api/errors/b;Ljava/lang/String;I)V

    :cond_0
    invoke-interface {p1, p2}, Lp92/b2;->G(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v4, Lg31/c;->CG:Lg31/c;

    sget-object v3, Lg31/l;->B:Lc48/m;

    if-eqz v3, :cond_1

    invoke-virtual {v3, v4}, Lc48/m;->H(Lg31/k;)Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v5, Lcom/anthropic/claude/ui/components/snackbar/LoggedFailure;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "API Error: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v5, v0, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v5}, Lf07/bb;->BN(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "ApiResultExtensionsWithSnackbar"

    invoke-virtual {v3, v4, v1, v0}, Lc48/m;->J(Lg31/k;Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    return-void
.end method

.method public static D(Ljava/lang/Throwable;Lp92/p;)V
    .locals 6

    invoke-static {p0}, Lcom/anthropic/claude/ui/components/error/b;->J(Ljava/lang/Throwable;)Lk42/t;

    move-result-object v0

    invoke-interface {p1, v0}, Lp92/b2;->G(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v5, Lg31/c;->CG:Lg31/c;

    sget-object v4, Lg31/l;->B:Lc48/m;

    if-eqz v4, :cond_1

    invoke-virtual {v4, v5}, Lc48/m;->H(Lg31/k;)Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, Lcom/anthropic/claude/ui/components/snackbar/LoggedFailure;

    invoke-static {p0}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "API Exception: "

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v0}, Lf07/bb;->BN(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lg59/k;->D(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v0, "://"

    const/4 v1, 0x0

    invoke-static {v3, v0, v1}, Lp79/x;->CF(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Lg59/k;->B:Lp79/v;

    const-string v1, "://<redacted>"

    invoke-virtual {v0, v3, v1}, Lp79/v;->K(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    :cond_0
    const-string v0, "ApiResultExtensionsWithSnackbar"

    invoke-virtual {v4, v5, v0, v3}, Lc48/m;->J(Lg31/k;Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    return-void
.end method

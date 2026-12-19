.class public final Lcom/anthropic/claude/networking/refusedcas/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final B:Lp69/j;

.field public final C:Li26/c;

.field public final D:Lp51/h;

.field public final F:Z

.field public final G:Z


# direct methods
.method public constructor <init>(Lp69/j;Li26/c;Lp51/h;I)V
    .locals 3

    and-int/lit8 v0, p4, 0x4

    if-eqz v0, :cond_0

    sget-object p3, Li26/f;->B:Lp51/p;

    :cond_0
    and-int/lit8 v0, p4, 0x8

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    const/4 v2, 0x0

    :cond_1
    and-int/lit8 v0, p4, 0x10

    const/4 v1, 0x1

    if-eqz v0, :cond_2

    const/4 v1, 0x0

    :cond_2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/networking/refusedcas/b;->B:Lp69/j;

    iput-object p2, p0, Lcom/anthropic/claude/networking/refusedcas/b;->C:Li26/c;

    iput-object p3, p0, Lcom/anthropic/claude/networking/refusedcas/b;->D:Lp51/h;

    iput-boolean v2, p0, Lcom/anthropic/claude/networking/refusedcas/b;->F:Z

    iput-boolean v1, p0, Lcom/anthropic/claude/networking/refusedcas/b;->G:Z

    return-void
.end method


# virtual methods
.method public final B(Ljava/lang/String;Lp69/b;)V
    .locals 4

    iget-object v3, p0, Lcom/anthropic/claude/networking/refusedcas/b;->C:Li26/c;

    :try_start_0
    invoke-virtual {p0, p2, p1}, Lcom/anthropic/claude/networking/refusedcas/b;->C(Lp69/b;Ljava/lang/String;)Li26/b;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v0, 0x1

    goto :goto_1

    :catchall_0
    move-exception v0

    invoke-static {v0}, Li26/f;->C(Ljava/lang/Throwable;)V

    :try_start_1
    invoke-interface {v3, v0}, Li26/c;->J(Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception v0

    invoke-static {v0}, Li26/f;->C(Ljava/lang/Throwable;)V

    :goto_0
    const/4 v0, 0x0

    const/4 v2, 0x0

    :goto_1
    if-nez v0, :cond_0

    iget-boolean p0, p0, Lcom/anthropic/claude/networking/refusedcas/b;->F:Z

    if-eqz p0, :cond_0

    new-instance v0, Ljavax/net/ssl/SSLPeerUnverifiedException;

    const-string v1, "Gave up the connection: the server\'s certificate chain could not be checked"

    invoke-direct {v0, v1}, Ljavax/net/ssl/SSLPeerUnverifiedException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_0
    if-nez v2, :cond_1

    return-void

    :cond_1
    :try_start_2
    iget-object v0, v2, Li26/b;->B:Ljava/lang/String;

    iget-object v1, v2, Li26/b;->C:Ljava/lang/String;

    invoke-interface {v3, v0, v1, p1}, Li26/c;->B6(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_2

    :catchall_2
    move-exception v0

    invoke-static {v0}, Li26/f;->C(Ljava/lang/Throwable;)V

    :goto_2
    new-instance v0, Lcom/anthropic/claude/networking/refusedcas/RefusedCaException;

    iget-object v1, v2, Li26/b;->B:Ljava/lang/String;

    invoke-direct {v0, v1}, Lcom/anthropic/claude/networking/refusedcas/RefusedCaException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final C(Lp69/b;Ljava/lang/String;)Li26/b;
    .locals 6

    iget-object v0, p0, Lcom/anthropic/claude/networking/refusedcas/b;->D:Lp51/h;

    invoke-interface {v0}, Lp51/h;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Li26/d;

    invoke-interface {p1}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, [Ljava/lang/Object;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    array-length v5, v4

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v5, :cond_1

    aget-object v0, v4, v2

    instance-of v1, v0, Ljava/security/cert/X509Certificate;

    if-eqz v1, :cond_0

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v5

    const/4 v4, 0x0

    :cond_2
    const/4 v2, 0x0

    if-ge v4, v5, :cond_4

    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v4, v4, 0x1

    check-cast v0, Ljava/security/cert/X509Certificate;

    :try_start_0
    invoke-static {v0}, Li26/f;->B(Ljava/security/cert/X509Certificate;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    iget-object v1, v3, Li26/d;->B:Ljava/util/Map;

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    :cond_3
    const/4 v2, 0x0

    :goto_1
    if-eqz v2, :cond_2

    :cond_4
    if-eqz v2, :cond_5

    new-instance v0, Li26/b;

    const-string v1, "sent_key"

    invoke-direct {v0, v2, v1}, Li26/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-object v0

    :cond_5
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v5

    const/4 v4, 0x0

    :cond_6
    const/4 v2, 0x0

    if-ge v4, v5, :cond_7

    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v4, v4, 0x1

    check-cast v0, Ljava/security/cert/X509Certificate;

    :try_start_1
    iget-object v1, v3, Li26/d;->C:Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/security/cert/X509Certificate;->getIssuerX500Principal()Ljavax/security/auth/x500/X500Principal;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_2

    :catch_1
    const/4 v2, 0x0

    :goto_2
    if-eqz v2, :cond_6

    :cond_7
    if-eqz v2, :cond_8

    new-instance v0, Li26/b;

    const-string v1, "issuer_name"

    invoke-direct {v0, v2, v1}, Li26/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-object v0

    :cond_8
    iget-object v4, p0, Lcom/anthropic/claude/networking/refusedcas/b;->C:Li26/c;

    :try_start_2
    iget-object v0, p0, Lcom/anthropic/claude/networking/refusedcas/b;->B:Lp69/j;

    invoke-interface {v0, p1, p2}, Lp69/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/util/List;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_4

    :catchall_0
    move-exception v2

    invoke-static {v2}, Li26/f;->C(Ljava/lang/Throwable;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/networking/refusedcas/b;->F:Z

    if-eqz v0, :cond_a

    iget-boolean p0, p0, Lcom/anthropic/claude/networking/refusedcas/b;->G:Z

    if-nez p0, :cond_9

    instance-of v0, v2, Ljava/security/cert/CertificateException;

    if-nez v0, :cond_a

    :cond_9
    throw v2

    :cond_a
    :try_start_3
    invoke-interface {v4, v2}, Li26/c;->B5(Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_3

    :catchall_1
    move-exception v0

    invoke-static {v0}, Li26/f;->C(Ljava/lang/Throwable;)V

    :goto_3
    sget-object p2, Lp52/b9;->CF:Lp52/b9;

    :goto_4
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_b
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_d

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/security/cert/X509Certificate;

    :try_start_4
    invoke-static {v0}, Li26/f;->B(Ljava/security/cert/X509Certificate;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_c

    iget-object v1, v3, Li26/d;->B:Ljava/util/Map;

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    goto :goto_5

    :catch_2
    :cond_c
    const/4 v2, 0x0

    :goto_5
    if-eqz v2, :cond_b

    :cond_d
    if-eqz v2, :cond_e

    new-instance v0, Li26/b;

    const-string v1, "built_key"

    invoke-direct {v0, v2, v1}, Li26/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_7

    :cond_e
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_f
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_10

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/security/cert/X509Certificate;

    :try_start_5
    iget-object v1, v3, Li26/d;->C:Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/security/cert/X509Certificate;->getIssuerX500Principal()Ljavax/security/auth/x500/X500Principal;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_3

    goto :goto_6

    :catch_3
    const/4 v2, 0x0

    :goto_6
    if-eqz v2, :cond_f

    :cond_10
    const/4 v0, 0x0

    if-eqz v2, :cond_11

    new-instance v0, Li26/b;

    const-string v1, "built_issuer"

    invoke-direct {v0, v2, v1}, Li26/b;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    :cond_11
    :goto_7
    return-object v0
.end method

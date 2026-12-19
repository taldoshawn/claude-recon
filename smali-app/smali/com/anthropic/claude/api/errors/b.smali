.class public abstract Lcom/anthropic/claude/api/errors/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public B:Z

.field public C:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method


# virtual methods
.method public final B()Ljava/lang/String;
    .locals 2

    invoke-virtual {p0}, Lcom/anthropic/claude/api/errors/b;->M()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {v0}, Lp79/x;->FG(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {p0}, Lcom/anthropic/claude/api/errors/b;->N()Ljava/lang/String;

    move-result-object p0

    const-string v0, "copy"

    invoke-static {p0, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_0

    const-string v0, "unknown"

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public B0()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public B1()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public B2()Ljava/lang/Boolean;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public abstract B3()Ljava/lang/String;
.end method

.method public B4()Lc98/h;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public B5()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public B6()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public B7()Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, Lcom/anthropic/claude/api/errors/b;->M()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0}, Lcom/anthropic/claude/api/errors/b;->F()Ljava/lang/String;

    move-result-object p0

    invoke-static {v0, p0}, Lo88/f;->S(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public B8()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final B9(Lc98/d;)Z
    .locals 1

    instance-of v0, p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;

    if-eqz v0, :cond_0

    check-cast p0, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;

    invoke-virtual {p0}, Lcom/anthropic/claude/api/errors/ClaudeApiError$InvalidRequestError;->BH()Lc98/d;

    move-result-object v0

    if-ne v0, p1, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final BB()Z
    .locals 2

    invoke-virtual {p0}, Lcom/anthropic/claude/api/errors/b;->C()Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/16 v1, 0x191

    if-eq v0, v1, :cond_1

    :cond_0
    invoke-virtual {p0}, Lcom/anthropic/claude/api/errors/b;->B1()Ljava/lang/String;

    move-result-object p0

    const-string v0, "authentication_error"

    invoke-static {p0, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    const/4 v0, 0x0

    return v0

    :cond_1
    const/4 v0, 0x1

    return v0
.end method

.method public final BC()Z
    .locals 1

    invoke-virtual {p0}, Lcom/anthropic/claude/api/errors/b;->D()Ljava/lang/String;

    move-result-object p0

    const-string v0, "feature_not_available"

    invoke-static {p0, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    return v0
.end method

.method public BD(Ljava/lang/StringBuilder;)V
    .locals 0

    return-void
.end method

.method public abstract C()Ljava/lang/Integer;
.end method

.method public D()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public F()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public G()Ljava/lang/Boolean;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public H()Ljava/lang/Boolean;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public J()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public K()Lc98/f;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public L()Ljava/lang/Long;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public abstract M()Ljava/lang/String;
.end method

.method public N()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public P()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public Q()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public R()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public S()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public T()Ljava/lang/Long;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public V()Ljava/util/List;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public W()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public X()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public Z()Lc98/b1;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-virtual {v0}, Lp70/h;->D()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v0, 0x28

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v3}, Lcom/anthropic/claude/api/errors/b;->BD(Ljava/lang/StringBuilder;)V

    const-string v0, "httpCode"

    invoke-virtual {p0}, Lcom/anthropic/claude/api/errors/b;->C()Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v3, v0, v1}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/api/errors/b;->B1()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lc98/n;->N(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "originalTypeString"

    invoke-static {v3, v1, v0}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/api/errors/b;->D()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lc98/n;->N(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "originalCode"

    invoke-static {v3, v1, v0}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/api/errors/b;->R()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lc98/n;->N(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "originalReason"

    invoke-static {v3, v1, v0}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/api/errors/b;->P()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lc98/n;->N(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "originalOauthError"

    invoke-static {v3, v1, v0}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/api/errors/b;->W()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lc98/n;->N(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "originalResource"

    invoke-static {v3, v1, v0}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/api/errors/b;->B0()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lc98/n;->N(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "originalSubReason"

    invoke-static {v3, v1, v0}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/api/errors/b;->X()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lc98/n;->N(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "originalResourceType"

    invoke-static {v3, v1, v0}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/api/errors/b;->S()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lc98/n;->N(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "originalRecoveryAction"

    invoke-static {v3, v1, v0}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/api/errors/b;->F()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lc98/n;->N(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "originalErrorVisibility"

    invoke-static {v3, v1, v0}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/api/errors/b;->N()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lc98/n;->N(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "originalMessageSource"

    invoke-static {v3, v1, v0}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "originalIsRetryable"

    invoke-virtual {p0}, Lcom/anthropic/claude/api/errors/b;->H()Ljava/lang/Boolean;

    move-result-object v1

    invoke-static {v3, v0, v1}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/api/errors/b;->J()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    if-nez v0, :cond_0

    const/4 v1, 0x0

    :cond_0
    const-string v0, "originalIsSignupAttempt"

    invoke-static {v3, v0, v1}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "originalMaxBytes"

    invoke-virtual {p0}, Lcom/anthropic/claude/api/errors/b;->L()Ljava/lang/Long;

    move-result-object v1

    invoke-static {v3, v0, v1}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "originalSessionEnd"

    invoke-virtual {p0}, Lcom/anthropic/claude/api/errors/b;->Z()Lc98/b1;

    move-result-object v1

    invoke-static {v3, v0, v1}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "originalUnitSpent"

    invoke-virtual {p0}, Lcom/anthropic/claude/api/errors/b;->B2()Ljava/lang/Boolean;

    move-result-object v1

    invoke-static {v3, v0, v1}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/api/errors/b;->Q()Ljava/lang/String;

    move-result-object v0

    const-string v4, "(withheld)"

    move-object v1, v4

    if-nez v0, :cond_1

    const/4 v1, 0x0

    :cond_1
    const-string v0, "originalPublishedArtifactId"

    invoke-static {v3, v0, v1}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/api/errors/b;->K()Lc98/f;

    move-result-object v0

    move-object v1, v4

    if-nez v0, :cond_2

    const/4 v1, 0x0

    :cond_2
    const-string v0, "originalKeptSettings"

    invoke-static {v3, v0, v1}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/api/errors/b;->B4()Lc98/h;

    move-result-object v0

    if-nez v0, :cond_3

    const/4 v4, 0x0

    :cond_3
    const-string v0, "servedLink"

    invoke-static {v3, v0, v4}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/api/errors/b;->B8()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lc98/n;->P(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "verificationPortalUrl"

    invoke-static {v3, v1, v0}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "originalHumanMessageStored"

    invoke-virtual {p0}, Lcom/anthropic/claude/api/errors/b;->G()Ljava/lang/Boolean;

    move-result-object v1

    invoke-static {v3, v0, v1}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/api/errors/b;->V()Ljava/util/List;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_5

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_4

    const-string v1, "(1 item)"

    goto :goto_0

    :cond_4
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const-string v1, "("

    const-string v2, " items)"

    invoke-static {v0, v1, v2}, Le8/l;->P(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :cond_5
    :goto_0
    const-string v0, "originalRepositories"

    invoke-static {v3, v0, v1}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/api/errors/b;->M()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lc98/n;->P(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "originalMessage"

    invoke-static {v3, v1, v0}, Lc98/n;->B(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, ", "

    invoke-static {v3, v0}, Lp79/x;->CL(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->length()I

    move-result v0

    add-int/lit8 v0, v0, -0x2

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->setLength(I)V

    :cond_6
    const/16 v0, 0x29

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

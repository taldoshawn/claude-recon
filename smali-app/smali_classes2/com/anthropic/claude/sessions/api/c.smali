.class public final Lcom/anthropic/claude/sessions/api/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lj10/fh;


# instance fields
.field public final B:Li22/k;

.field public final C:Ljava/lang/String;


# direct methods
.method public constructor <init>(Li22/k;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/sessions/api/c;->B:Li22/k;

    iput-object p2, p0, Lcom/anthropic/claude/sessions/api/c;->C:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final B(Lj18/ck0;Lf14/b9;)Ljava/lang/Object;
    .locals 9

    iget-object v3, p2, Lf14/b9;->CJ:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p2, Lf14/b9;->CK:Z

    if-eqz v0, :cond_0

    iget v6, p2, Lf14/b9;->CH:I

    iget v7, p2, Lf14/b9;->CG:I

    iget-object v4, p2, Lf14/b9;->CP:Ljava/lang/Object;

    check-cast v4, Lp70/b7;

    iget-object v5, p2, Lf14/b9;->CN:Ljava/lang/Object;

    check-cast v5, Ljava/util/List;

    iget-object p1, p2, Lf14/b9;->CL:Ljava/lang/Object;

    check-cast p1, Lj18/ck0;

    goto :goto_1

    :cond_0
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    new-instance v4, Lp70/b7;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    const/4 v6, 0x0

    const/16 v7, 0x32

    :goto_0
    if-ge v6, v7, :cond_5

    new-instance v3, Li22/m;

    sget-object v0, Li22/bh;->CF:Li22/bh;

    const-string v1, "v1/code/runners/self-hosted/pools"

    invoke-direct {v3, v0, v1}, Li22/m;-><init>(Li22/bh;Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "POOL_VIEW_SNAPSHOT"

    const-string v1, "view"

    invoke-virtual {v3, v1, v0}, Li22/m;->S(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, v4, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    const-string v1, "cursor"

    invoke-virtual {v3, v1, v0}, Li22/m;->S(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v3}, Li22/m;->C()Li22/n;

    move-result-object v3

    invoke-static {}, Li93/b3;->BH()Lg51/n;

    move-result-object v8

    iput-object p1, p2, Lf14/b9;->CL:Ljava/lang/Object;

    iput-object v5, p2, Lf14/b9;->CN:Ljava/lang/Object;

    iput-object v4, p2, Lf14/b9;->CP:Ljava/lang/Object;

    iput v7, p2, Lf14/b9;->CG:I

    iput v6, p2, Lf14/b9;->CH:I

    const/4 v0, 0x1

    iput-boolean v0, p2, Lf14/b9;->CK:Z

    iget-object v0, p0, Lcom/anthropic/claude/sessions/api/c;->B:Li22/k;

    invoke-virtual {v0, v3, v8, p2}, Li22/k;->C(Li22/n;Lq09/c;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_1

    return-object v0

    :cond_1
    :goto_1
    check-cast v3, Ld27/g;

    invoke-static {v3}, Ld26/g;->P(Ld27/g;)I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_4

    if-eqz v0, :cond_3

    check-cast v3, Ld27/f;

    iget-object v0, v3, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v0, Lj10/hs;

    invoke-virtual {v0}, Lj10/hs;->B39()Ljava/util/List;

    move-result-object v0

    invoke-static {v5, v0}, Lp52/b7;->BB(Ljava/util/Collection;Ljava/lang/Iterable;)V

    iget-object v0, v3, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v0, Lj10/hs;

    invoke-virtual {v0}, Lj10/hs;->B38()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lj10/j7;->B(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_2

    new-instance v0, Ld27/f;

    iget v1, v3, Ld27/f;->CF:I

    new-instance v2, Lj18/zh;

    invoke-direct {v2, v5}, Lj18/zh;-><init>(Ljava/util/List;)V

    invoke-direct {v0, v1, v2}, Ld27/f;-><init>(ILjava/lang/Object;)V

    return-object v0

    :cond_2
    iput-object v0, v4, Lp70/b7;->CF:Ljava/lang/Object;

    sub-int/2addr v6, v1

    goto :goto_0

    :cond_3
    return-object v3

    :cond_4
    invoke-static {}, Lo80/k;->X()V

    const/4 v0, 0x0

    return-object v0

    :cond_5
    new-instance v0, Ld27/c;

    new-instance v1, Lcom/anthropic/claude/sessions/api/EnvironmentsApiImpl$SelfHostedPoolsNeverEnded;

    invoke-direct {v1}, Lcom/anthropic/claude/sessions/api/EnvironmentsApiImpl$SelfHostedPoolsNeverEnded;-><init>()V

    invoke-direct {v0, v1}, Ld27/c;-><init>(Ljava/lang/Throwable;)V

    return-object v0
.end method

.method public final B5(Lf16/js;)Ljava/lang/Object;
    .locals 3

    new-instance v2, Li22/m;

    sget-object v0, Li22/bh;->CG:Li22/bh;

    const-string v1, "v1/environment_providers/private/organizations/{organizationId}/cloud/ensure_default"

    invoke-direct {v2, v0, v1}, Li22/m;-><init>(Li22/bh;Ljava/lang/String;)V

    const/4 v0, 0x1

    iput-boolean v0, v2, Li22/m;->P:Z

    const-string v0, "organizationId"

    iget-object v1, p0, Lcom/anthropic/claude/sessions/api/c;->C:Ljava/lang/String;

    invoke-virtual {v2, v0, v1}, Li22/m;->N(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v2}, Li22/m;->C()Li22/n;

    move-result-object v0

    invoke-static {}, Li93/x;->C3()Lg51/n;

    move-result-object v1

    iget-object p0, p0, Lcom/anthropic/claude/sessions/api/c;->B:Li22/k;

    invoke-virtual {p0, v0, v1, p1}, Li22/k;->C(Li22/n;Lq09/c;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final BQ(Ljava/lang/String;Lf34/gp;)Ljava/lang/Object;
    .locals 3

    new-instance v2, Li22/m;

    sget-object v0, Li22/bh;->CF:Li22/bh;

    const-string v1, "v1/code/agent-proxy/environment-credentials"

    invoke-direct {v2, v0, v1}, Li22/m;-><init>(Li22/bh;Ljava/lang/String;)V

    const/4 v0, 0x1

    iput-boolean v0, v2, Li22/m;->P:Z

    const-string v0, "environment_id"

    invoke-virtual {v2, v0, p1}, Li22/m;->S(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v2}, Li22/m;->C()Li22/n;

    move-result-object v0

    invoke-static {}, Li90/l;->BB()Lg51/n;

    move-result-object v1

    iget-object p0, p0, Lcom/anthropic/claude/sessions/api/c;->B:Li22/k;

    invoke-virtual {p0, v0, v1, p2}, Li22/k;->C(Li22/n;Lq09/c;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final C(Ljava/lang/String;Lj18/tp;Lf34/h0;)Ljava/lang/Object;
    .locals 3

    new-instance v2, Li22/m;

    sget-object v0, Li22/bh;->CG:Li22/bh;

    const-string v1, "v1/environment_providers/private/organizations/{organizationId}/environments/{environmentId}"

    invoke-direct {v2, v0, v1}, Li22/m;-><init>(Li22/bh;Ljava/lang/String;)V

    const/4 v0, 0x1

    iput-boolean v0, v2, Li22/m;->P:Z

    const-string v0, "organizationId"

    iget-object v1, p0, Lcom/anthropic/claude/sessions/api/c;->C:Ljava/lang/String;

    invoke-virtual {v2, v0, v1}, Li22/m;->N(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "environmentId"

    invoke-virtual {v2, v0, p1}, Li22/m;->N(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {}, Li93/b3;->BG()Lj18/tq;

    move-result-object v0

    invoke-virtual {v2, p2, v0}, Li22/m;->K(Ljava/lang/Object;Lq09/j;)V

    invoke-virtual {v2}, Li22/m;->C()Li22/n;

    move-result-object v0

    invoke-static {}, Li93/x;->C3()Lg51/n;

    move-result-object v1

    iget-object p0, p0, Lcom/anthropic/claude/sessions/api/c;->B:Li22/k;

    invoke-virtual {p0, v0, v1, p3}, Li22/k;->C(Li22/n;Lq09/c;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final CK(Lf16/js;)Ljava/lang/Object;
    .locals 3

    new-instance v2, Li22/m;

    sget-object v0, Li22/bh;->CF:Li22/bh;

    const-string v1, "v1/code/session-preselect"

    invoke-direct {v2, v0, v1}, Li22/m;-><init>(Li22/bh;Ljava/lang/String;)V

    const/4 v0, 0x1

    iput-boolean v0, v2, Li22/m;->P:Z

    const-string v0, "include_repositories"

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v2, v0, v1}, Li22/m;->R(Ljava/lang/String;Ljava/lang/Boolean;)V

    invoke-virtual {v2}, Li22/m;->C()Li22/n;

    move-result-object v0

    invoke-static {}, Li93/cc;->BR()Lg51/n;

    move-result-object v1

    iget-object p0, p0, Lcom/anthropic/claude/sessions/api/c;->B:Li22/k;

    invoke-virtual {p0, v0, v1, p1}, Li22/k;->C(Li22/n;Lq09/c;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final CP(Ljava/lang/String;Lg51/f;)Ljava/lang/Object;
    .locals 4

    new-instance v3, Li22/m;

    sget-object v0, Li22/bh;->CF:Li22/bh;

    const-string v1, "v1/environment_providers/private/organizations/{organizationId}/environments/{environmentId}"

    invoke-direct {v3, v0, v1}, Li22/m;-><init>(Li22/bh;Ljava/lang/String;)V

    const/4 v0, 0x1

    iput-boolean v0, v3, Li22/m;->P:Z

    iget-object v0, p0, Lcom/anthropic/claude/sessions/api/c;->C:Ljava/lang/String;

    const-string v1, "environmentId"

    const-string v2, "organizationId"

    invoke-static {v3, v2, v0, v1, p1}, Lc70/wq;->K(Li22/m;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Li22/n;

    move-result-object p1

    invoke-static {}, Li93/x;->C3()Lg51/n;

    move-result-object v0

    iget-object p0, p0, Lcom/anthropic/claude/sessions/api/c;->B:Li22/k;

    invoke-virtual {p0, p1, v0, p2}, Li22/k;->C(Li22/n;Lq09/c;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final CT(Lf16/js;)Ljava/lang/Object;
    .locals 3

    new-instance v2, Li22/m;

    sget-object v0, Li22/bh;->CF:Li22/bh;

    const-string v1, "v1/code/session-preselect"

    invoke-direct {v2, v0, v1}, Li22/m;-><init>(Li22/bh;Ljava/lang/String;)V

    const-string v0, "include_fallback"

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v2, v0, v1}, Li22/m;->R(Ljava/lang/String;Ljava/lang/Boolean;)V

    invoke-virtual {v2}, Li22/m;->C()Li22/n;

    move-result-object v0

    invoke-static {}, Li93/b7;->BQ()Lg51/n;

    move-result-object v1

    iget-object p0, p0, Lcom/anthropic/claude/sessions/api/c;->B:Li22/k;

    invoke-virtual {p0, v0, v1, p1}, Li22/k;->C(Li22/n;Lq09/c;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final D(Lf16/js;)Ljava/lang/Object;
    .locals 3

    new-instance v0, Li22/m;

    sget-object v1, Li22/bh;->CF:Li22/bh;

    const-string v2, "v1/code/environment-repositories"

    invoke-direct {v0, v1, v2}, Li22/m;-><init>(Li22/bh;Ljava/lang/String;)V

    invoke-virtual {v0}, Li22/m;->C()Li22/n;

    move-result-object v0

    invoke-static {}, Li93/p;->C2()Lg51/n;

    move-result-object v1

    iget-object p0, p0, Lcom/anthropic/claude/sessions/api/c;->B:Li22/k;

    invoke-virtual {p0, v0, v1, p1}, Li22/k;->C(Li22/n;Lq09/c;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final D8(Ljava/lang/String;Ljava/lang/String;Lj10/fc;Lf21/k;)Ljava/lang/Object;
    .locals 5

    new-instance v3, Li22/m;

    sget-object v0, Li22/bh;->CG:Li22/bh;

    const-string v1, "v1/code/agent-proxy/environment-credentials"

    invoke-direct {v3, v0, v1}, Li22/m;-><init>(Li22/bh;Ljava/lang/String;)V

    const/4 v0, 0x1

    iput-boolean v0, v3, Li22/m;->P:Z

    sget-object v0, Lq14/b4;->Companion:Lq14/b3;

    invoke-virtual {v0}, Lq14/b3;->serializer()Lq09/d;

    move-result-object v4

    check-cast v4, Lq09/j;

    new-instance v2, Lq14/b5;

    invoke-direct {v2}, Lq14/b5;-><init>()V

    const-string v0, "environment_id"

    invoke-static {v2, v0, p1}, Lm90/jm;->BG(Lq14/b5;Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "host"

    invoke-static {v2, v0, p2}, Lm90/jm;->BG(Lq14/b5;Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v2, p3}, Li94/bt;->BC(Lq14/b5;Lj10/fc;)V

    invoke-virtual {v2}, Lq14/b5;->B()Lq14/b4;

    move-result-object v0

    invoke-virtual {v3, v0, v4}, Li22/m;->K(Ljava/lang/Object;Lq09/j;)V

    invoke-virtual {v3}, Li22/m;->C()Li22/n;

    move-result-object v0

    invoke-static {}, Li93/x;->C7()Lg51/n;

    move-result-object v1

    iget-object p0, p0, Lcom/anthropic/claude/sessions/api/c;->B:Li22/k;

    invoke-virtual {p0, v0, v1, p4}, Li22/k;->C(Li22/n;Lq09/c;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final DF(Lj18/t6;Lg51/f;)Ljava/lang/Object;
    .locals 3

    new-instance v2, Li22/m;

    sget-object v0, Li22/bh;->CG:Li22/bh;

    const-string v1, "v1/environment_providers/private/organizations/{organizationId}/cloud/create"

    invoke-direct {v2, v0, v1}, Li22/m;-><init>(Li22/bh;Ljava/lang/String;)V

    const/4 v0, 0x1

    iput-boolean v0, v2, Li22/m;->P:Z

    const-string v0, "organizationId"

    iget-object v1, p0, Lcom/anthropic/claude/sessions/api/c;->C:Ljava/lang/String;

    invoke-virtual {v2, v0, v1}, Li22/m;->N(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {}, Li90/h;->BJ()Lg51/n;

    move-result-object v0

    invoke-virtual {v2, p1, v0}, Li22/m;->K(Ljava/lang/Object;Lq09/j;)V

    invoke-virtual {v2}, Li22/m;->C()Li22/n;

    move-result-object v0

    invoke-static {}, Li93/x;->C3()Lg51/n;

    move-result-object v1

    iget-object p0, p0, Lcom/anthropic/claude/sessions/api/c;->B:Li22/k;

    invoke-virtual {p0, v0, v1, p2}, Li22/k;->C(Li22/n;Lq09/c;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final DK(Ljava/lang/String;Ljava/lang/String;Lf34/gs;)Ljava/lang/Object;
    .locals 3

    new-instance v2, Li22/m;

    sget-object v0, Li22/bh;->CK:Li22/bh;

    const-string v1, "v1/code/agent-proxy/environment-credentials/{credentialId}"

    invoke-direct {v2, v0, v1}, Li22/m;-><init>(Li22/bh;Ljava/lang/String;)V

    const-string v0, "credentialId"

    invoke-virtual {v2, v0, p2}, Li22/m;->N(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "environment_id"

    invoke-virtual {v2, v0, p1}, Li22/m;->S(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v2}, Li22/m;->C()Li22/n;

    move-result-object v0

    sget-object v1, Lq13/cm;->C:Lq13/cm;

    iget-object p0, p0, Lcom/anthropic/claude/sessions/api/c;->B:Li22/k;

    invoke-virtual {p0, v0, v1, p3}, Li22/k;->C(Li22/n;Lq09/c;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final DM(Ljava/lang/String;Ljava/lang/String;Lf34/gs;)Ljava/lang/Object;
    .locals 3

    new-instance v2, Li22/m;

    sget-object v0, Li22/bh;->CG:Li22/bh;

    const-string v1, "v1/code/environments/{environmentId}/directory_listing"

    invoke-direct {v2, v0, v1}, Li22/m;-><init>(Li22/bh;Ljava/lang/String;)V

    const/4 v0, 0x1

    iput-boolean v0, v2, Li22/m;->P:Z

    const-string v0, "environmentId"

    invoke-virtual {v2, v0, p1}, Li22/m;->N(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v0, Lj10/ff;

    invoke-direct {v0, p2}, Lj10/ff;-><init>(Ljava/lang/String;)V

    invoke-static {}, Li94/bw;->BL()Lg51/n;

    move-result-object v1

    invoke-virtual {v2, v0, v1}, Li22/m;->K(Ljava/lang/Object;Lq09/j;)V

    invoke-virtual {v2}, Li22/m;->C()Li22/n;

    move-result-object v0

    invoke-static {}, Li93/h;->BK()Lg51/n;

    move-result-object v1

    iget-object p0, p0, Lcom/anthropic/claude/sessions/api/c;->B:Li22/k;

    invoke-virtual {p0, v0, v1, p3}, Li22/k;->C(Li22/n;Lq09/c;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final DW(Ljava/lang/String;Lj18/c93;Lf34/cr;)Ljava/lang/Object;
    .locals 3

    new-instance v2, Li22/m;

    sget-object v0, Li22/bh;->CH:Li22/bh;

    const-string v1, "v1/code/environment-repositories/{environmentId}"

    invoke-direct {v2, v0, v1}, Li22/m;-><init>(Li22/bh;Ljava/lang/String;)V

    const-string v0, "environmentId"

    invoke-virtual {v2, v0, p1}, Li22/m;->N(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {}, Li93/b3;->BN()Lg51/n;

    move-result-object v0

    invoke-virtual {v2, p2, v0}, Li22/m;->K(Ljava/lang/Object;Lq09/j;)V

    invoke-virtual {v2}, Li22/m;->C()Li22/n;

    move-result-object v0

    sget-object v1, Lq13/cm;->C:Lq13/cm;

    iget-object p0, p0, Lcom/anthropic/claude/sessions/api/c;->B:Li22/k;

    invoke-virtual {p0, v0, v1, p3}, Li22/k;->C(Li22/n;Lq09/c;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final FK(Lf16/js;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Lf14/b9;

    const/4 v1, 0x5

    invoke-direct {v0, p0, p1, v1}, Lf14/b9;-><init>(Ljava/lang/Object;Lp58/f;B)V

    sget-object v1, Lj18/ck0;->CF:Lj18/ck0;

    invoke-virtual {p0, v1, v0}, Lcom/anthropic/claude/sessions/api/c;->B(Lj18/ck0;Lf14/b9;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final G0(Ljava/lang/String;Lg51/f;)Ljava/lang/Object;
    .locals 4

    new-instance v3, Li22/m;

    sget-object v0, Li22/bh;->CG:Li22/bh;

    const-string v1, "v1/environment_providers/private/organizations/{organizationId}/environments/{environmentId}/archive"

    invoke-direct {v3, v0, v1}, Li22/m;-><init>(Li22/bh;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/anthropic/claude/sessions/api/c;->C:Ljava/lang/String;

    const-string v1, "environmentId"

    const-string v2, "organizationId"

    invoke-static {v3, v2, v0, v1, p1}, Lc70/wq;->K(Li22/m;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Li22/n;

    move-result-object p1

    sget-object v0, Lq13/cm;->C:Lq13/cm;

    iget-object p0, p0, Lcom/anthropic/claude/sessions/api/c;->B:Li22/k;

    invoke-virtual {p0, p1, v0, p2}, Li22/k;->C(Li22/n;Lq09/c;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final H(Ljava/lang/String;Ljava/lang/Integer;Lg51/f;)Ljava/lang/Object;
    .locals 3

    new-instance v2, Li22/m;

    sget-object v0, Li22/bh;->CF:Li22/bh;

    const-string v1, "v1/environment_providers/private/organizations/{organizationId}/environments"

    invoke-direct {v2, v0, v1}, Li22/m;-><init>(Li22/bh;Ljava/lang/String;)V

    const/4 v0, 0x1

    iput-boolean v0, v2, Li22/m;->P:Z

    const-string v0, "organizationId"

    iget-object v1, p0, Lcom/anthropic/claude/sessions/api/c;->C:Ljava/lang/String;

    invoke-virtual {v2, v0, v1}, Li22/m;->N(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "after_id"

    invoke-virtual {v2, v0, p1}, Li22/m;->S(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "limit"

    invoke-virtual {v2, p2, v0}, Li22/m;->P(Ljava/lang/Integer;Ljava/lang/String;)V

    const-string v0, "include_personal_environments"

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v2, v0, v1}, Li22/m;->R(Ljava/lang/String;Ljava/lang/Boolean;)V

    invoke-virtual {v2}, Li22/m;->C()Li22/n;

    move-result-object v0

    invoke-static {}, Li93/m;->BN()Lg51/n;

    move-result-object v1

    iget-object p0, p0, Lcom/anthropic/claude/sessions/api/c;->B:Li22/k;

    invoke-virtual {p0, v0, v1, p3}, Li22/k;->C(Li22/n;Lq09/c;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

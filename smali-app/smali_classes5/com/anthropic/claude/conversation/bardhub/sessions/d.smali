.class public final Lcom/anthropic/claude/conversation/bardhub/sessions/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lf60/j5;


# instance fields
.field public final B:Lf62/br;

.field public final C:Lf62/c2;

.field public final D:Lp58/k;

.field public final F:Lf62/jg;

.field public final G:Lj10/k1;


# direct methods
.method public constructor <init>(Lf62/br;Lf62/c2;Lp90/b4;Lf62/jg;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/conversation/bardhub/sessions/d;->B:Lf62/br;

    iput-object p2, p0, Lcom/anthropic/claude/conversation/bardhub/sessions/d;->C:Lf62/c2;

    iput-object p3, p0, Lcom/anthropic/claude/conversation/bardhub/sessions/d;->D:Lp58/k;

    iput-object p4, p0, Lcom/anthropic/claude/conversation/bardhub/sessions/d;->F:Lf62/jg;

    new-instance v0, Lj10/k1;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Lj10/k1;-><init>(B)V

    iput-object v0, p0, Lcom/anthropic/claude/conversation/bardhub/sessions/d;->G:Lj10/k1;

    return-void
.end method

.method public static B(Ljava/lang/Exception;Li28/b;)Lf60/j2;
    .locals 7

    invoke-static {p0}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    new-instance v1, Lcom/anthropic/claude/core/telemetry/SilentException;

    const-string v2, "shared session read failed: "

    invoke-virtual {v2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    const-string v3, "none"

    move-object v2, v3

    if-eqz p1, :cond_0

    iget-object v2, p1, Li28/b;->CF:Ljava/lang/String;

    :cond_0
    const-string v4, "code"

    invoke-static {v4, v2}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz p1, :cond_1

    iget-object v3, p1, Li28/b;->CF:Ljava/lang/String;

    :cond_1
    const-string v2, "shared-session-read-failed"

    filled-new-array {v2, v3, p0}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    sget-object v3, Lg59/z;->CG:Lg59/z;

    const/4 v2, 0x0

    const/16 v6, 0x12

    invoke-static/range {v0 .. v6}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    new-instance v0, Lf60/j2;

    sget-object v1, Lf60/fk;->CM:Lf60/fk;

    const/4 v2, 0x6

    invoke-direct {v0, v1, v2}, Lf60/j2;-><init>(Lf60/fk;I)V

    return-object v0
.end method


# virtual methods
.method public final C(Ljava/lang/String;Lk32/c3;Lp58/f;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Lf41/kp;

    const/16 v1, 0x13

    invoke-direct {v0, p0, p1, p2, v1}, Lf41/kp;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    iget-object p0, p0, Lcom/anthropic/claude/conversation/bardhub/sessions/d;->D:Lp58/k;

    invoke-static {p0, v0, p3}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final D(Lc61/cs0;)Lf60/j4;
    .locals 9

    iget-object v6, p1, Lc61/cs0;->CN:Lc61/dg4;

    const/4 v8, 0x0

    if-nez v6, :cond_0

    return-object v8

    :cond_0
    sget-object v0, Lp80/n;->CH:Lp80/n;

    iget-object v0, p0, Lcom/anthropic/claude/conversation/bardhub/sessions/d;->C:Lf62/c2;

    invoke-virtual {v0}, Lf62/c2;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    invoke-static {v0, v1}, Lp80/h;->B(J)Lp80/n;

    move-result-object v1

    iget-object v0, p1, Lc61/cs0;->CJ:Lc61/lv;

    if-eqz v0, :cond_3

    iget-boolean v4, v6, Lc61/dg4;->CK:Z

    new-instance v5, Lf53/j;

    const/16 v2, 0xd

    invoke-direct {v5, v2}, Lf53/j;-><init>(B)V

    iget-object v2, p0, Lcom/anthropic/claude/conversation/bardhub/sessions/d;->G:Lj10/k1;

    iget-object v3, p0, Lcom/anthropic/claude/conversation/bardhub/sessions/d;->F:Lf62/jg;

    invoke-static/range {v0 .. v5}, Lf07/b3;->CB(Lc61/lv;Lp80/n;Lf70/bx;Lf62/jg;ZLp69/b;)Lf15/gb;

    move-result-object v4

    if-eqz v4, :cond_3

    new-instance v2, Lf60/j3;

    iget-object v5, v4, Lf15/gb;->CG:Ljava/lang/Object;

    check-cast v5, Lf60/g;

    new-instance v3, Lg04/f;

    new-instance v0, Lf60/fr;

    sget-object v7, Lf60/x;->CH:Lf60/x;

    invoke-direct {v0, v7, v8}, Lf60/fr;-><init>(Lf60/x;Z)V

    const/16 v7, 0xe

    invoke-direct {v3, v0, v7}, Lg04/f;-><init>(Lf60/fr;I)V

    new-instance v0, Lf44/mp;

    const/16 v7, 0x1b

    invoke-direct {v0, v5, v7}, Lf44/mp;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v3, v0}, Lg04/f;->R(Lp69/g;)V

    iget-object v0, v4, Lf15/gb;->CF:Ljava/lang/Object;

    check-cast v0, Lc61/kw;

    const/4 v4, 0x0

    if-eqz v0, :cond_1

    iget-object v0, v0, Lc61/kw;->CL:Ljava/lang/String;

    if-eqz v0, :cond_1

    invoke-static {v0}, Lk33/h;->B(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    :cond_1
    iget-object v0, v6, Lc61/dg4;->CJ:Ljava/lang/String;

    const/4 v5, 0x0

    if-eqz v0, :cond_2

    invoke-static {v0}, Lk33/h;->B(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    :cond_2
    iget-boolean v7, v6, Lc61/dg4;->CK:Z

    move-object v6, v1

    invoke-direct/range {v2 .. v7}, Lf60/j3;-><init>(Lg04/f;Ljava/lang/String;Ljava/lang/String;Lp80/n;Z)V

    return-object v2

    :cond_3
    new-instance v0, Lcom/anthropic/claude/conversation/bardhub/sessions/HubSharedSessionReader$NotTheWholeSession;

    const-string v1, "a shared session\'s answer did not state the whole session"

    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v8}, Lcom/anthropic/claude/conversation/bardhub/sessions/d;->B(Ljava/lang/Exception;Li28/b;)Lf60/j2;

    move-result-object v0

    return-object v0
.end method

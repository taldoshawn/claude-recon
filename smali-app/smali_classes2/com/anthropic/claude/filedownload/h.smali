.class public final Lcom/anthropic/claude/filedownload/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lh34/fx;


# instance fields
.field public final B:Lh34/fz;

.field public final C:Lh34/cq;

.field public final D:Lc68/b1;

.field public final F:Lg12/j;

.field public final G:Lg62/c;

.field public final H:Li22/k;

.field public final J:Lh34/cw;

.field public final K:Li71/f;

.field public final L:Lh34/fc;

.field public final M:Lc72/bb;

.field public final N:Lh34/dh;

.field public final P:Lc72/c6;

.field public final Q:Ljava/util/concurrent/atomic/AtomicLong;


# direct methods
.method public constructor <init>(Lh34/fz;Lh34/cq;Lc68/b1;Lg12/j;Lg62/c;Li22/k;Lh34/cw;Li71/f;Lh34/fc;Lc72/bb;Lh34/dh;Lc72/c6;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/filedownload/h;->B:Lh34/fz;

    iput-object p2, p0, Lcom/anthropic/claude/filedownload/h;->C:Lh34/cq;

    iput-object p3, p0, Lcom/anthropic/claude/filedownload/h;->D:Lc68/b1;

    iput-object p4, p0, Lcom/anthropic/claude/filedownload/h;->F:Lg12/j;

    iput-object p5, p0, Lcom/anthropic/claude/filedownload/h;->G:Lg62/c;

    iput-object p6, p0, Lcom/anthropic/claude/filedownload/h;->H:Li22/k;

    iput-object p7, p0, Lcom/anthropic/claude/filedownload/h;->J:Lh34/cw;

    iput-object p8, p0, Lcom/anthropic/claude/filedownload/h;->K:Li71/f;

    iput-object p9, p0, Lcom/anthropic/claude/filedownload/h;->L:Lh34/fc;

    iput-object p10, p0, Lcom/anthropic/claude/filedownload/h;->M:Lc72/bb;

    iput-object p11, p0, Lcom/anthropic/claude/filedownload/h;->N:Lh34/dh;

    iput-object p12, p0, Lcom/anthropic/claude/filedownload/h;->P:Lc72/c6;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    invoke-interface {p5}, Lg62/c;->D()J

    move-result-wide p5

    invoke-direct {v0, p5, p6}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    iput-object v0, p0, Lcom/anthropic/claude/filedownload/h;->Q:Ljava/util/concurrent/atomic/AtomicLong;

    return-void
.end method

.method public static F(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 5

    new-instance v3, Lcom/anthropic/claude/core/telemetry/SilentException;

    invoke-static {p1}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    const-string v1, " ("

    const-string v2, ")"

    const-string v4, "File share: "

    invoke-static {v4, p0, v1, v0, v2}, Ld98/fq;->B5(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v3, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    const-string v0, "file_share"

    invoke-static {p1}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    filled-new-array {v0, p0, p1}, [Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sget-object v1, Lg59/z;->CG:Lg59/z;

    const/4 v2, 0x2

    invoke-static {v3, v1, v0, v2}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V

    return-void
.end method

.method public static H(Lh34/bn;)Lk42/g;
    .locals 7

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_0

    const/4 v1, 0x6

    if-eq v0, v1, :cond_0

    new-instance v0, Lk42/g;

    new-instance v1, Lg35/h;

    const v2, 0x7f1412fd

    invoke-direct {v1, v2}, Lg35/h;-><init>(I)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v6, 0x1e

    invoke-direct/range {v0 .. v6}, Lk42/g;-><init>(Lg35/m;Lk42/p;Lp69/b;Lk42/b0;II)V

    return-object v0

    :cond_0
    invoke-static {p0}, Lh34/j1;->BC(Lh34/bn;)Lk42/g;

    move-result-object v0

    return-object v0
.end method

.method public static P(Ljava/lang/Exception;)Lc72/c2;
    .locals 2

    invoke-static {p0}, Lcom/anthropic/claude/filedownload/g;->B(Ljava/lang/Exception;)I

    move-result v0

    if-eqz v0, :cond_2

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    new-instance v0, Lc72/bv;

    invoke-direct {v0, p0}, Lc72/bv;-><init>(Ljava/lang/Throwable;)V

    return-object v0

    :cond_0
    invoke-static {p0}, Lh34/j1;->B9(Ljava/lang/Throwable;)Lh34/bn;

    move-result-object p0

    invoke-static {p0}, Lh34/f9;->J(Lh34/bn;)Lc72/bv;

    move-result-object v0

    return-object v0

    :cond_1
    new-instance v0, Lc72/bt;

    const-string v1, "came_back_too_late"

    invoke-direct {v0, v1}, Lc72/bt;-><init>(Ljava/lang/String;)V

    return-object v0

    :cond_2
    new-instance v0, Lc72/bt;

    const-string v1, "superseded"

    invoke-direct {v0, v1}, Lc72/bt;-><init>(Ljava/lang/String;)V

    return-object v0
.end method


# virtual methods
.method public final B(Ljava/lang/String;Lc70/pr;Lc70/pk;Lc70/pt;Lc70/ps;Z)V
    .locals 7

    invoke-static {p1}, Lg25/b4;->C(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz p6, :cond_0

    const/4 v3, 0x0

    :cond_0
    invoke-static {p6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    if-nez p6, :cond_1

    const/4 v5, 0x0

    :cond_1
    new-instance v0, Lc70/cj;

    move-object v1, p2

    move-object v2, p3

    move-object v4, p4

    invoke-direct/range {v0 .. v5}, Lc70/cj;-><init>(Lc70/pr;Lc70/pk;Ljava/lang/String;Lc70/pt;Ljava/lang/Boolean;)V

    iget-object p0, p0, Lcom/anthropic/claude/filedownload/h;->D:Lc68/b1;

    invoke-static {p0, v0}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    invoke-static {p6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v6

    if-nez p6, :cond_2

    const/4 v6, 0x0

    :cond_2
    new-instance v0, Lc70/d3;

    move-object v2, p5

    move-object v4, v3

    move-object v3, p3

    move-object v5, p4

    invoke-direct/range {v0 .. v6}, Lc70/d3;-><init>(Lc70/pr;Lc70/ps;Lc70/pk;Ljava/lang/String;Lc70/pt;Ljava/lang/Boolean;)V

    invoke-static {p0, v0}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    return-void
.end method

.method public final C(Lh34/cr;JLh24/ch;Lh34/mb;)Ljava/lang/Object;
    .locals 9

    iget-object v3, p5, Lh34/mb;->CG:Ljava/lang/Object;

    iget-boolean v0, p5, Lh34/mb;->CH:Z

    if-eqz v0, :cond_0

    iget-object v8, p5, Lh34/mb;->CJ:Ljava/lang/Object;

    check-cast v8, Lh34/cp;

    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    const/4 v1, 0x0

    goto/16 :goto_1

    :cond_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    invoke-virtual {p1}, Lh34/cr;->getFileName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "file-"

    invoke-static {p2, p3, v1}, Le8/l;->R(JLjava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lcom/anthropic/claude/filedownload/h;->C:Lh34/cq;

    invoke-virtual {v2}, Lh34/cq;->H()Lg25/l;

    move-result-object v3

    const/4 v4, 0x4

    invoke-static {v2, v1, v0, v3, v4}, Lh34/cq;->N(Lh34/cq;Ljava/lang/String;Ljava/lang/String;Lg25/l;I)Lh34/cp;

    move-result-object v8

    :try_start_1
    iget-object v0, p0, Lcom/anthropic/claude/filedownload/h;->H:Li22/k;

    iget-object v3, p0, Lcom/anthropic/claude/filedownload/h;->L:Lh34/fc;

    iget-object v4, p0, Lcom/anthropic/claude/filedownload/h;->N:Lh34/dh;

    new-instance v5, Lh34/kf;

    const/4 v1, 0x1

    invoke-direct {v5, p0, v1}, Lh34/kf;-><init>(Ljava/lang/Object;B)V

    iput-object v8, p5, Lh34/mb;->CJ:Ljava/lang/Object;

    iput-boolean v1, p5, Lh34/mb;->CH:Z

    move-object v1, p1

    move-object v2, v8

    move-object v6, p4

    move-object v7, p5

    invoke-static/range {v0 .. v7}, Lcom/anthropic/claude/filedownload/c;->C(Li22/k;Lh34/cr;Lh34/cp;Lh34/fc;Lh34/dh;Lp69/j;Lh24/ch;Lp58/f;)Ljava/lang/Object;

    move-result-object v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    :try_start_2
    check-cast v3, Lh34/dr;

    invoke-static {v3}, Lg86/d2;->T(Lh34/dr;)I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_3

    if-eqz v0, :cond_2

    check-cast v3, Lh34/dq;

    invoke-virtual {v3}, Lh34/dq;->B38()Lh34/cp;

    move-result-object v3

    invoke-interface {p5}, Lp58/f;->getContext()Lp58/k;

    move-result-object p5

    invoke-static {p5}, Lp90/b9;->X(Lp58/k;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    invoke-virtual {v3}, Lh34/cp;->N()Ljava/lang/String;

    move-result-object v0
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    new-instance v4, Lh34/m7;

    new-instance v1, Lh34/m9;

    invoke-direct {v1, v3, v0}, Lh34/m9;-><init>(Lh34/cp;Ljava/lang/String;)V

    invoke-direct {v4, v1}, Lh34/m7;-><init>(Lh34/m9;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    return-object v4

    :catchall_1
    move-exception v0

    const/4 v1, 0x1

    goto :goto_1

    :catch_0
    move-exception v3

    :try_start_5
    const-string v0, "keeping the file in app storage failed"

    invoke-static {v0, v3}, Lcom/anthropic/claude/filedownload/h;->F(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v4, Lh34/m6;

    invoke-static {v3}, Lh34/j1;->B9(Ljava/lang/Throwable;)Lh34/bn;

    move-result-object v0

    invoke-direct {v4, v0}, Lh34/m6;-><init>(Lh34/bn;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    invoke-virtual {v8}, Lh34/cp;->F()V

    return-object v4

    :cond_2
    :try_start_6
    new-instance v4, Lh34/m6;

    move-object v0, v3

    check-cast v0, Lh34/dp;

    invoke-virtual {v0}, Lh34/dp;->B40()Lh34/bn;

    move-result-object v5

    move-object v0, v3

    check-cast v0, Lh34/dp;

    invoke-virtual {v0}, Lh34/dp;->FS()Lc72/bv;

    move-result-object v6

    move-object v0, v3

    check-cast v0, Lh34/dp;

    invoke-virtual {v0}, Lh34/dp;->B39()Lk42/t;

    move-result-object v0

    check-cast v3, Lh34/dp;

    invoke-virtual {v3}, Lh34/dp;->B38()Z

    move-result v1

    invoke-direct {v4, v5, v6, v0, v1}, Lh34/m6;-><init>(Lh34/bn;Lc72/bv;Lk42/t;Z)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    invoke-virtual {v8}, Lh34/cp;->F()V

    return-object v4

    :cond_3
    :try_start_7
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    :goto_1
    if-nez v1, :cond_4

    invoke-virtual {v8}, Lh34/cp;->F()V

    :cond_4
    throw v0
.end method

.method public final D(Ljava/lang/String;Ljava/lang/String;Lp69/b;Lf67/x;)Ljava/lang/Enum;
    .locals 5

    iget-object v3, p4, Lf67/x;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p4, Lf67/x;->CH:Z

    iget-object v4, p0, Lcom/anthropic/claude/filedownload/h;->B:Lh34/fz;

    if-eqz v0, :cond_0

    iget-object p3, p4, Lf67/x;->CL:Ljava/lang/Object;

    check-cast p3, Lp69/b;

    iget-object p2, p4, Lf67/x;->CK:Ljava/lang/Object;

    check-cast p2, Ljava/lang/String;

    iget-object p1, p4, Lf67/x;->CJ:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :cond_0
    iput-object p1, p4, Lf67/x;->CJ:Ljava/lang/Object;

    iput-object p2, p4, Lf67/x;->CK:Ljava/lang/Object;

    iput-object p3, p4, Lf67/x;->CL:Ljava/lang/Object;

    const/4 v0, 0x1

    iput-boolean v0, p4, Lf67/x;->CH:Z

    move-object v0, v4

    check-cast v0, Lh34/m;

    iget-object v0, v0, Lh34/m;->C:Lk38/x;

    invoke-virtual {v0, p4}, Lk38/x;->C(Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {p3}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_2

    check-cast v4, Lh34/m;

    invoke-static {p1}, Lf07/bv;->C7(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    iget-object v1, v4, Lh34/m;->B:Landroid/content/Context;

    invoke-static {v0, v1}, Lg72/l;->L(Landroid/net/Uri;Landroid/content/Context;)Z

    move-result v2

    const/4 v3, 0x0

    invoke-static {v1, v0, p2, v2, v3}, Lk28/b;->R(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;ZLjava/lang/String;)Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    sget-object v0, Lc70/ps;->CG:Lc70/ps;

    return-object v0

    :cond_2
    new-instance v0, Lcom/anthropic/claude/filedownload/SharedFileShare$Superseded;

    invoke-direct {v0}, Lcom/anthropic/claude/filedownload/SharedFileShare$Superseded;-><init>()V

    throw v0

    :cond_3
    new-instance v0, Lcom/anthropic/claude/filedownload/SharedFileShare$CameBackTooLate;

    invoke-direct {v0}, Lcom/anthropic/claude/filedownload/SharedFileShare$CameBackTooLate;-><init>()V

    throw v0
.end method

.method public final G(Lh34/cr;Lc70/pr;Lc70/pk;Lc70/pt;Z)V
    .locals 7

    invoke-virtual {p1}, Lh34/cr;->getFileName()Ljava/lang/String;

    move-result-object v1

    sget-object v5, Lc70/ps;->CH:Lc70/ps;

    move-object v0, p0

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move v6, p5

    invoke-virtual/range {v0 .. v6}, Lcom/anthropic/claude/filedownload/h;->B(Ljava/lang/String;Lc70/pr;Lc70/pk;Lc70/pt;Lc70/ps;Z)V

    iget-object p0, p0, Lcom/anthropic/claude/filedownload/h;->M:Lc72/bb;

    invoke-static {p0, p2}, Lh34/j1;->B8(Lc72/bb;Lc70/pr;)Lc72/bf;

    move-result-object p2

    sget-object v0, Lh34/bn;->CJ:Lh34/bn;

    invoke-static {v0}, Lh34/f9;->J(Lh34/bn;)Lc72/bv;

    move-result-object v0

    invoke-virtual {p2, v0}, Lc72/bf;->M(Lc72/c2;)V

    return-void
.end method

.method public final J(Lh34/cr;Lc70/pr;Lc70/pk;Lc70/pt;Lp69/g;ZLh34/mc;)Ljava/lang/Enum;
    .locals 32

    move-object/from16 v1, p2

    move-object/from16 v4, p4

    move-object/from16 v6, p3

    move/from16 v30, p6

    move-object/from16 v8, p7

    iget-object v5, v8, Lh34/mc;->K5:Ljava/lang/Object;

    iget-byte v3, v8, Lh34/mc;->K7:B

    move-object/from16 v9, p0

    iget-object v0, v9, Lcom/anthropic/claude/filedownload/h;->K:Li71/f;

    move-object/from16 p6, v0

    iget-object v0, v9, Lcom/anthropic/claude/filedownload/h;->F:Lg12/j;

    move-object/from16 v27, v0

    iget-object v10, v9, Lcom/anthropic/claude/filedownload/h;->D:Lc68/b1;

    move-object/from16 v25, v10

    sget-object v28, Lc70/ps;->CH:Lc70/ps;

    iget-object v0, v9, Lcom/anthropic/claude/filedownload/h;->B:Lh34/fz;

    move-object/from16 v26, v0

    sget-object v24, Lp59/b;->CF:Lp59/b;

    move-object/from16 v17, p0

    const/4 v7, 0x0

    const/16 v22, 0x14

    if-eqz v3, :cond_3

    const/4 v0, 0x1

    if-eq v3, v0, :cond_2

    const/4 v0, 0x2

    if-eq v3, v0, :cond_1

    const/4 v0, 0x3

    if-eq v3, v0, :cond_0

    iget-object v0, v8, Lh34/mc;->K1:Lc70/ps;

    move-object/from16 v29, v0

    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_7

    :cond_0
    iget-wide v13, v8, Lh34/mc;->K3:J

    iget-boolean v0, v8, Lh34/mc;->K2:Z

    move/from16 v30, v0

    iget-object v11, v8, Lh34/mc;->K0:Lp70/b7;

    iget-object v12, v8, Lh34/mc;->JZ:Lp70/b7;

    iget-object v10, v8, Lh34/mc;->CP:Lc72/bf;

    iget-object v3, v8, Lh34/mc;->CL:Ljava/lang/String;

    iget-object v15, v8, Lh34/mc;->CK:Lp69/g;

    iget-object v4, v8, Lh34/mc;->CJ:Lc70/pt;

    iget-object v6, v8, Lh34/mc;->CH:Lc70/pk;

    iget-object v1, v8, Lh34/mc;->CG:Lc70/pr;

    :try_start_0
    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_3

    :catch_0
    move-exception v5

    goto/16 :goto_4

    :catch_1
    move-exception v16

    goto/16 :goto_8

    :cond_1
    iget v0, v8, Lh34/mc;->K4:I

    move/from16 v16, v0

    iget-wide v13, v8, Lh34/mc;->K3:J

    iget-boolean v0, v8, Lh34/mc;->K2:Z

    move/from16 v30, v0

    iget-object v0, v8, Lh34/mc;->K1:Lc70/ps;

    move-object/from16 v29, v0

    iget-object v11, v8, Lh34/mc;->K0:Lp70/b7;

    iget-object v12, v8, Lh34/mc;->JZ:Lp70/b7;

    iget-object v0, v8, Lh34/mc;->JX:Lh24/ch;

    move-object/from16 v23, v0

    iget-object v10, v8, Lh34/mc;->CP:Lc72/bf;

    iget-object v0, v8, Lh34/mc;->CN:Lp70/b2;

    move-object/from16 v19, v0

    iget-object v0, v8, Lh34/mc;->CM:Lp69/b;

    iget-object v3, v8, Lh34/mc;->CL:Ljava/lang/String;

    iget-object v15, v8, Lh34/mc;->CK:Lp69/g;

    iget-object v4, v8, Lh34/mc;->CJ:Lc70/pt;

    iget-object v6, v8, Lh34/mc;->CH:Lc70/pk;

    iget-object v1, v8, Lh34/mc;->CG:Lc70/pr;

    iget-object v2, v8, Lh34/mc;->CF:Lh34/cr;

    move-object/from16 p1, v2

    :try_start_1
    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2

    goto/16 :goto_2

    :catch_2
    move-exception v5

    goto/16 :goto_4

    :catch_3
    move-exception v16

    goto/16 :goto_8

    :cond_2
    iget-wide v13, v8, Lh34/mc;->K3:J

    iget-boolean v0, v8, Lh34/mc;->K2:Z

    move/from16 v30, v0

    iget-object v11, v8, Lh34/mc;->K0:Lp70/b7;

    iget-object v12, v8, Lh34/mc;->JZ:Lp70/b7;

    iget-object v0, v8, Lh34/mc;->JX:Lh24/ch;

    move-object/from16 v23, v0

    iget-object v10, v8, Lh34/mc;->CP:Lc72/bf;

    iget-object v0, v8, Lh34/mc;->CN:Lp70/b2;

    move-object/from16 v19, v0

    iget-object v0, v8, Lh34/mc;->CM:Lp69/b;

    iget-object v3, v8, Lh34/mc;->CL:Ljava/lang/String;

    iget-object v15, v8, Lh34/mc;->CK:Lp69/g;

    iget-object v4, v8, Lh34/mc;->CJ:Lc70/pt;

    iget-object v6, v8, Lh34/mc;->CH:Lc70/pk;

    iget-object v1, v8, Lh34/mc;->CG:Lc70/pr;

    iget-object v2, v8, Lh34/mc;->CF:Lh34/cr;

    move-object/from16 p1, v2

    :try_start_2
    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_5
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_4

    goto/16 :goto_0

    :catch_4
    move-exception v5

    goto/16 :goto_4

    :catch_5
    move-exception v16

    goto/16 :goto_8

    :cond_3
    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V

    move-object/from16 v15, p5

    if-nez p5, :cond_4

    new-instance v15, Lh14/h6;

    const/16 v0, 0x14

    invoke-direct {v15, v9, v0}, Lh14/h6;-><init>(Ljava/lang/Object;B)V

    :cond_4
    invoke-virtual/range {p1 .. p1}, Lh34/cr;->getFileName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lg25/b4;->C(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v30, :cond_5

    const/4 v3, 0x0

    :cond_5
    invoke-static/range {v30 .. v30}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    if-nez v30, :cond_6

    const/4 v5, 0x0

    :cond_6
    new-instance v0, Lc70/cj;

    move-object v2, v6

    invoke-direct/range {v0 .. v5}, Lc70/cj;-><init>(Lc70/pr;Lc70/pk;Ljava/lang/String;Lc70/pt;Ljava/lang/Boolean;)V

    invoke-static {v10, v0}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    iget-object v0, v9, Lcom/anthropic/claude/filedownload/h;->Q:Ljava/util/concurrent/atomic/AtomicLong;

    const-wide/16 v10, 0x1

    invoke-virtual {v0, v10, v11}, Ljava/util/concurrent/atomic/AtomicLong;->getAndAdd(J)J

    move-result-wide v13

    new-instance v0, Ld44/g4;

    const/16 v2, 0x8

    invoke-direct {v0, v9, v13, v14, v2}, Ld44/g4;-><init>(Ljava/lang/Object;JB)V

    new-instance v19, Lp70/b2;

    invoke-direct/range {v19 .. v19}, Ljava/lang/Object;-><init>()V

    iget-object v2, v9, Lcom/anthropic/claude/filedownload/h;->M:Lc72/bb;

    invoke-static {v2, v1}, Lh34/j1;->B8(Lc72/bb;Lc70/pr;)Lc72/bf;

    move-result-object v10

    const/16 v23, 0x0

    if-nez p5, :cond_7

    new-instance v23, Lh24/ch;

    new-instance v2, Lh34/fb;

    iget-object v5, v9, Lcom/anthropic/claude/filedownload/h;->G:Lg62/c;

    const/4 v11, 0x6

    invoke-direct {v2, v5, v11}, Lh34/fb;-><init>(Ljava/lang/Object;B)V

    new-instance v5, Lf41/k7;

    move-object/from16 v12, v19

    const/16 v11, 0xf

    invoke-direct {v5, v9, v12, v0, v11}, Lf41/k7;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    move-object/from16 v11, v23

    invoke-direct {v11, v2, v5}, Lh24/ch;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_7
    new-instance v12, Lp70/b7;

    invoke-direct {v12}, Ljava/lang/Object;-><init>()V

    new-instance v11, Lp70/b7;

    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    move-object/from16 v2, p1

    :try_start_3
    iput-object v2, v8, Lh34/mc;->CF:Lh34/cr;
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_2f
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2d

    :try_start_4
    iput-object v1, v8, Lh34/mc;->CG:Lc70/pr;

    iput-object v6, v8, Lh34/mc;->CH:Lc70/pk;
    :try_end_4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4 .. :try_end_4} :catch_2e
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2d

    :try_start_5
    iput-object v4, v8, Lh34/mc;->CJ:Lc70/pt;

    iput-object v15, v8, Lh34/mc;->CK:Lp69/g;

    iput-object v3, v8, Lh34/mc;->CL:Ljava/lang/String;

    iput-object v0, v8, Lh34/mc;->CM:Lp69/b;

    move-object/from16 v2, v19

    iput-object v2, v8, Lh34/mc;->CN:Lp70/b2;

    iput-object v10, v8, Lh34/mc;->CP:Lc72/bf;

    move-object/from16 v2, v23

    iput-object v2, v8, Lh34/mc;->JX:Lh24/ch;

    iput-object v12, v8, Lh34/mc;->JZ:Lp70/b7;

    iput-object v11, v8, Lh34/mc;->K0:Lp70/b7;

    move/from16 v2, v30

    iput-boolean v2, v8, Lh34/mc;->K2:Z

    iput-wide v13, v8, Lh34/mc;->K3:J

    const/4 v2, 0x1

    iput-byte v2, v8, Lh34/mc;->K7:B
    :try_end_5
    .catch Ljava/util/concurrent/CancellationException; {:try_start_5 .. :try_end_5} :catch_2c
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2b

    :try_start_6
    new-instance v31, Lh34/md;
    :try_end_6
    .catch Ljava/util/concurrent/CancellationException; {:try_start_6 .. :try_end_6} :catch_2a
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_29

    move-wide/from16 p2, v13

    move-object/from16 p4, v23

    move-object/from16 p5, v10

    :try_start_7
    invoke-direct/range {v31 .. v37}, Lh34/md;-><init>(Lcom/anthropic/claude/filedownload/h;Lh34/cr;JLh24/ch;Lc72/bf;)V
    :try_end_7
    .catch Ljava/util/concurrent/CancellationException; {:try_start_7 .. :try_end_7} :catch_28
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_27

    :try_start_8
    new-instance p4, Lh34/cm;

    move-object/from16 v2, p4

    const/16 v5, 0xd

    invoke-direct {v2, v5}, Lh34/cm;-><init>(B)V

    new-instance v16, Lc72/b7;
    :try_end_8
    .catch Ljava/util/concurrent/CancellationException; {:try_start_8 .. :try_end_8} :catch_26
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_25

    move-object/from16 v18, v11

    move-object/from16 v20, v0

    move-object/from16 v21, v10

    :try_start_9
    invoke-direct/range {v16 .. v22}, Lc72/b7;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V
    :try_end_9
    .catch Ljava/util/concurrent/CancellationException; {:try_start_9 .. :try_end_9} :catch_24
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_23

    move-object/from16 p2, v27

    move-object/from16 p3, v31

    move-object/from16 p5, v16

    :try_start_a
    invoke-static/range {p2 .. p7}, Lh34/j1;->BF(Lg12/j;Lp69/g;Lp69/g;Lp69/j;Li71/f;Lp58/f;)Ljava/lang/Object;

    move-result-object v5
    :try_end_a
    .catch Ljava/util/concurrent/CancellationException; {:try_start_a .. :try_end_a} :catch_22
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_21

    move-object/from16 v2, v24

    if-eq v5, v2, :cond_f

    :goto_0
    move-object/from16 v29, v5

    :try_start_b
    check-cast v29, Lc70/ps;

    iget-object v5, v11, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v5, Lh34/m6;
    :try_end_b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_b .. :try_end_b} :catch_20
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_1f

    if-eqz v5, :cond_8

    :try_start_c
    invoke-virtual {v5}, Lh34/m6;->B()Z

    move-result v5
    :try_end_c
    .catch Ljava/util/concurrent/CancellationException; {:try_start_c .. :try_end_c} :catch_9
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_8

    const/4 v2, 0x1

    if-ne v5, v2, :cond_8

    :try_start_d
    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5
    :try_end_d
    .catch Ljava/util/concurrent/CancellationException; {:try_start_d .. :try_end_d} :catch_7
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_6

    const/16 v16, 0x1

    if-eqz v5, :cond_8

    goto :goto_1

    :catch_6
    move-exception v5

    goto/16 :goto_4

    :catch_7
    move-exception v16

    goto/16 :goto_8

    :catch_8
    move-exception v5

    goto/16 :goto_4

    :catch_9
    move-exception v16

    goto/16 :goto_8

    :cond_8
    const/16 v16, 0x0

    :goto_1
    if-eqz v16, :cond_b

    :try_start_e
    invoke-static {v1}, Lh34/j1;->L(Lc70/pr;)Z

    move-result v18
    :try_end_e
    .catch Ljava/util/concurrent/CancellationException; {:try_start_e .. :try_end_e} :catch_1e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_1d

    const/4 v2, 0x0

    if-eqz v18, :cond_9

    if-nez v30, :cond_9

    move-object/from16 v5, v26

    :try_start_f
    check-cast v5, Lh34/m;

    iget-object v5, v5, Lh34/m;->C:Lk38/x;

    invoke-virtual {v5}, Lk38/x;->G()Z

    move-result v5
    :try_end_f
    .catch Ljava/util/concurrent/CancellationException; {:try_start_f .. :try_end_f} :catch_7
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_6

    if-nez v5, :cond_9

    move-object v2, v10

    :cond_9
    move-object/from16 v5, p1

    :try_start_10
    iput-object v5, v8, Lh34/mc;->CF:Lh34/cr;

    iput-object v1, v8, Lh34/mc;->CG:Lc70/pr;

    iput-object v6, v8, Lh34/mc;->CH:Lc70/pk;

    iput-object v4, v8, Lh34/mc;->CJ:Lc70/pt;

    iput-object v15, v8, Lh34/mc;->CK:Lp69/g;

    iput-object v3, v8, Lh34/mc;->CL:Ljava/lang/String;

    iput-object v0, v8, Lh34/mc;->CM:Lp69/b;

    move-object/from16 v5, v19

    iput-object v5, v8, Lh34/mc;->CN:Lp70/b2;

    iput-object v10, v8, Lh34/mc;->CP:Lc72/bf;

    move-object/from16 v5, v23

    iput-object v5, v8, Lh34/mc;->JX:Lh24/ch;

    iput-object v12, v8, Lh34/mc;->JZ:Lp70/b7;

    iput-object v11, v8, Lh34/mc;->K0:Lp70/b7;

    move-object/from16 v5, v29

    iput-object v5, v8, Lh34/mc;->K1:Lc70/ps;
    :try_end_10
    .catch Ljava/util/concurrent/CancellationException; {:try_start_10 .. :try_end_10} :catch_1e
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_1d

    move/from16 v5, v30

    :try_start_11
    iput-boolean v5, v8, Lh34/mc;->K2:Z
    :try_end_11
    .catch Ljava/util/concurrent/CancellationException; {:try_start_11 .. :try_end_11} :catch_1c
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_1b

    :try_start_12
    iput-wide v13, v8, Lh34/mc;->K3:J

    move/from16 v5, v16

    iput v5, v8, Lh34/mc;->K4:I

    const/4 v5, 0x2

    iput-byte v5, v8, Lh34/mc;->K7:B
    :try_end_12
    .catch Ljava/util/concurrent/CancellationException; {:try_start_12 .. :try_end_12} :catch_1a
    .catch Ljava/lang/Exception; {:try_start_12 .. :try_end_12} :catch_19

    :try_start_13
    new-instance v5, Lf92/h8;
    :try_end_13
    .catch Ljava/util/concurrent/CancellationException; {:try_start_13 .. :try_end_13} :catch_18
    .catch Ljava/lang/Exception; {:try_start_13 .. :try_end_13} :catch_17

    :try_start_14
    invoke-direct {v5, v2, v9, v13, v14}, Lf92/h8;-><init>(Lc72/bf;Lcom/anthropic/claude/filedownload/h;J)V

    invoke-static {v5, v8}, Lp90/b9;->T(Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v5
    :try_end_14
    .catch Ljava/util/concurrent/CancellationException; {:try_start_14 .. :try_end_14} :catch_16
    .catch Ljava/lang/Exception; {:try_start_14 .. :try_end_14} :catch_15

    move-object/from16 v2, v24

    if-eq v5, v2, :cond_f

    :goto_2
    :try_start_15
    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_b

    invoke-interface {v0}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_b

    iput-object v7, v11, Lp70/b7;->CF:Ljava/lang/Object;

    move-object/from16 v2, v19

    const/4 v5, 0x1

    iput-boolean v5, v2, Lp70/b2;->CF:Z

    new-instance v2, Ljava/lang/Integer;

    const/4 v5, 0x2

    invoke-direct {v2, v5}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {v10, v2}, Lc72/bf;->N(Ljava/lang/Integer;)V

    iput-object v7, v8, Lh34/mc;->CF:Lh34/cr;

    iput-object v1, v8, Lh34/mc;->CG:Lc70/pr;

    iput-object v6, v8, Lh34/mc;->CH:Lc70/pk;

    iput-object v4, v8, Lh34/mc;->CJ:Lc70/pt;

    iput-object v15, v8, Lh34/mc;->CK:Lp69/g;

    iput-object v3, v8, Lh34/mc;->CL:Ljava/lang/String;

    iput-object v7, v8, Lh34/mc;->CM:Lp69/b;

    iput-object v7, v8, Lh34/mc;->CN:Lp70/b2;

    iput-object v10, v8, Lh34/mc;->CP:Lc72/bf;

    iput-object v7, v8, Lh34/mc;->JX:Lh24/ch;

    iput-object v12, v8, Lh34/mc;->JZ:Lp70/b7;

    iput-object v11, v8, Lh34/mc;->K0:Lp70/b7;

    iput-object v7, v8, Lh34/mc;->K1:Lc70/ps;

    move/from16 v2, v30

    iput-boolean v2, v8, Lh34/mc;->K2:Z

    iput-wide v13, v8, Lh34/mc;->K3:J

    move/from16 v2, v16

    iput v2, v8, Lh34/mc;->K4:I

    const/4 v2, 0x3

    iput-byte v2, v8, Lh34/mc;->K7:B
    :try_end_15
    .catch Ljava/util/concurrent/CancellationException; {:try_start_15 .. :try_end_15} :catch_14
    .catch Ljava/lang/Exception; {:try_start_15 .. :try_end_15} :catch_13

    :try_start_16
    new-instance v31, Lh34/md;
    :try_end_16
    .catch Ljava/util/concurrent/CancellationException; {:try_start_16 .. :try_end_16} :catch_12
    .catch Ljava/lang/Exception; {:try_start_16 .. :try_end_16} :catch_13

    move-wide/from16 p2, v13

    move-object/from16 p4, v23

    move-object/from16 p5, v10

    :try_start_17
    invoke-direct/range {v31 .. v37}, Lh34/md;-><init>(Lcom/anthropic/claude/filedownload/h;Lh34/cr;JLh24/ch;Lc72/bf;)V
    :try_end_17
    .catch Ljava/util/concurrent/CancellationException; {:try_start_17 .. :try_end_17} :catch_11
    .catch Ljava/lang/Exception; {:try_start_17 .. :try_end_17} :catch_10

    :try_start_18
    new-instance p4, Lh34/cm;

    move-object/from16 v2, p4

    const/16 v5, 0xd

    invoke-direct {v2, v5}, Lh34/cm;-><init>(B)V

    new-instance v16, Lc72/b7;
    :try_end_18
    .catch Ljava/util/concurrent/CancellationException; {:try_start_18 .. :try_end_18} :catch_f
    .catch Ljava/lang/Exception; {:try_start_18 .. :try_end_18} :catch_e

    move-object/from16 v18, v11

    move-object/from16 v20, v0

    move-object/from16 v21, v10

    :try_start_19
    invoke-direct/range {v16 .. v22}, Lc72/b7;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V
    :try_end_19
    .catch Ljava/util/concurrent/CancellationException; {:try_start_19 .. :try_end_19} :catch_b
    .catch Ljava/lang/Exception; {:try_start_19 .. :try_end_19} :catch_d

    move-object/from16 p2, v27

    move-object/from16 p3, v31

    move-object/from16 p5, v16

    :try_start_1a
    invoke-static/range {p2 .. p7}, Lh34/j1;->BF(Lg12/j;Lp69/g;Lp69/g;Lp69/j;Li71/f;Lp58/f;)Ljava/lang/Object;

    move-result-object v5
    :try_end_1a
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1a .. :try_end_1a} :catch_b
    .catch Ljava/lang/Exception; {:try_start_1a .. :try_end_1a} :catch_c

    move-object/from16 v0, v24

    if-eq v5, v0, :cond_f

    :goto_3
    move-object/from16 v29, v5

    :try_start_1b
    check-cast v29, Lc70/ps;
    :try_end_1b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1b .. :try_end_1b} :catch_b
    .catch Ljava/lang/Exception; {:try_start_1b .. :try_end_1b} :catch_a

    goto :goto_5

    :catch_a
    move-exception v5

    goto :goto_4

    :catch_b
    move-exception v16

    goto/16 :goto_8

    :catch_c
    move-exception v5

    goto :goto_4

    :catch_d
    move-exception v5

    goto :goto_4

    :catch_e
    move-exception v5

    goto :goto_4

    :catch_f
    move-exception v16

    goto/16 :goto_8

    :catch_10
    move-exception v5

    goto :goto_4

    :catch_11
    move-exception v16

    goto/16 :goto_8

    :catch_12
    move-exception v16

    goto/16 :goto_8

    :catch_13
    move-exception v5

    goto :goto_4

    :catch_14
    move-exception v16

    goto/16 :goto_8

    :catch_15
    move-exception v5

    goto :goto_4

    :catch_16
    move-exception v16

    goto/16 :goto_8

    :catch_17
    move-exception v5

    goto :goto_4

    :catch_18
    move-exception v16

    goto/16 :goto_8

    :catch_19
    move-exception v5

    goto :goto_4

    :catch_1a
    move-exception v16

    goto/16 :goto_8

    :catch_1b
    move-exception v5

    goto :goto_4

    :catch_1c
    move-exception v16

    goto/16 :goto_8

    :catch_1d
    move-exception v5

    goto :goto_4

    :catch_1e
    move-exception v16

    goto/16 :goto_8

    :catch_1f
    move-exception v5

    goto :goto_4

    :catch_20
    move-exception v16

    goto/16 :goto_8

    :catch_21
    move-exception v5

    goto :goto_4

    :catch_22
    move-exception v16

    goto/16 :goto_8

    :catch_23
    move-exception v5

    goto :goto_4

    :catch_24
    move-exception v16

    goto/16 :goto_8

    :catch_25
    move-exception v5

    goto :goto_4

    :catch_26
    move-exception v16

    goto/16 :goto_8

    :catch_27
    move-exception v5

    goto :goto_4

    :catch_28
    move-exception v16

    goto/16 :goto_8

    :catch_29
    move-exception v5

    goto :goto_4

    :catch_2a
    move-exception v16

    goto/16 :goto_8

    :catch_2b
    move-exception v5

    goto :goto_4

    :catch_2c
    move-exception v16

    goto/16 :goto_8

    :catch_2d
    move-exception v5

    goto :goto_4

    :catch_2e
    move-exception v16

    goto/16 :goto_8

    :goto_4
    invoke-static {v5}, Lcom/anthropic/claude/filedownload/h;->P(Ljava/lang/Exception;)Lc72/c2;

    move-result-object v0

    invoke-virtual {v10, v0}, Lc72/bf;->C(Lc72/c2;)V

    instance-of v0, v5, Lcom/anthropic/claude/filedownload/SharedFileShare$Superseded;

    if-nez v0, :cond_a

    const-string v0, "failed unexpectedly"

    invoke-static {v0, v5}, Lcom/anthropic/claude/filedownload/h;->F(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_a
    sget-object v0, Lh34/bn;->K0:Lh34/bn;

    invoke-static {v0}, Lcom/anthropic/claude/filedownload/h;->H(Lh34/bn;)Lk42/g;

    move-result-object v0

    iput-object v0, v12, Lp70/b7;->CF:Ljava/lang/Object;

    move-object/from16 v29, v28

    :cond_b
    :goto_5
    iget-object v5, v11, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v5, Lh34/m6;

    if-eqz v5, :cond_d

    invoke-virtual {v5}, Lh34/m6;->F()Lc72/bv;

    move-result-object v0

    invoke-virtual {v10, v0}, Lc72/bf;->C(Lc72/c2;)V

    invoke-virtual {v5}, Lh34/m6;->C()Lk42/t;

    move-result-object v19

    if-eqz v19, :cond_c

    new-instance v16, Lk42/q;

    sget-object v18, Lp52/b9;->CF:Lp52/b9;

    const v17, 0x7f142309

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x18

    invoke-direct/range {v16 .. v22}, Lk42/q;-><init>(ILjava/util/List;Lk42/t;ILjava/lang/String;I)V

    goto :goto_6

    :cond_c
    invoke-virtual {v5}, Lh34/m6;->D()Lh34/bn;

    move-result-object v0

    invoke-static {v0}, Lcom/anthropic/claude/filedownload/h;->H(Lh34/bn;)Lk42/g;

    move-result-object v16

    :goto_6
    move-object/from16 v0, v16

    iput-object v0, v12, Lp70/b7;->CF:Ljava/lang/Object;

    :cond_d
    invoke-static/range {v30 .. v30}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    if-nez v30, :cond_e

    const/4 v2, 0x0

    :cond_e
    new-instance v0, Lc70/d3;

    move-object v5, v4

    move-object v4, v3

    move-object v3, v6

    move-object v6, v2

    move-object/from16 v2, v29

    invoke-direct/range {v0 .. v6}, Lc70/d3;-><init>(Lc70/pr;Lc70/ps;Lc70/pk;Ljava/lang/String;Lc70/pt;Ljava/lang/Boolean;)V

    move-object/from16 v1, v25

    invoke-static {v1, v0}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    iget-object v3, v12, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v3, Lk42/t;

    if-eqz v3, :cond_10

    iput-object v7, v8, Lh34/mc;->CF:Lh34/cr;

    iput-object v7, v8, Lh34/mc;->CG:Lc70/pr;

    iput-object v7, v8, Lh34/mc;->CH:Lc70/pk;

    iput-object v7, v8, Lh34/mc;->CJ:Lc70/pt;

    iput-object v7, v8, Lh34/mc;->CK:Lp69/g;

    iput-object v7, v8, Lh34/mc;->CL:Ljava/lang/String;

    iput-object v7, v8, Lh34/mc;->CM:Lp69/b;

    iput-object v7, v8, Lh34/mc;->CN:Lp70/b2;

    iput-object v7, v8, Lh34/mc;->CP:Lc72/bf;

    iput-object v7, v8, Lh34/mc;->JX:Lh24/ch;

    iput-object v7, v8, Lh34/mc;->JZ:Lp70/b7;

    iput-object v7, v8, Lh34/mc;->K0:Lp70/b7;

    iput-object v2, v8, Lh34/mc;->K1:Lc70/ps;

    move/from16 v0, v30

    iput-boolean v0, v8, Lh34/mc;->K2:Z

    iput-wide v13, v8, Lh34/mc;->K3:J

    const/4 v0, 0x4

    iput-byte v0, v8, Lh34/mc;->K7:B

    new-instance v0, Lf33/cb2;

    const/16 v1, 0x1b

    invoke-direct {v0, v9, v8, v1}, Lf33/cb2;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v9, v15, v3, v0}, Lcom/anthropic/claude/filedownload/h;->N(Lp69/g;Lk42/t;Lf33/cb2;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v24

    if-ne v0, v1, :cond_10

    :cond_f
    return-object v24

    :cond_10
    :goto_7
    return-object v29

    :catch_2f
    move-exception v16

    :goto_8
    iget-object v5, v11, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v5, Lh34/m6;

    if-eqz v5, :cond_13

    move-object/from16 v0, v26

    check-cast v0, Lh34/m;

    iget-object v0, v0, Lh34/m;->C:Lk38/x;

    invoke-virtual {v0}, Lk38/x;->G()Z

    move-result v0

    if-eqz v0, :cond_11

    const/4 v5, 0x0

    :cond_11
    if-eqz v5, :cond_13

    invoke-virtual {v5}, Lh34/m6;->F()Lc72/bv;

    move-result-object v0

    invoke-virtual {v10, v0}, Lc72/bf;->C(Lc72/c2;)V

    invoke-static/range {v30 .. v30}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v8

    if-nez v30, :cond_12

    const/4 v8, 0x0

    :cond_12
    new-instance v2, Lc70/d3;

    move-object v5, v6

    move-object v6, v3

    move-object v3, v1

    move-object v7, v4

    move-object/from16 v4, v28

    invoke-direct/range {v2 .. v8}, Lc70/d3;-><init>(Lc70/pr;Lc70/ps;Lc70/pk;Ljava/lang/String;Lc70/pt;Ljava/lang/Boolean;)V

    move-object/from16 v0, v25

    invoke-static {v0, v2}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    :cond_13
    move-object/from16 v0, v26

    invoke-static {v10, v0}, Lh34/j1;->B2(Lc72/bf;Lh34/fz;)V

    throw v16
.end method

.method public final K(Ljava/lang/String;Ljava/lang/String;Lc70/pr;Lc70/pk;Lc70/pt;Lp69/g;Lp69/j;Le32/bt;)Ljava/lang/Enum;
    .locals 9

    move-object v1, p3

    move-object v2, p4

    move-object v7, p1

    move-object/from16 p1, p8

    move-object p3, p6

    move-object/from16 p8, p7

    iget-object v4, p1, Le32/bt;->CH:Ljava/lang/Object;

    iget-byte v3, p1, Le32/bt;->CJ:B

    sget-object p6, Lc70/ps;->CH:Lc70/ps;

    iget-object v8, p0, Lcom/anthropic/claude/filedownload/h;->D:Lc68/b1;

    move-object/from16 p7, v8

    sget-object p4, Lp59/b;->CF:Lp59/b;

    if-eqz v3, :cond_2

    const/4 v0, 0x1

    if-eq v3, v0, :cond_1

    iget-object p2, p1, Le32/bt;->K0:Ljava/lang/Object;

    check-cast p2, Lc70/ps;

    const/4 v0, 0x2

    if-eq v3, v0, :cond_0

    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_5

    :cond_0
    check-cast p2, Ljava/lang/String;

    iget-object v8, p1, Le32/bt;->JZ:Ljava/lang/Object;

    check-cast v8, Lp70/b7;

    iget-object v3, p1, Le32/bt;->CP:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    iget-object v0, p1, Le32/bt;->JX:Ljava/lang/Object;

    move-object p3, v0

    check-cast p3, Lp69/g;

    iget-object v0, p1, Le32/bt;->CN:Ljava/lang/Object;

    move-object p5, v0

    check-cast p5, Lc70/pt;

    iget-object v0, p1, Le32/bt;->CM:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Lc70/pk;

    iget-object v1, p1, Le32/bt;->CL:Ljava/lang/Object;

    check-cast v1, Lc70/pr;

    :try_start_0
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_8
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_2

    :catch_0
    move-exception v4

    goto/16 :goto_3

    :cond_1
    iget-object v8, p1, Le32/bt;->JZ:Ljava/lang/Object;

    check-cast v8, Lp70/b7;

    iget-object v3, p1, Le32/bt;->CP:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    iget-object v0, p1, Le32/bt;->JX:Ljava/lang/Object;

    move-object p3, v0

    check-cast p3, Lp69/g;

    iget-object v0, p1, Le32/bt;->CN:Ljava/lang/Object;

    move-object p5, v0

    check-cast p5, Lc70/pt;

    iget-object v0, p1, Le32/bt;->CM:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Lc70/pk;

    iget-object v1, p1, Le32/bt;->CL:Ljava/lang/Object;

    check-cast v1, Lc70/pr;

    iget-object p2, p1, Le32/bt;->CK:Ljava/lang/Object;

    check-cast p2, Ljava/lang/String;

    iget-object v7, p1, Le32/bt;->CG:Ljava/lang/Object;

    check-cast v7, Ljava/lang/String;

    :try_start_1
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_8
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_0

    :catch_1
    move-exception v4

    goto/16 :goto_3

    :cond_2
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    invoke-static {v7}, Lg25/b4;->C(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    new-instance v0, Lc70/cj;

    move-object v4, p5

    const/4 v5, 0x0

    const/16 v6, 0x10

    invoke-direct/range {v0 .. v6}, Lc70/cj;-><init>(Lc70/pr;Lc70/pk;Ljava/lang/String;Lc70/pt;Ljava/lang/Boolean;I)V

    invoke-static {v8, v0}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    new-instance v8, Lp70/b7;

    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    :try_start_2
    iget-object v5, p0, Lcom/anthropic/claude/filedownload/h;->K:Li71/f;

    new-instance v4, Lh34/j0;

    move-object/from16 v0, p8

    const/4 v6, 0x3

    invoke-direct {v4, v0, v8, v6}, Lh34/j0;-><init>(Lp69/j;Ljava/lang/Object;B)V

    iput-object v7, p1, Le32/bt;->CG:Ljava/lang/Object;

    iput-object p2, p1, Le32/bt;->CK:Ljava/lang/Object;
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_8
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_7

    :try_start_3
    iput-object v1, p1, Le32/bt;->CL:Ljava/lang/Object;
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_8
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_6

    :try_start_4
    iput-object v2, p1, Le32/bt;->CM:Ljava/lang/Object;
    :try_end_4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4 .. :try_end_4} :catch_8
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_5

    :try_start_5
    iput-object p5, p1, Le32/bt;->CN:Ljava/lang/Object;
    :try_end_5
    .catch Ljava/util/concurrent/CancellationException; {:try_start_5 .. :try_end_5} :catch_8
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_4

    :try_start_6
    iput-object p3, p1, Le32/bt;->JX:Ljava/lang/Object;

    iput-object v3, p1, Le32/bt;->CP:Ljava/lang/Object;

    iput-object v8, p1, Le32/bt;->JZ:Ljava/lang/Object;

    const/4 v0, 0x1

    iput-byte v0, p1, Le32/bt;->CJ:B

    invoke-interface {v5, v4, p1}, Li71/f;->C(Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v4
    :try_end_6
    .catch Ljava/util/concurrent/CancellationException; {:try_start_6 .. :try_end_6} :catch_8
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_3

    if-eq v4, p4, :cond_a

    :goto_0
    :try_start_7
    check-cast v4, Lg25/v;

    const/4 v5, 0x0

    if-eqz v4, :cond_3

    iget-object v5, v4, Lg25/v;->B:Ljava/lang/String;
    :try_end_7
    .catch Ljava/util/concurrent/CancellationException; {:try_start_7 .. :try_end_7} :catch_8
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_2

    goto :goto_1

    :catch_2
    move-exception v4

    goto :goto_3

    :cond_3
    :goto_1
    if-eqz v5, :cond_8

    const-string v4, "application/octet-stream"

    if-eqz p2, :cond_5

    :try_start_8
    invoke-virtual {p2, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    const/4 p2, 0x0

    :cond_4
    if-nez p2, :cond_7

    :cond_5
    invoke-static {v5}, Lg65/m;->T(Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lp52/b2;->CF(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_6

    move-object v7, v0

    :cond_6
    invoke-static {v7, v4}, Lg25/bg;->J(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    :cond_7
    const/4 v0, 0x0

    iput-object v0, p1, Le32/bt;->CG:Ljava/lang/Object;

    iput-object v0, p1, Le32/bt;->CK:Ljava/lang/Object;

    iput-object v1, p1, Le32/bt;->CL:Ljava/lang/Object;

    iput-object v2, p1, Le32/bt;->CM:Ljava/lang/Object;

    iput-object p5, p1, Le32/bt;->CN:Ljava/lang/Object;

    iput-object p3, p1, Le32/bt;->JX:Ljava/lang/Object;

    iput-object v3, p1, Le32/bt;->CP:Ljava/lang/Object;

    iput-object v8, p1, Le32/bt;->JZ:Ljava/lang/Object;

    iput-object v0, p1, Le32/bt;->K0:Ljava/lang/Object;

    const/4 v0, 0x2

    iput-byte v0, p1, Le32/bt;->CJ:B

    new-instance v4, Lb7/m;

    const/16 v0, 0x1b

    invoke-direct {v4, v0}, Lb7/m;-><init>(B)V

    new-instance v0, Lf67/x;

    const/16 v6, 0x9

    invoke-direct {v0, p0, p1, v6}, Lf67/x;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v5, p2, v4, v0}, Lcom/anthropic/claude/filedownload/h;->D(Ljava/lang/String;Ljava/lang/String;Lp69/b;Lf67/x;)Ljava/lang/Enum;

    move-result-object v4
    :try_end_8
    .catch Ljava/util/concurrent/CancellationException; {:try_start_8 .. :try_end_8} :catch_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_2

    if-eq v4, p4, :cond_a

    :goto_2
    move-object p2, v4

    :try_start_9
    check-cast p2, Lc70/ps;
    :try_end_9
    .catch Ljava/util/concurrent/CancellationException; {:try_start_9 .. :try_end_9} :catch_8
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_0

    if-nez p2, :cond_9

    :cond_8
    move-object p2, p6

    goto :goto_4

    :catch_3
    move-exception v4

    goto :goto_3

    :catch_4
    move-exception v4

    goto :goto_3

    :catch_5
    move-exception v4

    goto :goto_3

    :catch_6
    move-exception v4

    goto :goto_3

    :catch_7
    move-exception v4

    :goto_3
    const-string v0, "of a staged copy failed"

    invoke-static {v0, v4}, Lcom/anthropic/claude/filedownload/h;->F(Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object v0, Lh34/bn;->K0:Lh34/bn;

    invoke-static {v0}, Lcom/anthropic/claude/filedownload/h;->H(Lh34/bn;)Lk42/g;

    move-result-object v0

    iput-object v0, v8, Lp70/b7;->CF:Ljava/lang/Object;

    move-object p2, p6

    :cond_9
    :goto_4
    new-instance v0, Lc70/d3;

    move-object v4, v3

    move-object v3, v2

    move-object v2, p2

    move-object v5, p5

    const/4 v6, 0x0

    const/16 v7, 0x20

    invoke-direct/range {v0 .. v7}, Lc70/d3;-><init>(Lc70/pr;Lc70/ps;Lc70/pk;Ljava/lang/String;Lc70/pt;Ljava/lang/Boolean;I)V

    move-object/from16 v1, p7

    invoke-static {v1, v0}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    iget-object v3, v8, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v3, Lk42/t;

    if-eqz v3, :cond_b

    iput-object v6, p1, Le32/bt;->CG:Ljava/lang/Object;

    iput-object v6, p1, Le32/bt;->CK:Ljava/lang/Object;

    iput-object v6, p1, Le32/bt;->CL:Ljava/lang/Object;

    iput-object v6, p1, Le32/bt;->CM:Ljava/lang/Object;

    iput-object v6, p1, Le32/bt;->CN:Ljava/lang/Object;

    iput-object v6, p1, Le32/bt;->JX:Ljava/lang/Object;

    iput-object v6, p1, Le32/bt;->CP:Ljava/lang/Object;

    iput-object v6, p1, Le32/bt;->JZ:Ljava/lang/Object;

    iput-object p2, p1, Le32/bt;->K0:Ljava/lang/Object;

    const/4 v0, 0x3

    iput-byte v0, p1, Le32/bt;->CJ:B

    new-instance v0, Lf33/cb2;

    const/16 v1, 0x1b

    invoke-direct {v0, p0, p1, v1}, Lf33/cb2;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, p3, v3, v0}, Lcom/anthropic/claude/filedownload/h;->N(Lp69/g;Lk42/t;Lf33/cb2;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, p4, :cond_b

    :cond_a
    return-object p4

    :cond_b
    :goto_5
    return-object p2

    :catch_8
    move-exception v0

    throw v0
.end method

.method public final L(Ljava/lang/String;Lc70/pr;Lc70/pk;Lc70/pt;Lp69/g;Lp69/g;Ld54/z1;)Ljava/lang/Enum;
    .locals 25

    move-object/from16 v8, p7

    iget-object v4, v8, Ld54/z1;->CH:Ljava/lang/Object;

    iget-byte v0, v8, Ld54/z1;->CJ:B

    sget-object v24, Lc70/ps;->CH:Lc70/ps;

    sget-object v22, Lh34/bn;->K0:Lh34/bn;

    move-object/from16 v9, p0

    iget-object v11, v9, Lcom/anthropic/claude/filedownload/h;->D:Lc68/b1;

    sget-object v23, Lp59/b;->CF:Lp59/b;

    const/4 v7, 0x1

    if-eqz v0, :cond_1

    if-eq v0, v7, :cond_0

    iget-object v2, v8, Ld54/z1;->JX:Ljava/lang/Object;

    check-cast v2, Lc70/ps;

    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_7

    :cond_0
    iget-object v10, v8, Ld54/z1;->CP:Ljava/lang/Object;

    check-cast v10, Lc72/bf;

    iget-object v3, v8, Ld54/z1;->CG:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    iget-object v0, v8, Ld54/z1;->CN:Ljava/lang/Object;

    move-object/from16 p5, v0

    check-cast p5, Lp69/g;

    iget-object v0, v8, Ld54/z1;->CM:Ljava/lang/Object;

    move-object/from16 p4, v0

    check-cast p4, Lc70/pt;

    iget-object v0, v8, Ld54/z1;->CL:Ljava/lang/Object;

    move-object/from16 p3, v0

    check-cast p3, Lc70/pk;

    iget-object v0, v8, Ld54/z1;->CK:Ljava/lang/Object;

    move-object/from16 p2, v0

    check-cast p2, Lc70/pr;

    :try_start_0
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Lcom/anthropic/claude/filedownload/MadeFileBytesFailed; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v4

    goto/16 :goto_1

    :catch_1
    move-exception v0

    goto/16 :goto_3

    :catch_2
    move-exception v0

    goto/16 :goto_8

    :cond_1
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    const/4 v3, 0x0

    if-eqz p3, :cond_2

    invoke-static/range {p1 .. p1}, Lg25/b4;->C(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    :cond_2
    new-instance v0, Lc70/cj;

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move-object/from16 v4, p4

    const/4 v5, 0x0

    const/16 v6, 0x10

    invoke-direct/range {v0 .. v6}, Lc70/cj;-><init>(Lc70/pr;Lc70/pk;Ljava/lang/String;Lc70/pt;Ljava/lang/Boolean;I)V

    invoke-static {v11, v0}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    iget-object v0, v9, Lcom/anthropic/claude/filedownload/h;->M:Lc72/bb;

    invoke-static {v0, v1}, Lh34/j1;->B8(Lc72/bb;Lc70/pr;)Lc72/bf;

    move-result-object v10

    :try_start_1
    iget-object v12, v9, Lcom/anthropic/claude/filedownload/h;->F:Lg12/j;

    new-instance v16, Lf16/bz5;

    move-object/from16 v18, p1

    move-object/from16 v19, p0

    move-object/from16 v20, v10

    move-object/from16 v21, p6

    const/16 v17, 0x14

    invoke-direct/range {v16 .. v21}, Lf16/bz5;-><init>(BLjava/io/Serializable;Ljava/lang/Object;Ljava/lang/Object;Lp69/g;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_14
    .catch Lcom/anthropic/claude/filedownload/MadeFileBytesFailed; {:try_start_1 .. :try_end_1} :catch_13
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_12

    :try_start_2
    new-instance v14, Lh34/cm;

    const/16 v0, 0xc

    invoke-direct {v14, v0}, Lh34/cm;-><init>(B)V

    new-instance v15, Lf92/c5;

    const/16 v0, 0xa

    invoke-direct {v15, v9, v10, v0}, Lf92/c5;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iget-object v4, v9, Lcom/anthropic/claude/filedownload/h;->K:Li71/f;

    iput-object v1, v8, Ld54/z1;->CK:Ljava/lang/Object;

    iput-object v2, v8, Ld54/z1;->CL:Ljava/lang/Object;
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_d
    .catch Lcom/anthropic/claude/filedownload/MadeFileBytesFailed; {:try_start_2 .. :try_end_2} :catch_11
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_10

    move-object/from16 v0, p4

    :try_start_3
    iput-object v0, v8, Ld54/z1;->CM:Ljava/lang/Object;
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_d
    .catch Lcom/anthropic/claude/filedownload/MadeFileBytesFailed; {:try_start_3 .. :try_end_3} :catch_f
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_e

    move-object/from16 v0, p5

    :try_start_4
    iput-object v0, v8, Ld54/z1;->CN:Ljava/lang/Object;

    iput-object v3, v8, Ld54/z1;->CG:Ljava/lang/Object;

    iput-object v10, v8, Ld54/z1;->CP:Ljava/lang/Object;
    :try_end_4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4 .. :try_end_4} :catch_d
    .catch Lcom/anthropic/claude/filedownload/MadeFileBytesFailed; {:try_start_4 .. :try_end_4} :catch_c
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_b

    :try_start_5
    iput-byte v7, v8, Ld54/z1;->CJ:B
    :try_end_5
    .catch Ljava/util/concurrent/CancellationException; {:try_start_5 .. :try_end_5} :catch_a
    .catch Lcom/anthropic/claude/filedownload/MadeFileBytesFailed; {:try_start_5 .. :try_end_5} :catch_9
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_8

    move-object/from16 v13, v16

    move-object/from16 v16, v4

    move-object/from16 v17, p7

    :try_start_6
    invoke-static/range {v12 .. v17}, Lh34/j1;->BF(Lg12/j;Lp69/g;Lp69/g;Lp69/j;Li71/f;Lp58/f;)Ljava/lang/Object;

    move-result-object v4
    :try_end_6
    .catch Ljava/util/concurrent/CancellationException; {:try_start_6 .. :try_end_6} :catch_5
    .catch Lcom/anthropic/claude/filedownload/MadeFileBytesFailed; {:try_start_6 .. :try_end_6} :catch_7
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_6

    move-object/from16 v0, v23

    if-eq v4, v0, :cond_a

    :goto_0
    move-object v2, v4

    :try_start_7
    check-cast v2, Lc70/ps;
    :try_end_7
    .catch Ljava/util/concurrent/CancellationException; {:try_start_7 .. :try_end_7} :catch_5
    .catch Lcom/anthropic/claude/filedownload/MadeFileBytesFailed; {:try_start_7 .. :try_end_7} :catch_4
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_3

    const/4 v10, 0x0

    goto/16 :goto_6

    :catch_3
    move-exception v4

    goto :goto_1

    :catch_4
    move-exception v0

    goto :goto_3

    :catch_5
    move-exception v0

    goto/16 :goto_8

    :catch_6
    move-exception v4

    goto :goto_1

    :catch_7
    move-exception v0

    goto :goto_3

    :catch_8
    move-exception v4

    goto :goto_1

    :catch_9
    move-exception v0

    goto :goto_3

    :catch_a
    move-exception v0

    goto/16 :goto_8

    :catch_b
    move-exception v4

    goto :goto_1

    :catch_c
    move-exception v0

    goto :goto_3

    :catch_d
    move-exception v0

    goto/16 :goto_8

    :catch_e
    move-exception v4

    goto :goto_1

    :catch_f
    move-exception v0

    goto :goto_3

    :catch_10
    move-exception v4

    goto :goto_1

    :catch_11
    move-exception v0

    goto :goto_3

    :catch_12
    move-exception v4

    goto :goto_1

    :catch_13
    move-exception v0

    goto :goto_3

    :catch_14
    move-exception v0

    goto/16 :goto_8

    :goto_1
    invoke-static {v4}, Lcom/anthropic/claude/filedownload/h;->P(Ljava/lang/Exception;)Lc72/c2;

    move-result-object v0

    invoke-virtual {v10, v0}, Lc72/bf;->C(Lc72/c2;)V

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    sget-object v0, Lg59/z;->CG:Lg59/z;

    const-string v1, "File share failed"

    const/16 v2, 0x8

    invoke-static {v4, v1, v0, v2}, Lg59/b1;->L(Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;I)V

    instance-of v0, v4, Ljava/io/IOException;

    if-eqz v0, :cond_3

    invoke-static {v4}, Lh34/j1;->B9(Ljava/lang/Throwable;)Lh34/bn;

    move-result-object v22

    :cond_3
    invoke-static/range {v22 .. v22}, Lcom/anthropic/claude/filedownload/h;->H(Lh34/bn;)Lk42/g;

    move-result-object v10

    :goto_2
    move-object/from16 v2, v24

    goto :goto_6

    :goto_3
    iget-object v0, v0, Lcom/anthropic/claude/filedownload/MadeFileBytesFailed;->CF:Lh34/h5;

    instance-of v1, v0, Lh34/h3;

    if-eqz v1, :cond_4

    check-cast v0, Lh34/h3;

    goto :goto_4

    :cond_4
    const/4 v0, 0x0

    :goto_4
    const/4 v1, 0x0

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Lh34/h3;->B38()I

    move-result v1

    :cond_5
    if-eqz v1, :cond_9

    invoke-static {v1}, Ld2/fn;->X(I)I

    move-result v0

    if-eqz v0, :cond_8

    if-eq v0, v7, :cond_7

    const/4 v1, 0x2

    if-eq v0, v1, :cond_6

    const/4 v1, 0x3

    if-ne v0, v1, :cond_9

    sget-object v22, Lh34/bn;->CJ:Lh34/bn;

    goto :goto_5

    :cond_6
    sget-object v22, Lh34/bn;->CH:Lh34/bn;

    goto :goto_5

    :cond_7
    sget-object v22, Lh34/bn;->CG:Lh34/bn;

    goto :goto_5

    :cond_8
    sget-object v22, Lh34/bn;->CF:Lh34/bn;

    :cond_9
    :goto_5
    invoke-static/range {v22 .. v22}, Lh34/f9;->J(Lh34/bn;)Lc72/bv;

    move-result-object v0

    invoke-virtual {v10, v0}, Lc72/bf;->C(Lc72/c2;)V

    invoke-static/range {v22 .. v22}, Lcom/anthropic/claude/filedownload/h;->H(Lh34/bn;)Lk42/g;

    move-result-object v10

    goto :goto_2

    :goto_6
    new-instance v0, Lc70/d3;

    move-object/from16 v1, p2

    move-object v4, v3

    move-object/from16 v3, p3

    move-object/from16 v5, p4

    const/4 v6, 0x0

    const/16 v7, 0x20

    invoke-direct/range {v0 .. v7}, Lc70/d3;-><init>(Lc70/pr;Lc70/ps;Lc70/pk;Ljava/lang/String;Lc70/pt;Ljava/lang/Boolean;I)V

    invoke-static {v11, v0}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    if-eqz v10, :cond_b

    iput-object v6, v8, Ld54/z1;->CK:Ljava/lang/Object;

    iput-object v6, v8, Ld54/z1;->CL:Ljava/lang/Object;

    iput-object v6, v8, Ld54/z1;->CM:Ljava/lang/Object;

    iput-object v6, v8, Ld54/z1;->CN:Ljava/lang/Object;

    iput-object v6, v8, Ld54/z1;->CG:Ljava/lang/Object;

    iput-object v6, v8, Ld54/z1;->CP:Ljava/lang/Object;

    iput-object v2, v8, Ld54/z1;->JX:Ljava/lang/Object;

    const/4 v0, 0x2

    iput-byte v0, v8, Ld54/z1;->CJ:B

    new-instance v0, Lf33/cb2;

    const/16 v1, 0x1b

    invoke-direct {v0, v9, v8, v1}, Lf33/cb2;-><init>(Ljava/lang/Object;Lp58/f;B)V

    move-object/from16 v1, p5

    invoke-virtual {v9, v1, v10, v0}, Lcom/anthropic/claude/filedownload/h;->N(Lp69/g;Lk42/t;Lf33/cb2;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v23

    if-ne v0, v1, :cond_b

    :cond_a
    return-object v23

    :cond_b
    :goto_7
    return-object v2

    :goto_8
    iget-object v1, v9, Lcom/anthropic/claude/filedownload/h;->B:Lh34/fz;

    invoke-static {v10, v1}, Lh34/j1;->B2(Lc72/bf;Lh34/fz;)V

    throw v0
.end method

.method public final M(Ljava/lang/String;Ld37/dj;Lf67/x;)Ljava/lang/Object;
    .locals 3

    iget-object v0, p3, Lf67/x;->CG:Ljava/lang/Object;

    iget-boolean v1, p3, Lf67/x;->CH:Z

    if-eqz v1, :cond_0

    iget-object p0, p3, Lf67/x;->CL:Ljava/lang/Object;

    check-cast p0, Lq41/l;

    iget-object p1, p3, Lf67/x;->CK:Ljava/lang/Object;

    check-cast p1, Lh34/cp;

    iget-object p2, p3, Lf67/x;->CJ:Ljava/lang/Object;

    check-cast p2, Lh34/cp;

    :try_start_0
    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    :cond_0
    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/filedownload/h;->Q:Ljava/util/concurrent/atomic/AtomicLong;

    const-wide/16 v1, 0x1

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicLong;->getAndAdd(J)J

    move-result-wide v0

    const-string v2, "file-"

    invoke-static {v0, v1, v2}, Le8/l;->R(JLjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object p0, p0, Lcom/anthropic/claude/filedownload/h;->C:Lh34/cq;

    invoke-virtual {p0}, Lh34/cq;->H()Lg25/l;

    move-result-object v1

    const/4 v2, 0x4

    invoke-static {p0, v0, p1, v1, v2}, Lh34/cq;->N(Lh34/cq;Ljava/lang/String;Ljava/lang/String;Lg25/l;I)Lh34/cp;

    move-result-object p1

    :try_start_1
    new-instance p0, Lq41/l;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p3, Lf67/x;->CJ:Ljava/lang/Object;

    iput-object p1, p3, Lf67/x;->CK:Ljava/lang/Object;

    iput-object p0, p3, Lf67/x;->CL:Ljava/lang/Object;

    const/4 v0, 0x1

    iput-boolean v0, p3, Lf67/x;->CH:Z

    invoke-virtual {p2, p3}, Lg51/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    sget-object p2, Lp59/b;->CF:Lp59/b;

    if-ne v0, p2, :cond_1

    return-object p2

    :cond_1
    move-object p2, p1

    :goto_0
    :try_start_2
    check-cast v0, [B

    array-length p3, v0

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1, p3}, Lq41/l;->write([BII)V

    new-instance p3, Lh34/cm;

    const/16 v0, 0xe

    invoke-direct {p3, v0}, Lh34/cm;-><init>(B)V

    invoke-static {p1, p0, p3}, Lh34/cp;->V(Lh34/cp;Lq41/n;Lp69/g;)Li22/t;

    move-result-object p0

    instance-of p1, p0, Li22/r;

    if-nez p1, :cond_2

    new-instance p0, Lh34/m9;

    invoke-virtual {p2}, Lh34/cp;->N()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p2, p1}, Lh34/m9;-><init>(Lh34/cp;Ljava/lang/String;)V

    return-object p0

    :cond_2
    check-cast p0, Li22/r;

    invoke-virtual {p0}, Li22/r;->B38()Ljava/io/IOException;

    move-result-object p0

    throw p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :catchall_1
    move-exception p0

    move-object p2, p1

    :goto_1
    invoke-virtual {p2}, Lh34/cp;->F()V

    throw p0
.end method

.method public final N(Lp69/g;Lk42/t;Lf33/cb2;)Ljava/lang/Object;
    .locals 4

    iget-object v0, p3, Lf33/cb2;->CH:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p3, Lf33/cb2;->CJ:Z

    sget-object v3, Lp51/b2;->B:Lp51/b2;

    if-eqz v0, :cond_0

    iget-object p2, p3, Lf33/cb2;->CG:Ljava/lang/Object;

    check-cast p2, Lk42/t;

    iget-object p1, p3, Lf33/cb2;->CK:Ljava/lang/Object;

    check-cast p1, Lp69/g;

    goto :goto_0

    :cond_0
    iput-object p1, p3, Lf33/cb2;->CK:Ljava/lang/Object;

    iput-object p2, p3, Lf33/cb2;->CG:Ljava/lang/Object;

    const/4 v0, 0x1

    iput-boolean v0, p3, Lf33/cb2;->CJ:Z

    iget-object v0, p0, Lcom/anthropic/claude/filedownload/h;->B:Lh34/fz;

    check-cast v0, Lh34/m;

    iget-object v0, v0, Lh34/m;->C:Lk38/x;

    new-instance v1, Lk07/dh;

    const/4 v2, 0x6

    invoke-direct {v1, v0, p3, v2}, Lk07/dh;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v0, v1}, Lk38/x;->D(Lk07/dh;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-eq v0, v1, :cond_1

    move-object v0, v3

    :cond_1
    if-ne v0, v1, :cond_2

    return-object v1

    :cond_2
    :goto_0
    invoke-interface {p1, p2}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v3
.end method

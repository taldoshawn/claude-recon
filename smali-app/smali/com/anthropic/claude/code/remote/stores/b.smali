.class public final Lcom/anthropic/claude/code/remote/stores/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lf34/b3;


# instance fields
.field public final B:Lj10/fh;

.field public final B0:Lh9/cj;

.field public final B1:Lh9/cj;

.field public final B2:Lh9/cj;

.field public final B3:Lh9/cj;

.field public final B4:Lh9/cj;

.field public final B5:Lh9/cj;

.field public final B6:Lh9/cj;

.field public final B7:Lh9/cj;

.field public final B8:Lh9/b3;

.field public final B9:Lh9/cj;

.field public BB:I

.field public BC:I

.field public BD:Ljava/util/Map;

.field public final BF:Lh9/cj;

.field public BG:Ljava/util/Map;

.field public final BH:Lh9/cf;

.field public final BJ:Lh9/cj;

.field public BK:Lp90/cx;

.field public final BL:Lh9/b3;

.field public final BM:Lh9/cj;

.field public final BN:Lh9/cj;

.field public final BP:Ljava/util/LinkedHashSet;

.field public final BQ:Lh9/cj;

.field public BR:Le98/bn;

.field public final BS:Ljava/util/LinkedHashSet;

.field public BT:Lp90/bf;

.field public BV:I

.field public final BW:Lh9/cf;

.field public BX:Ljava/lang/String;

.field public BZ:Ljava/lang/String;

.field public final C:Lj10/nl;

.field public C0:Lp90/bf;

.field public final C1:Lh9/cj;

.field public C2:Lp90/bf;

.field public C3:Z

.field public C4:Lp90/bf;

.field public C5:Z

.field public C6:Z

.field public C7:Z

.field public final C8:Lh9/cj;

.field public C9:Z

.field public final CB:Lf34/rf;

.field public CC:I

.field public CD:I

.field public CF:I

.field public final CG:Lh9/cf;

.field public CH:Lp90/bf;

.field public final CJ:Lh9/cj;

.field public final CK:Lh9/cj;

.field public final CL:Ljava/util/LinkedHashSet;

.field public final D:Lf34/dd;

.field public final F:Lg12/j;

.field public final G:Lc68/b1;

.field public final H:Lf16/b11;

.field public final J:Lg36/r;

.field public final K:Lg12/z;

.field public final L:Lf16/fz;

.field public final M:Lg62/c;

.field public final N:Lf16/b11;

.field public final P:Lh9/cj;

.field public final Q:Lh9/cj;

.field public final R:Lh9/cj;

.field public final S:Lh9/cj;

.field public final T:Lh9/cj;

.field public final V:Lh9/cj;

.field public final W:Lh9/cj;

.field public final X:Lh9/cj;

.field public final Z:Lh9/cj;


# direct methods
.method public constructor <init>(Lj10/fh;Lj10/nl;Lf34/dd;Lg12/j;Lc68/b1;Lf16/b11;Lg36/r;Lg12/z;Lf16/fz;Lg62/c;Lf16/b11;)V
    .locals 4

    iget-object v2, p3, Lf34/dd;->B:Li58/q;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/stores/b;->B:Lj10/fh;

    iput-object p2, p0, Lcom/anthropic/claude/code/remote/stores/b;->C:Lj10/nl;

    iput-object p3, p0, Lcom/anthropic/claude/code/remote/stores/b;->D:Lf34/dd;

    iput-object p4, p0, Lcom/anthropic/claude/code/remote/stores/b;->F:Lg12/j;

    iput-object p5, p0, Lcom/anthropic/claude/code/remote/stores/b;->G:Lc68/b1;

    iput-object p6, p0, Lcom/anthropic/claude/code/remote/stores/b;->H:Lf16/b11;

    iput-object p7, p0, Lcom/anthropic/claude/code/remote/stores/b;->J:Lg36/r;

    iput-object p8, p0, Lcom/anthropic/claude/code/remote/stores/b;->K:Lg12/z;

    iput-object p9, p0, Lcom/anthropic/claude/code/remote/stores/b;->L:Lf16/fz;

    iput-object p10, p0, Lcom/anthropic/claude/code/remote/stores/b;->M:Lg62/c;

    iput-object p11, p0, Lcom/anthropic/claude/code/remote/stores/b;->N:Lf16/b11;

    sget-object v3, Lp52/b9;->CF:Lp52/b9;

    invoke-static {v3}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->P:Lh9/cj;

    invoke-static {v3}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->Q:Lh9/cj;

    const/4 p4, 0x0

    invoke-static {p4}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->R:Lh9/cj;

    invoke-static {v3}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->S:Lh9/cj;

    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {p1}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->T:Lh9/cj;

    invoke-static {p1}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->V:Lh9/cj;

    invoke-static {p1}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->W:Lh9/cj;

    invoke-static {p1}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->X:Lh9/cj;

    invoke-static {p1}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->Z:Lh9/cj;

    invoke-static {p1}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B0:Lh9/cj;

    invoke-static {p4}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B1:Lh9/cj;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B2:Lh9/cj;

    invoke-virtual {p3}, Lf34/dd;->L()Lf34/sv;

    move-result-object p3

    invoke-static {p3}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B3:Lh9/cj;

    iget-object v0, v2, Li58/q;->B:Landroid/content/SharedPreferences;

    const-string v1, "default_session_target_id"

    invoke-interface {v0, v1, p4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B2()Lf34/sv;

    move-result-object v1

    if-eqz v1, :cond_0

    const/4 v0, 0x0

    :cond_0
    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B4:Lh9/cj;

    sget-object p2, Lp52/bc_;->CF:Lp52/bc_;

    invoke-static {p2}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B5:Lh9/cj;

    sget-object v3, Lp52/bb;->CF:Lp52/bb;

    invoke-static {v3}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B6:Lh9/cj;

    invoke-static {v3}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B7:Lh9/cj;

    sget-object v0, Lh9/bs;->CL:Lh9/bs;

    new-instance v1, Lf20/dn;

    const/4 p3, 0x3

    invoke-direct {v1, p0, p3}, Lf20/dn;-><init>(Lcom/anthropic/claude/code/remote/stores/b;B)V

    sget-object p3, Lh9/dl;->B:Lf75/q;

    new-instance p3, Lh9/b3;

    invoke-direct {p3, v0, v1}, Lh9/b3;-><init>(Lh9/dk;Lp69/b;)V

    iput-object p3, p0, Lcom/anthropic/claude/code/remote/stores/b;->B8:Lh9/b3;

    invoke-static {p4}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B9:Lh9/cj;

    iput-object v3, p0, Lcom/anthropic/claude/code/remote/stores/b;->BD:Ljava/util/Map;

    invoke-static {p2}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BF:Lh9/cj;

    iput-object v3, p0, Lcom/anthropic/claude/code/remote/stores/b;->BG:Ljava/util/Map;

    iget-object v0, v2, Li58/q;->B:Landroid/content/SharedPreferences;

    const-string v1, "default_session_target_changes"

    invoke-interface {v0, v1, p4}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    new-instance v1, Lh9/cf;

    invoke-direct {v1, v0}, Lh9/cf;-><init>(I)V

    iput-object v1, p0, Lcom/anthropic/claude/code/remote/stores/b;->BH:Lh9/cf;

    invoke-static {v3}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BJ:Lh9/cj;

    new-instance v0, Lf20/dn;

    const/4 v1, 0x4

    invoke-direct {v0, p0, v1}, Lf20/dn;-><init>(Lcom/anthropic/claude/code/remote/stores/b;B)V

    invoke-static {v0}, Lh9/dl;->C(Lp69/b;)Lh9/b3;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BL:Lh9/b3;

    const-string v0, "auto_environment_chosen"

    iget-object v1, v2, Li58/q;->B:Landroid/content/SharedPreferences;

    invoke-static {v1, v0, p4}, Ld54/ss;->D(Landroid/content/SharedPreferences;Ljava/lang/String;Z)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BM:Lh9/cj;

    invoke-static {v3}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BN:Lh9/cj;

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BP:Ljava/util/LinkedHashSet;

    invoke-static {v3}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BQ:Lh9/cj;

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BS:Ljava/util/LinkedHashSet;

    new-instance v0, Lh9/cf;

    invoke-direct {v0, p4}, Lh9/cf;-><init>(I)V

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BW:Lh9/cf;

    invoke-static {p4}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->C1:Lh9/cj;

    invoke-static {p1}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->C8:Lh9/cj;

    new-instance v0, Lf34/rf;

    invoke-direct {v0, p4}, Lf34/rf;-><init>(B)V

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->CB:Lf34/rf;

    new-instance v0, Lh9/cf;

    invoke-direct {v0, p4}, Lh9/cf;-><init>(I)V

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->CG:Lh9/cf;

    invoke-static {v3}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->CJ:Lh9/cj;

    invoke-static {p2}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->CK:Lh9/cj;

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->CL:Ljava/util/LinkedHashSet;

    return-void
.end method

.method public static D8(Lp69/g;Lp69/g;Lf33/cj0;)Ljava/lang/Object;
    .locals 4

    iget-object v3, p2, Lf33/cj0;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p2, Lf33/cj0;->CH:Z

    if-eqz v0, :cond_0

    iget-object p0, p2, Lf33/cj0;->CJ:Ljava/lang/Object;

    check-cast p0, Lp70/n;

    check-cast p0, Lp69/g;

    goto :goto_0

    :cond_0
    invoke-static {}, Lf34/h1;->L()J

    move-result-wide v0

    new-instance v2, Lf19/l6;

    const/4 v3, 0x7

    invoke-direct {v2, p1, v3}, Lf19/l6;-><init>(Lp69/g;B)V

    move-object v3, p0

    check-cast v3, Lp70/n;

    iput-object v3, p2, Lf33/cj0;->CJ:Ljava/lang/Object;

    const/4 v3, 0x1

    iput-boolean v3, p2, Lf33/cj0;->CH:Z

    invoke-static {v0, v1, v2, p2}, Lp90/b9;->C2(JLp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    if-nez v3, :cond_2

    new-instance v0, Lcom/anthropic/claude/code/remote/stores/LoadTimeoutException;

    invoke-static {}, Lf34/h1;->L()J

    move-result-wide v1

    invoke-direct {v0, v1, v2}, Lcom/anthropic/claude/code/remote/stores/LoadTimeoutException;-><init>(J)V

    invoke-interface {p0, v0}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v0, 0x0

    return-object v0

    :cond_2
    return-object v3
.end method


# virtual methods
.method public final B(Lf34/gm;)Ljava/lang/Object;
    .locals 19

    .line 1
    sget-object v12, Lg31/j;->CG:Lg31/j;

    .line 2
    .line 3
    move-object/from16 v8, p1

    .line 4
    .line 5
    iget-object v6, v8, Lf34/gm;->CK:Ljava/lang/Object;

    .line 6
    .line 7
    sget-object v11, Lp59/b;->CF:Lp59/b;

    .line 8
    .line 9
    invoke-static {v6}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 10
    .line 11
    .line 12
    iget-byte v5, v8, Lf34/gm;->CL:B

    .line 13
    .line 14
    move-object/from16 v10, p0

    .line 15
    .line 16
    const/4 v14, 0x0

    .line 17
    if-eqz v5, :cond_2

    .line 18
    .line 19
    const/4 v0, 0x1

    .line 20
    if-eq v5, v0, :cond_1

    .line 21
    .line 22
    const/4 v0, 0x2

    .line 23
    if-eq v5, v0, :cond_0

    .line 24
    .line 25
    iget v4, v8, Lf34/gm;->CH:I

    .line 26
    .line 27
    iget v3, v8, Lf34/gm;->CG:I

    .line 28
    .line 29
    const/4 v0, 0x3

    .line 30
    if-eq v5, v0, :cond_e

    .line 31
    .line 32
    const/4 v0, 0x4

    .line 33
    if-eq v5, v0, :cond_f

    .line 34
    .line 35
    goto/16 :goto_5

    .line 36
    .line 37
    :cond_0
    iget v7, v8, Lf34/gm;->CJ:I

    .line 38
    .line 39
    iget v4, v8, Lf34/gm;->CH:I

    .line 40
    .line 41
    iget v3, v8, Lf34/gm;->CG:I

    .line 42
    .line 43
    iget-object v9, v8, Lf34/gm;->JX:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast v9, Lj18/tl;

    .line 46
    .line 47
    iget-object v0, v8, Lf34/gm;->CP:Ljava/lang/Object;

    .line 48
    .line 49
    move-object/from16 v17, v0

    .line 50
    .line 51
    check-cast v17, Ljava/util/Iterator;

    .line 52
    .line 53
    iget-object v0, v8, Lf34/gm;->CN:Ljava/lang/Object;

    .line 54
    .line 55
    move-object/from16 v16, v0

    .line 56
    .line 57
    check-cast v16, Ljava/util/List;

    .line 58
    .line 59
    iget-object v5, v8, Lf34/gm;->CM:Ljava/lang/Object;

    .line 60
    .line 61
    check-cast v5, Lp70/b7;

    .line 62
    .line 63
    goto :goto_3

    .line 64
    :cond_1
    iget v4, v8, Lf34/gm;->CH:I

    .line 65
    .line 66
    iget v3, v8, Lf34/gm;->CG:I

    .line 67
    .line 68
    iget-object v5, v8, Lf34/gm;->CM:Ljava/lang/Object;

    .line 69
    .line 70
    check-cast v5, Lp70/b7;

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_2
    new-instance v5, Lp70/b7;

    .line 74
    .line 75
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 76
    .line 77
    .line 78
    const/4 v0, 0x0

    .line 79
    const/4 v3, 0x0

    .line 80
    :goto_0
    add-int/lit8 v4, v0, 0x1

    .line 81
    .line 82
    const/16 v1, 0x32

    .line 83
    .line 84
    if-ge v0, v1, :cond_d

    .line 85
    .line 86
    iget-object v0, v10, Lcom/anthropic/claude/code/remote/stores/b;->F:Lg12/j;

    .line 87
    .line 88
    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    .line 89
    .line 90
    .line 91
    move-result-object v7

    .line 92
    new-instance v6, Lf33/qc;

    .line 93
    .line 94
    const/16 v0, 0xe

    .line 95
    .line 96
    invoke-direct {v6, v10, v5, v0}, Lf33/qc;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 97
    .line 98
    .line 99
    iput-object v5, v8, Lf34/gm;->CM:Ljava/lang/Object;

    .line 100
    .line 101
    iput-object v14, v8, Lf34/gm;->CN:Ljava/lang/Object;

    .line 102
    .line 103
    iput-object v14, v8, Lf34/gm;->CP:Ljava/lang/Object;

    .line 104
    .line 105
    iput-object v14, v8, Lf34/gm;->JX:Ljava/lang/Object;

    .line 106
    .line 107
    iput v3, v8, Lf34/gm;->CG:I

    .line 108
    .line 109
    iput v4, v8, Lf34/gm;->CH:I

    .line 110
    .line 111
    const/4 v0, 0x1

    .line 112
    iput-byte v0, v8, Lf34/gm;->CL:B

    .line 113
    .line 114
    invoke-static {v7, v6, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    .line 115
    .line 116
    .line 117
    move-result-object v6

    .line 118
    if-eq v6, v11, :cond_10

    .line 119
    .line 120
    :goto_1
    move-object/from16 v16, v6

    .line 121
    .line 122
    check-cast v16, Ljava/util/List;

    .line 123
    .line 124
    invoke-interface/range {v16 .. v16}, Ljava/util/List;->isEmpty()Z

    .line 125
    .line 126
    .line 127
    move-result v0

    .line 128
    if-nez v0, :cond_d

    .line 129
    .line 130
    invoke-interface/range {v16 .. v16}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 131
    .line 132
    .line 133
    move-result-object v17

    .line 134
    const/4 v7, 0x0

    .line 135
    :cond_3
    :goto_2
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    .line 136
    .line 137
    .line 138
    move-result v0

    .line 139
    if-eqz v0, :cond_b

    .line 140
    .line 141
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 142
    .line 143
    .line 144
    move-result-object v9

    .line 145
    check-cast v9, Lj18/tl;

    .line 146
    .line 147
    iget-object v0, v10, Lcom/anthropic/claude/code/remote/stores/b;->F:Lg12/j;

    .line 148
    .line 149
    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    .line 150
    .line 151
    .line 152
    move-result-object v13

    .line 153
    new-instance v6, Lf34/fw;

    .line 154
    .line 155
    const/4 v0, 0x1

    .line 156
    invoke-direct {v6, v10, v9, v0}, Lf34/fw;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 157
    .line 158
    .line 159
    iput-object v5, v8, Lf34/gm;->CM:Ljava/lang/Object;

    .line 160
    .line 161
    move-object/from16 v0, v16

    .line 162
    .line 163
    iput-object v0, v8, Lf34/gm;->CN:Ljava/lang/Object;

    .line 164
    .line 165
    move-object/from16 v0, v17

    .line 166
    .line 167
    iput-object v0, v8, Lf34/gm;->CP:Ljava/lang/Object;

    .line 168
    .line 169
    iput-object v9, v8, Lf34/gm;->JX:Ljava/lang/Object;

    .line 170
    .line 171
    iput v3, v8, Lf34/gm;->CG:I

    .line 172
    .line 173
    iput v4, v8, Lf34/gm;->CH:I

    .line 174
    .line 175
    iput v7, v8, Lf34/gm;->CJ:I

    .line 176
    .line 177
    const/4 v0, 0x2

    .line 178
    iput-byte v0, v8, Lf34/gm;->CL:B

    .line 179
    .line 180
    invoke-static {v13, v6, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v6

    .line 184
    if-eq v6, v11, :cond_10

    .line 185
    .line 186
    :goto_3
    check-cast v6, Ld27/g;

    .line 187
    .line 188
    invoke-static {v6}, Lc70/wq;->R(Ld27/g;)I

    .line 189
    .line 190
    .line 191
    move-result v0

    .line 192
    const/4 v1, -0x1

    .line 193
    if-eq v0, v1, :cond_a

    .line 194
    .line 195
    if-eqz v0, :cond_9

    .line 196
    .line 197
    const-string v15, "archiveAllEnvironments: "

    .line 198
    .line 199
    const-string v18, "Claude"

    .line 200
    .line 201
    const/4 v1, 0x1

    .line 202
    if-eq v0, v1, :cond_4

    .line 203
    .line 204
    add-int/2addr v7, v1

    .line 205
    sget-object v13, Lg31/l;->B:Lc48/m;

    .line 206
    .line 207
    if-eqz v13, :cond_3

    .line 208
    .line 209
    invoke-virtual {v13, v12}, Lc48/m;->H(Lg31/k;)Z

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    if-eqz v0, :cond_3

    .line 214
    .line 215
    invoke-virtual {v9}, Lj18/tl;->RW()Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    new-instance v1, Ljava/lang/StringBuilder;

    .line 220
    .line 221
    invoke-direct {v1, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    const-string v0, " threw: "

    .line 228
    .line 229
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 230
    .line 231
    .line 232
    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 233
    .line 234
    .line 235
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    move-object/from16 v1, v18

    .line 240
    .line 241
    invoke-virtual {v13, v12, v1, v0}, Lc48/m;->J(Lg31/k;Ljava/lang/String;Ljava/lang/String;)V

    .line 242
    .line 243
    .line 244
    goto :goto_2

    .line 245
    :cond_4
    check-cast v6, Ld27/b;

    .line 246
    .line 247
    iget v0, v6, Ld27/b;->CF:I

    .line 248
    .line 249
    const/16 v1, 0x1f4

    .line 250
    .line 251
    if-ge v0, v1, :cond_5

    .line 252
    .line 253
    const/16 v1, 0x1ad

    .line 254
    .line 255
    if-eq v0, v1, :cond_5

    .line 256
    .line 257
    const/16 v1, 0x198

    .line 258
    .line 259
    if-eq v0, v1, :cond_5

    .line 260
    .line 261
    const/16 v1, 0x1a9

    .line 262
    .line 263
    const/4 v2, 0x0

    .line 264
    if-ne v0, v1, :cond_6

    .line 265
    .line 266
    :cond_5
    const/4 v2, 0x1

    .line 267
    :cond_6
    if-eqz v2, :cond_7

    .line 268
    .line 269
    add-int/lit8 v7, v7, 0x1

    .line 270
    .line 271
    :cond_7
    sget-object v13, Lg31/l;->B:Lc48/m;

    .line 272
    .line 273
    if-eqz v13, :cond_3

    .line 274
    .line 275
    invoke-virtual {v13, v12}, Lc48/m;->H(Lg31/k;)Z

    .line 276
    .line 277
    .line 278
    move-result v0

    .line 279
    if-eqz v0, :cond_3

    .line 280
    .line 281
    invoke-virtual {v9}, Lj18/tl;->RW()Ljava/lang/String;

    .line 282
    .line 283
    .line 284
    move-result-object v9

    .line 285
    iget v1, v6, Ld27/b;->CF:I

    .line 286
    .line 287
    if-eqz v2, :cond_8

    .line 288
    .line 289
    const-string v6, "transient"

    .line 290
    .line 291
    goto :goto_4

    .line 292
    :cond_8
    const-string v6, "permanent"

    .line 293
    .line 294
    :goto_4
    const-string v0, " failed ("

    .line 295
    .line 296
    const-string v2, ", "

    .line 297
    .line 298
    invoke-static {v1, v15, v9, v0, v2}, Lj7/b;->X(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 299
    .line 300
    .line 301
    move-result-object v0

    .line 302
    const-string v1, ")"

    .line 303
    .line 304
    invoke-static {v0, v6, v1}, Ld54/ss;->P(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 305
    .line 306
    .line 307
    move-result-object v0

    .line 308
    move-object/from16 v1, v18

    .line 309
    .line 310
    invoke-virtual {v13, v12, v1, v0}, Lc48/m;->J(Lg31/k;Ljava/lang/String;Ljava/lang/String;)V

    .line 311
    .line 312
    .line 313
    goto/16 :goto_2

    .line 314
    .line 315
    :cond_9
    add-int/lit8 v0, v3, 0x1

    .line 316
    .line 317
    invoke-static {v3}, Lm90/l2;->B(I)Ljava/lang/Integer;

    .line 318
    .line 319
    .line 320
    move v3, v0

    .line 321
    goto/16 :goto_2

    .line 322
    .line 323
    :cond_a
    invoke-static {}, Lo80/k;->X()V

    .line 324
    .line 325
    .line 326
    return-object v14

    .line 327
    :cond_b
    if-nez v7, :cond_c

    .line 328
    .line 329
    invoke-static/range {v16 .. v16}, Lp52/b2;->CC(Ljava/util/List;)Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v0

    .line 333
    check-cast v0, Lj18/tl;

    .line 334
    .line 335
    invoke-virtual {v0}, Lj18/tl;->RW()Ljava/lang/String;

    .line 336
    .line 337
    .line 338
    move-result-object v0

    .line 339
    iput-object v0, v5, Lp70/b7;->CF:Ljava/lang/Object;

    .line 340
    .line 341
    :cond_c
    move v0, v4

    .line 342
    goto/16 :goto_0

    .line 343
    .line 344
    :cond_d
    iget-object v5, v10, Lcom/anthropic/claude/code/remote/stores/b;->C2:Lp90/bf;

    .line 345
    .line 346
    if-eqz v5, :cond_e

    .line 347
    .line 348
    iput-object v14, v8, Lf34/gm;->CM:Ljava/lang/Object;

    .line 349
    .line 350
    iput-object v14, v8, Lf34/gm;->CN:Ljava/lang/Object;

    .line 351
    .line 352
    iput-object v14, v8, Lf34/gm;->CP:Ljava/lang/Object;

    .line 353
    .line 354
    iput-object v14, v8, Lf34/gm;->JX:Ljava/lang/Object;

    .line 355
    .line 356
    iput v3, v8, Lf34/gm;->CG:I

    .line 357
    .line 358
    iput v4, v8, Lf34/gm;->CH:I

    .line 359
    .line 360
    const/4 v0, 0x3

    .line 361
    iput-byte v0, v8, Lf34/gm;->CL:B

    .line 362
    .line 363
    invoke-virtual {v5, v8}, Lp90/cm;->C6(Lp58/f;)Ljava/lang/Object;

    .line 364
    .line 365
    .line 366
    move-result-object v0

    .line 367
    if-eq v0, v11, :cond_10

    .line 368
    .line 369
    :cond_e
    iget-object v5, v10, Lcom/anthropic/claude/code/remote/stores/b;->C4:Lp90/bf;

    .line 370
    .line 371
    if-eqz v5, :cond_f

    .line 372
    .line 373
    iput-object v14, v8, Lf34/gm;->CM:Ljava/lang/Object;

    .line 374
    .line 375
    iput-object v14, v8, Lf34/gm;->CN:Ljava/lang/Object;

    .line 376
    .line 377
    iput-object v14, v8, Lf34/gm;->CP:Ljava/lang/Object;

    .line 378
    .line 379
    iput-object v14, v8, Lf34/gm;->JX:Ljava/lang/Object;

    .line 380
    .line 381
    iput v3, v8, Lf34/gm;->CG:I

    .line 382
    .line 383
    iput v4, v8, Lf34/gm;->CH:I

    .line 384
    .line 385
    const/4 v0, 0x4

    .line 386
    iput-byte v0, v8, Lf34/gm;->CL:B

    .line 387
    .line 388
    invoke-virtual {v5, v8}, Lp90/cm;->C6(Lp58/f;)Ljava/lang/Object;

    .line 389
    .line 390
    .line 391
    move-result-object v0

    .line 392
    if-eq v0, v11, :cond_10

    .line 393
    .line 394
    :cond_f
    invoke-virtual {v10, v14}, Lcom/anthropic/claude/code/remote/stores/b;->DF(Lf34/sv;)V

    .line 395
    .line 396
    .line 397
    invoke-virtual {v10, v14}, Lcom/anthropic/claude/code/remote/stores/b;->DH(Z)V

    .line 398
    .line 399
    .line 400
    sget-object v5, Lp52/bb;->CF:Lp52/bb;

    .line 401
    .line 402
    iget-object v0, v10, Lcom/anthropic/claude/code/remote/stores/b;->B6:Lh9/cj;

    .line 403
    .line 404
    invoke-virtual {v0, v5}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    .line 405
    .line 406
    .line 407
    sget-object v0, Lp52/bc_;->CF:Lp52/bc_;

    .line 408
    .line 409
    iget-object v1, v10, Lcom/anthropic/claude/code/remote/stores/b;->BF:Lh9/cj;

    .line 410
    .line 411
    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    .line 412
    .line 413
    .line 414
    iget-object v0, v10, Lcom/anthropic/claude/code/remote/stores/b;->B7:Lh9/cj;

    .line 415
    .line 416
    invoke-virtual {v0, v5}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    .line 417
    .line 418
    .line 419
    iget-object v0, v10, Lcom/anthropic/claude/code/remote/stores/b;->B9:Lh9/cj;

    .line 420
    .line 421
    invoke-virtual {v0, v14}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    .line 422
    .line 423
    .line 424
    iput-object v14, v8, Lf34/gm;->CM:Ljava/lang/Object;

    .line 425
    .line 426
    iput-object v14, v8, Lf34/gm;->CN:Ljava/lang/Object;

    .line 427
    .line 428
    iput-object v14, v8, Lf34/gm;->CP:Ljava/lang/Object;

    .line 429
    .line 430
    iput-object v14, v8, Lf34/gm;->JX:Ljava/lang/Object;

    .line 431
    .line 432
    iput v3, v8, Lf34/gm;->CG:I

    .line 433
    .line 434
    iput v4, v8, Lf34/gm;->CH:I

    .line 435
    .line 436
    const/4 v0, 0x5

    .line 437
    iput-byte v0, v8, Lf34/gm;->CL:B

    .line 438
    .line 439
    const/4 v0, 0x1

    .line 440
    invoke-virtual {v10, v0, v8}, Lcom/anthropic/claude/code/remote/stores/b;->C0(ZLp58/f;)Ljava/lang/Object;

    .line 441
    .line 442
    .line 443
    move-result-object v0

    .line 444
    if-ne v0, v11, :cond_11

    .line 445
    .line 446
    :cond_10
    return-object v11

    .line 447
    :cond_11
    :goto_5
    new-instance v0, Ljava/lang/Integer;

    .line 448
    .line 449
    invoke-direct {v0, v3}, Ljava/lang/Integer;-><init>(I)V

    .line 450
    .line 451
    .line 452
    return-object v0
.end method

.method public final B0()Lj18/tl;
    .locals 4

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->R:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lf34/gl;

    if-nez v3, :cond_0

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B6()Ljava/util/List;

    move-result-object p0

    invoke-static {p0}, Lj18/tn;->B(Ljava/util/List;)Lj18/tl;

    move-result-object v0

    return-object v0

    :cond_0
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B6()Ljava/util/List;

    move-result-object p0

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v0, v2

    check-cast v0, Lj18/tl;

    invoke-virtual {v0}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3}, Lf34/gl;->B39()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_2
    check-cast v2, Lj18/tl;

    return-object v2
.end method

.method public final B1()Z
    .locals 1

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->Z()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->H:Lf16/b11;

    invoke-virtual {p0}, Lf16/b11;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final B2()Lf34/sv;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B3:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf34/sv;

    return-object v0
.end method

.method public final B3()Z
    .locals 2

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BC()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BS()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->C1:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->L:Lf16/fz;

    invoke-virtual {p0}, Lf16/fz;->BC()Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final B4()Ljava/util/Map;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B7:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    return-object v0
.end method

.method public final B5(Ljava/lang/String;ZLd71/l;)Ljava/lang/Object;
    .locals 8

    sget-object v0, Lg31/j;->CG:Lg31/j;

    const-string v1, "getEnvironment("

    iget-object v2, p3, Ld71/l;->CH:Ljava/lang/Object;

    sget-object v3, Lp59/b;->CF:Lp59/b;

    iget-boolean v4, p3, Ld71/l;->CJ:Z

    const-string v5, "Claude"

    const/4 v6, 0x0

    if-eqz v4, :cond_0

    iget-boolean p2, p3, Ld71/l;->CG:Z

    iget-object p0, p3, Ld71/l;->CK:Ljava/lang/Object;

    move-object p1, p0

    check-cast p1, Ljava/lang/String;

    :try_start_0
    invoke-static {v2}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p0

    goto :goto_2

    :cond_0
    invoke-static {v2}, Lp51/j;->F(Ljava/lang/Object;)V

    :try_start_1
    iget-object v2, p0, Lcom/anthropic/claude/code/remote/stores/b;->F:Lg12/j;

    invoke-interface {v2}, Lg12/j;->C()Lp90/b4;

    move-result-object v2

    new-instance v4, Lf34/gp;

    const/4 v7, 0x5

    invoke-direct {v4, p0, p1, v7}, Lf34/gp;-><init>(Lcom/anthropic/claude/code/remote/stores/b;Ljava/lang/String;B)V

    iput-object p1, p3, Ld71/l;->CK:Ljava/lang/Object;

    iput-boolean p2, p3, Ld71/l;->CG:Z

    const/4 p0, 0x1

    iput-boolean p0, p3, Ld71/l;->CJ:Z

    invoke-static {v2, v4, p3}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v3, :cond_1

    return-object v3

    :cond_1
    :goto_0
    check-cast v2, Ld27/g;

    invoke-static {v2}, Lc68/p;->B2(Ld27/g;)I

    move-result p0

    const/4 p3, -0x1

    if-eq p0, p3, :cond_5

    if-eqz p0, :cond_2

    sget-object p0, Lg31/l;->B:Lc48/m;

    if-eqz p0, :cond_6

    invoke-virtual {p0, v0}, Lc48/m;->H(Lg31/k;)Z

    move-result p2

    if-eqz p2, :cond_6

    check-cast v2, Ld27/d;

    invoke-static {v2}, Lc68/c4;->C(Ld27/d;)Ljava/lang/String;

    move-result-object p2

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ") failed: "

    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p0, v0, v5, p2}, Lc48/m;->J(Lg31/k;Ljava/lang/String;Ljava/lang/String;)V

    return-object v6

    :cond_2
    check-cast v2, Ld27/f;

    iget-object p0, v2, Ld27/f;->CG:Ljava/lang/Object;

    move-object p3, p0

    check-cast p3, Lj18/tl;

    if-nez p2, :cond_4

    invoke-virtual {p3}, Lj18/tl;->B42()Lj18/tm;

    move-result-object p2

    sget-object p3, Lj18/tm;->CG:Lj18/tm;

    if-eq p2, p3, :cond_3

    goto :goto_1

    :cond_3
    move-object p0, v6

    :cond_4
    :goto_1
    check-cast p0, Lj18/tl;

    return-object p0

    :cond_5
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    throw p0
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    :goto_2
    sget-object p2, Lg31/l;->B:Lc48/m;

    if-eqz p2, :cond_6

    invoke-virtual {p2, v0}, Lc48/m;->H(Lg31/k;)Z

    move-result p3

    if-eqz p3, :cond_6

    invoke-static {p0}, Lf07/bb;->BN(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    const-string p3, "Failed to fetch environment: "

    const-string v1, ": "

    invoke-static {p3, p1, v1, p0}, Lj7/b;->V(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p2, v0, v5, p0}, Lc48/m;->J(Lg31/k;Ljava/lang/String;Ljava/lang/String;)V

    :cond_6
    return-object v6

    :catch_1
    move-exception p0

    throw p0
.end method

.method public final B6()Ljava/util/List;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->Q:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    return-object v0
.end method

.method public final B7()Ljava/lang/Throwable;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B1:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Throwable;

    return-object v0
.end method

.method public final B8()Lf34/st;
    .locals 2

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BK()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lp52/b2;->C3(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lj18/cj9;

    if-eqz v1, :cond_4

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BW:Lh9/cf;

    invoke-virtual {v0}, Lh9/cf;->N()I

    move-result v0

    if-lez v0, :cond_2

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BS()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B6()Ljava/util/List;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_3

    :cond_0
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/tl;

    invoke-static {v0}, Lj18/tn;->M(Lj18/tl;)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_2
    const/4 v1, 0x0

    :cond_3
    if-eqz v1, :cond_4

    new-instance v0, Lf34/st;

    invoke-direct {v0, v1}, Lf34/st;-><init>(Lj18/cj9;)V

    return-object v0

    :cond_4
    const/4 v0, 0x0

    return-object v0
.end method

.method public final B9()Z
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->W:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final BB()Z
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->Z:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final BC()Z
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B0:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final BD()Z
    .locals 2

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BV()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BP()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BL()Lf34/rd;

    move-result-object p0

    sget-object v0, Lf34/r5;->CH:Lf34/r5;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lf34/r6;->CH:Lf34/r6;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lf34/rc;->CH:Lf34/rc;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    instance-of v0, p0, Lf34/rb;

    if-nez v0, :cond_0

    invoke-interface {p0}, Lf34/rd;->M()Lf34/sv;

    move-result-object v0

    instance-of v1, v0, Lf34/ss;

    if-eqz v1, :cond_1

    check-cast v0, Lf34/ss;

    invoke-virtual {v0}, Lf34/ss;->B38()Lj18/tl;

    move-result-object v0

    invoke-static {v0}, Lj18/tn;->H(Lj18/tl;)Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public final BF()I
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BW:Lh9/cf;

    invoke-virtual {p0}, Lh9/cf;->N()I

    move-result v0

    return v0
.end method

.method public final BG()Ljava/util/List;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->P:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    return-object v0
.end method

.method public final BH()Z
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->H:Lf16/b11;

    invoke-virtual {v0}, Lf16/b11;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->R:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf34/gl;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lf34/gl;->B38()Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public final BJ()Lf34/sv;
    .locals 6

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BD()Z

    move-result v0

    if-nez v0, :cond_c

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BL()Lf34/rd;

    move-result-object v0

    invoke-interface {v0}, Lf34/rd;->M()Lf34/sv;

    move-result-object v2

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BP()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BV()Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    const/4 v2, 0x0

    :cond_1
    instance-of v0, v2, Lf34/st;

    nop

    if-eqz v0, :cond_2

    return-object v2

    :cond_2
    if-nez v2, :cond_3

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B2()Lf34/sv;

    move-result-object v2

    :cond_3
    invoke-static {v2}, Lf34/rj;->G(Lf34/sv;)Lj18/tl;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_6

    :cond_4
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B0()Lj18/tl;

    move-result-object v0

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B2()Lf34/sv;

    move-result-object v1

    if-eqz v1, :cond_5

    const/4 v0, 0x0

    :cond_5
    const/4 v3, 0x0

    if-eqz v0, :cond_6

    invoke-virtual {v0}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v3

    :cond_6
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B6()Ljava/util/List;

    move-result-object v0

    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_7
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lj18/tl;

    invoke-static {v1}, Lj18/tn;->H(Lj18/tl;)Z

    move-result v1

    if-eqz v1, :cond_7

    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_8
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v5

    const/4 v4, 0x0

    :cond_9
    const/4 v2, 0x0

    if-ge v4, v5, :cond_a

    invoke-virtual {p0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    add-int/lit8 v4, v4, 0x1

    move-object v0, v2

    check-cast v0, Lj18/tl;

    invoke-virtual {v0}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9

    :cond_a
    check-cast v2, Lj18/tl;

    if-nez v2, :cond_b

    invoke-static {p0}, Lp52/b2;->C3(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lj18/tl;

    :cond_b
    if-eqz v2, :cond_c

    new-instance v0, Lf34/ss;

    invoke-direct {v0, v2}, Lf34/ss;-><init>(Lj18/tl;)V

    return-object v0

    :cond_c
    const/4 v0, 0x0

    return-object v0
.end method

.method public final BK()Ljava/util/List;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->S:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    return-object v0
.end method

.method public final BL()Lf34/rd;
    .locals 4

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B6()Ljava/util/List;

    move-result-object v0

    new-instance v1, Lf20/dn;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, Lf20/dn;-><init>(Lcom/anthropic/claude/code/remote/stores/b;B)V

    new-instance v2, Lf20/dn;

    const/4 v3, 0x2

    invoke-direct {v2, p0, v3}, Lf20/dn;-><init>(Lcom/anthropic/claude/code/remote/stores/b;B)V

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->CB:Lf34/rf;

    invoke-virtual {p0, v0, v1, v2}, Lf34/rf;->L(Ljava/util/List;Lf20/dn;Lf20/dn;)Lf34/rd;

    move-result-object v0

    return-object v0
.end method

.method public final BM()Ljava/util/ArrayList;
    .locals 3

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BG()Ljava/util/List;

    move-result-object v0

    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lj18/tl;

    invoke-virtual {v1}, Lj18/tl;->B40()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-object p0
.end method

.method public final BN(Lj18/tl;)Z
    .locals 4

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->L:Lf16/fz;

    iget-object v0, v0, Lf16/fz;->B:Lg21/k;

    sget-object v1, Lf16/cw;->C:Lf16/cw;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lf16/cw;->CC()Lg21/n;

    move-result-object v1

    invoke-static {v0, v1}, Lg21/p;->N(Lg21/r;Lg21/n;)Z

    move-result v0

    const/4 v2, 0x0

    const/4 v3, 0x0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BF:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Set;

    invoke-virtual {p1}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B4()Ljava/util/Map;

    move-result-object p0

    invoke-virtual {p1}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-nez v0, :cond_0

    sget-object v0, Lp52/b9;->CF:Lp52/b9;

    :cond_0
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_3

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/d59;

    invoke-static {v0}, Lf20/bl;->C4(Lj18/d59;)Z

    move-result v0

    if-eqz v0, :cond_1

    add-int/lit8 v3, v3, 0x1

    if-gez v3, :cond_1

    invoke-static {}, Lp52/v;->B2()V

    throw v2

    :cond_2
    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B6:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    invoke-virtual {p1}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v3

    :cond_3
    invoke-static {p1}, Lj18/tn;->G(Lj18/tl;)I

    move-result v0

    if-lt v3, v0, :cond_4

    const/4 v0, 0x1

    return v0

    :cond_4
    return v2
.end method

.method public final BP()Z
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BM:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BC()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BS()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B6()Ljava/util/List;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_3

    :cond_0
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/tl;

    invoke-static {v0}, Lj18/tn;->H(Lj18/tl;)Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_2
    const/4 v0, 0x1

    return v0

    :cond_3
    const/4 v0, 0x0

    return v0
.end method

.method public final BQ()Z
    .locals 3

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B2()Lf34/sv;

    move-result-object v0

    instance-of v1, v0, Lf34/st;

    if-eqz v1, :cond_0

    check-cast v0, Lf34/st;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_4

    invoke-virtual {v0}, Lf34/st;->B38()Lj18/cj9;

    move-result-object v2

    if-eqz v2, :cond_4

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->CG:Lh9/cf;

    invoke-virtual {v0}, Lh9/cf;->N()I

    move-result v0

    if-lez v0, :cond_4

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BK()Ljava/util/List;

    move-result-object p0

    if-eqz p0, :cond_1

    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_3

    :cond_1
    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/cj9;

    invoke-virtual {v0}, Lj18/cj9;->B38()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2}, Lj18/cj9;->B38()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_1

    :cond_3
    const/4 v0, 0x1

    return v0

    :cond_4
    :goto_1
    const/4 v0, 0x0

    return v0
.end method

.method public final BR()Z
    .locals 3

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->L:Lf16/fz;

    invoke-virtual {v0}, Lf16/fz;->BC()Z

    move-result v2

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->C1:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->CB:Lf34/rf;

    invoke-virtual {p0, v2}, Lcom/anthropic/claude/code/remote/stores/b;->F(Z)Z

    move-result v1

    invoke-virtual {v0, v1}, Lf34/rf;->D(Z)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BL()Lf34/rd;

    move-result-object p0

    sget-object v0, Lf34/r6;->CH:Lf34/r6;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final BS()Z
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B2:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final BT()Z
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->T:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

.method public final BV()Z
    .locals 2

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B2()Lf34/sv;

    move-result-object v0

    instance-of v1, v0, Lf34/ss;

    if-eqz v1, :cond_0

    check-cast v0, Lf34/ss;

    invoke-virtual {v0}, Lf34/ss;->B38()Lj18/tl;

    move-result-object v0

    invoke-static {v0}, Lj18/tn;->H(Lj18/tl;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final BW(Lj18/tl;)V
    .locals 3

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BG()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_2

    :cond_0
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/tl;

    invoke-virtual {v0}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    :cond_2
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BG()Ljava/util/List;

    move-result-object v0

    invoke-static {v0, p1}, Lp52/b2;->D0(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/anthropic/claude/code/remote/stores/b;->D4(Ljava/util/ArrayList;)V

    return-void
.end method

.method public final BX(Ljava/lang/String;)Lf34/sv;
    .locals 3

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B6()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v0, v1

    check-cast v0, Lj18/tl;

    invoke-virtual {v0}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    :cond_1
    check-cast v1, Lj18/tl;

    if-eqz v1, :cond_2

    new-instance v0, Lf34/ss;

    invoke-direct {v0, v1}, Lf34/ss;-><init>(Lj18/tl;)V

    return-object v0

    :cond_2
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BK()Ljava/util/List;

    move-result-object p0

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v0, v1

    check-cast v0, Lj18/cj9;

    invoke-virtual {v0}, Lj18/cj9;->B38()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    :cond_4
    check-cast v1, Lj18/cj9;

    if-eqz v1, :cond_5

    new-instance v0, Lf34/st;

    invoke-direct {v0, v1}, Lf34/st;-><init>(Lj18/cj9;)V

    return-object v0

    :cond_5
    const/4 v0, 0x0

    return-object v0
.end method

.method public final BZ(ZLd37/hj;)Ljava/lang/Object;
    .locals 5

    iget-object v0, p2, Ld37/hj;->CH:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p2, Ld37/hj;->CJ:B

    sget-object v4, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    iget-boolean p1, p2, Ld37/hj;->CG:Z

    if-eq v0, v1, :cond_1

    goto :goto_0

    :cond_0
    if-eqz p1, :cond_1

    iget-boolean v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->C3:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->C2:Lp90/bf;

    if-eqz v0, :cond_1

    iput-boolean p1, p2, Ld37/hj;->CG:Z

    iput-byte v1, p2, Ld37/hj;->CJ:B

    invoke-virtual {v0, p2}, Lp90/cm;->V(Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v4, :cond_5

    :cond_1
    iget-object v3, p0, Lcom/anthropic/claude/code/remote/stores/b;->C2:Lp90/bf;

    if-nez v3, :cond_4

    invoke-virtual {p0, v1}, Lcom/anthropic/claude/code/remote/stores/b;->D5(Z)V

    if-nez p1, :cond_2

    iget-boolean v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->C6:Z

    if-nez v0, :cond_3

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->C4:Lp90/bf;

    if-nez v0, :cond_3

    :cond_2
    const/4 v1, 0x0

    :cond_3
    iput-boolean v1, p0, Lcom/anthropic/claude/code/remote/stores/b;->C3:Z

    new-instance v0, Ld37/j0;

    const/16 v1, 0xc

    invoke-direct {v0, p0, p1, v1}, Ld37/j0;-><init>(Ljava/lang/Object;ZB)V

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/stores/b;->K:Lg12/z;

    const/4 v2, 0x0

    const/4 v3, 0x3

    invoke-static {v1, v2, v2, v0, v3}, Lp90/b9;->M(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/bf;

    move-result-object v3

    iput-object v3, p0, Lcom/anthropic/claude/code/remote/stores/b;->C2:Lp90/bf;

    new-instance v0, Lf34/gf;

    invoke-direct {v0, p0, v3, v2}, Lf34/gf;-><init>(Lcom/anthropic/claude/code/remote/stores/b;Lp90/bf;B)V

    invoke-virtual {v3, v0}, Lp90/cm;->BM(Lp69/g;)Lp90/bp;

    :cond_4
    iput-boolean p1, p2, Ld37/hj;->CG:Z

    const/4 v0, 0x2

    iput-byte v0, p2, Ld37/hj;->CJ:B

    invoke-virtual {v3, p2}, Lp90/cm;->V(Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_6

    :cond_5
    return-object v4

    :cond_6
    :goto_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public final C(Ljava/lang/String;Lf34/gn;)Ljava/lang/Object;
    .locals 6

    iget-object v3, p2, Lf34/gn;->CH:Ljava/lang/Object;

    sget-object v4, Lp59/b;->CF:Lp59/b;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p2, Lf34/gn;->CK:Z

    const/4 v5, 0x0

    if-eqz v0, :cond_0

    iget-object p1, p2, Lf34/gn;->CG:Ljava/lang/String;

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->F:Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    new-instance v1, Lf34/gp;

    invoke-direct {v1, p0, p1, v5}, Lf34/gp;-><init>(Lcom/anthropic/claude/code/remote/stores/b;Ljava/lang/String;B)V

    iput-object p1, p2, Lf34/gn;->CG:Ljava/lang/String;

    const/4 v2, 0x1

    iput-boolean v2, p2, Lf34/gn;->CK:Z

    invoke-static {v0, v1, p2}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v4, :cond_1

    return-object v4

    :cond_1
    :goto_0
    check-cast v3, Ld27/g;

    invoke-static {v3}, Lc68/p;->B2(Ld27/g;)I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_c

    if-eqz v0, :cond_3

    sget-object v5, Lg31/j;->CG:Lg31/j;

    sget-object v4, Lg31/l;->B:Lc48/m;

    if-eqz v4, :cond_2

    invoke-virtual {v4, v5}, Lc48/m;->H(Lg31/k;)Z

    move-result v0

    if-eqz v0, :cond_2

    move-object v0, v3

    check-cast v0, Ld27/d;

    invoke-static {v0}, Lc68/c4;->C(Ld27/d;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "archiveCloudEnvironment("

    const-string v2, ") failed: "

    invoke-static {v1, p1, v2, v0}, Lj7/b;->V(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "Claude"

    invoke-virtual {v4, v5, v1, v0}, Lc48/m;->J(Lg31/k;Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    new-instance v0, Lf34/j;

    check-cast v3, Ld27/d;

    invoke-static {v3}, Lf34/w;->F(Ld27/d;)Lf34/b2;

    move-result-object v1

    invoke-direct {v0, v1}, Lf34/j;-><init>(Lf34/b2;)V

    return-object v0

    :cond_3
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->CK:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Set;

    invoke-static {v0, p1}, Lp52/bs;->B9(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    move-result-object v0

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/stores/b;->CK:Lh9/cj;

    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BG()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_4
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_5

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Lj18/tl;

    invoke-virtual {v0}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    :cond_5
    check-cast v3, Lj18/tl;

    if-eqz v3, :cond_6

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->CJ:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    invoke-virtual {v3}, Lj18/tl;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1, v0}, Ld37/b5;->T(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/stores/b;->CJ:Lh9/cj;

    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    :cond_6
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BG()Ljava/util/List;

    move-result-object v0

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_7
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lj18/tl;

    invoke-virtual {v1}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_8
    invoke-virtual {p0, p2}, Lcom/anthropic/claude/code/remote/stores/b;->D4(Ljava/util/ArrayList;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B2()Lf34/sv;

    move-result-object v0

    instance-of v1, v0, Lf34/ss;

    if-eqz v1, :cond_9

    check-cast v0, Lf34/ss;

    goto :goto_2

    :cond_9
    const/4 v0, 0x0

    :goto_2
    const/4 v1, 0x0

    if-eqz v0, :cond_a

    invoke-virtual {v0}, Lf34/ss;->B38()Lj18/tl;

    move-result-object v0

    if-eqz v0, :cond_a

    invoke-virtual {v0}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v1

    :cond_a
    invoke-static {v1, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_b

    invoke-virtual {p0, v5}, Lcom/anthropic/claude/code/remote/stores/b;->DF(Lf34/sv;)V

    :cond_b
    sget-object v0, Lf34/h;->CH:Lf34/h;

    return-object v0

    :cond_c
    invoke-static {}, Lo80/k;->X()V

    return-object v5
.end method

.method public final C0(ZLp58/f;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Ld37/hj;

    const/4 v1, 0x6

    invoke-direct {v0, p0, p2, v1}, Ld37/hj;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, p1, v0}, Lcom/anthropic/claude/code/remote/stores/b;->BZ(ZLd37/hj;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final C1(Ljava/lang/String;Lf34/gn;)Ljava/lang/Object;
    .locals 8

    sget-object v0, Lf34/jf;->CH:Lf34/jf;

    const-string v1, "loadCloudEnvironmentForEdit("

    iget-object v2, p2, Lf34/gn;->CH:Ljava/lang/Object;

    sget-object v3, Lp59/b;->CF:Lp59/b;

    iget-boolean v4, p2, Lf34/gn;->CK:Z

    const/4 v5, 0x1

    const/4 v6, 0x0

    if-eqz v4, :cond_0

    iget-object p1, p2, Lf34/gn;->CG:Ljava/lang/String;

    :try_start_0
    invoke-static {v2}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    move-object p0, v0

    goto/16 :goto_3

    :cond_0
    invoke-static {v2}, Lp51/j;->F(Ljava/lang/Object;)V

    :try_start_1
    iget-object v2, p0, Lcom/anthropic/claude/code/remote/stores/b;->F:Lg12/j;

    invoke-interface {v2}, Lg12/j;->C()Lp90/b4;

    move-result-object v2

    new-instance v4, Lf34/gp;

    const/4 v7, 0x6

    invoke-direct {v4, p0, p1, v7}, Lf34/gp;-><init>(Lcom/anthropic/claude/code/remote/stores/b;Ljava/lang/String;B)V

    iput-object p1, p2, Lf34/gn;->CG:Ljava/lang/String;

    iput-boolean v5, p2, Lf34/gn;->CK:Z

    invoke-static {v2, v4, p2}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v3, :cond_1

    return-object v3

    :cond_1
    :goto_0
    check-cast v2, Ld27/g;

    invoke-static {v2}, Lc68/p;->B2(Ld27/g;)I

    move-result p0

    const/4 p2, -0x1

    if-eq p0, p2, :cond_8

    if-eqz p0, :cond_4

    sget-object p0, Lg31/j;->CG:Lg31/j;

    sget-object p2, Lg31/l;->B:Lc48/m;

    if-eqz p2, :cond_2

    invoke-virtual {p2, p0}, Lc48/m;->H(Lg31/k;)Z

    move-result v3

    if-eqz v3, :cond_2

    const-string v3, "Claude"

    move-object v4, v2

    check-cast v4, Ld27/d;

    invoke-static {v4}, Lc68/c4;->C(Ld27/d;)Ljava/lang/String;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ") failed: "

    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p0, v3, p1}, Lc48/m;->J(Lg31/k;Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    move-object p0, v2

    check-cast p0, Ld27/d;

    invoke-static {p0}, Ld27/n;->S(Ld27/d;)Z

    move-result p0

    if-eqz p0, :cond_3

    goto :goto_2

    :cond_3
    new-instance p0, Lf34/jc;

    check-cast v2, Ld27/d;

    invoke-static {v2}, Lf34/w;->F(Ld27/d;)Lf34/b2;

    move-result-object p1

    invoke-direct {p0, p1}, Lf34/jc;-><init>(Lf34/b2;)V

    return-object p0

    :cond_4
    check-cast v2, Ld27/f;

    iget-object p0, v2, Ld27/f;->CG:Ljava/lang/Object;

    check-cast p0, Lj18/tl;

    invoke-virtual {p0}, Lj18/tl;->B41()Lj18/t5;

    move-result-object p1

    instance-of p2, p1, Lj18/t5$b;

    if-eqz p2, :cond_5

    check-cast p1, Lj18/t5$b;

    move-object v3, p1

    goto :goto_1

    :cond_5
    move-object v3, v6

    :goto_1
    if-eqz v3, :cond_7

    invoke-virtual {p0}, Lj18/tl;->DK()Z

    move-result p1

    if-eqz p1, :cond_7

    invoke-virtual {p0}, Lj18/tl;->B42()Lj18/tm;

    move-result-object p1

    sget-object p2, Lj18/tm;->CG:Lj18/tm;

    if-ne p1, p2, :cond_6

    goto :goto_2

    :cond_6
    new-instance p1, Lf34/jd;

    new-instance v0, Lf34/g2;

    invoke-virtual {p0}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0}, Lj18/tl;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0}, Lj18/tl;->B43()Z

    move-result v4

    invoke-virtual {p0}, Lj18/tl;->B39()Z

    move-result p0

    xor-int/2addr v5, p0

    invoke-direct/range {v0 .. v5}, Lf34/g2;-><init>(Ljava/lang/String;Ljava/lang/String;Lj18/t5$b;ZZ)V

    invoke-direct {p1, v0}, Lf34/jd;-><init>(Lf34/g2;)V

    return-object p1

    :cond_7
    :goto_2
    return-object v0

    :cond_8
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    throw p0
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    :goto_3
    sget-object p1, Lg59/b1;->B:Lg59/b1;

    const-string p1, "loadCloudEnvironmentForEdit threw"

    const/16 p2, 0xc

    invoke-static {p0, p1, v6, p2}, Lg59/b1;->L(Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;I)V

    new-instance p0, Lf34/jc;

    sget-object p1, Lf34/b1;->CH:Lf34/b1;

    invoke-direct {p0, p1}, Lf34/jc;-><init>(Lf34/b2;)V

    return-object p0

    :catch_1
    move-exception v0

    move-object p0, v0

    throw p0
.end method

.method public final C2(Ljava/util/Set;Ld54/bp4;)Ljava/lang/Object;
    .locals 13

    iget-object v3, p2, Ld54/bp4;->CH:Ljava/lang/Object;

    sget-object v5, Lp59/b;->CF:Lp59/b;

    iget-boolean v0, p2, Ld54/bp4;->CJ:Z

    const/4 v2, 0x0

    const/4 v11, 0x1

    if-eqz v0, :cond_0

    iget v4, p2, Ld54/bp4;->CG:I

    iget-object p1, p2, Ld54/bp4;->CK:Ljava/lang/Object;

    check-cast p1, Ljava/util/Set;

    check-cast p1, Ljava/util/Set;

    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v5

    goto/16 :goto_a

    :cond_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BB:I

    add-int/lit8 v4, v0, 0x1

    iput v4, p0, Lcom/anthropic/claude/code/remote/stores/b;->BB:I

    :try_start_1
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->F:Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v6

    new-instance v3, Lf16/js;

    const/4 v0, 0x7

    invoke-direct {v3, p0, v0}, Lf16/js;-><init>(Lcom/anthropic/claude/code/remote/stores/b;B)V

    move-object v0, p1

    check-cast v0, Ljava/util/Set;

    iput-object v0, p2, Ld54/bp4;->CK:Ljava/lang/Object;

    iput v4, p2, Ld54/bp4;->CG:I

    iput-boolean v11, p2, Ld54/bp4;->CJ:Z

    invoke-static {v6, v3, p2}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v3
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    if-ne v3, v5, :cond_1

    return-object v5

    :cond_1
    :goto_0
    :try_start_2
    check-cast v3, Ld27/g;

    instance-of v0, v3, Ld27/f;

    if-eqz v0, :cond_1b

    check-cast v3, Ld27/f;

    iget-object v0, v3, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v0, Lj18/dg2;

    invoke-virtual {v0}, Lj18/dg2;->B38()Ljava/util/List;

    move-result-object v0

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_2
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v0, v5

    check-cast v0, Lj18/d59;

    iget-object v6, p0, Lcom/anthropic/claude/code/remote/stores/b;->BD:Ljava/util/Map;

    invoke-virtual {v0}, Lj18/d59;->M4()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Lk32/f5;

    invoke-direct {v1, v0}, Lk32/f5;-><init>(Ljava/lang/String;)V

    invoke-interface {v6, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v1

    :cond_3
    if-ge v1, v4, :cond_2

    invoke-virtual {p2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_4
    new-instance v5, Ljava/util/LinkedHashMap;

    invoke-direct {v5}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result v9

    const/4 v6, 0x0

    :goto_2
    if-ge v6, v9, :cond_6

    invoke-virtual {p2, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    add-int/2addr v6, v11

    move-object v0, v7

    check-cast v0, Lj18/d59;

    invoke-virtual {v0}, Lj18/d59;->RW()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_5

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v5, v8, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_5
    check-cast v3, Ljava/util/List;

    invoke-interface {v3, v7}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_6
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BW:Lh9/cf;

    invoke-virtual {v0}, Lh9/cf;->N()I

    move-result v0

    if-lez v0, :cond_9

    iget v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BC:I

    if-le v4, v0, :cond_9

    new-instance v6, Ljava/util/LinkedHashMap;

    invoke-direct {v6}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result v10

    const/4 v7, 0x0

    :goto_3
    if-ge v7, v10, :cond_8

    invoke-virtual {p2, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    add-int/2addr v7, v11

    move-object v0, v8

    check-cast v0, Lj18/d59;

    invoke-static {v0}, Lf34/h1;->K(Lj18/d59;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v6, v9}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_7

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v6, v9, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_7
    check-cast v3, Ljava/util/List;

    invoke-interface {v3, v8}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_8
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B9:Lh9/cj;

    invoke-virtual {v0, v6}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    iput v4, p0, Lcom/anthropic/claude/code/remote/stores/b;->BC:I

    :cond_9
    new-instance v3, Ljava/util/LinkedHashMap;

    invoke-direct {v3}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-virtual {v5}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_a
    :goto_4
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_b

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map$Entry;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-interface {p1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v3, v0, v1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_4

    :cond_b
    check-cast p1, Ljava/lang/Iterable;

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_c
    :goto_5
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_e

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v0, v6

    check-cast v0, Ljava/lang/String;

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/stores/b;->BG:Ljava/util/Map;

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    const/4 v1, 0x0

    if-eqz v0, :cond_d

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v1

    :cond_d
    if-ge v1, v4, :cond_c

    invoke-virtual {p2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_e
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B4()Ljava/util/Map;

    move-result-object v8

    new-instance v6, Ljava/util/LinkedHashMap;

    const/16 v10, 0xa

    invoke-static {p2, v10}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-static {v0}, Lp52/bl;->B7(I)I

    move-result v0

    const/16 v12, 0x10

    if-ge v0, v12, :cond_f

    move v0, v12

    :cond_f
    invoke-direct {v6, v0}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result v9

    const/4 v5, 0x0

    :goto_6
    if-ge v5, v9, :cond_11

    invoke-virtual {p2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    add-int/2addr v5, v11

    move-object v0, v7

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v3, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-nez v0, :cond_10

    sget-object v0, Lp52/b9;->CF:Lp52/b9;

    :cond_10
    invoke-interface {v6, v7, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_6

    :cond_11
    invoke-static {v8, v6}, Lp52/bk;->BJ(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v0

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/stores/b;->B7:Lh9/cj;

    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B6:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/util/Map;

    new-instance v6, Ljava/util/LinkedHashMap;

    invoke-static {p2, v10}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-static {v0}, Lp52/bl;->B7(I)I

    move-result v0

    if-ge v0, v12, :cond_12

    move v0, v12

    :cond_12
    invoke-direct {v6, v0}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result v9

    const/4 v5, 0x0

    :goto_7
    if-ge v5, v9, :cond_14

    invoke-virtual {p2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    add-int/2addr v5, v11

    move-object v0, v8

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v3, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    const/4 v1, 0x0

    if-eqz v0, :cond_13

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    :cond_13
    new-instance v0, Ljava/lang/Integer;

    invoke-direct {v0, v1}, Ljava/lang/Integer;-><init>(I)V

    invoke-interface {v6, v8, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_7

    :cond_14
    invoke-static {v7, v6}, Lp52/bk;->BJ(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v0

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/stores/b;->B6:Lh9/cj;

    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    iget-object v7, p0, Lcom/anthropic/claude/code/remote/stores/b;->BG:Ljava/util/Map;

    new-instance v5, Ljava/util/LinkedHashMap;

    invoke-static {p2, v10}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-static {v0}, Lp52/bl;->B7(I)I

    move-result v0

    if-ge v0, v12, :cond_15

    move v0, v12

    :cond_15
    invoke-direct {v5, v0}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result v8

    const/4 v3, 0x0

    :goto_8
    if-ge v3, v8, :cond_16

    invoke-virtual {p2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    add-int/2addr v3, v11

    move-object v0, v6

    check-cast v0, Ljava/lang/String;

    new-instance v0, Ljava/lang/Integer;

    invoke-direct {v0, v4}, Ljava/lang/Integer;-><init>(I)V

    invoke-interface {v5, v6, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_8

    :cond_16
    invoke-static {v7, v5}, Lp52/bk;->BJ(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BG:Ljava/util/Map;

    invoke-virtual {p0, v11}, Lcom/anthropic/claude/code/remote/stores/b;->CZ(Z)V

    iput-boolean v11, p0, Lcom/anthropic/claude/code/remote/stores/b;->C9:Z

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BF:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Set;

    invoke-static {p2}, Lp52/b2;->DZ(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v3, v0}, Lp52/bs;->B6(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v8

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result v9

    const/4 v3, 0x0

    :cond_17
    :goto_9
    if-ge v3, v9, :cond_1a

    invoke-virtual {p2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    add-int/2addr v3, v11

    move-object v10, v6

    check-cast v10, Ljava/lang/String;

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B6()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_18

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_17

    :cond_18
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_19
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_17

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lj18/tl;

    invoke-virtual {v5}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v10}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_19

    invoke-static {v5}, Lj18/tn;->L(Lj18/tl;)Z

    move-result v0

    if-eqz v0, :cond_19

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_9

    :cond_1a
    invoke-static {v8, v4}, Lp52/bs;->B8(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    move-result-object v0

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BF:Lh9/cj;

    invoke-virtual {p0, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    const/4 v2, 0x1

    goto :goto_b

    :goto_a
    sget-object v4, Lg31/j;->CG:Lg31/j;

    sget-object v3, Lg31/l;->B:Lc48/m;

    if-eqz v3, :cond_1b

    invoke-virtual {v3, v4}, Lc48/m;->H(Lg31/k;)Z

    move-result v0

    if-eqz v0, :cond_1b

    invoke-static {v5}, Lf07/bb;->BN(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "Failed to check paired environment session counts: "

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "Claude"

    invoke-virtual {v3, v4, v1, v0}, Lc48/m;->J(Lg31/k;Ljava/lang/String;Ljava/lang/String;)V

    :cond_1b
    :goto_b
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :catch_1
    move-exception v0

    throw v0
.end method

.method public final C3(Lf34/gq;)Ljava/lang/Object;
    .locals 5

    iget-object v3, p1, Lf34/gq;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p1, Lf34/gq;->CJ:B

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    if-eq v0, v2, :cond_1

    if-eq v0, v1, :cond_3

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->C2:Lp90/bf;

    sget-object v4, Lp59/b;->CF:Lp59/b;

    if-eqz v0, :cond_2

    iput-byte v2, p1, Lf34/gq;->CJ:B

    invoke-virtual {v0, p1}, Lp90/cm;->V(Lp58/f;)Ljava/lang/Object;

    move-result-object p1

    if-eq p1, v4, :cond_6

    :cond_1
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BC()Z

    move-result p0

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :cond_2
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BR()Z

    move-result v0

    if-eqz v0, :cond_4

    iput-byte v1, p1, Lf34/gq;->CJ:B

    invoke-virtual {p0, p1}, Lcom/anthropic/claude/code/remote/stores/b;->CR(Lp58/f;)Ljava/lang/Object;

    move-result-object p0

    if-eq p0, v4, :cond_6

    :cond_3
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :cond_4
    iget-object v3, p0, Lcom/anthropic/claude/code/remote/stores/b;->C4:Lp90/bf;

    const/4 v2, 0x3

    if-nez v3, :cond_5

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->V:Lh9/cj;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    new-instance v0, Lf16/js;

    const/16 v1, 0x8

    invoke-direct {v0, p0, v1}, Lf16/js;-><init>(Lcom/anthropic/claude/code/remote/stores/b;B)V

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/stores/b;->K:Lg12/z;

    const/4 v3, 0x0

    invoke-static {v1, v3, v3, v0, v2}, Lp90/b9;->M(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/bf;

    move-result-object v3

    iput-object v3, p0, Lcom/anthropic/claude/code/remote/stores/b;->C4:Lp90/bf;

    new-instance v0, Lf34/gf;

    const/4 v1, 0x4

    invoke-direct {v0, p0, v3, v1}, Lf34/gf;-><init>(Lcom/anthropic/claude/code/remote/stores/b;Lp90/bf;B)V

    invoke-virtual {v3, v0}, Lp90/cm;->BM(Lp69/g;)Lp90/bp;

    :cond_5
    iput-byte v2, p1, Lf34/gq;->CJ:B

    invoke-virtual {v3, p1}, Lp90/cm;->V(Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v4, :cond_7

    :cond_6
    return-object v4

    :cond_7
    :goto_0
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_8

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BC()Z

    move-result p0

    const/4 v0, 0x0

    if-eqz p0, :cond_9

    :cond_8
    const/4 v0, 0x1

    :cond_9
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public final C4(Lf34/gr;)Ljava/lang/Object;
    .locals 5

    iget-object v3, p1, Lf34/gr;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p1, Lf34/gr;->CJ:Z

    if-nez v0, :cond_4

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->L:Lf16/fz;

    invoke-virtual {v0}, Lf16/fz;->BC()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/code/remote/stores/b;->P(Z)V

    if-nez v0, :cond_0

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :cond_0
    iget-object v3, p0, Lcom/anthropic/claude/code/remote/stores/b;->CH:Lp90/bf;

    if-eqz v3, :cond_2

    invoke-virtual {v3}, Lp90/cm;->F()Z

    move-result v0

    if-nez v0, :cond_1

    const/4 v3, 0x0

    :cond_1
    if-nez v3, :cond_3

    :cond_2
    new-instance v0, Lf16/js;

    const/16 v1, 0xa

    invoke-direct {v0, p0, v1}, Lf16/js;-><init>(Lcom/anthropic/claude/code/remote/stores/b;B)V

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/stores/b;->K:Lg12/z;

    const/4 v2, 0x0

    const/4 v3, 0x3

    invoke-static {v1, v2, v2, v0, v3}, Lp90/b9;->M(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/bf;

    move-result-object v3

    iput-object v3, p0, Lcom/anthropic/claude/code/remote/stores/b;->CH:Lp90/bf;

    :cond_3
    invoke-static {}, Lf34/h1;->J()J

    move-result-wide v0

    new-instance v2, Le92/d2;

    const/16 v4, 0x15

    invoke-direct {v2, v3, p0, v4}, Le92/d2;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v3, 0x1

    iput-boolean v3, p1, Lf34/gr;->CJ:Z

    invoke-static {v0, v1, v2, p1}, Lp90/b9;->C2(JLp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_4

    return-object v0

    :cond_4
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public final C5(Lf33/cj0;)Ljava/lang/Object;
    .locals 7

    iget-object v4, p1, Lf33/cj0;->CG:Ljava/lang/Object;

    iget-boolean v0, p1, Lf33/cj0;->CH:Z

    sget-object v6, Lp51/b2;->B:Lp51/b2;

    iget-object v5, p0, Lcom/anthropic/claude/code/remote/stores/b;->CB:Lf34/rf;

    if-eqz v0, :cond_0

    iget-object v3, p1, Lf33/cj0;->CJ:Ljava/lang/Object;

    check-cast v3, Ld38/bl;

    :try_start_0
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v4

    goto :goto_1

    :cond_0
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BL()Lf34/rd;

    move-result-object v0

    sget-object v1, Lf34/r5;->CH:Lf34/r5;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    sget-object v1, Lf34/r6;->CH:Lf34/r6;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    :cond_1
    const/4 v1, 0x1

    :cond_2
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B2()Lf34/sv;

    move-result-object v0

    if-nez v0, :cond_6

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BP()Z

    move-result v0

    if-nez v0, :cond_6

    if-eqz v1, :cond_6

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->C2:Lp90/bf;

    if-nez v0, :cond_6

    const/4 v1, 0x1

    invoke-virtual {v5, v1}, Lf34/rf;->G(Z)V

    iget v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->CC:I

    new-instance v3, Ld38/bl;

    const/16 v2, 0x13

    invoke-direct {v3, p0, v0, v2}, Ld38/bl;-><init>(Ljava/lang/Object;IB)V

    :try_start_1
    iput-object v3, p1, Lf33/cj0;->CJ:Ljava/lang/Object;

    iput-boolean v1, p1, Lf33/cj0;->CH:Z

    new-instance v0, Lf34/gr;

    const/4 v1, 0x4

    invoke-direct {v0, p0, p1, v1}, Lf34/gr;-><init>(Lcom/anthropic/claude/code/remote/stores/b;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/code/remote/stores/b;->CC(Lf34/gr;)Ljava/lang/Object;

    move-result-object v4
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v4, v0, :cond_3

    return-object v0

    :cond_3
    :goto_0
    :try_start_2
    check-cast v4, Lj18/d35;
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0

    invoke-interface {v3}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_6

    if-nez v4, :cond_4

    invoke-virtual {v5}, Lf34/rf;->H()V

    return-object v6

    :cond_4
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B6()Ljava/util/List;

    move-result-object p0

    invoke-virtual {v5, v4, p0}, Lf34/rf;->F(Lj18/d35;Ljava/util/List;)V

    return-object v6

    :catch_1
    move-exception v4

    :goto_1
    invoke-interface {v3}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-virtual {v5}, Lf34/rf;->H()V

    :cond_5
    throw v4

    :cond_6
    return-object v6
.end method

.method public final C6(Ld64/dl;)Ljava/lang/Object;
    .locals 8

    iget-object v0, p1, Ld64/dl;->CH:Ljava/lang/Object;

    sget-object v1, Lp59/b;->CF:Lp59/b;

    iget-boolean v2, p1, Ld64/dl;->CJ:Z

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v2, :cond_0

    iget p1, p1, Ld64/dl;->CG:I

    :try_start_0
    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p0

    goto/16 :goto_2

    :cond_0
    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->CD:I

    add-int/2addr v0, v4

    iput v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->CD:I

    :try_start_1
    iget-object v2, p0, Lcom/anthropic/claude/code/remote/stores/b;->F:Lg12/j;

    invoke-interface {v2}, Lg12/j;->C()Lp90/b4;

    move-result-object v2

    new-instance v5, Lf16/js;

    const/16 v6, 0xb

    invoke-direct {v5, p0, v6}, Lf16/js;-><init>(Lcom/anthropic/claude/code/remote/stores/b;B)V

    iput v0, p1, Ld64/dl;->CG:I

    iput-boolean v4, p1, Ld64/dl;->CJ:Z

    invoke-static {v2, v5, p1}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_1

    return-object v1

    :cond_1
    move v7, v0

    move-object v0, p1

    move p1, v7

    :goto_0
    check-cast v0, Ld27/g;

    invoke-static {v0}, Lc68/p;->B2(Ld27/g;)I

    move-result v1

    const/4 v2, -0x1

    if-eq v1, v2, :cond_7

    if-eqz v1, :cond_2

    check-cast v0, Ld27/d;

    const-string p0, "self-hosted pools listing failed"

    const/4 p1, 0x0

    const/16 v1, 0xe

    invoke-static {v0, p0, p1, v1}, Li93/m;->BK(Ld27/d;Ljava/lang/String;Ljava/util/Map;I)V

    goto/16 :goto_3

    :cond_2
    iget v1, p0, Lcom/anthropic/claude/code/remote/stores/b;->CF:I

    if-ge p1, v1, :cond_3

    sget-object p0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object p0

    :cond_3
    check-cast v0, Ld27/f;

    iget-object v0, v0, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v0, Lj18/zh;

    invoke-virtual {v0}, Lj18/zh;->B38()Ljava/util/List;

    move-result-object v0

    new-instance v1, Ljava/util/HashSet;

    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_4
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v6, v5

    check-cast v6, Lj18/cj9;

    invoke-virtual {v6}, Lj18/cj9;->B38()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v1, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_5
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->S:Lh9/cj;

    invoke-virtual {v0, v2}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    iput p1, p0, Lcom/anthropic/claude/code/remote/stores/b;->CF:I

    iget-object p1, p0, Lcom/anthropic/claude/code/remote/stores/b;->CG:Lh9/cf;

    invoke-virtual {p1}, Lh9/cf;->N()I

    move-result p1

    add-int/2addr p1, v4

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->CG:Lh9/cf;

    invoke-virtual {v0, p1}, Lh9/cf;->P(I)V

    iget-object p1, p0, Lcom/anthropic/claude/code/remote/stores/b;->B4:Lh9/cj;

    invoke-virtual {p1}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    if-eqz p1, :cond_6

    invoke-virtual {p0, p1}, Lcom/anthropic/claude/code/remote/stores/b;->BX(Ljava/lang/String;)Lf34/sv;

    move-result-object p1

    if-eqz p1, :cond_6

    invoke-virtual {p0, p1}, Lcom/anthropic/claude/code/remote/stores/b;->DJ(Lf34/sv;)V

    :cond_6
    move v3, v4

    goto :goto_3

    :cond_7
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    throw p0
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    :goto_2
    sget-object p1, Lg31/j;->CG:Lg31/j;

    sget-object v0, Lg31/l;->B:Lc48/m;

    if-eqz v0, :cond_8

    invoke-virtual {v0, p1}, Lc48/m;->H(Lg31/k;)Z

    move-result v1

    if-eqz v1, :cond_8

    invoke-static {p0}, Lf07/bb;->BN(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    const-string v1, "Failed to load self-hosted pools: "

    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const-string v1, "Claude"

    invoke-virtual {v0, p1, v1, p0}, Lc48/m;->J(Lg31/k;Ljava/lang/String;Ljava/lang/String;)V

    :cond_8
    :goto_3
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    :catch_1
    move-exception p0

    throw p0
.end method

.method public final C7(Lf34/gr;)Ljava/lang/Object;
    .locals 4

    iget-object v3, p1, Lf34/gr;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p1, Lf34/gr;->CJ:Z

    if-nez v0, :cond_0

    invoke-static {}, Lf34/h1;->L()J

    move-result-wide v0

    new-instance v2, Lf16/js;

    const/16 v3, 0xc

    invoke-direct {v2, p0, v3}, Lf16/js;-><init>(Lcom/anthropic/claude/code/remote/stores/b;B)V

    const/4 v3, 0x1

    iput-boolean v3, p1, Lf34/gr;->CJ:Z

    invoke-static {v0, v1, v2, p1}, Lp90/b9;->C2(JLp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_0

    return-object v0

    :cond_0
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public final C8()V
    .locals 6

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->D:Lf34/dd;

    iget-object v3, v0, Lf34/dd;->B:Li58/q;

    iget-object v0, v3, Li58/q;->B:Landroid/content/SharedPreferences;

    const-string v4, "auto_environment_settled"

    const/4 v1, 0x0

    invoke-interface {v0, v4, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BL()Lf34/rd;

    move-result-object v0

    invoke-interface {v0}, Lf34/rd;->VN()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {v3}, Li58/q;->B()Li58/p;

    move-result-object v0

    const/4 v2, 0x1

    invoke-virtual {v0, v4, v2}, Li58/p;->D(Ljava/lang/String;Z)V

    invoke-virtual {v0}, Li58/p;->B()V

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B2()Lf34/sv;

    move-result-object v0

    invoke-static {v0}, Lf34/rj;->G(Lf34/sv;)Lj18/tl;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_2

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B6()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_1

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Lj18/tl;

    invoke-virtual {v0}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v4}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    :cond_1
    check-cast v3, Lj18/tl;

    if-eqz v3, :cond_2

    invoke-virtual {v3}, Lj18/tl;->B43()Z

    move-result v0

    if-ne v0, v2, :cond_2

    invoke-virtual {p0, v1}, Lcom/anthropic/claude/code/remote/stores/b;->DJ(Lf34/sv;)V

    invoke-virtual {p0, v2}, Lcom/anthropic/claude/code/remote/stores/b;->DH(Z)V

    :cond_2
    return-void
.end method

.method public final C9(Lf34/b4;Ljava/lang/String;ZZZLf34/gx;)Ljava/lang/Object;
    .locals 9

    .line 1
    const-string v7, "createCloudEnvironment: "

    .line 2
    .line 3
    iget-object v3, p6, Lf34/gx;->CK:Ljava/lang/Object;

    .line 4
    .line 5
    sget-object v4, Lp59/b;->CF:Lp59/b;

    .line 6
    .line 7
    iget-byte v0, p6, Lf34/gx;->CM:B

    .line 8
    .line 9
    if-eqz v0, :cond_2

    .line 10
    .line 11
    iget-boolean p5, p6, Lf34/gx;->CJ:Z

    .line 12
    .line 13
    iget-boolean p4, p6, Lf34/gx;->CH:Z

    .line 14
    .line 15
    const/4 v1, 0x1

    .line 16
    if-eq v0, v1, :cond_1

    .line 17
    .line 18
    const/4 v1, 0x2

    .line 19
    if-eq v0, v1, :cond_0

    .line 20
    .line 21
    iget-boolean p3, p6, Lf34/gx;->CG:Z

    .line 22
    .line 23
    iget-object v5, p6, Lf34/gx;->CF:Ld27/g;

    .line 24
    .line 25
    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 26
    .line 27
    .line 28
    goto/16 :goto_2

    .line 29
    .line 30
    :catch_0
    move-exception v0

    .line 31
    goto/16 :goto_4

    .line 32
    .line 33
    :cond_0
    iget-boolean p3, p6, Lf34/gx;->CG:Z

    .line 34
    .line 35
    :try_start_1
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 36
    .line 37
    .line 38
    goto/16 :goto_1

    .line 39
    .line 40
    :cond_1
    iget-boolean p3, p6, Lf34/gx;->CG:Z

    .line 41
    .line 42
    :try_start_2
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_2
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    :try_start_3
    invoke-virtual {p1}, Lf34/b4;->getName()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v8

    .line 53
    invoke-virtual {p1}, Lf34/b4;->B39()Ljava/lang/String;

    .line 54
    .line 55
    .line 56
    move-result-object v3

    .line 57
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    .line 58
    .line 59
    .line 60
    move-result v0

    .line 61
    if-nez v0, :cond_3

    .line 62
    .line 63
    const/4 v3, 0x0

    .line 64
    :cond_3
    invoke-virtual {p1}, Lf34/b4;->B40()Ljava/util/Map;

    .line 65
    .line 66
    .line 67
    move-result-object v2

    .line 68
    new-instance v5, Lj18/tf;

    .line 69
    .line 70
    const-string v0, "python"

    .line 71
    .line 72
    const-string v1, "3.11"

    .line 73
    .line 74
    invoke-direct {v5, v0, v1}, Lj18/tf;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 75
    .line 76
    .line 77
    new-instance v6, Lj18/tf;

    .line 78
    .line 79
    const-string v0, "node"

    .line 80
    .line 81
    const-string v1, "20"

    .line 82
    .line 83
    invoke-direct {v6, v0, v1}, Lj18/tf;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    filled-new-array {v5, v6}, [Lj18/tf;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-static {v0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    invoke-virtual {p1}, Lf34/b4;->B38()Lf34/b5;

    .line 95
    .line 96
    .line 97
    move-result-object p1

    .line 98
    invoke-static {p1}, Lf34/j5;->BS(Lf34/b5;)Lj18/dc;

    .line 99
    .line 100
    .line 101
    move-result-object v0

    .line 102
    new-instance v1, Lj18/t5$b;

    .line 103
    .line 104
    invoke-direct {v1, v3, v2, v5, v0}, Lj18/t5$b;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Lj18/dc;)V

    .line 105
    .line 106
    .line 107
    new-instance v3, Lj18/t6;

    .line 108
    .line 109
    invoke-direct {v3, v8, p2, v1}, Lj18/t6;-><init>(Ljava/lang/String;Ljava/lang/String;Lj18/t5$b;)V

    .line 110
    .line 111
    .line 112
    if-eqz p5, :cond_4

    .line 113
    .line 114
    invoke-static {}, Lf34/h1;->L()J

    .line 115
    .line 116
    .line 117
    move-result-wide p1

    .line 118
    new-instance v5, Lf34/gz;

    .line 119
    .line 120
    const/4 v6, 0x1

    .line 121
    invoke-direct {v5, p0, v3, v6}, Lf34/gz;-><init>(Lcom/anthropic/claude/code/remote/stores/b;Lj18/t6;B)V

    .line 122
    .line 123
    .line 124
    iput-boolean p3, p6, Lf34/gx;->CG:Z

    .line 125
    .line 126
    iput-boolean p4, p6, Lf34/gx;->CH:Z

    .line 127
    .line 128
    iput-boolean p5, p6, Lf34/gx;->CJ:Z

    .line 129
    .line 130
    iput-byte v6, p6, Lf34/gx;->CM:B

    .line 131
    .line 132
    invoke-static {p1, p2, v5, p6}, Lp90/b9;->C2(JLp69/j;Lp58/f;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v3

    .line 136
    if-eq v3, v4, :cond_b

    .line 137
    .line 138
    :goto_0
    move-object v5, v3

    .line 139
    check-cast v5, Ld27/g;

    .line 140
    .line 141
    if-nez v5, :cond_5

    .line 142
    .line 143
    new-instance v0, Lf34/f8;

    .line 144
    .line 145
    const/16 v1, 0x1e

    .line 146
    .line 147
    const/4 v2, 0x0

    .line 148
    const/4 v3, 0x0

    .line 149
    const/4 v4, 0x0

    .line 150
    const/4 v5, 0x0

    .line 151
    invoke-direct/range {v0 .. v5}, Lf34/f8;-><init>(ILjava/lang/String;ZZZ)V
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 152
    .line 153
    .line 154
    return-object v0

    .line 155
    :cond_4
    :try_start_4
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->F:Lg12/j;

    .line 156
    .line 157
    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    .line 158
    .line 159
    .line 160
    move-result-object v6

    .line 161
    new-instance v5, Lf34/gz;

    .line 162
    .line 163
    const/4 v0, 0x2

    .line 164
    invoke-direct {v5, p0, v3, v0}, Lf34/gz;-><init>(Lcom/anthropic/claude/code/remote/stores/b;Lj18/t6;B)V

    .line 165
    .line 166
    .line 167
    iput-boolean p3, p6, Lf34/gx;->CG:Z

    .line 168
    .line 169
    iput-boolean p4, p6, Lf34/gx;->CH:Z

    .line 170
    .line 171
    iput-boolean p5, p6, Lf34/gx;->CJ:Z

    .line 172
    .line 173
    iput-byte v0, p6, Lf34/gx;->CM:B

    .line 174
    .line 175
    invoke-static {v6, v5, p6}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    .line 176
    .line 177
    .line 178
    move-result-object v3

    .line 179
    if-eq v3, v4, :cond_b

    .line 180
    .line 181
    :goto_1
    move-object v5, v3

    .line 182
    check-cast v5, Ld27/g;

    .line 183
    .line 184
    :cond_5
    invoke-static {v5}, Lc68/p;->B2(Ld27/g;)I

    .line 185
    .line 186
    .line 187
    move-result v0

    .line 188
    const/4 v1, -0x1

    .line 189
    if-eq v0, v1, :cond_f

    .line 190
    .line 191
    const/4 v8, 0x3

    .line 192
    if-eqz v0, :cond_a

    .line 193
    .line 194
    sget-object v4, Lg31/j;->CG:Lg31/j;

    .line 195
    .line 196
    sget-object v3, Lg31/l;->B:Lc48/m;

    .line 197
    .line 198
    if-eqz v3, :cond_6

    .line 199
    .line 200
    invoke-virtual {v3, v4}, Lc48/m;->H(Lg31/k;)Z

    .line 201
    .line 202
    .line 203
    move-result v0

    .line 204
    if-eqz v0, :cond_6

    .line 205
    .line 206
    const-string v6, "Claude"

    .line 207
    .line 208
    new-instance v0, Ljava/lang/StringBuilder;

    .line 209
    .line 210
    invoke-direct {v0, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    invoke-virtual {v3, v4, v6, v0}, Lc48/m;->J(Lg31/k;Ljava/lang/String;Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    :cond_6
    instance-of v0, v5, Ld27/b;

    .line 224
    .line 225
    if-eqz v0, :cond_7

    .line 226
    .line 227
    move-object v0, v5

    .line 228
    check-cast v0, Ld27/b;

    .line 229
    .line 230
    iget-object v0, v0, Ld27/b;->CG:Lcom/anthropic/claude/api/errors/b;

    .line 231
    .line 232
    invoke-static {v0}, Lf34/h1;->F(Lcom/anthropic/claude/api/errors/b;)Z

    .line 233
    .line 234
    .line 235
    move-result v0

    .line 236
    if-eqz v0, :cond_7

    .line 237
    .line 238
    new-instance v0, Lf34/f6;

    .line 239
    .line 240
    invoke-direct {v0, v8}, Lf34/f6;-><init>(I)V
    :try_end_4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 241
    .line 242
    .line 243
    return-object v0

    .line 244
    :cond_7
    move-object v0, v5

    .line 245
    :try_start_5
    check-cast v0, Ld27/d;

    .line 246
    .line 247
    invoke-static {v0}, Lf34/h1;->M(Ld27/d;)Z

    .line 248
    .line 249
    .line 250
    move-result v0

    .line 251
    const/4 v6, 0x1

    .line 252
    if-eqz v0, :cond_8

    .line 253
    .line 254
    new-instance v0, Lf34/f6;

    .line 255
    .line 256
    invoke-direct {v0, v6}, Lf34/f6;-><init>(I)V
    :try_end_5
    .catch Ljava/util/concurrent/CancellationException; {:try_start_5 .. :try_end_5} :catch_1
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0

    .line 257
    .line 258
    .line 259
    return-object v0

    .line 260
    :cond_8
    :try_start_6
    new-instance v0, Lf34/f8;

    .line 261
    .line 262
    move-object v1, v5

    .line 263
    check-cast v1, Ld27/d;

    .line 264
    .line 265
    invoke-static {v1}, Ll60/d;->W(Ld27/d;)Ljava/lang/String;

    .line 266
    .line 267
    .line 268
    move-result-object v2

    .line 269
    move-object v1, v5

    .line 270
    check-cast v1, Ld27/d;

    .line 271
    .line 272
    invoke-static {v1}, Ld27/n;->B0(Ld27/d;)Ljava/lang/Throwable;

    .line 273
    .line 274
    .line 275
    move-result-object v1

    .line 276
    const/4 v3, 0x0

    .line 277
    if-eqz v1, :cond_9

    .line 278
    .line 279
    invoke-static {v1}, Lg59/q;->R(Ljava/lang/Throwable;)Z

    .line 280
    .line 281
    .line 282
    move-result v1

    .line 283
    if-ne v1, v6, :cond_9

    .line 284
    .line 285
    const/4 v3, 0x1

    .line 286
    :cond_9
    move-object v1, v5

    .line 287
    check-cast v1, Ld27/d;

    .line 288
    .line 289
    invoke-static {v1}, Ld27/n;->Q(Ld27/d;)Z

    .line 290
    .line 291
    .line 292
    move-result v4

    .line 293
    check-cast v5, Ld27/d;

    .line 294
    .line 295
    invoke-static {v5}, Lf34/h1;->H(Ld27/d;)Z

    .line 296
    .line 297
    .line 298
    move-result v5

    .line 299
    const/4 v1, 0x2

    .line 300
    invoke-direct/range {v0 .. v5}, Lf34/f8;-><init>(ILjava/lang/String;ZZZ)V
    :try_end_6
    .catch Ljava/util/concurrent/CancellationException; {:try_start_6 .. :try_end_6} :catch_1
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    .line 301
    .line 302
    .line 303
    return-object v0

    .line 304
    :cond_a
    :try_start_7
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B5:Lh9/cj;

    .line 305
    .line 306
    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    move-result-object v3

    .line 310
    check-cast v3, Ljava/util/Set;

    .line 311
    .line 312
    move-object v0, v5

    .line 313
    check-cast v0, Ld27/f;

    .line 314
    .line 315
    iget-object v0, v0, Ld27/f;->CG:Ljava/lang/Object;

    .line 316
    .line 317
    check-cast v0, Lj18/tl;

    .line 318
    .line 319
    invoke-virtual {v0}, Lj18/tl;->RW()Ljava/lang/String;

    .line 320
    .line 321
    .line 322
    move-result-object v0

    .line 323
    invoke-static {v3, v0}, Lp52/bs;->B9(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    .line 324
    .line 325
    .line 326
    move-result-object v0

    .line 327
    iget-object v1, p0, Lcom/anthropic/claude/code/remote/stores/b;->B5:Lh9/cj;

    .line 328
    .line 329
    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    .line 330
    .line 331
    .line 332
    new-instance v3, Lf16/js;

    .line 333
    .line 334
    const/16 v0, 0xd

    .line 335
    .line 336
    invoke-direct {v3, p0, v0}, Lf16/js;-><init>(Lcom/anthropic/claude/code/remote/stores/b;B)V

    .line 337
    .line 338
    .line 339
    iput-object v5, p6, Lf34/gx;->CF:Ld27/g;

    .line 340
    .line 341
    iput-boolean p3, p6, Lf34/gx;->CG:Z

    .line 342
    .line 343
    iput-boolean p4, p6, Lf34/gx;->CH:Z

    .line 344
    .line 345
    iput-boolean p5, p6, Lf34/gx;->CJ:Z

    .line 346
    .line 347
    iput-byte v8, p6, Lf34/gx;->CM:B

    .line 348
    .line 349
    const-wide/16 v0, 0x1388

    .line 350
    .line 351
    invoke-static {v0, v1, v3, p6}, Lp90/b9;->C1(JLp69/j;Lp58/f;)Ljava/lang/Object;

    .line 352
    .line 353
    .line 354
    move-result-object p6
    :try_end_7
    .catch Ljava/util/concurrent/CancellationException; {:try_start_7 .. :try_end_7} :catch_1
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0

    .line 355
    if-ne p6, v4, :cond_c

    .line 356
    .line 357
    :cond_b
    return-object v4

    .line 358
    :cond_c
    :goto_2
    if-eqz p4, :cond_d

    .line 359
    .line 360
    move-object v0, v5

    .line 361
    :try_start_8
    check-cast v0, Ld27/f;

    .line 362
    .line 363
    iget-object v0, v0, Ld27/f;->CG:Ljava/lang/Object;

    .line 364
    .line 365
    check-cast v0, Lj18/tl;

    .line 366
    .line 367
    invoke-virtual {v0}, Lj18/tl;->B40()Z

    .line 368
    .line 369
    .line 370
    move-result v0

    .line 371
    if-eqz v0, :cond_d

    .line 372
    .line 373
    move-object v0, v5

    .line 374
    check-cast v0, Ld27/f;

    .line 375
    .line 376
    iget-object v3, v0, Ld27/f;->CG:Ljava/lang/Object;

    .line 377
    .line 378
    check-cast v3, Lj18/tl;

    .line 379
    .line 380
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->D:Lf34/dd;

    .line 381
    .line 382
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B2()Lf34/sv;

    .line 383
    .line 384
    .line 385
    move-result-object v1

    .line 386
    invoke-virtual {v0, v1}, Lf34/dd;->T(Lf34/sv;)V

    .line 387
    .line 388
    .line 389
    invoke-virtual {p0, v3}, Lcom/anthropic/claude/code/remote/stores/b;->BW(Lj18/tl;)V

    .line 390
    .line 391
    .line 392
    new-instance v0, Lf34/ss;

    .line 393
    .line 394
    invoke-direct {v0, v3}, Lf34/ss;-><init>(Lj18/tl;)V

    .line 395
    .line 396
    .line 397
    invoke-virtual {p0, v0}, Lcom/anthropic/claude/code/remote/stores/b;->DF(Lf34/sv;)V

    .line 398
    .line 399
    .line 400
    goto :goto_3

    .line 401
    :cond_d
    move-object v0, v5

    .line 402
    check-cast v0, Ld27/f;

    .line 403
    .line 404
    iget-object v0, v0, Ld27/f;->CG:Ljava/lang/Object;

    .line 405
    .line 406
    check-cast v0, Lj18/tl;

    .line 407
    .line 408
    invoke-virtual {p0, v0}, Lcom/anthropic/claude/code/remote/stores/b;->BW(Lj18/tl;)V

    .line 409
    .line 410
    .line 411
    :goto_3
    if-eqz p3, :cond_e

    .line 412
    .line 413
    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->D:Lf34/dd;

    .line 414
    .line 415
    iget-object v0, p0, Lf34/dd;->B:Li58/q;

    .line 416
    .line 417
    invoke-virtual {v0}, Li58/q;->B()Li58/p;

    .line 418
    .line 419
    .line 420
    move-result-object v0

    .line 421
    const-string v1, "onboarding_completed"

    .line 422
    .line 423
    const/4 v2, 0x1

    .line 424
    invoke-virtual {v0, v1, v2}, Li58/p;->D(Ljava/lang/String;Z)V

    .line 425
    .line 426
    .line 427
    invoke-virtual {v0}, Li58/p;->B()V

    .line 428
    .line 429
    .line 430
    :cond_e
    new-instance v3, Lf34/f7;

    .line 431
    .line 432
    check-cast v5, Ld27/f;

    .line 433
    .line 434
    iget-object v0, v5, Ld27/f;->CG:Ljava/lang/Object;

    .line 435
    .line 436
    check-cast v0, Lj18/tl;

    .line 437
    .line 438
    invoke-direct {v3, v0}, Lf34/f7;-><init>(Lj18/tl;)V
    :try_end_8
    .catch Ljava/util/concurrent/CancellationException; {:try_start_8 .. :try_end_8} :catch_1
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_0

    .line 439
    .line 440
    .line 441
    return-object v3

    .line 442
    :cond_f
    :try_start_9
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    .line 443
    .line 444
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 445
    .line 446
    .line 447
    throw v0
    :try_end_9
    .catch Ljava/util/concurrent/CancellationException; {:try_start_9 .. :try_end_9} :catch_1
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_0

    .line 448
    :goto_4
    sget-object v1, Lg59/b1;->B:Lg59/b1;

    .line 449
    .line 450
    const-string v1, "createCloudEnvironment threw"

    .line 451
    .line 452
    const/4 v2, 0x0

    .line 453
    const/16 v3, 0xc

    .line 454
    .line 455
    invoke-static {v0, v1, v2, v3}, Lg59/b1;->L(Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;I)V

    .line 456
    .line 457
    .line 458
    new-instance v0, Lf34/f8;

    .line 459
    .line 460
    const/16 v1, 0x1e

    .line 461
    .line 462
    const/4 v3, 0x0

    .line 463
    const/4 v4, 0x0

    .line 464
    const/4 v5, 0x0

    .line 465
    invoke-direct/range {v0 .. v5}, Lf34/f8;-><init>(ILjava/lang/String;ZZZ)V

    .line 466
    .line 467
    .line 468
    return-object v0

    .line 469
    :catch_1
    move-exception v0

    .line 470
    throw v0
.end method

.method public final CB(Lf34/b4;Ljava/lang/String;ZZZLg51/f;)Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Lf34/gx;

    .line 2
    .line 3
    invoke-direct {v0, p0, p6}, Lf34/gx;-><init>(Lcom/anthropic/claude/code/remote/stores/b;Lg51/f;)V

    .line 4
    .line 5
    .line 6
    move-object p6, v0

    .line 7
    invoke-virtual/range {p0 .. p6}, Lcom/anthropic/claude/code/remote/stores/b;->C9(Lf34/b4;Ljava/lang/String;ZZZLf34/gx;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final CC(Lf34/gr;)Ljava/lang/Object;
    .locals 11

    sget-object v0, Lg31/j;->CG:Lg31/j;

    const-string v1, "Could not read GET /v1/code/session-preselect: no answer within "

    iget-object v2, p1, Lf34/gr;->CG:Ljava/lang/Object;

    sget-object v3, Lp59/b;->CF:Lp59/b;

    iget-boolean v4, p1, Lf34/gr;->CJ:Z

    const-string v5, ". A later full load asks again."

    const-string v6, "Claude"

    const/4 v7, 0x0

    const-string v8, "Could not read GET /v1/code/session-preselect: "

    if-eqz v4, :cond_0

    :try_start_0
    invoke-static {v2}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p0

    goto :goto_1

    :cond_0
    invoke-static {v2}, Lp51/j;->F(Ljava/lang/Object;)V

    :try_start_1
    invoke-static {}, Lf34/h1;->D()J

    move-result-wide v9

    new-instance v2, Lf16/js;

    const/16 v4, 0xf

    invoke-direct {v2, p0, v4}, Lf16/js;-><init>(Lcom/anthropic/claude/code/remote/stores/b;B)V

    const/4 p0, 0x1

    iput-boolean p0, p1, Lf34/gr;->CJ:Z

    invoke-static {v9, v10, v2, p1}, Lp90/b9;->C2(JLp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v3, :cond_1

    return-object v3

    :cond_1
    :goto_0
    check-cast v2, Ld27/g;

    invoke-static {v2}, Lc68/p;->B2(Ld27/g;)I

    move-result p0

    const/4 p1, -0x1

    if-eq p0, p1, :cond_3

    if-eqz p0, :cond_2

    sget-object p0, Lg31/l;->B:Lc48/m;

    if-eqz p0, :cond_4

    invoke-virtual {p0, v0}, Lc48/m;->H(Lg31/k;)Z

    move-result p1

    if-eqz p1, :cond_4

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, v0, v6, p1}, Lc48/m;->J(Lg31/k;Ljava/lang/String;Ljava/lang/String;)V

    return-object v7

    :cond_2
    check-cast v2, Ld27/f;

    iget-object p0, v2, Ld27/f;->CG:Ljava/lang/Object;

    check-cast p0, Lj18/d35;

    return-object p0

    :cond_3
    sget-object p0, Lg31/l;->B:Lc48/m;

    if-eqz p0, :cond_4

    invoke-virtual {p0, v0}, Lc48/m;->H(Lg31/k;)Z

    move-result p1

    if-eqz p1, :cond_4

    invoke-static {}, Lf34/h1;->D()J

    move-result-wide v2

    invoke-static {v2, v3}, Lp80/j;->B7(J)Ljava/lang/String;

    move-result-object p1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, v0, v6, p1}, Lc48/m;->J(Lg31/k;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    return-object v7

    :goto_1
    sget-object p1, Lg31/l;->B:Lc48/m;

    if-eqz p1, :cond_4

    invoke-virtual {p1, v0}, Lc48/m;->H(Lg31/k;)Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-static {p0}, Lf07/bb;->BN(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p0

    invoke-static {v8, p0, v5}, Ld54/ss;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, v0, v6, p0}, Lc48/m;->J(Lg31/k;Ljava/lang/String;Ljava/lang/String;)V

    :cond_4
    return-object v7

    :catch_1
    move-exception p0

    throw p0
.end method

.method public final CD(Ljava/lang/String;Lf34/gn;)Ljava/lang/Object;
    .locals 3

    iget-object v0, p2, Lf34/gn;->CH:Ljava/lang/Object;

    iget-boolean v1, p2, Lf34/gn;->CK:Z

    sget-object v2, Lf34/nl;->CH:Lf34/nl;

    if-eqz v1, :cond_0

    iget-object p1, p2, Lf34/gn;->CG:Ljava/lang/String;

    :try_start_0
    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p0

    goto :goto_1

    :cond_0
    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    :try_start_1
    iput-object p1, p2, Lf34/gn;->CG:Ljava/lang/String;

    const/4 v0, 0x1

    iput-boolean v0, p2, Lf34/gn;->CK:Z

    new-instance v0, Lf34/gr;

    const/4 v1, 0x5

    invoke-direct {v0, p0, p2, v1}, Lf34/gr;-><init>(Lcom/anthropic/claude/code/remote/stores/b;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/code/remote/stores/b;->CH(Lf34/gr;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    sget-object p2, Lp59/b;->CF:Lp59/b;

    if-ne v0, p2, :cond_1

    return-object p2

    :cond_1
    :goto_0
    :try_start_2
    check-cast v0, Ld27/g;

    invoke-static {v0}, Lc68/p;->B2(Ld27/g;)I

    move-result p2

    const/4 v1, -0x1

    if-eq p2, v1, :cond_5

    if-eqz p2, :cond_3

    check-cast v0, Ld27/d;

    invoke-static {v0}, Lf34/h1;->C(Ld27/d;)Z

    move-result p0

    if-eqz p0, :cond_2

    sget-object p0, Lf34/nm;->CH:Lf34/nm;

    return-object p0

    :cond_2
    return-object v2

    :cond_3
    new-instance p2, Lf34/nn;

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BJ:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/util/Map;

    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/util/List;

    if-nez p0, :cond_4

    sget-object p0, Lp52/b9;->CF:Lp52/b9;

    :cond_4
    invoke-direct {p2, p0}, Lf34/nn;-><init>(Ljava/util/List;)V

    return-object p2

    :cond_5
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    throw p0
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    :goto_1
    sget-object p1, Lg59/b1;->B:Lg59/b1;

    const/4 p1, 0x0

    const/16 p2, 0xc

    const-string v0, "readRepositoryList threw"

    invoke-static {p0, v0, p1, p2}, Lg59/b1;->L(Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;I)V

    return-object v2

    :catch_1
    move-exception p0

    throw p0
.end method

.method public final CF()V
    .locals 4

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BK:Lp90/cx;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lp90/cm;->F()Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    return-void

    :cond_0
    new-instance v0, Lf16/js;

    const/16 v1, 0x10

    invoke-direct {v0, p0, v1}, Lf16/js;-><init>(Lcom/anthropic/claude/code/remote/stores/b;B)V

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/stores/b;->K:Lg12/z;

    const/4 v2, 0x0

    const/4 v3, 0x3

    invoke-static {v1, v2, v2, v0, v3}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BK:Lp90/cx;

    return-void
.end method

.method public final CG(Ljava/lang/String;Lf34/gn;)Ljava/lang/Object;
    .locals 2

    iget-object v0, p2, Lf34/gn;->CH:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p2, Lf34/gn;->CK:Z

    if-eqz v0, :cond_0

    iget-object p1, p2, Lf34/gn;->CG:Ljava/lang/String;

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->CF()V

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BK:Lp90/cx;

    if-eqz v0, :cond_1

    iput-object p1, p2, Lf34/gn;->CG:Ljava/lang/String;

    const/4 v1, 0x1

    iput-boolean v1, p2, Lf34/gn;->CK:Z

    invoke-virtual {v0, p2}, Lp90/cm;->C6(Lp58/f;)Ljava/lang/Object;

    move-result-object p2

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne p2, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BJ:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-nez v0, :cond_2

    sget-object v0, Lp52/b9;->CF:Lp52/b9;

    :cond_2
    return-object v0
.end method

.method public final CH(Lf34/gr;)Ljava/lang/Object;
    .locals 5

    iget-object v3, p1, Lf34/gr;->CG:Ljava/lang/Object;

    sget-object v4, Lp59/b;->CF:Lp59/b;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p1, Lf34/gr;->CJ:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->F:Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    new-instance v1, Lf16/js;

    const/16 v2, 0x11

    invoke-direct {v1, p0, v2}, Lf16/js;-><init>(Lcom/anthropic/claude/code/remote/stores/b;B)V

    const/4 v2, 0x1

    iput-boolean v2, p1, Lf34/gr;->CJ:Z

    invoke-static {v0, v1, p1}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v4, :cond_0

    return-object v4

    :cond_0
    move-object v0, v3

    check-cast v0, Ld27/g;

    invoke-static {v0}, Lc68/p;->B2(Ld27/g;)I

    move-result v1

    const/4 v2, -0x1

    if-eq v1, v2, :cond_5

    if-eqz v1, :cond_2

    sget-object v4, Lg31/j;->CG:Lg31/j;

    sget-object v0, Lg31/l;->B:Lc48/m;

    if-eqz v0, :cond_1

    invoke-virtual {v0, v4}, Lc48/m;->H(Lg31/k;)Z

    move-result v1

    if-eqz v1, :cond_1

    const-string v1, "Claude"

    const-string v2, "The repositories saved on environments could not be read; Auto falls back to the Default"

    invoke-virtual {v0, v4, v1, v2}, Lc48/m;->J(Lg31/k;Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    return-object v3

    :cond_2
    check-cast v0, Ld27/f;

    iget-object v0, v0, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v0, Lj18/tj;

    invoke-virtual {v0}, Lj18/tj;->B38()Ljava/util/List;

    move-result-object v4

    const/16 v0, 0xa

    invoke-static {v4, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-static {v0}, Lp52/bl;->B7(I)I

    move-result v0

    const/16 v1, 0x10

    if-ge v0, v1, :cond_3

    move v0, v1

    :cond_3
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1, v0}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/th;

    invoke-virtual {v0}, Lj18/th;->RW()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0}, Lj18/th;->B38()Ljava/util/List;

    move-result-object v0

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_4
    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BJ:Lh9/cj;

    invoke-virtual {p0, p1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    return-object v3

    :cond_5
    invoke-static {}, Lo80/k;->X()V

    const/4 v0, 0x0

    return-object v0
.end method

.method public final CJ(Ljava/lang/String;Lf34/gr;)Ljava/lang/Object;
    .locals 4

    iget-object v3, p2, Lf34/gr;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p2, Lf34/gr;->CJ:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->F:Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    new-instance v1, Lf34/gp;

    const/4 v2, 0x7

    invoke-direct {v1, p0, p1, v2}, Lf34/gp;-><init>(Lcom/anthropic/claude/code/remote/stores/b;Ljava/lang/String;B)V

    const/4 v2, 0x1

    iput-boolean v2, p2, Lf34/gr;->CJ:Z

    invoke-static {v0, v1, p2}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_0

    return-object v0

    :cond_0
    check-cast v3, Ld27/g;

    invoke-static {v3}, Lf34/g7;->G(Ld27/g;)Lf34/gd;

    move-result-object v0

    return-object v0
.end method

.method public final CK(Z)V
    .locals 8

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B2()Lf34/sv;

    move-result-object v0

    instance-of v1, v0, Lf34/ss;

    if-eqz v1, :cond_0

    check-cast v0, Lf34/ss;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_5

    invoke-virtual {v0}, Lf34/ss;->B38()Lj18/tl;

    move-result-object v6

    if-eqz v6, :cond_5

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BG()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const/4 v0, 0x0

    if-eqz v1, :cond_2

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lj18/tl;

    invoke-virtual {v1}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v6}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    :cond_2
    check-cast v0, Lj18/tl;

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Lj18/tl;->B40()Z

    move-result v1

    if-nez v1, :cond_3

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/code/remote/stores/b;->DJ(Lf34/sv;)V

    return-void

    :cond_3
    invoke-virtual {v0, v6}, Lg51/c;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    new-instance v7, Lf34/ss;

    invoke-direct {v7, v0}, Lf34/ss;-><init>(Lj18/tl;)V

    invoke-virtual {v6}, Lj18/tl;->FH()Lp80/n;

    move-result-object v4

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/16 v5, 0x7ff

    invoke-static/range {v0 .. v5}, Lj18/tl;->B38(Lj18/tl;Ljava/lang/String;Lj18/t5$c;Lj18/d7;Lp80/n;I)Lj18/tl;

    move-result-object v0

    invoke-virtual {v0, v6}, Lg51/c;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    if-nez p1, :cond_4

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B3:Lh9/cj;

    invoke-virtual {p0, v7}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    return-void

    :cond_4
    invoke-virtual {p0, v7}, Lcom/anthropic/claude/code/remote/stores/b;->DJ(Lf34/sv;)V

    :cond_5
    return-void
.end method

.method public final CL(Lf34/sv;)V
    .locals 7

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->L:Lf16/fz;

    iget-object v0, v0, Lf16/fz;->B:Lg21/k;

    sget-object v1, Lf16/cw;->C:Lf16/cw;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lf16/cw;->CC()Lg21/n;

    move-result-object v1

    invoke-static {v0, v1}, Lg21/p;->N(Lg21/r;Lg21/n;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-static {p1}, Lf34/h1;->B(Lf34/sv;)Lf34/dn;

    move-result-object p1

    if-eqz p1, :cond_2

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->M:Lg62/c;

    invoke-interface {v0}, Lg62/c;->D()J

    move-result-wide v0

    new-instance v2, Lf34/kf;

    invoke-direct {v2, p1, v0, v1}, Lf34/kf;-><init>(Lf34/dn;J)V

    invoke-static {v2}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    iget-object p1, p0, Lcom/anthropic/claude/code/remote/stores/b;->D:Lf34/dd;

    iget-object v1, p1, Lf34/dd;->H:Lh9/cj;

    invoke-virtual {v1}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    invoke-static {v0, v1}, Lp52/b2;->CZ(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object v4

    new-instance v5, Ljava/util/HashSet;

    invoke-direct {v5}, Ljava/util/HashSet;-><init>()V

    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v6

    const/4 v3, 0x0

    :cond_0
    :goto_0
    if-ge v3, v6, :cond_1

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v3, v3, 0x1

    move-object v1, v0

    check-cast v1, Lf34/kf;

    invoke-virtual {v1}, Lf34/kf;->B39()Lf34/dn;

    move-result-object v1

    invoke-virtual {v5, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    const/16 v0, 0x14

    invoke-static {p0, v0}, Lp52/b2;->DJ(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v0

    invoke-virtual {p1, v0}, Lf34/dd;->B8(Ljava/util/List;)V

    :cond_2
    return-void
.end method

.method public final CM(Lf34/gq;)Ljava/lang/Object;
    .locals 4

    iget-object v0, p1, Lf34/gq;->CG:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v1, p1, Lf34/gq;->CJ:B

    const/4 v2, 0x1

    if-eqz v1, :cond_0

    if-ne v1, v2, :cond_3

    return-object v0

    :cond_0
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->CF()V

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BR()Z

    move-result v0

    sget-object v3, Lp59/b;->CF:Lp59/b;

    if-eqz v0, :cond_1

    iput-byte v2, p1, Lf34/gq;->CJ:B

    invoke-virtual {p0, p1}, Lcom/anthropic/claude/code/remote/stores/b;->CR(Lp58/f;)Ljava/lang/Object;

    move-result-object p0

    if-eq p0, v3, :cond_2

    return-object p0

    :cond_1
    const/4 v0, 0x2

    iput-byte v0, p1, Lf34/gq;->CJ:B

    invoke-virtual {p0, v2, p1}, Lcom/anthropic/claude/code/remote/stores/b;->C0(ZLp58/f;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v3, :cond_3

    :cond_2
    return-object v3

    :cond_3
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BB()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B7()Ljava/lang/Throwable;

    move-result-object p0

    if-nez p0, :cond_4

    const/4 v1, 0x1

    :cond_4
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public final CN(Lp58/f;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Lf34/gq;

    const/4 v1, 0x3

    invoke-direct {v0, p0, p1, v1}, Lf34/gq;-><init>(Lcom/anthropic/claude/code/remote/stores/b;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/code/remote/stores/b;->CM(Lf34/gq;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final CP(Lf34/gq;)Ljava/lang/Object;
    .locals 6

    iget-object v0, p1, Lf34/gq;->CG:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v1, p1, Lf34/gq;->CJ:B

    const/4 v2, 0x1

    if-eqz v1, :cond_0

    if-ne v1, v2, :cond_4

    return-object v0

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->N:Lf16/b11;

    invoke-virtual {v0}, Lf16/b11;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    sget-object v3, Lp59/b;->CF:Lp59/b;

    if-eqz v0, :cond_6

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BV()Z

    move-result v0

    if-nez v0, :cond_6

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BP()Z

    move-result v0

    if-nez v0, :cond_6

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BL()Lf34/rd;

    move-result-object v0

    invoke-interface {v0}, Lf34/rd;->M()Lf34/sv;

    move-result-object v4

    invoke-static {v4}, Lf16/rj;->V(Lf34/sv;)I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_3

    if-eqz v0, :cond_6

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->L:Lf16/fz;

    invoke-virtual {v0}, Lf16/fz;->BC()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BK()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_3

    :cond_1
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/cj9;

    invoke-virtual {v0}, Lj18/cj9;->B38()Ljava/lang/String;

    move-result-object v0

    move-object v1, v4

    check-cast v1, Lf34/st;

    invoke-virtual {v1}, Lf34/st;->B38()Lj18/cj9;

    move-result-object v1

    invoke-virtual {v1}, Lj18/cj9;->B38()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_3
    const/4 v0, 0x2

    iput-byte v0, p1, Lf34/gq;->CJ:B

    invoke-virtual {p0, v2, p1}, Lcom/anthropic/claude/code/remote/stores/b;->C0(ZLp58/f;)Ljava/lang/Object;

    move-result-object p1

    if-eq p1, v3, :cond_7

    :cond_4
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BB()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_5

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B7()Ljava/lang/Throwable;

    move-result-object p0

    if-nez p0, :cond_5

    const/4 v1, 0x1

    :cond_5
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :cond_6
    :goto_0
    iput-byte v2, p1, Lf34/gq;->CJ:B

    invoke-virtual {p0, p1}, Lcom/anthropic/claude/code/remote/stores/b;->CN(Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_8

    :cond_7
    return-object v3

    :cond_8
    return-object v0
.end method

.method public final CQ(Lf34/gq;)Ljava/lang/Object;
    .locals 6

    iget-object v0, p1, Lf34/gq;->CG:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v1, p1, Lf34/gq;->CJ:B

    const/4 v2, 0x1

    const/4 v3, 0x2

    if-eqz v1, :cond_0

    if-eq v1, v2, :cond_1

    if-eq v1, v3, :cond_4

    return-object v0

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->C2:Lp90/bf;

    sget-object v4, Lp59/b;->CF:Lp59/b;

    if-eqz v0, :cond_3

    iput-byte v2, p1, Lf34/gq;->CJ:B

    invoke-virtual {v0, p1}, Lp90/cm;->V(Lp58/f;)Ljava/lang/Object;

    move-result-object p1

    if-eq p1, v4, :cond_8

    :cond_1
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BB()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B7()Ljava/lang/Throwable;

    move-result-object p0

    if-nez p0, :cond_2

    const/4 v1, 0x1

    :cond_2
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :cond_3
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->C4:Lp90/bf;

    if-eqz v0, :cond_6

    iput-byte v3, p1, Lf34/gq;->CJ:B

    invoke-virtual {v0, p1}, Lp90/cm;->V(Lp58/f;)Ljava/lang/Object;

    move-result-object p1

    if-eq p1, v4, :cond_8

    :cond_4
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BB()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_5

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B7()Ljava/lang/Throwable;

    move-result-object p0

    if-nez p0, :cond_5

    const/4 v1, 0x1

    :cond_5
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :cond_6
    iget-object v3, p0, Lcom/anthropic/claude/code/remote/stores/b;->C0:Lp90/bf;

    const/4 v5, 0x3

    if-nez v3, :cond_7

    new-instance v0, Lf16/js;

    const/16 v1, 0x13

    invoke-direct {v0, p0, v1}, Lf16/js;-><init>(Lcom/anthropic/claude/code/remote/stores/b;B)V

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/stores/b;->K:Lg12/z;

    const/4 v3, 0x0

    invoke-static {v1, v3, v3, v0, v5}, Lp90/b9;->M(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/bf;

    move-result-object v3

    iput-object v3, p0, Lcom/anthropic/claude/code/remote/stores/b;->C0:Lp90/bf;

    new-instance v0, Lf34/gf;

    invoke-direct {v0, p0, v3, v2}, Lf34/gf;-><init>(Lcom/anthropic/claude/code/remote/stores/b;Lp90/bf;B)V

    invoke-virtual {v3, v0}, Lp90/cm;->BM(Lp69/g;)Lp90/bp;

    :cond_7
    iput-byte v5, p1, Lf34/gq;->CJ:B

    invoke-virtual {v3, p1}, Lp90/cm;->V(Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_9

    :cond_8
    return-object v4

    :cond_9
    return-object v0
.end method

.method public final CR(Lp58/f;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Lf34/gq;

    const/4 v1, 0x5

    invoke-direct {v0, p0, p1, v1}, Lf34/gq;-><init>(Lcom/anthropic/claude/code/remote/stores/b;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/code/remote/stores/b;->CQ(Lf34/gq;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final CS(Lf34/gq;)Ljava/lang/Object;
    .locals 7

    iget-object v3, p1, Lf34/gq;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p1, Lf34/gq;->CJ:B

    sget-object v4, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    if-eq v0, v1, :cond_1

    return-object v3

    :cond_0
    iput-byte v1, p1, Lf34/gq;->CJ:B

    invoke-virtual {p0, p1}, Lcom/anthropic/claude/code/remote/stores/b;->CR(Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v4, :cond_7

    :cond_1
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_2

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    :cond_2
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BS()Z

    move-result v0

    if-eqz v0, :cond_3

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :cond_3
    iget-object v3, p0, Lcom/anthropic/claude/code/remote/stores/b;->BT:Lp90/bf;

    iget-object v5, p0, Lcom/anthropic/claude/code/remote/stores/b;->BW:Lh9/cf;

    const/4 v2, 0x2

    if-eqz v3, :cond_5

    iget v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BV:I

    invoke-virtual {v5}, Lh9/cf;->N()I

    move-result v1

    if-eq v0, v1, :cond_4

    const/4 v3, 0x0

    :cond_4
    if-nez v3, :cond_6

    :cond_5
    new-instance v0, Lf16/js;

    const/16 v1, 0x15

    invoke-direct {v0, p0, v1}, Lf16/js;-><init>(Lcom/anthropic/claude/code/remote/stores/b;B)V

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/stores/b;->K:Lg12/z;

    const/4 v3, 0x0

    const/4 v6, 0x3

    invoke-static {v1, v3, v3, v0, v6}, Lp90/b9;->M(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/bf;

    move-result-object v3

    iput-object v3, p0, Lcom/anthropic/claude/code/remote/stores/b;->BT:Lp90/bf;

    invoke-virtual {v5}, Lh9/cf;->N()I

    move-result v0

    iput v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BV:I

    new-instance v0, Lf34/gf;

    invoke-direct {v0, p0, v3, v2}, Lf34/gf;-><init>(Lcom/anthropic/claude/code/remote/stores/b;Lp90/bf;B)V

    invoke-virtual {v3, v0}, Lp90/cm;->BM(Lp69/g;)Lp90/bp;

    :cond_6
    iput-byte v2, p1, Lf34/gq;->CJ:B

    invoke-virtual {v3, p1}, Lp90/cm;->V(Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_8

    :cond_7
    return-object v4

    :cond_8
    return-object v0
.end method

.method public final CT(Ljava/util/Set;)V
    .locals 7

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BG()Ljava/util/List;

    move-result-object v0

    new-instance v4, Ljava/util/HashSet;

    invoke-direct {v4}, Ljava/util/HashSet;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/tl;

    invoke-virtual {v0}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    check-cast p1, Ljava/lang/Iterable;

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_1
    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v0, v6

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v4, v0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/stores/b;->CL:Ljava/util/LinkedHashSet;

    invoke-interface {v1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_3

    return-void

    :cond_3
    new-instance v0, Lf33/qc;

    const/16 v1, 0xf

    invoke-direct {v0, p0, v3, v1}, Lf33/qc;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->K:Lg12/z;

    const/4 v1, 0x0

    const/4 v2, 0x3

    invoke-static {p0, v1, v1, v0, v2}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    return-void
.end method

.method public final CV()V
    .locals 1

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B2()Lf34/sv;

    move-result-object v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B4:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BM:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BL()Lf34/rd;

    move-result-object v0

    invoke-interface {v0}, Lf34/rd;->VN()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B8()Lf34/st;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/code/remote/stores/b;->DJ(Lf34/sv;)V

    :cond_0
    return-void
.end method

.method public final CW(Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;Ld70/v;)Ljava/lang/Enum;
    .locals 11

    .line 1
    sget-object v8, Lf34/nk;->CG:Lf34/nk;

    .line 2
    .line 3
    iget-object v3, p4, Ld70/v;->CG:Ljava/lang/Object;

    .line 4
    .line 5
    sget-object v5, Lp59/b;->CF:Lp59/b;

    .line 6
    .line 7
    iget-byte v0, p4, Ld70/v;->CH:B

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x1

    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    if-eq v0, v2, :cond_1

    .line 14
    .line 15
    iget-object v4, p4, Ld70/v;->CM:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v4, Ljava/util/List;

    .line 18
    .line 19
    const/4 v2, 0x2

    .line 20
    if-eq v0, v2, :cond_0

    .line 21
    .line 22
    iget-object p1, p4, Ld70/v;->CJ:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p1, Ljava/lang/String;

    .line 25
    .line 26
    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 27
    .line 28
    .line 29
    goto/16 :goto_5

    .line 30
    .line 31
    :catch_0
    move-exception v0

    .line 32
    goto/16 :goto_6

    .line 33
    .line 34
    :cond_0
    iget-object p1, p4, Ld70/v;->CJ:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast p1, Ljava/lang/String;

    .line 37
    .line 38
    :try_start_1
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 39
    .line 40
    .line 41
    goto/16 :goto_4

    .line 42
    .line 43
    :cond_1
    iget-object p3, p4, Ld70/v;->CL:Ljava/lang/Object;

    .line 44
    .line 45
    check-cast p3, Ljava/util/ArrayList;

    .line 46
    .line 47
    iget-object p2, p4, Ld70/v;->CK:Ljava/lang/Object;

    .line 48
    .line 49
    check-cast p2, Ljava/util/ArrayList;

    .line 50
    .line 51
    iget-object p1, p4, Ld70/v;->CJ:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast p1, Ljava/lang/String;

    .line 54
    .line 55
    :try_start_2
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 56
    .line 57
    .line 58
    goto :goto_0

    .line 59
    :cond_2
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 60
    .line 61
    .line 62
    :try_start_3
    iput-object p1, p4, Ld70/v;->CJ:Ljava/lang/Object;

    .line 63
    .line 64
    iput-object p2, p4, Ld70/v;->CK:Ljava/lang/Object;

    .line 65
    .line 66
    iput-object p3, p4, Ld70/v;->CL:Ljava/lang/Object;

    .line 67
    .line 68
    iput-byte v2, p4, Ld70/v;->CH:B

    .line 69
    .line 70
    new-instance v0, Lf34/gn;

    .line 71
    .line 72
    const/4 v2, 0x4

    .line 73
    invoke-direct {v0, p0, p4, v2}, Lf34/gn;-><init>(Lcom/anthropic/claude/code/remote/stores/b;Lp58/f;B)V

    .line 74
    .line 75
    .line 76
    invoke-virtual {p0, p1, v0}, Lcom/anthropic/claude/code/remote/stores/b;->CD(Ljava/lang/String;Lf34/gn;)Ljava/lang/Object;

    .line 77
    .line 78
    .line 79
    move-result-object v3

    .line 80
    if-eq v3, v5, :cond_e

    .line 81
    .line 82
    :goto_0
    instance-of v0, v3, Lf34/nn;

    .line 83
    .line 84
    if-eqz v0, :cond_3

    .line 85
    .line 86
    check-cast v3, Lf34/nn;

    .line 87
    .line 88
    goto :goto_1

    .line 89
    :cond_3
    const/4 v3, 0x0

    .line 90
    :goto_1
    if-eqz v3, :cond_c

    .line 91
    .line 92
    invoke-virtual {v3}, Lf34/nn;->B38()Ljava/util/List;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    new-instance v3, Ljava/util/ArrayList;

    .line 97
    .line 98
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 99
    .line 100
    .line 101
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 102
    .line 103
    .line 104
    move-result-object v6

    .line 105
    :goto_2
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 106
    .line 107
    .line 108
    move-result v0

    .line 109
    if-eqz v0, :cond_7

    .line 110
    .line 111
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v7

    .line 115
    move-object v9, v7

    .line 116
    check-cast v9, Lj18/tk;

    .line 117
    .line 118
    if-eqz p3, :cond_4

    .line 119
    .line 120
    invoke-interface {p3}, Ljava/util/Collection;->isEmpty()Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    if-nez v0, :cond_6

    .line 125
    .line 126
    :cond_4
    invoke-virtual {p3}, Ljava/util/ArrayList;->size()I

    .line 127
    .line 128
    .line 129
    move-result v10

    .line 130
    const/4 v4, 0x0

    .line 131
    :cond_5
    if-ge v4, v10, :cond_6

    .line 132
    .line 133
    invoke-virtual {p3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    add-int/lit8 v4, v4, 0x1

    .line 138
    .line 139
    check-cast v0, Lj18/tk;

    .line 140
    .line 141
    invoke-static {v9, v0}, Lf34/j5;->B5(Lj18/tk;Lj18/tk;)Z

    .line 142
    .line 143
    .line 144
    move-result v0

    .line 145
    if-eqz v0, :cond_5

    .line 146
    .line 147
    goto :goto_2

    .line 148
    :cond_6
    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    goto :goto_2

    .line 152
    :cond_7
    new-instance v7, Ljava/util/ArrayList;

    .line 153
    .line 154
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 155
    .line 156
    .line 157
    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    .line 158
    .line 159
    .line 160
    move-result v10

    .line 161
    const/4 v4, 0x0

    .line 162
    :goto_3
    if-ge v4, v10, :cond_a

    .line 163
    .line 164
    invoke-virtual {p2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v9

    .line 168
    add-int/lit8 v4, v4, 0x1

    .line 169
    .line 170
    move-object p3, v9

    .line 171
    check-cast p3, Lj18/tk;

    .line 172
    .line 173
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    if-nez v0, :cond_9

    .line 178
    .line 179
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 180
    .line 181
    .line 182
    move-result v2

    .line 183
    const/4 v6, 0x0

    .line 184
    :cond_8
    if-ge v6, v2, :cond_9

    .line 185
    .line 186
    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 187
    .line 188
    .line 189
    move-result-object v0

    .line 190
    add-int/lit8 v6, v6, 0x1

    .line 191
    .line 192
    check-cast v0, Lj18/tk;

    .line 193
    .line 194
    invoke-static {p3, v0}, Lf34/j5;->B5(Lj18/tk;Lj18/tk;)Z

    .line 195
    .line 196
    .line 197
    move-result v0

    .line 198
    if-eqz v0, :cond_8

    .line 199
    .line 200
    goto :goto_3

    .line 201
    :cond_9
    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    goto :goto_3

    .line 205
    :cond_a
    invoke-static {v3, v7}, Lp52/b2;->CZ(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 206
    .line 207
    .line 208
    move-result-object v4

    .line 209
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->F:Lg12/j;

    .line 210
    .line 211
    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    .line 212
    .line 213
    .line 214
    move-result-object v6

    .line 215
    new-instance v3, Lf34/cr;

    .line 216
    .line 217
    const/4 v0, 0x4

    .line 218
    invoke-direct {v3, p0, p1, v4, v0}, Lf34/cr;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 219
    .line 220
    .line 221
    iput-object p1, p4, Ld70/v;->CJ:Ljava/lang/Object;

    .line 222
    .line 223
    iput-object v1, p4, Ld70/v;->CK:Ljava/lang/Object;

    .line 224
    .line 225
    iput-object v1, p4, Ld70/v;->CL:Ljava/lang/Object;

    .line 226
    .line 227
    iput-object v4, p4, Ld70/v;->CM:Ljava/lang/Object;

    .line 228
    .line 229
    const/4 v0, 0x2

    .line 230
    iput-byte v0, p4, Ld70/v;->CH:B

    .line 231
    .line 232
    invoke-static {v6, v3, p4}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    .line 233
    .line 234
    .line 235
    move-result-object v3

    .line 236
    if-eq v3, v5, :cond_e

    .line 237
    .line 238
    :goto_4
    check-cast v3, Ld27/g;

    .line 239
    .line 240
    invoke-static {v3}, Lc68/p;->B2(Ld27/g;)I

    .line 241
    .line 242
    .line 243
    move-result v0

    .line 244
    const/4 v2, -0x1

    .line 245
    if-eq v0, v2, :cond_10

    .line 246
    .line 247
    if-eqz v0, :cond_d

    .line 248
    .line 249
    sget-object v6, Lg31/j;->CG:Lg31/j;

    .line 250
    .line 251
    sget-object v5, Lg31/l;->B:Lc48/m;

    .line 252
    .line 253
    if-eqz v5, :cond_b

    .line 254
    .line 255
    invoke-virtual {v5, v6}, Lc48/m;->H(Lg31/k;)Z

    .line 256
    .line 257
    .line 258
    move-result v0

    .line 259
    if-eqz v0, :cond_b

    .line 260
    .line 261
    const-string v7, "Claude"

    .line 262
    .line 263
    move-object v0, v3

    .line 264
    check-cast v0, Ld27/d;

    .line 265
    .line 266
    invoke-static {v0}, Lc68/c4;->C(Ld27/d;)Ljava/lang/String;

    .line 267
    .line 268
    .line 269
    move-result-object v9

    .line 270
    new-instance v4, Ljava/lang/StringBuilder;

    .line 271
    .line 272
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 273
    .line 274
    .line 275
    const-string v0, "The repositories of "

    .line 276
    .line 277
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 278
    .line 279
    .line 280
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 281
    .line 282
    .line 283
    const-string v0, " could not be saved: "

    .line 284
    .line 285
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 286
    .line 287
    .line 288
    invoke-virtual {v4, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 289
    .line 290
    .line 291
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    invoke-virtual {v5, v6, v7, v0}, Lc48/m;->J(Lg31/k;Ljava/lang/String;Ljava/lang/String;)V

    .line 296
    .line 297
    .line 298
    :cond_b
    check-cast v3, Ld27/d;

    .line 299
    .line 300
    invoke-static {v3}, Lf34/h1;->G(Ld27/d;)Z

    .line 301
    .line 302
    .line 303
    move-result v0

    .line 304
    if-eqz v0, :cond_c

    .line 305
    .line 306
    sget-object v0, Lf34/nk;->CF:Lf34/nk;
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    .line 307
    .line 308
    return-object v0

    .line 309
    :cond_c
    return-object v8

    .line 310
    :cond_d
    :try_start_4
    iget-object v3, p0, Lcom/anthropic/claude/code/remote/stores/b;->BK:Lp90/cx;

    .line 311
    .line 312
    if-eqz v3, :cond_f

    .line 313
    .line 314
    iput-object p1, p4, Ld70/v;->CJ:Ljava/lang/Object;

    .line 315
    .line 316
    iput-object v1, p4, Ld70/v;->CK:Ljava/lang/Object;

    .line 317
    .line 318
    iput-object v1, p4, Ld70/v;->CL:Ljava/lang/Object;

    .line 319
    .line 320
    iput-object v4, p4, Ld70/v;->CM:Ljava/lang/Object;

    .line 321
    .line 322
    const/4 v0, 0x3

    .line 323
    iput-byte v0, p4, Ld70/v;->CH:B

    .line 324
    .line 325
    invoke-static {v3, p4}, Lp90/b9;->R(Lp90/c7;Lp58/f;)Ljava/lang/Object;

    .line 326
    .line 327
    .line 328
    move-result-object p4
    :try_end_4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 329
    if-ne p4, v5, :cond_f

    .line 330
    .line 331
    :cond_e
    return-object v5

    .line 332
    :cond_f
    :goto_5
    :try_start_5
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BJ:Lh9/cj;

    .line 333
    .line 334
    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    .line 335
    .line 336
    .line 337
    move-result-object v3

    .line 338
    check-cast v3, Ljava/util/Map;

    .line 339
    .line 340
    new-instance v0, Lp51/k;

    .line 341
    .line 342
    invoke-direct {v0, p1, v4}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 343
    .line 344
    .line 345
    invoke-static {v3, v0}, Lp52/bk;->BL(Ljava/util/Map;Lp51/k;)Ljava/util/Map;

    .line 346
    .line 347
    .line 348
    move-result-object v0

    .line 349
    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BJ:Lh9/cj;

    .line 350
    .line 351
    invoke-virtual {p0, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V
    :try_end_5
    .catch Ljava/util/concurrent/CancellationException; {:try_start_5 .. :try_end_5} :catch_1
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0

    .line 352
    .line 353
    .line 354
    return-object v1

    .line 355
    :cond_10
    :try_start_6
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    .line 356
    .line 357
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 358
    .line 359
    .line 360
    throw v0
    :try_end_6
    .catch Ljava/util/concurrent/CancellationException; {:try_start_6 .. :try_end_6} :catch_1
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0

    .line 361
    :goto_6
    sget-object v1, Lg59/b1;->B:Lg59/b1;

    .line 362
    .line 363
    const-string v1, "saveRepositoryEdits threw"

    .line 364
    .line 365
    const/16 v2, 0xc

    .line 366
    .line 367
    const/4 v3, 0x0

    .line 368
    invoke-static {v0, v1, v3, v2}, Lg59/b1;->L(Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;I)V

    .line 369
    .line 370
    .line 371
    return-object v8

    .line 372
    :catch_1
    move-exception v0

    .line 373
    throw v0
.end method

.method public final CX(Ljava/lang/String;Ljava/lang/String;Lj10/fc;Lf34/gn;)Ljava/lang/Object;
    .locals 8

    iget-object v3, p4, Lf34/gn;->CH:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p4, Lf34/gn;->CK:Z

    const/4 v7, 0x1

    if-eqz v0, :cond_0

    iget-object p1, p4, Lf34/gn;->CG:Ljava/lang/String;

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->F:Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v6

    new-instance v0, Lf21/k;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    const/16 v5, 0x14

    invoke-direct/range {v0 .. v5}, Lf21/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object p1, p4, Lf34/gn;->CG:Ljava/lang/String;

    iput-boolean v7, p4, Lf34/gn;->CK:Z

    invoke-static {v6, v0, p4}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    check-cast v3, Ld27/g;

    new-instance v0, Lf19/f5;

    invoke-direct {v0, p0, v7}, Lf19/f5;-><init>(Lcom/anthropic/claude/code/remote/stores/b;B)V

    invoke-virtual {p0, p1, v0}, Lcom/anthropic/claude/code/remote/stores/b;->DG(Ljava/lang/String;Lp69/g;)V

    invoke-static {v3}, Lc68/p;->B2(Ld27/g;)I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_3

    if-eqz v0, :cond_2

    new-instance v0, Lf34/nr;

    check-cast v3, Ld27/d;

    invoke-static {v3}, Lf34/g7;->F(Ld27/d;)Lf34/nq;

    move-result-object v1

    invoke-direct {v0, v1}, Lf34/nr;-><init>(Lf34/nq;)V

    return-object v0

    :cond_2
    new-instance v0, Lf34/ns;

    check-cast v3, Ld27/f;

    iget-object v1, v3, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v1, Lj18/c92;

    invoke-virtual {v1}, Lj18/c92;->B38()Z

    move-result v1

    invoke-direct {v0, v1}, Lf34/ns;-><init>(Z)V

    return-object v0

    :cond_3
    invoke-static {}, Lo80/k;->X()V

    const/4 v0, 0x0

    return-object v0
.end method

.method public final CZ(Z)V
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->C8:Lh9/cj;

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {p0, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public final D(Ljava/lang/String;Lf34/gn;)Ljava/lang/Object;
    .locals 3

    iget-object v1, p2, Lf34/gn;->CH:Ljava/lang/Object;

    iget-boolean v0, p2, Lf34/gn;->CK:Z

    if-eqz v0, :cond_0

    iget-object p1, p2, Lf34/gn;->CG:Ljava/lang/String;

    :try_start_0
    invoke-static {v1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    :cond_0
    invoke-static {v1}, Lp51/j;->F(Ljava/lang/Object;)V

    :try_start_1
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->F:Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v2

    new-instance v1, Lf34/gp;

    const/4 v0, 0x1

    invoke-direct {v1, p0, p1, v0}, Lf34/gp;-><init>(Lcom/anthropic/claude/code/remote/stores/b;Ljava/lang/String;B)V

    iput-object p1, p2, Lf34/gn;->CG:Ljava/lang/String;

    iput-boolean v0, p2, Lf34/gn;->CK:Z

    invoke-static {v2, v1, p2}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v1
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v1, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    :try_start_2
    check-cast v1, Ld27/g;
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_2

    :goto_1
    new-instance v1, Ld27/c;

    invoke-direct {v1, v0}, Ld27/c;-><init>(Ljava/lang/Throwable;)V

    :goto_2
    instance-of v0, v1, Ld27/f;

    if-eqz v0, :cond_2

    invoke-virtual {p0, p1}, Lcom/anthropic/claude/code/remote/stores/b;->N(Ljava/lang/String;)V

    :cond_2
    return-object v1

    :catch_1
    move-exception v0

    throw v0
.end method

.method public final D0(Z)V
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->X:Lh9/cj;

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {p0, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public final D1()V
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->W:Lh9/cj;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p0, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public final D2()V
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->Z:Lh9/cj;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p0, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public final D3(I)V
    .locals 0

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BW:Lh9/cf;

    invoke-virtual {p0, p1}, Lh9/cf;->P(I)V

    return-void
.end method

.method public final D4(Ljava/util/ArrayList;)V
    .locals 5

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->P:Lh9/cj;

    invoke-virtual {v0, p1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v4

    const/4 v2, 0x0

    :cond_0
    :goto_0
    if-ge v2, v4, :cond_1

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v2, v2, 0x1

    move-object v1, v0

    check-cast v1, Lj18/tl;

    invoke-virtual {v1}, Lj18/tl;->B40()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->Q:Lh9/cj;

    invoke-virtual {p0, v3}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public final D5(Z)V
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->T:Lh9/cj;

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {p0, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public final D6(Lf34/gl;)V
    .locals 0

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->R:Lh9/cj;

    invoke-virtual {p0, p1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public final D7(Ljava/lang/Exception;)V
    .locals 4

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B1:Lh9/cj;

    invoke-virtual {v0, p1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->D2()V

    sget-object v3, Lg31/c;->CG:Lg31/c;

    sget-object v0, Lg31/l;->B:Lc48/m;

    if-eqz v0, :cond_0

    invoke-virtual {v0, v3}, Lc48/m;->H(Lg31/k;)Z

    move-result v1

    if-eqz v1, :cond_0

    const-string v1, "Claude"

    const-string v2, "Exception while loading environments: "

    invoke-static {p1, v2, v0, v3, v1}, Ld54/ss;->X(Ljava/lang/Exception;Ljava/lang/String;Lc48/m;Lg31/c;Ljava/lang/String;)V

    :cond_0
    invoke-static {p1}, Lc68/m;->D(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0, p1}, Lcom/anthropic/claude/code/remote/stores/b;->DC(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final D9(Lj18/tl;)Lj18/tl;
    .locals 6

    invoke-virtual {p1}, Lj18/tl;->FH()Lp80/n;

    move-result-object v3

    if-eqz v3, :cond_1

    invoke-virtual {p1}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Lp51/k;

    invoke-direct {v1, v0, v3}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BS:Ljava/util/LinkedHashSet;

    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v3, 0x0

    :cond_0
    if-eqz v3, :cond_1

    sget-object v0, Lp80/j;->CG:Lp80/h;

    sget-object v0, Lp80/m;->CG:Lp80/m;

    const/4 v1, 0x1

    invoke-static {v1, v0}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    invoke-virtual {v3, v0, v1}, Lp80/n;->J(J)Lp80/n;

    move-result-object v4

    move-object v0, p1

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/16 v5, 0x7ff

    invoke-static/range {v0 .. v5}, Lj18/tl;->B38(Lj18/tl;Ljava/lang/String;Lj18/t5$c;Lj18/d7;Lp80/n;I)Lj18/tl;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/anthropic/claude/code/remote/stores/b;->D9(Lj18/tl;)Lj18/tl;

    move-result-object v0

    return-object v0

    :cond_1
    return-object p1
.end method

.method public final DB(Ljava/util/List;)Lf34/sv;
    .locals 5

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BL()Lf34/rd;

    move-result-object v2

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BP()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v2, 0x0

    :cond_0
    sget-object v0, Lf34/r5;->CH:Lf34/r5;

    invoke-static {v2, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_d

    instance-of v0, v2, Lf34/rb;

    nop

    if-nez v0, :cond_d

    invoke-static {p1}, Lf34/jp;->B(Ljava/util/List;)Z

    move-result p1

    if-eqz v2, :cond_2

    invoke-interface {v2}, Lf34/rd;->M()Lf34/sv;

    move-result-object v2

    if-eqz v2, :cond_2

    if-eqz p1, :cond_1

    instance-of v0, v2, Lf34/ss;

    if-eqz v0, :cond_1

    const/4 v2, 0x0

    :cond_1
    if-eqz v2, :cond_2

    return-object v2

    :cond_2
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B0()Lj18/tl;

    move-result-object v0

    if-eqz v0, :cond_4

    if-eqz p1, :cond_3

    const/4 v0, 0x0

    :cond_3
    if-eqz v0, :cond_4

    new-instance v1, Lf34/ss;

    invoke-direct {v1, v0}, Lf34/ss;-><init>(Lj18/tl;)V

    return-object v1

    :cond_4
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B6()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    const/4 v2, 0x0

    const/4 v3, 0x0

    :cond_5
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lj18/tl;

    invoke-static {v1}, Lj18/tn;->M(Lj18/tl;)Z

    move-result v1

    if-nez v1, :cond_5

    move-object v2, v0

    if-eqz v3, :cond_7

    :cond_6
    const/4 v2, 0x0

    goto :goto_1

    :cond_7
    const/4 v3, 0x1

    goto :goto_0

    :cond_8
    if-eqz v3, :cond_6

    :goto_1
    check-cast v2, Lj18/tl;

    const/4 v1, 0x0

    if-eqz v2, :cond_b

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BC()Z

    move-result v0

    if-eqz v0, :cond_9

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BS()Z

    move-result v0

    if-nez v0, :cond_a

    :cond_9
    const/4 v2, 0x0

    :cond_a
    if-eqz v2, :cond_b

    new-instance v1, Lf34/ss;

    invoke-direct {v1, v2}, Lf34/ss;-><init>(Lj18/tl;)V

    :cond_b
    if-eqz v1, :cond_c

    return-object v1

    :cond_c
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B8()Lf34/st;

    move-result-object v0

    return-object v0

    :cond_d
    const/4 v0, 0x0

    return-object v0
.end method

.method public final DC(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 4

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->J:Lg36/r;

    invoke-static {v0}, Lg36/s;->H(Lg36/r;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p2}, Lg59/q;->H(Ljava/lang/Throwable;)Z

    move-result p2

    if-nez p2, :cond_0

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->G:Lc68/b1;

    new-instance v0, Lc70/b6;

    const/16 v1, 0x18

    invoke-direct {v0, p1, v1}, Lc70/b6;-><init>(Ljava/lang/String;B)V

    invoke-static {p0, v0}, Lc68/m;->H(Lc68/b1;Lc70/p;)V

    return-void

    :cond_0
    sget-object v3, Lg31/j;->CG:Lg31/j;

    sget-object v0, Lg31/l;->B:Lc48/m;

    if-eqz v0, :cond_1

    invoke-virtual {v0, v3}, Lc48/m;->H(Lg31/k;)Z

    move-result v1

    if-eqz v1, :cond_1

    const-string v1, "Claude"

    const-string v2, "Environment listing failed offline / server unreachable; skipping *_listing_failed telemetry"

    invoke-virtual {v0, v3, v1, v2}, Lc48/m;->J(Lg31/k;Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    return-void
.end method

.method public final DD(Lf34/g2;Lf34/b4;Ld54/bp4;)Ljava/lang/Object;
    .locals 11

    const-string v0, "updateCloudEnvironment("

    iget-object v1, p3, Ld54/bp4;->CH:Ljava/lang/Object;

    sget-object v2, Lp59/b;->CF:Lp59/b;

    iget-boolean v3, p3, Ld54/bp4;->CJ:Z

    const/4 v4, 0x1

    if-eqz v3, :cond_0

    iget p1, p3, Ld54/bp4;->CG:I

    iget-object p2, p3, Ld54/bp4;->CK:Ljava/lang/Object;

    check-cast p2, Lf34/g2;

    :try_start_0
    invoke-static {v1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    move-object v6, p0

    goto/16 :goto_4

    :cond_0
    invoke-static {v1}, Lp51/j;->F(Ljava/lang/Object;)V

    :try_start_1
    invoke-virtual {p1}, Lf34/g2;->F()Z

    move-result v1

    const/4 v3, 0x0

    if-nez v1, :cond_2

    invoke-virtual {p2}, Lf34/b4;->B39()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lf34/g2;->D()Lf34/b4;

    move-result-object v5

    invoke-virtual {v5}, Lf34/b4;->B39()Ljava/lang/String;

    move-result-object v5

    invoke-static {v1, v5}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    move v10, v3

    goto :goto_1

    :cond_2
    :goto_0
    move v10, v4

    :goto_1
    invoke-virtual {p1}, Lf34/g2;->B()Z

    move-result v1

    if-nez v1, :cond_4

    invoke-virtual {p2}, Lf34/b4;->B38()Lf34/b5;

    move-result-object v1

    invoke-virtual {p1}, Lf34/g2;->D()Lf34/b4;

    move-result-object v5

    invoke-virtual {v5}, Lf34/b4;->B38()Lf34/b5;

    move-result-object v5

    invoke-static {v1, v5}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-virtual {p2}, Lf34/b4;->B40()Ljava/util/Map;

    move-result-object v1

    invoke-virtual {p1}, Lf34/g2;->D()Lf34/b4;

    move-result-object v5

    invoke-virtual {v5}, Lf34/b4;->B40()Ljava/util/Map;

    move-result-object v5

    invoke-static {v1, v5}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    if-eqz v10, :cond_3

    goto :goto_2

    :cond_3
    move v9, v3

    goto :goto_3

    :cond_4
    :goto_2
    move v9, v4

    :goto_3
    if-eqz v9, :cond_5

    invoke-virtual {p1}, Lf34/g2;->G()V

    invoke-virtual {p1}, Lf34/g2;->C()Ljava/lang/String;

    move-result-object v1

    new-instance v3, Lf19/f5;

    invoke-direct {v3, p0, v4}, Lf19/f5;-><init>(Lcom/anthropic/claude/code/remote/stores/b;B)V

    invoke-virtual {p0, v1, v3}, Lcom/anthropic/claude/code/remote/stores/b;->DG(Ljava/lang/String;Lp69/g;)V

    :cond_5
    if-eqz v10, :cond_6

    invoke-virtual {p1}, Lf34/g2;->H()V

    :cond_6
    iget-object v1, p0, Lcom/anthropic/claude/code/remote/stores/b;->F:Lg12/j;

    invoke-interface {v1}, Lg12/j;->C()Lp90/b4;

    move-result-object v1

    new-instance v5, Lf34/h0;

    move-object v6, p0

    move-object v7, p1

    move-object v8, p2

    invoke-direct/range {v5 .. v10}, Lf34/h0;-><init>(Lcom/anthropic/claude/code/remote/stores/b;Lf34/g2;Lf34/b4;ZZ)V

    iput-object v7, p3, Ld54/bp4;->CK:Ljava/lang/Object;

    iput v9, p3, Ld54/bp4;->CG:I

    iput-boolean v4, p3, Ld54/bp4;->CJ:Z

    invoke-static {v1, v5, p3}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v2, :cond_7

    return-object v2

    :cond_7
    move-object p2, v7

    move p1, v9

    :goto_4
    check-cast v1, Ld27/g;

    if-eqz p1, :cond_8

    invoke-virtual {p2}, Lf34/g2;->C()Ljava/lang/String;

    move-result-object p0

    new-instance p1, Lf19/f5;

    invoke-direct {p1, v6, v4}, Lf19/f5;-><init>(Lcom/anthropic/claude/code/remote/stores/b;B)V

    invoke-virtual {v6, p0, p1}, Lcom/anthropic/claude/code/remote/stores/b;->DG(Ljava/lang/String;Lp69/g;)V

    :cond_8
    invoke-static {v1}, Lc68/p;->B2(Ld27/g;)I

    move-result p0

    const/4 p1, -0x1

    if-eq p0, p1, :cond_b

    if-eqz p0, :cond_a

    sget-object p0, Lg31/j;->CG:Lg31/j;

    sget-object p1, Lg31/l;->B:Lc48/m;

    if-eqz p1, :cond_9

    invoke-virtual {p1, p0}, Lc48/m;->H(Lg31/k;)Z

    move-result p3

    if-eqz p3, :cond_9

    const-string p3, "Claude"

    invoke-virtual {p2}, Lf34/g2;->C()Ljava/lang/String;

    move-result-object p2

    move-object v2, v1

    check-cast v2, Ld27/d;

    invoke-static {v2}, Lc68/c4;->C(Ld27/d;)Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, ") failed: "

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p0, p3, p2}, Lc48/m;->J(Lg31/k;Ljava/lang/String;Ljava/lang/String;)V

    :cond_9
    new-instance p0, Lf34/tp;

    move-object p1, v1

    check-cast p1, Ld27/d;

    invoke-static {p1}, Lf34/w;->F(Ld27/d;)Lf34/b2;

    move-result-object p1

    check-cast v1, Ld27/d;

    invoke-static {v1}, Lf34/h1;->H(Ld27/d;)Z

    move-result p2

    invoke-direct {p0, p1, p2}, Lf34/tp;-><init>(Lf34/b2;Z)V

    return-object p0

    :cond_a
    invoke-virtual {p2}, Lf34/g2;->C()Ljava/lang/String;

    move-result-object p0

    new-instance p1, Lf34/cs;

    invoke-direct {p1, v1, v4}, Lf34/cs;-><init>(Ld27/g;B)V

    invoke-virtual {v6, p0, p1}, Lcom/anthropic/claude/code/remote/stores/b;->DG(Ljava/lang/String;Lp69/g;)V

    sget-object p0, Lf34/tq;->CH:Lf34/tq;

    return-object p0

    :cond_b
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Ljava/lang/RuntimeException;-><init>()V

    throw p0
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    :catch_0
    move-exception v0

    move-object p0, v0

    sget-object p1, Lg59/b1;->B:Lg59/b1;

    const/4 p1, 0x0

    const/16 p2, 0xc

    const-string p3, "updateCloudEnvironment threw"

    invoke-static {p0, p3, p1, p2}, Lg59/b1;->L(Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;I)V

    new-instance p0, Lf34/tp;

    invoke-direct {p0}, Lf34/tp;-><init>()V

    return-object p0

    :catch_1
    move-exception v0

    move-object p0, v0

    throw p0
.end method

.method public final DF(Lf34/sv;)V
    .locals 4

    const/4 v3, 0x0

    if-eqz p1, :cond_0

    invoke-static {p1}, Lf34/rj;->P(Lf34/sv;)Ljava/lang/String;

    move-result-object v3

    :cond_0
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B2()Lf34/sv;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-static {v0}, Lf34/rj;->P(Lf34/sv;)Ljava/lang/String;

    move-result-object v1

    :cond_1
    invoke-static {v3, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->J()V

    if-eqz p1, :cond_2

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->D:Lf34/dd;

    iget-object v0, v0, Lf34/dd;->B:Li58/q;

    const-string v1, "auto_environment_settled"

    const/4 v2, 0x1

    invoke-static {v0, v1, v2}, Ld37/b5;->B0(Li58/q;Ljava/lang/String;Z)V

    :cond_2
    invoke-virtual {p0, p1}, Lcom/anthropic/claude/code/remote/stores/b;->CL(Lf34/sv;)V

    :cond_3
    invoke-virtual {p0, p1}, Lcom/anthropic/claude/code/remote/stores/b;->DJ(Lf34/sv;)V

    return-void
.end method

.method public final DG(Ljava/lang/String;Lp69/g;)V
    .locals 5

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BG()Ljava/util/List;

    move-result-object v0

    new-instance v3, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {v0, v1}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v3, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lj18/tl;

    invoke-virtual {v2}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p2, v2}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lj18/tl;

    :cond_0
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-virtual {p0, v3}, Lcom/anthropic/claude/code/remote/stores/b;->D4(Ljava/util/ArrayList;)V

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/code/remote/stores/b;->CK(Z)V

    return-void
.end method

.method public final DH(Z)V
    .locals 2

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BM:Lh9/cj;

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->D:Lf34/dd;

    iget-object v0, p0, Lf34/dd;->B:Li58/q;

    const-string v1, "auto_environment_chosen"

    invoke-static {v0, v1, p1}, Ld37/b5;->B0(Li58/q;Ljava/lang/String;Z)V

    return-void
.end method

.method public final DJ(Lf34/sv;)V
    .locals 2

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B3:Lh9/cj;

    invoke-virtual {v0, p1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B4:Lh9/cj;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->D:Lf34/dd;

    invoke-virtual {v0, p1}, Lf34/dd;->B3(Lf34/sv;)V

    if-eqz p1, :cond_0

    invoke-virtual {p0, v1}, Lcom/anthropic/claude/code/remote/stores/b;->DH(Z)V

    :cond_0
    return-void
.end method

.method public final F(Z)Z
    .locals 1

    if-nez p1, :cond_0

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->N:Lf16/b11;

    invoke-virtual {p0}, Lf16/b11;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    const/4 v0, 0x1

    return v0
.end method

.method public final G(Le90/bg;)Ljava/lang/Object;
    .locals 6

    iget-object v4, p1, Le90/bg;->CG:Ljava/lang/Object;

    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p1, Le90/bg;->CH:B

    iget-object v5, p0, Lcom/anthropic/claude/code/remote/stores/b;->L:Lf16/fz;

    sget-object v3, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    iget-object v2, p1, Le90/bg;->CJ:Ljava/lang/Object;

    check-cast v2, Lp90/bf;

    if-eq v0, v1, :cond_3

    return-object v4

    :cond_0
    invoke-virtual {v5}, Lf16/fz;->BC()Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :cond_1
    iget-object v2, p0, Lcom/anthropic/claude/code/remote/stores/b;->CH:Lp90/bf;

    if-nez v2, :cond_2

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    :cond_2
    iput-object v2, p1, Le90/bg;->CJ:Ljava/lang/Object;

    iput-byte v1, p1, Le90/bg;->CH:B

    invoke-virtual {v2, p1}, Lp90/cm;->C6(Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v3, :cond_5

    :cond_3
    invoke-interface {v2}, Lp90/c7;->isCancelled()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-virtual {v5}, Lf16/fz;->BC()Z

    move-result v0

    xor-int/2addr v0, v1

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :cond_4
    const/4 v0, 0x0

    iput-object v0, p1, Le90/bg;->CJ:Ljava/lang/Object;

    const/4 v0, 0x2

    iput-byte v0, p1, Le90/bg;->CH:B

    invoke-interface {v2, p1}, Lp90/bd;->B(Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_6

    :cond_5
    return-object v3

    :cond_6
    return-object v0
.end method

.method public final H(Lf34/gq;)Ljava/lang/Object;
    .locals 5

    iget-object v3, p1, Lf34/gq;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p1, Lf34/gq;->CJ:B

    sget-object v4, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    if-eq v0, v2, :cond_1

    if-eq v0, v1, :cond_2

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->C2:Lp90/bf;

    if-eqz v0, :cond_1

    iput-byte v2, p1, Lf34/gq;->CJ:B

    invoke-virtual {v0, p1}, Lp90/cm;->V(Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v4, :cond_4

    :cond_1
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->C4:Lp90/bf;

    if-eqz v0, :cond_3

    iput-byte v1, p1, Lf34/gq;->CJ:B

    invoke-virtual {v0, p1}, Lp90/cm;->V(Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v4, :cond_4

    :cond_2
    check-cast v3, Ljava/lang/Boolean;

    :cond_3
    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->C0:Lp90/bf;

    if-eqz p0, :cond_5

    const/4 v0, 0x3

    iput-byte v0, p1, Lf34/gq;->CJ:B

    invoke-virtual {p0, p1}, Lp90/cm;->V(Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_5

    :cond_4
    return-object v4

    :cond_5
    :goto_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public final J()V
    .locals 3

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BH:Lh9/cf;

    invoke-virtual {v0}, Lh9/cf;->N()I

    move-result v1

    add-int/lit8 v1, v1, 0x1

    invoke-virtual {v0, v1}, Lh9/cf;->P(I)V

    invoke-virtual {v0}, Lh9/cf;->N()I

    move-result v0

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->D:Lf34/dd;

    iget-object v1, p0, Lf34/dd;->B:Li58/q;

    invoke-virtual {v1}, Li58/q;->B()Li58/p;

    move-result-object v1

    const-string v2, "default_session_target_changes"

    invoke-virtual {v1, v2, v0}, Li58/p;->F(Ljava/lang/String;I)V

    invoke-virtual {v1}, Li58/p;->B()V

    return-void
.end method

.method public final K(Lf34/b4;Ljava/lang/String;ZLf34/gq;)Ljava/lang/Object;
    .locals 8

    iget-object v3, p4, Lf34/gq;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p4, Lf34/gq;->CJ:B

    sget-object v4, Lf34/f5;->CH:Lf34/f5;

    const/4 v2, 0x1

    const/4 v7, 0x0

    if-eqz v0, :cond_0

    if-eq v0, v2, :cond_1

    return-object v3

    :cond_0
    iget-object v3, p0, Lcom/anthropic/claude/code/remote/stores/b;->BR:Le98/bn;

    sget-object v6, Lp59/b;->CF:Lp59/b;

    if-eqz v3, :cond_7

    invoke-virtual {v3}, Le98/bn;->B8()Lf34/b4;

    move-result-object v0

    invoke-virtual {v0}, Lf34/b4;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Lf34/b4;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-virtual {v3}, Le98/bn;->B8()Lf34/b4;

    move-result-object v0

    invoke-virtual {v0}, Lf34/b4;->B38()Lf34/b5;

    move-result-object v0

    invoke-virtual {p1}, Lf34/b4;->B38()Lf34/b5;

    move-result-object v1

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-virtual {v3}, Le98/bn;->B8()Lf34/b4;

    move-result-object v0

    invoke-virtual {v0}, Lf34/b4;->B40()Ljava/util/Map;

    move-result-object v0

    invoke-virtual {p1}, Lf34/b4;->B40()Ljava/util/Map;

    move-result-object p1

    invoke-static {v0, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-virtual {v3}, Le98/bn;->B6()Lp90/bd;

    move-result-object v0

    iput-byte v2, p4, Lf34/gq;->CJ:B

    check-cast v0, Lp90/bf;

    invoke-virtual {v0, p4}, Lp90/cm;->V(Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v6, :cond_8

    :cond_1
    check-cast v3, Lf34/f9;

    instance-of v0, v3, Lf34/f7;

    if-eqz v0, :cond_2

    check-cast v3, Lf34/f7;

    invoke-static {v3}, Lf34/f7;->B38(Lf34/f7;)Lf34/f7;

    move-result-object v0

    return-object v0

    :cond_2
    instance-of v0, v3, Lf34/f8;

    if-eqz v0, :cond_3

    check-cast v3, Lf34/f8;

    invoke-static {v3}, Lf34/f8;->B38(Lf34/f8;)Lf34/f8;

    move-result-object v0

    return-object v0

    :cond_3
    instance-of v0, v3, Lf34/f6;

    if-eqz v0, :cond_4

    check-cast v3, Lf34/f6;

    invoke-static {v3}, Lf34/f6;->B38(Lf34/f6;)Lf34/f6;

    move-result-object v0

    return-object v0

    :cond_4
    invoke-static {v3, v4}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    return-object v3

    :cond_5
    invoke-static {}, Lo80/k;->X()V

    return-object v7

    :cond_6
    return-object v4

    :cond_7
    new-instance v0, Ld37/hw;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move v4, p3

    const/16 v5, 0x1d

    invoke-direct/range {v0 .. v5}, Ld37/hw;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZB)V

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/stores/b;->K:Lg12/z;

    const/4 v2, 0x3

    invoke-static {v1, v7, v7, v0, v2}, Lp90/b9;->M(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/bf;

    move-result-object v3

    new-instance v0, Le98/bn;

    const/16 v1, 0xc

    invoke-direct {v0, p1, v3, v1}, Le98/bn;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BR:Le98/bn;

    new-instance v0, Lf34/gf;

    invoke-direct {v0, p0, v3, v2}, Lf34/gf;-><init>(Lcom/anthropic/claude/code/remote/stores/b;Lp90/bf;B)V

    invoke-virtual {v3, v0}, Lp90/cm;->BM(Lp69/g;)Lp90/bp;

    const/4 v0, 0x2

    iput-byte v0, p4, Lf34/gq;->CJ:B

    invoke-virtual {v3, p4}, Lp90/cm;->V(Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v6, :cond_9

    :cond_8
    return-object v6

    :cond_9
    return-object v0
.end method

.method public final L(Ljava/lang/String;Ljava/lang/String;Lf34/gr;)Ljava/lang/Enum;
    .locals 4

    iget-object v3, p3, Lf34/gr;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p3, Lf34/gr;->CJ:Z

    const/4 v2, 0x0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->F:Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    new-instance v1, Lf34/gs;

    invoke-direct {v1, p0, p1, p2, v2}, Lf34/gs;-><init>(Lcom/anthropic/claude/code/remote/stores/b;Ljava/lang/String;Ljava/lang/String;B)V

    const/4 v3, 0x1

    iput-boolean v3, p3, Lf34/gr;->CJ:Z

    invoke-static {v0, v1, p3}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_0

    return-object v0

    :cond_0
    instance-of v0, v3, Ld27/d;

    if-eqz v0, :cond_1

    check-cast v3, Ld27/d;

    goto :goto_0

    :cond_1
    const/4 v3, 0x0

    :goto_0
    if-eqz v3, :cond_2

    invoke-static {v3}, Lf34/g7;->D(Ld27/d;)Lf34/fc;

    move-result-object v0

    return-object v0

    :cond_2
    return-object v2
.end method

.method public final M(Lf33/cj0;)Ljava/lang/Object;
    .locals 6

    iget-object v3, p1, Lf33/cj0;->CG:Ljava/lang/Object;

    iget-boolean v0, p1, Lf33/cj0;->CH:Z

    iget-object v4, p0, Lcom/anthropic/claude/code/remote/stores/b;->V:Lh9/cj;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    iget-object v5, p1, Lf33/cj0;->CJ:Ljava/lang/Object;

    check-cast v5, Lcom/anthropic/claude/code/remote/stores/b;

    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_4

    :catch_0
    move-exception v0

    goto :goto_2

    :catch_1
    move-exception v0

    goto :goto_3

    :cond_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    :try_start_1
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->L:Lf16/fz;

    invoke-virtual {v0}, Lf16/fz;->BC()Z

    move-result v0

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/code/remote/stores/b;->P(Z)V

    iput-object p0, p1, Lf33/cj0;->CJ:Ljava/lang/Object;

    iput-boolean v1, p1, Lf33/cj0;->CH:Z

    new-instance v0, Lf34/gn;

    const/4 v2, 0x2

    invoke-direct {v0, p0, p1, v2}, Lf34/gn;-><init>(Lcom/anthropic/claude/code/remote/stores/b;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/code/remote/stores/b;->V(Lf34/gn;)Ljava/lang/Object;

    move-result-object v3
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    sget-object v0, Lp59/b;->CF:Lp59/b;

    move-object v5, p0

    if-ne v3, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    :try_start_2
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iput-boolean v0, v5, Lcom/anthropic/claude/code/remote/stores/b;->C6:Z

    iget-boolean v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->C6:Z

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->CF()V

    :cond_2
    iget-boolean v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->C6:Z

    if-eqz v0, :cond_3

    invoke-virtual {p0, v1}, Lcom/anthropic/claude/code/remote/stores/b;->D0(Z)V

    goto :goto_1

    :cond_3
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->D1()V

    :goto_1
    iget-boolean v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->C6:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v4, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    return-object v0

    :goto_2
    :try_start_3
    invoke-virtual {p0, v0}, Lcom/anthropic/claude/code/remote/stores/b;->D7(Ljava/lang/Exception;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->D1()V

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    invoke-virtual {v4, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    return-object v0

    :goto_3
    :try_start_4
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :goto_4
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {v4, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    throw v0
.end method

.method public final N(Ljava/lang/String;)V
    .locals 9

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B4()Ljava/util/Map;

    move-result-object v0

    new-instance v3, Ljava/util/LinkedHashMap;

    invoke-interface {v0}, Ljava/util/Map;->size()I

    move-result v1

    invoke-static {v1}, Lp52/bl;->B7(I)I

    move-result v1

    invoke-direct {v3, v1}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_0
    :goto_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lj18/d59;

    invoke-virtual {v1}, Lj18/d59;->M4()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    invoke-interface {v3, v7, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_2
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B7:Lh9/cj;

    invoke-virtual {v0, v3}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B4()Ljava/util/Map;

    move-result-object v0

    new-instance v3, Ljava/util/LinkedHashMap;

    invoke-interface {v0}, Ljava/util/Map;->size()I

    move-result v1

    invoke-static {v1}, Lp52/bl;->B7(I)I

    move-result v1

    invoke-direct {v3, v1}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {v3, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    :cond_3
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B6:Lh9/cj;

    invoke-virtual {v0, v3}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    iget-object v5, p0, Lcom/anthropic/claude/code/remote/stores/b;->B9:Lh9/cj;

    invoke-virtual {v5}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map;

    const/4 v4, 0x0

    if-eqz v3, :cond_6

    new-instance v4, Ljava/util/LinkedHashMap;

    invoke-interface {v3}, Ljava/util/Map;->size()I

    move-result v0

    invoke-static {v0}, Lp52/bl;->B7(I)I

    move-result v0

    invoke-direct {v4, v0}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-interface {v3}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_3
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v8

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_4
    :goto_4
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lj18/d59;

    invoke-virtual {v1}, Lj18/d59;->M4()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_5
    invoke-interface {v4, v8, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    :cond_6
    invoke-virtual {v5, v4}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    iget-object v3, p0, Lcom/anthropic/claude/code/remote/stores/b;->BD:Ljava/util/Map;

    new-instance v0, Lk32/f5;

    invoke-direct {v0, p1}, Lk32/f5;-><init>(Ljava/lang/String;)V

    iget v1, p0, Lcom/anthropic/claude/code/remote/stores/b;->BB:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    new-instance v2, Lp51/k;

    invoke-direct {v2, v0, v1}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v3, v2}, Lp52/bk;->BL(Ljava/util/Map;Lp51/k;)Ljava/util/Map;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BD:Ljava/util/Map;

    return-void
.end method

.method public final P(Z)V
    .locals 3

    if-nez p1, :cond_1

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->CH:Lp90/bf;

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0, v2}, Lp90/cm;->J(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    sget-object v0, Lp52/b9;->CF:Lp52/b9;

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/stores/b;->S:Lh9/cj;

    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B2()Lf34/sv;

    move-result-object v0

    instance-of v0, v0, Lf34/st;

    if-eqz v0, :cond_1

    invoke-virtual {p0, v2}, Lcom/anthropic/claude/code/remote/stores/b;->DJ(Lf34/sv;)V

    :cond_1
    return-void
.end method

.method public final Q(Lf34/gr;)Ljava/lang/Object;
    .locals 6

    iget-object v3, p1, Lf34/gr;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p1, Lf34/gr;->CJ:Z

    sget-object v4, Lp51/b2;->B:Lp51/b2;

    if-nez v0, :cond_2

    iget-boolean v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->C7:Z

    if-nez v0, :cond_7

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BS()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B6()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lj18/tn;->B(Ljava/util/List;)Lj18/tl;

    move-result-object v0

    if-nez v0, :cond_7

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B6()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_7

    :cond_0
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/tl;

    invoke-static {v0}, Lj18/tn;->H(Lj18/tl;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v2, 0x1

    iput-boolean v2, p0, Lcom/anthropic/claude/code/remote/stores/b;->C7:Z

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->F:Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v0

    new-instance v1, Lf16/js;

    const/4 v3, 0x5

    invoke-direct {v1, p0, v3}, Lf16/js;-><init>(Lcom/anthropic/claude/code/remote/stores/b;B)V

    iput-boolean v2, p1, Lf34/gr;->CJ:Z

    invoke-static {v0, v1, p1}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_2

    return-object v0

    :cond_2
    check-cast v3, Ld27/g;

    invoke-static {v3}, Lc68/p;->B2(Ld27/g;)I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, -0x1

    if-eq v0, v2, :cond_6

    if-eqz v0, :cond_5

    move-object v5, v3

    check-cast v5, Ld27/d;

    invoke-static {v5}, Ld27/n;->S(Ld27/d;)Z

    move-result v0

    if-nez v0, :cond_4

    instance-of v0, v3, Ld27/b;

    if-eqz v0, :cond_3

    check-cast v3, Ld27/b;

    iget-object v0, v3, Ld27/b;->CG:Lcom/anthropic/claude/api/errors/b;

    invoke-static {v0}, Lf34/h1;->F(Lcom/anthropic/claude/api/errors/b;)Z

    move-result v0

    if-nez v0, :cond_4

    :cond_3
    invoke-static {v5}, Lf34/h1;->M(Ld27/d;)Z

    move-result v0

    if-nez v0, :cond_4

    const-string v0, "ensure_default failed"

    const/16 v2, 0xe

    invoke-static {v5, v0, v1, v2}, Li93/m;->BK(Ld27/d;Ljava/lang/String;Ljava/util/Map;I)V

    return-object v4

    :cond_4
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    invoke-static {v5}, Lc68/c4;->D(Ld27/d;)[Lg59/b2;

    move-result-object v0

    const/4 v1, 0x3

    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lg59/b2;

    const-string v1, "Log"

    const-string v2, "ensure_default declined, as expected"

    invoke-static {v2, v0, v1}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    return-object v4

    :cond_5
    move-object v0, v3

    check-cast v0, Ld27/f;

    iget-object v1, v0, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v1, Lj18/tl;

    invoke-virtual {p0, v1}, Lcom/anthropic/claude/code/remote/stores/b;->BW(Lj18/tl;)V

    iget-object v0, v0, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v0, Lj18/tl;

    invoke-virtual {v0}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Lf31/kb;

    const/16 v2, 0x1d

    invoke-direct {v1, p0, v3, v2}, Lf31/kb;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {p0, v0, v1}, Lcom/anthropic/claude/code/remote/stores/b;->DG(Ljava/lang/String;Lp69/g;)V

    return-object v4

    :cond_6
    invoke-static {}, Lo80/k;->X()V

    return-object v1

    :cond_7
    return-object v4
.end method

.method public final R(Ljava/lang/String;)Lf34/gk;
    .locals 3

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BG()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v0, v1

    check-cast v0, Lj18/tl;

    invoke-virtual {v0}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    :cond_1
    check-cast v1, Lj18/tl;

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BN:Lh9/cj;

    if-nez v1, :cond_2

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lj18/tl;

    :cond_2
    if-eqz v1, :cond_3

    new-instance v0, Lf34/gh;

    invoke-direct {v0, v1}, Lf34/gh;-><init>(Lj18/tl;)V

    return-object v0

    :cond_3
    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    sget-object v0, Lf34/gj;->CH:Lf34/gj;

    return-object v0

    :cond_4
    sget-object v0, Lf34/gg;->CH:Lf34/gg;

    return-object v0
.end method

.method public final S(Ld38/g1;)Ljava/lang/Object;
    .locals 14

    .line 1
    sget-object v7, Lg31/c;->CG:Lg31/c;

    .line 2
    .line 3
    iget-object v4, p1, Ld38/g1;->CH:Ljava/lang/Object;

    .line 4
    .line 5
    sget-object v9, Lp59/b;->CF:Lp59/b;

    .line 6
    .line 7
    iget-byte v0, p1, Ld38/g1;->CJ:B

    .line 8
    .line 9
    const-string v10, "Claude"

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    iget v6, p1, Ld38/g1;->CG:I

    .line 17
    .line 18
    iget-object v5, p1, Ld38/g1;->CL:Ljava/lang/Object;

    .line 19
    .line 20
    check-cast v5, Ljava/util/ArrayList;

    .line 21
    .line 22
    iget-object v3, p1, Ld38/g1;->CK:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v3, Ld27/g;

    .line 25
    .line 26
    :try_start_0
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    .line 28
    .line 29
    goto/16 :goto_4

    .line 30
    .line 31
    :catchall_0
    move-exception v0

    .line 32
    goto/16 :goto_11

    .line 33
    .line 34
    :catch_0
    move-exception v3

    .line 35
    goto/16 :goto_e

    .line 36
    .line 37
    :catch_1
    move-exception v0

    .line 38
    goto/16 :goto_10

    .line 39
    .line 40
    :cond_0
    :try_start_1
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    .line 42
    .line 43
    goto :goto_0

    .line 44
    :cond_1
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    :try_start_2
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->F:Lg12/j;

    .line 48
    .line 49
    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    .line 50
    .line 51
    .line 52
    move-result-object v3

    .line 53
    new-instance v0, Lf16/js;

    .line 54
    .line 55
    const/4 v2, 0x6

    .line 56
    invoke-direct {v0, p0, v2}, Lf16/js;-><init>(Lcom/anthropic/claude/code/remote/stores/b;B)V

    .line 57
    .line 58
    .line 59
    iput-byte v1, p1, Ld38/g1;->CJ:B

    .line 60
    .line 61
    invoke-static {v3, v0, p1}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v4

    .line 65
    if-eq v4, v9, :cond_d

    .line 66
    .line 67
    :goto_0
    move-object v3, v4

    .line 68
    check-cast v3, Ld27/g;

    .line 69
    .line 70
    invoke-static {v3}, Lc70/wq;->R(Ld27/g;)I

    .line 71
    .line 72
    .line 73
    move-result v0
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 74
    const/4 v2, -0x1

    .line 75
    if-eq v0, v2, :cond_23

    .line 76
    .line 77
    if-eqz v0, :cond_6

    .line 78
    .line 79
    const-string v6, "Failed to load environments: "

    .line 80
    .line 81
    if-eq v0, v1, :cond_3

    .line 82
    .line 83
    move-object v0, v3

    .line 84
    :try_start_3
    check-cast v0, Ld27/c;

    .line 85
    .line 86
    iget-object v0, v0, Ld27/c;->B:Ljava/lang/Throwable;

    .line 87
    .line 88
    iget-object v1, p0, Lcom/anthropic/claude/code/remote/stores/b;->B1:Lh9/cj;

    .line 89
    .line 90
    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->D2()V

    .line 94
    .line 95
    .line 96
    sget-object v4, Lg31/l;->B:Lc48/m;

    .line 97
    .line 98
    if-eqz v4, :cond_2

    .line 99
    .line 100
    invoke-virtual {v4, v7}, Lc48/m;->H(Lg31/k;)Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-eqz v0, :cond_2

    .line 105
    .line 106
    move-object v0, v3

    .line 107
    check-cast v0, Ld27/c;

    .line 108
    .line 109
    iget-object v0, v0, Ld27/c;->B:Ljava/lang/Throwable;

    .line 110
    .line 111
    invoke-static {v0}, Lf07/bb;->BN(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 112
    .line 113
    .line 114
    move-result-object v0

    .line 115
    invoke-virtual {v6, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 116
    .line 117
    .line 118
    move-result-object v0

    .line 119
    invoke-virtual {v4, v7, v10, v0}, Lc48/m;->J(Lg31/k;Ljava/lang/String;Ljava/lang/String;)V

    .line 120
    .line 121
    .line 122
    :cond_2
    check-cast v3, Ld27/c;

    .line 123
    .line 124
    iget-object v0, v3, Ld27/c;->B:Ljava/lang/Throwable;

    .line 125
    .line 126
    invoke-static {v0}, Lc68/m;->D(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v1

    .line 130
    invoke-virtual {p0, v1, v0}, Lcom/anthropic/claude/code/remote/stores/b;->DC(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 131
    .line 132
    .line 133
    :goto_1
    const/4 v0, 0x0

    .line 134
    goto/16 :goto_d

    .line 135
    .line 136
    :cond_3
    move-object v0, v3

    .line 137
    check-cast v0, Ld27/b;

    .line 138
    .line 139
    iget-object v0, v0, Ld27/b;->CG:Lcom/anthropic/claude/api/errors/b;

    .line 140
    .line 141
    invoke-virtual {v0}, Lcom/anthropic/claude/api/errors/b;->M()Ljava/lang/String;

    .line 142
    .line 143
    .line 144
    move-result-object v0

    .line 145
    if-nez v0, :cond_4

    .line 146
    .line 147
    move-object v0, v3

    .line 148
    check-cast v0, Ld27/b;

    .line 149
    .line 150
    iget-object v0, v0, Ld27/b;->CG:Lcom/anthropic/claude/api/errors/b;

    .line 151
    .line 152
    invoke-virtual {v0}, Lcom/anthropic/claude/api/errors/b;->toString()Ljava/lang/String;

    .line 153
    .line 154
    .line 155
    move-result-object v0

    .line 156
    :cond_4
    new-instance v4, Ljava/lang/Exception;

    .line 157
    .line 158
    invoke-direct {v4, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 159
    .line 160
    .line 161
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B1:Lh9/cj;

    .line 162
    .line 163
    invoke-virtual {v0, v4}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->D2()V

    .line 167
    .line 168
    .line 169
    sget-object v5, Lg31/l;->B:Lc48/m;

    .line 170
    .line 171
    if-eqz v5, :cond_5

    .line 172
    .line 173
    invoke-virtual {v5, v7}, Lc48/m;->H(Lg31/k;)Z

    .line 174
    .line 175
    .line 176
    move-result v0

    .line 177
    if-eqz v0, :cond_5

    .line 178
    .line 179
    move-object v0, v3

    .line 180
    check-cast v0, Ld27/b;

    .line 181
    .line 182
    iget-object v0, v0, Ld27/b;->CG:Lcom/anthropic/claude/api/errors/b;

    .line 183
    .line 184
    new-instance v1, Ljava/lang/StringBuilder;

    .line 185
    .line 186
    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    invoke-virtual {v5, v7, v10, v0}, Lc48/m;->J(Lg31/k;Ljava/lang/String;Ljava/lang/String;)V

    .line 197
    .line 198
    .line 199
    :cond_5
    check-cast v3, Ld27/d;

    .line 200
    .line 201
    invoke-static {v3}, Lc68/c4;->C(Ld27/d;)Ljava/lang/String;

    .line 202
    .line 203
    .line 204
    move-result-object v0

    .line 205
    invoke-virtual {p0, v0, v4}, Lcom/anthropic/claude/code/remote/stores/b;->DC(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 206
    .line 207
    .line 208
    goto :goto_1

    .line 209
    :cond_6
    move-object v0, v3

    .line 210
    :try_start_4
    check-cast v0, Ld27/f;

    .line 211
    .line 212
    iget-object v0, v0, Ld27/f;->CG:Ljava/lang/Object;

    .line 213
    .line 214
    check-cast v0, Lj18/tg;

    .line 215
    .line 216
    invoke-virtual {v0}, Lj18/tg;->B39()Ljava/util/List;

    .line 217
    .line 218
    .line 219
    move-result-object v6

    .line 220
    new-instance v4, Ljava/util/HashSet;

    .line 221
    .line 222
    invoke-direct {v4}, Ljava/util/HashSet;-><init>()V

    .line 223
    .line 224
    .line 225
    new-instance v5, Ljava/util/ArrayList;

    .line 226
    .line 227
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 228
    .line 229
    .line 230
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 231
    .line 232
    .line 233
    move-result-object v6

    .line 234
    :cond_7
    :goto_2
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 235
    .line 236
    .line 237
    move-result v0
    :try_end_4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 238
    if-eqz v0, :cond_8

    .line 239
    .line 240
    :try_start_5
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 241
    .line 242
    .line 243
    move-result-object v8

    .line 244
    move-object v0, v8

    .line 245
    check-cast v0, Lj18/tl;

    .line 246
    .line 247
    invoke-virtual {v0}, Lj18/tl;->RW()Ljava/lang/String;

    .line 248
    .line 249
    .line 250
    move-result-object v0

    .line 251
    invoke-virtual {v4, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 252
    .line 253
    .line 254
    move-result v0

    .line 255
    if-eqz v0, :cond_7

    .line 256
    .line 257
    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_5
    .catch Ljava/util/concurrent/CancellationException; {:try_start_5 .. :try_end_5} :catch_1
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 258
    .line 259
    .line 260
    goto :goto_2

    .line 261
    :cond_8
    move-object v0, v3

    .line 262
    :try_start_6
    check-cast v0, Ld27/f;

    .line 263
    .line 264
    iget-object v0, v0, Ld27/f;->CG:Ljava/lang/Object;

    .line 265
    .line 266
    check-cast v0, Lj18/tg;

    .line 267
    .line 268
    invoke-virtual {v0}, Lj18/tg;->B40()Z

    .line 269
    .line 270
    .line 271
    move-result v11

    .line 272
    xor-int/lit8 v6, v11, 0x1

    .line 273
    .line 274
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B2()Lf34/sv;

    .line 275
    .line 276
    .line 277
    move-result-object v4

    .line 278
    instance-of v0, v4, Lf34/ss;
    :try_end_6
    .catch Ljava/util/concurrent/CancellationException; {:try_start_6 .. :try_end_6} :catch_1
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 279
    .line 280
    if-eqz v0, :cond_9

    .line 281
    .line 282
    :try_start_7
    check-cast v4, Lf34/ss;

    .line 283
    .line 284
    goto :goto_3

    .line 285
    :cond_9
    const/4 v4, 0x0

    .line 286
    :goto_3
    const/4 v8, 0x0

    .line 287
    if-eqz v4, :cond_a

    .line 288
    .line 289
    invoke-virtual {v4}, Lf34/ss;->B38()Lj18/tl;

    .line 290
    .line 291
    .line 292
    move-result-object v0

    .line 293
    if-eqz v0, :cond_a

    .line 294
    .line 295
    invoke-virtual {v0}, Lj18/tl;->RW()Ljava/lang/String;

    .line 296
    .line 297
    .line 298
    move-result-object v8

    .line 299
    :cond_a
    if-eqz v11, :cond_f

    .line 300
    .line 301
    if-eqz v8, :cond_f

    .line 302
    .line 303
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 304
    .line 305
    .line 306
    move-result v0

    .line 307
    if-nez v0, :cond_c

    .line 308
    .line 309
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 310
    .line 311
    .line 312
    move-result v11

    .line 313
    const/4 v4, 0x0

    .line 314
    :cond_b
    if-ge v4, v11, :cond_c

    .line 315
    .line 316
    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    add-int/2addr v4, v1

    .line 321
    check-cast v0, Lj18/tl;

    .line 322
    .line 323
    invoke-virtual {v0}, Lj18/tl;->RW()Ljava/lang/String;

    .line 324
    .line 325
    .line 326
    move-result-object v0

    .line 327
    invoke-static {v0, v8}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 328
    .line 329
    .line 330
    move-result v0

    .line 331
    if-eqz v0, :cond_b

    .line 332
    .line 333
    goto :goto_5

    .line 334
    :cond_c
    iput-object v3, p1, Ld38/g1;->CK:Ljava/lang/Object;

    .line 335
    .line 336
    iput-object v5, p1, Ld38/g1;->CL:Ljava/lang/Object;

    .line 337
    .line 338
    iput v6, p1, Ld38/g1;->CG:I

    .line 339
    .line 340
    const/4 v0, 0x2

    .line 341
    iput-byte v0, p1, Ld38/g1;->CJ:B

    .line 342
    .line 343
    new-instance v0, Ld71/l;

    .line 344
    .line 345
    const/4 v1, 0x7

    .line 346
    invoke-direct {v0, p0, p1, v1}, Ld71/l;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 347
    .line 348
    .line 349
    const/4 v1, 0x0

    .line 350
    invoke-virtual {p0, v8, v1, v0}, Lcom/anthropic/claude/code/remote/stores/b;->B5(Ljava/lang/String;ZLd71/l;)Ljava/lang/Object;

    .line 351
    .line 352
    .line 353
    move-result-object v4
    :try_end_7
    .catch Ljava/util/concurrent/CancellationException; {:try_start_7 .. :try_end_7} :catch_1
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 354
    if-ne v4, v9, :cond_e

    .line 355
    .line 356
    :cond_d
    return-object v9

    .line 357
    :cond_e
    :goto_4
    :try_start_8
    check-cast v4, Lj18/tl;
    :try_end_8
    .catch Ljava/util/concurrent/CancellationException; {:try_start_8 .. :try_end_8} :catch_1
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_0
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 358
    .line 359
    goto :goto_6

    .line 360
    :cond_f
    :goto_5
    const/4 v4, 0x0

    .line 361
    :goto_6
    :try_start_9
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B2()Lf34/sv;

    .line 362
    .line 363
    .line 364
    move-result-object v8

    .line 365
    instance-of v0, v8, Lf34/ss;
    :try_end_9
    .catch Ljava/util/concurrent/CancellationException; {:try_start_9 .. :try_end_9} :catch_1
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_0
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    .line 366
    .line 367
    if-eqz v0, :cond_10

    .line 368
    .line 369
    :try_start_a
    check-cast v8, Lf34/ss;

    .line 370
    .line 371
    goto :goto_7

    .line 372
    :cond_10
    const/4 v8, 0x0

    .line 373
    :goto_7
    const/4 v1, 0x0

    .line 374
    if-eqz v8, :cond_11

    .line 375
    .line 376
    invoke-virtual {v8}, Lf34/ss;->B38()Lj18/tl;

    .line 377
    .line 378
    .line 379
    move-result-object v0

    .line 380
    if-eqz v0, :cond_11

    .line 381
    .line 382
    invoke-virtual {v0}, Lj18/tl;->RW()Ljava/lang/String;

    .line 383
    .line 384
    .line 385
    move-result-object v1

    .line 386
    :cond_11
    if-eqz v4, :cond_12

    .line 387
    .line 388
    invoke-virtual {v4}, Lj18/tl;->RW()Ljava/lang/String;

    .line 389
    .line 390
    .line 391
    move-result-object v0

    .line 392
    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 393
    .line 394
    .line 395
    move-result v0

    .line 396
    if-nez v0, :cond_13

    .line 397
    .line 398
    :cond_12
    const/4 v4, 0x0

    .line 399
    :cond_13
    const/4 v8, 0x0

    .line 400
    if-eqz v4, :cond_15

    .line 401
    .line 402
    invoke-virtual {v4}, Lj18/tl;->D()Lj18/tc;

    .line 403
    .line 404
    .line 405
    move-result-object v0

    .line 406
    sget-object v1, Lj18/tc;->CF:Lj18/tc;

    .line 407
    .line 408
    move-object v2, v4

    .line 409
    if-eq v0, v1, :cond_14

    .line 410
    .line 411
    const/4 v2, 0x0

    .line 412
    :cond_14
    if-eqz v2, :cond_15

    .line 413
    .line 414
    invoke-virtual {v2}, Lj18/tl;->RW()Ljava/lang/String;

    .line 415
    .line 416
    .line 417
    move-result-object v8
    :try_end_a
    .catch Ljava/util/concurrent/CancellationException; {:try_start_a .. :try_end_a} :catch_1
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_0
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 418
    :cond_15
    :try_start_b
    iput-object v8, p0, Lcom/anthropic/claude/code/remote/stores/b;->BZ:Ljava/lang/String;

    .line 419
    .line 420
    invoke-static {v4}, Lp52/v;->V(Ljava/lang/Object;)Ljava/util/List;

    .line 421
    .line 422
    .line 423
    move-result-object v0

    .line 424
    invoke-static {v5, v0}, Lp52/b2;->CZ(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 425
    .line 426
    .line 427
    move-result-object p1

    .line 428
    move-object v0, v3

    .line 429
    check-cast v0, Ld27/f;

    .line 430
    .line 431
    iget-object v4, v0, Ld27/f;->CG:Ljava/lang/Object;

    .line 432
    .line 433
    check-cast v4, Lj18/tg;

    .line 434
    .line 435
    invoke-virtual {v4}, Lj18/tg;->B44()Z

    .line 436
    .line 437
    .line 438
    move-result v0
    :try_end_b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_b .. :try_end_b} :catch_1
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_0
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    .line 439
    const/4 v8, 0x0

    .line 440
    if-eqz v0, :cond_16

    .line 441
    .line 442
    :try_start_c
    new-instance v8, Lf34/gl;

    .line 443
    .line 444
    invoke-virtual {v4}, Lj18/tg;->B38()Ljava/lang/Boolean;

    .line 445
    .line 446
    .line 447
    move-result-object v0

    .line 448
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 449
    .line 450
    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 451
    .line 452
    .line 453
    move-result v9

    .line 454
    invoke-virtual {v4}, Lj18/tg;->B42()Ljava/lang/Boolean;

    .line 455
    .line 456
    .line 457
    move-result-object v0

    .line 458
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 459
    .line 460
    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 461
    .line 462
    .line 463
    move-result v0

    .line 464
    xor-int/lit8 v0, v0, 0x1

    .line 465
    .line 466
    invoke-virtual {v4}, Lj18/tg;->B43()Ljava/lang/String;

    .line 467
    .line 468
    .line 469
    move-result-object v1

    .line 470
    invoke-direct {v8, v1, v9, v0}, Lf34/gl;-><init>(Ljava/lang/String;ZZ)V
    :try_end_c
    .catch Ljava/util/concurrent/CancellationException; {:try_start_c .. :try_end_c} :catch_1
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_0
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    .line 471
    .line 472
    .line 473
    :cond_16
    :try_start_d
    invoke-virtual {p0, v8}, Lcom/anthropic/claude/code/remote/stores/b;->D6(Lf34/gl;)V

    .line 474
    .line 475
    .line 476
    new-instance v8, Ljava/util/ArrayList;

    .line 477
    .line 478
    const/16 v0, 0xa

    .line 479
    .line 480
    invoke-static {p1, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    .line 481
    .line 482
    .line 483
    move-result v0

    .line 484
    invoke-direct {v8, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 485
    .line 486
    .line 487
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 488
    .line 489
    .line 490
    move-result v9
    :try_end_d
    .catch Ljava/util/concurrent/CancellationException; {:try_start_d .. :try_end_d} :catch_1
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_0
    .catchall {:try_start_d .. :try_end_d} :catchall_1

    .line 491
    const/4 v4, 0x0

    .line 492
    :goto_8
    if-ge v4, v9, :cond_17

    .line 493
    .line 494
    :try_start_e
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 495
    .line 496
    .line 497
    move-result-object v0

    .line 498
    add-int/lit8 v4, v4, 0x1

    .line 499
    .line 500
    check-cast v0, Lj18/tl;

    .line 501
    .line 502
    invoke-virtual {p0, v0}, Lcom/anthropic/claude/code/remote/stores/b;->D9(Lj18/tl;)Lj18/tl;

    .line 503
    .line 504
    .line 505
    move-result-object v0

    .line 506
    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_e
    .catch Ljava/util/concurrent/CancellationException; {:try_start_e .. :try_end_e} :catch_1
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_0
    .catchall {:try_start_e .. :try_end_e} :catchall_0

    .line 507
    .line 508
    .line 509
    goto :goto_8

    .line 510
    :cond_17
    :try_start_f
    invoke-virtual {p0, v8}, Lcom/anthropic/claude/code/remote/stores/b;->D4(Ljava/util/ArrayList;)V

    .line 511
    .line 512
    .line 513
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BF:Lh9/cj;

    .line 514
    .line 515
    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    .line 516
    .line 517
    .line 518
    move-result-object v4

    .line 519
    check-cast v4, Ljava/util/Set;

    .line 520
    .line 521
    check-cast v4, Ljava/lang/Iterable;

    .line 522
    .line 523
    new-instance v8, Ljava/util/HashSet;

    .line 524
    .line 525
    invoke-direct {v8}, Ljava/util/HashSet;-><init>()V

    .line 526
    .line 527
    .line 528
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 529
    .line 530
    .line 531
    move-result-object v11

    .line 532
    :cond_18
    :goto_9
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 533
    .line 534
    .line 535
    move-result v0

    .line 536
    if-eqz v0, :cond_1a

    .line 537
    .line 538
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 539
    .line 540
    .line 541
    move-result-object v12

    .line 542
    move-object v13, v12

    .line 543
    check-cast v13, Ljava/lang/String;

    .line 544
    .line 545
    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    .line 546
    .line 547
    .line 548
    move-result v0

    .line 549
    if-nez v0, :cond_18

    .line 550
    .line 551
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 552
    .line 553
    .line 554
    move-result v2

    .line 555
    const/4 v4, 0x0

    .line 556
    :cond_19
    if-ge v4, v2, :cond_18

    .line 557
    .line 558
    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 559
    .line 560
    .line 561
    move-result-object v9

    .line 562
    add-int/lit8 v4, v4, 0x1

    .line 563
    .line 564
    check-cast v9, Lj18/tl;

    .line 565
    .line 566
    invoke-virtual {v9}, Lj18/tl;->RW()Ljava/lang/String;

    .line 567
    .line 568
    .line 569
    move-result-object v0

    .line 570
    invoke-static {v0, v13}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 571
    .line 572
    .line 573
    move-result v0

    .line 574
    if-eqz v0, :cond_19

    .line 575
    .line 576
    invoke-static {v9}, Lj18/tn;->L(Lj18/tl;)Z

    .line 577
    .line 578
    .line 579
    move-result v0

    .line 580
    if-eqz v0, :cond_19

    .line 581
    .line 582
    invoke-virtual {v8, v12}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 583
    .line 584
    .line 585
    goto :goto_9

    .line 586
    :catchall_1
    move-exception v0

    .line 587
    goto/16 :goto_11

    .line 588
    .line 589
    :cond_1a
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BF:Lh9/cj;

    .line 590
    .line 591
    invoke-virtual {v0, v8}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    .line 592
    .line 593
    .line 594
    const/4 v0, 0x0

    .line 595
    if-eqz v6, :cond_1b

    .line 596
    .line 597
    const/4 v0, 0x1

    .line 598
    :cond_1b
    iget-object v1, p0, Lcom/anthropic/claude/code/remote/stores/b;->B2:Lh9/cj;

    .line 599
    .line 600
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 601
    .line 602
    .line 603
    move-result-object v0

    .line 604
    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    .line 605
    .line 606
    .line 607
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BF()I

    .line 608
    .line 609
    .line 610
    move-result v0

    .line 611
    add-int/lit8 v0, v0, 0x1

    .line 612
    .line 613
    invoke-virtual {p0, v0}, Lcom/anthropic/claude/code/remote/stores/b;->D3(I)V

    .line 614
    .line 615
    .line 616
    check-cast v3, Ld27/f;

    .line 617
    .line 618
    iget-object v0, v3, Ld27/f;->CG:Ljava/lang/Object;

    .line 619
    .line 620
    check-cast v0, Lj18/tg;

    .line 621
    .line 622
    invoke-virtual {v0}, Lj18/tg;->B41()Ljava/lang/String;

    .line 623
    .line 624
    .line 625
    move-result-object v0

    .line 626
    if-nez v0, :cond_1c

    .line 627
    .line 628
    invoke-static {v5}, Lp52/b2;->CF(Ljava/util/List;)Ljava/lang/Object;

    .line 629
    .line 630
    .line 631
    move-result-object v1

    .line 632
    check-cast v1, Lj18/tl;

    .line 633
    .line 634
    const/4 v0, 0x0

    .line 635
    if-eqz v1, :cond_1c

    .line 636
    .line 637
    invoke-virtual {v1}, Lj18/tl;->RW()Ljava/lang/String;

    .line 638
    .line 639
    .line 640
    move-result-object v0

    .line 641
    :cond_1c
    iput-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BX:Ljava/lang/String;

    .line 642
    .line 643
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B5:Lh9/cj;

    .line 644
    .line 645
    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    .line 646
    .line 647
    .line 648
    move-result-object v8

    .line 649
    check-cast v8, Ljava/util/Set;

    .line 650
    .line 651
    new-instance v4, Ljava/util/LinkedHashSet;

    .line 652
    .line 653
    invoke-direct {v4}, Ljava/util/LinkedHashSet;-><init>()V

    .line 654
    .line 655
    .line 656
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 657
    .line 658
    .line 659
    move-result v9

    .line 660
    const/4 v3, 0x0

    .line 661
    :goto_a
    if-ge v3, v9, :cond_1d

    .line 662
    .line 663
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 664
    .line 665
    .line 666
    move-result-object v0

    .line 667
    add-int/lit8 v3, v3, 0x1

    .line 668
    .line 669
    check-cast v0, Lj18/tl;

    .line 670
    .line 671
    invoke-virtual {v0}, Lj18/tl;->RW()Ljava/lang/String;

    .line 672
    .line 673
    .line 674
    move-result-object v0

    .line 675
    invoke-interface {v4, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    .line 676
    .line 677
    .line 678
    goto :goto_a

    .line 679
    :cond_1d
    invoke-static {v8, v4}, Lp52/bs;->B6(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;

    .line 680
    .line 681
    .line 682
    move-result-object v0

    .line 683
    iget-object v1, p0, Lcom/anthropic/claude/code/remote/stores/b;->B5:Lh9/cj;

    .line 684
    .line 685
    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    .line 686
    .line 687
    .line 688
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B4:Lh9/cj;

    .line 689
    .line 690
    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    .line 691
    .line 692
    .line 693
    move-result-object v0

    .line 694
    check-cast v0, Ljava/lang/String;

    .line 695
    .line 696
    if-eqz v0, :cond_1e

    .line 697
    .line 698
    invoke-virtual {p0, v0}, Lcom/anthropic/claude/code/remote/stores/b;->BX(Ljava/lang/String;)Lf34/sv;

    .line 699
    .line 700
    .line 701
    move-result-object v0

    .line 702
    if-eqz v0, :cond_1e

    .line 703
    .line 704
    invoke-virtual {p0, v0}, Lcom/anthropic/claude/code/remote/stores/b;->DJ(Lf34/sv;)V

    .line 705
    .line 706
    .line 707
    :cond_1e
    const/4 v0, 0x1

    .line 708
    invoke-virtual {p0, v0}, Lcom/anthropic/claude/code/remote/stores/b;->CK(Z)V

    .line 709
    .line 710
    .line 711
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B2()Lf34/sv;

    .line 712
    .line 713
    .line 714
    move-result-object v4

    .line 715
    if-eqz v4, :cond_20

    .line 716
    .line 717
    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    .line 718
    .line 719
    .line 720
    move-result v0

    .line 721
    if-nez v0, :cond_20

    .line 722
    .line 723
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 724
    .line 725
    .line 726
    move-result v8

    .line 727
    const/4 v3, 0x0

    .line 728
    :cond_1f
    if-ge v3, v8, :cond_20

    .line 729
    .line 730
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 731
    .line 732
    .line 733
    move-result-object v0

    .line 734
    add-int/lit8 v3, v3, 0x1

    .line 735
    .line 736
    check-cast v0, Lj18/tl;

    .line 737
    .line 738
    invoke-virtual {v0}, Lj18/tl;->RW()Ljava/lang/String;

    .line 739
    .line 740
    .line 741
    move-result-object v0

    .line 742
    invoke-static {v4}, Lf34/rj;->P(Lf34/sv;)Ljava/lang/String;

    .line 743
    .line 744
    .line 745
    move-result-object v1

    .line 746
    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 747
    .line 748
    .line 749
    move-result v0

    .line 750
    if-eqz v0, :cond_1f

    .line 751
    .line 752
    goto :goto_b

    .line 753
    :cond_20
    const/4 v4, 0x0

    .line 754
    :goto_b
    invoke-virtual {p0, v4}, Lcom/anthropic/claude/code/remote/stores/b;->CL(Lf34/sv;)V

    .line 755
    .line 756
    .line 757
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B1:Lh9/cj;

    .line 758
    .line 759
    const/4 v1, 0x0

    .line 760
    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    .line 761
    .line 762
    .line 763
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->D2()V

    .line 764
    .line 765
    .line 766
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->L:Lf16/fz;

    .line 767
    .line 768
    invoke-virtual {v0}, Lf16/fz;->T()Z

    .line 769
    .line 770
    .line 771
    move-result v0

    .line 772
    if-eqz v0, :cond_21

    .line 773
    .line 774
    if-eqz v6, :cond_22

    .line 775
    .line 776
    iget-object v3, p0, Lcom/anthropic/claude/code/remote/stores/b;->D:Lf34/dd;

    .line 777
    .line 778
    invoke-static {v5}, Lf34/j5;->B7(Ljava/util/List;)Ljava/util/ArrayList;

    .line 779
    .line 780
    .line 781
    move-result-object v0

    .line 782
    iget-object v1, p0, Lcom/anthropic/claude/code/remote/stores/b;->M:Lg62/c;

    .line 783
    .line 784
    invoke-interface {v1}, Lg62/c;->D()J

    .line 785
    .line 786
    .line 787
    move-result-wide v1

    .line 788
    invoke-virtual {v3, v0, v1, v2}, Lf34/dd;->Z(Ljava/util/ArrayList;J)V

    .line 789
    .line 790
    .line 791
    goto :goto_c

    .line 792
    :cond_21
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->L:Lf16/fz;

    .line 793
    .line 794
    invoke-virtual {v0}, Lf16/fz;->L()Z

    .line 795
    .line 796
    .line 797
    move-result v0

    .line 798
    if-eqz v0, :cond_22

    .line 799
    .line 800
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->D:Lf34/dd;

    .line 801
    .line 802
    sget-object v1, Lp52/b9;->CF:Lp52/b9;

    .line 803
    .line 804
    invoke-virtual {v0, v1}, Lf34/dd;->B9(Ljava/util/List;)V
    :try_end_f
    .catch Ljava/util/concurrent/CancellationException; {:try_start_f .. :try_end_f} :catch_1
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_0
    .catchall {:try_start_f .. :try_end_f} :catchall_1

    .line 805
    .line 806
    .line 807
    :cond_22
    :goto_c
    const/4 v0, 0x1

    .line 808
    :goto_d
    const/4 v1, 0x0

    .line 809
    iput-boolean v1, p0, Lcom/anthropic/claude/code/remote/stores/b;->C6:Z

    .line 810
    .line 811
    goto :goto_f

    .line 812
    :cond_23
    :try_start_10
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    .line 813
    .line 814
    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    .line 815
    .line 816
    .line 817
    throw v0
    :try_end_10
    .catch Ljava/util/concurrent/CancellationException; {:try_start_10 .. :try_end_10} :catch_1
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_0
    .catchall {:try_start_10 .. :try_end_10} :catchall_1

    .line 818
    :goto_e
    :try_start_11
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B1:Lh9/cj;

    .line 819
    .line 820
    invoke-virtual {v0, v3}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    .line 821
    .line 822
    .line 823
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->D2()V

    .line 824
    .line 825
    .line 826
    sget-object v5, Lg31/l;->B:Lc48/m;

    .line 827
    .line 828
    if-eqz v5, :cond_24

    .line 829
    .line 830
    invoke-virtual {v5, v7}, Lc48/m;->H(Lg31/k;)Z

    .line 831
    .line 832
    .line 833
    move-result v0

    .line 834
    if-eqz v0, :cond_24

    .line 835
    .line 836
    invoke-static {v3}, Lf07/bb;->BN(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 837
    .line 838
    .line 839
    move-result-object v6

    .line 840
    new-instance v4, Ljava/lang/StringBuilder;

    .line 841
    .line 842
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 843
    .line 844
    .line 845
    const-string v0, "Exception while loading environments: "

    .line 846
    .line 847
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 848
    .line 849
    .line 850
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 851
    .line 852
    .line 853
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 854
    .line 855
    .line 856
    move-result-object v0

    .line 857
    invoke-virtual {v5, v7, v10, v0}, Lc48/m;->J(Lg31/k;Ljava/lang/String;Ljava/lang/String;)V

    .line 858
    .line 859
    .line 860
    :cond_24
    invoke-static {v3}, Lc68/m;->D(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 861
    .line 862
    .line 863
    move-result-object v0

    .line 864
    invoke-virtual {p0, v0, v3}, Lcom/anthropic/claude/code/remote/stores/b;->DC(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_1

    .line 865
    .line 866
    .line 867
    const/4 v0, 0x0

    .line 868
    iput-boolean v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->C6:Z

    .line 869
    .line 870
    :goto_f
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 871
    .line 872
    .line 873
    move-result-object v0

    .line 874
    return-object v0

    .line 875
    :goto_10
    :try_start_12
    throw v0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_1

    .line 876
    :goto_11
    const/4 v1, 0x0

    .line 877
    iput-boolean v1, p0, Lcom/anthropic/claude/code/remote/stores/b;->C6:Z

    .line 878
    .line 879
    throw v0
.end method

.method public final T(Ljava/lang/String;)V
    .locals 4

    invoke-virtual {p0, p1}, Lcom/anthropic/claude/code/remote/stores/b;->R(Ljava/lang/String;)Lf34/gk;

    move-result-object v3

    instance-of v0, v3, Lf34/gh;

    if-eqz v0, :cond_0

    check-cast v3, Lf34/gh;

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    if-eqz v3, :cond_1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BN:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    invoke-virtual {v3}, Lf34/gh;->B38()Lj18/tl;

    move-result-object v1

    new-instance v2, Lp51/k;

    invoke-direct {v2, p1, v1}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v0, v2}, Lp52/bk;->BL(Ljava/util/Map;Lp51/k;)Ljava/util/Map;

    move-result-object v0

    invoke-virtual {p0, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    return-void

    :cond_1
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BP:Ljava/util/LinkedHashSet;

    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    return-void

    :cond_2
    new-instance v0, Lf34/gp;

    const/4 v1, 0x3

    invoke-direct {v0, p0, p1, v1}, Lf34/gp;-><init>(Lcom/anthropic/claude/code/remote/stores/b;Ljava/lang/String;B)V

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/stores/b;->K:Lg12/z;

    const/4 v2, 0x0

    invoke-static {p0, v2, v2, v0, v1}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    return-void
.end method

.method public final V(Lf34/gn;)Ljava/lang/Object;
    .locals 4

    iget-object v2, p1, Lf34/gn;->CH:Ljava/lang/Object;

    invoke-static {v2}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p1, Lf34/gn;->CK:Z

    if-eqz v0, :cond_0

    iget-object v3, p1, Lf34/gn;->CG:Ljava/lang/String;

    goto :goto_1

    :cond_0
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B2()Lf34/sv;

    move-result-object v0

    instance-of v1, v0, Lf34/ss;

    if-eqz v1, :cond_1

    check-cast v0, Lf34/ss;

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    const/4 v3, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lf34/ss;->B38()Lj18/tl;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v3

    :cond_2
    iput-object v3, p1, Lf34/gn;->CG:Ljava/lang/String;

    const/4 v0, 0x1

    iput-boolean v0, p1, Lf34/gn;->CK:Z

    new-instance v0, Ld38/g1;

    const/16 v1, 0x8

    invoke-direct {v0, p0, p1, v1}, Ld38/g1;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/code/remote/stores/b;->S(Ld38/g1;)Ljava/lang/Object;

    move-result-object v2

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v2, v0, :cond_3

    return-object v0

    :cond_3
    :goto_1
    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_4

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    :cond_4
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B2()Lf34/sv;

    move-result-object v0

    instance-of v1, v0, Lf34/ss;

    if-eqz v1, :cond_5

    check-cast v0, Lf34/ss;

    goto :goto_2

    :cond_5
    const/4 v0, 0x0

    :goto_2
    if-eqz v0, :cond_a

    invoke-virtual {v0}, Lf34/ss;->B38()Lj18/tl;

    move-result-object p1

    if-eqz p1, :cond_a

    invoke-virtual {p1}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BS()Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BG()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_6

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_8

    :cond_6
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_7
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/tl;

    invoke-virtual {v0}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    goto :goto_3

    :cond_8
    invoke-static {p1}, Lj18/tn;->M(Lj18/tl;)Z

    move-result v0

    if-nez v0, :cond_9

    invoke-virtual {p1}, Lj18/tl;->D()Lj18/tc;

    move-result-object v0

    sget-object v1, Lj18/tc;->CF:Lj18/tc;

    if-ne v0, v1, :cond_a

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->H:Lf16/b11;

    invoke-virtual {v0}, Lf16/b11;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_a

    :cond_9
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/code/remote/stores/b;->DJ(Lf34/sv;)V

    :cond_a
    :goto_3
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0
.end method

.method public final W(Lf34/gw;)Ljava/lang/Object;
    .locals 13

    iget-object v4, p1, Lf34/gw;->CL:Ljava/lang/Object;

    sget-object v10, Lp59/b;->CF:Lp59/b;

    iget-boolean v0, p1, Lf34/gw;->CN:Z

    const-string v11, "Claude"

    const/4 v12, 0x1

    if-eqz v0, :cond_0

    iget v6, p1, Lf34/gw;->CH:I

    iget v8, p1, Lf34/gw;->CG:I

    iget v7, p1, Lf34/gw;->CF:I

    iget-object v3, p1, Lf34/gw;->CK:Ljava/util/List;

    iget-object v5, p1, Lf34/gw;->CJ:Lp70/b7;

    :try_start_0
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v3

    goto/16 :goto_7

    :cond_0
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BW:Lh9/cf;

    invoke-virtual {v0}, Lh9/cf;->N()I

    move-result v7

    new-instance v5, Lp70/b7;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BX:Ljava/lang/String;

    if-nez v0, :cond_1

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    :cond_1
    iput-object v0, v5, Lp70/b7;->CF:Ljava/lang/Object;

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    const/4 v6, 0x0

    const/16 v8, 0x32

    :goto_0
    if-ge v6, v8, :cond_15

    :try_start_1
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->F:Lg12/j;

    invoke-interface {v0}, Lg12/j;->C()Lp90/b4;

    move-result-object v9

    new-instance v4, Lf34/fw;

    const/4 v0, 0x3

    invoke-direct {v4, p0, v5, v0}, Lf34/fw;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object v5, p1, Lf34/gw;->CJ:Lp70/b7;

    iput-object v3, p1, Lf34/gw;->CK:Ljava/util/List;

    iput v7, p1, Lf34/gw;->CF:I

    iput v8, p1, Lf34/gw;->CG:I

    iput v6, p1, Lf34/gw;->CH:I

    iput-boolean v12, p1, Lf34/gw;->CN:Z

    invoke-static {v9, v4, p1}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v4
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    if-ne v4, v10, :cond_2

    return-object v10

    :cond_2
    :goto_1
    :try_start_2
    check-cast v4, Ld27/g;
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    invoke-static {v4}, Lc68/p;->B2(Ld27/g;)I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_13

    if-eqz v0, :cond_4

    sget-object v5, Lg31/j;->CG:Lg31/j;

    sget-object v3, Lg31/l;->B:Lc48/m;

    if-eqz v3, :cond_3

    invoke-virtual {v3, v5}, Lc48/m;->H(Lg31/k;)Z

    move-result v0

    if-eqz v0, :cond_3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "fetchPagesAfterFirst: a later page failed: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v5, v11, v0}, Lc48/m;->J(Lg31/k;Ljava/lang/String;Ljava/lang/String;)V

    :cond_3
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    :cond_4
    check-cast v4, Ld27/f;

    iget-object v9, v4, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v9, Lj18/tg;

    invoke-virtual {v9}, Lj18/tg;->B39()Ljava/util/List;

    move-result-object v0

    invoke-static {v3, v0}, Lp52/b7;->BB(Ljava/util/Collection;Ljava/lang/Iterable;)V

    invoke-virtual {v9}, Lj18/tg;->B40()Z

    move-result v0

    if-nez v0, :cond_f

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->BW:Lh9/cf;

    invoke-virtual {v0}, Lh9/cf;->N()I

    move-result v0

    if-eq v0, v7, :cond_5

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    :cond_5
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BG()Ljava/util/List;

    move-result-object v0

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_6
    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_9

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v6, v5

    check-cast v6, Lj18/tl;

    invoke-virtual {v6}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/stores/b;->BZ:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_6

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_7
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/tl;

    invoke-virtual {v0}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v6}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    :cond_8
    invoke-virtual {p1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_9
    new-instance v5, Ljava/util/LinkedHashSet;

    invoke-direct {v5}, Ljava/util/LinkedHashSet;-><init>()V

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v6

    const/4 v4, 0x0

    :goto_3
    if-ge v4, v6, :cond_a

    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/2addr v4, v12

    check-cast v0, Lj18/tl;

    invoke-virtual {v0}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v5, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_a
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_b
    :goto_4
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_c

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lj18/tl;

    invoke-virtual {v1}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v5, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_b

    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_c
    invoke-static {p1, v4}, Lp52/b2;->CZ(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object v5

    new-instance v6, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {v5, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v6, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v7

    const/4 v4, 0x0

    :goto_5
    if-ge v4, v7, :cond_d

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/2addr v4, v12

    check-cast v0, Lj18/tl;

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/code/remote/stores/b;->D9(Lj18/tl;)Lj18/tl;

    move-result-object v0

    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_d
    invoke-virtual {p0, v6}, Lcom/anthropic/claude/code/remote/stores/b;->D4(Ljava/util/ArrayList;)V

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B2:Lh9/cj;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/stores/b;->B5:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Set;

    new-instance v4, Ljava/util/LinkedHashSet;

    invoke-direct {v4}, Ljava/util/LinkedHashSet;-><init>()V

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_e

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/tl;

    invoke-virtual {v0}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v4, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_6

    :cond_e
    invoke-static {v5, v4}, Lp52/bs;->B6(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v0

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/stores/b;->B5:Lh9/cj;

    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    invoke-virtual {p0, v12}, Lcom/anthropic/claude/code/remote/stores/b;->CK(Z)V

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :cond_f
    invoke-virtual {v9}, Lj18/tg;->B41()Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_11

    invoke-virtual {v9}, Lj18/tg;->B39()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lp52/b2;->CF(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/tl;

    const/4 v4, 0x0

    if-eqz v0, :cond_10

    invoke-virtual {v0}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v4

    :cond_10
    if-nez v4, :cond_11

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    :cond_11
    iget-object v0, v5, Lp70/b7;->CF:Ljava/lang/Object;

    invoke-virtual {v4, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_12

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    :cond_12
    iput-object v4, v5, Lp70/b7;->CF:Ljava/lang/Object;

    add-int/2addr v6, v12

    goto/16 :goto_0

    :cond_13
    invoke-static {}, Lo80/k;->X()V

    const/4 v0, 0x0

    return-object v0

    :goto_7
    sget-object v0, Lg31/c;->CG:Lg31/c;

    sget-object v1, Lg31/l;->B:Lc48/m;

    if-eqz v1, :cond_14

    invoke-virtual {v1, v0}, Lc48/m;->H(Lg31/k;)Z

    move-result v2

    if-eqz v2, :cond_14

    const-string v2, "fetchPagesAfterFirst threw: "

    invoke-static {v3, v2, v1, v0, v11}, Ld54/ss;->X(Ljava/lang/Exception;Ljava/lang/String;Lc48/m;Lg31/c;Ljava/lang/String;)V

    :cond_14
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    :catch_1
    move-exception v0

    throw v0

    :cond_15
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0
.end method

.method public final X(Ljava/lang/String;Le90/bg;)Ljava/lang/Object;
    .locals 6

    iget-object v3, p2, Le90/bg;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p2, Le90/bg;->CH:B

    sget-object v4, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    if-eq v0, v2, :cond_4

    iget-object v0, p2, Le90/bg;->CJ:Ljava/lang/Object;

    check-cast v0, Lj18/tl;

    return-object v0

    :cond_0
    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BG()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_2

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Lj18/tl;

    invoke-virtual {v0}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_2
    check-cast v3, Lj18/tl;

    if-eqz v3, :cond_3

    invoke-virtual {v3}, Lj18/tl;->B40()Z

    move-result v0

    if-eqz v0, :cond_8

    return-object v3

    :cond_3
    iput-byte v2, p2, Le90/bg;->CH:B

    new-instance v0, Ld71/l;

    const/4 v2, 0x7

    invoke-direct {v0, p0, p2, v2}, Ld71/l;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, p1, v1, v0}, Lcom/anthropic/claude/code/remote/stores/b;->B5(Ljava/lang/String;ZLd71/l;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v4, :cond_6

    :cond_4
    check-cast v3, Lj18/tl;

    if-eqz v3, :cond_8

    invoke-virtual {v3}, Lj18/tl;->B40()Z

    move-result v0

    if-nez v0, :cond_5

    const/4 v3, 0x0

    :cond_5
    if-eqz v3, :cond_8

    invoke-static {v3}, Lj18/tn;->M(Lj18/tl;)Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-virtual {v3}, Lj18/tl;->RW()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp52/v;->B1(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    iput-object v3, p2, Le90/bg;->CJ:Ljava/lang/Object;

    const/4 v1, 0x2

    iput-byte v1, p2, Le90/bg;->CH:B

    new-instance v1, Ld54/bp4;

    const/16 v2, 0x9

    invoke-direct {v1, p0, p2, v2}, Ld54/bp4;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v0, v1}, Lcom/anthropic/claude/code/remote/stores/b;->C2(Ljava/util/Set;Ld54/bp4;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_7

    :cond_6
    return-object v4

    :cond_7
    return-object v3

    :cond_8
    return-object v1
.end method

.method public final Z()Z
    .locals 1

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BB()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->B7()Ljava/lang/Throwable;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/stores/b;->BS()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

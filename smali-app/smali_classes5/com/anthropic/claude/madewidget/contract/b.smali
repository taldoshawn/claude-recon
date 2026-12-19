.class public final Lcom/anthropic/claude/madewidget/contract/b;
.super Lg51/c;
.source "SourceFile"


# instance fields
.field public final B:Ljava/util/List;

.field public final C:Ljava/util/Set;

.field public final D:Ljava/util/Set;

.field public final F:Z

.field public final G:Z

.field public final H:Z

.field public final J:I

.field public final K:I

.field public final L:Z

.field public final M:Lh88/cp;

.field public final N:Z

.field public final P:Lh88/cp;

.field public final Q:I

.field public final R:I

.field public final S:Ljava/util/Set;


# direct methods
.method public constructor <init>(Ljava/util/List;Ljava/util/Set;Ljava/util/Set;ZZZIIZLh88/cp;ZLh88/cp;IILjava/util/Set;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/madewidget/contract/b;->B:Ljava/util/List;

    iput-object p2, p0, Lcom/anthropic/claude/madewidget/contract/b;->C:Ljava/util/Set;

    iput-object p3, p0, Lcom/anthropic/claude/madewidget/contract/b;->D:Ljava/util/Set;

    iput-boolean p4, p0, Lcom/anthropic/claude/madewidget/contract/b;->F:Z

    iput-boolean p5, p0, Lcom/anthropic/claude/madewidget/contract/b;->G:Z

    iput-boolean p6, p0, Lcom/anthropic/claude/madewidget/contract/b;->H:Z

    iput p7, p0, Lcom/anthropic/claude/madewidget/contract/b;->J:I

    iput p8, p0, Lcom/anthropic/claude/madewidget/contract/b;->K:I

    iput-boolean p9, p0, Lcom/anthropic/claude/madewidget/contract/b;->L:Z

    iput-object p10, p0, Lcom/anthropic/claude/madewidget/contract/b;->M:Lh88/cp;

    iput-boolean p11, p0, Lcom/anthropic/claude/madewidget/contract/b;->N:Z

    iput-object p12, p0, Lcom/anthropic/claude/madewidget/contract/b;->P:Lh88/cp;

    iput p13, p0, Lcom/anthropic/claude/madewidget/contract/b;->Q:I

    iput p14, p0, Lcom/anthropic/claude/madewidget/contract/b;->R:I

    iput-object p15, p0, Lcom/anthropic/claude/madewidget/contract/b;->S:Ljava/util/Set;

    return-void
.end method

.method public static B38(Lcom/anthropic/claude/madewidget/contract/b;Ljava/util/List;Ljava/util/LinkedHashSet;Ljava/util/LinkedHashSet;ZZZIILh88/cp;Lh88/cp;IILjava/util/LinkedHashSet;I)Lcom/anthropic/claude/madewidget/contract/b;
    .locals 4

    and-int/lit8 v0, p14, 0x1

    if-eqz v0, :cond_0

    iget-object p1, p0, Lcom/anthropic/claude/madewidget/contract/b;->B:Ljava/util/List;

    :cond_0
    and-int/lit8 v0, p14, 0x2

    if-eqz v0, :cond_1

    iget-object p2, p0, Lcom/anthropic/claude/madewidget/contract/b;->C:Ljava/util/Set;

    :cond_1
    and-int/lit8 v0, p14, 0x4

    if-eqz v0, :cond_2

    iget-object p3, p0, Lcom/anthropic/claude/madewidget/contract/b;->D:Ljava/util/Set;

    :cond_2
    and-int/lit8 v0, p14, 0x8

    if-eqz v0, :cond_3

    iget-boolean p4, p0, Lcom/anthropic/claude/madewidget/contract/b;->F:Z

    :cond_3
    and-int/lit8 v0, p14, 0x10

    if-eqz v0, :cond_4

    iget-boolean p5, p0, Lcom/anthropic/claude/madewidget/contract/b;->G:Z

    :cond_4
    and-int/lit8 v0, p14, 0x20

    if-eqz v0, :cond_5

    iget-boolean p6, p0, Lcom/anthropic/claude/madewidget/contract/b;->H:Z

    :cond_5
    and-int/lit8 v0, p14, 0x40

    if-eqz v0, :cond_6

    iget p7, p0, Lcom/anthropic/claude/madewidget/contract/b;->J:I

    :cond_6
    move/from16 v2, p14

    and-int/lit16 v0, v2, 0x80

    if-eqz v0, :cond_7

    iget p8, p0, Lcom/anthropic/claude/madewidget/contract/b;->K:I

    :cond_7
    and-int/lit16 v0, v2, 0x100

    const/4 v3, 0x1

    if-eqz v0, :cond_8

    iget-boolean v3, p0, Lcom/anthropic/claude/madewidget/contract/b;->L:Z

    :cond_8
    and-int/lit16 v0, v2, 0x200

    if-eqz v0, :cond_9

    iget-object p9, p0, Lcom/anthropic/claude/madewidget/contract/b;->M:Lh88/cp;

    :cond_9
    and-int/lit16 v0, v2, 0x400

    const/4 v1, 0x1

    if-eqz v0, :cond_a

    iget-boolean v1, p0, Lcom/anthropic/claude/madewidget/contract/b;->N:Z

    :cond_a
    and-int/lit16 v0, v2, 0x800

    if-eqz v0, :cond_b

    iget-object p10, p0, Lcom/anthropic/claude/madewidget/contract/b;->P:Lh88/cp;

    :cond_b
    and-int/lit16 v0, v2, 0x1000

    if-eqz v0, :cond_c

    iget p11, p0, Lcom/anthropic/claude/madewidget/contract/b;->Q:I

    :cond_c
    and-int/lit16 v0, v2, 0x2000

    if-eqz v0, :cond_d

    iget v0, p0, Lcom/anthropic/claude/madewidget/contract/b;->R:I

    move/from16 p12, v0

    :cond_d
    and-int/lit16 v0, v2, 0x4000

    if-eqz v0, :cond_e

    iget-object p0, p0, Lcom/anthropic/claude/madewidget/contract/b;->S:Ljava/util/Set;

    move-object/from16 p13, p0

    :cond_e
    new-instance v2, Lcom/anthropic/claude/madewidget/contract/b;

    move-object p0, p2

    move p2, p4

    move p4, p6

    move p6, p8

    move-object p8, p9

    move p9, v1

    move v0, v3

    move-object v3, p1

    move-object p1, p3

    move p3, p5

    move p5, p7

    move p7, v0

    invoke-direct/range {v2 .. v17}, Lcom/anthropic/claude/madewidget/contract/b;-><init>(Ljava/util/List;Ljava/util/Set;Ljava/util/Set;ZZZIIZLh88/cp;ZLh88/cp;IILjava/util/Set;)V

    return-object v2
.end method


# virtual methods
.method public final B39(Lcom/anthropic/claude/madewidget/contract/HostError;)Lcom/anthropic/claude/madewidget/contract/b;
    .locals 25

    move-object/from16 v8, p1

    iget-object v9, v8, Lcom/anthropic/claude/madewidget/contract/HostError;->CF:Ljava/lang/String;

    instance-of v3, v8, Lcom/anthropic/claude/madewidget/contract/HostError$Refused;

    move-object/from16 v0, p0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    if-eqz v3, :cond_0

    move-object v14, v8

    check-cast v14, Lcom/anthropic/claude/madewidget/contract/HostError$Refused;

    iget-object v14, v14, Lcom/anthropic/claude/madewidget/contract/HostError$Refused;->CJ:Ljava/lang/String;

    if-eqz v14, :cond_0

    iget v3, v0, Lcom/anthropic/claude/madewidget/contract/b;->K:I

    add-int/lit8 v8, v3, 0x1

    iget-object v3, v0, Lcom/anthropic/claude/madewidget/contract/b;->D:Ljava/util/Set;

    invoke-static {v3, v14}, Lp52/bs;->B9(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    move-result-object v3

    const/4 v9, 0x0

    const/16 v14, 0x7f7b

    invoke-static/range {v0 .. v14}, Lcom/anthropic/claude/madewidget/contract/b;->B38(Lcom/anthropic/claude/madewidget/contract/b;Ljava/util/List;Ljava/util/LinkedHashSet;Ljava/util/LinkedHashSet;ZZZIILh88/cp;Lh88/cp;IILjava/util/LinkedHashSet;I)Lcom/anthropic/claude/madewidget/contract/b;

    move-result-object v0

    return-object v0

    :cond_0
    if-eqz v3, :cond_2

    iget v0, v0, Lcom/anthropic/claude/madewidget/contract/b;->K:I

    add-int/lit8 v18, v0, 0x1

    move-object/from16 v10, p0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x7f7f

    invoke-static/range {v10 .. v24}, Lcom/anthropic/claude/madewidget/contract/b;->B38(Lcom/anthropic/claude/madewidget/contract/b;Ljava/util/List;Ljava/util/LinkedHashSet;Ljava/util/LinkedHashSet;ZZZIILh88/cp;Lh88/cp;IILjava/util/LinkedHashSet;I)Lcom/anthropic/claude/madewidget/contract/b;

    move-result-object v10

    check-cast v8, Lcom/anthropic/claude/madewidget/contract/HostError$Refused;

    iget-object v0, v8, Lcom/anthropic/claude/madewidget/contract/HostError$Refused;->CH:Ljava/lang/String;

    if-eqz v0, :cond_1

    invoke-virtual {v10, v0, v9}, Lcom/anthropic/claude/madewidget/contract/b;->B40(Ljava/lang/String;Ljava/lang/String;)Lcom/anthropic/claude/madewidget/contract/b;

    move-result-object v0

    return-object v0

    :cond_1
    const/16 v16, 0x1

    const/16 v18, 0x0

    const/16 v24, 0x7fdf

    invoke-static/range {v10 .. v24}, Lcom/anthropic/claude/madewidget/contract/b;->B38(Lcom/anthropic/claude/madewidget/contract/b;Ljava/util/List;Ljava/util/LinkedHashSet;Ljava/util/LinkedHashSet;ZZZIILh88/cp;Lh88/cp;IILjava/util/LinkedHashSet;I)Lcom/anthropic/claude/madewidget/contract/b;

    move-result-object v0

    return-object v0

    :cond_2
    instance-of v14, v8, Lcom/anthropic/claude/madewidget/contract/HostError$Unavailable;

    const/4 v3, 0x0

    if-eqz v14, :cond_5

    iget v2, v0, Lcom/anthropic/claude/madewidget/contract/b;->J:I

    add-int/lit8 v7, v2, 0x1

    iget-object v6, v0, Lcom/anthropic/claude/madewidget/contract/b;->C:Ljava/util/Set;

    check-cast v8, Lcom/anthropic/claude/madewidget/contract/HostError$Unavailable;

    iget-object v8, v8, Lcom/anthropic/claude/madewidget/contract/HostError$Unavailable;->CH:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v8, :cond_3

    new-instance v2, Lh88/c1;

    const-string v14, " (can be temporary)"

    invoke-static {v9, v14}, Le8/l;->B8(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-direct {v2, v8, v9}, Lh88/c1;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    :cond_3
    invoke-static {v2}, Lp52/bs;->BC(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    invoke-static {v6, v2}, Lp52/bs;->B8(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    move-result-object v2

    iget-boolean v9, v0, Lcom/anthropic/claude/madewidget/contract/b;->H:Z

    const/4 v6, 0x1

    if-nez v9, :cond_4

    if-eqz v8, :cond_4

    const/4 v6, 0x0

    :cond_4
    const/4 v8, 0x0

    const/4 v9, 0x0

    const/16 v14, 0x7f9d

    invoke-static/range {v0 .. v14}, Lcom/anthropic/claude/madewidget/contract/b;->B38(Lcom/anthropic/claude/madewidget/contract/b;Ljava/util/List;Ljava/util/LinkedHashSet;Ljava/util/LinkedHashSet;ZZZIILh88/cp;Lh88/cp;IILjava/util/LinkedHashSet;I)Lcom/anthropic/claude/madewidget/contract/b;

    move-result-object v0

    return-object v0

    :cond_5
    instance-of v9, v8, Lcom/anthropic/claude/madewidget/contract/HostError$InTrouble;

    move/from16 v16, v9

    const/4 v9, 0x0

    if-eqz v16, :cond_6

    move-object v15, v8

    check-cast v15, Lcom/anthropic/claude/madewidget/contract/HostError$InTrouble;

    iget-object v15, v15, Lcom/anthropic/claude/madewidget/contract/HostError$InTrouble;->CH:Lh88/cp;

    sget-object v14, Lh88/cp;->CM:Lh88/cp;

    if-ne v15, v14, :cond_6

    iget v8, v0, Lcom/anthropic/claude/madewidget/contract/b;->K:I

    add-int/lit8 v8, v8, 0x1

    const/16 v14, 0x7b7f

    invoke-static/range {v0 .. v14}, Lcom/anthropic/claude/madewidget/contract/b;->B38(Lcom/anthropic/claude/madewidget/contract/b;Ljava/util/List;Ljava/util/LinkedHashSet;Ljava/util/LinkedHashSet;ZZZIILh88/cp;Lh88/cp;IILjava/util/LinkedHashSet;I)Lcom/anthropic/claude/madewidget/contract/b;

    move-result-object v0

    return-object v0

    :cond_6
    if-eqz v16, :cond_9

    move-object v10, v8

    check-cast v10, Lcom/anthropic/claude/madewidget/contract/HostError$InTrouble;

    iget-object v10, v10, Lcom/anthropic/claude/madewidget/contract/HostError$InTrouble;->CH:Lh88/cp;

    sget-object v14, Lh88/cp;->K4:Lh88/cp;

    if-eq v10, v14, :cond_7

    invoke-virtual {v10}, Lh88/cp;->B()Ljava/lang/String;

    move-result-object v14

    if-eqz v14, :cond_9

    :cond_7
    iget v8, v0, Lcom/anthropic/claude/madewidget/contract/b;->K:I

    add-int/lit8 v8, v8, 0x1

    iget-object v14, v0, Lcom/anthropic/claude/madewidget/contract/b;->P:Lh88/cp;

    if-eqz v14, :cond_8

    move-object v10, v14

    :cond_8
    const/16 v14, 0x777f

    invoke-static/range {v0 .. v14}, Lcom/anthropic/claude/madewidget/contract/b;->B38(Lcom/anthropic/claude/madewidget/contract/b;Ljava/util/List;Ljava/util/LinkedHashSet;Ljava/util/LinkedHashSet;ZZZIILh88/cp;Lh88/cp;IILjava/util/LinkedHashSet;I)Lcom/anthropic/claude/madewidget/contract/b;

    move-result-object v0

    return-object v0

    :cond_9
    const/4 v10, 0x0

    if-eqz v16, :cond_b

    iget v7, v0, Lcom/anthropic/claude/madewidget/contract/b;->J:I

    add-int/lit8 v7, v7, 0x1

    iget-object v9, v0, Lcom/anthropic/claude/madewidget/contract/b;->M:Lh88/cp;

    if-nez v9, :cond_a

    check-cast v8, Lcom/anthropic/claude/madewidget/contract/HostError$InTrouble;

    iget-object v9, v8, Lcom/anthropic/claude/madewidget/contract/HostError$InTrouble;->CH:Lh88/cp;

    :cond_a
    const/4 v8, 0x0

    const/16 v14, 0x7dbf

    invoke-static/range {v0 .. v14}, Lcom/anthropic/claude/madewidget/contract/b;->B38(Lcom/anthropic/claude/madewidget/contract/b;Ljava/util/List;Ljava/util/LinkedHashSet;Ljava/util/LinkedHashSet;ZZZIILh88/cp;Lh88/cp;IILjava/util/LinkedHashSet;I)Lcom/anthropic/claude/madewidget/contract/b;

    move-result-object v0

    return-object v0

    :cond_b
    instance-of v8, v8, Lcom/anthropic/claude/madewidget/contract/HostError$Declined;

    if-eqz v8, :cond_c

    iget v8, v0, Lcom/anthropic/claude/madewidget/contract/b;->Q:I

    add-int/lit8 v11, v8, 0x1

    const/4 v8, 0x0

    const/16 v14, 0x6fff

    invoke-static/range {v0 .. v14}, Lcom/anthropic/claude/madewidget/contract/b;->B38(Lcom/anthropic/claude/madewidget/contract/b;Ljava/util/List;Ljava/util/LinkedHashSet;Ljava/util/LinkedHashSet;ZZZIILh88/cp;Lh88/cp;IILjava/util/LinkedHashSet;I)Lcom/anthropic/claude/madewidget/contract/b;

    move-result-object v0

    return-object v0

    :cond_c
    invoke-static {}, Lo80/k;->X()V

    return-object v1
.end method

.method public final B40(Ljava/lang/String;Ljava/lang/String;)Lcom/anthropic/claude/madewidget/contract/b;
    .locals 13

    .line 1
    new-instance v0, Lh88/c1;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lh88/c1;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v1, p0, Lcom/anthropic/claude/madewidget/contract/b;->B:Ljava/util/List;

    .line 7
    .line 8
    invoke-static {v1, v0}, Lp52/b2;->D0(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 9
    .line 10
    .line 11
    move-result-object v1

    .line 12
    invoke-static {v1}, Lp52/b2;->BS(Ljava/lang/Iterable;)Ljava/util/List;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    iget-object v2, p0, Lcom/anthropic/claude/madewidget/contract/b;->C:Ljava/util/Set;

    .line 17
    .line 18
    invoke-static {v2, v0}, Lp52/bs;->B9(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    move-object v0, p0

    .line 23
    const/4 v3, 0x0

    .line 24
    const/4 v4, 0x0

    .line 25
    const/4 v5, 0x0

    .line 26
    const/4 v6, 0x0

    .line 27
    const/4 v7, 0x0

    .line 28
    const/4 v8, 0x0

    .line 29
    const/4 v9, 0x0

    .line 30
    const/4 v10, 0x0

    .line 31
    const/4 v11, 0x0

    .line 32
    const/4 v12, 0x0

    .line 33
    const/4 p0, 0x0

    .line 34
    const/16 p1, 0x7ffc

    .line 35
    .line 36
    invoke-static/range {v0 .. v14}, Lcom/anthropic/claude/madewidget/contract/b;->B38(Lcom/anthropic/claude/madewidget/contract/b;Ljava/util/List;Ljava/util/LinkedHashSet;Ljava/util/LinkedHashSet;ZZZIILh88/cp;Lh88/cp;IILjava/util/LinkedHashSet;I)Lcom/anthropic/claude/madewidget/contract/b;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    return-object v0
.end method

.method public final B41(Z)Lh88/cp;
    .locals 3

    iget-object v2, p0, Lcom/anthropic/claude/madewidget/contract/b;->M:Lh88/cp;

    if-nez v2, :cond_5

    iget-object v2, p0, Lcom/anthropic/claude/madewidget/contract/b;->P:Lh88/cp;

    if-nez v2, :cond_5

    iget-boolean v0, p0, Lcom/anthropic/claude/madewidget/contract/b;->N:Z

    if-eqz v0, :cond_0

    sget-object v2, Lh88/cp;->CM:Lh88/cp;

    goto :goto_0

    :cond_0
    iget v0, p0, Lcom/anthropic/claude/madewidget/contract/b;->J:I

    if-nez v0, :cond_3

    iget-boolean v0, p0, Lcom/anthropic/claude/madewidget/contract/b;->H:Z

    if-nez v0, :cond_3

    iget-object v0, p0, Lcom/anthropic/claude/madewidget/contract/b;->B:Ljava/util/List;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_3

    :cond_1
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh88/c1;

    iget-object v0, v0, Lh88/c1;->C:Ljava/lang/String;

    const-string v1, "this host is not reachable from widgets, so use another source and not a proxy or copy of this one"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object v2, Lh88/cp;->K7:Lh88/cp;

    goto :goto_0

    :cond_3
    sget-object v2, Lh88/cp;->CN:Lh88/cp;

    :goto_0
    if-nez p1, :cond_5

    iget-boolean v0, p0, Lcom/anthropic/claude/madewidget/contract/b;->F:Z

    if-nez v0, :cond_5

    iget v0, p0, Lcom/anthropic/claude/madewidget/contract/b;->K:I

    iget v1, p0, Lcom/anthropic/claude/madewidget/contract/b;->J:I

    add-int/2addr v0, v1

    if-lez v0, :cond_4

    iget-boolean v0, p0, Lcom/anthropic/claude/madewidget/contract/b;->L:Z

    if-eqz v0, :cond_5

    :cond_4
    const/4 v0, 0x0

    return-object v0

    :cond_5
    return-object v2
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "RequestLog"

    return-object v0
.end method

.class public final Lcom/anthropic/claude/madewidget/artifactsync/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final V:Ljava/util/Set;

.field public static final W:Lp79/v;

.field public static final X:Lp79/v;

.field public static final Z:Lp79/v;


# instance fields
.field public final B:Lh88/dp;

.field public final C:Ljava/lang/String;

.field public final D:Lh88/cr;

.field public final F:Lh88/d2;

.field public final G:Lh88/bj;

.field public final H:Lh77/bp;

.field public final J:Ljava/util/Set;

.field public final K:Ljava/util/LinkedHashMap;

.field public final L:Ljava/util/LinkedHashMap;

.field public final M:Ljava/util/LinkedHashSet;

.field public N:J

.field public final P:Lp52/s;

.field public final Q:Ljava/util/LinkedHashSet;

.field public final R:Ljava/util/LinkedHashMap;

.field public final S:Ljava/util/LinkedHashSet;

.field public T:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    const-string v0, "aspectRatio"

    const-string v1, "matchParentSize"

    const-string v2, "size"

    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp52/t;->D9([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, Lcom/anthropic/claude/madewidget/artifactsync/b;->V:Ljava/util/Set;

    new-instance v0, Lp79/v;

    const-string v1, "((?:Type|Reference|Range|Syntax)?Error: )?([\\s\\S]*?)( \\(line [\\d]+\\))?"

    invoke-direct {v0, v1}, Lp79/v;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/madewidget/artifactsync/b;->W:Lp79/v;

    new-instance v0, Lp79/v;

    const-string v1, "[\\w.$-]{1,40}"

    invoke-direct {v0, v1}, Lp79/v;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/madewidget/artifactsync/b;->X:Lp79/v;

    new-instance v0, Lp79/v;

    const-string v1, "\\(reading \'(.+)\'\\)"

    invoke-direct {v0, v1}, Lp79/v;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/madewidget/artifactsync/b;->Z:Lp79/v;

    return-void
.end method

.method public constructor <init>(Lh88/dp;Ljava/lang/String;Lh88/cr;Lh88/d2;Lh88/bj;Lh77/bp;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->B:Lh88/dp;

    iput-object p2, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->C:Ljava/lang/String;

    iput-object p3, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->D:Lh88/cr;

    iput-object p4, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->F:Lh88/d2;

    iput-object p5, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->G:Lh88/bj;

    iput-object p6, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->H:Lh77/bp;

    check-cast p1, Lh92/z;

    invoke-virtual {p1}, Lh92/z;->S()Lh88/c4;

    move-result-object v0

    iget-object v0, v0, Lh88/c4;->B:Ljava/util/List;

    invoke-static {v0}, Lp52/b2;->DZ(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->J:Ljava/util/Set;

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->K:Ljava/util/LinkedHashMap;

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->L:Ljava/util/LinkedHashMap;

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->M:Ljava/util/LinkedHashSet;

    new-instance v0, Lp52/s;

    invoke-direct {v0}, Lp52/s;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->P:Lp52/s;

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->Q:Ljava/util/LinkedHashSet;

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->R:Ljava/util/LinkedHashMap;

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->S:Ljava/util/LinkedHashSet;

    return-void
.end method

.method public static C(Lcom/anthropic/claude/madewidget/artifactsync/b;Lh88/c7;Ljava/lang/String;Ld54/bp4;)Ljava/lang/Object;
    .locals 8

    iget-object v4, p3, Ld54/bp4;->CH:Ljava/lang/Object;

    sget-object v5, Lp59/b;->CF:Lp59/b;

    iget-boolean v0, p3, Ld54/bp4;->CJ:Z

    const/4 v7, 0x0

    if-eqz v0, :cond_0

    iget v3, p3, Ld54/bp4;->CG:I

    iget-object p1, p3, Ld54/bp4;->CL:Ljava/lang/Object;

    check-cast p1, Lh88/c7;

    iget-object p0, p3, Ld54/bp4;->CK:Ljava/lang/Object;

    check-cast p0, Lcom/anthropic/claude/madewidget/artifactsync/b;

    :try_start_0
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/anthropic/claude/madewidget/contract/ScriptFailure; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v4

    goto :goto_1

    :cond_0
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    sget-object v0, Lh88/c6;->INSTANCE:Lh88/c6;

    invoke-static {p1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iput-object v7, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->T:Ljava/lang/String;

    :cond_1
    iget-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->B:Lh88/dp;

    check-cast v0, Lh92/z;

    iget-object v0, v0, Lh92/z;->CN:Lcom/anthropic/claude/madewidget/contract/b;

    iget v1, v0, Lcom/anthropic/claude/madewidget/contract/b;->K:I

    iget v2, v0, Lcom/anthropic/claude/madewidget/contract/b;->J:I

    add-int/2addr v1, v2

    iget v3, v0, Lcom/anthropic/claude/madewidget/contract/b;->Q:I

    add-int/2addr v3, v1

    :try_start_1
    iget-object v4, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->B:Lh88/dp;

    sget-object v0, Lh88/dq;->CK:Lh88/dq;

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->D(Lh88/dq;)Lh88/c2;

    move-result-object v6

    iput-object p0, p3, Ld54/bp4;->CK:Ljava/lang/Object;

    iput-object p1, p3, Ld54/bp4;->CL:Ljava/lang/Object;

    iput v3, p3, Ld54/bp4;->CG:I

    const/4 v0, 0x1

    iput-boolean v0, p3, Ld54/bp4;->CJ:Z
    :try_end_1
    .catch Lcom/anthropic/claude/madewidget/contract/ScriptFailure; {:try_start_1 .. :try_end_1} :catch_1

    :try_start_2
    check-cast v4, Lh92/z;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lh91/f3;

    const/4 v1, 0x3

    invoke-direct {v0, v4, p3, v1}, Lh91/f3;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v4, p1, p2, v6, v0}, Lh92/z;->BH(Lh88/c7;Ljava/lang/String;Lh88/c2;Lh91/f3;)Ljava/lang/Object;

    move-result-object v4
    :try_end_2
    .catch Lcom/anthropic/claude/madewidget/contract/ScriptFailure; {:try_start_2 .. :try_end_2} :catch_2

    if-ne v4, v5, :cond_2

    return-object v5

    :cond_2
    :goto_0
    :try_start_3
    check-cast v4, Ljava/lang/String;

    new-instance v0, Lh83/b5;

    invoke-direct {v0, v4, v7}, Lh83/b5;-><init>(Ljava/lang/String;Z)V
    :try_end_3
    .catch Lcom/anthropic/claude/madewidget/contract/ScriptFailure; {:try_start_3 .. :try_end_3} :catch_1

    return-object v0

    :catch_1
    move-exception v4

    goto :goto_1

    :catch_2
    move-exception v4

    :goto_1
    instance-of v0, v4, Lcom/anthropic/claude/madewidget/contract/ScriptFailure$TimedOut;

    if-nez v0, :cond_5

    instance-of v0, v4, Lcom/anthropic/claude/madewidget/contract/ScriptFailure$NoEngine;

    if-nez v0, :cond_5

    sget-object v0, Lh88/c6;->INSTANCE:Lh88/c6;

    invoke-static {p1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, v4, Lcom/anthropic/claude/madewidget/contract/ScriptFailure;->CF:Ljava/lang/String;

    iput-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->T:Ljava/lang/String;

    :cond_3
    iget-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->B:Lh88/dp;

    check-cast v0, Lh92/z;

    iget-object v0, v0, Lh92/z;->CN:Lcom/anthropic/claude/madewidget/contract/b;

    iget v1, v0, Lcom/anthropic/claude/madewidget/contract/b;->K:I

    iget v2, v0, Lcom/anthropic/claude/madewidget/contract/b;->J:I

    add-int/2addr v1, v2

    iget v0, v0, Lcom/anthropic/claude/madewidget/contract/b;->Q:I

    add-int/2addr v0, v1

    const/4 v1, 0x1

    if-gt v0, v3, :cond_4

    const/4 v1, 0x0

    :cond_4
    new-instance v0, Lh83/b5;

    invoke-direct {v0, v7, v1}, Lh83/b5;-><init>(Ljava/lang/String;Z)V

    return-object v0

    :cond_5
    throw v4
.end method

.method public static final X(Lh83/b3;)Ljava/lang/String;
    .locals 2

    iget-object v0, p0, Lh83/b3;->B:Ljava/lang/String;

    iget-object p0, p0, Lh83/b3;->F:Ljava/lang/String;

    const-string v1, " "

    invoke-static {v0, v1, p0}, Ld54/ss;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public final B(Ljava/lang/String;Ld98/f7;)Ljava/lang/Object;
    .locals 10

    iget-object v3, p2, Ld98/f7;->CM:Ljava/lang/Object;

    sget-object v5, Lp59/b;->CF:Lp59/b;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p2, Ld98/f7;->CJ:B

    const/16 v7, 0x13

    const/4 v8, 0x0

    const/16 v9, 0x11

    packed-switch v0, :pswitch_data_0

    iget-object v4, p2, Ld98/f7;->CH:Ljava/lang/Object;

    check-cast v4, Ljava/util/Iterator;

    iget-object p1, p2, Ld98/f7;->CL:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    goto/16 :goto_6

    :pswitch_0
    iget-object v4, p2, Ld98/f7;->CH:Ljava/lang/Object;

    check-cast v4, Ljava/util/Iterator;

    iget-object p1, p2, Ld98/f7;->CL:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    goto/16 :goto_5

    :pswitch_1
    iget-object v0, p2, Ld98/f7;->CH:Ljava/lang/Object;

    check-cast v0, Lh83/b5;

    iget-object p1, p2, Ld98/f7;->CL:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    goto/16 :goto_4

    :pswitch_2
    iget v6, p2, Ld98/f7;->CG:I

    iget-object v0, p2, Ld98/f7;->CH:Ljava/lang/Object;

    check-cast v0, Lh83/b5;

    iget-object p1, p2, Ld98/f7;->CK:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    goto/16 :goto_3

    :pswitch_3
    iget-object v4, p2, Ld98/f7;->CH:Ljava/lang/Object;

    check-cast v4, Lh83/b5;

    iget-object p1, p2, Ld98/f7;->CK:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    goto :goto_2

    :pswitch_4
    iget-object p1, p2, Ld98/f7;->CK:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    goto :goto_1

    :pswitch_5
    iget-object p1, p2, Ld98/f7;->CK:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    goto :goto_0

    :pswitch_6
    iput-object p1, p2, Ld98/f7;->CK:Ljava/lang/Object;

    const/4 v0, 0x1

    iput-byte v0, p2, Ld98/f7;->CJ:B

    new-instance v0, Ld38/d9;

    invoke-direct {v0, p0, p2, v7}, Ld38/d9;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, p1, v0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->F(Ljava/lang/String;Ld38/d9;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v5, :cond_c

    :goto_0
    check-cast v3, Lh83/b4;

    if-nez v3, :cond_0

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->B:Lh88/dp;

    check-cast v0, Lh92/z;

    invoke-virtual {v0}, Lh92/z;->S()Lh88/c4;

    move-result-object v0

    iget-boolean v0, v0, Lh88/c4;->C:Z

    if-eqz v0, :cond_8

    sget-object v0, Lh88/c6;->INSTANCE:Lh88/c6;

    iput-object p1, p2, Ld98/f7;->CK:Ljava/lang/Object;

    iput-object v8, p2, Ld98/f7;->CL:Ljava/lang/Object;

    const/4 v1, 0x2

    iput-byte v1, p2, Ld98/f7;->CJ:B

    new-instance v1, Ld54/bp4;

    invoke-direct {v1, p2, v9}, Ld54/bp4;-><init>(Lp58/f;B)V

    invoke-static {p0, v0, p1, v1}, Lcom/anthropic/claude/madewidget/artifactsync/b;->C(Lcom/anthropic/claude/madewidget/artifactsync/b;Lh88/c7;Ljava/lang/String;Ld54/bp4;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v5, :cond_c

    :goto_1
    move-object v4, v3

    check-cast v4, Lh83/b5;

    iget-boolean v0, v4, Lh83/b5;->C:Z

    if-eqz v0, :cond_4

    sget-object v3, Lh88/c6;->INSTANCE:Lh88/c6;

    iput-object p1, p2, Ld98/f7;->CK:Ljava/lang/Object;

    iput-object v8, p2, Ld98/f7;->CL:Ljava/lang/Object;

    iput-object v4, p2, Ld98/f7;->CH:Ljava/lang/Object;

    const/4 v0, 0x3

    iput-byte v0, p2, Ld98/f7;->CJ:B

    new-instance v0, Ld54/bp4;

    invoke-direct {v0, p2, v9}, Ld54/bp4;-><init>(Lp58/f;B)V

    invoke-static {p0, v3, v8, v0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->C(Lcom/anthropic/claude/madewidget/artifactsync/b;Lh88/c7;Ljava/lang/String;Ld54/bp4;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v5, :cond_c

    :goto_2
    check-cast v3, Lh83/b5;

    iget-object v0, v3, Lh83/b5;->B:Ljava/lang/String;

    if-eqz v0, :cond_4

    invoke-virtual {p0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->J()I

    move-result v6

    sget-object v3, Lh88/c6;->INSTANCE:Lh88/c6;

    iput-object p1, p2, Ld98/f7;->CK:Ljava/lang/Object;

    iput-object v8, p2, Ld98/f7;->CL:Ljava/lang/Object;

    iput-object v8, p2, Ld98/f7;->CH:Ljava/lang/Object;

    iput v6, p2, Ld98/f7;->CG:I

    const/4 v0, 0x4

    iput-byte v0, p2, Ld98/f7;->CJ:B

    new-instance v0, Ld54/bp4;

    invoke-direct {v0, p2, v9}, Ld54/bp4;-><init>(Lp58/f;B)V

    invoke-static {p0, v3, p1, v0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->C(Lcom/anthropic/claude/madewidget/artifactsync/b;Lh88/c7;Ljava/lang/String;Ld54/bp4;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v5, :cond_c

    :goto_3
    check-cast v3, Lh83/b5;

    new-instance v4, Lh83/b5;

    iget-object v3, v3, Lh83/b5;->B:Ljava/lang/String;

    invoke-virtual {p0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->J()I

    move-result v0

    if-gt v0, v6, :cond_2

    iget-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->B:Lh88/dp;

    check-cast v0, Lh92/z;

    iget-object v0, v0, Lh92/z;->CN:Lcom/anthropic/claude/madewidget/contract/b;

    iget-object v0, v0, Lcom/anthropic/claude/madewidget/contract/b;->P:Lh88/cp;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lh88/cp;->B()Ljava/lang/String;

    move-result-object v1

    :cond_1
    const/4 v0, 0x0

    if-eqz v1, :cond_3

    :cond_2
    const/4 v0, 0x1

    :cond_3
    invoke-direct {v4, v3, v0}, Lh83/b5;-><init>(Ljava/lang/String;Z)V

    :cond_4
    iget-object v0, v4, Lh83/b5;->B:Ljava/lang/String;

    if-eqz v0, :cond_5

    move-object p1, v0

    :cond_5
    if-nez v0, :cond_6

    iget-boolean v0, v4, Lh83/b5;->C:Z

    if-nez v0, :cond_6

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    :cond_6
    iput-object v8, p2, Ld98/f7;->CK:Ljava/lang/Object;

    iput-object p1, p2, Ld98/f7;->CL:Ljava/lang/Object;

    iput-object v8, p2, Ld98/f7;->CH:Ljava/lang/Object;

    const/4 v0, 0x5

    iput-byte v0, p2, Ld98/f7;->CJ:B

    new-instance v0, Ld38/d9;

    invoke-direct {v0, p0, p2, v7}, Ld38/d9;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, p1, v0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->F(Ljava/lang/String;Ld38/d9;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v5, :cond_c

    :goto_4
    check-cast v3, Lh83/b4;

    if-nez v3, :cond_8

    invoke-virtual {p0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->J()I

    move-result p0

    const/4 v0, 0x0

    if-lez p0, :cond_7

    const/4 v0, 0x1

    :cond_7
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :cond_8
    iget-object v0, v3, Lh83/b4;->B:Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    new-instance v1, Le48/g;

    const/16 v2, 0x1c

    invoke-direct {v1, v2}, Le48/g;-><init>(B)V

    invoke-static {v0, v1}, Lp52/b2;->DD(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_9
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_f

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh83/b3;

    invoke-virtual {p0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->J()I

    move-result v1

    if-gtz v1, :cond_f

    iget-object v3, v0, Lh83/b3;->C:Lh88/c5;

    iput-object v8, p2, Ld98/f7;->CK:Ljava/lang/Object;

    iput-object p1, p2, Ld98/f7;->CL:Ljava/lang/Object;

    iput-object v4, p2, Ld98/f7;->CH:Ljava/lang/Object;

    const/4 v0, 0x6

    iput-byte v0, p2, Ld98/f7;->CJ:B

    new-instance v0, Ld54/bp4;

    invoke-direct {v0, p2, v9}, Ld54/bp4;-><init>(Lp58/f;B)V

    invoke-static {p0, v3, p1, v0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->C(Lcom/anthropic/claude/madewidget/artifactsync/b;Lh88/c7;Ljava/lang/String;Ld54/bp4;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v5, :cond_c

    :goto_5
    check-cast v3, Lh83/b5;

    iget-object v6, v3, Lh83/b5;->B:Ljava/lang/String;

    if-nez v6, :cond_a

    iget-boolean v0, v3, Lh83/b5;->C:Z

    if-eqz v0, :cond_e

    :cond_a
    if-nez v6, :cond_b

    move-object v6, p1

    :cond_b
    iput-object v8, p2, Ld98/f7;->CK:Ljava/lang/Object;

    iput-object p1, p2, Ld98/f7;->CL:Ljava/lang/Object;

    iput-object v4, p2, Ld98/f7;->CH:Ljava/lang/Object;

    const/4 v0, 0x7

    iput-byte v0, p2, Ld98/f7;->CJ:B

    new-instance v0, Ld38/d9;

    invoke-direct {v0, p0, p2, v7}, Ld38/d9;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v6, v0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->F(Ljava/lang/String;Ld38/d9;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v5, :cond_d

    :cond_c
    return-object v5

    :cond_d
    :goto_6
    if-nez v3, :cond_9

    :cond_e
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    :cond_f
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final D(Lh88/dq;)Lh88/c2;
    .locals 14

    new-instance v8, Lh88/c2;

    new-instance v0, Lh88/ct;

    iget-wide v1, p1, Lh88/dq;->CG:D

    iget-wide v3, p1, Lh88/dq;->CH:D

    const-wide v5, 0x4071800000000000L    # 280.0

    cmpg-double v5, v3, v5

    const-wide v6, 0x406f400000000000L    # 250.0

    if-gez v5, :cond_1

    cmpg-double v5, v1, v6

    if-gez v5, :cond_0

    sget-object v5, Lh88/dq;->CJ:Lh88/dq;

    goto :goto_0

    :cond_0
    sget-object v5, Lh88/dq;->CK:Lh88/dq;

    goto :goto_0

    :cond_1
    cmpg-double v5, v1, v6

    if-gez v5, :cond_2

    sget-object v5, Lh88/dq;->CL:Lh88/dq;

    goto :goto_0

    :cond_2
    sget-object v5, Lh88/dq;->CM:Lh88/dq;

    :goto_0
    const-wide/high16 v6, 0x3ff0000000000000L    # 1.0

    invoke-direct/range {v0 .. v7}, Lh88/ct;-><init>(DDLh88/dq;D)V

    iget-object v1, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->H:Lh77/bp;

    invoke-virtual {v1}, Lh77/bp;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v10

    iget-object v13, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->T:Ljava/lang/String;

    move-object v9, v0

    const/4 v12, 0x1

    const/4 p0, 0x0

    invoke-direct/range {v8 .. v14}, Lh88/c2;-><init>(Lh88/ct;JZLjava/lang/String;Z)V

    return-object v8
.end method

.method public final F(Ljava/lang/String;Ld38/d9;)Ljava/lang/Object;
    .locals 12

    iget-object v3, p2, Ld38/d9;->CG:Ljava/lang/Object;

    iget-boolean v0, p2, Ld38/d9;->CH:Z

    const/4 v11, 0x0

    if-eqz v0, :cond_0

    iget-object v8, p2, Ld38/d9;->CM:Ljava/lang/Object;

    check-cast v8, Lh88/dq;

    iget-object v6, p2, Ld38/d9;->CL:Ljava/lang/Object;

    check-cast v6, Ljava/util/Iterator;

    iget-object v7, p2, Ld38/d9;->CK:Ljava/lang/Object;

    check-cast v7, Lh83/b4;

    iget-object p1, p2, Ld38/d9;->CJ:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/anthropic/claude/madewidget/contract/ScriptFailure; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    goto/16 :goto_3

    :cond_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    new-instance v7, Lh83/b4;

    invoke-direct {v7}, Lh83/b4;-><init>()V

    new-instance v6, Lp52/d;

    sget-object v0, Lh88/dq;->CP:Lp61/c;

    invoke-direct {v6, v0, v11}, Lp52/d;-><init>(Ljava/lang/Object;B)V

    :goto_0
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lh88/dq;

    :try_start_1
    iget-object v1, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->B:Lh88/dp;

    invoke-virtual {p0, v8}, Lcom/anthropic/claude/madewidget/artifactsync/b;->D(Lh88/dq;)Lh88/c2;

    move-result-object v4

    iput-object p1, p2, Ld38/d9;->CJ:Ljava/lang/Object;

    iput-object v7, p2, Ld38/d9;->CK:Ljava/lang/Object;

    iput-object v6, p2, Ld38/d9;->CL:Ljava/lang/Object;

    iput-object v8, p2, Ld38/d9;->CM:Ljava/lang/Object;

    const/4 v0, 0x1

    iput-boolean v0, p2, Ld38/d9;->CH:Z

    check-cast v1, Lh92/z;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-wide v9, Lh88/bl;->C:J

    new-instance v0, Lh92/x;

    iget-object v2, v1, Lh92/z;->K4:Lh92/b3;

    move-object v3, p1

    const/4 v5, 0x0

    invoke-direct/range {v0 .. v5}, Lh92/x;-><init>(Lh92/z;Lh92/b3;Ljava/lang/String;Lh88/c2;Z)V

    new-instance v2, Ld62/w;

    const/16 v3, 0xc

    invoke-direct {v2, v1, p2, v3}, Ld62/w;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v1, v9, v10, v0, v2}, Lh92/z;->B5(JLp69/g;Ld62/w;)Ljava/lang/Object;

    move-result-object v3
    :try_end_1
    .catch Lcom/anthropic/claude/madewidget/contract/ScriptFailure; {:try_start_1 .. :try_end_1} :catch_0

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_1

    return-object v0

    :cond_1
    :goto_1
    :try_start_2
    check-cast v3, Ljava/lang/Iterable;

    new-instance v4, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {v3, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v4, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh88/cm;

    iget-object v0, v0, Lh88/cm;->C:Lh88/d8;

    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_2
    .catch Lcom/anthropic/claude/madewidget/contract/ScriptFailure; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_2

    :cond_2
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_4

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v9

    const/4 v3, 0x0

    :cond_3
    if-ge v3, v9, :cond_4

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    add-int/lit8 v3, v3, 0x1

    check-cast v5, Lh88/d8;

    invoke-virtual {v5}, Lh88/d8;->B42()I

    move-result v0

    const/16 v1, 0x190

    if-gt v0, v1, :cond_5

    iget-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->D:Lh88/cr;

    invoke-virtual {v0}, Lh88/cr;->B51()Z

    move-result v0

    if-nez v0, :cond_3

    new-instance v0, Lh83/f;

    const/4 v1, 0x3

    invoke-direct {v0, p0, v1}, Lh83/f;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v5, v0}, Lh88/d8;->B38(Lp69/g;)Z

    move-result v0

    if-eqz v0, :cond_3

    return-object v11

    :cond_4
    const-string v0, ""

    invoke-virtual {p0, v4, v8, v0, v7}, Lcom/anthropic/claude/madewidget/artifactsync/b;->K(Ljava/util/ArrayList;Lh88/dq;Ljava/lang/String;Lh83/b4;)V

    goto/16 :goto_0

    :goto_3
    instance-of v1, v0, Lcom/anthropic/claude/madewidget/contract/ScriptFailure$TimedOut;

    if-nez v1, :cond_6

    instance-of v1, v0, Lcom/anthropic/claude/madewidget/contract/ScriptFailure$NoEngine;

    if-nez v1, :cond_6

    :cond_5
    return-object v11

    :cond_6
    throw v0

    :cond_7
    return-object v7
.end method

.method public final G(Lh83/b4;Ljava/lang/String;)V
    .locals 6

    iget-object v0, p1, Lh83/b4;->B:Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    new-instance v1, Le48/g;

    const/16 v2, 0x1d

    invoke-direct {v1, v2}, Le48/g;-><init>(B)V

    invoke-static {v0, v1}, Lp52/b2;->DD(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v0

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_0
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lh83/b3;

    iget-object v2, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->Q:Ljava/util/LinkedHashSet;

    iget-object v1, v1, Lh83/b3;->B:Ljava/lang/String;

    invoke-interface {v2, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v5

    const/4 v4, 0x0

    :goto_1
    if-ge v4, v5, :cond_2

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v4, v4, 0x1

    check-cast v0, Lh83/b3;

    new-instance v1, Lh83/b2;

    invoke-direct {v1, v0, p2, p1}, Lh83/b2;-><init>(Lh83/b3;Ljava/lang/String;Lh83/b4;)V

    iget-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->P:Lp52/s;

    invoke-virtual {v0, v1}, Lp52/s;->addLast(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    return-void
.end method

.method public final H()Z
    .locals 3

    iget-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->D:Lh88/cr;

    iget-object v0, v0, Lh88/cr;->B:Lh88/q;

    if-nez v0, :cond_1

    iget-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->B:Lh88/dp;

    check-cast v0, Lh92/z;

    iget-object v2, v0, Lh92/z;->CN:Lcom/anthropic/claude/madewidget/contract/b;

    iget-object p0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->D:Lh88/cr;

    iget-object v0, p0, Lh88/cr;->C:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-boolean v0, v2, Lcom/anthropic/claude/madewidget/contract/b;->L:Z

    if-nez v0, :cond_1

    iget v0, v2, Lcom/anthropic/claude/madewidget/contract/b;->K:I

    iget v1, v2, Lcom/anthropic/claude/madewidget/contract/b;->J:I

    add-int/2addr v0, v1

    if-gtz v0, :cond_1

    iget-object v0, v2, Lcom/anthropic/claude/madewidget/contract/b;->B:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    const/4 v0, 0x1

    return v0
.end method

.method public final J()I
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->B:Lh88/dp;

    check-cast v0, Lh92/z;

    iget-object v0, v0, Lh92/z;->CN:Lcom/anthropic/claude/madewidget/contract/b;

    iget v0, v0, Lcom/anthropic/claude/madewidget/contract/b;->J:I

    return v0
.end method

.method public final K(Ljava/util/ArrayList;Lh88/dq;Ljava/lang/String;Lh83/b4;)V
    .locals 26

    move-object/from16 v0, p2

    iget-object v0, v0, Lh88/dq;->CF:Ljava/lang/String;

    const-string v1, "render("

    const-string v2, ")"

    move-object/from16 v3, p3

    invoke-static {v1, v0, v2, v3}, Lj7/b;->V(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-virtual/range {p1 .. p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    move-object/from16 v9, p0

    iget-object v11, v9, Lcom/anthropic/claude/madewidget/artifactsync/b;->D:Lh88/cr;

    iget-object v8, v9, Lcom/anthropic/claude/madewidget/artifactsync/b;->K:Ljava/util/LinkedHashMap;

    if-nez v0, :cond_1

    invoke-virtual/range {p1 .. p1}, Ljava/util/ArrayList;->size()I

    move-result v5

    const/4 v3, 0x0

    :cond_0
    if-ge v3, v5, :cond_1

    move-object/from16 v0, p1

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    add-int/lit8 v3, v3, 0x1

    check-cast v4, Lh88/d8;

    invoke-virtual {v11}, Lh88/cr;->B51()Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v0, Lh83/f;

    const/4 v1, 0x3

    invoke-direct {v0, v9, v1}, Lh83/f;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v4, v0}, Lh88/d8;->B38(Lp69/g;)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, ": a widget with a connector or data.json can link only to hosts in `hosts`"

    invoke-virtual {v10, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sget-object v1, Lc70/nk;->CP:Lc70/nk;

    invoke-interface {v8, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    invoke-virtual/range {p1 .. p1}, Ljava/util/ArrayList;->size()I

    move-result v24

    const/16 v22, 0x0

    const/16 v23, 0x0

    :goto_0
    move/from16 v0, v22

    move/from16 v1, v24

    if-ge v0, v1, :cond_c

    move-object/from16 v1, p1

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v21

    add-int/lit8 v22, v0, 0x1

    add-int/lit8 v25, v23, 0x1

    if-ltz v23, :cond_b

    check-cast v21, Lh88/d8;

    new-instance v0, Lh75/hb;

    const-string v4, ""

    const-string v5, "f4d5e5615a17"

    move-object v2, v9

    const/4 v1, 0x1

    const/4 v3, 0x0

    const/4 v6, 0x0

    const/16 v7, 0xb

    invoke-direct/range {v0 .. v7}, Lh75/hb;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    new-instance v13, Lh75/hb;

    const-string v17, ""

    const-string v18, "c85cb9586d6e"

    move-object v15, v9

    const/4 v14, 0x1

    const/16 v16, 0x0

    const/16 v19, 0x0

    const/16 v20, 0xc

    invoke-direct/range {v13 .. v20}, Lh75/hb;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    new-instance v12, Ljava/util/LinkedHashSet;

    invoke-direct {v12}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v6, Lp70/b5;

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    new-instance v1, Lf39/b3;

    iget-object v5, v9, Lcom/anthropic/claude/madewidget/artifactsync/b;->J:Ljava/util/Set;

    move-object v2, v12

    move-object v3, v13

    move-object v4, v0

    const/16 v7, 0x17

    invoke-direct/range {v1 .. v7}, Lf39/b3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    sget-object v0, Lh88/d8;->JX:Ljava/util/Set;

    sget-object v4, Lp52/b9;->CF:Lp52/b9;

    move-object/from16 v7, v21

    invoke-virtual {v7, v4, v1}, Lh88/d8;->B49(Ljava/util/List;Lp69/j;)V

    invoke-virtual/range {v21 .. v21}, Lh88/d8;->B42()I

    move-result v0

    sget-object v3, Lc70/nk;->CN:Lc70/nk;

    const/16 v1, 0x190

    if-le v0, v1, :cond_2

    invoke-virtual/range {v21 .. v21}, Lh88/d8;->B42()I

    move-result v0

    const-string v1, "tree has "

    const-string v2, " nodes, the cap is 400"

    invoke-static {v0, v1, v2}, Le8/l;->P(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Lp51/k;

    invoke-direct {v1, v0, v3}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v12, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_2
    invoke-virtual/range {v21 .. v21}, Lh88/d8;->getCount()I

    move-result v0

    invoke-virtual/range {v21 .. v21}, Lh88/d8;->B42()I

    move-result v1

    sub-int/2addr v0, v1

    const/16 v1, 0x640

    if-le v0, v1, :cond_3

    invoke-virtual/range {v21 .. v21}, Lh88/d8;->getCount()I

    move-result v0

    invoke-virtual/range {v21 .. v21}, Lh88/d8;->B42()I

    move-result v1

    sub-int/2addr v0, v1

    const-string v1, "the items of the list have "

    const-string v2, " nodes, the cap is 1600"

    invoke-static {v0, v1, v2}, Le8/l;->P(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Lp51/k;

    invoke-direct {v1, v0, v3}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v12, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_3
    new-instance v0, Lh83/b8;

    invoke-direct {v0, v14}, Lh83/b8;-><init>(B)V

    invoke-static {v12, v0}, Lp52/b2;->DD(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_1
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp51/k;

    iget-object v3, v0, Lp51/k;->CF:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    iget-object v5, v0, Lp51/k;->CG:Ljava/lang/Object;

    check-cast v5, Lc70/nk;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const-string v1, ": "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v8, v0, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_4
    iget-object v0, v11, Lh88/cr;->B:Lh88/q;

    sget-object v5, Lc70/nk;->CH:Lc70/nk;

    if-eqz v0, :cond_5

    invoke-virtual/range {v21 .. v21}, Lh88/d8;->B47()Lp53/d;

    move-result-object v0

    invoke-virtual {v0}, Lp53/d;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_5

    const-string v0, ": a widget with a connector has no Image. Use Icon or initials"

    invoke-virtual {v10, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {v8, v0, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_5
    invoke-virtual/range {v21 .. v21}, Lh88/d8;->B47()Lp53/d;

    move-result-object v0

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Lp53/d;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v16

    :cond_6
    :goto_2
    move-object/from16 v0, v16

    check-cast v0, Lp53/c;

    invoke-virtual {v0}, Lp53/c;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_7

    invoke-virtual {v0}, Lp53/c;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v0, v6

    check-cast v0, Ljava/lang/String;

    sget-object v1, Lh91/dm;->B:Lh91/dm;

    invoke-virtual {v11}, Lh88/cr;->B45()Ljava/util/Set;

    move-result-object v1

    :try_start_0
    invoke-static {v0, v1}, Lh91/dm;->C(Ljava/lang/String;Ljava/util/Set;)Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catch Lcom/anthropic/claude/madewidget/contract/HostError$Refused; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :catch_0
    const/4 v0, 0x0

    :goto_3
    if-eqz v0, :cond_6

    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_7
    const/16 v0, 0x8

    invoke-static {v3, v0}, Lp52/b2;->DJ(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_a

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_8
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v11, v3}, Lh88/cr;->B56(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->H()Z

    move-result v0

    if-eqz v0, :cond_9

    iget-object v0, v9, Lcom/anthropic/claude/madewidget/artifactsync/b;->C:Ljava/lang/String;

    invoke-static {v0, v3, v2}, Lp79/x;->CF(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_8

    :cond_9
    const-string v0, "Image: with claude.ask or data.json, each load() and each action sends at most 24 requests. A GET has at most 400 bytes of address and headers, and an Image() address at most 400 bytes. Send fewer, shorten the address or the headers, or skip that picture"

    invoke-interface {v8, v0, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_a
    new-instance v14, Lf53/n;

    move-object/from16 v16, v10

    move-object/from16 v17, p4

    move-object/from16 v18, p2

    move/from16 v19, v23

    const/16 v20, 0x1d

    invoke-direct/range {v14 .. v20}, Lf53/n;-><init>(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;IB)V

    invoke-virtual {v7, v4, v14}, Lh88/d8;->B49(Ljava/util/List;Lp69/j;)V

    move/from16 v23, v25

    goto/16 :goto_0

    :cond_b
    invoke-static {}, Lp52/v;->B3()V

    const/4 v0, 0x0

    throw v0

    :cond_c
    return-void
.end method

.method public final L(Ld64/dl;)Ljava/lang/Object;
    .locals 8

    iget-object v4, p1, Ld64/dl;->CH:Ljava/lang/Object;

    iget-boolean v0, p1, Ld64/dl;->CJ:Z

    const/4 v7, 0x0

    if-eqz v0, :cond_0

    iget v3, p1, Ld64/dl;->CG:I

    :try_start_0
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/anthropic/claude/madewidget/contract/ScriptFailure; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v4

    goto :goto_1

    :cond_0
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object v4, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->B:Lh88/dp;

    move-object v0, v4

    check-cast v0, Lh92/z;

    invoke-virtual {v0}, Lh92/z;->S()Lh88/c4;

    move-result-object v0

    iget-boolean v0, v0, Lh88/c4;->C:Z

    if-eqz v0, :cond_3

    invoke-virtual {p0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->J()I

    move-result v3

    :try_start_1
    sget-object v5, Lh88/c6;->INSTANCE:Lh88/c6;

    sget-object v0, Lh88/dq;->CK:Lh88/dq;

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->D(Lh88/dq;)Lh88/c2;

    move-result-object v6

    iput v3, p1, Ld64/dl;->CG:I

    const/4 v0, 0x1

    iput-boolean v0, p1, Ld64/dl;->CJ:Z
    :try_end_1
    .catch Lcom/anthropic/claude/madewidget/contract/ScriptFailure; {:try_start_1 .. :try_end_1} :catch_2

    :try_start_2
    check-cast v4, Lh92/z;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lh91/f3;

    const/4 v1, 0x3

    invoke-direct {v0, v4, p1, v1}, Lh91/f3;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v4, v5, v7, v6, v0}, Lh92/z;->BH(Lh88/c7;Ljava/lang/String;Lh88/c2;Lh91/f3;)Ljava/lang/Object;

    move-result-object v4
    :try_end_2
    .catch Lcom/anthropic/claude/madewidget/contract/ScriptFailure; {:try_start_2 .. :try_end_2} :catch_1

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v4, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    :try_start_3
    check-cast v4, Ljava/lang/String;
    :try_end_3
    .catch Lcom/anthropic/claude/madewidget/contract/ScriptFailure; {:try_start_3 .. :try_end_3} :catch_0

    return-object v4

    :catch_1
    move-exception v4

    goto :goto_1

    :catch_2
    move-exception v4

    :goto_1
    invoke-virtual {p0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->J()I

    move-result v0

    const/4 v1, 0x0

    if-ne v0, v3, :cond_2

    const/4 v1, 0x1

    :cond_2
    sget-object v0, Lc70/nk;->CK:Lc70/nk;

    const-string v2, "load()"

    invoke-virtual {p0, v0, v2, v4, v1}, Lcom/anthropic/claude/madewidget/artifactsync/b;->Q(Lc70/nk;Ljava/lang/String;Lcom/anthropic/claude/madewidget/contract/ScriptFailure;Z)V

    invoke-virtual {p0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->J()I

    move-result v0

    if-le v0, v3, :cond_3

    iget-object v0, v4, Lcom/anthropic/claude/madewidget/contract/ScriptFailure;->CF:Ljava/lang/String;

    iput-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->T:Ljava/lang/String;

    :cond_3
    return-object v7
.end method

.method public final M(Lh88/d8;Lh88/dq;Ljava/lang/String;)V
    .locals 29

    .line 1
    const-string v11, ")"

    .line 2
    .line 3
    invoke-virtual/range {p1 .. p1}, Lh88/d8;->getCount()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x7d0

    .line 8
    .line 9
    if-gt v0, v1, :cond_d

    .line 10
    .line 11
    move-object/from16 v8, p0

    .line 12
    .line 13
    iget-wide v0, v8, Lcom/anthropic/claude/madewidget/artifactsync/b;->N:J

    .line 14
    .line 15
    const-wide/16 v2, 0x4e20

    .line 16
    .line 17
    cmp-long v0, v0, v2

    .line 18
    .line 19
    if-gtz v0, :cond_d

    .line 20
    .line 21
    invoke-virtual/range {p1 .. p1}, Lg51/c;->hashCode()I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    .line 27
    .line 28
    move-result-object v0

    .line 29
    new-instance v1, Lp51/k;

    .line 30
    .line 31
    move-object/from16 v10, p2

    .line 32
    .line 33
    invoke-direct {v1, v10, v0}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 34
    .line 35
    .line 36
    iget-object v0, v8, Lcom/anthropic/claude/madewidget/artifactsync/b;->M:Ljava/util/LinkedHashSet;

    .line 37
    .line 38
    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_d

    .line 43
    .line 44
    new-instance v0, Lh75/bt;

    .line 45
    .line 46
    const/16 v1, 0x1b

    .line 47
    .line 48
    invoke-direct {v0, v1}, Lh75/bt;-><init>(B)V

    .line 49
    .line 50
    .line 51
    move-object/from16 v1, p1

    .line 52
    .line 53
    invoke-virtual {v1, v0}, Lh88/d8;->B38(Lp69/g;)Z

    .line 54
    .line 55
    .line 56
    move-result v0

    .line 57
    if-nez v0, :cond_d

    .line 58
    .line 59
    iget-object v0, v8, Lcom/anthropic/claude/madewidget/artifactsync/b;->H:Lh77/bp;

    .line 60
    .line 61
    move-object/from16 v26, v0

    .line 62
    .line 63
    invoke-virtual {v0}, Lh77/bp;->invoke()Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    check-cast v0, Ljava/lang/Number;

    .line 68
    .line 69
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 70
    .line 71
    .line 72
    move-result-wide v27

    .line 73
    new-instance v0, Lh88/ct;

    .line 74
    .line 75
    iget-wide v1, v10, Lh88/dq;->CG:D

    .line 76
    .line 77
    iget-wide v3, v10, Lh88/dq;->CH:D

    .line 78
    .line 79
    const-wide v5, 0x4071800000000000L    # 280.0

    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    cmpg-double v5, v3, v5

    .line 85
    .line 86
    const-wide v6, 0x406f400000000000L    # 250.0

    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    if-gez v5, :cond_1

    .line 92
    .line 93
    cmpg-double v5, v1, v6

    .line 94
    .line 95
    if-gez v5, :cond_0

    .line 96
    .line 97
    sget-object v5, Lh88/dq;->CJ:Lh88/dq;

    .line 98
    .line 99
    goto :goto_0

    .line 100
    :cond_0
    sget-object v5, Lh88/dq;->CK:Lh88/dq;

    .line 101
    .line 102
    goto :goto_0

    .line 103
    :cond_1
    cmpg-double v5, v1, v6

    .line 104
    .line 105
    if-gez v5, :cond_2

    .line 106
    .line 107
    sget-object v5, Lh88/dq;->CL:Lh88/dq;

    .line 108
    .line 109
    goto :goto_0

    .line 110
    :cond_2
    sget-object v5, Lh88/dq;->CM:Lh88/dq;

    .line 111
    .line 112
    :goto_0
    const-wide/high16 v6, 0x3ff0000000000000L    # 1.0

    .line 113
    .line 114
    invoke-direct/range {v0 .. v7}, Lh88/ct;-><init>(DDLh88/dq;D)V

    .line 115
    .line 116
    .line 117
    iget-object v9, v8, Lcom/anthropic/claude/madewidget/artifactsync/b;->G:Lh88/bj;

    .line 118
    .line 119
    check-cast v9, Lh82/bs;

    .line 120
    .line 121
    const-string v4, "Laying out a made widget failed ("

    .line 122
    .line 123
    new-instance v12, Lh84/l;

    .line 124
    .line 125
    iget-object v1, v9, Lh82/bs;->D:Lh82/fr;

    .line 126
    .line 127
    invoke-virtual {v1}, Lh82/fr;->G()F

    .line 128
    .line 129
    .line 130
    move-result v18

    .line 131
    iget-object v1, v9, Lh82/bs;->F:Lg62/c;

    .line 132
    .line 133
    invoke-interface {v1}, Lg62/c;->D()J

    .line 134
    .line 135
    .line 136
    move-result-wide v19

    .line 137
    invoke-virtual {v9}, Lh82/bs;->F()Lh84/m;

    .line 138
    .line 139
    .line 140
    move-result-object v1

    .line 141
    const/16 v2, 0x2f

    .line 142
    .line 143
    invoke-static {v1, v2}, Lh84/m;->B38(Lh84/m;I)Lh84/m;

    .line 144
    .line 145
    .line 146
    move-result-object v21

    .line 147
    sget-object v16, Lp52/bb;->CF:Lp52/bb;

    .line 148
    .line 149
    sget-object v17, Lp52/bc_;->CF:Lp52/bc_;

    .line 150
    .line 151
    sget-object v22, Lh84/g;->CF:Lh84/g;

    .line 152
    .line 153
    move-object v13, v0

    .line 154
    move-object/from16 v14, p1

    .line 155
    .line 156
    move-object/from16 v23, v16

    .line 157
    .line 158
    const/4 v15, 0x0

    .line 159
    const/16 v24, 0x0

    .line 160
    .line 161
    invoke-direct/range {v12 .. v24}, Lh84/l;-><init>(Lh88/ct;Lh88/d8;Lh84/b1;Ljava/util/Map;Ljava/util/Set;FJLh84/m;Lh84/g;Ljava/util/Map;Z)V

    .line 162
    .line 163
    .line 164
    const/4 v13, 0x0

    .line 165
    const/4 v15, 0x1

    .line 166
    :try_start_0
    const-string v0, "made_widget"

    .line 167
    .line 168
    const-string v1, "layout"

    .line 169
    .line 170
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object v0

    .line 174
    invoke-static {v0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    .line 175
    .line 176
    .line 177
    move-result-object v18

    .line 178
    new-instance v0, Lh88/bk;

    .line 179
    .line 180
    const-string v1, "the app cannot lay this out. Use simpler views"

    .line 181
    .line 182
    invoke-direct {v0, v1, v13}, Lh88/bk;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 183
    .line 184
    .line 185
    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    .line 186
    .line 187
    .line 188
    move-result-object v17
    :try_end_0
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/StackOverflowError; {:try_start_0 .. :try_end_0} :catch_2

    .line 189
    :try_start_1
    iget-object v3, v9, Lh82/bs;->C:Lh84/b2;

    .line 190
    .line 191
    new-instance v0, Le67/bz;

    .line 192
    .line 193
    invoke-direct {v0, v15}, Le67/bz;-><init>(B)V

    .line 194
    .line 195
    .line 196
    check-cast v3, Lh86/f;

    .line 197
    .line 198
    invoke-virtual {v3, v12, v0}, Lh86/f;->B(Lh84/l;Le67/bz;)Lh86/b;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    iget-object v0, v0, Lh86/b;->B:Lf33/c49;

    .line 203
    .line 204
    iget-object v0, v0, Lf33/c49;->K:Ljava/lang/Object;

    .line 205
    .line 206
    check-cast v0, Ljava/util/ArrayList;
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catch Ljava/lang/OutOfMemoryError; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/lang/StackOverflowError; {:try_start_1 .. :try_end_1} :catch_2

    .line 207
    .line 208
    goto :goto_3

    .line 209
    :catch_0
    move-exception v21

    .line 210
    goto :goto_1

    .line 211
    :catch_1
    move-exception v0

    .line 212
    goto :goto_2

    .line 213
    :goto_1
    :try_start_2
    sget-object v19, Lg59/z;->CG:Lg59/z;

    .line 214
    .line 215
    invoke-static/range {v21 .. v21}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 216
    .line 217
    .line 218
    move-result-object v0

    .line 219
    new-instance v3, Ljava/lang/StringBuilder;

    .line 220
    .line 221
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 225
    .line 226
    .line 227
    invoke-virtual {v3, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    .line 229
    .line 230
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 231
    .line 232
    .line 233
    move-result-object v20

    .line 234
    const/16 v22, 0x0

    .line 235
    .line 236
    const/16 v25, 0xa8

    .line 237
    .line 238
    invoke-static/range {v18 .. v25}, Lf04/dp;->C8(Ljava/util/List;Lg59/z;Ljava/lang/String;Ljava/lang/Throwable;ZLjava/util/Map;Ljava/lang/Throwable;I)V

    .line 239
    .line 240
    .line 241
    move-object/from16 v0, v17

    .line 242
    .line 243
    goto :goto_3

    .line 244
    :goto_2
    throw v0
    :try_end_2
    .catch Ljava/lang/OutOfMemoryError; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/lang/StackOverflowError; {:try_start_2 .. :try_end_2} :catch_2

    .line 245
    :catch_2
    new-instance v0, Lh88/bk;

    .line 246
    .line 247
    const-string v1, "the parts and their modifiers are nested too deep"

    .line 248
    .line 249
    invoke-direct {v0, v1, v13}, Lh88/bk;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 250
    .line 251
    .line 252
    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    :goto_3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 257
    .line 258
    .line 259
    move-result-object v16

    .line 260
    :cond_3
    :goto_4
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 261
    .line 262
    .line 263
    move-result v0

    .line 264
    if-eqz v0, :cond_c

    .line 265
    .line 266
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    check-cast v0, Lh88/bk;

    .line 271
    .line 272
    iget-object v14, v0, Lh88/bk;->C:Ljava/lang/String;

    .line 273
    .line 274
    iget-object v6, v0, Lh88/bk;->B:Ljava/lang/String;

    .line 275
    .line 276
    const/4 v3, 0x0

    .line 277
    if-eqz v14, :cond_a

    .line 278
    .line 279
    iget-object v0, v8, Lcom/anthropic/claude/madewidget/artifactsync/b;->D:Lh88/cr;

    .line 280
    .line 281
    invoke-virtual {v0}, Lh88/cr;->B52()Z

    .line 282
    .line 283
    .line 284
    move-result v1

    .line 285
    if-nez v1, :cond_4

    .line 286
    .line 287
    iget-boolean v0, v0, Lh88/cr;->D:Z

    .line 288
    .line 289
    if-eqz v0, :cond_9

    .line 290
    .line 291
    :cond_4
    new-instance v4, Ljava/util/ArrayList;

    .line 292
    .line 293
    const/4 v2, 0x3

    .line 294
    invoke-direct {v4, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 295
    .line 296
    .line 297
    :goto_5
    iget-object v7, v8, Lcom/anthropic/claude/madewidget/artifactsync/b;->C:Ljava/lang/String;

    .line 298
    .line 299
    if-ge v3, v2, :cond_5

    .line 300
    .line 301
    const-string v0, "\'\"`"

    .line 302
    .line 303
    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    .line 304
    .line 305
    .line 306
    move-result v0

    .line 307
    new-instance v1, Ljava/lang/StringBuilder;

    .line 308
    .line 309
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 310
    .line 311
    .line 312
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 313
    .line 314
    .line 315
    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 316
    .line 317
    .line 318
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 319
    .line 320
    .line 321
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    const/4 v1, 0x2

    .line 326
    invoke-static {v7, v0, v13, v15, v1}, Lp79/x;->CX(Ljava/lang/CharSequence;Ljava/lang/String;IZI)I

    .line 327
    .line 328
    .line 329
    move-result v0

    .line 330
    invoke-static {v4, v0, v3, v15}, Lz7/d;->F(Ljava/util/ArrayList;III)I

    .line 331
    .line 332
    .line 333
    move-result v3

    .line 334
    goto :goto_5

    .line 335
    :cond_5
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 336
    .line 337
    .line 338
    move-result v9

    .line 339
    const/4 v5, 0x0

    .line 340
    :cond_6
    const/4 v3, 0x0

    .line 341
    if-ge v5, v9, :cond_7

    .line 342
    .line 343
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 344
    .line 345
    .line 346
    move-result-object v3

    .line 347
    add-int/2addr v5, v15

    .line 348
    move-object v0, v3

    .line 349
    check-cast v0, Ljava/lang/Number;

    .line 350
    .line 351
    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    .line 352
    .line 353
    .line 354
    move-result v0

    .line 355
    if-ltz v0, :cond_6

    .line 356
    .line 357
    :cond_7
    check-cast v3, Ljava/lang/Integer;

    .line 358
    .line 359
    if-eqz v3, :cond_8

    .line 360
    .line 361
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 362
    .line 363
    .line 364
    move-result v0

    .line 365
    add-int/2addr v0, v15

    .line 366
    invoke-virtual {v14}, Ljava/lang/String;->length()I

    .line 367
    .line 368
    .line 369
    move-result v1

    .line 370
    add-int/2addr v1, v0

    .line 371
    invoke-virtual {v7, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 372
    .line 373
    .line 374
    move-result-object v14

    .line 375
    goto :goto_6

    .line 376
    :cond_8
    const/4 v14, 0x0

    .line 377
    :cond_9
    :goto_6
    if-eqz v14, :cond_3

    .line 378
    .line 379
    const/16 v0, 0x28

    .line 380
    .line 381
    invoke-static {v14, v0}, Lp79/x;->F8(Ljava/lang/String;I)Ljava/lang/String;

    .line 382
    .line 383
    .line 384
    move-result-object v0

    .line 385
    const-string v1, "\'"

    .line 386
    .line 387
    const-string v2, "\' "

    .line 388
    .line 389
    invoke-static {v1, v0, v2}, Ld54/ss;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 390
    .line 391
    .line 392
    move-result-object v3

    .line 393
    :cond_a
    new-instance v4, Lp51/k;

    .line 394
    .line 395
    invoke-direct {v4, v10, v6}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 396
    .line 397
    .line 398
    iget-object v5, v8, Lcom/anthropic/claude/madewidget/artifactsync/b;->L:Ljava/util/LinkedHashMap;

    .line 399
    .line 400
    invoke-virtual {v5, v4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 401
    .line 402
    .line 403
    move-result-object v0

    .line 404
    if-nez v0, :cond_3

    .line 405
    .line 406
    iget-object v7, v10, Lh88/dq;->CF:Ljava/lang/String;

    .line 407
    .line 408
    if-nez v3, :cond_b

    .line 409
    .line 410
    const-string v3, ""

    .line 411
    .line 412
    :cond_b
    const-string v0, "cut("

    .line 413
    .line 414
    const-string v1, ": "

    .line 415
    .line 416
    move-object/from16 v2, p3

    .line 417
    .line 418
    invoke-static {v0, v7, v11, v2, v1}, Ld2/fn;->P(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 419
    .line 420
    .line 421
    move-result-object v0

    .line 422
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 423
    .line 424
    .line 425
    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 426
    .line 427
    .line 428
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 429
    .line 430
    .line 431
    move-result-object v0

    .line 432
    invoke-interface {v5, v4, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 433
    .line 434
    .line 435
    goto/16 :goto_4

    .line 436
    .line 437
    :cond_c
    iget-wide v0, v8, Lcom/anthropic/claude/madewidget/artifactsync/b;->N:J

    .line 438
    .line 439
    invoke-virtual/range {v26 .. v26}, Lh77/bp;->invoke()Ljava/lang/Object;

    .line 440
    .line 441
    .line 442
    move-result-object v2

    .line 443
    check-cast v2, Ljava/lang/Number;

    .line 444
    .line 445
    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    .line 446
    .line 447
    .line 448
    move-result-wide v2

    .line 449
    sub-long v2, v2, v27

    .line 450
    .line 451
    add-long/2addr v0, v2

    .line 452
    iput-wide v0, v8, Lcom/anthropic/claude/madewidget/artifactsync/b;->N:J

    .line 453
    .line 454
    return-void

    .line 455
    :catch_3
    new-instance v0, Lcom/anthropic/claude/madewidget/contract/ScriptFailure$NoEngine;

    .line 456
    .line 457
    const-string v1, "no memory for the layout"

    .line 458
    .line 459
    const/4 v2, 0x6

    .line 460
    invoke-direct {v0, v1, v13, v2}, Lcom/anthropic/claude/madewidget/contract/ScriptFailure$NoEngine;-><init>(Ljava/lang/String;ZI)V

    .line 461
    .line 462
    .line 463
    throw v0

    .line 464
    :cond_d
    return-void
.end method

.method public final N(Lh83/b3;)Ljava/lang/String;
    .locals 4

    iget-object v0, p1, Lh83/b3;->B:Ljava/lang/String;

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->P(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->H()Z

    move-result p0

    if-eqz p0, :cond_0

    iget-object v0, p1, Lh83/b3;->F:Ljava/lang/String;

    goto :goto_0

    :cond_0
    iget-object v0, p1, Lh83/b3;->D:Ljava/lang/String;

    :goto_0
    const/16 v1, 0x28

    invoke-static {v0, v1}, Lp79/x;->F8(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    const-string v1, "("

    const-string v2, ")"

    invoke-static {v3, v1, v0, v2}, Lj7/b;->V(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final P(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->H()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->C:Ljava/lang/String;

    const/4 v0, 0x0

    invoke-static {p0, p1, v0}, Lp79/x;->CF(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    sget-object v0, Lcom/anthropic/claude/madewidget/artifactsync/b;->X:Lp79/v;

    invoke-virtual {v0, p1}, Lp79/v;->H(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    return-object p1

    :cond_1
    const-string v0, "(a text that is left out)"

    return-object v0
.end method

.method public final Q(Lc70/nk;Ljava/lang/String;Lcom/anthropic/claude/madewidget/contract/ScriptFailure;Z)V
    .locals 5

    instance-of v0, p3, Lcom/anthropic/claude/madewidget/contract/ScriptFailure$NoEngine;

    if-nez v0, :cond_7

    instance-of v3, p3, Lcom/anthropic/claude/madewidget/contract/ScriptFailure$TimedOut;

    if-nez v3, :cond_0

    instance-of v0, p3, Lcom/anthropic/claude/madewidget/contract/ScriptFailure$OutOfMemory;

    const/4 v4, 0x0

    if-eqz v0, :cond_1

    :cond_0
    const/4 v4, 0x1

    :cond_1
    if-nez p4, :cond_2

    instance-of v0, p3, Lcom/anthropic/claude/madewidget/contract/ScriptFailure$OutOfMemory;

    if-eqz v0, :cond_4

    :cond_2
    iget-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->C:Ljava/lang/String;

    invoke-virtual {p0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->H()Z

    move-result v1

    invoke-static {p3, v0, v1}, Lh83/b1;->B(Lcom/anthropic/claude/madewidget/contract/ScriptFailure;Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object v0

    const-string v1, ": "

    invoke-static {p2, v1, v0}, Le8/l;->X(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-eqz v3, :cond_3

    sget-object p1, Lc70/nk;->K0:Lc70/nk;

    :cond_3
    iget-object p0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->K:Ljava/util/LinkedHashMap;

    invoke-interface {p0, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    if-eqz v4, :cond_6

    if-nez p4, :cond_5

    instance-of p3, p3, Lcom/anthropic/claude/madewidget/contract/ScriptFailure$OutOfMemory;

    if-nez p3, :cond_5

    new-instance v0, Lcom/anthropic/claude/madewidget/contract/ScriptFailure$NoEngine;

    const-string v1, "the network did not answer"

    const/4 v2, 0x0

    const/4 v3, 0x6

    invoke-direct {v0, v1, v2, v3}, Lcom/anthropic/claude/madewidget/contract/ScriptFailure$NoEngine;-><init>(Ljava/lang/String;ZI)V

    goto :goto_0

    :cond_5
    new-instance v0, Lcom/anthropic/claude/madewidget/artifactsync/CheckRun$ScriptIsClosed;

    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    :goto_0
    throw v0

    :cond_6
    return-void

    :cond_7
    throw p3
.end method

.method public final R(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ld47/w;)Ljava/lang/Object;
    .locals 11

    .line 1
    iget-object v3, p4, Ld47/w;->CG:Ljava/lang/Object;

    .line 2
    .line 3
    iget-boolean v0, p4, Ld47/w;->CH:Z

    .line 4
    .line 5
    const/4 v10, 0x1

    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    iget-object v7, p4, Ld47/w;->CN:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast v7, Lh88/dq;

    .line 11
    .line 12
    iget-object p3, p4, Ld47/w;->CM:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p3, Ljava/util/Iterator;

    .line 15
    .line 16
    iget-object v6, p4, Ld47/w;->CL:Ljava/lang/Object;

    .line 17
    .line 18
    check-cast v6, Lh83/b4;

    .line 19
    .line 20
    iget-object p2, p4, Ld47/w;->CK:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast p2, Ljava/lang/String;

    .line 23
    .line 24
    iget-object p1, p4, Ld47/w;->CJ:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p1, Ljava/lang/String;

    .line 27
    .line 28
    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/anthropic/claude/madewidget/contract/ScriptFailure; {:try_start_0 .. :try_end_0} :catch_0

    .line 29
    .line 30
    .line 31
    goto :goto_1

    .line 32
    :catch_0
    move-exception v3

    .line 33
    goto :goto_3

    .line 34
    :cond_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    new-instance v6, Lh83/b4;

    .line 38
    .line 39
    invoke-direct {v6}, Lh83/b4;-><init>()V

    .line 40
    .line 41
    .line 42
    invoke-interface {p3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 43
    .line 44
    .line 45
    move-result-object p3

    .line 46
    :cond_1
    :goto_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    if-eqz v0, :cond_4

    .line 51
    .line 52
    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v7

    .line 56
    check-cast v7, Lh88/dq;

    .line 57
    .line 58
    :try_start_1
    iget-object v1, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->B:Lh88/dp;

    .line 59
    .line 60
    invoke-virtual {p0, v7}, Lcom/anthropic/claude/madewidget/artifactsync/b;->D(Lh88/dq;)Lh88/c2;

    .line 61
    .line 62
    .line 63
    move-result-object v4

    .line 64
    iput-object p1, p4, Ld47/w;->CJ:Ljava/lang/Object;

    .line 65
    .line 66
    iput-object p2, p4, Ld47/w;->CK:Ljava/lang/Object;

    .line 67
    .line 68
    iput-object v6, p4, Ld47/w;->CL:Ljava/lang/Object;

    .line 69
    .line 70
    iput-object p3, p4, Ld47/w;->CM:Ljava/lang/Object;

    .line 71
    .line 72
    iput-object v7, p4, Ld47/w;->CN:Ljava/lang/Object;

    .line 73
    .line 74
    iput-boolean v10, p4, Ld47/w;->CH:Z

    .line 75
    .line 76
    check-cast v1, Lh92/z;

    .line 77
    .line 78
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 79
    .line 80
    .line 81
    sget-wide v8, Lh88/bl;->C:J

    .line 82
    .line 83
    new-instance v0, Lh92/x;

    .line 84
    .line 85
    iget-object v2, v1, Lh92/z;->K4:Lh92/b3;

    .line 86
    .line 87
    move-object v3, p1

    .line 88
    const/4 v5, 0x0

    .line 89
    invoke-direct/range {v0 .. v5}, Lh92/x;-><init>(Lh92/z;Lh92/b3;Ljava/lang/String;Lh88/c2;Z)V

    .line 90
    .line 91
    .line 92
    new-instance v2, Ld62/w;

    .line 93
    .line 94
    const/16 v3, 0xc

    .line 95
    .line 96
    invoke-direct {v2, v1, p4, v3}, Ld62/w;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 97
    .line 98
    .line 99
    invoke-virtual {v1, v8, v9, v0, v2}, Lh92/z;->B5(JLp69/g;Ld62/w;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object v3
    :try_end_1
    .catch Lcom/anthropic/claude/madewidget/contract/ScriptFailure; {:try_start_1 .. :try_end_1} :catch_1

    .line 103
    sget-object v0, Lp59/b;->CF:Lp59/b;

    .line 104
    .line 105
    if-ne v3, v0, :cond_2

    .line 106
    .line 107
    return-object v0

    .line 108
    :cond_2
    :goto_1
    :try_start_2
    check-cast v3, Ljava/lang/Iterable;

    .line 109
    .line 110
    new-instance v4, Ljava/util/ArrayList;

    .line 111
    .line 112
    const/16 v0, 0xa

    .line 113
    .line 114
    invoke-static {v3, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    .line 115
    .line 116
    .line 117
    move-result v0

    .line 118
    invoke-direct {v4, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 119
    .line 120
    .line 121
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 122
    .line 123
    .line 124
    move-result-object v3

    .line 125
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 126
    .line 127
    .line 128
    move-result v0

    .line 129
    if-eqz v0, :cond_3

    .line 130
    .line 131
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object v0

    .line 135
    check-cast v0, Lh88/cm;

    .line 136
    .line 137
    iget-object v0, v0, Lh88/cm;->C:Lh88/d8;

    .line 138
    .line 139
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_2
    .catch Lcom/anthropic/claude/madewidget/contract/ScriptFailure; {:try_start_2 .. :try_end_2} :catch_1

    .line 140
    .line 141
    .line 142
    goto :goto_2

    .line 143
    :catch_1
    move-exception v3

    .line 144
    goto :goto_3

    .line 145
    :cond_3
    :try_start_3
    invoke-virtual {p0, v4, v7, p2, v6}, Lcom/anthropic/claude/madewidget/artifactsync/b;->K(Ljava/util/ArrayList;Lh88/dq;Ljava/lang/String;Lh83/b4;)V

    .line 146
    .line 147
    .line 148
    invoke-static {v4}, Lp52/b2;->C3(Ljava/util/List;)Ljava/lang/Object;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    check-cast v0, Lh88/d8;

    .line 153
    .line 154
    if-eqz v0, :cond_1

    .line 155
    .line 156
    invoke-virtual {p0, v0, v7, p2}, Lcom/anthropic/claude/madewidget/artifactsync/b;->M(Lh88/d8;Lh88/dq;Ljava/lang/String;)V
    :try_end_3
    .catch Lcom/anthropic/claude/madewidget/contract/ScriptFailure; {:try_start_3 .. :try_end_3} :catch_1

    .line 157
    .line 158
    .line 159
    goto :goto_0

    .line 160
    :goto_3
    iget-object v0, v7, Lh88/dq;->CF:Ljava/lang/String;

    .line 161
    .line 162
    const-string v1, "render("

    .line 163
    .line 164
    const-string v2, ")"

    .line 165
    .line 166
    invoke-static {v1, v0, v2, p2}, Lj7/b;->V(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 167
    .line 168
    .line 169
    move-result-object v0

    .line 170
    sget-object v1, Lc70/nk;->CM:Lc70/nk;

    .line 171
    .line 172
    invoke-virtual {p0, v1, v0, v3, v10}, Lcom/anthropic/claude/madewidget/artifactsync/b;->Q(Lc70/nk;Ljava/lang/String;Lcom/anthropic/claude/madewidget/contract/ScriptFailure;Z)V

    .line 173
    .line 174
    .line 175
    goto/16 :goto_0

    .line 176
    .line 177
    :cond_4
    return-object v6
.end method

.method public final S(Le32/mx;)Ljava/lang/Object;
    .locals 12

    iget-object v3, p1, Le32/mx;->CJ:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p1, Le32/mx;->CK:B

    sget-object v9, Lp59/b;->CF:Lp59/b;

    const/4 v10, 0x1

    const/4 v11, 0x0

    if-eqz v0, :cond_1

    iget v8, p1, Le32/mx;->CH:I

    if-eq v0, v10, :cond_0

    iget-object v4, p1, Le32/mx;->CN:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    iget-object v2, p1, Le32/mx;->CG:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v7, p1, Le32/mx;->CL:Ljava/lang/Object;

    check-cast v7, Lh83/b2;

    iget-object v6, p1, Le32/mx;->CP:Ljava/lang/Object;

    check-cast v6, Ljava/util/Set;

    check-cast v6, Ljava/util/Set;

    goto/16 :goto_3

    :cond_0
    iget-object v1, p1, Le32/mx;->CM:Ljava/lang/Object;

    check-cast v1, Lh83/b3;

    iget-object v2, p1, Le32/mx;->CG:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v7, p1, Le32/mx;->CL:Ljava/lang/Object;

    check-cast v7, Lh83/b2;

    iget-object v6, p1, Le32/mx;->CP:Ljava/lang/Object;

    check-cast v6, Ljava/util/Set;

    check-cast v6, Ljava/util/Set;

    goto :goto_1

    :cond_1
    new-instance v6, Ljava/util/LinkedHashSet;

    invoke-direct {v6}, Ljava/util/LinkedHashSet;-><init>()V

    :cond_2
    iget-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->P:Lp52/s;

    invoke-virtual {v0}, Lp52/s;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_6

    invoke-interface {v6}, Ljava/util/Set;->size()I

    move-result v1

    const/16 v2, 0xc

    if-ge v1, v2, :cond_6

    invoke-virtual {v0}, Lp52/s;->removeFirst()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lh83/b2;

    iget-object v2, v7, Lh83/b2;->C:Ljava/lang/String;

    iget-object v3, v7, Lh83/b2;->D:Lh83/b4;

    const/4 v8, 0x1

    :goto_0
    const/4 v0, 0x7

    if-ge v8, v0, :cond_2

    iget-object v0, v3, Lh83/b4;->B:Ljava/util/LinkedHashMap;

    iget-object v1, v7, Lh83/b2;->B:Lh83/b3;

    iget-object v1, v1, Lh83/b3;->B:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lh83/b3;

    if-eqz v1, :cond_2

    invoke-virtual {p0, v1}, Lcom/anthropic/claude/madewidget/artifactsync/b;->N(Lh83/b3;)Ljava/lang/String;

    move-result-object v0

    const-string v3, "action "

    invoke-virtual {v3, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    move-object v0, v6

    check-cast v0, Ljava/util/Set;

    iput-object v0, p1, Le32/mx;->CP:Ljava/lang/Object;

    iput-object v7, p1, Le32/mx;->CL:Ljava/lang/Object;

    iput-object v2, p1, Le32/mx;->CG:Ljava/lang/Object;

    iput-object v1, p1, Le32/mx;->CM:Ljava/lang/Object;

    iput-object v11, p1, Le32/mx;->CN:Ljava/lang/Object;

    iput v8, p1, Le32/mx;->CH:I

    iput-byte v10, p1, Le32/mx;->CK:B

    new-instance v5, Ld54/bp4;

    const/16 v0, 0x12

    invoke-direct {v5, p0, p1, v0}, Ld54/bp4;-><init>(Ljava/lang/Object;Lp58/f;B)V

    sget-object v3, Lh88/dq;->CK:Lh88/dq;

    move-object v0, p0

    invoke-virtual/range {v0 .. v5}, Lcom/anthropic/claude/madewidget/artifactsync/b;->V(Lh83/b3;Ljava/lang/String;Lh88/dq;Ljava/lang/String;Ld54/bp4;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v9, :cond_4

    :goto_1
    move-object v4, v3

    check-cast v4, Ljava/lang/String;

    if-eqz v4, :cond_2

    move-object v0, v6

    check-cast v0, Ljava/util/Collection;

    iget-object v3, v1, Lh83/b3;->B:Ljava/lang/String;

    invoke-interface {v0, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    iget-object v0, v1, Lh83/b3;->B:Ljava/lang/String;

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->P(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-le v8, v10, :cond_3

    const-string v0, " x"

    invoke-static {v0, v8}, Lz7/d;->R(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object v0

    goto :goto_2

    :cond_3
    const-string v0, ""

    :goto_2
    const-string v1, " after "

    invoke-static {v1, v3, v0}, Ld54/ss;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    move-object v0, v6

    check-cast v0, Ljava/util/Set;

    iput-object v0, p1, Le32/mx;->CP:Ljava/lang/Object;

    iput-object v7, p1, Le32/mx;->CL:Ljava/lang/Object;

    iput-object v2, p1, Le32/mx;->CG:Ljava/lang/Object;

    iput-object v11, p1, Le32/mx;->CM:Ljava/lang/Object;

    iput-object v4, p1, Le32/mx;->CN:Ljava/lang/Object;

    iput v8, p1, Le32/mx;->CH:I

    const/4 v0, 0x2

    iput-byte v0, p1, Le32/mx;->CK:B

    new-instance v0, Ld47/w;

    const/16 v1, 0xb

    invoke-direct {v0, p0, p1, v1}, Ld47/w;-><init>(Ljava/lang/Object;Lp58/f;B)V

    sget-object v1, Lh88/dq;->CP:Lp61/c;

    invoke-virtual {p0, v4, v3, v1, v0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->R(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ld47/w;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v9, :cond_5

    :cond_4
    return-object v9

    :cond_5
    :goto_3
    check-cast v3, Lh83/b4;

    invoke-virtual {p0, v3, v4}, Lcom/anthropic/claude/madewidget/artifactsync/b;->G(Lh83/b4;Ljava/lang/String;)V

    invoke-static {v4, v2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    add-int/2addr v8, v10

    move-object v2, v4

    goto/16 :goto_0

    :cond_6
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public final T(Lh34/jl;)Ljava/lang/Object;
    .locals 12

    sget-object v8, Lc70/nk;->K0:Lc70/nk;

    sget-object v9, Lc70/nk;->JZ:Lc70/nk;

    sget-object v10, Lc70/nk;->CL:Lc70/nk;

    iget-object v3, p1, Lh34/jl;->CG:Ljava/lang/Object;

    sget-object v6, Lp59/b;->CF:Lp59/b;

    iget-byte v7, p1, Lh34/jl;->CH:B

    const/4 v0, 0x1

    const/4 v1, 0x2

    const/4 v11, 0x3

    if-eqz v7, :cond_3

    if-eq v7, v0, :cond_2

    if-eq v7, v1, :cond_1

    iget-object v5, p1, Lh34/jl;->CK:Ljava/lang/Object;

    check-cast v5, Lh83/b4;

    iget-object v4, p1, Lh34/jl;->CJ:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    if-eq v7, v11, :cond_0

    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    goto :goto_3

    :cond_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/anthropic/claude/madewidget/artifactsync/CheckRun$ScriptIsClosed; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :cond_1
    iget-object v4, p1, Lh34/jl;->CJ:Ljava/lang/Object;

    check-cast v4, Ljava/lang/String;

    :try_start_1
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catch Lcom/anthropic/claude/madewidget/artifactsync/CheckRun$ScriptIsClosed; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :cond_3
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    :try_start_2
    iput-byte v0, p1, Lh34/jl;->CH:B

    new-instance v0, Ld64/dl;

    const/16 v2, 0xe

    invoke-direct {v0, p0, p1, v2}, Ld64/dl;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->L(Ld64/dl;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v6, :cond_4

    :goto_0
    move-object v4, v3

    check-cast v4, Ljava/lang/String;

    const-string v3, ""

    iput-object v4, p1, Lh34/jl;->CJ:Ljava/lang/Object;

    iput-byte v1, p1, Lh34/jl;->CH:B

    sget-object v0, Lh88/dq;->CP:Lp61/c;

    new-instance v1, Ld47/w;

    const/16 v2, 0xb

    invoke-direct {v1, p0, p1, v2}, Ld47/w;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v4, v3, v0, v1}, Lcom/anthropic/claude/madewidget/artifactsync/b;->R(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ld47/w;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v6, :cond_4

    :goto_1
    move-object v5, v3

    check-cast v5, Lh83/b4;

    invoke-virtual {p0, v5, v4}, Lcom/anthropic/claude/madewidget/artifactsync/b;->G(Lh83/b4;Ljava/lang/String;)V

    iput-object v4, p1, Lh34/jl;->CJ:Ljava/lang/Object;

    iput-object v5, p1, Lh34/jl;->CK:Ljava/lang/Object;

    iput-byte v11, p1, Lh34/jl;->CH:B

    new-instance v0, Le32/mx;

    const/4 v1, 0x6

    invoke-direct {v0, p0, p1, v1}, Le32/mx;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->S(Le32/mx;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v6, :cond_4

    :goto_2
    const/4 v0, 0x0

    iput-object v0, p1, Lh34/jl;->CJ:Ljava/lang/Object;

    iput-object v0, p1, Lh34/jl;->CK:Ljava/lang/Object;

    const/4 v0, 0x4

    iput-byte v0, p1, Lh34/jl;->CH:B

    new-instance v0, Lh83/b6;

    invoke-direct {v0, p0, p1}, Lh83/b6;-><init>(Lcom/anthropic/claude/madewidget/artifactsync/b;Lp58/f;)V

    invoke-virtual {p0, v4, v5, v0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->W(Ljava/lang/String;Lh83/b4;Lh83/b6;)Ljava/lang/Object;

    move-result-object v0
    :try_end_2
    .catch Lcom/anthropic/claude/madewidget/artifactsync/CheckRun$ScriptIsClosed; {:try_start_2 .. :try_end_2} :catch_0

    if-ne v0, v6, :cond_5

    :cond_4
    return-object v6

    :catch_0
    :cond_5
    :goto_3
    iget-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->D:Lh88/cr;

    iget-object v3, v0, Lh88/cr;->G:Lh88/cl;

    if-eqz v3, :cond_8

    iget-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->Q:Ljava/util/LinkedHashSet;

    iget-object v1, v3, Lh88/cl;->B:Ljava/lang/String;

    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    iget-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->K:Ljava/util/LinkedHashMap;

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-virtual {p0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->J()I

    move-result v0

    if-eqz v0, :cond_7

    :cond_6
    const/4 v3, 0x0

    :cond_7
    if-eqz v3, :cond_8

    iget-object v4, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->K:Ljava/util/LinkedHashMap;

    iget-object v0, v3, Lh88/cl;->B:Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "input: no Button runs the action \'"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\', or widget.actions does not have it"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v4, v0, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_8
    iget-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->B:Lh88/dp;

    check-cast v0, Lh92/z;

    iget-object v0, v0, Lh92/z;->CN:Lcom/anthropic/claude/madewidget/contract/b;

    iget-object v0, v0, Lcom/anthropic/claude/madewidget/contract/b;->B:Ljava/util/List;

    invoke-static {v0, v11}, Lp52/b2;->DJ(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lh88/c1;

    iget-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->D:Lh88/cr;

    iget-object v0, v0, Lh88/cr;->B:Lh88/q;

    if-eqz v0, :cond_9

    const-string v0, "a widget with a connector has no fetch()"

    goto :goto_5

    :cond_9
    iget-object v0, v3, Lh88/c1;->C:Ljava/lang/String;

    const-string v1, ". With the defaults and the listed options, each request must work"

    invoke-static {v0, v1}, Le8/l;->B8(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :goto_5
    iget-object v1, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->K:Ljava/util/LinkedHashMap;

    iget-object v2, v3, Lh88/c1;->B:Ljava/lang/String;

    const-string v3, "fetch("

    const-string v4, "): "

    invoke-static {v3, v2, v4, v0}, Lj7/b;->V(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {v1, v0, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_4

    :cond_a
    iget-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->B:Lh88/dp;

    check-cast v0, Lh92/z;

    iget-object v0, v0, Lh92/z;->CN:Lcom/anthropic/claude/madewidget/contract/b;

    iget-object v0, v0, Lcom/anthropic/claude/madewidget/contract/b;->P:Lh88/cp;

    if-eqz v0, :cond_b

    invoke-virtual {v0}, Lh88/cp;->B()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_b

    iget-object v1, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->K:Ljava/util/LinkedHashMap;

    const-string v2, "fetch: "

    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sget-object v2, Lc70/nk;->CH:Lc70/nk;

    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_b
    iget-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->D:Lh88/cr;

    iget-object v1, v0, Lh88/cr;->B:Lh88/q;

    if-eqz v1, :cond_f

    iget-boolean v0, v0, Lh88/cr;->D:Z

    const/4 v2, 0x1

    if-nez v0, :cond_10

    iget-object v0, v1, Lh88/q;->D:Ljava/util/List;

    if-eqz v0, :cond_c

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_e

    :cond_c
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_d
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_e

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh88/q$b;

    invoke-static {v0}, Lh91/bb;->B(Lh88/q$b;)Z

    move-result v0

    if-eqz v0, :cond_d

    goto :goto_6

    :cond_e
    const/4 v2, 0x0

    goto :goto_6

    :cond_f
    invoke-virtual {v0}, Lh88/cr;->B42()Z

    move-result v2

    :cond_10
    :goto_6
    if-eqz v2, :cond_11

    iget-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->B:Lh88/dp;

    check-cast v0, Lh92/z;

    iget-object v0, v0, Lh92/z;->CN:Lcom/anthropic/claude/madewidget/contract/b;

    iget v0, v0, Lcom/anthropic/claude/madewidget/contract/b;->Q:I

    if-lez v0, :cond_11

    iget-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->K:Ljava/util/LinkedHashMap;

    const-string v1, "actions: a tap made a second write. With claude.ask, data.json or a tool that sends, the app asks the person before a write, and only once in a tap, so give each write its own tap"

    invoke-interface {v0, v1, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_11
    iget-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->L:Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_7
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_12

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iget-object v1, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->K:Ljava/util/LinkedHashMap;

    sget-object v2, Lc70/nk;->JX:Lc70/nk;

    invoke-interface {v1, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_7

    :cond_12
    filled-new-array {v8, v9}, [Lc70/nk;

    move-result-object v0

    invoke-static {v0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    iget-object v5, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->K:Ljava/util/LinkedHashMap;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_13
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_14

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Lc70/nk;

    invoke-virtual {v5, v0}, Ljava/util/LinkedHashMap;->containsValue(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_13

    :cond_14
    check-cast v3, Lc70/nk;

    if-nez v3, :cond_15

    iget-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->K:Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0}, Lp52/b2;->C2(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc70/nk;

    :cond_15
    iget-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->K:Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    const/16 v1, 0xc

    invoke-static {v0, v1}, Lp52/b2;->DJ(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v4

    iget-object v0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->B:Lh88/dp;

    check-cast v0, Lh92/z;

    iget-object v0, v0, Lh92/z;->CN:Lcom/anthropic/claude/madewidget/contract/b;

    iget-object v5, v0, Lcom/anthropic/claude/madewidget/contract/b;->S:Ljava/util/Set;

    iget-object p0, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->S:Ljava/util/LinkedHashSet;

    invoke-interface {p0}, Ljava/util/Set;->isEmpty()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_16

    if-eq v3, v8, :cond_16

    move-object v1, p0

    :cond_16
    new-instance v0, Lh83/b0;

    invoke-direct {v0, v4, v3, v5, v1}, Lh83/b0;-><init>(Ljava/util/List;Lc70/nk;Ljava/util/Set;Ljava/util/LinkedHashSet;)V

    return-object v0
.end method

.method public final V(Lh83/b3;Ljava/lang/String;Lh88/dq;Ljava/lang/String;Ld54/bp4;)Ljava/lang/Object;
    .locals 4

    iget-object v3, p5, Ld54/bp4;->CH:Ljava/lang/Object;

    iget-boolean v0, p5, Ld54/bp4;->CJ:Z

    if-eqz v0, :cond_0

    iget v2, p5, Ld54/bp4;->CG:I

    iget-object p4, p5, Ld54/bp4;->CK:Ljava/lang/Object;

    check-cast p4, Ljava/lang/String;

    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Lcom/anthropic/claude/madewidget/contract/ScriptFailure; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v3

    goto :goto_1

    :cond_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->J()I

    move-result v2

    :try_start_1
    iget-object v3, p0, Lcom/anthropic/claude/madewidget/artifactsync/b;->B:Lh88/dp;

    iget-object p1, p1, Lh83/b3;->C:Lh88/c5;

    invoke-virtual {p0, p3}, Lcom/anthropic/claude/madewidget/artifactsync/b;->D(Lh88/dq;)Lh88/c2;

    move-result-object p3

    iput-object p4, p5, Ld54/bp4;->CK:Ljava/lang/Object;

    iput v2, p5, Ld54/bp4;->CG:I

    const/4 v0, 0x1

    iput-boolean v0, p5, Ld54/bp4;->CJ:Z
    :try_end_1
    .catch Lcom/anthropic/claude/madewidget/contract/ScriptFailure; {:try_start_1 .. :try_end_1} :catch_2

    :try_start_2
    check-cast v3, Lh92/z;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lh91/f3;

    const/4 v1, 0x3

    invoke-direct {v0, v3, p5, v1}, Lh91/f3;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v3, p1, p2, p3, v0}, Lh92/z;->BH(Lh88/c7;Ljava/lang/String;Lh88/c2;Lh91/f3;)Ljava/lang/Object;

    move-result-object v3
    :try_end_2
    .catch Lcom/anthropic/claude/madewidget/contract/ScriptFailure; {:try_start_2 .. :try_end_2} :catch_1

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    :try_start_3
    check-cast v3, Ljava/lang/String;
    :try_end_3
    .catch Lcom/anthropic/claude/madewidget/contract/ScriptFailure; {:try_start_3 .. :try_end_3} :catch_0

    return-object v3

    :catch_1
    move-exception v3

    goto :goto_1

    :catch_2
    move-exception v3

    :goto_1
    invoke-virtual {p0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->J()I

    move-result v0

    const/4 v1, 0x0

    if-ne v0, v2, :cond_2

    const/4 v1, 0x1

    :cond_2
    sget-object v0, Lc70/nk;->CL:Lc70/nk;

    invoke-virtual {p0, v0, p4, v3, v1}, Lcom/anthropic/claude/madewidget/artifactsync/b;->Q(Lc70/nk;Ljava/lang/String;Lcom/anthropic/claude/madewidget/contract/ScriptFailure;Z)V

    const/4 v0, 0x0

    return-object v0
.end method

.method public final W(Ljava/lang/String;Lh83/b4;Lh83/b6;)Ljava/lang/Object;
    .locals 21

    move-object/from16 v8, p3

    iget-object v3, v8, Lh83/b6;->K2:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, v8, Lh83/b6;->K4:B

    sget-object v20, Lp59/b;->CF:Lp59/b;

    move-object/from16 v15, p0

    if-eqz v0, :cond_1

    iget v6, v8, Lh83/b6;->K1:I

    iget v11, v8, Lh83/b6;->K0:I

    const/4 v1, 0x1

    if-eq v0, v1, :cond_0

    iget-wide v12, v8, Lh83/b6;->JZ:J

    iget-object v4, v8, Lh83/b6;->JX:Ljava/lang/String;

    iget-object v0, v8, Lh83/b6;->CN:Ljava/util/Set;

    move-object/from16 v16, v0

    check-cast v16, Ljava/util/Set;

    iget-object v10, v8, Lh83/b6;->CM:Ljava/util/Map;

    check-cast v10, Ljava/util/Map;

    iget-object v9, v8, Lh83/b6;->CJ:Lh88/dq;

    iget-object v14, v8, Lh83/b6;->CH:Ljava/util/Iterator;

    iget-object v0, v8, Lh83/b6;->CG:Lh83/b4;

    move-object/from16 p2, v0

    iget-object v0, v8, Lh83/b6;->CF:Ljava/lang/String;

    move-object/from16 v17, v0

    goto/16 :goto_6

    :cond_0
    iget-wide v12, v8, Lh83/b6;->JZ:J

    iget-object v7, v8, Lh83/b6;->CP:Lh83/b3;

    iget-object v0, v8, Lh83/b6;->CN:Ljava/util/Set;

    move-object/from16 v16, v0

    check-cast v16, Ljava/util/Set;

    iget-object v10, v8, Lh83/b6;->CM:Ljava/util/Map;

    check-cast v10, Ljava/util/Map;

    iget-object v0, v8, Lh83/b6;->CL:Lh83/b4;

    move-object/from16 v18, v0

    iget-object v0, v8, Lh83/b6;->CK:Ljava/lang/String;

    move-object/from16 p1, v0

    iget-object v9, v8, Lh83/b6;->CJ:Lh88/dq;

    iget-object v14, v8, Lh83/b6;->CH:Ljava/util/Iterator;

    iget-object v0, v8, Lh83/b6;->CG:Lh83/b4;

    move-object/from16 p2, v0

    iget-object v0, v8, Lh83/b6;->CF:Ljava/lang/String;

    move-object/from16 v17, v0

    goto/16 :goto_5

    :cond_1
    new-instance v14, Lp52/d;

    sget-object v0, Lh88/dq;->CP:Lp61/c;

    const/4 v1, 0x0

    invoke-direct {v14, v0, v1}, Lp52/d;-><init>(Ljava/lang/Object;B)V

    const-wide v12, 0x139408dcbbf7a44L

    :goto_0
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_11

    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lh88/dq;

    iget-object v0, v15, Lcom/anthropic/claude/madewidget/artifactsync/b;->K:Ljava/util/LinkedHashMap;

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_11

    new-instance v10, Ljava/util/LinkedHashMap;

    invoke-direct {v10}, Ljava/util/LinkedHashMap;-><init>()V

    new-instance v16, Ljava/util/LinkedHashSet;

    invoke-direct/range {v16 .. v16}, Ljava/util/LinkedHashSet;-><init>()V

    move-object/from16 v17, p1

    move-object/from16 v18, p2

    const/4 v11, 0x1

    :goto_1
    const/16 v0, 0x19

    if-ge v11, v0, :cond_c

    move-object/from16 v0, v18

    iget-object v0, v0, Lh83/b4;->C:Ljava/util/LinkedHashMap;

    invoke-virtual {v0, v9}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-nez v0, :cond_2

    sget-object v0, Lp52/b9;->CF:Lp52/b9;

    :cond_2
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v19

    :cond_3
    :goto_2
    invoke-interface/range {v19 .. v19}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface/range {v19 .. v19}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lh83/b3;

    invoke-static {v1}, Lcom/anthropic/claude/madewidget/artifactsync/b;->X(Lh83/b3;)Ljava/lang/String;

    move-result-object v1

    move-object/from16 v2, v16

    invoke-interface {v2, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_4
    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v19

    invoke-interface/range {v19 .. v19}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_8

    invoke-interface/range {v19 .. v19}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh83/b3;

    invoke-static {v0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->X(Lh83/b3;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {v10, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    const/4 v1, 0x0

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v1

    :cond_5
    new-instance v3, Ljava/lang/Integer;

    invoke-direct {v3, v1}, Ljava/lang/Integer;-><init>(I)V

    :cond_6
    :goto_3
    invoke-interface/range {v19 .. v19}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-interface/range {v19 .. v19}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh83/b3;

    invoke-static {v0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->X(Lh83/b3;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {v10, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    const/4 v1, 0x0

    if-eqz v0, :cond_7

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v1

    :cond_7
    new-instance v0, Ljava/lang/Integer;

    invoke-direct {v0, v1}, Ljava/lang/Integer;-><init>(I)V

    invoke-virtual {v3, v0}, Ljava/lang/Integer;->compareTo(Ljava/lang/Object;)I

    move-result v1

    if-lez v1, :cond_6

    move-object v3, v0

    goto :goto_3

    :cond_8
    if-eqz v3, :cond_c

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v6

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v5, 0x0

    :cond_9
    :goto_4
    if-ge v5, v2, :cond_b

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    add-int/lit8 v5, v5, 0x1

    move-object v0, v7

    check-cast v0, Lh83/b3;

    invoke-static {v0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->X(Lh83/b3;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {v10, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    const/4 v1, 0x0

    if-eqz v0, :cond_a

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v1

    :cond_a
    if-ne v1, v6, :cond_9

    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_b
    const/16 v0, 0xd

    shl-long v0, v12, v0

    xor-long/2addr v0, v12

    const/4 v2, 0x7

    ushr-long v4, v0, v2

    xor-long/2addr v0, v4

    const/16 v2, 0x11

    shl-long v12, v0, v2

    xor-long/2addr v12, v0

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v0

    int-to-long v0, v0

    invoke-static {v12, v13, v0, v1}, Ljava/lang/Long;->remainderUnsigned(JJ)J

    move-result-wide v0

    long-to-int v0, v0

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lh83/b3;

    invoke-static {v7}, Lcom/anthropic/claude/madewidget/artifactsync/b;->X(Lh83/b3;)Ljava/lang/String;

    move-result-object v0

    add-int/lit8 v1, v6, 0x1

    new-instance v2, Ljava/lang/Integer;

    invoke-direct {v2, v1}, Ljava/lang/Integer;-><init>(I)V

    invoke-interface {v10, v0, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v15, v7}, Lcom/anthropic/claude/madewidget/artifactsync/b;->N(Lh83/b3;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, v9, Lh88/dq;->CF:Ljava/lang/String;

    const-string v2, "action "

    const-string v3, " in "

    invoke-static {v2, v0, v3, v1}, Lj7/b;->V(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v0, v17

    iput-object v0, v8, Lh83/b6;->CF:Ljava/lang/String;

    move-object/from16 v0, p2

    iput-object v0, v8, Lh83/b6;->CG:Lh83/b4;

    iput-object v14, v8, Lh83/b6;->CH:Ljava/util/Iterator;

    iput-object v9, v8, Lh83/b6;->CJ:Lh88/dq;

    move-object/from16 v0, p1

    iput-object v0, v8, Lh83/b6;->CK:Ljava/lang/String;

    move-object/from16 v0, v18

    iput-object v0, v8, Lh83/b6;->CL:Lh83/b4;

    move-object v0, v10

    check-cast v0, Ljava/util/Map;

    iput-object v0, v8, Lh83/b6;->CM:Ljava/util/Map;

    move-object/from16 v0, v16

    check-cast v0, Ljava/util/Set;

    iput-object v0, v8, Lh83/b6;->CN:Ljava/util/Set;

    iput-object v7, v8, Lh83/b6;->CP:Lh83/b3;

    const/4 v0, 0x0

    iput-object v0, v8, Lh83/b6;->JX:Ljava/lang/String;

    iput-wide v12, v8, Lh83/b6;->JZ:J

    iput v11, v8, Lh83/b6;->K0:I

    iput v6, v8, Lh83/b6;->K1:I

    const/4 v0, 0x1

    iput-byte v0, v8, Lh83/b6;->K4:B

    new-instance v5, Ld54/bp4;

    const/16 v0, 0x12

    invoke-direct {v5, v15, v8, v0}, Ld54/bp4;-><init>(Ljava/lang/Object;Lp58/f;B)V

    move-object v0, v15

    move-object v1, v7

    move-object/from16 v2, p1

    move-object v3, v9

    invoke-virtual/range {v0 .. v5}, Lcom/anthropic/claude/madewidget/artifactsync/b;->V(Lh83/b3;Ljava/lang/String;Lh88/dq;Ljava/lang/String;Ld54/bp4;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v0, v20

    if-eq v3, v0, :cond_f

    :goto_5
    move-object v4, v3

    check-cast v4, Ljava/lang/String;

    if-nez v4, :cond_d

    :cond_c
    move-object/from16 p1, v17

    goto/16 :goto_0

    :cond_d
    move-object/from16 v0, p1

    invoke-virtual {v4, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_e

    move-object/from16 v0, v16

    check-cast v0, Ljava/util/Collection;

    invoke-static {v7}, Lcom/anthropic/claude/madewidget/artifactsync/b;->X(Lh83/b3;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_7

    :cond_e
    invoke-interface/range {v16 .. v16}, Ljava/util/Set;->clear()V

    invoke-virtual {v15, v7}, Lcom/anthropic/claude/madewidget/artifactsync/b;->N(Lh83/b3;)Ljava/lang/String;

    move-result-object v0

    const-string v1, " after "

    const-string v2, " taps, the last one "

    invoke-static {v11, v1, v2, v0}, Lh0/ct;->Q(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v9}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    move-object/from16 v0, v17

    iput-object v0, v8, Lh83/b6;->CF:Ljava/lang/String;

    move-object/from16 v0, p2

    iput-object v0, v8, Lh83/b6;->CG:Lh83/b4;

    iput-object v14, v8, Lh83/b6;->CH:Ljava/util/Iterator;

    iput-object v9, v8, Lh83/b6;->CJ:Lh88/dq;

    const/4 v1, 0x0

    iput-object v1, v8, Lh83/b6;->CK:Ljava/lang/String;

    iput-object v1, v8, Lh83/b6;->CL:Lh83/b4;

    move-object v0, v10

    check-cast v0, Ljava/util/Map;

    iput-object v0, v8, Lh83/b6;->CM:Ljava/util/Map;

    move-object/from16 v0, v16

    check-cast v0, Ljava/util/Set;

    iput-object v0, v8, Lh83/b6;->CN:Ljava/util/Set;

    iput-object v1, v8, Lh83/b6;->CP:Lh83/b3;

    iput-object v4, v8, Lh83/b6;->JX:Ljava/lang/String;

    iput-wide v12, v8, Lh83/b6;->JZ:J

    iput v11, v8, Lh83/b6;->K0:I

    iput v6, v8, Lh83/b6;->K1:I

    const/4 v0, 0x2

    iput-byte v0, v8, Lh83/b6;->K4:B

    new-instance v0, Ld47/w;

    const/16 v1, 0xb

    invoke-direct {v0, v15, v8, v1}, Ld47/w;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v15, v4, v3, v5, v0}, Lcom/anthropic/claude/madewidget/artifactsync/b;->R(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ld47/w;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v0, v20

    if-ne v3, v0, :cond_10

    :cond_f
    return-object v20

    :cond_10
    :goto_6
    move-object/from16 v18, v3

    check-cast v18, Lh83/b4;

    move-object/from16 p1, v4

    :goto_7
    add-int/lit8 v11, v11, 0x1

    goto/16 :goto_1

    :cond_11
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

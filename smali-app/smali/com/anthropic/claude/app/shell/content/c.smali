.class public final synthetic Lcom/anthropic/claude/app/shell/content/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public final synthetic CF:B


# direct methods
.method public synthetic constructor <init>(B)V
    .locals 0

    iput-byte p1, p0, Lcom/anthropic/claude/app/shell/content/c;->CF:B

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    iget-byte p0, p0, Lcom/anthropic/claude/app/shell/content/c;->CF:B

    const-string v8, "triggerId"

    const/4 v6, 0x0

    packed-switch p0, :pswitch_data_0

    check-cast p1, Lcom/anthropic/claude/app/shell/content/k;

    new-instance v0, Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;

    iget-object v1, p1, Lcom/anthropic/claude/app/shell/content/k;->B:Ljava/lang/String;

    const-string v2, ""

    invoke-direct {v0, v1, v2}, Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v2, Lcom/anthropic/claude/app/shell/content/ScheduledTaskLinkHint;

    invoke-direct {v2, v1}, Lcom/anthropic/claude/app/shell/content/ScheduledTaskLinkHint;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v2}, Lcom/anthropic/claude/app/shell/content/d;->L(Lcom/anthropic/router/model/Destination;Ll04/d0;)Ll04/fd;

    move-result-object v0

    return-object v0

    :pswitch_0
    check-cast p1, Ll04/z;

    invoke-virtual {p1, v8}, Ll04/z;->B42(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lk32/fp;->B(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    new-instance v1, Lcom/anthropic/claude/app/shell/content/k;

    invoke-direct {v1, v0}, Lcom/anthropic/claude/app/shell/content/k;-><init>(Ljava/lang/String;)V

    :cond_0
    return-object v1

    :pswitch_1
    check-cast p1, Lcom/anthropic/claude/app/shell/content/j;

    sget-object v0, Lcom/anthropic/claude/chat/navigation/AllChatsList;->INSTANCE:Lcom/anthropic/claude/chat/navigation/AllChatsList;

    new-instance v1, Lcom/anthropic/claude/app/shell/content/CoworkListHint;

    iget-object v2, p1, Lcom/anthropic/claude/app/shell/content/j;->B:Ljava/lang/String;

    invoke-direct {v1, v2}, Lcom/anthropic/claude/app/shell/content/CoworkListHint;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v1}, Lcom/anthropic/claude/app/shell/content/d;->L(Lcom/anthropic/router/model/Destination;Ll04/d0;)Ll04/fd;

    move-result-object v0

    return-object v0

    :pswitch_2
    check-cast p1, Ll04/z;

    new-instance v3, Lcom/anthropic/claude/app/shell/content/j;

    invoke-static {p1}, Lj77/c6;->B5(Ll04/z;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-static {v0}, Ld54/cp;->J(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_1
    sget-object v0, Ld54/cp;->B:Ll04/g0;

    const-string v1, "cowork"

    invoke-static {v1}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    sget-object v2, Lp52/b9;->CF:Lp52/b9;

    invoke-static {v0, v6, v1, v2}, Lj77/w;->C1(Ll04/g0;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Ljava/lang/String;

    move-result-object v0

    :goto_0
    invoke-direct {v3, v0}, Lcom/anthropic/claude/app/shell/content/j;-><init>(Ljava/lang/String;)V

    return-object v3

    :pswitch_3
    check-cast p1, Lk58/bl;

    sget-object v3, Lcom/anthropic/claude/app/shell/content/b;->B:Li9/d;

    const/4 v9, 0x1

    if-nez v3, :cond_2

    new-instance v0, Ld48/bw;

    invoke-direct {v0, v9}, Ld48/bw;-><init>(B)V

    new-instance v3, Li9/d;

    const v1, -0x33bbef6f    # -5.1397188E7f

    invoke-direct {v3, v1, v0, v6}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    sput-object v3, Lcom/anthropic/claude/app/shell/content/b;->B:Li9/d;

    :cond_2
    sget-object v5, Lcom/anthropic/claude/app/shell/content/b;->C:Li9/d;

    if-nez v5, :cond_3

    new-instance v0, Ld54/fk;

    const/16 v1, 0xb

    invoke-direct {v0, v1}, Ld54/fk;-><init>(B)V

    new-instance v5, Li9/d;

    const v1, -0x120046d9

    invoke-direct {v5, v1, v0, v6}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    sput-object v5, Lcom/anthropic/claude/app/shell/content/b;->C:Li9/d;

    :cond_3
    const-class v0, Lcom/anthropic/claude/app/shell/content/CoworkScheduledTasks;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-static {v0}, Lg51/p;->B(Ljava/lang/Class;)Lg51/n;

    move-result-object v2

    move-object v0, p1

    const/4 v4, 0x0

    invoke-virtual/range {v0 .. v5}, Lk58/bl;->B(Lp70/h;Lq09/d;Li9/d;Lh75/p;Li9/d;)V

    sget-object v3, Lcom/anthropic/claude/app/shell/content/b;->D:Li9/d;

    const/4 v10, 0x2

    if-nez v3, :cond_4

    new-instance v1, Ld48/bw;

    invoke-direct {v1, v10}, Ld48/bw;-><init>(B)V

    new-instance v3, Li9/d;

    const v2, -0x5298a6b8

    invoke-direct {v3, v2, v1, v6}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    sput-object v3, Lcom/anthropic/claude/app/shell/content/b;->D:Li9/d;

    :cond_4
    sget-object v5, Lcom/anthropic/claude/app/shell/content/b;->F:Li9/d;

    if-nez v5, :cond_5

    new-instance v1, Ld54/fk;

    const/16 v2, 0xc

    invoke-direct {v1, v2}, Ld54/fk;-><init>(B)V

    new-instance v5, Li9/d;

    const v2, 0x4be190b5    # 2.956529E7f

    invoke-direct {v5, v2, v1, v6}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    sput-object v5, Lcom/anthropic/claude/app/shell/content/b;->F:Li9/d;

    :cond_5
    const-class v2, Lcom/anthropic/claude/app/shell/content/CoworkScheduledTaskRuns;

    invoke-static {v2}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-static {v2}, Lg51/p;->B(Ljava/lang/Class;)Lg51/n;

    move-result-object v2

    invoke-virtual/range {v0 .. v5}, Lk58/bl;->B(Lp70/h;Lq09/d;Li9/d;Lh75/p;Li9/d;)V

    sget-object v3, Lcom/anthropic/claude/app/shell/content/b;->G:Li9/d;

    const/4 v11, 0x3

    if-nez v3, :cond_6

    new-instance v1, Ld48/bw;

    invoke-direct {v1, v11}, Ld48/bw;-><init>(B)V

    new-instance v3, Li9/d;

    const v2, -0x6814d477

    invoke-direct {v3, v2, v1, v6}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    sput-object v3, Lcom/anthropic/claude/app/shell/content/b;->G:Li9/d;

    :cond_6
    sget-object v5, Lcom/anthropic/claude/app/shell/content/b;->H:Li9/d;

    if-nez v5, :cond_7

    new-instance v1, Ld54/fk;

    const/16 v2, 0xe

    invoke-direct {v1, v2}, Ld54/fk;-><init>(B)V

    new-instance v5, Li9/d;

    const v2, -0x74f1de42

    invoke-direct {v5, v2, v1, v6}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    sput-object v5, Lcom/anthropic/claude/app/shell/content/b;->H:Li9/d;

    :cond_7
    const-class v2, Lcom/anthropic/claude/app/shell/content/CoworkScheduledTaskHistory;

    invoke-static {v2}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-static {v2}, Lg51/p;->B(Ljava/lang/Class;)Lg51/n;

    move-result-object v2

    invoke-virtual/range {v0 .. v5}, Lk58/bl;->B(Lp70/h;Lq09/d;Li9/d;Lh75/p;Li9/d;)V

    sget-object v5, Lcom/anthropic/claude/app/shell/content/b;->J:Li9/d;

    if-nez v5, :cond_8

    new-instance v1, Ld54/fk;

    const/16 v2, 0xd

    invoke-direct {v1, v2}, Ld54/fk;-><init>(B)V

    new-instance v5, Li9/d;

    const v2, 0x4bf59a9f    # 3.2191806E7f

    invoke-direct {v5, v2, v1, v6}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    sput-object v5, Lcom/anthropic/claude/app/shell/content/b;->J:Li9/d;

    :cond_8
    const-class v2, Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;

    invoke-static {v2}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-static {v2}, Lg51/p;->B(Ljava/lang/Class;)Lg51/n;

    move-result-object v2

    const/4 v3, 0x0

    invoke-virtual/range {v0 .. v5}, Lk58/bl;->B(Lp70/h;Lq09/d;Li9/d;Lh75/p;Li9/d;)V

    sget-object v5, Lcom/anthropic/claude/app/shell/content/b;->K:Li9/d;

    if-nez v5, :cond_9

    new-instance v1, Ld54/fk;

    const/16 v2, 0xa

    invoke-direct {v1, v2}, Ld54/fk;-><init>(B)V

    new-instance v5, Li9/d;

    const v2, 0x6015c640

    invoke-direct {v5, v2, v1, v6}, Li9/d;-><init>(ILjava/lang/Object;Z)V

    sput-object v5, Lcom/anthropic/claude/app/shell/content/b;->K:Li9/d;

    :cond_9
    const-class v2, Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTaskHistory;

    invoke-static {v2}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-static {v2}, Lg51/p;->B(Ljava/lang/Class;)Lg51/n;

    move-result-object v2

    invoke-virtual/range {v0 .. v5}, Lk58/bl;->B(Lp70/h;Lq09/d;Li9/d;Lh75/p;Li9/d;)V

    new-instance v6, Lcom/anthropic/claude/app/shell/content/c;

    invoke-direct {v6, v9}, Lcom/anthropic/claude/app/shell/content/c;-><init>(B)V

    const-string v1, "/cowork"

    const-string v2, "The chat list"

    const-string v4, "cowork_home"

    const/4 v5, 0x0

    const/16 v7, 0x14

    invoke-static/range {v0 .. v7}, Lk58/bl;->H(Lk58/bl;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Lp69/g;I)V

    new-instance v1, Lcom/anthropic/claude/app/shell/content/c;

    invoke-direct {v1, v10}, Lcom/anthropic/claude/app/shell/content/c;-><init>(B)V

    const-class v2, Lcom/anthropic/claude/app/shell/content/j;

    invoke-static {v2}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v2

    invoke-virtual {p1, v2, v1}, Lk58/bl;->C(Lp70/h;Lp69/g;)V

    const-string v1, "sessionId"

    const-string v2, "cse_0123456789"

    invoke-static {v1, v2}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v6, Ld55/gr;

    invoke-direct {v6, v9}, Ld55/gr;-><init>(B)V

    const-string v1, "/cowork/{sessionId}/{rest...}"

    const-string v2, "A Cowork session, for a `cse_` or `session_` id and any path under it. An id with a character other than a letter, a digit, `_` or `-` is refused"

    const-string v4, "cowork_session"

    const/16 v7, 0x10

    invoke-static/range {v0 .. v7}, Lk58/bl;->H(Lk58/bl;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Lp69/g;I)V

    new-instance v1, Ld55/gr;

    invoke-direct {v1, v10}, Ld55/gr;-><init>(B)V

    const-class v2, Ld55/hh;

    invoke-static {v2}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v2

    invoke-virtual {p1, v2, v1}, Lk58/bl;->C(Lp70/h;Lp69/g;)V

    const-string v1, "trig_01AbCdEf"

    invoke-static {v8, v1}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v6, Lcom/anthropic/claude/app/shell/content/c;

    invoke-direct {v6, v11}, Lcom/anthropic/claude/app/shell/content/c;-><init>(B)V

    const-string v1, "/scheduled-task/{triggerId}/{rest...}"

    const-string v2, "A scheduled task\'s page, for a well-formed `trig_` id and any path under it. An account that can\'t reach the Scheduled pages gets the task\'s web page"

    const-string v4, "scheduled_task"

    invoke-static/range {v0 .. v7}, Lk58/bl;->H(Lk58/bl;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/Map;Lp69/g;I)V

    new-instance v0, Lcom/anthropic/claude/app/shell/content/c;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, Lcom/anthropic/claude/app/shell/content/c;-><init>(B)V

    const-class v1, Lcom/anthropic/claude/app/shell/content/k;

    invoke-static {v1}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-virtual {p1, v1, v0}, Lk58/bl;->C(Lp70/h;Lp69/g;)V

    new-instance v0, Ld55/gr;

    invoke-direct {v0, v11}, Ld55/gr;-><init>(B)V

    const-class v1, Ld55/ld;

    invoke-static {v1}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-virtual {p1, v1, v0}, Lk58/bl;->C(Lp70/h;Lp69/g;)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

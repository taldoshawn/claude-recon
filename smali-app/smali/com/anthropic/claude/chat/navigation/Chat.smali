.class public final Lcom/anthropic/claude/chat/navigation/Chat;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/router/model/Destination;
.implements Lk58/bg;
.implements Lcom/anthropic/claude/ui/navigation/PickedFromList;
.implements Lk58/cv;
.implements Lk58/c5;
.implements Lk58/dn;


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.chat.navigation.Chat\nparams\nc:#0"


# instance fields
.field public final B:Ld98/b50;


# direct methods
.method public constructor <init>(Ld98/b50;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    return-void
.end method

.method public static a(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, Ld98/b49;->B:Ld98/b49;

    return-object v0
.end method


# virtual methods
.method public final B()I
    .locals 3

    iget-object p0, p0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    iget-object v2, p0, Ld98/b50;->B:Lk26/g;

    if-eqz v2, :cond_2

    instance-of v0, v2, Lk26/c;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Ld98/b50;->L()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_0
    instance-of v0, v2, Lk26/f;

    if-eqz v0, :cond_1

    check-cast v2, Lk26/f;

    iget-object v0, v2, Lk26/f;->B:Lk26/bk;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eq v0, v1, :cond_1

    :goto_0
    return v1

    :cond_1
    const/4 v0, 0x2

    return v0

    :cond_2
    invoke-static {}, Lo80/k;->X()V

    const/4 v0, 0x0

    return v0
.end method

.method public final B30()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final B35()Ljava/lang/String;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-virtual {p0}, Ld98/b50;->M()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final BD()I
    .locals 1

    const/4 v0, 0x2

    return v0
.end method

.method public final CJ()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    iget-boolean v1, v0, Ld98/b50;->D:Z

    if-eqz v1, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    iget-object v0, v0, Ld98/b50;->B:Lk26/g;

    return-object v0
.end method

.method public final CM(Lcom/anthropic/router/model/Destination;)Lcom/anthropic/router/model/Destination;
    .locals 62

    new-instance v61, Lcom/anthropic/claude/chat/navigation/Chat;

    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    iget-boolean v1, v0, Ld98/b50;->Q:Z

    if-nez v1, :cond_0

    invoke-interface/range {p1 .. p1}, Lcom/anthropic/router/model/Destination;->TH()Z

    move-result v1

    const/4 v9, 0x0

    if-eqz v1, :cond_1

    :cond_0
    const/4 v9, 0x1

    :cond_1
    invoke-interface/range {p1 .. p1}, Lcom/anthropic/router/model/Destination;->FB()Z

    move-result v10

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    const/16 v53, 0x0

    const/16 v54, 0x0

    const/16 v55, 0x0

    const/16 v56, 0x0

    const/16 v57, 0x0

    const/16 v58, -0x3001

    const/16 v59, -0x1

    const/16 v60, 0xfff

    invoke-static/range {v0 .. v60}, Ld98/b50;->B(Ld98/b50;Lk26/g;Ljava/lang/String;Ld12/c1;ZLjava/lang/String;ZZZZZZZZLjava/lang/String;Ljava/util/List;ZLh70/b6;ZLh70/p;Ljava/lang/Long;Ld98/cw1;Ld98/h;ZZZLjava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ld98/p;Ld98/c;Lh70/z;Lc84/g6;ZLk26/s;ZLe32/rs;ZZLc09/b6;ZZZZZZZZZZLjava/lang/String;Lk26/b;Ljava/lang/String;Ll04/bf;ZZIII)Ld98/b50;

    move-result-object v0

    move-object/from16 v1, v61

    invoke-direct {v1, v0}, Lcom/anthropic/claude/chat/navigation/Chat;-><init>(Ld98/b50;)V

    return-object v61
.end method

.method public final CT()Ll04/c;
    .locals 1

    sget-object v0, Lj67/b;->CH:Lj67/b;

    return-object v0
.end method

.method public final FB()Z
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    iget-boolean v0, v0, Ld98/b50;->R:Z

    return v0
.end method

.method public final JD(Lcom/anthropic/router/model/Destination;)Z
    .locals 5

    iget-object p0, p0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-virtual {p0}, Ld98/b50;->M()Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    if-nez v3, :cond_0

    return v4

    :cond_0
    instance-of v0, p1, Lk58/dn;

    if-eqz v0, :cond_3

    instance-of v0, p1, Lcom/anthropic/claude/chat/navigation/Chat;

    if-nez v0, :cond_3

    check-cast p1, Lk58/dn;

    invoke-interface {p1}, Lk58/dn;->B35()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-static {v0}, Lj77/z;->C0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :cond_1
    invoke-static {v3}, Lj77/z;->C0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    :cond_2
    if-eqz v2, :cond_3

    const/4 v0, 0x1

    return v0

    :cond_3
    return v4
.end method

.method public final K2()I
    .locals 2

    iget-object p0, p0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    iget-object v0, p0, Ld98/b50;->B:Lk26/g;

    instance-of v0, v0, Lk26/d;

    if-eqz v0, :cond_0

    iget-object v0, p0, Ld98/b50;->BT:Lk26/s;

    sget-object v1, Lk26/r;->INSTANCE:Lk26/r;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x3

    return v0
.end method

.method public final MD()Z
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    iget-boolean v0, v0, Ld98/b50;->N:Z

    return v0
.end method

.method public final SD()I
    .locals 2

    iget-object p0, p0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    iget-object v0, p0, Ld98/b50;->B:Lk26/g;

    instance-of v0, v0, Lk26/d;

    if-eqz v0, :cond_0

    iget-object v0, p0, Ld98/b50;->BT:Lk26/s;

    sget-object v1, Lk26/r;->INSTANCE:Lk26/r;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x3

    return v0
.end method

.method public final TH()Z
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    iget-boolean v0, v0, Ld98/b50;->Q:Z

    return v0
.end method

.method public final VM()Z
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    iget-boolean v0, v0, Ld98/b50;->K:Z

    return v0
.end method

.method public final VX(Lcom/anthropic/router/model/Destination;)Z
    .locals 2

    iget-object v0, p0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-virtual {v0}, Ld98/b50;->P()Lk26/f;

    move-result-object v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-virtual {v0}, Ld98/b50;->N()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    :cond_0
    iget-object p0, p0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-virtual {p0}, Ld98/b50;->H()Z

    move-result v0

    if-nez v0, :cond_1

    instance-of v0, p1, Lcom/anthropic/claude/chat/navigation/Chat;

    if-eqz v0, :cond_1

    check-cast p1, Lcom/anthropic/claude/chat/navigation/Chat;

    iget-object v0, p1, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    iget-boolean v1, v0, Ld98/b50;->K:Z

    if-nez v1, :cond_1

    iget-boolean v0, v0, Ld98/b50;->P:Z

    if-nez v0, :cond_1

    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public final XM(Lcom/anthropic/router/model/Destination;)Z
    .locals 6

    instance-of v0, p1, Lcom/anthropic/claude/chat/navigation/Chat;

    if-eqz v0, :cond_3

    iget-object p0, p0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    check-cast p1, Lcom/anthropic/claude/chat/navigation/Chat;

    iget-object v4, p1, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    iget-object v3, p0, Ld98/b50;->B:Lk26/g;

    invoke-static {v3}, Ld54/dz;->B8(Ljava/lang/Object;)I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_2

    const/4 v1, 0x0

    const/4 v5, 0x1

    if-eqz v0, :cond_1

    if-eq v0, v5, :cond_0

    iget-boolean v1, v4, Ld98/b50;->C1:Z

    goto :goto_0

    :cond_0
    iget-object v0, v4, Ld98/b50;->L:Ljava/lang/String;

    check-cast v3, Lk26/f;

    iget-object v2, v3, Lk26/f;->C:Ljava/lang/String;

    if-eqz v0, :cond_1

    invoke-virtual {v0, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    :cond_1
    :goto_0
    if-eqz v1, :cond_3

    return v5

    :cond_2
    invoke-static {}, Lo80/k;->X()V

    :cond_3
    const/4 v0, 0x0

    return v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v1, 0x1

    if-ne p0, p1, :cond_0

    return v1

    :cond_0
    instance-of v0, p1, Lcom/anthropic/claude/chat/navigation/Chat;

    const/4 v2, 0x0

    if-nez v0, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/anthropic/claude/chat/navigation/Chat;

    iget-object p0, p0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    iget-object v0, p1, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-static {p0, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    return v2

    :cond_2
    return v1
.end method

.method public final getKey()Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    iget-object v2, v0, Ld98/b50;->BT:Lk26/s;

    sget-object v0, Lk26/r;->INSTANCE:Lk26/r;

    invoke-static {v2, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-virtual {p0}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Lk32/bp;

    invoke-direct {v1, v0}, Lk32/bp;-><init>(Ljava/lang/String;)V

    return-object v1

    :cond_0
    instance-of v0, v2, Lk26/q;

    if-eqz v0, :cond_1

    iget-object p0, p0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-virtual {p0}, Ld98/b50;->C()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Lk32/bp;

    invoke-direct {v1, v0}, Lk32/bp;-><init>(Ljava/lang/String;)V

    new-instance v0, Lp51/k;

    invoke-direct {v0, v1, v2}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v0

    :cond_1
    invoke-static {}, Lo80/k;->X()V

    const/4 v0, 0x0

    return-object v0
.end method

.method public final getParent()Lcom/anthropic/router/model/Destination;
    .locals 3

    iget-object p0, p0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    iget-object v0, p0, Ld98/b50;->C:Ljava/lang/String;

    if-eqz v0, :cond_0

    new-instance v1, Lcom/anthropic/claude/project/navigation/ProjectDetails;

    new-instance v2, Li75/cg;

    invoke-direct {v2, v0}, Li75/cg;-><init>(Ljava/lang/String;)V

    invoke-direct {v1, v2}, Lcom/anthropic/claude/project/navigation/ProjectDetails;-><init>(Li75/cg;)V

    return-object v1

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final hashCode()I
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/chat/navigation/Chat;->B:Ld98/b50;

    invoke-virtual {p0}, Ld98/b50;->hashCode()I

    move-result v0

    return v0
.end method

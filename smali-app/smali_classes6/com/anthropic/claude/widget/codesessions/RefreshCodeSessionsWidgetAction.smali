.class public final Lcom/anthropic/claude/widget/codesessions/RefreshCodeSessionsWidgetAction;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lu7/b;
.implements Lg16/p;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final B(Landroid/content/Context;Lu6/m;Lu5/h;Lp58/f;)Ljava/lang/Object;
    .locals 11

    const-class v0, Lk89/b5;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lk89/b5;

    sget-object v10, Lk92/br;->B:Lk92/br;

    const-class v0, Lg62/c;

    invoke-static {v0, v1}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg62/c;

    invoke-interface {v0}, Lg62/c;->F()Lp80/n;

    move-result-object v8

    new-instance v9, Lk89/c;

    invoke-direct {v9}, Lk89/c;-><init>()V

    new-instance v0, Lk73/gb;

    const-string v4, ""

    const-string v5, "452a1869801f"

    const/4 v3, 0x0

    const/4 v6, 0x0

    const/16 v7, 0x1a

    invoke-direct/range {v0 .. v7}, Lk73/gb;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    check-cast p4, Lp60/l;

    new-instance p0, Lj10/bg;

    const/4 v1, 0x5

    invoke-direct {p0, v10, p4, v1}, Lj10/bg;-><init>(Ljava/lang/Object;Lp58/f;B)V

    move-object v5, v10

    move-object v6, p1

    move-object v7, p2

    move-object v10, v0

    invoke-virtual/range {v5 .. v11}, Lk92/br;->D(Landroid/content/Context;Lu6/m;Lp80/n;Lu6/bv;Lp69/b;Lj10/bg;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_0

    return-object v0

    :cond_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

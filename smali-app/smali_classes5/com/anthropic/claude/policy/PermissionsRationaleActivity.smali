.class public final Lcom/anthropic/claude/policy/PermissionsRationaleActivity;
.super Lb6/s;
.source "SourceFile"

# interfaces
.implements Lg16/p;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lb6/s;-><init>()V

    return-void
.end method


# virtual methods
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 4

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lg28/c;->C(Landroid/content/Intent;)V

    invoke-super {p0, p1}, Lb6/s;->onCreate(Landroid/os/Bundle;)V

    sget-object v0, Lk56/n4;->P:Lk56/c2;

    invoke-static {p0}, Lk56/c2;->K(Landroid/app/Activity;)V

    new-instance v3, Lk54/p;

    new-instance v0, Lm4/br;

    invoke-direct {v0, p0}, Lm4/br;-><init>(Landroid/content/Context;)V

    const-class v1, Lk54/bc_;

    const/4 v2, 0x0

    invoke-static {v1, v2}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lk54/bc_;

    invoke-direct {v3, v0, v1}, Lk54/p;-><init>(Lm4/dm;Lk54/bc_;)V

    sget-object v0, Lg16/b1;->V:Lg16/b0;

    const-class v1, Ljava/lang/String;

    invoke-static {v1, v0}, Ld54/ss;->H(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v3, v0, v2, v2, v2}, Lk54/p;->D(Ljava/lang/String;ZZZ)Z

    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    return-void
.end method

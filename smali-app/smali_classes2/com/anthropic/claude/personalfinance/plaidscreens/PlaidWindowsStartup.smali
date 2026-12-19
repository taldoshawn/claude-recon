.class public final Lcom/anthropic/claude/personalfinance/plaidscreens/PlaidWindowsStartup;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lb94/c;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final B()Ljava/util/List;
    .locals 1

    const-class v0, Landroidx/lifecycle/ProcessLifecycleInitializer;

    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final C(Landroid/content/Context;)Ljava/lang/Object;
    .locals 1

    sget-object v0, Li52/t;->CF:Li52/t;

    invoke-virtual {v0, p1}, Li52/t;->F(Landroid/content/Context;)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

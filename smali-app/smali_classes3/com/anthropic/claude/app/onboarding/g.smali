.class public final Lcom/anthropic/claude/app/onboarding/g;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final synthetic B:Lcom/anthropic/claude/app/onboarding/g;

.field public static final C:Ljava/util/Map;


# direct methods
.method static constructor <clinit>()V
    .locals 10

    new-instance v0, Lcom/anthropic/claude/app/onboarding/g;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/anthropic/claude/app/onboarding/g;->B:Lcom/anthropic/claude/app/onboarding/g;

    new-instance v1, Ld48/g;

    const/16 v0, 0xb

    invoke-direct {v1, v0}, Ld48/g;-><init>(B)V

    new-instance v0, Lp51/k;

    const-string v2, "intro"

    invoke-direct {v0, v2, v1}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v2, Ld48/g;

    const/16 v1, 0xc

    invoke-direct {v2, v1}, Ld48/g;-><init>(B)V

    new-instance v1, Lp51/k;

    const-string v3, "name"

    invoke-direct {v1, v3, v2}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v3, Ld48/g;

    const/16 v2, 0xd

    invoke-direct {v3, v2}, Ld48/g;-><init>(B)V

    new-instance v2, Lp51/k;

    const-string v4, "age"

    invoke-direct {v2, v4, v3}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v4, Ld48/g;

    const/16 v3, 0xe

    invoke-direct {v4, v3}, Ld48/g;-><init>(B)V

    new-instance v3, Lp51/k;

    const-string v5, "phone"

    invoke-direct {v3, v5, v4}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v5, Ld48/g;

    const/16 v4, 0xf

    invoke-direct {v5, v4}, Ld48/g;-><init>(B)V

    new-instance v4, Lp51/k;

    const-string v6, "permission"

    invoke-direct {v4, v6, v5}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v6, Ld48/g;

    const/16 v5, 0x10

    invoke-direct {v6, v5}, Ld48/g;-><init>(B)V

    new-instance v5, Lp51/k;

    const-string v7, "grove"

    invoke-direct {v5, v7, v6}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v7, Ld48/g;

    const/16 v6, 0x11

    invoke-direct {v7, v6}, Ld48/g;-><init>(B)V

    new-instance v6, Lp51/k;

    const-string v8, "subscription"

    invoke-direct {v6, v8, v7}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v8, Ld48/g;

    const/16 v7, 0x12

    invoke-direct {v8, v7}, Ld48/g;-><init>(B)V

    new-instance v7, Lp51/k;

    const-string v9, "connectors"

    invoke-direct {v7, v9, v8}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array/range {v0 .. v7}, [Lp51/k;

    move-result-object v0

    invoke-static {v0}, Lp52/bk;->BC([Lp51/k;)Ljava/util/Map;

    move-result-object v0

    sput-object v0, Lcom/anthropic/claude/app/onboarding/g;->C:Ljava/util/Map;

    return-void
.end method

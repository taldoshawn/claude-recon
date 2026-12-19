.class public final Lcom/anthropic/claude/usage/navigation/PlanUsageTransactions;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/usage/navigation/UsagePage;


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/usage/navigation/PlanUsageTransactions;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.usage.navigation.PlanUsageTransactions\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/usage/navigation/PlanUsageTransactions;

    const v1, -0x1418e47f

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/usage/navigation/PlanUsageTransactions;->INSTANCE:Lcom/anthropic/claude/usage/navigation/PlanUsageTransactions;

    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "PlanUsageTransactions"

    return-object v0
.end method

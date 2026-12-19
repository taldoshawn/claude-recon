.class public final Lcom/anthropic/claude/usage/navigation/PlanUsage;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/usage/navigation/UsagePage;


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/usage/navigation/PlanUsage;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.usage.navigation.PlanUsage\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/usage/navigation/PlanUsage;

    const v1, -0x671a0ff4

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/usage/navigation/PlanUsage;->INSTANCE:Lcom/anthropic/claude/usage/navigation/PlanUsage;

    return-void
.end method


# virtual methods
.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "PlanUsage"

    return-object v0
.end method

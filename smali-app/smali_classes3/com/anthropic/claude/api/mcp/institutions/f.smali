.class public final Lcom/anthropic/claude/api/mcp/institutions/f;
.super Lc92/n;
.source "SourceFile"


# static fields
.field public static final F:Lcom/anthropic/claude/api/mcp/institutions/f;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/api/mcp/institutions/f;

    sget-object v1, Ld09/mf;->F:Ld09/mf;

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lc92/n;-><init>(Lq09/d;B)V

    sput-object v0, Lcom/anthropic/claude/api/mcp/institutions/f;->F:Lcom/anthropic/claude/api/mcp/institutions/f;

    return-void
.end method


# virtual methods
.method public final C(Ljava/lang/Exception;Ljava/lang/String;)V
    .locals 2

    instance-of v0, p1, Lcom/anthropic/claude/api/mcp/institutions/NoText;

    if-nez v0, :cond_0

    sget-object v0, Lc92/k;->B:Lc92/h;

    sget-object v0, Lc92/j;->CJ:Lc92/j;

    const-string v1, "DashboardInsight.follow_up_month"

    invoke-static {p1, v0, v1}, Lz7/d;->B1(Ljava/lang/Exception;Lc92/j;Ljava/lang/String;)V

    :cond_0
    return-void
.end method

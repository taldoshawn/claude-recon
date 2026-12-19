.class public abstract Lcom/anthropic/claude/api/mcp/institutions/g;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final B:Lp79/v;

.field public static final C:Lp79/v;

.field public static final D:Lc86/v;

.field public static final F:Ld09/x1;

.field public static final G:Lc86/v;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lp79/v;

    const-string v1, "[0-9]{4}-[0-9]{2}"

    invoke-direct {v0, v1}, Lp79/v;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/api/mcp/institutions/g;->B:Lp79/v;

    new-instance v0, Lp79/v;

    const-string v1, "y?(MMMM|MMM)?(EEEE|EEE)?d?"

    invoke-direct {v0, v1}, Lp79/v;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/api/mcp/institutions/g;->C:Lp79/v;

    new-instance v0, Lc86/v;

    const/16 v1, 0x18

    invoke-direct {v0, v1}, Lc86/v;-><init>(B)V

    sput-object v0, Lcom/anthropic/claude/api/mcp/institutions/g;->D:Lc86/v;

    sget-object v0, Ld09/x1;->CF:Ld09/x1;

    sput-object v0, Lcom/anthropic/claude/api/mcp/institutions/g;->F:Ld09/x1;

    new-instance v0, Lc86/v;

    const/16 v1, 0x19

    invoke-direct {v0, v1}, Lc86/v;-><init>(B)V

    sput-object v0, Lcom/anthropic/claude/api/mcp/institutions/g;->G:Lc86/v;

    return-void
.end method

.method public static final B(Ljava/lang/String;Ljava/lang/String;)Lq02/b9;
    .locals 2

    const/4 v1, 0x0

    if-eqz p0, :cond_1

    sget-object v0, Lcom/anthropic/claude/api/mcp/institutions/g;->B:Lp79/v;

    invoke-virtual {v0, p0}, Lp79/v;->H(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 p0, 0x0

    :cond_0
    if-eqz p0, :cond_1

    :try_start_0
    sget-object v0, Lq02/b9;->Companion:Lq02/b8;

    invoke-static {v0, p0}, Lq02/b8;->B(Lq02/b8;Ljava/lang/CharSequence;)Lq02/b9;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    invoke-static {p1}, Lcom/anthropic/claude/api/mcp/institutions/g;->C(Ljava/lang/String;)V

    throw v1

    :cond_1
    return-object v1
.end method

.method public static final C(Ljava/lang/String;)V
    .locals 1

    new-instance v0, Lcom/anthropic/claude/api/mcp/institutions/UnreadableTextEntry;

    invoke-direct {v0, p0}, Lcom/anthropic/claude/api/mcp/institutions/UnreadableTextEntry;-><init>(Ljava/lang/String;)V

    throw v0
.end method

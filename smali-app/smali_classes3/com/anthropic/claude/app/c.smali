.class public final Lcom/anthropic/claude/app/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public final synthetic CF:Landroid/content/Context;

.field public final synthetic CG:Lk54/bc_;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lk54/bc_;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/c;->CF:Landroid/content/Context;

    iput-object p2, p0, Lcom/anthropic/claude/app/c;->CG:Lk54/bc_;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Lg65/m;

    iget-object v0, p1, Lg65/m;->B:Ljava/lang/String;

    check-cast p2, Lp69/b;

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    invoke-virtual {v0}, Landroid/net/Uri;->normalizeScheme()Landroid/net/Uri;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, p0, Lcom/anthropic/claude/app/c;->CG:Lk54/bc_;

    iget-object p0, p0, Lcom/anthropic/claude/app/c;->CF:Landroid/content/Context;

    invoke-static {p0, v0, v1, p2}, Lcom/anthropic/claude/app/d;->C(Landroid/content/Context;Landroid/net/Uri;Lk54/bc_;Lp69/b;)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

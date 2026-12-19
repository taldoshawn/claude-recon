.class public final Lcom/anthropic/claude/app/b9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ld44/fr;


# instance fields
.field public final B:Lp51/p;

.field public final C:Ld38/c0;


# direct methods
.method public constructor <init>(Lp51/p;Ld38/c0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/b9;->B:Lp51/p;

    iput-object p2, p0, Lcom/anthropic/claude/app/b9;->C:Ld38/c0;

    return-void
.end method


# virtual methods
.method public final B(Ll04/fd;)Z
    .locals 1

    invoke-static {p1}, Lcom/anthropic/claude/app/b8;->D(Ll04/fd;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p0, p0, Lcom/anthropic/claude/app/b9;->B:Lp51/p;

    invoke-virtual {p0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld37/n;

    invoke-virtual {v0}, Ld37/n;->F()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

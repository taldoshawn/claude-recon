.class public abstract Lcom/anthropic/claude/app/p;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final B:Lp51/p;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lc26/b5;

    const/16 v1, 0x1d

    invoke-direct {v0, v1}, Lc26/b5;-><init>(B)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v0

    sput-object v0, Lcom/anthropic/claude/app/p;->B:Lp51/p;

    return-void
.end method

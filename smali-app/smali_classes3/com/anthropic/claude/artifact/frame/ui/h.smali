.class public final Lcom/anthropic/claude/artifact/frame/ui/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/b;


# static fields
.field public static final CF:Lcom/anthropic/claude/artifact/frame/ui/h;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/anthropic/claude/artifact/frame/ui/h;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/anthropic/claude/artifact/frame/ui/h;->CF:Lcom/anthropic/claude/artifact/frame/ui/h;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    new-instance v0, Lq09/f;

    const-class v1, Lcom/anthropic/claude/artifact/frame/ui/ArtifactCommentsDestination;

    invoke-static {v1}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-direct {v0, v1}, Lq09/f;-><init>(Lp77/c;)V

    return-object v0
.end method

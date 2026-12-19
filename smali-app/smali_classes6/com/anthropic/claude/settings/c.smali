.class public final Lcom/anthropic/claude/settings/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public final synthetic CF:Lp69/g;


# direct methods
.method public constructor <init>(Lp69/g;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/settings/c;->CF:Lp69/g;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Lk32/cd;

    iget-object v0, p1, Lk32/cd;->B:Ljava/lang/String;

    new-instance v1, Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectorDirectoryDetailById;

    invoke-direct {v1, v0}, Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectorDirectoryDetailById;-><init>(Ljava/lang/String;)V

    iget-object p0, p0, Lcom/anthropic/claude/settings/c;->CF:Lp69/g;

    invoke-interface {p0, v1}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.class public final Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectorDirectoryDetailById;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/settings/SettingsAppScreen;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/settings/SettingsAppScreen;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "ConnectorDirectoryDetailById"
.end annotation


# static fields
.field public static final C:Lk32/cd; = null

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.settings.SettingsAppScreen.ConnectorDirectoryDetailById\nid\nc:Vm1#0"


# instance fields
.field public final B:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectorDirectoryDetailById;->B:Ljava/lang/String;

    return-void
.end method

.method public static a(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, Lk32/cc;->B:Lk32/cc;

    return-object v0
.end method

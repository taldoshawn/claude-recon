.class public final Lcom/anthropic/claude/settings/navigation/SettingsRequestHint;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/settings/navigation/SettingsHint;


# instance fields
.field public final B:Lj20/br;


# direct methods
.method public constructor <init>(Lj20/br;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/settings/navigation/SettingsRequestHint;->B:Lj20/br;

    return-void
.end method


# virtual methods
.method public final B38()Lj20/br;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/settings/navigation/SettingsRequestHint;->B:Lj20/br;

    return-object v0
.end method

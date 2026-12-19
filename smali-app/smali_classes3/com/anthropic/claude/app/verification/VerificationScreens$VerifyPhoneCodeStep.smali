.class public final Lcom/anthropic/claude/app/verification/VerificationScreens$VerifyPhoneCodeStep;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/app/verification/VerificationScreens;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/app/verification/VerificationScreens;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "VerifyPhoneCodeStep"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.app.verification.VerificationScreens.VerifyPhoneCodeStep\nphoneNumber\nformattedPhoneNumber\nc:T:T"


# instance fields
.field public final B:Ljava/lang/String;

.field public final C:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/verification/VerificationScreens$VerifyPhoneCodeStep;->B:Ljava/lang/String;

    iput-object p2, p0, Lcom/anthropic/claude/app/verification/VerificationScreens$VerifyPhoneCodeStep;->C:Ljava/lang/String;

    return-void
.end method

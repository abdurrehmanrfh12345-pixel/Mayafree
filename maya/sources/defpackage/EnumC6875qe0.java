package defpackage;

/* renamed from: qe0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC6875qe0 {
    OTP("OTP / verification code"),
    AADHAAR("Aadhaar"),
    PAN("PAN"),
    CARD("card number"),
    CVV("CVV"),
    CARD_EXPIRY("card expiry"),
    BANK("bank account / IFSC"),
    SECRET_PIN("UPI / ATM PIN");

    public final String N;

    EnumC6875qe0(String str) {
        this.N = str;
    }
}

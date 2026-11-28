package defpackage;

/* renamed from: Zq2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC2668Zq2 {
    OWNER("owner"),
    GUARDIAN_OFF("guardian_off"),
    APP_LOCK_GUARDIAN_OFF("app_lock_guardian_off"),
    NO_OWNER_VOICE("no_owner_voice"),
    NO_RECOGNITION("no_recognition"),
    NOT_JUDGED("not_judged"),
    NOT_SURE("not_sure"),
    NOT_OWNER("not_owner");

    public final String N;

    EnumC2668Zq2(String str) {
        this.N = str;
    }

    public final boolean a() {
        return this == OWNER || this == GUARDIAN_OFF;
    }

    public final boolean b() {
        return this == NO_OWNER_VOICE || this == APP_LOCK_GUARDIAN_OFF;
    }
}

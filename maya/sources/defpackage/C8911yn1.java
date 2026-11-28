package defpackage;

/* renamed from: yn1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8911yn1 {
    public static final C8911yn1 i = new C8911yn1("MIC MUTED", "CONNECTING…", "LISTENING…", "SPEAKING…", "TAP TO RETRY", "HOW CAN I HELP YOU?", "MIC OFF", "AI ASSISTANT");
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;

    public C8911yn1(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = str7;
        this.h = str8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8911yn1)) {
            return false;
        }
        C8911yn1 c8911yn1 = (C8911yn1) obj;
        return TX2.b(this.a, c8911yn1.a) && TX2.b(this.b, c8911yn1.b) && TX2.b(this.c, c8911yn1.c) && TX2.b(this.d, c8911yn1.d) && TX2.b(this.e, c8911yn1.e) && TX2.b(this.f, c8911yn1.f) && TX2.b(this.g, c8911yn1.g) && TX2.b(this.h, c8911yn1.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31), this.g, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OrbCaptions(micMuted=");
        sb.append(this.a);
        sb.append(", connecting=");
        sb.append(this.b);
        sb.append(", listening=");
        sb.append(this.c);
        sb.append(", speaking=");
        sb.append(this.d);
        sb.append(", tapToRetry=");
        sb.append(this.e);
        sb.append(", idle=");
        sb.append(this.f);
        sb.append(", micOff=");
        sb.append(this.g);
        sb.append(", kicker=");
        return AbstractC6454oy.g(sb, this.h, ")");
    }
}

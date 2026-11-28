package defpackage;

/* renamed from: Rh0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1798Rh0 extends AbstractC5295kK0 {
    public final String c;
    public final String d;
    public final Integer e;
    public final boolean f;
    public final String g;

    public /* synthetic */ C1798Rh0(String str, String str2, String str3, String str4, Integer num, int i) {
        this(str, str2, str3, str4, (i & 16) != 0 ? null : num, false);
    }

    @Override // defpackage.AbstractC5295kK0
    public final String c() {
        return this.c;
    }

    @Override // defpackage.AbstractC5295kK0
    public final String d() {
        return this.g;
    }

    @Override // defpackage.AbstractC5295kK0
    public final Integer f() {
        return this.e;
    }

    @Override // defpackage.AbstractC5295kK0
    public final String g() {
        return this.d;
    }

    @Override // defpackage.AbstractC5295kK0
    public final boolean h() {
        return this.f;
    }

    public C1798Rh0(String str, String str2, String str3, String str4, Integer num, boolean z) {
        this.c = str;
        this.d = str3;
        this.e = num;
        this.f = z;
        String v0 = AbstractC1564Pa2.v0(AbstractC1564Pa2.s0(str2).toString(), '/');
        this.g = AbstractC2396Xa2.m(v0, "/chat/completions", false) ? v0 : v0.concat("/chat/completions");
    }
}

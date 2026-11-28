package defpackage;

/* renamed from: iq1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4923iq1 implements InterfaceC2376Wv2 {
    public final char N = 8226;

    @Override // defpackage.InterfaceC2376Wv2
    public final C0477Eo2 b(C9119zd c9119zd) {
        return new C0477Eo2(new C9119zd(6, AbstractC2396Xa2.r(c9119zd.N.length(), String.valueOf(this.N)), null), C8391wi1.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4923iq1) {
            return this.N == ((C4923iq1) obj).N;
        }
        return false;
    }

    public final int hashCode() {
        return Character.hashCode(this.N);
    }
}

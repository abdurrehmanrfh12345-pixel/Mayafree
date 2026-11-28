package defpackage;

/* loaded from: classes2.dex */
public final class IK1 {
    public PJ1 a;
    public OD1 b;
    public String d;
    public C8656xm0 e;
    public YE1 g;
    public JK1 h;
    public JK1 i;
    public JK1 j;
    public long k;
    public long l;
    public M50 m;
    public int c = -1;
    public C0622Fz f = new C0622Fz(2, false);

    public static void b(String str, JK1 jk1) {
        if (jk1 != null) {
            if (jk1.T != null) {
                throw new IllegalArgumentException(str.concat(".body != null").toString());
            }
            if (jk1.U != null) {
                throw new IllegalArgumentException(str.concat(".networkResponse != null").toString());
            }
            if (jk1.V != null) {
                throw new IllegalArgumentException(str.concat(".cacheResponse != null").toString());
            }
            if (jk1.W != null) {
                throw new IllegalArgumentException(str.concat(".priorResponse != null").toString());
            }
        }
    }

    public final JK1 a() {
        int i = this.c;
        if (i < 0) {
            throw new IllegalStateException(("code < 0: " + this.c).toString());
        }
        PJ1 pj1 = this.a;
        if (pj1 == null) {
            throw new IllegalStateException("request == null".toString());
        }
        OD1 od1 = this.b;
        if (od1 == null) {
            throw new IllegalStateException("protocol == null".toString());
        }
        String str = this.d;
        if (str != null) {
            return new JK1(pj1, od1, str, i, this.e, this.f.d(), this.g, this.h, this.i, this.j, this.k, this.l, this.m);
        }
        throw new IllegalStateException("message == null".toString());
    }
}

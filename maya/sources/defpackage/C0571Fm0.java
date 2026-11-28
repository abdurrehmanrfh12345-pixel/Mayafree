package defpackage;

/* renamed from: Fm0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C0571Fm0 {
    public static final C2677Zt d = C1779Rc1.s(":");
    public static final C2677Zt e = C1779Rc1.s(":status");
    public static final C2677Zt f = C1779Rc1.s(":method");
    public static final C2677Zt g = C1779Rc1.s(":path");
    public static final C2677Zt h = C1779Rc1.s(":scheme");
    public static final C2677Zt i = C1779Rc1.s(":authority");
    public final C2677Zt a;
    public final C2677Zt b;
    public final int c;

    public C0571Fm0(C2677Zt c2677Zt, C2677Zt c2677Zt2) {
        this.a = c2677Zt;
        this.b = c2677Zt2;
        this.c = c2677Zt2.d() + c2677Zt.d() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0571Fm0)) {
            return false;
        }
        C0571Fm0 c0571Fm0 = (C0571Fm0) obj;
        return TX2.b(this.a, c0571Fm0.a) && TX2.b(this.b, c0571Fm0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return this.a.p() + ": " + this.b.p();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0571Fm0(C2677Zt c2677Zt, String str) {
        this(c2677Zt, r0);
        C2677Zt c2677Zt2 = new C2677Zt(str.getBytes(GC.a));
        c2677Zt2.P = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0571Fm0(String str, String str2) {
        this(r0, r3);
        C2677Zt c2677Zt = new C2677Zt(str.getBytes(GC.a));
        c2677Zt.P = str;
        C2677Zt c2677Zt2 = new C2677Zt(str2.getBytes(GC.a));
        c2677Zt2.P = str2;
    }
}

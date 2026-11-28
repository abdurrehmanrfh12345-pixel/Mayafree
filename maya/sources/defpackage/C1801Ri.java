package defpackage;

import android.util.Range;

/* renamed from: Ri, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1801Ri implements InterfaceC2296Wb2 {
    public final String N;
    public final int O = 1;
    public final int P;
    public final C1393Nk Q;
    public final C1289Mk R;
    public final C3397cl S;

    public C1801Ri(String str, int i, C1393Nk c1393Nk, C1289Mk c1289Mk, C3397cl c3397cl) {
        this.N = str;
        this.P = i;
        this.Q = c1393Nk;
        this.R = c1289Mk;
        this.S = c3397cl;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [af, java.lang.Object] */
    @Override // defpackage.InterfaceC2296Wb2
    public final Object get() {
        Range range = this.Q.a;
        C3397cl c3397cl = this.S;
        int i = c3397cl.c;
        C1289Mk c1289Mk = this.R;
        int b = AbstractC5086jU2.b(i, c1289Mk.c, c3397cl.e, c1289Mk.b, c3397cl.d, range);
        ?? obj = new Object();
        obj.c = -1;
        String str = this.N;
        if (str == null) {
            throw new NullPointerException("Null mimeType");
        }
        obj.b = str;
        obj.c = Integer.valueOf(this.P);
        int i2 = this.O;
        if (i2 == 0) {
            throw new NullPointerException("Null inputTimebase");
        }
        obj.a = i2;
        obj.f = Integer.valueOf(c1289Mk.c);
        obj.e = Integer.valueOf(c1289Mk.b);
        obj.d = Integer.valueOf(b);
        return obj.j();
    }
}

package defpackage;

import android.util.Size;

/* renamed from: Ns0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1426Ns0 {
    public static final C2154Us0 a;

    /* JADX WARN: Type inference failed for: r3v0, types: [mK1, java.lang.Object] */
    static {
        Object size = new Size(640, 480);
        V10 v10 = V10.d;
        q13 q13Var = q13.O;
        Size size2 = AbstractC6716q02.c;
        ?? obj = new Object();
        obj.a = size2;
        obj.b = 1;
        Object c5546lK1 = new C5546lK1(q13Var, obj, 0);
        C1322Ms0 c1322Ms0 = new C1322Ms0(0);
        C2641Zk c2641Zk = InterfaceC4186fu0.q;
        C0120Bd1 c0120Bd1 = c1322Ms0.b;
        c0120Bd1.p(c2641Zk, size);
        c0120Bd1.p(InterfaceC6683ps2.G, 1);
        c0120Bd1.p(InterfaceC4186fu0.l, 0);
        c0120Bd1.p(InterfaceC4186fu0.t, c5546lK1);
        c0120Bd1.p(InterfaceC6683ps2.L, EnumC7182rs2.P);
        if (!v10.equals(v10)) {
            throw new UnsupportedOperationException("ImageAnalysis currently only supports SDR");
        }
        c0120Bd1.p(InterfaceC3684du0.k, v10);
        a = new C2154Us0(C7411sn1.e(c0120Bd1));
    }
}

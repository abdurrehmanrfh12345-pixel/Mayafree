package defpackage;

import com.getmaya.android.agentic.ondevice.PocketTtsNative;

/* renamed from: tA1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7505tA1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ J40 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7505tA1(J40 j40, CS cs) {
        super(2, cs);
        this.R = j40;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7505tA1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7505tA1(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        C6510pB1 c6510pB1;
        Object rk1;
        LX2.c(obj);
        GA1 ga1 = GA1.a;
        J40 j40 = this.R;
        synchronized (GA1.e) {
            c6510pB1 = GA1.f;
        }
        if (c6510pB1 != null) {
            if (TX2.b((String) c6510pB1.P, j40.d())) {
                return C6506pA1.a;
            }
            GA1.i("another pack");
        }
        long currentTimeMillis = System.currentTimeMillis();
        try {
            rk1 = AbstractC1787Re1.c(j40);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Throwable a = SK1.a(rk1);
        if (a != null) {
            rk1 = new C1475Oe1(new C7395sj1(a.getClass().getSimpleName()));
        }
        InterfaceC1683Qe1 interfaceC1683Qe1 = (InterfaceC1683Qe1) rk1;
        if (!(interfaceC1683Qe1 instanceof C1579Pe1)) {
            if (!(interfaceC1683Qe1 instanceof C1475Oe1)) {
                throw new RuntimeException();
            }
            String b = j40.b();
            C1475Oe1 c1475Oe1 = (C1475Oe1) interfaceC1683Qe1;
            String b2 = c1475Oe1.a.b();
            String p0 = AbstractC1564Pa2.p0(160, c1475Oe1.a.c());
            StringBuilder o = AbstractC8195vw.o("TTS-LOCAL load failed pack=", b, " fault=", b2, " ");
            o.append(p0);
            GA1.g(o.toString());
            return new C6256oA1(c1475Oe1.a);
        }
        synchronized (GA1.e) {
            GA1.f = new C6510pB1(13, ((C1579Pe1) interfaceC1683Qe1).a, j40.d());
        }
        GA1.k = System.currentTimeMillis() - currentTimeMillis;
        String b3 = j40.b();
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        long f = GA1.f(false);
        long f2 = GA1.f(true);
        String nativeInfo = PocketTtsNative.nativeInfo(((C1579Pe1) interfaceC1683Qe1).a.a);
        if (nativeInfo == null) {
            nativeInfo = "";
        }
        StringBuilder n = AbstractC8195vw.n("TTS-LOCAL loaded pack=", b3, " ms=", currentTimeMillis2);
        YK1.f(n, " rss_mb=", f, " peak_mb=");
        n.append(f2);
        n.append(" ");
        n.append(nativeInfo);
        GA1.g(n.toString());
        GA1.c(20000L);
        return C6506pA1.a;
    }
}

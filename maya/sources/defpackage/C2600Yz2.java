package defpackage;

/* renamed from: Yz2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2600Yz2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C4506hA2 R;
    public final /* synthetic */ EnumC2288Vz2 S;
    public final /* synthetic */ String T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;
    public final /* synthetic */ String W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ long Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2600Yz2(C4506hA2 c4506hA2, EnumC2288Vz2 enumC2288Vz2, String str, String str2, String str3, String str4, boolean z, long j, CS cs) {
        super(2, cs);
        this.R = c4506hA2;
        this.S = enumC2288Vz2;
        this.T = str;
        this.U = str2;
        this.V = str3;
        this.W = str4;
        this.X = z;
        this.Y = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2600Yz2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2600Yz2(this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object obj2;
        LX2.c(obj);
        C5006jA2 c5006jA2 = this.R.d;
        EnumC2288Vz2 enumC2288Vz2 = this.S;
        String str = this.T;
        String str2 = this.U;
        String str3 = this.V;
        String str4 = this.W;
        boolean z = this.X;
        long j = this.Y;
        long currentTimeMillis = System.currentTimeMillis();
        Object obj3 = c5006jA2.b;
        synchronized (obj3) {
            try {
                c5006jA2.b();
                try {
                    long j2 = c5006jA2.f;
                    c5006jA2.f = j2 + 1;
                    obj2 = obj3;
                    try {
                        C2392Wz2 c2392Wz2 = new C2392Wz2(j2, enumC2288Vz2, AbstractC1564Pa2.s0(str).toString(), AbstractC1564Pa2.s0(str2).toString(), AbstractC1564Pa2.s0(str3).toString(), AbstractC1564Pa2.s0(str4).toString(), currentTimeMillis, currentTimeMillis + j, z, 0L);
                        YK.y(c5006jA2.c, new C0938Ja(19, currentTimeMillis));
                        c5006jA2.c.add(c2392Wz2);
                        c5006jA2.c();
                        return c2392Wz2;
                    } catch (Throwable th) {
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    obj2 = obj3;
                }
            } catch (Throwable th3) {
                th = th3;
                obj2 = obj3;
            }
        }
    }
}

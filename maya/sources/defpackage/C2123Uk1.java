package defpackage;

/* renamed from: Uk1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2123Uk1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public J40 R;
    public long S;
    public int T;
    public final /* synthetic */ C2227Vk1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2123Uk1(C2227Vk1 c2227Vk1, CS cs) {
        super(2, cs);
        this.U = c2227Vk1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2123Uk1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2123Uk1(this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        long longValue;
        Object j;
        J40 j40;
        J40 j402;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.T;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (i == 0) {
            LX2.c(obj);
            if (this.U.c0 || this.U.a().length() > 0) {
                return c0589Fq2;
            }
            InterfaceC3916ep1 interfaceC3916ep1 = (InterfaceC3916ep1) this.U.P.a();
            if (!(interfaceC3916ep1 instanceof C3665dp1)) {
                if (!(interfaceC3916ep1 instanceof C3415cp1)) {
                    throw new RuntimeException();
                }
                this.U.f(((C3415cp1) interfaceC3916ep1).a);
                return c0589Fq2;
            }
            J40 j403 = ((C3665dp1) interfaceC3916ep1).a;
            longValue = ((Number) this.U.T.a()).longValue();
            C2227Vk1 c2227Vk1 = this.U;
            E40 e40 = c2227Vk1.O;
            long j2 = c2227Vk1.V;
            C0644Ge1 c0644Ge1 = C0644Ge1.j0;
            this.R = j403;
            this.S = longValue;
            this.T = 1;
            j = ((GA1) e40).j(j403, c2227Vk1, 60000L, j2, c0644Ge1, this);
            if (j == enumC7579tT) {
                return enumC7579tT;
            }
            j40 = j403;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j3 = this.S;
            j40 = this.R;
            LX2.c(obj);
            longValue = j3;
            j = obj;
        }
        D40 d40 = (D40) j;
        if (d40 instanceof B40) {
            C2227Vk1 c2227Vk12 = this.U;
            c2227Vk12.R.l("VOICE hunter_local warm ok=" + ((B40) d40).a + " ms=" + (((Number) c2227Vk12.T.a()).longValue() - longValue));
        } else if (TX2.b(d40, A40.a)) {
            this.U.R.l("VOICE hunter_local warm still loading after 60000ms");
        } else if (d40 instanceof C40) {
            C40 c40 = (C40) d40;
            InterfaceC8645xj1 interfaceC8645xj1 = c40.a;
            InterfaceC3916ep1 interfaceC3916ep12 = (InterfaceC3916ep1) this.U.P.a();
            J40 j404 = null;
            if (interfaceC8645xj1.equals(C8145vj1.a) || (interfaceC8645xj1 instanceof C7895uj1)) {
                C3665dp1 c3665dp1 = interfaceC3916ep12 instanceof C3665dp1 ? (C3665dp1) interfaceC3916ep12 : null;
                if (c3665dp1 != null && (j402 = c3665dp1.a) != null && (!TX2.b(j402.d(), j40.d()))) {
                    j404 = j402;
                }
            }
            if (j404 != null) {
                InterfaceC0543Ff0 interfaceC0543Ff0 = this.U.R;
                String b = j40.b();
                String b2 = j404.b();
                String b3 = c40.a.b();
                StringBuilder o = AbstractC8195vw.o("VOICE hunter_local warm: pack moved ", b, " -> ", b2, " (");
                o.append(b3);
                o.append(")");
                interfaceC0543Ff0.l(o.toString());
            } else {
                this.U.f(c40.a);
            }
        }
        return c0589Fq2;
    }
}

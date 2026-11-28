package defpackage;

/* renamed from: xA1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8505xA1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ long S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8505xA1(long j, CS cs) {
        super(2, cs);
        this.S = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8505xA1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8505xA1(this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String str;
        C1371Ne1 c1371Ne1;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (AbstractC4040fJ2.d(3000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        synchronized (GA1.e) {
            C6510pB1 c6510pB1 = GA1.f;
            str = (c6510pB1 == null || (c1371Ne1 = (C1371Ne1) c6510pB1.O) == null) ? null : c1371Ne1.b;
        }
        GA1 ga1 = GA1.a;
        long f = GA1.f(false);
        long j = this.S;
        if (str == null) {
            str = "none";
        }
        StringBuilder f2 = AbstractC8232w42.f(f, "TTS-LOCAL unloaded +3s rss_mb=", " before_mb=");
        f2.append(j);
        f2.append(" loaded=");
        f2.append(str);
        GA1.g(f2.toString());
        return C0589Fq2.a;
    }
}

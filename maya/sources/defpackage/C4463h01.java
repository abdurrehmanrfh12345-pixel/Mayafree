package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: h01, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4463h01 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ long T;
    public final /* synthetic */ boolean U = false;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4463h01(MayaForegroundService mayaForegroundService, long j, String str, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
        this.T = j;
        this.V = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4463h01) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4463h01(this.S, this.T, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            this.R = 1;
            if (AbstractC4040fJ2.d(60000L, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        Long l = this.S.X0;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (l != null) {
            long longValue = l.longValue();
            long j = this.T;
            if (longValue != j) {
                return c0589Fq2;
            }
            boolean z = this.U;
            this.S.t1(j, this.V, z ? EnumC2447Xn1.S : EnumC2447Xn1.N, z);
            this.S.X0 = null;
            this.S.a1 = null;
        }
        return c0589Fq2;
    }
}

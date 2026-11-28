package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: a01, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2708a01 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ MayaForegroundService S;
    public final /* synthetic */ Long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2708a01(MayaForegroundService mayaForegroundService, Long l, CS cs) {
        super(2, cs);
        this.S = mayaForegroundService;
        this.T = l;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2708a01) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2708a01(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        long i;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.R;
        if (i2 == 0) {
            LX2.c(obj);
            this.S.i0++;
            if (this.T != null) {
                this.S.i0 = 0;
                i = this.T.longValue();
            } else if (this.S.i0 > 12) {
                this.S.i0 = 0;
                i = 30000;
            } else {
                i = BU2.i(this.S.i0 * 800, 5000L);
            }
            this.R = 1;
            if (AbstractC4040fJ2.d(i, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        boolean z = this.S.d0;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (!z) {
            return c0589Fq2;
        }
        C0105Az2 c0105Az2 = this.S.f0;
        if (c0105Az2 != null) {
            c0105Az2.d();
        }
        MayaForegroundService mayaForegroundService = this.S;
        mayaForegroundService.f0 = null;
        mayaForegroundService.j3();
        return c0589Fq2;
    }
}

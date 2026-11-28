package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* renamed from: c31, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3223c31 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ MayaForegroundService R;
    public final /* synthetic */ long S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3223c31(long j, CS cs, MayaForegroundService mayaForegroundService) {
        super(2, cs);
        this.R = mayaForegroundService;
        this.S = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3223c31) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3223c31(this.S, cs, this.R);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        long j = this.R.g4;
        long j2 = this.S;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (j == j2 && !this.R.d0) {
            this.R.e0 = false;
            R91.a.c();
            this.R.U1();
        }
        return c0589Fq2;
    }
}

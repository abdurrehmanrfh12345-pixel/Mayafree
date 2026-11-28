package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* loaded from: classes.dex */
public final class EY0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ String R;
    public final /* synthetic */ MayaForegroundService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EY0(CS cs, MayaForegroundService mayaForegroundService, String str) {
        super(2, cs);
        this.R = str;
        this.S = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((EY0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new EY0(cs, this.S, this.R);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0012, code lost:
    
        if (r3 == null) goto L9;
     */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        LX2.c(obj);
        String str = this.R;
        String str2 = null;
        if (str != null) {
            if (!(!AbstractC2396Xa2.p(str))) {
                str = null;
            }
        }
        str = this.S.B3;
        if (str == null) {
            str = L03.q(this.S.getApplicationContext());
        }
        if (str != null && !AbstractC2396Xa2.p(str)) {
            str2 = L03.r(this.S.getApplicationContext(), str);
        }
        return new C1727Qp1(str, str2);
    }
}

package defpackage;

import android.content.Context;
import java.util.List;

/* loaded from: classes.dex */
public final class SX0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ C8610xa2 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SX0(Context context, C8610xa2 c8610xa2, CS cs) {
        super(2, cs);
        this.R = context;
        this.S = c8610xa2;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((SX0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new SX0(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        String str = this.S.a;
        Context context = this.R;
        List j = QJ2.j(context, str);
        C6383og0 c6383og0 = C6383og0.a;
        return new C1727Qp1(j, new Integer(C6383og0.d(context)));
    }
}

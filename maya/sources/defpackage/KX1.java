package defpackage;

import android.content.Context;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class KX1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ HashMap R;
    public final /* synthetic */ Context S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KX1(HashMap hashMap, Context context, CS cs) {
        super(2, cs);
        this.R = hashMap;
        this.S = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        KX1 kx1 = (KX1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        kx1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new KX1(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C1589Ph.a.a();
        Context context = this.S;
        String h = AbstractC8320wQ2.h(context, C1589Ph.c().d, new Object[0]);
        HashMap hashMap = this.R;
        hashMap.put("theme.colours", h);
        hashMap.put("theme.text", AbstractC8320wQ2.h(context, C1589Ph.e().Q, new Object[0]));
        return C0589Fq2.a;
    }
}

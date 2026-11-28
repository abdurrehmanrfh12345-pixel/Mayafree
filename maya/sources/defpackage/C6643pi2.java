package defpackage;

import android.content.Context;
import java.util.Set;

/* renamed from: pi2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6643pi2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6643pi2(Context context, CS cs) {
        super(2, cs);
        this.R = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6643pi2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6643pi2(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        C7892ui2 c7892ui2 = C7892ui2.a;
        Context context = this.R;
        c7892ui2.g(context);
        M92 m92 = C7892ui2.c;
        AbstractC5643li2 abstractC5643li2 = (AbstractC5643li2) m92.getValue();
        boolean z = abstractC5643li2 instanceof C5142ji2;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (!z && !(abstractC5643li2 instanceof C5393ki2)) {
            return c0589Fq2;
        }
        try {
            context.getPackageManager().getPackageInfo("com.termux", 0);
            rk1 = Boolean.TRUE;
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        Object obj2 = Boolean.FALSE;
        if (rk1 instanceof RK1) {
            rk1 = obj2;
        }
        boolean booleanValue = ((Boolean) rk1).booleanValue();
        Set set = AbstractC5893mi2.a;
        AbstractC5643li2 abstractC5643li22 = (AbstractC5643li2) m92.getValue();
        C4892ii2 c4892ii2 = C4892ii2.c;
        if (booleanValue && ((abstractC5643li22 instanceof C5142ji2) || (abstractC5643li22 instanceof C5393ki2))) {
            abstractC5643li22 = c4892ii2;
        } else if (abstractC5643li22 instanceof C5142ji2) {
            abstractC5643li22 = new C5393ki2(((C5142ji2) abstractC5643li22).a);
        }
        if (!abstractC5643li22.equals(m92.getValue())) {
            m92.getClass();
            m92.j(null, abstractC5643li22);
            if (abstractC5643li22.equals(c4892ii2)) {
                W5.c("TERMUX get installed (seen by the package manager)");
                C7892ui2.b(context);
            }
        }
        return c0589Fq2;
    }
}

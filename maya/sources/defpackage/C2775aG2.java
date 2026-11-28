package defpackage;

import android.content.Context;
import java.util.List;

/* renamed from: aG2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2775aG2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ VC1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2775aG2(Context context, VC1 vc1, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = vc1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C2775aG2 c2775aG2 = (C2775aG2) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c2775aG2.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C2775aG2 c2775aG2 = new C2775aG2(this.S, this.T, cs);
        c2775aG2.R = obj;
        return c2775aG2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        Context context = this.S;
        VC1 vc1 = this.T;
        try {
            G81 m = G81.o.m(context);
            String str = vc1.a;
            synchronized (m.e) {
                C5186jt2 h = m.h();
                List list = ZC1.a;
                m.j(C5186jt2.a(h, new UC1(CP0.i(str, h.a.a)), null, null, null, null, 46));
            }
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}

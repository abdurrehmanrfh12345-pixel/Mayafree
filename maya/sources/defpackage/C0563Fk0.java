package defpackage;

import android.content.Context;
import java.io.File;

/* renamed from: Fk0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0563Fk0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ String S;
    public final /* synthetic */ Context T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0563Fk0(CS cs, Context context, String str) {
        super(2, cs);
        this.S = str;
        this.T = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C0563Fk0 c0563Fk0 = (C0563Fk0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c0563Fk0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C0563Fk0 c0563Fk0 = new C0563Fk0(cs, this.T, this.S);
        c0563Fk0.R = obj;
        return c0563Fk0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Context context = this.T;
        String str = this.S;
        LX2.c(obj);
        try {
            C0979Jk0 c0979Jk0 = C0979Jk0.a;
            AbstractC1250Ma0.f(C0979Jk0.k(context, str));
        } catch (Throwable unused) {
        }
        I72.g.f(str);
        synchronized (QO1.d) {
            QO1.f.remove(str);
            QO1.g.remove(str);
        }
        C0979Jk0 c0979Jk02 = C0979Jk0.a;
        C0979Jk0.c(str, C0979Jk0.h(context, str));
        File file = W5.a;
        AbstractC8195vw.v("GUARDIAN model ", str, " deleted");
        return C0589Fq2.a;
    }
}

package defpackage;

import android.content.Context;

/* renamed from: m70, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5743m70 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ C6458oz S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5743m70(Context context, C6458oz c6458oz, CS cs) {
        super(2, cs);
        this.R = context;
        this.S = c6458oz;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C5743m70 c5743m70 = (C5743m70) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c5743m70.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5743m70(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C5751m90 c5751m90 = C5751m90.a;
        C5751m90.e(this.R);
        this.S.e = C5751m90.c();
        P80 p80 = Y80.a;
        if (!Y80.g(this.R)) {
            Y80.c(this.R);
        }
        return C0589Fq2.a;
    }
}

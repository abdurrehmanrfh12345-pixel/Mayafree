package defpackage;

import android.content.Context;

/* renamed from: Dg0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0339Dg0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0339Dg0(Context context, CS cs) {
        super(2, cs);
        this.R = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C0339Dg0 c0339Dg0 = (C0339Dg0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c0339Dg0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C0339Dg0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C7882ug0 c7882ug0 = C7882ug0.a;
        C7882ug0.a(this.R);
        return C0589Fq2.a;
    }
}

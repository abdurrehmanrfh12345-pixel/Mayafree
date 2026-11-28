package defpackage;

import android.content.Context;

/* renamed from: o80, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6247o80 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ long S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6247o80(Context context, long j, CS cs) {
        super(2, cs);
        this.R = context;
        this.S = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C6247o80 c6247o80 = (C6247o80) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c6247o80.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6247o80(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        VJ2.d(this.S, this.R);
        return C0589Fq2.a;
    }
}

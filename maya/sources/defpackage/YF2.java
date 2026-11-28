package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class YF2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ boolean T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YF2(CS cs, Context context, boolean z) {
        super(2, cs);
        this.S = context;
        this.T = z;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        YF2 yf2 = (YF2) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        yf2.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        YF2 yf2 = new YF2(cs, this.S, this.T);
        yf2.R = obj;
        return yf2;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        try {
            G81 m = G81.o.m(this.S);
            m.a.getSharedPreferences("memory_v3", 0).edit().putBoolean("auto_extract", this.T).apply();
        } catch (Throwable unused) {
        }
        return C0589Fq2.a;
    }
}

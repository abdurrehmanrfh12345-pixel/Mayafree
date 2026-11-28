package defpackage;

import com.getmaya.android.MainActivity;

/* loaded from: classes.dex */
public final class RT0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ boolean R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RT0(CS cs, String str, boolean z) {
        super(2, cs);
        this.R = z;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        RT0 rt0 = (RT0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        rt0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new RT0(cs, this.S, this.R);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C1310Mp0 c1310Mp0 = MainActivity.k0;
        MainActivity.o0 = this.R ? "app_lock_panel" : this.S;
        return C0589Fq2.a;
    }
}

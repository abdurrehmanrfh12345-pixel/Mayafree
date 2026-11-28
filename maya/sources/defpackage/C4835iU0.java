package defpackage;

import android.content.Context;

/* renamed from: iU0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4835iU0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ InterfaceC1367Nd1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4835iU0(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, Context context) {
        super(2, cs);
        this.R = context;
        this.S = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C4835iU0 c4835iU0 = (C4835iU0) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c4835iU0.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4835iU0(cs, this.S, this.R);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        if (((Boolean) this.S.getValue()).booleanValue()) {
            M92 m92 = KB2.a;
            Context context = this.R;
            boolean z = false;
            try {
                z = context.getApplicationContext().getSharedPreferences("maya_first_run", 0).getBoolean("welcome_setup_shown", false);
            } catch (Exception unused) {
            }
            if (z) {
                KB2.a(context, 4);
            }
        }
        return C0589Fq2.a;
    }
}

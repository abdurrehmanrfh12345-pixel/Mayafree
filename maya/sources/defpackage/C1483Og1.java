package defpackage;

import android.content.Context;
import com.getmaya.android.core.MayaForegroundService;

/* renamed from: Og1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1483Og1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ InterfaceC1367Nd1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1483Og1(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, InterfaceC1367Nd1 interfaceC1367Nd13, Context context) {
        super(2, cs);
        this.R = context;
        this.S = interfaceC1367Nd1;
        this.T = interfaceC1367Nd12;
        this.U = interfaceC1367Nd13;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C1483Og1 c1483Og1 = (C1483Og1) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c1483Og1.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1483Og1(cs, this.S, this.T, this.U, this.R);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        if (((Boolean) this.S.getValue()).booleanValue()) {
            this.T.setValue(Boolean.TRUE);
            C3160bo0 c3160bo0 = MayaForegroundService.p5;
            C3160bo0.c(this.R);
        } else {
            this.U.setValue(Boolean.TRUE);
        }
        return C0589Fq2.a;
    }
}

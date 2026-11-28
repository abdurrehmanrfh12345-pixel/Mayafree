package defpackage;

import android.content.Context;

/* renamed from: aY1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2846aY1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ PX1 R;
    public final /* synthetic */ InterfaceC1367Nd1 S;
    public final /* synthetic */ InterfaceC1367Nd1 T;
    public final /* synthetic */ Context U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2846aY1(PX1 px1, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, Context context, CS cs) {
        super(2, cs);
        this.R = px1;
        this.S = interfaceC1367Nd1;
        this.T = interfaceC1367Nd12;
        this.U = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2846aY1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2846aY1(this.R, this.S, this.T, this.U, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.S;
        String str = (String) interfaceC1367Nd1.getValue();
        PX1 px1 = this.R;
        boolean b = TX2.b(str, px1.name());
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        if (b) {
            return c0589Fq2;
        }
        interfaceC1367Nd1.setValue(px1.name());
        KB2.b();
        int i = 1;
        boolean z = !((Boolean) this.T.getValue()).booleanValue();
        int ordinal = px1.ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                i = z ? 2 : 3;
            } else {
                if (ordinal != 2) {
                    throw new RuntimeException();
                }
                i = 0;
            }
        }
        if (i != 0) {
            KB2.a(this.U, i);
        }
        return c0589Fq2;
    }
}

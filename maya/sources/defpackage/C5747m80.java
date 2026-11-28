package defpackage;

import android.content.Context;

/* renamed from: m80, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5747m80 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ String S;
    public final /* synthetic */ QL0 T;
    public final /* synthetic */ byte[] U;
    public final /* synthetic */ InterfaceC1367Nd1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5747m80(Context context, String str, QL0 ql0, byte[] bArr, InterfaceC1367Nd1 interfaceC1367Nd1, CS cs) {
        super(2, cs);
        this.R = context;
        this.S = str;
        this.T = ql0;
        this.U = bArr;
        this.V = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C5747m80 c5747m80 = (C5747m80) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c5747m80.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5747m80(this.R, this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String str;
        LX2.c(obj);
        Context context = this.R;
        QL0 ql0 = this.T;
        synchronized (ql0.a) {
            str = ql0.b.g;
        }
        Long l = new Long(VJ2.a(context, this.S, str, "wrong_credential", this.U));
        int i = AbstractC6996r80.b;
        this.V.setValue(l);
        return C0589Fq2.a;
    }
}

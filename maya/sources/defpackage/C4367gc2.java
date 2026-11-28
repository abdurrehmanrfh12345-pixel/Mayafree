package defpackage;

import android.content.Context;

/* renamed from: gc2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4367gc2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;
    public final /* synthetic */ C0556Fi1 U;
    public final /* synthetic */ long V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4367gc2(Context context, String str, String str2, C0556Fi1 c0556Fi1, long j, CS cs) {
        super(2, cs);
        this.R = context;
        this.S = str;
        this.T = str2;
        this.U = c0556Fi1;
        this.V = j;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        C4367gc2 c4367gc2 = (C4367gc2) r((CS) obj2, (InterfaceC7329sT) obj);
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        c4367gc2.u(c0589Fq2);
        return c0589Fq2;
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4367gc2(this.R, this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        try {
            C5118jc2 c5118jc2 = C5118jc2.a;
            C5118jc2.a(this.R, this.S, this.T, this.U, this.V);
        } catch (Throwable unused) {
            W5.c("SUPPORT image unreadable why=decode");
        }
        return C0589Fq2.a;
    }
}

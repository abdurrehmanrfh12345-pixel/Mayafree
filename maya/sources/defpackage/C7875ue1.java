package defpackage;

import android.content.Context;
import android.graphics.Bitmap;

/* renamed from: ue1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7875ue1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ AbstractC2054Tt0 S;
    public final /* synthetic */ int T = 384;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7875ue1(CS cs, AbstractC2054Tt0 abstractC2054Tt0, Context context) {
        super(2, cs);
        this.R = context;
        this.S = abstractC2054Tt0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7875ue1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7875ue1(cs, this.S, this.R);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        Bitmap b = YR2.b(this.T, this.R, ((C1846Rt0) this.S).a.b);
        return b != null ? new C1504Ol2(new C4109fb(b)) : C1296Ml2.a;
    }
}

package defpackage;

import android.content.Context;
import android.graphics.Bitmap;

/* renamed from: se1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7375se1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7375se1(CS cs, Context context, String str) {
        super(2, cs);
        this.R = context;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C7375se1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C7375se1(cs, this.R, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        Bitmap b = YR2.b(1600, this.R, this.S);
        return b != null ? new C1504Ol2(new C4109fb(b)) : C1296Ml2.a;
    }
}

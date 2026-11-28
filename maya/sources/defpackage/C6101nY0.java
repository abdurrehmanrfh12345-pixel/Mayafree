package defpackage;

import android.content.Context;
import android.graphics.Bitmap;

/* renamed from: nY0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6101nY0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ Bitmap S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6101nY0(Context context, Bitmap bitmap, CS cs) {
        super(2, cs);
        this.R = context;
        this.S = bitmap;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6101nY0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6101nY0(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        D70 b = D70.m.b(this.R);
        if (b == null) {
            return null;
        }
        C5751m90 c5751m90 = C5751m90.a;
        return D70.b(b, this.S, C5751m90.c());
    }
}

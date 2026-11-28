package defpackage;

import android.content.Context;
import android.graphics.Bitmap;

/* renamed from: eY0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3847eY0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ C4130fg0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3847eY0(Context context, C4130fg0 c4130fg0, CS cs) {
        super(2, cs);
        this.R = context;
        this.S = c4130fg0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3847eY0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3847eY0(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Bitmap o;
        LX2.c(obj);
        B70 b70 = D70.m;
        Context context = this.R;
        D70 b = b70.b(context);
        if (b == null || (o = C8356wZ2.o(context, this.S.b, 1280)) == null) {
            return null;
        }
        try {
            C5751m90 c5751m90 = C5751m90.a;
            return D70.b(b, o, C5751m90.c());
        } finally {
            o.recycle();
        }
    }
}

package defpackage;

import android.content.Context;

/* renamed from: cY0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3346cY0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3346cY0(Context context, CS cs) {
        super(2, cs);
        this.R = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3346cY0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3346cY0(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return SK.M(JR2.c(this.R, 1));
    }
}

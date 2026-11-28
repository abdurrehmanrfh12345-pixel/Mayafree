package defpackage;

import android.content.Context;
import android.net.Uri;

/* renamed from: Tn, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2029Tn extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public /* synthetic */ Object R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ Uri T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2029Tn(Context context, Uri uri, CS cs) {
        super(2, cs);
        this.S = context;
        this.T = uri;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2029Tn) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C2029Tn c2029Tn = new C2029Tn(this.S, this.T, cs);
        c2029Tn.R = obj;
        return c2029Tn;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        LX2.c(obj);
        try {
            rk1 = TU2.l(this.S, this.T);
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        return new SK1(rk1);
    }
}

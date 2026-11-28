package defpackage;

import android.content.Context;
import android.net.Uri;

/* renamed from: qL0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6799qL0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ Uri S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6799qL0(Context context, Uri uri, CS cs) {
        super(2, cs);
        this.R = context;
        this.S = uri;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6799qL0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C6799qL0(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return Boolean.valueOf(AbstractC8082vT2.q(this.R, this.S, null));
    }
}

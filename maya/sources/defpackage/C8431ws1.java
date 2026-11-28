package defpackage;

import android.net.Uri;

/* renamed from: ws1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C8431ws1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ C1631Pr1 R;
    public final /* synthetic */ Uri S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8431ws1(C1631Pr1 c1631Pr1, Uri uri, CS cs) {
        super(2, cs);
        this.R = c1631Pr1;
        this.S = uri;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C8431ws1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C8431ws1(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return this.R.k(this.S);
    }
}

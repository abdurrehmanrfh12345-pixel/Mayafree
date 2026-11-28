package defpackage;

import android.content.Context;

/* renamed from: Lg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1170Lg extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ byte[] S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1170Lg(Context context, byte[] bArr, CS cs) {
        super(2, cs);
        this.R = context;
        this.S = bArr;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1170Lg) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1170Lg(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return new Long(VJ2.a(this.R, "all", "", "wrong_credential", this.S));
    }
}

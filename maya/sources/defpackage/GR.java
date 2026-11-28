package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class GR extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ String S;
    public final /* synthetic */ byte[] T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GR(CS cs, Context context, String str, byte[] bArr) {
        super(2, cs);
        this.R = context;
        this.S = str;
        this.T = bArr;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((GR) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new GR(cs, this.R, this.S, this.T);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return UG.W(this.R, this.S, this.T, null);
    }
}

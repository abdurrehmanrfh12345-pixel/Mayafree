package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class R60 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ C7958uz0 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public R60(Context context, C7958uz0 c7958uz0, CS cs) {
        super(2, cs);
        this.R = context;
        this.S = c7958uz0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((R60) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new R60(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        return Boolean.valueOf(VJ2.d(this.S.a, this.R));
    }
}

package defpackage;

import android.content.Context;
import java.util.List;

/* renamed from: bY0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3096bY0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3096bY0(CS cs, Context context, String str) {
        super(2, cs);
        this.R = context;
        this.S = str;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3096bY0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3096bY0(cs, this.R, this.S);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C4493h71 c4493h71 = new C4493h71(this.R);
        List list = V61.a;
        String str = this.S;
        return V61.c(str) ? c4493h71.e(str) : c4493h71.c(str, EnumC3991f71.N);
    }
}

package defpackage;

import android.content.Context;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: zt1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9185zt1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ List R;
    public final /* synthetic */ String S;
    public final /* synthetic */ EnumC0392Dt1 T;
    public final /* synthetic */ EnumC2336Wl2 U;
    public final /* synthetic */ Context V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9185zt1(List list, String str, EnumC0392Dt1 enumC0392Dt1, EnumC2336Wl2 enumC2336Wl2, Context context, CS cs) {
        super(2, cs);
        this.R = list;
        this.S = str;
        this.T = enumC0392Dt1;
        this.U = enumC2336Wl2;
        this.V = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C9185zt1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C9185zt1(this.R, this.S, this.T, this.U, this.V, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C4905im c4905im = C4905im.a;
        String str = this.T.N;
        for (C6906qm c6906qm : C4905im.c(this.R, this.S, str, this.U)) {
            ConcurrentHashMap concurrentHashMap = AbstractC0570Fm.a;
            LinkedHashSet d = AbstractC0570Fm.d(this.V, c6906qm);
            if (AbstractC0570Fm.e(d)) {
                return new QY1(c6906qm, d);
            }
        }
        return null;
    }
}

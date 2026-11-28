package defpackage;

import android.content.Context;
import android.os.SystemClock;
import java.util.List;

/* renamed from: zg, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9131zg extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9131zg(Context context, CS cs) {
        super(2, cs);
        this.R = context;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C9131zg) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C9131zg(this.R, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        C4625he1 c4625he1 = C6444ov1.a;
        List list = AbstractC7943uv1.a;
        return new Long(AbstractC7943uv1.a(C6444ov1.f(this.R), System.currentTimeMillis(), SystemClock.elapsedRealtime()));
    }
}

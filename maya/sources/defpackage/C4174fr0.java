package defpackage;

import android.content.Context;
import com.getmaya.android.agentic.HunterSttNative;
import java.util.List;

/* renamed from: fr0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4174fr0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ List S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4174fr0(Context context, List list, CS cs) {
        super(2, cs);
        this.R = context;
        this.S = list;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C4174fr0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C4174fr0(this.R, this.S, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        LX2.c(obj);
        boolean z = HunterSttNative.INSTANCE.getAvailable() && C3923er0.o.g(this.R);
        if (z) {
            C0767Hj0.X = true;
        }
        return Boolean.valueOf(z);
    }
}

package defpackage;

import android.content.Context;
import com.getmaya.android.agentic.HunterSttNative;
import java.util.List;

/* renamed from: Kg1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1068Kg1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public final /* synthetic */ Context R;
    public final /* synthetic */ InterfaceC1367Nd1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1068Kg1(CS cs, InterfaceC1367Nd1 interfaceC1367Nd1, Context context) {
        super(2, cs);
        this.R = context;
        this.S = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C1068Kg1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C1068Kg1(cs, this.S, this.R);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0030, code lost:
    
        if (r4 != false) goto L15;
     */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        LX2.c(obj);
        Context context = this.R;
        boolean z = false;
        if (AbstractC6177nr0.g((List) this.S.getValue())) {
            if (!C0767Hj0.X) {
                boolean z2 = HunterSttNative.INSTANCE.getAvailable() && C3923er0.o.g(context);
                if (z2) {
                    C0767Hj0.X = true;
                }
            }
            z = true;
        }
        return Boolean.valueOf(z);
    }
}

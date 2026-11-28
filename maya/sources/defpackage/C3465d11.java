package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import java.util.Iterator;
import java.util.List;

/* renamed from: d11, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3465d11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public Iterator R;
    public int S;
    public final /* synthetic */ MayaForegroundService T;
    public final /* synthetic */ String U;
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3465d11(MayaForegroundService mayaForegroundService, String str, int i, CS cs) {
        super(2, cs);
        this.T = mayaForegroundService;
        this.U = str;
        this.V = i;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C3465d11) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C3465d11(this.T, this.U, this.V, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0048  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        Iterator it;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            long currentTimeMillis = System.currentTimeMillis();
            LV lv = AbstractC7349sY.b;
            C3214c11 c3214c11 = new C3214c11(this.T, this.V, currentTimeMillis, null);
            this.S = 1;
            obj = KX2.h(lv, c3214c11, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = this.R;
                LX2.c(obj);
                while (it.hasNext()) {
                    long j = ((C8811yO1) it.next()).a;
                    this.R = it;
                    this.S = 2;
                    if (MayaForegroundService.g0(this.T, j, this.U, this) == enumC7579tT) {
                        return enumC7579tT;
                    }
                }
                return C0589Fq2.a;
            }
            LX2.c(obj);
        }
        it = ((List) obj).iterator();
        while (it.hasNext()) {
        }
        return C0589Fq2.a;
    }
}

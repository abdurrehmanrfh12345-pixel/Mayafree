package defpackage;

import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class YD0 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ long P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ YD0(Object obj, Object obj2, long j, int i) {
        super(0);
        this.O = i;
        this.Q = obj;
        this.R = obj2;
        this.P = j;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        AbstractC8552xM0 X0;
        Object value;
        ArrayList arrayList;
        Set set;
        switch (this.O) {
            case 0:
                C3016bE0 c3016bE0 = (C3016bE0) this.Q;
                AbstractC8443wv1 abstractC8443wv1 = null;
                if (RY2.b(c3016bE0.a)) {
                    AbstractC8883yg1 abstractC8883yg1 = c3016bE0.a().b0;
                    if (abstractC8883yg1 != null) {
                        abstractC8443wv1 = abstractC8883yg1.V;
                    }
                } else {
                    AbstractC8883yg1 abstractC8883yg12 = c3016bE0.a().b0;
                    if (abstractC8883yg12 != null && (X0 = abstractC8883yg12.X0()) != null) {
                        abstractC8443wv1 = X0.V;
                    }
                }
                if (abstractC8443wv1 == null) {
                    abstractC8443wv1 = ((C4105fa) ((InterfaceC1723Qo1) this.R)).getPlacementScope();
                }
                AbstractC8443wv1.e(abstractC8443wv1, c3016bE0.a().X0(), this.P);
                return C0589Fq2.a;
            case 1:
                C2723a32 c2723a32 = (C2723a32) this.Q;
                M92 m92 = c2723a32.g;
                do {
                    value = m92.getValue();
                    arrayList = new ArrayList();
                    Iterator it = ((List) value).iterator();
                    while (true) {
                        boolean hasNext = it.hasNext();
                        set = (Set) this.R;
                        if (hasNext) {
                            Object next = it.next();
                            if (set.contains(((C6100nY) next).a.a.toLowerCase(Locale.ROOT))) {
                                arrayList.add(next);
                            }
                        }
                    }
                } while (!m92.h(value, arrayList));
                Boolean bool = Boolean.FALSE;
                M92 m922 = c2723a32.e;
                m922.getClass();
                m922.j(null, bool);
                c2723a32.G();
                KX2.d(c2723a32.d, null, 0, new C6974r22(c2723a32, (ConcurrentHashMap.KeySetView) set, this.P, null), 3);
                return C0589Fq2.a;
            default:
                MayaAccessibilityService mayaAccessibilityService = (MayaAccessibilityService) this.Q;
                String J = mayaAccessibilityService.J();
                C9014zC2 c9014zC2 = (C9014zC2) this.R;
                if (!TX2.b(J, c9014zC2.k())) {
                    return null;
                }
                if (!c9014zC2.B(mayaAccessibilityService).isEmpty()) {
                    return Boolean.TRUE;
                }
                if (System.currentTimeMillis() - this.P <= 5000 || c9014zC2.Y(mayaAccessibilityService) == null) {
                    return null;
                }
                return Boolean.TRUE;
        }
    }
}

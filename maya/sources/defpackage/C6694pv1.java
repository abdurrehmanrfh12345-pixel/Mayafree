package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: pv1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6694pv1 extends QK1 implements InterfaceC0959Jf0 {
    public Iterator P;
    public int Q;
    public /* synthetic */ Object R;
    public final /* synthetic */ MayaAccessibilityService S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6694pv1(MayaAccessibilityService mayaAccessibilityService, CS cs) {
        super(cs);
        this.S = mayaAccessibilityService;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C6694pv1) r((CS) obj2, (WT1) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C6694pv1 c6694pv1 = new C6694pv1(this.S, cs);
        c6694pv1.R = obj;
        return c6694pv1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.util.ArrayList] */
    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object rk1;
        Iterator it;
        WT1 wt1;
        ?? r6;
        Object rk12;
        Object obj2;
        Object obj3;
        Object obj4 = H30.N;
        Object obj5 = EnumC7579tT.N;
        int i = this.Q;
        if (i == 0) {
            LX2.c(obj);
            WT1 wt12 = (WT1) this.R;
            MayaAccessibilityService mayaAccessibilityService = this.S;
            try {
                List<AccessibilityWindowInfo> windows = mayaAccessibilityService.getWindows();
                if (windows != null) {
                    r6 = new ArrayList();
                    Iterator it2 = windows.iterator();
                    while (it2.hasNext()) {
                        try {
                            rk12 = ((AccessibilityWindowInfo) it2.next()).getRoot();
                        } catch (Throwable th) {
                            rk12 = new RK1(th);
                        }
                        if (rk12 instanceof RK1) {
                            rk12 = null;
                        }
                        AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) rk12;
                        if (accessibilityNodeInfo != null) {
                            r6.add(accessibilityNodeInfo);
                        }
                    }
                } else {
                    r6 = 0;
                }
                if (r6 == 0) {
                    r6 = obj4;
                }
                rk1 = SK.E(SK.d0(TK.n(mayaAccessibilityService.getRootInActiveWindow()), r6));
            } catch (Throwable th2) {
                rk1 = new RK1(th2);
            }
            if (!(rk1 instanceof RK1)) {
                obj4 = rk1;
            }
            it = ((List) obj4).iterator();
            wt1 = wt12;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = this.P;
            wt1 = (WT1) this.R;
            LX2.c(obj);
        }
        do {
            boolean hasNext = it.hasNext();
            obj2 = C0589Fq2.a;
            if (!hasNext) {
                return obj2;
            }
            C7193rv1 c7193rv1 = new C7193rv1((AccessibilityNodeInfo) it.next(), null);
            this.R = wt1;
            this.P = it;
            this.Q = 1;
            wt1.getClass();
            WT1 c = YT1.c(c7193rv1);
            if (c.hasNext()) {
                wt1.P = c;
                wt1.N = 2;
                wt1.Q = this;
                obj3 = obj5;
            } else {
                obj3 = obj2;
            }
            if (obj3 == obj5) {
                obj2 = obj3;
            }
        } while (obj2 != obj5);
        return obj5;
    }
}

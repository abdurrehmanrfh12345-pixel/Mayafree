package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* renamed from: Of, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1477Of extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ MayaAccessibilityService P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1477Of(MayaAccessibilityService mayaAccessibilityService, int i) {
        super(0);
        this.O = i;
        this.P = mayaAccessibilityService;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        switch (this.O) {
            case 0:
                return this.P.r();
            case 1:
                MayaAccessibilityService mayaAccessibilityService = this.P;
                return (AccessibilityNodeInfo) SK.M(mayaAccessibilityService.i(new C1446Nx0(mayaAccessibilityService, 0)));
            case 2:
                return new C4696hw0(this.P);
            case 3:
                return new C4634hg2(this.P);
            case 4:
                return C7562tO2.p(this.P);
            case 5:
                if (TX2.b(this.P.k(), "com.android.vending")) {
                    return Boolean.TRUE;
                }
                return null;
            case 6:
                if (TX2.b(this.P.k(), "com.facebook.katana")) {
                    return Boolean.TRUE;
                }
                return null;
            case 7:
                MayaAccessibilityService mayaAccessibilityService2 = this.P;
                return (AccessibilityNodeInfo) SK.M(mayaAccessibilityService2.i(new C1446Nx0(mayaAccessibilityService2, 6)));
            case 8:
                MayaAccessibilityService mayaAccessibilityService3 = this.P;
                return (AccessibilityNodeInfo) SK.M(mayaAccessibilityService3.i(new C1446Nx0(mayaAccessibilityService3, 7)));
            case 9:
                MayaAccessibilityService mayaAccessibilityService4 = this.P;
                ArrayList i = mayaAccessibilityService4.i(new C1446Nx0(mayaAccessibilityService4, 9));
                ArrayList arrayList = new ArrayList();
                Iterator it = i.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        ArrayList i2 = mayaAccessibilityService4.i(new C1446Nx0(mayaAccessibilityService4, 8));
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it2 = i2.iterator();
                        while (it2.hasNext()) {
                            CharSequence text = ((AccessibilityNodeInfo) it2.next()).getText();
                            String g = KX2.g(text != null ? text.toString() : null);
                            C1727Qp1 c1727Qp1 = g != null ? new C1727Qp1(g, g) : null;
                            if (c1727Qp1 != null) {
                                arrayList2.add(c1727Qp1);
                            }
                        }
                        ArrayList d0 = SK.d0(arrayList2, arrayList);
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it3 = d0.iterator();
                        while (it3.hasNext()) {
                            Object next = it3.next();
                            if (hashSet.add((String) ((C1727Qp1) next).N)) {
                                arrayList3.add(next);
                            }
                        }
                        if (!arrayList3.isEmpty()) {
                            return arrayList3;
                        }
                        return null;
                    }
                    AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) it.next();
                    CharSequence text2 = accessibilityNodeInfo.getText();
                    String obj = text2 != null ? text2.toString() : null;
                    if (obj == null) {
                        obj = "";
                    }
                    String g2 = KX2.g(AbstractC1564Pa2.s0(AbstractC1564Pa2.l0(obj, (char) 8226, obj)).toString());
                    C1727Qp1 c1727Qp12 = g2 != null ? new C1727Qp1(g2, accessibilityNodeInfo.getText().toString()) : null;
                    if (c1727Qp12 != null) {
                        arrayList.add(c1727Qp12);
                    }
                }
            case 10:
                MayaAccessibilityService mayaAccessibilityService5 = this.P;
                AccessibilityNodeInfo r = mayaAccessibilityService5.r();
                if (r == null || !mayaAccessibilityService5.y(r)) {
                    return null;
                }
                return r;
            case 11:
                MayaAccessibilityService mayaAccessibilityService6 = this.P;
                AccessibilityNodeInfo r2 = mayaAccessibilityService6.r();
                if (r2 == null || !mayaAccessibilityService6.y(r2)) {
                    return null;
                }
                return r2;
            default:
                return Boolean.valueOf(TX2.b(this.P.k(), "com.google.android.youtube"));
        }
    }
}

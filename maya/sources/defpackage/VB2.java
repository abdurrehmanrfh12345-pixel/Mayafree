package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class VB2 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C9014zC2 P;
    public final /* synthetic */ MayaAccessibilityService Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ VB2(C9014zC2 c9014zC2, MayaAccessibilityService mayaAccessibilityService, int i) {
        super(0);
        this.O = i;
        this.P = c9014zC2;
        this.Q = mayaAccessibilityService;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        Object next;
        String obj;
        String obj2;
        CharSequence text;
        String obj3;
        switch (this.O) {
            case 0:
                if (this.P.a0(this.Q)) {
                    return Boolean.TRUE;
                }
                return null;
            case 1:
                return this.P.I(this.Q);
            case 2:
                return this.P.I(this.Q);
            case 3:
                C9014zC2 c9014zC2 = this.P;
                MayaAccessibilityService mayaAccessibilityService = this.Q;
                if (!c9014zC2.m(mayaAccessibilityService) || c9014zC2.v(mayaAccessibilityService) == null) {
                    return null;
                }
                C1937Sq K = mayaAccessibilityService.K();
                int g = K.g();
                C1937Sq e = MayaAccessibilityService.e(mayaAccessibilityService.q(c9014zC2.k().concat(":id/entry")));
                int i = e != null ? e.b : K.d;
                ArrayList i2 = mayaAccessibilityService.i(C7686tt2.q0);
                ArrayList arrayList = new ArrayList();
                Iterator it = i2.iterator();
                while (it.hasNext()) {
                    AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) it.next();
                    C1937Sq e2 = MayaAccessibilityService.e(accessibilityNodeInfo);
                    C1727Qp1 c1727Qp1 = e2 != null ? new C1727Qp1(accessibilityNodeInfo, e2) : null;
                    if (c1727Qp1 != null) {
                        arrayList.add(c1727Qp1);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    C1937Sq c1937Sq = (C1937Sq) ((C1727Qp1) next2).O;
                    if (c1937Sq.d() > (g * 0.45d) + 0 && c1937Sq.d <= i) {
                        arrayList2.add(next2);
                    }
                }
                Iterator it3 = arrayList2.iterator();
                if (it3.hasNext()) {
                    next = it3.next();
                    if (it3.hasNext()) {
                        int i3 = ((C1937Sq) ((C1727Qp1) next).O).d;
                        do {
                            Object next3 = it3.next();
                            int i4 = ((C1937Sq) ((C1727Qp1) next3).O).d;
                            if (i3 < i4) {
                                next = next3;
                                i3 = i4;
                            }
                        } while (it3.hasNext());
                    }
                } else {
                    next = null;
                }
                C1727Qp1 c1727Qp12 = (C1727Qp1) next;
                if (c1727Qp12 == null) {
                    return null;
                }
                C1937Sq c1937Sq2 = (C1937Sq) c1727Qp12.O;
                int f = c1937Sq2.b - (c1937Sq2.f() * 2);
                int min = Math.min((c1937Sq2.f() * 2) + c1937Sq2.d, i);
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                Iterator it4 = mayaAccessibilityService.i(new SB2(mayaAccessibilityService, f, min, K, g)).iterator();
                while (it4.hasNext()) {
                    AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) it4.next();
                    String viewIdResourceName = accessibilityNodeInfo2.getViewIdResourceName();
                    if (viewIdResourceName != null) {
                        String j0 = AbstractC1564Pa2.j0(viewIdResourceName, '/', viewIdResourceName);
                        if (!(!AbstractC2396Xa2.p(j0))) {
                            j0 = null;
                        }
                        if (j0 != null) {
                            arrayList3.add(j0);
                        }
                    }
                    CharSequence contentDescription = accessibilityNodeInfo2.getContentDescription();
                    if (contentDescription != null && (obj2 = contentDescription.toString()) != null) {
                        if (!(!AbstractC2396Xa2.p(obj2))) {
                            obj2 = null;
                        }
                        if (obj2 != null) {
                            arrayList4.add(obj2);
                        }
                    }
                    CharSequence text2 = accessibilityNodeInfo2.getText();
                    if (text2 != null && (obj = text2.toString()) != null) {
                        if (!(!AbstractC2396Xa2.p(obj))) {
                            obj = null;
                        }
                        if (obj != null) {
                            arrayList5.add(obj);
                        }
                    }
                }
                return new C1656Px2(arrayList3, arrayList4, arrayList5);
            case 4:
                return this.P.I(this.Q);
            case 5:
                return this.P.J(this.Q);
            case 6:
                C9014zC2 c9014zC22 = this.P;
                String concat = c9014zC22.k().concat(":id/entry");
                MayaAccessibilityService mayaAccessibilityService2 = this.Q;
                AccessibilityNodeInfo q = mayaAccessibilityService2.q(concat);
                return q == null ? C9014zC2.a(c9014zC22, mayaAccessibilityService2) : q;
            case 7:
                return this.P.I(this.Q);
            case 8:
                return this.P.v(this.Q);
            case 9:
                MayaAccessibilityService mayaAccessibilityService3 = this.Q;
                String J = mayaAccessibilityService3.J();
                C9014zC2 c9014zC23 = this.P;
                if (TX2.b(J, c9014zC23.k())) {
                    return c9014zC23.D(mayaAccessibilityService3);
                }
                return null;
            case 10:
                C9014zC2 c9014zC24 = this.P;
                MayaAccessibilityService mayaAccessibilityService4 = this.Q;
                if (c9014zC24.m(mayaAccessibilityService4) && c9014zC24.N(mayaAccessibilityService4) == null) {
                    return Boolean.TRUE;
                }
                return null;
            case 11:
                return this.P.N(this.Q);
            case 12:
                AccessibilityNodeInfo q2 = this.Q.q(this.P.k().concat(":id/recipients"));
                if (q2 == null || (text = q2.getText()) == null || (obj3 = text.toString()) == null || !(!AbstractC2396Xa2.p(obj3))) {
                    return null;
                }
                return obj3;
            case TYPE_UINT32_VALUE:
                return this.P.Y(this.Q);
            case TYPE_ENUM_VALUE:
                C9014zC2 c9014zC25 = this.P;
                MayaAccessibilityService mayaAccessibilityService5 = this.Q;
                if (c9014zC25.m(mayaAccessibilityService5)) {
                    return c9014zC25.v(mayaAccessibilityService5);
                }
                return null;
            case 15:
                C9014zC2 c9014zC26 = this.P;
                c9014zC26.getClass();
                if (TX2.b(this.Q.J(), c9014zC26.k())) {
                    return Boolean.TRUE;
                }
                return null;
            case 16:
                String z = this.P.z(this.Q);
                if (z == null || !(!AbstractC2396Xa2.p(z))) {
                    return null;
                }
                return z;
            case TYPE_SINT32_VALUE:
                C9014zC2 c9014zC27 = this.P;
                c9014zC27.getClass();
                if (TX2.b(this.Q.J(), c9014zC27.k())) {
                    return Boolean.TRUE;
                }
                return null;
            case TYPE_SINT64_VALUE:
                return this.P.v(this.Q);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return this.P.N(this.Q);
            case 20:
                String concat2 = this.P.k().concat(":id/entry");
                MayaAccessibilityService mayaAccessibilityService6 = this.Q;
                AccessibilityNodeInfo q3 = mayaAccessibilityService6.q(concat2);
                return q3 == null ? mayaAccessibilityService6.r() : q3;
            default:
                MayaAccessibilityService mayaAccessibilityService7 = this.Q;
                String J2 = mayaAccessibilityService7.J();
                C9014zC2 c9014zC28 = this.P;
                if (!TX2.b(J2, c9014zC28.k())) {
                    return null;
                }
                AccessibilityNodeInfo e3 = AbstractC8452wx2.e(c9014zC28, ":id/caption", mayaAccessibilityService7);
                return (e3 == null && (e3 = AbstractC8452wx2.e(c9014zC28, ":id/entry", mayaAccessibilityService7)) == null) ? C9014zC2.a(c9014zC28, mayaAccessibilityService7) : e3;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ VB2(MayaAccessibilityService mayaAccessibilityService, C9014zC2 c9014zC2, int i) {
        super(0);
        this.O = i;
        this.Q = mayaAccessibilityService;
        this.P = c9014zC2;
    }
}

package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: cC2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3260cC2 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C9014zC2 P;
    public final /* synthetic */ MayaAccessibilityService Q;
    public final /* synthetic */ String R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3260cC2(C9014zC2 c9014zC2, MayaAccessibilityService mayaAccessibilityService, String str, int i) {
        super(0);
        this.O = i;
        this.P = c9014zC2;
        this.Q = mayaAccessibilityService;
        this.R = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x014e  */
    @Override // defpackage.InterfaceC0439Ef0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a() {
        Object obj;
        AccessibilityNodeInfo accessibilityNodeInfo;
        Object next;
        Object obj2;
        Object next2;
        CharSequence text;
        String obj3;
        CharSequence className;
        String obj4;
        CharSequence text2;
        switch (this.O) {
            case 0:
                String concat = this.P.k().concat(":id/conversations_row_contact_name");
                MayaAccessibilityService mayaAccessibilityService = this.Q;
                List n = mayaAccessibilityService.n(concat);
                ArrayList arrayList = new ArrayList();
                for (Object obj5 : n) {
                    AccessibilityNodeInfo accessibilityNodeInfo2 = (AccessibilityNodeInfo) obj5;
                    if (C9014zC2.n(mayaAccessibilityService, accessibilityNodeInfo2) && (text2 = accessibilityNodeInfo2.getText()) != null && !AbstractC2396Xa2.p(text2)) {
                        arrayList.add(obj5);
                    }
                }
                boolean isEmpty = arrayList.isEmpty();
                String str = this.R;
                if (!isEmpty) {
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj = it.next();
                            if (AbstractC2396Xa2.o(((AccessibilityNodeInfo) obj).getText().toString(), str)) {
                            }
                        } else {
                            obj = null;
                        }
                    }
                    accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                    if (accessibilityNodeInfo == null) {
                        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            AccessibilityNodeInfo accessibilityNodeInfo3 = (AccessibilityNodeInfo) it2.next();
                            arrayList2.add(new C1727Qp1(accessibilityNodeInfo3, Float.valueOf(AbstractC8824yR2.m(str, accessibilityNodeInfo3.getText().toString()))));
                        }
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it3 = arrayList2.iterator();
                        while (it3.hasNext()) {
                            Object next3 = it3.next();
                            if (((Number) ((C1727Qp1) next3).O).floatValue() >= 0.7f) {
                                arrayList3.add(next3);
                            }
                        }
                        Iterator it4 = arrayList3.iterator();
                        if (it4.hasNext()) {
                            next = it4.next();
                            if (it4.hasNext()) {
                                float floatValue = ((Number) ((C1727Qp1) next).O).floatValue();
                                do {
                                    Object next4 = it4.next();
                                    float floatValue2 = ((Number) ((C1727Qp1) next4).O).floatValue();
                                    if (Float.compare(floatValue, floatValue2) < 0) {
                                        next = next4;
                                        floatValue = floatValue2;
                                    }
                                } while (it4.hasNext());
                            }
                        } else {
                            next = null;
                        }
                        C1727Qp1 c1727Qp1 = (C1727Qp1) next;
                        if (c1727Qp1 != null) {
                            accessibilityNodeInfo = (AccessibilityNodeInfo) c1727Qp1.N;
                        }
                    }
                    if (accessibilityNodeInfo == null) {
                        return new MB2(accessibilityNodeInfo, true);
                    }
                    Iterator it5 = mayaAccessibilityService.m(str).iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            obj2 = it5.next();
                            AccessibilityNodeInfo accessibilityNodeInfo4 = (AccessibilityNodeInfo) obj2;
                            if (accessibilityNodeInfo4.isEditable() || !C9014zC2.n(mayaAccessibilityService, accessibilityNodeInfo4) || (text = accessibilityNodeInfo4.getText()) == null || (obj3 = text.toString()) == null || !AbstractC1564Pa2.x(obj3, str, true) || ((className = accessibilityNodeInfo4.getClassName()) != null && (obj4 = className.toString()) != null && AbstractC1564Pa2.x(obj4, "ImageView", false))) {
                            }
                        } else {
                            obj2 = null;
                        }
                    }
                    AccessibilityNodeInfo accessibilityNodeInfo5 = (AccessibilityNodeInfo) obj2;
                    if (accessibilityNodeInfo5 == null) {
                        ArrayList i = mayaAccessibilityService.i(C7686tt2.s0);
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it6 = i.iterator();
                        while (it6.hasNext()) {
                            Object next5 = it6.next();
                            if (C9014zC2.n(mayaAccessibilityService, (AccessibilityNodeInfo) next5)) {
                                arrayList4.add(next5);
                            }
                        }
                        ArrayList arrayList5 = new ArrayList(UK.t(arrayList4, 10));
                        Iterator it7 = arrayList4.iterator();
                        while (it7.hasNext()) {
                            AccessibilityNodeInfo accessibilityNodeInfo6 = (AccessibilityNodeInfo) it7.next();
                            arrayList5.add(new C1727Qp1(accessibilityNodeInfo6, Float.valueOf(AbstractC8824yR2.l(new WW(str, 8), accessibilityNodeInfo6.getText().toString()))));
                        }
                        ArrayList arrayList6 = new ArrayList();
                        Iterator it8 = arrayList5.iterator();
                        while (it8.hasNext()) {
                            Object next6 = it8.next();
                            if (((Number) ((C1727Qp1) next6).O).floatValue() >= 0.7f) {
                                arrayList6.add(next6);
                            }
                        }
                        Iterator it9 = arrayList6.iterator();
                        if (it9.hasNext()) {
                            next2 = it9.next();
                            if (it9.hasNext()) {
                                float floatValue3 = ((Number) ((C1727Qp1) next2).O).floatValue();
                                do {
                                    Object next7 = it9.next();
                                    float floatValue4 = ((Number) ((C1727Qp1) next7).O).floatValue();
                                    if (Float.compare(floatValue3, floatValue4) < 0) {
                                        next2 = next7;
                                        floatValue3 = floatValue4;
                                    }
                                } while (it9.hasNext());
                            }
                        } else {
                            next2 = null;
                        }
                        C1727Qp1 c1727Qp12 = (C1727Qp1) next2;
                        accessibilityNodeInfo5 = c1727Qp12 != null ? (AccessibilityNodeInfo) c1727Qp12.N : null;
                    }
                    return accessibilityNodeInfo5 != null ? new MB2(accessibilityNodeInfo5, false) : null;
                }
                accessibilityNodeInfo = null;
                if (accessibilityNodeInfo == null) {
                }
                break;
            case 1:
                if (this.P.T(this.Q, this.R) == EnumC8706xy2.N) {
                    return Boolean.TRUE;
                }
                return null;
            default:
                EnumC8706xy2 T = this.P.T(this.Q, this.R);
                if (T == EnumC8706xy2.O || T == EnumC8706xy2.N) {
                    return T;
                }
                return null;
        }
    }
}

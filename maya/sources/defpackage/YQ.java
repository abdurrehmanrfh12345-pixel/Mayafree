package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes.dex */
public final class YQ extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ YQ(Object obj, Object obj2, Object obj3, boolean z, AbstractList abstractList, int i) {
        super(1);
        this.O = i;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
        this.P = z;
        this.T = abstractList;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                List list = (List) this.Q;
                ((C9024zF0) obj).p(list.size(), new C1457Oa(7, list), new C1457Oa(8, list), new C5802mM(new CU0(list, this.P, (C6986r52) this.R, (InterfaceC0543Ff0) this.S, (InterfaceC0439Ef0) this.T), true, -632812321));
                return C0589Fq2.a;
            case 1:
                TK1 tk1 = (TK1) obj;
                float f = 0.8f;
                J92 j92 = (J92) this.S;
                float f2 = 1.0f;
                C1783Rd1 c1783Rd1 = (C1783Rd1) this.Q;
                boolean z = this.P;
                tk1.h(!z ? ((Number) ((C1412No2) j92).U.getValue()).floatValue() : ((Boolean) c1783Rd1.c.getValue()).booleanValue() ? 1.0f : 0.8f);
                if (!z) {
                    f = ((Number) ((C1412No2) j92).U.getValue()).floatValue();
                } else if (((Boolean) c1783Rd1.c.getValue()).booleanValue()) {
                    f = 1.0f;
                }
                tk1.i(f);
                if (!z) {
                    f2 = ((Number) ((J92) this.T).getValue()).floatValue();
                } else if (!((Boolean) c1783Rd1.c.getValue()).booleanValue()) {
                    f2 = 0.0f;
                }
                tk1.b(f2);
                tk1.p(((C0269Co2) ((InterfaceC1367Nd1) this.R).getValue()).a);
                return C0589Fq2.a;
            case 2:
                ((QG1) this.Q).N = true;
                ((QG1) this.R).N = true;
                ((C5129jf1) this.S).n((C1995Te1) obj, this.P, (C3886ei) this.T);
                return C0589Fq2.a;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                ((MayaAccessibilityService) this.Q).getClass();
                C1937Sq e = MayaAccessibilityService.e(accessibilityNodeInfo);
                if (e != null) {
                    float f3 = e.a;
                    C1937Sq c1937Sq = (C1937Sq) this.R;
                    C0692Gq1 c0692Gq1 = new C0692Gq1(f3 / c1937Sq.g(), e.b / c1937Sq.f(), e.c / c1937Sq.g(), e.d / c1937Sq.f());
                    if (c0692Gq1.c()) {
                        String viewIdResourceName = accessibilityNodeInfo.getViewIdResourceName();
                        String lowerCase = viewIdResourceName != null ? viewIdResourceName.toLowerCase(Locale.ROOT) : null;
                        if (lowerCase != null) {
                            List list2 = C1315Mq1.b;
                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                Iterator it = list2.iterator();
                                while (it.hasNext()) {
                                    if (AbstractC1564Pa2.x(lowerCase, (String) it.next(), false)) {
                                        ((ArrayList) this.S).add(c0692Gq1);
                                    }
                                }
                            }
                        }
                        if (this.P) {
                            ArrayList arrayList = (ArrayList) this.T;
                            if (arrayList.isEmpty()) {
                                float g = e.g() / c1937Sq.g();
                                float f4 = e.f() / c1937Sq.f();
                                float g2 = e.g();
                                int f5 = e.f();
                                if (f5 < 1) {
                                    f5 = 1;
                                }
                                float f6 = g2 / f5;
                                if (0.45f <= g && g <= 0.95f && 0.2f <= f4 && f4 <= 0.55f && 0.75f <= f6 && f6 <= 1.35f) {
                                    arrayList.add(c0692Gq1);
                                }
                            }
                        }
                    }
                }
                return C0589Fq2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YQ(List list, boolean z, C6986r52 c6986r52, InterfaceC0543Ff0 interfaceC0543Ff0, InterfaceC0439Ef0 interfaceC0439Ef0) {
        super(1);
        this.O = 0;
        this.Q = list;
        this.P = z;
        this.R = c6986r52;
        this.S = interfaceC0543Ff0;
        this.T = interfaceC0439Ef0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YQ(boolean z, C1783Rd1 c1783Rd1, InterfaceC1367Nd1 interfaceC1367Nd1, C1412No2 c1412No2, C1412No2 c1412No22) {
        super(1);
        this.O = 1;
        this.P = z;
        this.Q = c1783Rd1;
        this.R = interfaceC1367Nd1;
        this.S = c1412No2;
        this.T = c1412No22;
    }
}

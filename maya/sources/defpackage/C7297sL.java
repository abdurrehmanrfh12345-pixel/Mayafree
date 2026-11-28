package defpackage;

import android.graphics.Rect;
import android.view.View;
import java.util.LinkedHashMap;
import java.util.List;
import org.json.JSONObject;

/* renamed from: sL, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7297sL extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7297sL(Object obj, int i, Object obj2, InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, int i2) {
        super(1);
        this.O = i2;
        this.Q = obj;
        this.P = i;
        this.R = obj2;
        this.S = interfaceC1367Nd1;
        this.T = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        boolean z;
        int a;
        Object value;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj2 = this.T;
        int i = this.P;
        Object obj3 = this.S;
        Object obj4 = this.R;
        Object obj5 = this.Q;
        switch (this.O) {
            case 0:
                AbstractC8443wv1 abstractC8443wv1 = (AbstractC8443wv1) obj;
                AbstractC8693xv1[] abstractC8693xv1Arr = (AbstractC8693xv1[]) obj5;
                int length = abstractC8693xv1Arr.length;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    AbstractC8693xv1 abstractC8693xv1 = abstractC8693xv1Arr[i2];
                    int i4 = i3 + 1;
                    Object i5 = abstractC8693xv1.i();
                    C8303wM1 c8303wM1 = i5 instanceof C8303wM1 ? (C8303wM1) i5 : null;
                    HD0 layoutDirection = ((K61) obj3).getLayoutDirection();
                    C7547tL c7547tL = (C7547tL) obj4;
                    c7547tL.getClass();
                    AbstractC2127Ul1 abstractC2127Ul1 = c8303wM1 != null ? c8303wM1.c : null;
                    if (abstractC2127Ul1 != null) {
                        a = abstractC2127Ul1.h(i - abstractC8693xv1.N, layoutDirection);
                        z = false;
                    } else {
                        z = false;
                        a = c7547tL.b.a(0, i - abstractC8693xv1.N, layoutDirection);
                    }
                    AbstractC8443wv1.d(abstractC8443wv1, abstractC8693xv1, a, ((int[]) obj2)[i3]);
                    i2++;
                    i3 = i4;
                }
                return c0589Fq2;
            case 1:
                GD0 gd0 = (GD0) obj;
                InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) obj4;
                interfaceC1367Nd1.setValue(gd0);
                ((C2663Zp1) obj3).i((int) (gd0.V() >> 32));
                View rootView = ((View) obj5).getRootView();
                Rect rect = new Rect();
                rootView.getWindowVisibleDisplayFrame(rect);
                WF1 h = VU2.h(rect);
                GD0 gd02 = (GD0) interfaceC1367Nd1.getValue();
                ((C2663Zp1) obj2).i(B60.c(i, h, gd02 == null ? WF1.e : XU2.a(gd02.g(0L), OX2.c(gd02.V()))));
                return c0589Fq2;
            case 2:
                AbstractC8443wv1 abstractC8443wv12 = (AbstractC8443wv1) obj;
                C5218k10 c5218k10 = (C5218k10) obj5;
                C8064vP0 f = c5218k10.a.f();
                EnumC5469l10 enumC5469l10 = EnumC5469l10.N;
                float d = f.d(enumC5469l10);
                float f2 = -i;
                float f3 = AbstractC8629xf1.a;
                InterfaceC1367Nd1 interfaceC1367Nd12 = (InterfaceC1367Nd1) obj3;
                if (!((Boolean) interfaceC1367Nd12.getValue()).booleanValue() || d != f2) {
                    if (!((Boolean) interfaceC1367Nd12.getValue()).booleanValue()) {
                        interfaceC1367Nd12.setValue(Boolean.TRUE);
                    }
                    C2559Yp1 c2559Yp1 = (C2559Yp1) obj2;
                    c2559Yp1.i(f2);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put(enumC5469l10, Float.valueOf(c2559Yp1.h()));
                    linkedHashMap.put(EnumC5469l10.O, Float.valueOf(0.0f));
                    C8064vP0 c8064vP0 = new C8064vP0(linkedHashMap);
                    C6027nF2 c6027nF2 = c5218k10.a;
                    boolean isNaN = Float.isNaN(((C2559Yp1) c6027nF2.j).h());
                    C2840aX c2840aX = (C2840aX) c6027nF2.h;
                    if (isNaN) {
                        value = c2840aX.getValue();
                    } else {
                        value = c8064vP0.a(((C2559Yp1) c6027nF2.j).h());
                        if (value == null) {
                            value = c2840aX.getValue();
                        }
                    }
                    c6027nF2.B(c8064vP0, value);
                }
                List list = (List) obj4;
                int size = list.size();
                for (int i6 = 0; i6 < size; i6++) {
                    AbstractC8443wv1.f(abstractC8443wv12, (AbstractC8693xv1) list.get(i6), 0, 0);
                }
                return c0589Fq2;
            default:
                JSONObject jSONObject = (JSONObject) obj;
                jSONObject.put("name", (String) obj5);
                jSONObject.put("op", (String) obj4);
                String str = (String) obj3;
                if (str.length() > 0) {
                    jSONObject.put("collection", str);
                }
                if (i > 0) {
                    jSONObject.put("limit", i);
                }
                String str2 = (String) obj2;
                if (str2.length() > 0) {
                    jSONObject.put("cursor", str2);
                }
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7297sL(String str, int i, String str2, String str3, String str4) {
        super(1);
        this.O = 3;
        this.Q = str;
        this.R = str2;
        this.S = str3;
        this.P = i;
        this.T = str4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7297sL(AbstractC8693xv1[] abstractC8693xv1Arr, C7547tL c7547tL, int i, K61 k61, int[] iArr) {
        super(1);
        this.O = 0;
        this.Q = abstractC8693xv1Arr;
        this.R = c7547tL;
        this.P = i;
        this.S = k61;
        this.T = iArr;
    }
}

package defpackage;

import java.util.ArrayList;

/* renamed from: Vc1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2195Vc1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C6484p5 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2195Vc1(C6484p5 c6484p5, int i) {
        super(0);
        this.O = i;
        this.P = c6484p5;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        Object obj;
        InterfaceC2143Up1 interfaceC2143Up1;
        Object obj2;
        InterfaceC2143Up1 interfaceC2143Up12;
        switch (this.O) {
            case 0:
                ArrayList arrayList = (ArrayList) this.P.f;
                if (arrayList.isEmpty()) {
                    obj = null;
                } else {
                    Object obj3 = arrayList.get(0);
                    float c = ((C2039Tp1) obj3).a.c();
                    int l = TK.l(arrayList);
                    int i = 1;
                    if (1 <= l) {
                        while (true) {
                            Object obj4 = arrayList.get(i);
                            float c2 = ((C2039Tp1) obj4).a.c();
                            if (Float.compare(c, c2) < 0) {
                                obj3 = obj4;
                                c = c2;
                            }
                            if (i != l) {
                                i++;
                            }
                        }
                    }
                    obj = obj3;
                }
                C2039Tp1 c2039Tp1 = (C2039Tp1) obj;
                return Float.valueOf((c2039Tp1 == null || (interfaceC2143Up1 = c2039Tp1.a) == null) ? 0.0f : interfaceC2143Up1.c());
            default:
                ArrayList arrayList2 = (ArrayList) this.P.f;
                if (arrayList2.isEmpty()) {
                    obj2 = null;
                } else {
                    Object obj5 = arrayList2.get(0);
                    float a = ((C2039Tp1) obj5).a.a();
                    int l2 = TK.l(arrayList2);
                    int i2 = 1;
                    if (1 <= l2) {
                        while (true) {
                            Object obj6 = arrayList2.get(i2);
                            float a2 = ((C2039Tp1) obj6).a.a();
                            if (Float.compare(a, a2) < 0) {
                                obj5 = obj6;
                                a = a2;
                            }
                            if (i2 != l2) {
                                i2++;
                            }
                        }
                    }
                    obj2 = obj5;
                }
                C2039Tp1 c2039Tp12 = (C2039Tp1) obj2;
                return Float.valueOf((c2039Tp12 == null || (interfaceC2143Up12 = c2039Tp12.a) == null) ? 0.0f : interfaceC2143Up12.a());
        }
    }
}

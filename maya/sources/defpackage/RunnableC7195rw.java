package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* renamed from: rw, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC7195rw implements Runnable {
    public final /* synthetic */ int N;
    public final /* synthetic */ C8945yw O;
    public final /* synthetic */ List P;

    public /* synthetic */ RunnableC7195rw(C8945yw c8945yw, ArrayList arrayList, int i) {
        this.N = i;
        this.O = c8945yw;
        this.P = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.N) {
            case 0:
                List list = this.P;
                C8945yw c8945yw = this.O;
                C6446ow c6446ow = c8945yw.S;
                try {
                    c8945yw.F((ArrayList) list);
                    return;
                } finally {
                    c6446ow.b();
                }
            default:
                C8945yw c8945yw2 = this.O;
                List<C1913Sk> list2 = this.P;
                c8945yw2.getClass();
                ArrayList arrayList = new ArrayList();
                boolean z = false;
                for (C1913Sk c1913Sk : list2) {
                    if (c8945yw2.N.d(c1913Sk.a)) {
                        c8945yw2.N.a.remove(c1913Sk.a);
                        arrayList.add(c1913Sk.a);
                        if (c1913Sk.b == ZB1.class) {
                            z = true;
                        }
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                TextUtils.join(", ", arrayList);
                c8945yw2.toString();
                if (z) {
                    c8945yw2.S.T.getClass();
                }
                c8945yw2.o();
                if (c8945yw2.N.c().isEmpty()) {
                    c8945yw2.S.X.c = false;
                } else {
                    c8945yw2.J();
                }
                if (!c8945yw2.N.b().isEmpty()) {
                    c8945yw2.I();
                    c8945yw2.B();
                    if (c8945yw2.m0 == 4) {
                        c8945yw2.y();
                        return;
                    }
                    return;
                }
                c8945yw2.S.b();
                c8945yw2.B();
                c8945yw2.S.o(false);
                c8945yw2.X = c8945yw2.w();
                c8945yw2.toString();
                int C = AbstractC8195vw.C(c8945yw2.m0);
                if (C == 1) {
                    AbstractC9082zT2.h(null, c8945yw2.V == null);
                    c8945yw2.C(1);
                    return;
                }
                if (C != 2) {
                    if (C == 3 || C == 4) {
                        c8945yw2.C(6);
                        c8945yw2.p();
                        return;
                    } else if (C != 6) {
                        c8945yw2.toString();
                        return;
                    }
                }
                boolean a = c8945yw2.T.a();
                c8945yw2.C(6);
                if (a) {
                    AbstractC9082zT2.h(null, c8945yw2.v());
                    c8945yw2.r();
                    return;
                }
                return;
        }
    }
}

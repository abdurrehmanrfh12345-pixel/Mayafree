package defpackage;

import java.util.ArrayList;

/* renamed from: s20, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7222s20 implements PQ {
    public final /* synthetic */ int a;
    public Object b;

    @Override // defpackage.PQ
    public final void a(Object obj) {
        switch (this.a) {
            case 0:
                ((PQ) this.b).a(obj);
                return;
            case 1:
                C1366Nd0 c1366Nd0 = (C1366Nd0) obj;
                if (c1366Nd0 == null) {
                    c1366Nd0 = new C1366Nd0(-3);
                }
                ((WW) this.b).s(c1366Nd0);
                return;
            default:
                C1366Nd0 c1366Nd02 = (C1366Nd0) obj;
                synchronized (AbstractC1470Od0.c) {
                    try {
                        ZY1 zy1 = AbstractC1470Od0.d;
                        ArrayList arrayList = (ArrayList) zy1.get((String) this.b);
                        if (arrayList == null) {
                            return;
                        }
                        zy1.remove((String) this.b);
                        for (int i = 0; i < arrayList.size(); i++) {
                            ((PQ) arrayList.get(i)).a(c1366Nd02);
                        }
                        return;
                    } finally {
                    }
                }
        }
    }

    public /* synthetic */ C7222s20(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }
}

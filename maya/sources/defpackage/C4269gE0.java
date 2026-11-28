package defpackage;

import java.util.Iterator;
import java.util.Map;

/* renamed from: gE0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4269gE0 implements J61 {
    public final /* synthetic */ int a;
    public final /* synthetic */ J61 b;
    public final /* synthetic */ C5271kE0 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ J61 e;

    public /* synthetic */ C4269gE0(J61 j61, C5271kE0 c5271kE0, int i, J61 j612, int i2) {
        this.a = i2;
        this.c = c5271kE0;
        this.d = i;
        this.e = j612;
        this.b = j61;
    }

    @Override // defpackage.J61
    public final int a() {
        switch (this.a) {
            case 0:
                return this.b.a();
            default:
                return this.b.a();
        }
    }

    @Override // defpackage.J61
    public final int b() {
        switch (this.a) {
            case 0:
                return this.b.b();
            default:
                return this.b.b();
        }
    }

    @Override // defpackage.J61
    public final Map c() {
        switch (this.a) {
            case 0:
                return this.b.c();
            default:
                return this.b.c();
        }
    }

    @Override // defpackage.J61
    public final void d() {
        boolean z;
        switch (this.a) {
            case 0:
                int i = this.d;
                C5271kE0 c5271kE0 = this.c;
                c5271kE0.R = i;
                this.e.d();
                Iterator it = c5271kE0.Y.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    InterfaceC0841Ib2 interfaceC0841Ib2 = (InterfaceC0841Ib2) entry.getValue();
                    int k = c5271kE0.Z.k(key);
                    if (k < 0 || k >= c5271kE0.R) {
                        interfaceC0841Ib2.a();
                        z = true;
                    } else {
                        z = false;
                    }
                    if (Boolean.valueOf(z).booleanValue()) {
                        it.remove();
                    }
                }
                return;
            default:
                C5271kE0 c5271kE02 = this.c;
                c5271kE02.Q = this.d;
                this.e.d();
                c5271kE02.a(c5271kE02.Q);
                return;
        }
    }

    @Override // defpackage.J61
    public final InterfaceC0543Ff0 e() {
        switch (this.a) {
            case 0:
                return this.b.e();
            default:
                return this.b.e();
        }
    }
}

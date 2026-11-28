package defpackage;

import android.os.Bundle;
import java.util.Map;

/* renamed from: nN1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6058nN1 implements InterfaceC6808qN1 {
    public final H50 a;
    public boolean b;
    public Bundle c;
    public final C0021Ae2 d;

    public C6058nN1(H50 h50, InterfaceC0713Gv2 interfaceC0713Gv2) {
        this.a = h50;
        this.d = new C0021Ae2(new C5776mF1(interfaceC0713Gv2, 3));
    }

    @Override // defpackage.InterfaceC6808qN1
    public final Bundle a() {
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        for (Map.Entry entry : ((C6308oN1) this.d.getValue()).b.entrySet()) {
            String str = (String) entry.getKey();
            Bundle a = ((C5308kN1) entry.getValue()).e.a();
            if (!TX2.b(a, Bundle.EMPTY)) {
                bundle.putBundle(str, a);
            }
        }
        this.b = false;
        return bundle;
    }

    public final void b() {
        if (this.b) {
            return;
        }
        Bundle a = this.a.a("androidx.lifecycle.internal.SavedStateHandlesProvider");
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.c;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if (a != null) {
            bundle.putAll(a);
        }
        this.c = bundle;
        this.b = true;
    }
}

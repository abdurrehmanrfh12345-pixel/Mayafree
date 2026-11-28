package defpackage;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

/* renamed from: Te1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1995Te1 implements InterfaceC9036zI0, InterfaceC0713Gv2, InterfaceC0467Em0, InterfaceC7057rN1 {
    public final Context N;
    public AbstractC3876ef1 O;
    public final Bundle P;
    public EnumC6037nI0 Q;
    public final C2515Ye1 R;
    public final String S;
    public final Bundle T;
    public final BI0 U = new BI0(this);
    public final C4862ib V = new C4862ib(this);
    public boolean W;
    public EnumC6037nI0 X;
    public final C7307sN1 Y;

    public C1995Te1(Context context, AbstractC3876ef1 abstractC3876ef1, Bundle bundle, EnumC6037nI0 enumC6037nI0, C2515Ye1 c2515Ye1, String str, Bundle bundle2) {
        this.N = context;
        this.O = abstractC3876ef1;
        this.P = bundle;
        this.Q = enumC6037nI0;
        this.R = c2515Ye1;
        this.S = str;
        this.T = bundle2;
        C0021Ae2 c0021Ae2 = new C0021Ae2(new C7450sx0(this, 16));
        this.X = EnumC6037nI0.O;
        this.Y = (C7307sN1) c0021Ae2.getValue();
    }

    @Override // defpackage.InterfaceC7057rN1
    public final H50 b() {
        return (H50) this.V.Q;
    }

    @Override // defpackage.InterfaceC0467Em0
    public final InterfaceC0401Dv2 c() {
        return this.Y;
    }

    @Override // defpackage.InterfaceC0467Em0
    public final CP2 d() {
        C5872md1 c5872md1 = new C5872md1();
        Context context = this.N;
        Context applicationContext = context != null ? context.getApplicationContext() : null;
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        if (application != null) {
            c5872md1.y(C0297Cv2.d, application);
        }
        c5872md1.y(WO2.a, this);
        c5872md1.y(WO2.b, this);
        Bundle g = g();
        if (g != null) {
            c5872md1.y(WO2.c, g);
        }
        return c5872md1;
    }

    @Override // defpackage.InterfaceC0713Gv2
    public final C0609Fv2 e() {
        if (!this.W) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels until it is added to the NavController's back stack (i.e., the Lifecycle of the NavBackStackEntry reaches the CREATED state).".toString());
        }
        if (this.U.d == EnumC6037nI0.N) {
            throw new IllegalStateException("You cannot access the NavBackStackEntry's ViewModels after the NavBackStackEntry is destroyed.".toString());
        }
        C2515Ye1 c2515Ye1 = this.R;
        if (c2515Ye1 == null) {
            throw new IllegalStateException("You must call setViewModelStore() on your NavHostController before accessing the ViewModelStore of a navigation graph.".toString());
        }
        LinkedHashMap linkedHashMap = c2515Ye1.b;
        String str = this.S;
        C0609Fv2 c0609Fv2 = (C0609Fv2) linkedHashMap.get(str);
        if (c0609Fv2 != null) {
            return c0609Fv2;
        }
        C0609Fv2 c0609Fv22 = new C0609Fv2();
        linkedHashMap.put(str, c0609Fv22);
        return c0609Fv22;
    }

    public final boolean equals(Object obj) {
        Set<String> keySet;
        if (obj == null || !(obj instanceof C1995Te1)) {
            return false;
        }
        C1995Te1 c1995Te1 = (C1995Te1) obj;
        if (!TX2.b(this.S, c1995Te1.S) || !TX2.b(this.O, c1995Te1.O) || !TX2.b(this.U, c1995Te1.U) || !TX2.b((H50) this.V.Q, (H50) c1995Te1.V.Q)) {
            return false;
        }
        Bundle bundle = this.P;
        Bundle bundle2 = c1995Te1.P;
        if (!TX2.b(bundle, bundle2)) {
            if (bundle == null || (keySet = bundle.keySet()) == null) {
                return false;
            }
            Set<String> set = keySet;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                for (String str : set) {
                    if (!TX2.b(bundle.get(str), bundle2 != null ? bundle2.get(str) : null)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    @Override // defpackage.InterfaceC9036zI0
    public final BI0 f() {
        return this.U;
    }

    public final Bundle g() {
        Bundle bundle = this.P;
        if (bundle == null) {
            return null;
        }
        return new Bundle(bundle);
    }

    public final void h(EnumC6037nI0 enumC6037nI0) {
        this.X = enumC6037nI0;
        i();
    }

    public final int hashCode() {
        Set<String> keySet;
        int hashCode = this.O.hashCode() + (this.S.hashCode() * 31);
        Bundle bundle = this.P;
        if (bundle != null && (keySet = bundle.keySet()) != null) {
            Iterator<T> it = keySet.iterator();
            while (it.hasNext()) {
                int i = hashCode * 31;
                Object obj = bundle.get((String) it.next());
                hashCode = i + (obj != null ? obj.hashCode() : 0);
            }
        }
        return ((H50) this.V.Q).hashCode() + ((this.U.hashCode() + (hashCode * 31)) * 31);
    }

    public final void i() {
        if (!this.W) {
            C4862ib c4862ib = this.V;
            c4862ib.r();
            this.W = true;
            if (this.R != null) {
                WO2.c(this);
            }
            c4862ib.s(this.T);
        }
        int ordinal = this.Q.ordinal();
        int ordinal2 = this.X.ordinal();
        BI0 bi0 = this.U;
        if (ordinal < ordinal2) {
            bi0.g(this.Q);
        } else {
            bi0.g(this.X);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(C1995Te1.class.getSimpleName());
        sb.append("(" + this.S + ')');
        sb.append(" destination=");
        sb.append(this.O);
        return sb.toString();
    }
}

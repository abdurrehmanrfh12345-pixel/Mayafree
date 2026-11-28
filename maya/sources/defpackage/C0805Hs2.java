package defpackage;

import android.content.Context;

/* renamed from: Hs2, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final /* synthetic */ class C0805Hs2 implements InterfaceC2269Vv, InterfaceC7368sc2, InterfaceC7438su0 {
    public final /* synthetic */ Object N;

    public /* synthetic */ C0805Hs2() {
        this.N = C3841eW2.R;
    }

    @Override // defpackage.InterfaceC7438su0
    public void c(InterfaceC7688tu0 interfaceC7688tu0) {
        C4534hH2 c4534hH2 = (C4534hH2) this.N;
        c4534hH2.getClass();
        try {
            InterfaceC7188ru0 k = interfaceC7688tu0.k();
            if (k != null) {
                c4534hH2.b.d(k);
            }
        } catch (IllegalStateException e) {
            e.getMessage();
        }
    }

    @Override // defpackage.InterfaceC7368sc2
    public InterfaceC7618tc2 e(C2608Zb2 c2608Zb2) {
        C3874ef c3874ef = (C3874ef) c2608Zb2.e;
        if (c3874ef == null) {
            throw new IllegalArgumentException("Must set a callback to create the configuration.".toString());
        }
        String str = (String) c2608Zb2.d;
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.".toString());
        }
        return new C0539Fe0((Context) this.N, str, c3874ef, true, true);
    }

    @Override // defpackage.InterfaceC2269Vv
    public Object p(C2165Uv c2165Uv) {
        C2180Uy2 c2180Uy2 = (C2180Uy2) this.N;
        c2180Uy2.d = c2165Uv;
        return "WaitForRepeatingRequestStart[" + c2180Uy2 + "]";
    }

    public /* synthetic */ C0805Hs2(Object obj) {
        this.N = obj;
    }
}

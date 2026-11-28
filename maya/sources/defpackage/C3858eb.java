package defpackage;

import android.os.Build;
import android.view.ViewGroup;
import com.getmaya.android.R;

/* renamed from: eb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3858eb implements InterfaceC1079Kj0 {
    public static boolean d = true;
    public final ViewGroup a;
    public final Object b = new Object();
    public C7944uv2 c;

    public C3858eb(ViewGroup viewGroup) {
        this.a = viewGroup;
    }

    @Override // defpackage.InterfaceC1079Kj0
    public final void a(C1183Lj0 c1183Lj0) {
        synchronized (this.b) {
            if (!c1183Lj0.q) {
                c1183Lj0.q = true;
                c1183Lj0.b();
            }
        }
    }

    @Override // defpackage.InterfaceC1079Kj0
    public final C1183Lj0 b() {
        InterfaceC1286Mj0 c2014Tj0;
        C1183Lj0 c1183Lj0;
        synchronized (this.b) {
            try {
                ViewGroup viewGroup = this.a;
                int i = Build.VERSION.SDK_INT;
                if (i >= 29) {
                    AbstractC3608db.a(viewGroup);
                }
                if (i >= 29) {
                    c2014Tj0 = new C1806Rj0();
                } else if (d) {
                    try {
                        c2014Tj0 = new C1598Pj0(this.a, new C4205fz(), new C3954ez());
                    } catch (Throwable unused) {
                        d = false;
                        c2014Tj0 = new C2014Tj0(c(this.a));
                    }
                } else {
                    c2014Tj0 = new C2014Tj0(c(this.a));
                }
                c1183Lj0 = new C1183Lj0(c2014Tj0);
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1183Lj0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [uv2, W00, android.view.View, android.view.ViewGroup] */
    public final W00 c(ViewGroup viewGroup) {
        C7944uv2 c7944uv2 = this.c;
        if (c7944uv2 != null) {
            return c7944uv2;
        }
        ?? viewGroup2 = new ViewGroup(viewGroup.getContext());
        viewGroup2.setClipChildren(false);
        viewGroup2.setClipToPadding(false);
        viewGroup2.setTag(R.id.hide_graphics_layer_in_inspector_tag, Boolean.TRUE);
        viewGroup.addView(viewGroup2);
        this.c = viewGroup2;
        return viewGroup2;
    }
}

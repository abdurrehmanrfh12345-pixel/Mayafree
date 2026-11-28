package defpackage;

import android.view.View;
import androidx.compose.ui.graphics.a;
import com.getmaya.android.R;

/* renamed from: qS2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC6829qS2 {
    public static final InterfaceC0216Cb1 a(InterfaceC0216Cb1 interfaceC0216Cb1, float f) {
        return f == 1.0f ? interfaceC0216Cb1 : a.b(interfaceC0216Cb1, 0.0f, 0.0f, f, 0.0f, 0.0f, null, true, 126971);
    }

    public static final InterfaceC9036zI0 b(View view) {
        return (InterfaceC9036zI0) XT1.g(XT1.j(XT1.h(view, C7686tt2.T), C7686tt2.U));
    }

    public static final void e(View view, InterfaceC9036zI0 interfaceC9036zI0) {
        view.setTag(R.id.view_tree_lifecycle_owner, interfaceC9036zI0);
    }

    public boolean c() {
        return equals(C1855Rv1.d) || (this instanceof C2063Tv1) || equals(C1855Rv1.g) || (this instanceof C2375Wv1) || (this instanceof C2583Yv1) || equals(C1855Rv1.f);
    }

    public abstract String d();

    public boolean f(long j) {
        if (this instanceof C2167Uv1) {
            if (j >= ((C2167Uv1) this).a) {
                return false;
            }
        } else if (!(this instanceof C2271Vv1)) {
            if (!(equals(C1855Rv1.d) ? true : this instanceof C2063Tv1 ? true : equals(C1855Rv1.g) ? true : this instanceof C2375Wv1 ? true : this instanceof C2583Yv1 ? true : equals(C1855Rv1.f))) {
                return false;
            }
        } else if (j >= ((C2271Vv1) this).a) {
            return false;
        }
        return true;
    }
}

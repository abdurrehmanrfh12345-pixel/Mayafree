package defpackage;

import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0017\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, d2 = {"LBJ1;", "Landroid/app/Fragment;", "<init>", "()V", "Be0", "GX2", "AJ1", "lifecycle-runtime_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes.dex */
public class BJ1 extends Fragment {
    public static final /* synthetic */ int O = 0;
    public C0123Be0 N;

    public final void a(EnumC5787mI0 enumC5787mI0) {
        if (Build.VERSION.SDK_INT < 29) {
            GX2.b(getActivity(), enumC5787mI0);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        a(EnumC5787mI0.ON_CREATE);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        a(EnumC5787mI0.ON_DESTROY);
        this.N = null;
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        a(EnumC5787mI0.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        C0123Be0 c0123Be0 = this.N;
        if (c0123Be0 != null) {
            ((IC1) c0123Be0.O).c();
        }
        a(EnumC5787mI0.ON_RESUME);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        C0123Be0 c0123Be0 = this.N;
        if (c0123Be0 != null) {
            IC1 ic1 = (IC1) c0123Be0.O;
            int i = ic1.N + 1;
            ic1.N = i;
            if (i == 1 && ic1.Q) {
                ic1.S.d(EnumC5787mI0.ON_START);
                ic1.Q = false;
            }
        }
        a(EnumC5787mI0.ON_START);
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        a(EnumC5787mI0.ON_STOP);
    }
}

package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final class UF1 implements InterfaceC6808qN1 {
    public final LinkedHashSet a = new LinkedHashSet();

    public UF1(H50 h50) {
        h50.e("androidx.savedstate.Restarter", this);
    }

    @Override // defpackage.InterfaceC6808qN1
    public final Bundle a() {
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("classes_to_restore", new ArrayList<>(this.a));
        return bundle;
    }
}

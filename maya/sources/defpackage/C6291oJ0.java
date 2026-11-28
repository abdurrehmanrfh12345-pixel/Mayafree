package defpackage;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;

/* renamed from: oJ0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6291oJ0 implements AdapterView.OnItemSelectedListener {
    public final /* synthetic */ int N;
    public final /* synthetic */ Object O;

    public /* synthetic */ C6291oJ0(Object obj, int i) {
        this.N = i;
        this.O = obj;
    }

    private final void a(AdapterView adapterView) {
    }

    private final void b(AdapterView adapterView) {
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        C3748e91 c3748e91;
        switch (this.N) {
            case 0:
                if (i == -1 || (c3748e91 = ((AbstractC7790uJ0) this.O).P) == null) {
                    return;
                }
                c3748e91.setListSelectionHidden(false);
                return;
            default:
                ((SearchView) this.O).m(i);
                return;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
        int i = this.N;
    }
}

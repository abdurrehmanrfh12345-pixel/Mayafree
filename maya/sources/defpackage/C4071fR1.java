package defpackage;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;

/* renamed from: fR1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4071fR1 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ SearchView N;

    public C4071fR1(SearchView searchView) {
        this.N = searchView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.N.l(i);
    }
}
